package dev.jason.gboardpatches.patches.gboard.registry

import app.morphe.patcher.patch.Compatibility
import app.morphe.patcher.patch.Patch
import app.morphe.patcher.patch.ResourcePatchBuilder
import app.morphe.patcher.patch.resourcePatch
import app.morphe.patcher.patch.stringOption
import com.google.gson.GsonBuilder
import com.google.gson.JsonObject
import dev.jason.gboardpatches.patches.gboard.features.advancedvoice.gboardAdvancedVoiceFeatureMarkerPatch
import dev.jason.gboardpatches.patches.gboard.features.bluetoothmicrophone.gboardBluetoothMicrophoneFeatureMarkerPatch
import dev.jason.gboardpatches.patches.gboard.features.bluetoothmicrophone.gboardBluetoothMicrophoneFlagValuePatch
import dev.jason.gboardpatches.patches.gboard.features.addsymbols.gboardCustomSymbolsFeatureMarkerPatch
import dev.jason.gboardpatches.patches.gboard.features.clipboard.gboardClipboardSelectAllPatch
import dev.jason.gboardpatches.patches.gboard.features.clipboard.gboardClipboardFeatureMarkerPatch
import dev.jason.gboardpatches.patches.gboard.features.clipboard.gboardClipboardAdapterTrimPatch
import dev.jason.gboardpatches.patches.gboard.features.clipboard.gboardClipboardColumnCountPatch
import dev.jason.gboardpatches.patches.gboard.features.clipboard.gboardClipboardItemBindPatch
import dev.jason.gboardpatches.patches.gboard.features.clipboard.gboardClipboardLoaderPatch
import dev.jason.gboardpatches.patches.gboard.features.clipboard.gboardClipboardPrunePatch
import dev.jason.gboardpatches.patches.gboard.features.clipboardcontentlimit.gboardClipboardContentLimitFeatureMarkerPatch
import dev.jason.gboardpatches.patches.gboard.features.clipboardcontentlimit.gboardClipboardContentLimitFlagValuePatch
import dev.jason.gboardpatches.patches.gboard.features.developeroptions.gboardDeveloperOptionsFeatureMarkerPatch
import dev.jason.gboardpatches.patches.gboard.features.emojikitchenbrowse.gboardEmojiKitchenBrowseFeatureMarkerPatch
import dev.jason.gboardpatches.patches.gboard.features.emojikitchenbrowse.gboardEmojiKitchenBrowseFlagValuePatch
import dev.jason.gboardpatches.patches.gboard.features.websearch.gboardFloatingWebSearchFeatureMarkerPatch
import dev.jason.gboardpatches.patches.gboard.features.websearch.gboardFloatingWebSearchManifestPatch
import dev.jason.gboardpatches.patches.gboard.features.englishqwerty.gboardEnglishUppercaseToggleFeatureMarkerPatch
import dev.jason.gboardpatches.patches.gboard.features.featureflags.gboardDeviceIntelligenceFeatureMarkerPatch
import dev.jason.gboardpatches.patches.gboard.features.featureflags.gboardDeviceIntelligenceFlagValuePatch
import dev.jason.gboardpatches.patches.gboard.features.featureflags.gboardGrammarCheckerFeatureMarkerPatch
import dev.jason.gboardpatches.patches.gboard.features.featureflags.gboardGrammarCheckerFlagValuePatch
import dev.jason.gboardpatches.patches.gboard.features.featureflags.gboardInlineSuggestionsFeatureMarkerPatch
import dev.jason.gboardpatches.patches.gboard.features.featureflags.gboardInlineSuggestionsFlagValuePatch
import dev.jason.gboardpatches.patches.gboard.features.featureflags.gboardKeyShapeSelectionFeatureMarkerPatch
import dev.jason.gboardpatches.patches.gboard.features.featureflags.gboardKeyShapeSelectionFlagValuePatch
import dev.jason.gboardpatches.patches.gboard.features.latinglobe.gboardLatinGlobeKeyIgnoreIntervalBytecodePatch
import dev.jason.gboardpatches.patches.gboard.features.latinglobe.gboardLatinGlobeKeyIgnoreIntervalFeatureMarkerPatch
import dev.jason.gboardpatches.patches.gboard.features.packagerename.applyGboardApplicationDisplayName
import dev.jason.gboardpatches.patches.gboard.features.packagerename.gboardPackageRenameResourcePatch
import dev.jason.gboardpatches.patches.gboard.features.packagerename.isValidGboardPackageName
import dev.jason.gboardpatches.patches.gboard.features.packagerename.isValidGboardAppDisplayName
import dev.jason.gboardpatches.patches.gboard.features.expressivelook.gboardExpressiveLookBytecodePatch
import dev.jason.gboardpatches.patches.gboard.features.expressivelook.gboardExpressiveLookFeatureMarkerPatch
import dev.jason.gboardpatches.patches.gboard.features.roundedkeyboard.gboardRoundedKeyboardFeatureMarkerPatch
import dev.jason.gboardpatches.patches.gboard.features.frostedglass.gboardFrostedGlassFeatureMarkerPatch
import dev.jason.gboardpatches.patches.gboard.features.frostedglass.gboardFrostedGlassLifecyclePatch
import dev.jason.gboardpatches.patches.gboard.features.settingshomepage.gboardSettingsHomepageBytecodePatch
import dev.jason.gboardpatches.patches.gboard.features.settingshomepage.gboardSettingsHomepageFeatureMarkerPatch
import dev.jason.gboardpatches.patches.gboard.features.splitkeyboard.gboardSplitKeyboardFeatureMarkerPatch
import dev.jason.gboardpatches.patches.gboard.features.splitkeyboard.gboardSplitKeyboardAccessPointPatch
import dev.jason.gboardpatches.patches.gboard.features.splitkeyboard.gboardSplitKeyboardModePatch
import dev.jason.gboardpatches.patches.gboard.features.swipedismiss.gboardSwipeDismissBytecodePatch
import dev.jason.gboardpatches.patches.gboard.features.swipedismiss.gboardSwipeDismissFeatureMarkerPatch
import dev.jason.gboardpatches.patches.gboard.features.writingtools.gboardAiWritingToolsFeatureMarkerPatch
import dev.jason.gboardpatches.patches.gboard.features.writingtools.gboardAiWritingToolsFlagValuePatch
import dev.jason.gboardpatches.patches.gboard.shared.gboardPatchesExtensionCarrierPatch
import dev.jason.gboardpatches.patches.gboard.shared.gboardPatchesSettingsPatch
import dev.jason.gboardpatches.patches.gboard.shared.accesspoint.gboardAccessPointContributionsPatch
import dev.jason.gboardpatches.patches.gboard.shared.generated.GboardTargetAdmission
import dev.jason.gboardpatches.patches.shared.Constants.COMPATIBILITY_GBOARD
import dev.jason.gboardpatches.patches.shared.Constants.GBOARD_DEFAULT_PATCHED_PACKAGE_NAME
import dev.jason.gboardpatches.patches.shared.Constants.GBOARD_PACKAGE_NAME

