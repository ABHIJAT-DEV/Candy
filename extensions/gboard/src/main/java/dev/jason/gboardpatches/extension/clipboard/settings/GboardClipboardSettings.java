package dev.jason.gboardpatches.extension.clipboard;

import android.content.Context;
import android.content.SharedPreferences;

public final class GboardClipboardSettings {
    public static final long MINUTE_MS = 60_000L;
    public static final long HOUR_MS = 60L * MINUTE_MS;
    public static final long TTL_24_HOURS_MS = 24L * HOUR_MS;
    public static final long TTL_48_HOURS_MS = 48L * HOUR_MS;
    public static final int MAX_COUNT_TEN = 10;
    public static final int MAX_COUNT_ONE_HUNDRED = 100;
    public static final int INFINITE_MAX_COUNT = -1;
    public static final int CLIPBOARD_COLUMN_COUNT_MIN = 1;
    public static final int CLIPBOARD_COLUMN_COUNT_MAX = 10;
    public static final int CLIPBOARD_COLUMN_COUNT_TWO = 2;
    public static final int CLIPBOARD_CONTENT_MAX_LINES_STOCK = 5;
    public static final String CLIPBOARD_ORDER_INDEX_MODE_NEWEST_FIRST = "newest_first";
    public static final String CLIPBOARD_ORDER_INDEX_MODE_OLDEST_FIRST = "oldest_first";
    public static final String PREF_VALUE_CUSTOM = "custom";

    public static final String PREF_FILE = GboardClipboardRuntime.SETTINGS_PREF_FILE;
    public static final String LEGACY_PREF_FILE = GboardClipboardRuntime.LEGACY_SETTINGS_PREF_FILE;

    static final String PREF_KEY_SELECT_ALL = "pref_clipboard_select_unpinned_enabled";
    static final String PREF_KEY_EXCLUDE_PINNED = "pref_clipboard_exclude_pinned";

    public static final String PREF_KEY_CLIPBOARD_ENABLED = "pref_clipboard_enabled";
    public static final String PREF_KEY_CLIPBOARD_SHOW_SENSITIVE_CONTENT =
            "pref_clipboard_show_sensitive_content";
    public static final String PREF_KEY_CLIPBOARD_CARD_PREVIEW_LIMIT_ENABLED =
            "pref_clipboard_card_preview_limit_enabled";
    public static final String PREF_KEY_CLIPBOARD_TTL_MS = "pref_clipboard_ttl_ms";
    public static final String PREF_KEY_CLIPBOARD_MAX_COUNT = "pref_clipboard_max_count";
    public static final String PREF_KEY_CLIPBOARD_MAX_COUNT_CUSTOM =
            "pref_clipboard_max_count_custom";

    // Metadata and layout have no settings rows; these defaults are baked in
    // and the readers below ignore any values stored by older builds.
    public static final boolean DEFAULT_CLIPBOARD_ENABLED = true;
    public static final boolean DEFAULT_CLIPBOARD_SHOW_COUNTDOWN = true;
    public static final boolean DEFAULT_CLIPBOARD_SHOW_CREATION_TIME = false;
    public static final boolean DEFAULT_CLIPBOARD_SHOW_ORDER_INDEX = true;
    public static final boolean DEFAULT_CLIPBOARD_SHOW_SENSITIVE_CONTENT = false;
    public static final boolean DEFAULT_CLIPBOARD_CARD_PREVIEW_LIMIT_ENABLED = false;
    public static final String DEFAULT_CLIPBOARD_ORDER_INDEX_MODE =
            CLIPBOARD_ORDER_INDEX_MODE_NEWEST_FIRST;
    public static final int DEFAULT_CLIPBOARD_COLUMN_COUNT = CLIPBOARD_COLUMN_COUNT_TWO;
    public static final long DEFAULT_CLIPBOARD_TTL_MS = TTL_48_HOURS_MS;
    public static final int DEFAULT_CLIPBOARD_MAX_COUNT = MAX_COUNT_ONE_HUNDRED;
    public static final int DEFAULT_CLIPBOARD_CONTENT_MAX_LINES =
            CLIPBOARD_CONTENT_MAX_LINES_STOCK;
    public static final int DEFAULT_CLIPBOARD_MAX_COUNT_CUSTOM = MAX_COUNT_ONE_HUNDRED;

    private GboardClipboardSettings() {
    }

    public static SharedPreferences preferences(Context context) {
        migrateLegacyPreferences(context);
        return context.getSharedPreferences(PREF_FILE, Context.MODE_PRIVATE);
    }

