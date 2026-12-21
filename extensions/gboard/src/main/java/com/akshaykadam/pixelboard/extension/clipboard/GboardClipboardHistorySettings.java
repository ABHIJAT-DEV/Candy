/**
 * PixelBoard - Gboard Enhancement Mod
 *
 * Maintained and customized by Akshay Kadam (@Akshayykadam)
 * Repository: https://github.com/Akshayykadam/PixelBoard
 * Licensed under the GNU General Public License v3.0 (GPLv3)
 */
package com.akshaykadam.pixelboard.extension.clipboard;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;

import com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettings;

/**
 * Settings model for the Clipboard History Duration preference.
 *
 * <p>Stores the user-selected clipboard history retention window in hours as a
 * numeric string, matching Gboard's native {@code clipboard_history_retention}
 * preference:</p>
 * <ul>
 *   <li>{@link #DURATION_24_HOURS} ("24") – 24 hours</li>
 *   <li>{@link #DURATION_48_HOURS} ("48") – 48 hours</li>
 * </ul>
 *
 * <p>Any other stored value (including Gboard's stock "1" and longer retentions
 * chosen before this normalization) sanitizes to the 48-hour default.</p>
 */
public final class GboardClipboardHistorySettings {

    /** SharedPreferences key for the clipboard history duration value. */
    public static final String PREF_KEY_HISTORY_DURATION = "clipboard_history_duration";
    public static final String GBOARD_NATIVE_PREF_KEY = "clipboard_history_retention";

    // Duration values in hours (matching Gboard's native slider entryValues)
    public static final String DURATION_24_HOURS = "24";
    public static final String DURATION_48_HOURS = "48";

    /** Default duration: 48 hours. */
    public static final String DEFAULT_DURATION = DURATION_48_HOURS;

    /** Duration in milliseconds for each token. */
    private static final long DURATION_MS_1_HOUR   = 60L * 60L * 1_000L;
    public static final long DURATION_MS_24_HOURS = 24L * DURATION_MS_1_HOUR;
    public static final long DURATION_MS_48_HOURS = 48L * DURATION_MS_1_HOUR;

    /** Ordered list of all valid duration values (matches slider step order). */
    public static final String[] ALL_DURATIONS = {
            DURATION_24_HOURS,
            DURATION_48_HOURS
    };

    private GboardClipboardHistorySettings() {
    }

    /**
     * Returns PixelBoard's shared preferences for clipboard history settings
     * (device-protected storage via {@link GboardPatchesSettings#preferences}).
     */
    public static SharedPreferences preferences(Context context) {
        return GboardPatchesSettings.preferences(context);
    }

    public static void ensureDefaults(SharedPreferences preferences) {
        if (preferences == null) {
            return;
        }
        try {
            String stored = preferences.getString(PREF_KEY_HISTORY_DURATION, null);
            String sanitized = sanitize(stored);
            if (!sanitized.equals(stored)) {
                preferences.edit()
                        .putString(PREF_KEY_HISTORY_DURATION, sanitized)
                        .apply();
            }
        } catch (ClassCastException ignored) {
            preferences.edit()
                    .putString(PREF_KEY_HISTORY_DURATION, DEFAULT_DURATION)
                    .apply();
        }
    }

    public static String readDuration(SharedPreferences preferences) {
        if (preferences == null) {
            return DEFAULT_DURATION;
        }
        try {
            return sanitize(preferences.getString(PREF_KEY_HISTORY_DURATION, DEFAULT_DURATION));
        } catch (ClassCastException ignored) {
            return DEFAULT_DURATION;
        }
    }

    public static boolean writeDuration(SharedPreferences preferences, String duration) {
        if (preferences == null) {
            return false;
        }
        try {
            return preferences.edit()
                    .putString(PREF_KEY_HISTORY_DURATION, sanitize(duration))
                    .commit();
        } catch (Throwable ignored) {
            return false;
        }
    }

    public static void syncToGboardPreferences(Context context, String duration) {
        if (context == null) return;
        try {
            SharedPreferences gboardPrefs = PreferenceManager.getDefaultSharedPreferences(context);
            if (gboardPrefs != null) {
                gboardPrefs.edit().putString(GBOARD_NATIVE_PREF_KEY, sanitize(duration)).apply();
            }
        } catch (Throwable ignored) {
        }
    }

    /**
     * Returns the retention Gboard uses. Until one is chosen that is {@link #DEFAULT_DURATION},
     * which GboardClipboardDefaultRetentionPatch makes Gboard's own fallback too.
     */
    public static String readGboardDuration(Context context) {
        try {
            SharedPreferences gboardPrefs = gboardPreferences(context);
            if (gboardPrefs != null) {
                return sanitize(gboardPrefs.getString(GBOARD_NATIVE_PREF_KEY, DEFAULT_DURATION));
            }
        } catch (Throwable ignored) {
        }
        return DEFAULT_DURATION;
    }

    /**
     * Gboard keeps its settings in the default preferences of device-protected storage, so
     * read and write them there.
     */
    static SharedPreferences gboardPreferences(Context context) {
        if (context == null) return null;
        Context storageContext = context.getApplicationContext() != null
                ? context.getApplicationContext()
                : context;
        if (!storageContext.isDeviceProtectedStorage()) {
            Context deviceProtected = storageContext.createDeviceProtectedStorageContext();
            if (deviceProtected != null) {
                storageContext = deviceProtected;
            }
        }
        return PreferenceManager.getDefaultSharedPreferences(storageContext);
    }

    private static volatile java.lang.reflect.Method currentApplication;

    /** The keyboard's application context, for hooks that are not handed one. */
    static Context applicationContext() {
        try {
            java.lang.reflect.Method method = currentApplication;
            if (method == null) {
                method = Class.forName("android.app.ActivityThread")
                        .getMethod("currentApplication");
                currentApplication = method;
            }
            Object application = method.invoke(null);
            return application instanceof Context ? (Context) application : null;
        } catch (Throwable ignored) {
            return null;
        }
    }

    /**
     * Converts the stored value into the corresponding duration in milliseconds.
     */
    public static long toMillis(String duration) {
        if (DURATION_24_HOURS.equals(sanitize(duration))) {
            return DURATION_MS_24_HOURS;
        }
        return DURATION_MS_48_HOURS;
    }

    /** Returns a valid token, falling back to the default if unrecognised. */
    public static String sanitize(String duration) {
        if (duration != null) {
            if ("24h".equals(duration)) return DURATION_24_HOURS;
            if ("48h".equals(duration)) return DURATION_48_HOURS;
            for (String valid : ALL_DURATIONS) {
                if (valid.equals(duration)) {
                    return duration;
                }
            }
        }
        return DEFAULT_DURATION;
    }
}