@Suppress("unused")
val gboardEmojiKitchenBrowsePatch = gboardPublicResourcePatch(
    featureId = "emoji_kitchen_browse",
    name = "Emoji Kitchen Browse",
    description = "Enable the Emoji Kitchen expand browse button.",
    default = true,
) {
    compatibleWith(COMPATIBILITY_GBOARD)
    dependsOn(
        gboardPatchesExtensionCarrierPatch,
        gboardEmojiKitchenBrowseFeatureMarkerPatch,
        gboardEmojiKitchenBrowseFlagValuePatch,
    )
}

private fun gboardPublicResourcePatch(
    featureId: String,
    name: String,
    description: String,
    default: Boolean,
    block: ResourcePatchBuilder.() -> Unit,
) = GboardTargetAdmission.admittedContributions(featureId).let { admitted ->
    resourcePatch(
        name = name.takeIf { admitted.isNotEmpty() },
        description = description,
        default = default,
    ) {
        if (admitted.isNotEmpty()) {
            block()
            GboardContributionWiring.wireAdmitted(featureId, admitted, this)
        }
    }
}

@Suppress("unused")
val gboardEnglishQwertySlideUppercaseTogglePatch = gboardPublicResourcePatch(
    featureId = "english_qwerty_up_flick_uppercase",
    name = "English QWERTY Up-Flick Uppercase",
    description = "Flick up on the English QWERTY keyboard to toggle uppercase and lowercase.",
    default = true
) {
    compatibleWith(COMPATIBILITY_GBOARD)

    dependsOn(
        gboardPatchesSettingsPatch,
        gboardEnglishUppercaseToggleFeatureMarkerPatch,
    )
}

