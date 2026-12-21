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
    // Gboard 18.8.4-beta: Laagh.m(Context, Laajf, Laclf, Laucu, Laucu)Laagh
    // regs=21 (p0 context, p3/p4 catalogs); controller Laaig.<init>(Context,
    // Laajf) regs=8 (context field i, order helper field d:Laagh;).
    val orderFactory1884 = GboardMethodTarget(
        classType = "Laagh;",
        name = "m",
        parameterTypes = listOf(
            "Landroid/content/Context;",
            "Laajf;",
            "Laclf;",
            "Laucu;",
            "Laucu;",
        ),
        returnType = "Laagh;",
    )

    val controllerConstructor1884 = GboardMethodTarget(
        classType = "Laaig;",
        name = "<init>",
        parameterTypes = listOf("Landroid/content/Context;", "Laajf;"),
        returnType = "V",
    )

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
