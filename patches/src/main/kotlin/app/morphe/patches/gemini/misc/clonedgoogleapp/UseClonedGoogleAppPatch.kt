/*
 * Copyright (C) 2026 hxreborn
 * SPDX-License-Identifier: GPL-3.0-only
 */
package app.morphe.patches.gemini.misc.clonedgoogleapp

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.extensions.InstructionExtensions.getInstruction
import app.morphe.patcher.extensions.InstructionExtensions.replaceInstruction
import app.morphe.patcher.patch.document
import app.morphe.patcher.patch.patch
import app.morphe.patcher.util.matchAllMethodIndicesForEach
import app.morphe.patches.shared.compat.AppCompatibilities
import com.android.tools.smali.dexlib2.Opcode
import com.android.tools.smali.dexlib2.builder.instruction.BuilderInstruction21c
import com.android.tools.smali.dexlib2.iface.instruction.OneRegisterInstruction
import com.android.tools.smali.dexlib2.immutable.reference.ImmutableStringReference
import org.w3c.dom.Element

private const val STOCK_GOOGLE_APP_PACKAGE_NAME = "com.google.android.googlequicksearchbox"
private const val CLONED_GOOGLE_APP_PACKAGE_NAME = "com.google.android.googlequicksearchbox.modded"

@Suppress("unused")
val useClonedGoogleAppPatch = patch(
    name = "Use cloned Google app",
    description = "Opens the cloned Google app " +
        "(com.google.android.googlequicksearchbox.modded) instead of the stock Google app, " +
        "so the clone renders Gemini with the cloned Google app's account. " +
        "Requires the cloned Google app to be installed.",
    default = false,
) {
    compatibleWith(AppCompatibilities.GEMINI)

    execute {
        // Retarget the two bytecode sources of the AGSA package name. The
        // probe decides which app the shell believes is installed, and the
        // AgsaConfig value is what the handoff intents and the shared
        // content URI grants address, at all three entry points. The
        // first-party allowlists elsewhere in the app are not handoff
        // sites and are deliberately left alone.
        listOf(
            AgsaConfigPackageNameFingerprint,
            AgsaProbePackageNameFingerprint,
            GoogleGoProbePackageNameFingerprint,
        ).forEach { fingerprint ->
            fingerprint.replacePackageNameLiteral()
        }

        // Package visibility: the <queries> declaration must name the
        // clone, or the probe cannot see it and the handoff intent does
        // not resolve to it.
        document("AndroidManifest.xml").use { document ->
            val queries = document.getElementsByTagName("queries")
            for (i in 0 until queries.length) {
                val children = queries.item(i).childNodes
                for (j in 0 until children.length) {
                    val node = children.item(j)
                    if (node is Element && node.tagName == "package" &&
                        node.getAttribute("android:name") == STOCK_GOOGLE_APP_PACKAGE_NAME
                    ) {
                        node.setAttribute("android:name", CLONED_GOOGLE_APP_PACKAGE_NAME)
                    }
                }
            }
        }
    }
}

private fun Fingerprint.replacePackageNameLiteral() {
    matchAllMethodIndicesForEach(requireMatches = true) { index ->
        val instruction = getInstruction(index)
        replaceInstruction(
            index,
            BuilderInstruction21c(
                Opcode.CONST_STRING,
                (instruction as OneRegisterInstruction).registerA,
                ImmutableStringReference(CLONED_GOOGLE_APP_PACKAGE_NAME),
            ),
        )
    }
}