@Suppress("unused")
val gboardFloatingWebSearchPatch = gboardPublicResourcePatch(
    featureId = "floating_web_search",
    name = "Floating Web Search",
    description = "Open a floating web page directly from Gboard to quickly search for the information you need.",
    default = true,
) {
    compatibleWith(COMPATIBILITY_GBOARD)

    dependsOn(
        gboardPatchesSettingsPatch,
        gboardFloatingWebSearchFeatureMarkerPatch,
        gboardFloatingWebSearchManifestPatch,
        gboardAccessPointContributionsPatch,
    )
}

@Suppress("unused")
val gboardSwipeDismissPatch = gboardPublicResourcePatch(
    featureId = "swipe_down_to_dismiss_keyboard",
    name = "Swipe Down to Dismiss Keyboard",
    description = "Swipe down from the suggestions or toolbar to close the keyboard.",
    default = true,
) {
    compatibleWith(COMPATIBILITY_GBOARD)

    dependsOn(
        gboardPatchesSettingsPatch,
        gboardSwipeDismissFeatureMarkerPatch,
        gboardSwipeDismissBytecodePatch,
    )
}

@Suppress("unused")
val gboardAdvancedVoiceTypingPatch = gboardPublicResourcePatch(
    featureId = "advanced_voice_typing",
    name = "Advanced Voice Typing",
    description = "Enable Advanced Voice Typing with automatic punctuation, and separately enable automatic punctuation for Traditional Chinese voice typing, which does not support Advanced Voice Typing.",
    default = true,
) {
    compatibleWith(COMPATIBILITY_GBOARD)

    dependsOn(
        gboardPatchesSettingsPatch,
        gboardAdvancedVoiceFeatureMarkerPatch,
    )
}

@Suppress("unused")
val gboardBluetoothMicrophonePatch = gboardPublicResourcePatch(
    featureId = "use_bluetooth_microphone",
    name = "Use Bluetooth Microphone",
    description = "Enable Voice typing -> Use Bluetooth microphone.",
    default = true,
) {
    compatibleWith(COMPATIBILITY_GBOARD)

    dependsOn(
        gboardPatchesSettingsPatch,
        gboardBluetoothMicrophoneFeatureMarkerPatch,
        gboardBluetoothMicrophoneFlagValuePatch,
    )
}

@Suppress("unused")
val gboardSplitKeyboardPatch = gboardPublicResourcePatch(
    featureId = "enable_split_keyboard",
    name = "Enable split keyboard",
    description = "Enable the split keyboard layout.",
    default = true,
) {
    compatibleWith(COMPATIBILITY_GBOARD)

    dependsOn(
        gboardPatchesSettingsPatch,
        gboardSplitKeyboardFeatureMarkerPatch,
        gboardSplitKeyboardAccessPointPatch,
        gboardSplitKeyboardModePatch,
    )
}

@Suppress("unused")
val gboardRoundedKeyboardPanelPatch = gboardPublicResourcePatch(
    featureId = "rounded_keyboard_panel",
    name = "Rounded Keyboard Panel",
    description = "Customize which corners of the keyboard panel are rounded, and set the top and bottom radii separately.",
    default = true,
) {
    compatibleWith(COMPATIBILITY_GBOARD)

    dependsOn(
        gboardPatchesSettingsPatch,
        gboardRoundedKeyboardFeatureMarkerPatch,
    )
}

