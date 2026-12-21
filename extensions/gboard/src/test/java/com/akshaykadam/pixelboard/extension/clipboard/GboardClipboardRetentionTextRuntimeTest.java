package com.akshaykadam.pixelboard.extension.clipboard;

import static org.junit.Assert.assertEquals;

import android.content.Context;
import android.preference.PreferenceManager;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.RuntimeEnvironment;
import org.robolectric.annotation.Config;

@RunWith(RobolectricTestRunner.class)
@Config(sdk = 35)
public class GboardClipboardRetentionTextRuntimeTest {
    private Context context;

    @Before
    public void setUp() {
        context = RuntimeEnvironment.getApplication();
        gboardPreferences().edit().clear().commit();
    }

    @Test
    public void unsetRetentionIsTheAdvertised48Hours() {
        assertEquals("48", GboardClipboardHistorySettings.DEFAULT_DURATION);
        assertEquals("48", GboardClipboardHistorySettings.readGboardDuration(context));
    }

    @Test
    public void retentionIsReadFromGboardsDeviceProtectedPreferences() {
        setRetention("24");
        assertEquals("24", GboardClipboardHistorySettings.readGboardDuration(context));

        // Legacy/stock values outside 24/48 sanitize to the 48-hour default.
        setRetention("720");
        assertEquals("48", GboardClipboardHistorySettings.readGboardDuration(context));

        setRetention("1");
        assertEquals("48", GboardClipboardHistorySettings.readGboardDuration(context));
    }

    @Test
    public void legacyOneHourRetentionIsNormalizedAndSwapsGooglesTexts() {
        setRetention("1");

        assertEquals(GboardClipboardRetentionTextRuntime.DESCRIPTION,
                GboardClipboardRetentionTextRuntime.resolveText(
                        GboardClipboardRetentionTextRuntime.INTRO_CARD));
        assertEquals(GboardClipboardRetentionTextRuntime.DESCRIPTION,
                GboardClipboardRetentionTextRuntime.resolveText(
                        GboardClipboardRetentionTextRuntime.EMPTY_SUBTITLE));

        // 18.6.3 texts
        assertEquals(GboardClipboardRetentionTextRuntime.DESCRIPTION_1863,
                GboardClipboardRetentionTextRuntime.resolveText(
                        GboardClipboardRetentionTextRuntime.INTRO_CARD_1863));
        assertEquals(GboardClipboardRetentionTextRuntime.DESCRIPTION_1863,
                GboardClipboardRetentionTextRuntime.resolveText(
                        GboardClipboardRetentionTextRuntime.EMPTY_SUBTITLE_1863));
    }

    @Test
    public void otherRetentionsSwapTheOneHourTexts() {
        setRetention("24");

        assertEquals(GboardClipboardRetentionTextRuntime.DESCRIPTION,
                GboardClipboardRetentionTextRuntime.resolveText(
                        GboardClipboardRetentionTextRuntime.INTRO_CARD));
        assertEquals(GboardClipboardRetentionTextRuntime.DESCRIPTION,
                GboardClipboardRetentionTextRuntime.resolveText(
                        GboardClipboardRetentionTextRuntime.EMPTY_SUBTITLE));
        // Without the patched-in tips (as in this test app), Google's tip stays.
        assertEquals(GboardClipboardRetentionTextRuntime.PIN_TIP,
                GboardClipboardRetentionTextRuntime.resolveText(
                        GboardClipboardRetentionTextRuntime.PIN_TIP));

        // 18.6.3 texts swapped
        assertEquals(GboardClipboardRetentionTextRuntime.DESCRIPTION_1863,
                GboardClipboardRetentionTextRuntime.resolveText(
                        GboardClipboardRetentionTextRuntime.INTRO_CARD_1863));
        assertEquals(GboardClipboardRetentionTextRuntime.DESCRIPTION_1863,
                GboardClipboardRetentionTextRuntime.resolveText(
                        GboardClipboardRetentionTextRuntime.EMPTY_SUBTITLE_1863));
        assertEquals(GboardClipboardRetentionTextRuntime.PIN_TIP_1863,
                GboardClipboardRetentionTextRuntime.resolveText(
                        GboardClipboardRetentionTextRuntime.PIN_TIP_1863));
        assertEquals(0x7f140000, GboardClipboardRetentionTextRuntime.resolveText(0x7f140000));
    }

    @Test
    public void pinTipNamesTheChosenDuration() {
        assertEquals("pixelboard_clipboard_pin_tip_24h",
                GboardClipboardRetentionTextRuntime.pinTipName("24"));
        assertEquals("pixelboard_clipboard_pin_tip_48h",
                GboardClipboardRetentionTextRuntime.pinTipName("48"));
        // Unknown/legacy values sanitize to the 48-hour default.
        assertEquals("pixelboard_clipboard_pin_tip_48h",
                GboardClipboardRetentionTextRuntime.pinTipName("876000"));
        assertEquals("pixelboard_clipboard_pin_tip_48h",
                GboardClipboardRetentionTextRuntime.pinTipName("1"));
    }

    private void setRetention(String hours) {
        gboardPreferences().edit()
                .putString(GboardClipboardHistorySettings.GBOARD_NATIVE_PREF_KEY, hours)
                .commit();
    }

    private android.content.SharedPreferences gboardPreferences() {
        return PreferenceManager.getDefaultSharedPreferences(
                context.createDeviceProtectedStorageContext());
    }
}
