/*
 * Copyright (C) 2026 hxreborn
 * SPDX-License-Identifier: GPL-3.0-only
 */
package app.morphe.patches.candycrushsaga.misc.tap

import app.morphe.patcher.patch.intOption
import app.morphe.patcher.patch.mutableClassDefBy
import app.morphe.patcher.patch.patch
import app.morphe.patches.candycrushsaga.shared.candyCrushModifiersPatch
import app.morphe.patches.shared.compat.AppCompatibilities
import app.morphe.patches.shared.misc.requireArm64StandardInstall
import app.morphe.patches.shared.misc.smali.replaceStub

private const val MODIFIERS = "Lapp/hxreborn/extension/candycrushsaga/GameModifiers;"

@Suppress("unused")
val autoTapPassPatch = patch(
    name = "Auto tap-pass bot",
    description = "Automatically passes contiguous unplayed levels when tapping the next level on the map.",
) {
    compatibleWith(AppCompatibilities.CANDY_CRUSH_SAGA)
    availability(requireArm64StandardInstall)
    dependsOn(candyCrushModifiersPatch)

    val batchSize by intOption(
        key = "autoPassBatchSize",
        default = 2000,
        title = "Levels per tap",
        description = "How many levels a single tap passes automatically. " +
            "Set to 0 to turn the bot off and pass only the tapped level.",
        validator = { it == null || it in 0..10000 },
    )

    execute {
        mutableClassDefBy(MODIFIERS).replaceStub("autoPassEnabled", 1, """
            const/4 v0, 0x1
            return v0
        """)

        val batch = batchSize ?: 2000
        mutableClassDefBy(MODIFIERS).replaceStub("autoPassBatchSize", 1, """
            const v0, 0x${batch.toString(16)}
            return v0
        """)
    }
}
