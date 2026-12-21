/**
 * PixelBoard - Gboard Enhancement Mod
 *
 * Maintained and customized by Akshay Kadam (@Akshayykadam)
 * Repository: https://github.com/Akshayykadam/PixelBoard
 * Licensed under the GNU General Public License v3.0 (GPLv3)
 */
package com.akshaykadam.pixelboard.patches.gboard.features.websearch

import com.akshaykadam.pixelboard.patches.gboard.shared.applyFeatureMarker
import com.akshaykadam.pixelboard.patches.shared.Constants.COMPATIBILITY_GBOARD
import com.akshaykadam.pixelboard.patches.shared.resourcePatch

internal val gboardFloatingWebSearchFeatureMarkerPatch = resourcePatch(
    description = "Mark the Floating Web Search feature as patched into the target APK.",
) {
    compatibleWith(COMPATIBILITY_GBOARD)

    finalize {
        applyFeatureMarker(FLOATING_WEB_SEARCH_FEATURE_MARKER)
    }
}

internal const val FLOATING_WEB_SEARCH_FEATURE_MARKER =
    "com.akshaykadam.pixelboard.feature.floating_web_search"
