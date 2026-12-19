/*
 * Copyright (C) 2026 piko <https://github.com/crimera/piko>
 *
 * See the included NOTICE file for GPLv3 §7(b) terms that apply to this code.
 */

package app.morphe.extension.muzo;

import android.accounts.Account;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.util.Log;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 * Google sign-in without Android Credential Manager.
 *
 * Muzo 9.0.0 signs in through Credential Manager
 * (TYPE_GOOGLE_ID_TOKEN_CREDENTIAL). On phones where microG cannot be
 * selected as a credential provider (vivo/OriginOS hides the settings
 * screen and reverts the secure setting), Credential Manager only ever
 * asks Play Services and reports "No credentials available".
 *
 * The microG patch redirects the Credential Manager call in Muzo's
 * auth lambda (kv.invokeSuspend -> sj.q, verified in the 9.0.0 dex)
 * here instead. We launch MicroG-RE's exported AssistedSignInActivity
 * directly - the same activity its Credential Manager provider would
 * have launched - with a legacy GoogleSignInOptions requesting an ID
 * token for Muzo's server client ID, then resume Muzo's coroutine
 * with a credential response shaped exactly like the one Credential
 * Manager would have returned, so Muzo's backend login path is
 * unchanged.
 *
 * Muzo bundles play-services-auth data classes (GoogleSignInOptions,
 * Scope) but no sign-in client, so options are built reflectively and
 * SafeParcelable-serialized by hand. Obfuscated Muzo types (a12
 * request, c12 option, b12 response, ey0 credential, u02
 * cancellation) are also handled reflectively; they are pinned to
 * Muzo 9.0.0 like the rest of the Muzo patches.
 */
public final class MuzoGoogleAuth {

    private static final String TAG = "MuzoGoogleAuth";

    private static Object pendingContinuation;
    private static String pendingServerClientId;

    private MuzoGoogleAuth() {
    }

    /**
     * Replacement for sj.q(Context, a12, kv): the Credential Manager
     * getCredential suspend call. Returns COROUTINE_SUSPENDED and
     * resumes the continuation when the microG picker finishes.
     */
    public static Object getCredential(Context context, Object request, Object continuation) {
        try {
            String serverClientId = extractServerClientId(request);
            Log.i(TAG, "Starting microG assisted sign-in for client " + serverClientId);
            pendingContinuation = continuation;
            pendingServerClientId = serverClientId;
            Intent intent = new Intent(context, MuzoGoogleAuthActivity.class);
            if (!(context instanceof Activity)) {
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            }
            context.startActivity(intent);
            return coroutineSuspended();
        } catch (Throwable t) {
            Log.w(TAG, "Failed to start microG sign-in", t);
            // Synchronous failure: Muzo's lambda catches Exception and
            // tries the next client ID, same as a Credential Manager
            // failure.
            if (t instanceof RuntimeException) throw (RuntimeException) t;
            throw new RuntimeException(t);
        }
    }

    private static String extractServerClientId(Object request) throws Exception {
        // a12.a is the credential options list; c12.d is serverClientId.
        Field optionsField = request.getClass().getDeclaredField("a");
        optionsField.setAccessible(true);
        List<?> options = (List<?>) optionsField.get(request);
        Object option = options.get(0);
        Field clientIdField = option.getClass().getDeclaredField("d");
        clientIdField.setAccessible(true);
        return (String) clientIdField.get(option);
    }

    private static Object coroutineSuspended() throws Exception {
        Class<?> intrinsics = Class.forName("kotlin.coroutines.intrinsics.IntrinsicsKt");
        return intrinsics.getMethod("getCOROUTINE_SUSPENDED").invoke(null);
    }

    /** Called by MuzoGoogleAuthActivity with the parsed credential. */
    static void onSignInResult(Context context, Bundle credentialData) {
        Object continuation = pendingContinuation;
        pendingContinuation = null;
        pendingServerClientId = null;
        if (continuation == null) return;
        try {
            // ey0(type, bundle) wrapped in b12, mirroring the response
            // Credential Manager returns. The type string must match
            // what the microG patch rewrote Muzo's check to:
            // "<vendor>.android.libraries.identity.googleid
            // .TYPE_GOOGLE_ID_TOKEN_CREDENTIAL".
            Class<?> ey0 = Class.forName("ey0");
            Constructor<?> ey0Ctor = ey0.getDeclaredConstructor(String.class, Bundle.class);
            ey0Ctor.setAccessible(true);
            Object credential = ey0Ctor.newInstance(credentialType(context), credentialData);
            Class<?> b12 = Class.forName("b12");
            Constructor<?> b12Ctor = b12.getDeclaredConstructor(Class.forName("xw0"));
            b12Ctor.setAccessible(true);
            Object response = b12Ctor.newInstance(credential);
            resume(continuation, response, null);
        } catch (Throwable t) {
            Log.w(TAG, "Failed to deliver credential to Muzo", t);
            resume(continuation, null, t);
        }
    }

