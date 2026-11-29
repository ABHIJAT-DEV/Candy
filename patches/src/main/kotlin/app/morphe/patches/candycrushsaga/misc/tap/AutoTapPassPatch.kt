/*
 * Copyright (C) 2026 hxreborn
 * SPDX-License-Identifier: GPL-3.0-only
 */
package app.morphe.patches.candycrushsaga.misc.tap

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
    description = "Automatically passes up to 2000 contiguous unplayed levels when tapping the next level on the map.",
) {
    compatibleWith(AppCompatibilities.CANDY_CRUSH_SAGA)
    availability(requireArm64StandardInstall)
    dependsOn(candyCrushModifiersPatch)

    execute {
        mutableClassDefBy(MODIFIERS).replaceStub("autoPassEnabled", 1, """
            const/4 v0, 0x1
            return v0
        """)
    }
}