@Suppress("unused")
val gboardExpressiveLookPatch = gboardPublicResourcePatch(
    featureId = "expressive_look",
    name = "Expressive Look",
    description = "Rounded top corners, sunburst toolbar buttons and key bounce animation (PixelBoard).",
    default = true,
) {
    compatibleWith(COMPATIBILITY_GBOARD)

    dependsOn(
        gboardPatchesSettingsPatch,
        gboardExpressiveLookFeatureMarkerPatch,
        gboardExpressiveLookBytecodePatch,
        // Phenotype flag forcing (rounded top/Belka keycaps) rides the
        // AI Writing Tools flag-value hook, as in PixelBoard.
        gboardAiWritingToolsFlagValuePatch,
    )
}

@Suppress("unused")
val gboardFrostedGlassPatch = gboardPublicResourcePatch(
    featureId = "frosted_glass",
    name = "Frosted Glass",
    description = "Add live background blur to the keyboard.",
    default = true,
) {
    compatibleWith(COMPATIBILITY_GBOARD)

    dependsOn(
        gboardPatchesSettingsPatch,
        gboardFrostedGlassFeatureMarkerPatch,
        gboardFrostedGlassLifecyclePatch,
    )
}

@Suppress("unused")
val gboardCustomSymbolsPatch = gboardPublicResourcePatch(
    featureId = "custom_symbols",
    name = "Custom Symbols",
    description = "Add a dedicated custom symbols tab and replace the long-press comma entry with a heart shortcut.",
    default = true
) {
    compatibleWith(COMPATIBILITY_GBOARD)

    dependsOn(
        gboardCustomSymbolsFeatureMarkerPatch,
    )
}

@Suppress("unused")
val gboardDeveloperOptionsPatch = gboardPublicResourcePatch(
    featureId = "developer_options",
    name = "Developer options",
    description = "Enable Developer options and the Flag Editor, allowing you to modify flag values.",
    default = true
) {
    compatibleWith(COMPATIBILITY_GBOARD)

    dependsOn(
        gboardPatchesSettingsPatch,
        gboardDeveloperOptionsFeatureMarkerPatch
    )
}

@Suppress("unused")
val gboardClipboardEnhancementsPatch = gboardPublicResourcePatch(
    featureId = "clipboard_enhancements",
    name = "Clipboard Enhancements",
    description = "Enhance clipboard retention time, item count limit, preview lines, countdown/creation time labels, order index, and column count.",
    default = true
) {
    compatibleWith(COMPATIBILITY_GBOARD)

    dependsOn(
        gboardPatchesSettingsPatch,
        gboardClipboardFeatureMarkerPatch,
        gboardClipboardLoaderPatch,
        gboardClipboardPrunePatch,
        gboardClipboardColumnCountPatch,
        gboardClipboardAdapterTrimPatch,
        gboardClipboardItemBindPatch,
        gboardClipboardSelectAllPatch
    )
}

@Suppress("unused")
val gboardClipboardContentLimitPatch = gboardPublicResourcePatch(
    featureId = "clipboard_custom_character_limit",
    name = "Clipboard Custom Character Limit",
    description = "Customize the maximum character count for each text clipboard item.",
    default = true
) {
    compatibleWith(COMPATIBILITY_GBOARD)

    dependsOn(
        gboardPatchesSettingsPatch,
        gboardClipboardContentLimitFeatureMarkerPatch,
        gboardClipboardContentLimitFlagValuePatch
    )
}

@Suppress("unused")
val gboardDeviceIntelligencePatch = gboardPublicResourcePatch(
    featureId = "enable_inline_autofill_suggestions",
    name = "Enable Inline Autofill Suggestions",
    description = "Enable Inline Autofill Suggestions",
    default = true
) {
    compatibleWith(COMPATIBILITY_GBOARD)

    dependsOn(
        gboardPatchesExtensionCarrierPatch,
        gboardDeviceIntelligenceFlagValuePatch,
        gboardDeviceIntelligenceFeatureMarkerPatch
    )
}

@Suppress("unused")
val gboardGrammarCheckerFlagPatch = gboardPublicResourcePatch(
    featureId = "grammar_checker",
    name = "Grammar Checker",
    description = "Enable Text correction > Grammar check.",
    default = true
) {
    compatibleWith(COMPATIBILITY_GBOARD)

    dependsOn(
        gboardPatchesExtensionCarrierPatch,
        gboardGrammarCheckerFlagValuePatch,
        gboardGrammarCheckerFeatureMarkerPatch
    )
}

