package dev.jason.gboardpatches.patches.gboard.features.accesspointcount

import dev.jason.gboardpatches.patches.gboard.shared.GboardFlagFamilyFeature
import dev.jason.gboardpatches.patches.gboard.shared.gboardFlagFamilyFeaturePatch

internal val gboardAccessPointCountFlagValuePatch = gboardFlagFamilyFeaturePatch(
    description = "Apply the feature setting after the stock toolbar access point count flag results.",
    feature = GboardFlagFamilyFeature.ACCESS_POINT_COUNT,
)
