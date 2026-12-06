/*
 * Copyright (C) 2026 ABHIJAT
 * SPDX-License-Identifier: GPL-3.0-only
 */
package app.morphe.patches.bongcal.ads

import app.morphe.patcher.Fingerprint

internal object AppOpenAdLoadFingerprint : Fingerprint(
    definingClass = "Ljp8;",
    name = "loadAd",
    returnType = "V",
    parameters = listOf(),
)

internal object AppOpenAdManagerLoadFingerprint : Fingerprint(
    definingClass = "Lcom/outscar/calendar/calendarmagnet/AppOpenAdManager;",
    name = "loadAd",
    returnType = "V",
    parameters = listOf(),
)

internal object AppOpenAdManagerShowFingerprint : Fingerprint(
    definingClass = "Lcom/outscar/calendar/calendarmagnet/AppOpenAdManager;",
    name = "showAdIfAvailable",
    returnType = "V",
    parameters = listOf("Lky2;"),
)
