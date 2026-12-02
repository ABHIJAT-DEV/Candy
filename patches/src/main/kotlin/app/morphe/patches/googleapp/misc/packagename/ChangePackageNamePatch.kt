/*
 * Copyright (C) 2026 hxreborn
 * SPDX-License-Identifier: GPL-3.0-only
 */
package app.morphe.patches.googleapp.misc.packagename

import app.morphe.patcher.patch.document
import app.morphe.patcher.patch.patch
import app.morphe.patches.shared.compat.AppCompatibilities
import org.w3c.dom.Element
import org.w3c.dom.Node

private const val TARGET_PACKAGE_NAME = "com.google.android.googlequicksearchbox.modded"

// Stand-in used while renaming so a phenotype flag package derived from the
// app package ("<package>.device") would survive untouched: flag packages
// are GMS-side feature-flag identifiers, not the app package, and renaming
// one would cut the app off from its flag configuration. In AGSA 17.78.14
// the registered flag packages (com.google.android.apps.search.*,
// com.google.android.gms.*) do not embed the app package name, so this is
// a safeguard only.
private const val FLAG_PACKAGE_PLACEHOLDER = "app.morphe.patches.googleapp.FLAG_PACKAGE"

@Suppress("unused")
val changePackageNamePatch = patch(
    name = "Change package name",
    description = "Changes the app package name so the renamed app installs separately with its own data.",
) {
    compatibleWith(AppCompatibilities.GOOGLE_APP)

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
                        // (com.google.android.googlequicksearchbox.modded.modded).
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