@Suppress("unused")
val gboardInlineSuggestionsFlagPatch = gboardPublicResourcePatch(
    featureId = "inline_suggestions",
    name = "Inline Suggestions",
    description = "Enable Text correction > Smart Compose.",
    default = true
) {
    compatibleWith(COMPATIBILITY_GBOARD)

    dependsOn(
        gboardPatchesExtensionCarrierPatch,
        gboardInlineSuggestionsFlagValuePatch,
        gboardInlineSuggestionsFeatureMarkerPatch
    )
}

@Suppress("unused")
val gboardKeyShapeSelectionFlagPatch = gboardPublicResourcePatch(
    featureId = "key_shape_selection",
    name = "Key Shape Selection",
    description = "Enable Key shape in Theme details.",
    default = true
) {
    compatibleWith(COMPATIBILITY_GBOARD)

    dependsOn(
        gboardPatchesExtensionCarrierPatch,
        gboardKeyShapeSelectionFlagValuePatch,
        gboardKeyShapeSelectionFeatureMarkerPatch
    )
}

@Suppress("unused")
val gboardAiWritingToolsPatch = gboardPublicResourcePatch(
    featureId = "ai_writing_tools",
    name = "AI Writing Tools",
    description = "Enable AI writing tools with support for all languages.",
    default = true
) {
    compatibleWith(COMPATIBILITY_GBOARD)

    dependsOn(
        gboardPatchesSettingsPatch,
        gboardAiWritingToolsFeatureMarkerPatch,
        gboardAiWritingToolsFlagValuePatch,
    )
}

@Suppress("unused")
val gboardSettingsHomepagePatch = gboardPublicResourcePatch(
    featureId = "settings_homepage_override",
    name = "Settings Homepage Override",
    description = "Force the new Gboard settings homepage.",
    default = true
) {
    compatibleWith(COMPATIBILITY_GBOARD)

    dependsOn(
        gboardPatchesSettingsPatch,
        gboardSettingsHomepageFeatureMarkerPatch,
        gboardSettingsHomepageBytecodePatch
    )
}

@Suppress("unused")
val gboardLatinGlobeKeyIgnoreIntervalPatch = gboardPublicResourcePatch(
    featureId = "latin_globe_key_ignore_interval",
    name = "Latin Globe Key Ignore Interval",
    description = "Add an independent English globe key ignore interval override for post-typing language-switch delay.",
    default = true
) {
    compatibleWith(COMPATIBILITY_GBOARD)

    dependsOn(
        gboardPatchesSettingsPatch,
        gboardLatinGlobeKeyIgnoreIntervalFeatureMarkerPatch,
        gboardLatinGlobeKeyIgnoreIntervalBytecodePatch
    )
}

@Suppress("unused")
val gboardPackageRenamePatch = gboardPublicResourcePatch(
    featureId = "package_rename",
    name = "Package Rename",
    description = "Rename the package to a configurable name (default dev.jason.com...latin) and allow a " +
        "custom app name so it can be installed alongside the official Gboard.",
    default = true
) {
    compatibleWith(COMPATIBILITY_GBOARD)

    val appDisplayName = stringOption(
        key = "app_display_name",
        default = "GboardWu",
        values = linkedMapOf(
            "Gboard" to "Gboard",
            "Gboard Dev" to "Gboard Dev",
            "Gboard Patches" to "Gboard Patches",
            "Gboard Mod" to "Gboard Mod",
            "GboardWu" to "GboardWu",
        ),
        title = "App name",
        description = "",
        required = true,
    ) { value ->
        isValidGboardAppDisplayName(value)
    }

    val packageName = stringOption(
        key = "package_name",
        default = GBOARD_DEFAULT_PATCHED_PACKAGE_NAME,
        values = linkedMapOf(
            GBOARD_DEFAULT_PATCHED_PACKAGE_NAME to GBOARD_DEFAULT_PATCHED_PACKAGE_NAME,
            GBOARD_PACKAGE_NAME to GBOARD_PACKAGE_NAME,
        ),
        title = "Package name",
        description = "Must be a valid Android package name. Choosing the official package " +
            "com.google.android.inputmethod.latin changes only the app name and keeps the " +
            "package, so it cannot be installed alongside the official Gboard. " +
            "Packages renamed by other tools are not supported.",
        required = true,
    ) { value ->
        isValidGboardPackageName(value)
    }

    dependsOn(
        gboardPackageRenameResourcePatch { checkNotNull(packageName.value) }
    )

    finalize {
        applyGboardApplicationDisplayName(displayName = checkNotNull(appDisplayName.value))
    }
}

