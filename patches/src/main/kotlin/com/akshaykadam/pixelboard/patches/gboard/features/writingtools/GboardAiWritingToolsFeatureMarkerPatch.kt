/**
 * PixelBoard - Gboard Enhancement Mod
 *
 * Maintained and customized by Akshay Kadam (@Akshayykadam)
 * Repository: https://github.com/Akshayykadam/PixelBoard
 * Licensed under the GNU General Public License v3.0 (GPLv3)
 */
package com.akshaykadam.pixelboard.patches.gboard.features.writingtools

import com.akshaykadam.pixelboard.patches.shared.resourcePatch
import com.akshaykadam.pixelboard.patches.gboard.shared.applyFeatureMarker
import com.akshaykadam.pixelboard.patches.gboard.shared.childElements
import com.akshaykadam.pixelboard.patches.gboard.shared.ensureManifestComponent
import com.akshaykadam.pixelboard.patches.gboard.shared.ensureManifestIntentFilter
import com.akshaykadam.pixelboard.patches.gboard.shared.manifestAndroidAttribute
import com.akshaykadam.pixelboard.patches.gboard.shared.setManifestAndroidAttribute
import com.akshaykadam.pixelboard.patches.shared.Constants.COMPATIBILITY_GBOARD

private const val SCREEN_CONTEXT_SERVICE_CLASS =
    "com.akshaykadam.pixelboard.extension.writingtools.GboardScreenContextAccessibilityService"
private const val ACCESSIBILITY_SERVICE_ACTION =
    "android.accessibilityservice.AccessibilityService"
private const val BIND_ACCESSIBILITY_SERVICE_PERMISSION =
    "android.permission.BIND_ACCESSIBILITY_SERVICE"
private const val ACCESSIBILITY_SERVICE_META_DATA =
    "android.accessibilityservice"
private const val SCREEN_CONTEXT_SERVICE_XML_PATH =
    "res/xml/pixelboard_screen_context_service.xml"
private const val SCREEN_CONTEXT_SERVICE_XML_REF =
    "@xml/pixelboard_screen_context_service"

internal val gboardAiWritingToolsFeatureMarkerPatch = resourcePatch(
    description = "Mark AI Writing Tools feature injected into target APK and declare optional Accessibility screen-context service."
) {
    compatibleWith(COMPATIBILITY_GBOARD)

    finalize {
        applyFeatureMarker(AI_WRITING_TOOLS_FEATURE_MARKER_NAME)
        try {
            val xmlFile = get(SCREEN_CONTEXT_SERVICE_XML_PATH, false)
            xmlFile.parentFile?.mkdirs()
            xmlFile.writeText(
                """<?xml version="1.0" encoding="utf-8"?>
<accessibility-service xmlns:android="http://schemas.android.com/apk/res/android"
    android:accessibilityEventTypes="typeWindowStateChanged|typeWindowContentChanged"
    android:accessibilityFeedbackType="feedbackGeneric"
    android:accessibilityFlags="flagDefault|flagReportViewIds|flagRetrieveInteractiveWindows"
    android:canRetrieveWindowContent="true"
    android:notificationTimeout="300" />
"""
            )
        } catch (_: Throwable) {
        }
        document("AndroidManifest.xml").use { manifestDocument ->
            val application = manifestDocument.documentElement
                .childElements("application")
                .firstOrNull() ?: return@use
            val service = ensureManifestComponent(
                manifestDocument,
                application,
                "service",
                SCREEN_CONTEXT_SERVICE_CLASS,
            )
            service.setManifestAndroidAttribute("label", "Gboard Screen Context")
            service.setManifestAndroidAttribute(
                "permission",
                BIND_ACCESSIBILITY_SERVICE_PERMISSION,
            )
            service.setManifestAndroidAttribute("exported", "false")
            ensureManifestIntentFilter(
                manifestDocument,
                service,
                ACCESSIBILITY_SERVICE_ACTION,
            )
            val metaData = service.childElements("meta-data").firstOrNull {
                it.manifestAndroidAttribute("name") == ACCESSIBILITY_SERVICE_META_DATA
            } ?: manifestDocument.createElement("meta-data").also(service::appendChild)
            metaData.setManifestAndroidAttribute("name", ACCESSIBILITY_SERVICE_META_DATA)
            metaData.setManifestAndroidAttribute("resource", SCREEN_CONTEXT_SERVICE_XML_REF)
        }
    }
}
