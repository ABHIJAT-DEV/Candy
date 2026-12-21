package dev.jason.gboardpatches.patches.gboard.features.addsymbols

import app.morphe.patcher.patch.resourcePatch
import dev.jason.gboardpatches.patches.gboard.features.featureflags.applyFeatureMarker
import dev.jason.gboardpatches.patches.shared.Constants.COMPATIBILITY_GBOARD

internal val gboardCustomSymbolsFeatureMarkerPatch = resourcePatch(
    description = "Mark the custom symbols feature as patched into the target APK, for shared settings UI filtering."
) {
    compatibleWith(COMPATIBILITY_GBOARD)

    finalize {
        applyFeatureMarker(CUSTOM_SYMBOLS_FEATURE_MARKER_NAME)
    }
}

private const val CUSTOM_SYMBOLS_FEATURE_MARKER_NAME =
    "dev.jason.gboardpatches.feature.custom_symbols"