    public static void ensureDefaults(Context context) {
        if (context == null) {
            return;
        }
        ensureDefaults(preferences(context));
    }

    public static void ensureDefaults(SharedPreferences preferences) {
        SharedPreferences.Editor editor = null;
        editor = putBooleanPreferenceIfMissing(editor, preferences,
                PREF_KEY_CLIPBOARD_ENABLED,
                DEFAULT_CLIPBOARD_ENABLED);
        editor = putBooleanPreferenceIfMissing(editor, preferences,
                PREF_KEY_CLIPBOARD_SHOW_SENSITIVE_CONTENT,
                DEFAULT_CLIPBOARD_SHOW_SENSITIVE_CONTENT);
        editor = putBooleanPreferenceIfMissing(editor, preferences,
                PREF_KEY_CLIPBOARD_CARD_PREVIEW_LIMIT_ENABLED,
                DEFAULT_CLIPBOARD_CARD_PREVIEW_LIMIT_ENABLED);
        editor = putStringPreferenceIfMissing(editor, preferences,
                PREF_KEY_CLIPBOARD_TTL_MS,
                Long.toString(DEFAULT_CLIPBOARD_TTL_MS));
        editor = putStringPreferenceIfMissing(editor, preferences,
                PREF_KEY_CLIPBOARD_MAX_COUNT,
                Integer.toString(DEFAULT_CLIPBOARD_MAX_COUNT));
        editor = putIntPreferenceIfMissing(editor, preferences,
                PREF_KEY_CLIPBOARD_MAX_COUNT_CUSTOM,
                DEFAULT_CLIPBOARD_MAX_COUNT_CUSTOM);
        editor = normalizeStoredValues(preferences, editor);
        if (editor != null) {
            editor.apply();
        }
    }

    public static boolean readClipboardEnabled(Context context) {
        SharedPreferences preferences = preferences(context);
        ensureDefaults(preferences);
        return readClipboardEnabled(preferences);
    }

    static boolean readSelectAll(SharedPreferences preferences) {
        return readBooleanPreference(preferences, PREF_KEY_SELECT_ALL, false);
    }

    static boolean readExcludePinned(SharedPreferences preferences) {
        return readBooleanPreference(preferences, PREF_KEY_EXCLUDE_PINNED, false);
    }

    public static boolean readClipboardEnabled(SharedPreferences preferences) {
        return readBooleanPreference(preferences, PREF_KEY_CLIPBOARD_ENABLED,
                DEFAULT_CLIPBOARD_ENABLED);
    }

    public static boolean readClipboardShowCountdown(Context context) {
        SharedPreferences preferences = preferences(context);
        ensureDefaults(preferences);
        return readClipboardShowCountdown(preferences);
    }

    public static boolean readClipboardShowCountdown(SharedPreferences preferences) {
        return DEFAULT_CLIPBOARD_SHOW_COUNTDOWN;
    }

    public static boolean readClipboardShowCreationTime(Context context) {
        SharedPreferences preferences = preferences(context);
        ensureDefaults(preferences);
        return readClipboardShowCreationTime(preferences);
    }

    public static boolean readClipboardShowCreationTime(SharedPreferences preferences) {
        return DEFAULT_CLIPBOARD_SHOW_CREATION_TIME;
    }

    public static boolean readClipboardShowOrderIndex(Context context) {
        SharedPreferences preferences = preferences(context);
        ensureDefaults(preferences);
        return readClipboardShowOrderIndex(preferences);
    }

    public static boolean readClipboardShowOrderIndex(SharedPreferences preferences) {
        return DEFAULT_CLIPBOARD_SHOW_ORDER_INDEX;
    }

    public static boolean readClipboardShowSensitiveContent(Context context) {
        SharedPreferences preferences = preferences(context);
        ensureDefaults(preferences);
        return readClipboardShowSensitiveContent(preferences);
    }

    public static boolean readClipboardShowSensitiveContent(
            SharedPreferences preferences) {
        return readBooleanPreference(
                preferences,
                PREF_KEY_CLIPBOARD_SHOW_SENSITIVE_CONTENT,
                DEFAULT_CLIPBOARD_SHOW_SENSITIVE_CONTENT);
    }

    public static boolean readClipboardCardPreviewLimitEnabled(Context context) {
        SharedPreferences preferences = preferences(context);
        ensureDefaults(preferences);
        return readClipboardCardPreviewLimitEnabled(preferences);
    }

