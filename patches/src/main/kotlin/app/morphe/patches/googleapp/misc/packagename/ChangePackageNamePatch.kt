/*
 * Copyright (C) 2026 hxreborn
 * SPDX-License-Identifier: GPL-3.0-only
 */
package app.morphe.patches.googleapp.misc.packagename

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.StringComparisonType
import app.morphe.patcher.extensions.InstructionExtensions.getInstruction
import app.morphe.patcher.extensions.InstructionExtensions.replaceInstruction
import app.morphe.patcher.patch.document
import app.morphe.patcher.patch.patch
import app.morphe.patcher.string
import app.morphe.patcher.util.getReference
import app.morphe.patcher.util.matchAllMethodIndicesForEach
import app.morphe.patches.shared.compat.AppCompatibilities
import com.android.tools.smali.dexlib2.Opcode
import com.android.tools.smali.dexlib2.builder.instruction.BuilderInstruction21c
import com.android.tools.smali.dexlib2.iface.instruction.OneRegisterInstruction
import com.android.tools.smali.dexlib2.iface.reference.StringReference
import com.android.tools.smali.dexlib2.immutable.reference.ImmutableStringReference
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
        var originalPackageName = ""
        document("AndroidManifest.xml").use { document ->
            val manifest = document.documentElement
            val oldPackageName = manifest.getAttribute("package")
            originalPackageName = oldPackageName
            if (oldPackageName.isEmpty() || oldPackageName == TARGET_PACKAGE_NAME) return@use

            manifest.setAttribute("package", TARGET_PACKAGE_NAME)

            // Every permission this app declares itself must be renamed
            // too: Android refuses the install when another app (the stock
            // app) already defines the same permission name under a
            // different signature. Most declared names start with the app
            // package and are renamed by the package pass below, but some
            // are not package-prefixed (for example the
            // com.google.android.apps.now.* names), so collect every name
            // declared in a <permission> tag and rename each one
            // explicitly. Permissions the app only uses but does not
            // declare belong to other apps and are left untouched.
            val declaredPermissionNames = mutableListOf<String>()
            val permissionTags = document.getElementsByTagName("permission")
            for (i in 0 until permissionTags.length) {
                val element = permissionTags.item(i) as? Element ?: continue
                val permissionAttributes = element.attributes
                for (j in 0 until permissionAttributes.length) {
                    val attr = permissionAttributes.item(j)
                    if (attr.nodeName.substringAfter(':') == "name") {
                        attr.nodeValue?.let { declaredPermissionNames += it }
                        break
                    }
                }
            }
            val permissionRenames = declaredPermissionNames.associateWith { name ->
                if (name.startsWith(oldPackageName)) {
                    TARGET_PACKAGE_NAME + name.removePrefix(oldPackageName)
                } else {
                    "$name.modded"
                }
            }

            // Provider authorities have the same problem: an authority is
            // a system-wide unique name, and Android refuses the install
            // when another package (the stock app) already owns it. Most
            // authorities start with the app package and are renamed by
            // the package pass below, but some are not package-prefixed
            // (for example the com.google.android.apps.gsa.* provider
            // names), so collect every authority declared in an
            // android:authorities attribute (the value may be a
            // ';'-separated list) and rename each one explicitly, with
            // the same transform as the declared permissions.
            val declaredAuthorities = mutableListOf<String>()
            fun collectAuthorities(node: Node) {
                if (node is Element) {
                    val elementAttributes = node.attributes
                    for (i in 0 until elementAttributes.length) {
                        val attr = elementAttributes.item(i)
                        if (attr.nodeName.substringAfter(':') == "authorities") {
                            attr.nodeValue?.split(';')?.forEach { authority ->
                                val trimmed = authority.trim()
                                if (trimmed.isNotEmpty() && trimmed !in declaredAuthorities) {
                                    declaredAuthorities += trimmed
                                }
                            }
                        }
                    }
                }
                val children = node.childNodes
                for (i in 0 until children.length) {
                    collectAuthorities(children.item(i))
                }
            }
            collectAuthorities(manifest)
            // Longest first, so an authority that is a prefix of another
            // cannot rewrite the longer one's head before its own turn.
            val authorityRenames = declaredAuthorities
                .sortedByDescending { it.length }
                .associateWith { authority ->
                    if (authority.startsWith(oldPackageName)) {
                        TARGET_PACKAGE_NAME + authority.removePrefix(oldPackageName)
                    } else {
                        "$authority.modded"
                    }
                }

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

                        var newValue = value
                        for ((original, renamed) in permissionRenames) {
                            if (newValue.contains(original)) {
                                newValue = newValue.replace(original, renamed)
                            }
                        }
                        for ((original, renamed) in authorityRenames) {
                            if (newValue.contains(original)) {
                                newValue = newValue.replace(original, renamed)
                            }
                        }
                        if (newValue.contains(oldPackageName)) {
                            newValue = newValue
                                .replace(flagPackage, FLAG_PACKAGE_PLACEHOLDER)
                                .replace(oldPackageName, TARGET_PACKAGE_NAME)
                                .replace(FLAG_PACKAGE_PLACEHOLDER, flagPackage)
                        }
                        if (newValue != value) {
                            attr.nodeValue = newValue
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

        // The manifest rename is not enough on its own: the app also
        // hardcodes its process names in the dex code as
        // "<package>:<process>" string constants and picks its Dagger root
        // component by exact-matching the current process name against
        // them (the Velvet component is built only for the ":googleapp"
        // and ":ar_runtime_loader" processes; every other name falls back
        // to the Assistant-family component). In the clone every process
        // runs as "<target package>:<process>", the match fails, and the
        // app builds the wrong component, so activities die with
        // "Missing entry point" cast failures. Rewrite every dex string
        // constant that starts with "<old package>:" to the target
        // package, keeping the process suffix after the colon unchanged.
        // The bare package name without the colon is deliberately not
        // rewritten here.
        if (originalPackageName.isNotEmpty() && originalPackageName != TARGET_PACKAGE_NAME) {
            val processNamePrefix = "$originalPackageName:"
            Fingerprint(
                filters = listOf(string(processNamePrefix, StringComparisonType.STARTS_WITH))
            ).matchAllMethodIndicesForEach(requireMatches = false) { index ->
                val instruction = getInstruction(index)
                val foundString = instruction.getReference<StringReference>()!!.string
                if (foundString.startsWith(processNamePrefix)) {
                    replaceInstruction(
                        index,
                        BuilderInstruction21c(
                            Opcode.CONST_STRING,
                            (instruction as OneRegisterInstruction).registerA,
                            ImmutableStringReference(
                                TARGET_PACKAGE_NAME + foundString.removePrefix(originalPackageName)
                            )
                        )
                    )
                }
            }
        }
    }
}