    /** Called by MuzoGoogleAuthActivity when the picker is dismissed. */
    static void onSignInCancelled() {
        Object continuation = pendingContinuation;
        pendingContinuation = null;
        pendingServerClientId = null;
        if (continuation == null) return;
        Throwable error;
        try {
            // u02 is Muzo's GetCredentialCancellationException; using it
            // stops Muzo retrying with the second client ID.
            Constructor<?> ctor = Class.forName("u02")
                    .getDeclaredConstructor(CharSequence.class);
            ctor.setAccessible(true);
            error = (Throwable) ctor.newInstance("User cancelled Google Sign-In picker");
        } catch (Throwable t) {
            error = new Exception("User cancelled Google Sign-In picker");
        }
        resume(continuation, null, error);
    }

    private static void resume(Object continuation, Object value, Throwable error) {
        try {
            Object result = value;
            if (error != null) {
                Class<?> failure = Class.forName("kotlin.Result$Failure");
                Constructor<?> ctor = failure.getDeclaredConstructor(Throwable.class);
                ctor.setAccessible(true);
                result = ctor.newInstance(error);
            }
            Method resumeWith = Class.forName("kotlin.coroutines.Continuation")
                    .getMethod("resumeWith", Object.class);
            resumeWith.invoke(continuation, result);
        } catch (Throwable t) {
            Log.w(TAG, "Failed to resume Muzo sign-in coroutine", t);
        }
    }

    private static String credentialType(Context context) {
        String vendor = "app.revanced";
        try {
            ApplicationInfo info = context.getPackageManager().getApplicationInfo(
                    context.getPackageName(), PackageManager.GET_META_DATA);
            String microgPackage = info.metaData != null
                    ? info.metaData.getString("app.revanced.MICROG_PACKAGE_NAME")
                    : null;
            if (microgPackage != null && microgPackage.endsWith(".android.gms")) {
                vendor = microgPackage.substring(
                        0, microgPackage.length() - ".android.gms".length());
            } else if (microgPackage != null && microgPackage.endsWith(".gms")) {
                vendor = microgPackage.substring(
                        0, microgPackage.length() - ".gms".length());
            }
        } catch (Throwable ignored) {
        }
        return vendor
                + ".android.libraries.identity.googleid.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL";
    }

    static String pendingServerClientId() {
        return pendingServerClientId;
    }

    static String microgPackage(Context context) {
        try {
            ApplicationInfo info = context.getPackageManager().getApplicationInfo(
                    context.getPackageName(), PackageManager.GET_META_DATA);
            String microgPackage = info.metaData != null
                    ? info.metaData.getString("app.revanced.MICROG_PACKAGE_NAME")
                    : null;
            if (microgPackage != null) return microgPackage;
        } catch (Throwable ignored) {
        }
        return "app.revanced.android.gms";
    }

    /**
     * Builds the intent MicroG-RE's own credential provider builds:
     * action "<vendor>.android.gms.auth.api.credentials.ASSISTED_SIGNIN"
     * in the microG package, with SafeParcelable-serialized
     * GetSignInIntentRequest and GoogleSignInOptions extras and the
     * calling package (which must match the calling activity's
     * package, i.e. Muzo's patched package name).
     */
    static Intent buildAssistedSignInIntent(Context context, String serverClientId)
            throws Exception {
        String microgPackage = microgPackage(context);
        String vendor = microgPackage.endsWith(".android.gms")
                ? microgPackage.substring(0, microgPackage.length() - ".android.gms".length())
                : microgPackage;
        Intent intent = new Intent(
                vendor + ".android.gms.auth.api.credentials.ASSISTED_SIGNIN");
        intent.setPackage(microgPackage);
        intent.putExtra("get_sign_in_intent_request",
                serializeGetSignInIntentRequest(serverClientId));
        intent.putExtra("google_sign_in_options",
                serializeGoogleSignInOptions(serverClientId));
        intent.putExtra("client_package_name", context.getPackageName());
        return intent;
    }

    /** GetSignInIntentRequest is not bundled in Muzo; write its SafeParcel by hand. */
    private static byte[] serializeGetSignInIntentRequest(String serverClientId) {
        Parcel parcel = Parcel.obtain();
        try {
            int objectHeader = beginObject(parcel);
            writeStringField(parcel, 1, serverClientId);
            endObject(parcel, objectHeader);
            return parcel.marshall();
        } finally {
            parcel.recycle();
        }
    }