    public static boolean readClipboardCardPreviewLimitEnabled(
            SharedPreferences preferences) {
        return readBooleanPreference(
                preferences,
                PREF_KEY_CLIPBOARD_CARD_PREVIEW_LIMIT_ENABLED,
                DEFAULT_CLIPBOARD_CARD_PREVIEW_LIMIT_ENABLED);
    }

    public static String readClipboardOrderIndexMode(Context context) {
        SharedPreferences preferences = preferences(context);
        ensureDefaults(preferences);
        return readClipboardOrderIndexMode(preferences);
    }

    public static String readClipboardOrderIndexMode(SharedPreferences preferences) {
        return DEFAULT_CLIPBOARD_ORDER_INDEX_MODE;
    }

    public static int readClipboardColumnCount(Context context) {
        SharedPreferences preferences = preferences(context);
        ensureDefaults(preferences);
        return readClipboardColumnCount(preferences);
    }

    public static int readClipboardColumnCount(SharedPreferences preferences) {
        return DEFAULT_CLIPBOARD_COLUMN_COUNT;
    }

    public static long readClipboardTtlMs(Context context) {
        SharedPreferences preferences = preferences(context);
        ensureDefaults(preferences);
        return readClipboardTtlMs(preferences);
    }

    public static int readClipboardMaxCount(Context context) {
        SharedPreferences preferences = preferences(context);
        ensureDefaults(preferences);
        return readClipboardMaxCount(preferences);
    }

    public static int readClipboardContentMaxLines(Context context) {
        SharedPreferences preferences = preferences(context);
        ensureDefaults(preferences);
        return readClipboardContentMaxLines(preferences);
    }

    public static long readClipboardTtlMs(SharedPreferences preferences) {
        return resolveClipboardTtlMs(preferences);
    }

    public static int readClipboardMaxCount(SharedPreferences preferences) {
        return resolveClipboardMaxCount(preferences);
    }

    public static int readClipboardContentMaxLines(SharedPreferences preferences) {
        return DEFAULT_CLIPBOARD_CONTENT_MAX_LINES;
    }

    public static int readClipboardMaxCountCustomValue(SharedPreferences preferences) {
        return sanitizePositiveInt(
                readIntPreference(preferences, PREF_KEY_CLIPBOARD_MAX_COUNT_CUSTOM,
                        DEFAULT_CLIPBOARD_MAX_COUNT_CUSTOM),
                DEFAULT_CLIPBOARD_MAX_COUNT_CUSTOM);
    }

    private static SharedPreferences.Editor putBooleanPreferenceIfMissing(
            SharedPreferences.Editor editor, SharedPreferences preferences, String key,
            boolean value) {
        if (preferences.contains(key)) {
            return editor;
        }
        SharedPreferences.Editor actualEditor = ensureEditor(editor, preferences);
        actualEditor.putBoolean(key, value);
        return actualEditor;
    }

    private static SharedPreferences.Editor putIntPreferenceIfMissing(
            SharedPreferences.Editor editor, SharedPreferences preferences, String key,
            int value) {
        if (preferences.contains(key)) {
            return editor;
        }
        SharedPreferences.Editor actualEditor = ensureEditor(editor, preferences);
        actualEditor.putInt(key, value);
        return actualEditor;
    }

    private static SharedPreferences.Editor putStringPreferenceIfMissing(
            SharedPreferences.Editor editor, SharedPreferences preferences, String key,
            String value) {
        if (preferences.contains(key)) {
            return editor;
        }
        SharedPreferences.Editor actualEditor = ensureEditor(editor, preferences);
        actualEditor.putString(key, value);
        return actualEditor;
    }

    private static SharedPreferences.Editor normalizeStoredValues(SharedPreferences preferences,
            SharedPreferences.Editor editor) {
        editor = normalizeClipboardTtlPreference(preferences, editor);
        editor = normalizeClipboardMaxCountPreference(preferences, editor);
        return editor;
    }

