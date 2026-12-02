/*
 * Copyright (C) 2026 hxreborn
 * SPDX-License-Identifier: GPL-3.0-only
 */
package app.morphe.patches.gemini.misc.gmscore

import app.morphe.patcher.Fingerprint

// GoogleApiAvailabilityLight.isGooglePlayServicesAvailable (obfuscated class ccp).
// Every bundled consumer of the Play services availability verdict funnels
// through this method or through GooglePlayServicesUtilFingerprint below.
internal object GoogleApiAvailabilityFingerprint : Fingerprint(
    definingClass = "Lccp;",
    name = "d",
    returnType = "I",
    parameters = listOf("Landroid/content/Context;", "I"),
)

// GooglePlayServicesUtil.isGooglePlayServicesAvailable (obfuscated class cdh).
// The real implementation: verifies the com.google.android.gms.version
// manifest meta-data, the GMS package presence, the Google signing
// certificate, the GMS version floor and the enabled state, in that order.
internal object GooglePlayServicesUtilFingerprint : Fingerprint(
    definingClass = "Lcdh;",
    name = "a",
    returnType = "I",
    parameters = listOf("Landroid/content/Context;", "I"),
)
