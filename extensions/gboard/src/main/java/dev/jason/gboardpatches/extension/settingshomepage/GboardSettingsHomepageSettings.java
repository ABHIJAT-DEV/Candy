package dev.jason.gboardpatches.extension.settingshomepage;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;

/**
 * The new Gboard settings homepage is always forced. Any stored mode and the
 * legacy crash-recovery / trial guard state from the removed Settings Style
 * selector are ignored and cleared on first read.
 */
public final class GboardSettingsHomepageSettings {
    private static final String TAG = "GboardPatches";
    public static final String PREF_FILE = "gboard_settings_homepage";
    public static final String PREF_KEY_MODE = "pref_settings_homepage_mode";
    public static final String MODE_FORCE_NEW = "force_new";

    // Legacy keys written by the removed Settings Style selector; cleared so a
    // stale guard or trial can never push the homepage back to legacy.
    private static final String[] LEGACY_GUARD_KEYS = {
            "pref_settings_homepage_force_new_guard_pending",
            "pref_settings_homepage_force_new_guard_pending_at",
            "pref_settings_homepage_force_new_guard_recovered",
            "pref_settings_homepage_force_new_trial_armed",
            "pref_settings_homepage_force_new_trial_expires_at",
            "pref_settings_homepage_force_new_trial_expired",
    };

    private GboardSettingsHomepageSettings() {
    }

    public static SharedPreferences preferences(Context context) {
        Context applicationContext = context.getApplicationContext();
        Context lookupContext = applicationContext != null ? applicationContext : context;
        return lookupContext.getSharedPreferences(PREF_FILE, Context.MODE_PRIVATE);
    }

    public static void ensureDefaults(Context context) {
        if (context == null) {
            return;
        }
        ensureDefaults(preferences(context));
    }

    public static void ensureDefaults(SharedPreferences preferences) {
        readModeAndEnsureDefaults(preferences);
    }

    public static String readMode(Context context) {
        if (context == null) {
            return MODE_FORCE_NEW;
        }
        return readModeAndEnsureDefaults(preferences(context));
    }

    public static String readMode(SharedPreferences preferences) {
        return readModeAndEnsureDefaults(preferences);
    }

    static String readModeAndEnsureDefaults(SharedPreferences preferences) {
        if (preferences != null) {
            SharedPreferences.Editor editor = null;
            if (!MODE_FORCE_NEW.equals(preferences.getString(PREF_KEY_MODE, null))) {
                editor = preferences.edit().putString(PREF_KEY_MODE, MODE_FORCE_NEW);
            }
            for (String key : LEGACY_GUARD_KEYS) {
                if (preferences.contains(key)) {
                    if (editor == null) {
                        editor = preferences.edit();
                    }
                    editor.remove(key);
                }
            }
            if (editor != null) {
                editor.apply();
            }
        }
        return MODE_FORCE_NEW;
    }

    public static void writeMode(Context context, String mode) {
        // The mode is no longer selectable; always persist force-new.
        if (context != null) {
            readModeAndEnsureDefaults(preferences(context));
        }
    }

    public static boolean isCurrentHomepageNew(Context context) {
        if (context != null) {
            ensureDefaults(context);
        }
        return true;
    }

    static boolean resolveForceNewSettingsStyle(Context context,
            SharedPreferences preferences) {
        readModeAndEnsureDefaults(preferences);
        return true;
    }

    public static void recoverForceNewFailure(Context context, String reason,
            Throwable throwable) {
        // No legacy fallback: the new homepage stays forced; only log.
        if (throwable != null) {
            Log.w(TAG, reason, throwable);
        } else {
            Log.w(TAG, reason);
        }
    }

    static void recoverForceNewPolicyFailure(Context context, SharedPreferences preferences,
            String reason, Throwable throwable) {
        recoverForceNewFailure(context, reason, throwable);
    }
}