    private static SharedPreferences.Editor normalizeClipboardTtlPreference(
            SharedPreferences preferences, SharedPreferences.Editor editor) {
        // Retention is normalized to two presets: 24 hours or 48 hours
        // (the default). Any older stored value -- one minute, one hour,
        // a custom minute count, or infinite -- becomes 48 hours.
        Object rawValue = preferences.getAll().get(PREF_KEY_CLIPBOARD_TTL_MS);
        long ttlMs = parseLongPreferenceValue(rawValue, DEFAULT_CLIPBOARD_TTL_MS);
        long normalizedTtlMs = ttlMs == TTL_24_HOURS_MS
                ? TTL_24_HOURS_MS
                : DEFAULT_CLIPBOARD_TTL_MS;
        String normalizedSelection = Long.toString(normalizedTtlMs);
        if (!(rawValue instanceof String) || !normalizedSelection.equals(rawValue)) {
            editor = ensureEditor(editor, preferences);
            editor.putString(PREF_KEY_CLIPBOARD_TTL_MS, normalizedSelection);
        }
        return editor;
    }

    private static SharedPreferences.Editor normalizeClipboardMaxCountPreference(
            SharedPreferences preferences, SharedPreferences.Editor editor) {
        Object rawValue = preferences.getAll().get(PREF_KEY_CLIPBOARD_MAX_COUNT);
        String rawSelection = readSelectionValue(preferences,
                PREF_KEY_CLIPBOARD_MAX_COUNT,
                Integer.toString(DEFAULT_CLIPBOARD_MAX_COUNT));
        Object rawCustomValue = preferences.getAll().get(PREF_KEY_CLIPBOARD_MAX_COUNT_CUSTOM);
        int customCount = parseIntPreferenceValue(rawCustomValue,
                DEFAULT_CLIPBOARD_MAX_COUNT_CUSTOM);
        int sanitizedCustomCount = customCount > 0
                ? customCount
                : DEFAULT_CLIPBOARD_MAX_COUNT_CUSTOM;

        if (PREF_VALUE_CUSTOM.equals(rawSelection)) {
            if (!(rawValue instanceof String) || !PREF_VALUE_CUSTOM.equals(rawValue)) {
                editor = ensureEditor(editor, preferences);
                editor.putString(PREF_KEY_CLIPBOARD_MAX_COUNT, PREF_VALUE_CUSTOM);
            }
            if (customCount != sanitizedCustomCount) {
                editor = ensureEditor(editor, preferences);
                editor.putInt(PREF_KEY_CLIPBOARD_MAX_COUNT_CUSTOM, sanitizedCustomCount);
            }
            return editor;
        }

        int maxCount = parseIntPreferenceValue(rawValue, DEFAULT_CLIPBOARD_MAX_COUNT);
        if (maxCount > 0
                && maxCount != MAX_COUNT_TEN
                && maxCount != DEFAULT_CLIPBOARD_MAX_COUNT) {
            editor = ensureEditor(editor, preferences);
            editor.putString(PREF_KEY_CLIPBOARD_MAX_COUNT, PREF_VALUE_CUSTOM);
            editor.putInt(PREF_KEY_CLIPBOARD_MAX_COUNT_CUSTOM, maxCount);
            return editor;
        }

        int normalizedMaxCount = maxCount == INFINITE_MAX_COUNT
                || maxCount == MAX_COUNT_TEN
                || maxCount == DEFAULT_CLIPBOARD_MAX_COUNT
                ? maxCount
                : DEFAULT_CLIPBOARD_MAX_COUNT;
        String normalizedSelection = Integer.toString(normalizedMaxCount);
        if (!(rawValue instanceof String) || !normalizedSelection.equals(rawSelection)) {
            editor = ensureEditor(editor, preferences);
            editor.putString(PREF_KEY_CLIPBOARD_MAX_COUNT, normalizedSelection);
        }
        return editor;
    }

    private static SharedPreferences.Editor ensureEditor(SharedPreferences.Editor editor,
            SharedPreferences preferences) {
        return editor != null ? editor : preferences.edit();
    }

    private static boolean readBooleanPreference(SharedPreferences preferences, String key,
            boolean defaultValue) {
        Object value = preferences.getAll().get(key);
        if (value instanceof Boolean booleanValue) {
            return booleanValue.booleanValue();
        }
        if (value instanceof String stringValue) {
            return Boolean.parseBoolean(stringValue);
        }
        return defaultValue;
    }

    private static long resolveClipboardTtlMs(SharedPreferences preferences) {
        return sanitizeClipboardTtlMs(readLongPreference(preferences, PREF_KEY_CLIPBOARD_TTL_MS,
                DEFAULT_CLIPBOARD_TTL_MS));
    }

