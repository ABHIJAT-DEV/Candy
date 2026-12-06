/*
 * Copyright (C) 2026 ABHIJAT
 * SPDX-License-Identifier: GPL-3.0-only
 */
package app.morphe.patches.bongcal.premium

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.patch
import app.morphe.patches.shared.compat.AppCompatibilities

@Suppress("unused")
val premiumUnlockPatch = patch(
    name = "Premium unlock",
    description = "Unlocks premium: enables premium features and content, and stops ads like a paid subscription.",
) {
    compatibleWith(AppCompatibilities.BENGALI_CALENDAR)

    execute {
        // The whole app reads its subscription tier from this one method:
        // "b" for free users, "p" for premium. Always answering "p" makes
        // every premium check in the app pass, including the ad gates and
        // the server-validation entitlement check.
        PremiumCodeFingerprint.method.addInstructions(
            0,
            """
                const-string v0, "p"
                return-object v0
            """,
        )
    }
}
