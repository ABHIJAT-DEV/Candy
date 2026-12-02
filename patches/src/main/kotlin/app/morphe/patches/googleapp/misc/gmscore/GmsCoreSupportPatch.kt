/*
 * Copyright (C) 2026 hxreborn
 * SPDX-License-Identifier: GPL-3.0-only
 */
package app.morphe.patches.googleapp.misc.gmscore

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.patch
import app.morphe.patches.shared.compat.AppCompatibilities

@Suppress("unused")
val gmsCoreSupportPatch = patch(
    name = "GmsCore support",
    description = "Adds microG support by making the Google Play services " +
        "availability checks pass, so the app works with microG " +
        "instead of Google Play Services.",
) {
    compatibleWith(AppCompatibilities.GOOGLE_APP)

    execute {
        // ConnectionResult.SUCCESS (0). Returning it at the two choke points
        // every bundled consumer funnels through (GoogleApiAvailabilityLight
        // and GooglePlayServicesUtil) neutralizes the GMS presence check, the
        // Google signing-certificate check (which would reject microG,
        // whose signing certificate is not Google's), the version floor
        // and the disabled check at once. The app keeps addressing the
        // standard com.google.android.gms package, which microG
        // provides on this device. The com.google.android.gms.version
        // manifest meta-data the library requires stays untouched.
        val successInstructions = """
            const/4 v0, 0x0
            return v0
        """

        GoogleApiAvailabilityFingerprint.method.addInstructions(0, successInstructions)
        GooglePlayServicesUtilFingerprint.method.addInstructions(0, successInstructions)

    }
}
