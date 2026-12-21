/**
 * PixelBoard - Gboard Enhancement Mod
 *
 * Maintained and customized by Akshay Kadam (@Akshayykadam)
 * Repository: https://github.com/Akshayykadam/PixelBoard
 * Licensed under the GNU General Public License v3.0 (GPLv3)
 */
package com.akshaykadam.pixelboard.patches.gboard.shared.accesspoint

import com.akshaykadam.pixelboard.patches.gboard.shared.GboardMethodTarget

internal object GboardAccessPointContributionsTargets {
    val orderFactory = GboardMethodTarget(
        classType = "Lmwr;",
        name = "m",
        parameterTypes = listOf(
            "Landroid/content/Context;",
            "Lnki;",
            "Loam;",
            "Lxaf;",
            "Lxaf;",
        ),
        returnType = "Lmwr;",
    )

    val controllerConstructor = GboardMethodTarget(
        classType = "Lmyf;",
        name = "<init>",
        parameterTypes = listOf("Landroid/content/Context;", "Lmzl;"),
        returnType = "V",
    )
}
