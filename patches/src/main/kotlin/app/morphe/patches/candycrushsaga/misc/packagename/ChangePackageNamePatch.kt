/*
 * Copyright (C) 2026 hxreborn
 * SPDX-License-Identifier: GPL-3.0-only
 */
package app.morphe.patches.candycrushsaga.misc.packagename

import app.morphe.patcher.patch.document
import app.morphe.patcher.patch.patch
import app.morphe.patches.shared.compat.AppCompatibilities
import org.w3c.dom.Element
import org.w3c.dom.Node

private const val TARGET_PACKAGE_NAME = "com.king.candycrushsaga.modded"

@Suppress("unused")
val changePackageNamePatch = patch(
    name = "Change package name",
    description = "Changes the app package name so the renamed app installs separately with its own data.",
) {
    compatibleWith(AppCompatibilities.CANDY_CRUSH_SAGA)

    execute {
        document("AndroidManifest.xml").use { document ->
            val manifest = document.documentElement
            val oldPackageName = manifest.getAttribute("package")
            if (oldPackageName.isEmpty() || oldPackageName == TARGET_PACKAGE_NAME) return@use

            fun rewriteNode(node: Node) {
                if (node is Element) {
                    val attributes = node.attributes
                    for (i in 0 until attributes.length) {
                        val attr = attributes.item(i)
                        val value = attr.nodeValue
                        if (value != null && value.contains(oldPackageName)) {
                            attr.nodeValue = value.replace(oldPackageName, TARGET_PACKAGE_NAME)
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
