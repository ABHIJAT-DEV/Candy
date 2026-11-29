/*
 * Copyright (C) 2026 hxreborn
 * SPDX-License-Identifier: GPL-3.0-only
 */
package app.morphe.patches.candycrushsaga.misc.icon

import app.morphe.patcher.patch.PatchException
import app.morphe.patcher.patch.patch
import app.morphe.patcher.patch.resourceFile
import app.morphe.patches.shared.compat.AppCompatibilities
import app.morphe.util.inputStreamFromBundledResource

@Suppress("unused")
val changeAppIconPatch = patch(
    name = "Change app icon",
    description = "Replaces the launcher icon with custom artwork.",
) {
    compatibleWith(AppCompatibilities.CANDY_CRUSH_SAGA)

    execute {
        val icons = mapOf(
            "ic_launcher_base.png" to "res/mipmap/ic_launcher.png",
            "ic_launcher_ldpi.png" to "res/mipmap-ldpi-v4/ic_launcher.png",
            "ic_launcher_mdpi.png" to "res/mipmap-mdpi-v4/ic_launcher.png",
            "ic_launcher_hdpi.png" to "res/mipmap-hdpi-v4/ic_launcher.png",
            "ic_launcher_xhdpi.png" to "res/mipmap-xhdpi-v4/ic_launcher.png",
            "ic_launcher_xxhdpi.png" to "res/mipmap-xxhdpi-v4/ic_launcher.png",
            "ic_launcher_xxxhdpi.png" to "res/mipmap-xxxhdpi-v4/ic_launcher.png",
            "adaptive_foreground.png" to "res/drawable/adaptive_icon_foreground.png",
            "adaptive_background.png" to "res/drawable/adaptive_icon_background.png",
        )
        icons.forEach { (bundled, target) ->
            val stream = inputStreamFromBundledResource("candycrushsaga/icon", bundled)
                ?: throw PatchException("Missing bundled icon: $bundled")
            resourceFile(target, copy = false).writeBytes(stream.use { it.readBytes() })
        }
    }
}
