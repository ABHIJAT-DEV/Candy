package dev.jason.gboardpatches.extension.clipboard;

import android.content.Context;
import android.content.SharedPreferences;

import dev.jason.gboardpatches.extension.R;
import dev.jason.gboardpatches.extension.settings.GboardSettingsText;

final class GboardClipboardSettingsSupport {
    private GboardClipboardSettingsSupport() {
    }

    static String readSelectionValue(SharedPreferences preferences, String key,
            String defaultValue) {
        Object value = preferences.getAll().get(key);
        if (value instanceof String stringValue) {
            return stringValue;
        }
        if (value instanceof Number number) {
            return Long.toString(number.longValue());
        }
        return defaultValue;
    }

    static String formatCustomCountLabel(Context context, int count) {
        return GboardSettingsText.format(
                context,
                R.string.gboard_patches_custom_count_value,
                count);
    }
}
