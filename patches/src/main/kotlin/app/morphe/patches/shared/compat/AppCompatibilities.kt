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

    val BENGALI_CALENDAR = Compatibility(
        name = "Bengali Calendar (India)",
        packageName = "com.appside.bongcal",
        apkFileType = ApkFileType.APKS_REQUIRED,
        appIconColor = 0xE84440,
        signatures = setOf(
            "d06b27d0bbcec5f0a462796ae16688880cc5740ca33abc9a96f4aaaf107f2cad",
        ),
        targets = listOf(AppTarget(version = "4.0.05e", versionCode = 400000515, minSdk = 32)),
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

}
