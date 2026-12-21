package dev.jason.gboardpatches.patches.gboard.features.clipboardcontentlimit

import dev.jason.gboardpatches.patches.gboard.shared.GboardFlagFamilyFeature
import dev.jason.gboardpatches.patches.gboard.shared.gboardFlagFamilyFeaturePatch

internal val gboardClipboardContentLimitFlagValuePatch = gboardFlagFamilyFeaturePatch(
    description = "Apply the user setting after the original text_clip_item_char_limit result.",
    feature = GboardFlagFamilyFeature.CLIPBOARD_CUSTOM_CHARACTER_LIMIT,
)
