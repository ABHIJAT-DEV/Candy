package dev.jason.gboardpatches.patches.gboard.features.accessibilitylayout

import dev.jason.gboardpatches.patches.gboard.shared.GboardFlagFamilyFeature
import dev.jason.gboardpatches.patches.gboard.shared.gboardFlagFamilyFeaturePatch

internal val gboardAccessibilityLayoutFlagValuePatch = gboardFlagFamilyFeaturePatch(
    description = "Apply the user setting after the original enable_pk_simulator result.",
    feature = GboardFlagFamilyFeature.ENABLE_ACCESSIBILITY_LAYOUT,
)