    private static int resolveClipboardMaxCount(SharedPreferences preferences) {
        String value = readStringPreference(preferences, PREF_KEY_CLIPBOARD_MAX_COUNT,
                Integer.toString(DEFAULT_CLIPBOARD_MAX_COUNT));
        if (PREF_VALUE_CUSTOM.equals(value)) {
            return readClipboardMaxCountCustomValue(preferences);
        }
        return sanitizeClipboardMaxCount(readIntPreference(preferences,
                PREF_KEY_CLIPBOARD_MAX_COUNT, DEFAULT_CLIPBOARD_MAX_COUNT));
    }

    private static long readLongPreference(SharedPreferences preferences, String key,
            long defaultValue) {
        Object value = preferences.getAll().get(key);
        if (value instanceof Number number) {
            return number.longValue();
        }
        if (value instanceof String stringValue) {
            try {
                return Long.parseLong(stringValue);
            } catch (NumberFormatException ignored) {
                return defaultValue;
            }
        }
        return defaultValue;
    }

    private static int readIntPreference(SharedPreferences preferences, String key,
            int defaultValue) {
        Object value = preferences.getAll().get(key);
        if (value instanceof Number number) {
            return number.intValue();
        }
        if (value instanceof String stringValue) {
            try {
                return Integer.parseInt(stringValue);
            } catch (NumberFormatException ignored) {
                return defaultValue;
            }
        }
        return defaultValue;
    }

    private static String readStringPreference(SharedPreferences preferences, String key,
            String defaultValue) {
        Object value = preferences.getAll().get(key);
        if (value instanceof String stringValue) {
            return stringValue;
        }
        if (value instanceof Number number) {
            return Long.toString(number.longValue());
        }
        if (value instanceof Boolean booleanValue) {
            return Boolean.toString(booleanValue.booleanValue());
        }
        return defaultValue;
    }

    private static String readSelectionValue(SharedPreferences preferences, String key,
            String defaultValue) {
        return readStringPreference(preferences, key, defaultValue);
    }

    private static long parseLongPreferenceValue(Object value, long defaultValue) {
        if (value instanceof Number number) {
            return number.longValue();
        }
        if (value instanceof String stringValue) {
            try {
                return Long.parseLong(stringValue);
            } catch (NumberFormatException ignored) {
                return defaultValue;
            }
        }
        return defaultValue;
    }

    private static int parseIntPreferenceValue(Object value, int defaultValue) {
        if (value instanceof Number number) {
            return number.intValue();
        }
        if (value instanceof String stringValue) {
            try {
                return Integer.parseInt(stringValue);
            } catch (NumberFormatException ignored) {
                return defaultValue;
            }
        }
        return defaultValue;
    }

    private static long sanitizeClipboardTtlMs(long ttlMs) {
        return ttlMs == TTL_24_HOURS_MS ? TTL_24_HOURS_MS : DEFAULT_CLIPBOARD_TTL_MS;
    }

    private static int sanitizeClipboardMaxCount(int maxCount) {
        if (maxCount == INFINITE_MAX_COUNT) {
            return maxCount;
        }
        return maxCount > 0 ? maxCount : DEFAULT_CLIPBOARD_MAX_COUNT;
    }

    private static int sanitizePositiveInt(int value, int defaultValue) {
        return value > 0 ? value : defaultValue;
    }

    private static void migrateLegacyPreferences(Context context) {
        if (context == null) {
            return;
        }
        SharedPreferences currentPreferences =
                context.getSharedPreferences(PREF_FILE, Context.MODE_PRIVATE);
        SharedPreferences legacyPreferences =
                context.getSharedPreferences(LEGACY_PREF_FILE, Context.MODE_PRIVATE);
        if (legacyPreferences.getAll().isEmpty()) {
            return;
        }

        SharedPreferences.Editor editor = null;
        for (java.util.Map.Entry<String, ?> entry : legacyPreferences.getAll().entrySet()) {
            String key = entry.getKey();
            if (currentPreferences.contains(key)) {
                continue;
            }
            Object value = entry.getValue();
            if (editor == null) {
                editor = currentPreferences.edit();
            }
            if (value instanceof String) {
                editor.putString(key, (String) value);
            } else if (value instanceof Boolean) {
                editor.putBoolean(key, ((Boolean) value).booleanValue());
            } else if (value instanceof Integer) {
                editor.putInt(key, ((Integer) value).intValue());
            } else if (value instanceof Long) {
                editor.putLong(key, ((Long) value).longValue());
            } else if (value instanceof Float) {
                editor.putFloat(key, ((Float) value).floatValue());
            }
        }
        if (editor != null) {
            editor.apply();
        }
    }
}
