/*
 * Copyright (C) 2026 ABHIJAT
 * SPDX-License-Identifier: GPL-3.0-only
 */
package app.morphe.patches.bongcal.ads

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.patch
import app.morphe.patches.shared.compat.AppCompatibilities

@Suppress("unused")
val removeAdsPatch = patch(
    name = "Remove ads",
    description = "Stops app-open ads from loading or showing.",
) {
    compatibleWith(AppCompatibilities.BENGALI_CALENDAR)

    execute {
        AppOpenAdLoadFingerprint.method.addInstructions(0, "return-void")
        AppOpenAdManagerLoadFingerprint.method.addInstructions(0, "return-void")
        AppOpenAdManagerShowFingerprint.method.addInstructions(0, "return-void")
    }
}
