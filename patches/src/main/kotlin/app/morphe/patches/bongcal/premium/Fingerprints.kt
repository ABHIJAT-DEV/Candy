/*
 * Copyright (C) 2026 ABHIJAT
 * SPDX-License-Identifier: GPL-3.0-only
 */
package app.morphe.patches.bongcal.premium

import app.morphe.patcher.Fingerprint

internal object PremiumCodeFingerprint : Fingerprint(
    definingClass = "Lcom/outscar/calendar/calendarmagnet/Platform_androidKt;",
    name = "getPremiumCode",
    returnType = "Ljava/lang/String;",
    parameters = listOf(),
)
