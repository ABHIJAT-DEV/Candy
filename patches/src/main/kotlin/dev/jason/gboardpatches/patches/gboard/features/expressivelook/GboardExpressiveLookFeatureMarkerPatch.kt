// PixelBoard - Gboard Enhancement Mod
// Maintained and customized by Akshay Kadam (@Akshayykadam)
// Repository: https://github.com/Akshayykadam/PixelBoard
// Licensed under the GNU General Public License v3.0 (GPLv3)
// Ported into Candy (package renamed); invert-top-corners hook not ported.
package dev.jason.gboardpatches.patches.gboard.features.expressivelook

import app.morphe.patcher.patch.resourcePatch
import dev.jason.gboardpatches.patches.gboard.features.featureflags.applyFeatureMarker
import dev.jason.gboardpatches.patches.shared.Constants.COMPATIBILITY_GBOARD

internal val gboardExpressiveLookFeatureMarkerPatch = resourcePatch(
    description = "Mark the Expressive Look feature as patched into the target APK.",
) {
    compatibleWith(COMPATIBILITY_GBOARD)

    finalize {
        applyFeatureMarker(EXPRESSIVE_LOOK_FEATURE_MARKER)
    }
}

internal const val EXPRESSIVE_LOOK_FEATURE_MARKER =
    "dev.jason.gboardpatches.feature.expressive_look"
