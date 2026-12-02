/*
 * Copyright (C) 2026 hxreborn
 * SPDX-License-Identifier: GPL-3.0-only
 */
package app.morphe.patches.googleapp.misc.gmscore

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.StringFilter
import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.extensions.InstructionExtensions.getInstruction
import app.morphe.patcher.extensions.InstructionExtensions.replaceInstruction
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

private const val GMS_PACKAGE_NAME = "com.google.android.gms"

// The vendor GmsCore build this patch targets. The stock apps on the device
// keep using the real Play services (package com.google.android.gms); only
// the patched clone talks to the vendor build, which holds its own accounts.
private const val GMS_CORE_PACKAGE_NAME = "app.revanced.android.gms"

// Exact string replacements for the vendor rewrite. Only whole-string
// matches are rewritten: the GMS package name itself (the bind-package
// constants of the GMS client supervisor, getPackageInfo probes,
// ComponentName package arguments) and the GmsCore content provider
// authorities. Service action strings and GMS class names keep their
// original values on purpose: the vendor build registers the original
// actions under its own package, and the account type "com.google" is not
// a package reference at all.
private val GMS_STRING_REPLACEMENTS = mapOf(
    GMS_PACKAGE_NAME to GMS_CORE_PACKAGE_NAME,
    "com.google.android.gms.auth.accounts" to "$GMS_CORE_PACKAGE_NAME.auth.accounts",
    "com.google.android.gms.phenotype" to "$GMS_CORE_PACKAGE_NAME.phenotype",
    "content://com.google.android.gms.phenotype/" to "content://$GMS_CORE_PACKAGE_NAME.phenotype/",
    "com.google.android.gms.chimera" to "$GMS_CORE_PACKAGE_NAME.chimera",
    "com.google.android.gms.fonts" to "$GMS_CORE_PACKAGE_NAME.fonts",
)

@Suppress("unused")
val gmsCoreSupportPatch = patch(
    name = "GmsCore support",
    description = "Allows the app to work with the vendor GmsCore build " +
        "(app.revanced.android.gms) instead of Google Play Services, " +
        "so the clone uses the vendor build's accounts.",
) {
    compatibleWith(AppCompatibilities.GOOGLE_APP)

    execute {
        // ConnectionResult.SUCCESS (0). Returning it at the two choke points
        // every bundled consumer funnels through (GoogleApiAvailabilityLight
        // and GooglePlayServicesUtil) neutralizes the GMS presence check, the
        // Google signing-certificate check (which would reject the vendor
        // build), the version floor and the disabled check at once. The
        // com.google.android.gms.version manifest meta-data the library
        // requires stays untouched.
        val successInstructions = """
            const/4 v0, 0x0
            return v0
        """

        GoogleApiAvailabilityFingerprint.method.addInstructions(0, successInstructions)
        GooglePlayServicesUtilFingerprint.method.addInstructions(0, successInstructions)

        // Point every GMS package reference at the vendor build, so the
        // account provider queries and service binds reach it instead of
        // the real Play services.
        transformStringReferences(GMS_STRING_REPLACEMENTS.keys.map { string(it) }) { found ->
            GMS_STRING_REPLACEMENTS[found]
        }
    }
}

private fun transformStringReferences(
    targetStrings: List<StringFilter>,
    transform: (str: String) -> String?,
) {
    targetStrings.forEach { stringFilter ->
        Fingerprint(
            filters = listOf(stringFilter)
        ).matchAllMethodIndicesForEach(requireMatches = false) { index ->
            val instruction = getInstruction(index)
            val foundString = instruction.getReference<StringReference>()!!.string
            // Apply transformation.
            val transformedString = transform(foundString) ?: return@matchAllMethodIndicesForEach

            replaceInstruction(
                index,
                BuilderInstruction21c(
                    Opcode.CONST_STRING,
                    (instruction as OneRegisterInstruction).registerA,
                    ImmutableStringReference(transformedString)
                )
            )
        }
    }
}
