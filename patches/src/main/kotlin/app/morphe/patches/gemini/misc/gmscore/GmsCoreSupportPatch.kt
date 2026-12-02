/*
 * Copyright (C) 2026 hxreborn
 * SPDX-License-Identifier: GPL-3.0-only
 */
package app.morphe.patches.gemini.misc.gmscore

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.patch
import app.morphe.patches.shared.compat.AppCompatibilities

@Suppress("unused")
val gmsCoreSupportPatch = patch(
    name = "GmsCore support",
    description = "Allows the app to work with microG by making the Play services availability check always report success.",
) {
    compatibleWith(AppCompatibilities.GEMINI)

    execute {
        // ConnectionResult.SUCCESS (0). Returning it at the two choke points
        // every bundled consumer funnels through (GoogleApiAvailabilityLight
        // and GooglePlayServicesUtil) neutralizes the GMS presence check, the
        // Google signing-certificate check, the version floor and the
        // disabled check at once. Standard microG uses the package name
        // com.google.android.gms, so no package rewrite is needed, and the
        // com.google.android.gms.version manifest meta-data the library
        // requires stays untouched.
        val successInstructions = """
            const/4 v0, 0x0
            return v0
        """

        GoogleApiAvailabilityFingerprint.method.addInstructions(0, successInstructions)
        GooglePlayServicesUtilFingerprint.method.addInstructions(0, successInstructions)
    }
}
