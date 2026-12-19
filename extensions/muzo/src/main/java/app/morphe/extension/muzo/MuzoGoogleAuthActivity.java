/*
 * Copyright (C) 2026 piko <https://github.com/crimera/piko>
 *
 * See the included NOTICE file for GPLv3 §7(b) terms that apply to this code.
 */

package app.morphe.extension.muzo;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;

/**
 * Transparent trampoline that launches MicroG-RE's assisted sign-in
 * (account picker) for result and hands the credential back to
 * MuzoGoogleAuth, which resumes Muzo's sign-in coroutine. Declared in
 * the manifest by the microG support patch.
 */
public final class MuzoGoogleAuthActivity extends Activity {

    private static final String TAG = "MuzoGoogleAuth";
    private static final int REQUEST_SIGN_IN = 0x4D47;

    private boolean launched;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        String serverClientId = MuzoGoogleAuth.pendingServerClientId();
        if (serverClientId == null) {
            finish();
            return;
        }
        try {
            Intent intent = MuzoGoogleAuth.buildAssistedSignInIntent(this, serverClientId);
            launched = true;
            startActivityForResult(intent, REQUEST_SIGN_IN);
        } catch (Throwable t) {
            Log.w(TAG, "Could not launch microG assisted sign-in", t);
            MuzoGoogleAuth.onSignInCancelled();
            finish();
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode != REQUEST_SIGN_IN) return;
        byte[] credentialBytes = data != null
                ? data.getByteArrayExtra("sign_in_credential")
                : null;
        if (resultCode == RESULT_OK && credentialBytes != null) {
            try {
                Bundle credentialData = MuzoGoogleAuth.parseSignInCredential(credentialBytes);
                String idToken = credentialData.getString(
                        "com.google.android.libraries.identity.googleid.BUNDLE_KEY_ID_TOKEN");
                if (idToken != null && !idToken.isEmpty()) {
                    Log.i(TAG, "microG sign-in succeeded, delivering ID token to Muzo");
                    MuzoGoogleAuth.onSignInResult(this, credentialData);
                    finish();
                    return;
                }
                Log.w(TAG, "microG sign-in returned no ID token");
            } catch (Throwable t) {
                Log.w(TAG, "Could not parse microG sign-in credential", t);
            }
        } else {
            Log.i(TAG, "microG sign-in cancelled or failed, resultCode=" + resultCode);
        }
        MuzoGoogleAuth.onSignInCancelled();
        finish();
    }

    @Override
    protected void onDestroy() {
        // If the trampoline dies without a result (e.g. process
        // pressure), do not leave Muzo's coroutine suspended forever.
        if (launched && isFinishing()) {
            MuzoGoogleAuth.onSignInCancelled();
        }
        super.onDestroy();
    }
}