    /**
     * GoogleSignInOptions.DEFAULT_SIGN_IN + requestEmail() +
     * requestIdToken(serverClientId), built via the bundled class's
     * constructor: (version, scopes, account, idTokenRequested,
     * serverAuthRequested, forceCodeForRefreshToken, serverClientId,
     * hostedDomain, extensions, logSessionId).
     */
    private static byte[] serializeGoogleSignInOptions(String serverClientId)
            throws Exception {
        Class<?> scopeClass = Class.forName("com.google.android.gms.common.api.Scope");
        Constructor<?> scopeCtor = scopeClass.getDeclaredConstructor(int.class, String.class);
        scopeCtor.setAccessible(true);
        ArrayList<Object> scopes = new ArrayList<>();
        scopes.add(scopeCtor.newInstance(1, "openid"));
        scopes.add(scopeCtor.newInstance(1, "profile"));
        scopes.add(scopeCtor.newInstance(1, "email"));

        Class<?> optionsClass =
                Class.forName("com.google.android.gms.auth.api.signin.GoogleSignInOptions");
        Constructor<?> optionsCtor = optionsClass.getDeclaredConstructor(
                int.class, ArrayList.class, Account.class, boolean.class, boolean.class,
                boolean.class, String.class, String.class, HashMap.class, String.class);
        optionsCtor.setAccessible(true);
        Object options = optionsCtor.newInstance(
                3, scopes, null, true, false, false, serverClientId, null,
                new HashMap<>(), null);

        Parcel parcel = Parcel.obtain();
        try {
            Method writeToParcel = optionsClass.getMethod(
                    "writeToParcel", Parcel.class, int.class);
            writeToParcel.invoke(options, parcel, 0);
            return parcel.marshall();
        } finally {
            parcel.recycle();
        }
    }

    /**
     * Parses MicroG-RE's SignInCredential SafeParcel (fields: 1 id,
     * 2 displayName, 3 givenName, 4 familyName, 5 profilePictureUri,
     * 6 password, 7 googleIdToken, 8 phoneNumber) into the bundle
     * Muzo's GoogleIdTokenCredential parser reads.
     */
    static Bundle parseSignInCredential(byte[] bytes) {
        Bundle data = new Bundle();
        Parcel parcel = Parcel.obtain();
        try {
            parcel.unmarshall(bytes, 0, bytes.length);
            parcel.setDataPosition(0);
            int header = parcel.readInt();
            int objectSize = (header >>> 16) == 0xFFFF ? parcel.readInt() : (header >>> 16);
            int objectEnd = parcel.dataPosition() + objectSize;
            while (parcel.dataPosition() < objectEnd) {
                int fieldHeader = parcel.readInt();
                int fieldId = fieldHeader & 0xFFFF;
                int fieldSize = (fieldHeader >>> 16) == 0xFFFF
                        ? parcel.readInt()
                        : (fieldHeader >>> 16);
                int fieldStart = parcel.dataPosition();
                switch (fieldId) {
                    case 1:
                        data.putString(
                                "com.google.android.libraries.identity.googleid.BUNDLE_KEY_ID",
                                parcel.readString());
                        break;
                    case 2:
                        data.putString(
                                "com.google.android.libraries.identity.googleid.BUNDLE_KEY_DISPLAY_NAME",
                                parcel.readString());
                        break;
                    case 3:
                        data.putString(
                                "com.google.android.libraries.identity.googleid.BUNDLE_KEY_GIVEN_NAME",
                                parcel.readString());
                        break;
                    case 4:
                        data.putString(
                                "com.google.android.libraries.identity.googleid.BUNDLE_KEY_FAMILY_NAME",
                                parcel.readString());
                        break;
                    case 5: {
                        Uri uri = Uri.CREATOR.createFromParcel(parcel);
                        data.putParcelable(
                                "com.google.android.libraries.identity.googleid.BUNDLE_KEY_PROFILE_PICTURE_URI",
                                uri);
                        break;
                    }
                    case 7:
                        data.putString(
                                "com.google.android.libraries.identity.googleid.BUNDLE_KEY_ID_TOKEN",
                                parcel.readString());
                        break;
                    case 8:
                        data.putString(
                                "com.google.android.libraries.identity.googleid.BUNDLE_KEY_PHONE_NUMBER",
                                parcel.readString());
                        break;
                    default:
                        break;
                }
                parcel.setDataPosition(fieldStart + fieldSize);
            }
        } finally {
            parcel.recycle();
        }
        return data;
    }

    // SafeParcelable writing, mirroring SafeParcelWriter.

    private static int beginObject(Parcel parcel) {
        parcel.writeInt(0xFFFF0000);
        parcel.writeInt(0);
        return parcel.dataPosition();
    }

    private static void endObject(Parcel parcel, int headerPosition) {
        int end = parcel.dataPosition();
        parcel.setDataPosition(headerPosition - 4);
        parcel.writeInt(end - headerPosition);
        parcel.setDataPosition(end);
    }

    private static void writeStringField(Parcel parcel, int fieldId, String value) {
        if (value == null) return;
        parcel.writeInt(fieldId | 0xFFFF0000);
        parcel.writeInt(0);
        int start = parcel.dataPosition();
        parcel.writeString(value);
        int end = parcel.dataPosition();
        parcel.setDataPosition(start - 4);
        parcel.writeInt(end - start);
        parcel.setDataPosition(end);
    }
}
