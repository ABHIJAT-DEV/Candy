/*
 * Copyright (C) 2026 hxreborn
 * SPDX-License-Identifier: GPL-3.0-only
 */
package app.morphe.patches.gemini.misc.packagename

import app.morphe.patcher.patch.document
import app.morphe.patcher.patch.patch
import app.morphe.patches.shared.compat.AppCompatibilities
import org.w3c.dom.Element
import org.w3c.dom.Node

private const val TARGET_PACKAGE_NAME = "com.google.android.apps.bard.modded"

// Stand-in used while renaming so the phenotype flag package
// (com.google.android.apps.bard.device) survives untouched: it is a
// GMS-side feature-flag identifier, not the app package, and renaming it
// would cut the app off from its flag configuration.
private const val FLAG_PACKAGE_PLACEHOLDER = "app.morphe.patches.gemini.FLAG_PACKAGE"

@Suppress("unused")
val changePackageNamePatch = patch(
    name = "Change package name",
    description = "Changes the app package name so the renamed app installs separately with its own data.",
) {
    compatibleWith(AppCompatibilities.GEMINI)

    execute {
        document("AndroidManifest.xml").use { document ->
            val manifest = document.documentElement
            val oldPackageName = manifest.getAttribute("package")
            if (oldPackageName.isEmpty() || oldPackageName == TARGET_PACKAGE_NAME) return@use

            manifest.setAttribute("package", TARGET_PACKAGE_NAME)

            val flagPackage = "$oldPackageName.device"
            val classAttributes = setOf("name", "targetActivity", "backupAgent", "manageSpaceActivity")
            val classTags = setOf("application", "activity", "activity-alias", "service", "receiver", "provider", "instrumentation")

            fun rewriteNode(node: Node) {
                if (node is Element) {
                    val tag = node.tagName
                    val attributes = node.attributes
                    for (i in 0 until attributes.length) {
                        val attr = attributes.item(i)
                        val localName = attr.nodeName.substringAfter(':')
                        val value = attr.nodeValue ?: continue

                        // The package attribute was already set above; the blanket
                        // replace below would rename it a second time
                        // (com.google.android.apps.bard.modded.modded).
                        if (node === manifest && localName == "package") continue

                        if (tag in classTags && localName in classAttributes) {
                            if (value.startsWith(".")) {
                                attr.nodeValue = oldPackageName + value
                            } else if (!value.contains(".")) {
                                attr.nodeValue = "$oldPackageName.$value"
                            }
                            continue
                        }

                        if (value.contains(oldPackageName)) {
                            attr.nodeValue = value
                                .replace(flagPackage, FLAG_PACKAGE_PLACEHOLDER)
                                .replace(oldPackageName, TARGET_PACKAGE_NAME)
                                .replace(FLAG_PACKAGE_PLACEHOLDER, flagPackage)
                        }
                    }
                }
                val children = node.childNodes
                for (i in 0 until children.length) {
                    rewriteNode(children.item(i))
                }
            }

            rewriteNode(manifest)
        }
    }
}