@Suppress("unused")
val gboardSignatureBypassPatch = gboardPublicResourcePatch(
    featureId = "add_gboard_signature_bypass",
    name = "Add Gboard Signature Bypass",
    description = "Bypass Gboard signature whitelist checks and force them to pass.",
    default = true
) {
    compatibleWith(COMPATIBILITY_GBOARD)
}

object GboardPublishedPatchCatalog {
    val morpheRegistrations: Set<Patch> = linkedSetOf(
        gboardEnglishQwertySlideUppercaseTogglePatch,
        gboardFloatingWebSearchPatch,
        gboardSwipeDismissPatch,
        gboardAdvancedVoiceTypingPatch,
        gboardBluetoothMicrophonePatch,
        gboardSplitKeyboardPatch,
        gboardRoundedKeyboardPanelPatch,
        gboardExpressiveLookPatch,
        gboardFrostedGlassPatch,
        gboardCustomSymbolsPatch,
        gboardDeveloperOptionsPatch,
        gboardClipboardEnhancementsPatch,
        gboardClipboardContentLimitPatch,
        gboardDeviceIntelligencePatch,
        gboardGrammarCheckerFlagPatch,
        gboardInlineSuggestionsFlagPatch,
        gboardKeyShapeSelectionFlagPatch,
        gboardEmojiKitchenBrowsePatch,
        gboardAiWritingToolsPatch,
        gboardSettingsHomepagePatch,
        gboardLatinGlobeKeyIgnoreIntervalPatch,
        gboardPackageRenamePatch,
        gboardSignatureBypassPatch,
    ).filterTo(linkedSetOf()) { patch -> patch.name != null }

    fun publishedInventory(version: String): String {
        val publishedPatches = morpheRegistrations.sortedBy { patch -> patch.name }.map { patch ->
            PublishedPatch(
                name = patch.name!!,
                description = patch.description,
                use = patch.default,
                dependencies = patch.dependencies.mapNotNull { dependency -> dependency.name }.sorted(),
                compatiblePackages = patch.compatibility?.mapNotNull { compatibility ->
                    compatibility.publishedPackageVersions()
                }?.toMap(),
                options = patch.options.values.map { option ->
                    PublishedPatch.Option(
                        key = option.key,
                        title = option.title,
                        description = option.description,
                        required = option.required,
                        type = option.type.toString(),
                        default = option.default,
                        values = option.values,
                    )
                },
            )
        }
        val gson = GsonBuilder()
            .serializeNulls()
            .disableHtmlEscaping()
            .setPrettyPrinting()
            .create()
        val inventory = JsonObject().apply {
            addProperty("version", version)
            add("patches", gson.toJsonTree(publishedPatches))
        }

        return gson.toJson(inventory) + "\n"
    }

    // Keeps the published package-to-versions shape that patcher 2.x no longer exposes:
    // stable targets win over experimental ones, and any version-less target means all versions.
    private fun Compatibility.publishedPackageVersions(): Pair<String, Set<String>?>? {
        val packageName = packageName ?: return null
        val listedTargets = targets.filter { target -> !target.isExperimental }.ifEmpty { targets }
        if (listedTargets.isEmpty() || listedTargets.any { target -> target.version == null }) {
            return packageName to null
        }
        return packageName to listedTargets.mapTo(linkedSetOf()) { target -> target.version!! }
    }

    private class PublishedPatch(
        val name: String,
        val description: String?,
        val use: Boolean,
        val dependencies: List<String>,
        val compatiblePackages: Map<String, Set<String>?>?,
        val options: List<Option>,
    ) {
        class Option(
            val key: String,
            val title: String?,
            val description: String?,
            val required: Boolean,
            val type: String,
            val default: Any?,
            val values: Map<String, Any?>?,
        )
    }
}
