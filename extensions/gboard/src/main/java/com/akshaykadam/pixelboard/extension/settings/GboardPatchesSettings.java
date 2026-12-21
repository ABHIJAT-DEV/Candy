package com.akshaykadam.pixelboard.extension.settings;

import android.content.Context;
import android.content.SharedPreferences;

public final class GboardPatchesSettings {
    public static final String PREF_FILE = "gboard_patches_settings";
    public static final String PREF_KEY_SETTINGS_UI_LANGUAGE =
            "pref_settings_ui_language";
    public static final String DEFAULT_SETTINGS_UI_LANGUAGE =
            GboardSettingsLocaleManager.LANGUAGE_SYSTEM;

    private GboardPatchesSettings() {
    }

    public static SharedPreferences preferences(Context context) {
        Context applicationContext = context == null ? null : context.getApplicationContext();
        Context lookupContext = applicationContext != null ? applicationContext : context;
        if (lookupContext == null) {
            throw new IllegalStateException("Context required for Gboard patch settings.");
        }
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.N) {
            try {
                if (!lookupContext.isDeviceProtectedStorage()) {
                    Context deContext = lookupContext.createDeviceProtectedStorageContext();
                    if (deContext != null) {
                        try {
                            deContext.moveSharedPreferencesFrom(lookupContext, PREF_FILE);
                        } catch (Throwable ignored) {
                            // May fail if credential storage is locked during Direct Boot before unlock.
                        }
                        lookupContext = deContext;
                    }
                }
            } catch (Throwable ignored) {
            }
        }
        return lookupContext.getSharedPreferences(PREF_FILE, Context.MODE_PRIVATE);
    }

    public static void ensureDefaults(Context context) {
        if (context == null) {
            return;
        }
        ensureDefaults(preferences(context));
        disableLegacyClipboardMetadata(context);
    }

    /**
     * Earlier GboardWu-based builds decorated clipboard cards with timer and
     * ordering-number lines, both default-on in their own pref files. This
     * bundle never shows them; force those legacy toggles off so leftover
     * data (or a patched-over APK still carrying that runtime) stays clean.
     */
    public static void disableLegacyClipboardMetadata(Context context) {
        if (context == null) {
            return;
        }
        String[] prefFiles = {"gboard_clipboard", "gboard_clipboard_retention"};
        String[] keys = {
                "pref_clipboard_show_countdown",
                "pref_clipboard_show_creation_time",
                "pref_clipboard_show_order_index",
        };
        Context applicationContext = context.getApplicationContext();
        Context base = applicationContext != null ? applicationContext : context;
        Context[] contexts = {base, null};
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.N) {
            try {
                contexts[1] = base.createDeviceProtectedStorageContext();
            } catch (Throwable ignored) {
            }
        }
        for (Context candidate : contexts) {
            if (candidate == null) {
                continue;
            }
            for (String prefFile : prefFiles) {
                try {
                    SharedPreferences legacy =
                            candidate.getSharedPreferences(prefFile, Context.MODE_PRIVATE);
                    SharedPreferences.Editor editor = legacy.edit();
                    for (String key : keys) {
                        editor.putBoolean(key, false);
                    }
                    editor.apply();
                } catch (Throwable ignored) {
                    // Best effort only; clean cards do not depend on this.
                }
            }
        }
    }

    public static void ensureDefaults(SharedPreferences preferences) {
        if (preferences == null) {
            return;
        }
        if (!preferences.contains(PREF_KEY_SETTINGS_UI_LANGUAGE)) {
            preferences.edit()
                    .putString(
                            PREF_KEY_SETTINGS_UI_LANGUAGE,
                            DEFAULT_SETTINGS_UI_LANGUAGE)
                    .apply();
        }
    }

    /**
     * Best-effort lookup of the running application {@link Context} for runtime hooks
     * that do not receive a {@link Context} argument.
     */
    public static Context resolveApplicationContext() {
        try {
            Object application = Class.forName("android.app.ActivityThread")
                    .getMethod("currentApplication")
                    .invoke(null);
            if (application instanceof Context) {
                return (Context) application;
            }
        } catch (Throwable ignored) {
        }
        try {
            Object application = Class.forName("android.app.AppGlobals")
                    .getMethod("getInitialApplication")
                    .invoke(null);
            if (application instanceof Context) {
                return (Context) application;
            }
        } catch (Throwable ignored) {
        }
        return null;
    }
}
