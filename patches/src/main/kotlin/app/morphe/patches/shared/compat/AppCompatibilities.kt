/*
 * Copyright (C) 2026 hxreborn
 * SPDX-License-Identifier: GPL-3.0-only
 */
package app.morphe.patches.shared.compat

import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility
import app.morphe.patcher.patch.FormFactor

@Suppress("MemberVisibilityCanBePrivate")
internal object AppCompatibilities {

    val CANDY_CRUSH_SAGA = Compatibility(
        name = "Candy Crush Saga",
        packageName = "com.king.candycrushsaga",
        apkFileType = ApkFileType.APKS_REQUIRED,
        appIconColor = 0x098AD3,
        signatures = setOf(
            "ac7f3b3537e8e6797be7270fa4f9f6a2414e660f51a86efd47c75f00603bc328",
        ),
        targets = listOf(AppTarget(version = "1.340.0.1", versionCode = 13400010, minSdk = 24)),
    )

    val CANDY_CRUSH_SODA_SAGA = Compatibility(
        name = "Candy Crush Soda Saga",
        packageName = "com.king.candycrushsodasaga",
        apkFileType = ApkFileType.APKS_REQUIRED,
        appIconColor = 0x098AD3,
        signatures = setOf(
            "ac7f3b3537e8e6797be7270fa4f9f6a2414e660f51a86efd47c75f00603bc328",
        ),
        targets = listOf(AppTarget(version = "1.331.3", versionCode = 13310030, minSdk = 24)),
    )

    val GEMINI = Compatibility(
        name = "Gemini",
        packageName = "com.google.android.apps.bard",
        apkFileType = ApkFileType.APKS_REQUIRED,
        appIconColor = 0x4796E3,
        signatures = setOf(
            "997c9c5d63e84a5024f308a615c4e4a87773a52073b0e1547a4d3b8b1081efa7",
        ),
        targets = listOf(AppTarget(version = "1.0.1009090390", versionCode = 353, minSdk = 32)),
    )

    val GOOGLE_APP = Compatibility(
        name = "Google",
        packageName = "com.google.android.googlequicksearchbox",
        apkFileType = ApkFileType.APKS_REQUIRED,
        appIconColor = 0x4285F4,
        signatures = setOf(
            "f0fd6c5b410f25cb25c3b53346c8972fae30f8ee7411df910480ad6b2d60db83",
        ),
        targets = listOf(AppTarget(version = "17.78.14.ve.arm64", versionCode = 301841514, minSdk = 30)),
    )
}
