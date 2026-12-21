package dev.jason.gboardpatches.extension.settings;

import android.content.Context;

import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.RuntimeEnvironment;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;

import dev.jason.gboardpatches.extension.R;

@RunWith(RobolectricTestRunner.class)
public final class GboardSettingsTextTest {
    @Test
    public void nullContextRemainsSafeForStaticFeatureInitialization() {
        Assert.assertEquals("Search settings", GboardSettingsText.get(
                null, R.string.gboard_patches_search_title));
    }

    @Test
    public void runtimeTextIgnoresStoredLanguagePreferenceAndResetsIt() {
        Context context = RuntimeEnvironment.getApplication();
        GboardPatchesSettings.preferences(context).edit()
                .putString(GboardPatchesSettings.PREF_KEY_SETTINGS_UI_LANGUAGE,
                        "zh-Hant")
                .commit();

        // Settings UI language is forced to the system locale; the stored
        // selector preference is ignored and cleared on read.
        Assert.assertEquals(GboardSettingsLocaleManager.LANGUAGE_SYSTEM,
                GboardSettingsLocaleManager.readLanguagePreference(context));
        Assert.assertFalse(GboardPatchesSettings.preferences(context)
                .contains(GboardPatchesSettings.PREF_KEY_SETTINGS_UI_LANGUAGE));
    }

    @Test
    public void authoritativeCopyResolvesEnglishWithoutCallerFallback() {
        Assert.assertEquals(
                "Search settings",
                GboardSettingsText.resolveStableTextForTesting(
                        R.string.gboard_patches_search_title,
                        "en"));
        // Unsupported locales fall back to the packaged English copy.
        Assert.assertEquals(
                "Search settings",
                GboardSettingsText.resolveStableTextForTesting(
                        R.string.gboard_patches_search_title,
                        "zh-Hant"));
    }

    @Test
    public void localeNormalizationAndFormattingStayBehindTheSeam() {
        Assert.assertEquals(
                "English: Traditional Chinese",
                GboardSettingsText.resolveStableTextForTesting(
                        R.string.gboard_patches_search_english_match,
                        "zh-TW",
                        "Traditional Chinese"));
        Assert.assertEquals(
                "English: English",
                GboardSettingsText.resolveStableTextForTesting(
                        R.string.gboard_patches_search_english_match,
                        "th-TH",
                        "English"));
    }

    @Test
    public void authorityEliminatesLegacyCallerFallbackDrift() {
        Assert.assertEquals(
                "",
                GboardSettingsText.resolveStableTextForTesting(
                        R.string.gboard_patches_group_keyboard_header_summary,
                        "en"));
        Assert.assertEquals(
                "Controls Gboard AI Writing Tools availability, keyboard support, "
                        + "and backend routing.",
                GboardSettingsText.resolveStableTextForTesting(
                        R.string.gboard_patches_ai_writing_tools_summary,
                        "en"));
    }

    @Test
    public void quantityProjectionUsesTheSameLocaleAuthority() {
        Assert.assertEquals(
                "1 result",
                GboardSettingsText.resolveStableQuantityForTesting(
                        R.plurals.gboard_patches_search_results,
                        "en",
                        1));
        Assert.assertEquals(
                "2 results",
                GboardSettingsText.resolveStableQuantityForTesting(
                        R.plurals.gboard_patches_search_results,
                        "en",
                        2));
        Assert.assertEquals(
                "2 results",
                GboardSettingsText.resolveStableQuantityForTesting(
                        R.plurals.gboard_patches_search_results,
                        "zh-Hant",
                        2));
    }

    @Test
    public void everyGeneratedSettingsStringHasEnglishCoverage()
            throws Exception {
        for (Field field : R.string.class.getDeclaredFields()) {
            if (!Modifier.isStatic(field.getModifiers()) || field.getType() != int.class) {
                continue;
            }
            int resId = field.getInt(null);
            Assert.assertNotNull(
                    field.getName() + " missing English settings text",
                    GboardSettingsText.resolveStableTextForTesting(resId, "en"));
        }
    }
}
