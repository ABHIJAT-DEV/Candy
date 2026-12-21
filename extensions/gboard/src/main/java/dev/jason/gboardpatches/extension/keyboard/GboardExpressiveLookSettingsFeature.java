/**
 * PixelBoard - Gboard Enhancement Mod
 *
 * Maintained and customized by Akshay Kadam (@Akshayykadam)
 * Repository: https://github.com/Akshayykadam/PixelBoard
 * Licensed under the GNU General Public License v3.0 (GPLv3)
 *
 * Settings screen adapted to Candy's per-feature settings tree; the two
 * toggles and their summaries are PixelBoard's "UI & Keyboard" rows.
 */
package dev.jason.gboardpatches.extension.keyboard;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import dev.jason.gboardpatches.extension.R;
import dev.jason.gboardpatches.extension.settings.GboardExpressiveLookSettings;
import dev.jason.gboardpatches.extension.settings.GboardPatchesFeatureAvailability;
import dev.jason.gboardpatches.extension.settings.GboardPatchesSettingsContract;
import dev.jason.gboardpatches.extension.settings.GboardRoundedKeysSettings;
import dev.jason.gboardpatches.extension.settings.GboardSettingsText;

public final class GboardExpressiveLookSettingsFeature
        implements GboardPatchesSettingsContract.Feature {
    private static final String TAG = "GboardPatches";
    private final String headerBadge;
    private final String entryTitle;
    private final String entrySummary;
    private final String errorTitle;
    private final String errorSummary;
    private final String keyBounceTitle;
    private final String keyBounceSummary;
    private final String sectionUiKeyboard;

    public GboardExpressiveLookSettingsFeature(Context context) {
        headerBadge = GboardSettingsText.get(context, R.string.gboard_patches_header_badge);
        entryTitle = GboardSettingsText.get(context,
                R.string.gboard_patches_expressive_look_title);
        entrySummary = GboardSettingsText.get(context,
                R.string.gboard_patches_expressive_look_summary);
        errorTitle = GboardSettingsText.get(context,
                R.string.gboard_patches_expressive_look_error_title);
        errorSummary = GboardSettingsText.get(context,
                R.string.gboard_patches_expressive_look_error_summary);
        keyBounceTitle = GboardSettingsText.get(context,
                R.string.gboard_patches_key_bounce_title);
        keyBounceSummary = GboardSettingsText.get(context,
                R.string.gboard_patches_key_bounce_summary);
        sectionUiKeyboard = GboardSettingsText.get(context,
                R.string.gboard_patches_section_ui_keyboard);
    }

    @Override
    public String getEntryTitle() {
        return entryTitle;
    }

    @Override
    public String getEntrySummary() {
        return entrySummary;
    }

    @Override
    public boolean isAvailable(Context context) {
        return GboardPatchesFeatureAvailability.hasFeature(
                context,
                GboardPatchesFeatureAvailability.FEATURE_EXPRESSIVE_LOOK);
    }

    @Override
    public GboardPatchesSettingsContract.Screen buildScreen(
            GboardPatchesSettingsContract.FeatureHost host) {
        try {
            if (host == null || host.getContext() == null) {
                return buildErrorScreen();
            }
            Context context = host.getContext();
            SharedPreferences preferences =
                    GboardExpressiveLookSettings.preferences(context);
            GboardExpressiveLookSettings.ensureDefaults(preferences);

            boolean expressiveLookEnabled =
                    GboardExpressiveLookSettings.readEnabled(preferences);
            boolean keyBounceEnabled =
                    GboardExpressiveLookSettings.readKeyBounceEnabled(preferences);

            List<GboardPatchesSettingsContract.Row> uiRows =
                    new ArrayList<GboardPatchesSettingsContract.Row>();
            uiRows.add(new GboardPatchesSettingsContract.ToggleRow(
                    entryTitle,
                    entrySummary,
                    true,
                    expressiveLookEnabled,
                    value -> {
                        if (GboardExpressiveLookSettings.writeEnabled(preferences, value)) {
                            GboardRoundedKeysSettings.applyToGboardPreferences(context, value);
                            GboardPatchesSettingsContract.refresh(host);
                        }
                    }));
            uiRows.add(new GboardPatchesSettingsContract.ToggleRow(
                    keyBounceTitle,
                    keyBounceSummary,
                    expressiveLookEnabled,
                    keyBounceEnabled,
                    value -> {
                        if (GboardExpressiveLookSettings.writeKeyBounceEnabled(
                                preferences, value)) {
                            GboardPatchesSettingsContract.refresh(host);
                        }
                    }));

            return new GboardPatchesSettingsContract.Screen(
                    entryTitle,
                    headerBadge,
                    entryTitle,
                    "",
                    Collections.emptyList(),
                    Collections.singletonList(new GboardPatchesSettingsContract.Section(
                            sectionUiKeyboard,
                            uiRows)),
                    GboardPatchesSettingsContract.RefreshPolicy.none(),
                    GboardPatchesSettingsContract.PanelStyle.FLAT);
        } catch (Throwable throwable) {
            Log.w(TAG, "Failed to render expressive look settings screen", throwable);
            return buildErrorScreen();
        }
    }

    private GboardPatchesSettingsContract.Screen buildErrorScreen() {
        List<GboardPatchesSettingsContract.StatusBlock> statusBlocks =
                new ArrayList<GboardPatchesSettingsContract.StatusBlock>();
        statusBlocks.add(new GboardPatchesSettingsContract.StatusBlock(
                errorTitle,
                errorSummary,
                GboardPatchesSettingsContract.StatusTone.WARNING));
        return new GboardPatchesSettingsContract.Screen(
                entryTitle,
                headerBadge,
                entryTitle,
                "",
                statusBlocks,
                Collections.emptyList());
    }
}
