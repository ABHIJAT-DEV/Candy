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

            // Only the package attribute itself changes here. Class names in the
            // manifest (activity, service, receiver and provider names) are NEVER
            // rewritten: renaming the package does not rename the classes in the
            // dex, so rewriting them points Android at classes that do not exist.
            manifest.setAttribute("package", TARGET_PACKAGE_NAME)

            fun rewriteNode(node: Node) {
                if (node is Element) {
                    val attributes = node.attributes
                    for (i in 0 until attributes.length) {
                        val attr = attributes.item(i)
                        val attrName = attr.nodeName.substringAfter(':')
                        val value = attr.nodeValue ?: continue
                        when {
                            // Provider authorities embed the package name and must
                            // follow it, or the renamed app clashes with the original.
                            attrName == "authorities" && value.contains(oldPackageName) ->
                                attr.nodeValue = value.replace(oldPackageName, TARGET_PACKAGE_NAME)
                            // The app's own custom permission is defined and used in
                            // this manifest; it must be renamed too, or installing the
                            // renamed app next to the original fails as a duplicate.
                            (node.tagName == "permission" || node.tagName == "uses-permission") &&
                                attrName == "name" && value.startsWith("$oldPackageName.") ->
                                attr.nodeValue = TARGET_PACKAGE_NAME + value.substring(oldPackageName.length)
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
