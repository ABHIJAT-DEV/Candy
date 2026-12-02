/*
 * Copyright (C) 2026 hxreborn
 * SPDX-License-Identifier: GPL-3.0-only
 */
package app.morphe.patches.googleapp.misc.gmscore

import app.morphe.patcher.Fingerprint

// GooglePlayServicesUtil.isGooglePlayServicesAvailable (obfuscated class dklf).
// The real implementation: verifies the com.google.android.gms.version
// manifest meta-data, the GMS package presence, the Google signing
// certificate, the GMS version floor and the enabled state, in that order.
// Verified against AGSA 17.78.14 classes2.dex: this is the only method in
// the app whose instructions reference all of "MetadataValueReader",
// "This should never happen." and "com.google.android.gms" (the anchors of
// the shared Morphe fingerprint for this method), and the only
// (Context, int) -> int method of dklf.
internal object GooglePlayServicesUtilFingerprint : Fingerprint(
    definingClass = "Ldklf;",
    name = "b",
    returnType = "I",
    parameters = listOf("Landroid/content/Context;", "I"),
)

// GoogleApiAvailabilityLight.isGooglePlayServicesAvailable (obfuscated class
// dkkn; its subclass dkkm is GoogleApiAvailability). Delegates to
// GooglePlayServicesUtilFingerprint and post-processes the result, so every
// bundled consumer of the availability verdict funnels through one of the
// two methods.
internal object GoogleApiAvailabilityFingerprint : Fingerprint(
    definingClass = "Ldkkn;",
    name = "l",
    returnType = "I",
    parameters = listOf("Landroid/content/Context;", "I"),
)
