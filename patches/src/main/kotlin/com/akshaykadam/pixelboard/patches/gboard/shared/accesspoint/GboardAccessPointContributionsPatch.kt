/**
 * PixelBoard - Gboard Enhancement Mod
 *
 * Maintained and customized by Akshay Kadam (@Akshayykadam)
 * Repository: https://github.com/Akshayykadam/PixelBoard
 * Licensed under the GNU General Public License v3.0 (GPLv3)
 */
package com.akshaykadam.pixelboard.patches.gboard.shared.accesspoint

import com.akshaykadam.pixelboard.patches.gboard.shared.findMutableMethodOrNull
import com.akshaykadam.pixelboard.patches.gboard.shared.gboardPatchesExtensionCarrierPatch
import com.akshaykadam.pixelboard.patches.gboard.shared.isFieldReference
import com.akshaykadam.pixelboard.patches.gboard.shared.isMethodReference
import com.akshaykadam.pixelboard.patches.gboard.shared.isOpcode
import com.akshaykadam.pixelboard.patches.gboard.shared.returnInstructionIndices
import com.akshaykadam.pixelboard.patches.gboard.shared.runtimeabi.RuntimeAbiCatalog
import com.akshaykadam.pixelboard.patches.gboard.shared.runtimeabi.RuntimeCallEmitter
import com.akshaykadam.pixelboard.patches.gboard.shared.runtimeabi.RuntimeCallId
import com.akshaykadam.pixelboard.patches.shared.Constants.COMPATIBILITY_GBOARD
import com.akshaykadam.pixelboard.patches.shared.MutableMethod
import com.akshaykadam.pixelboard.patches.shared.addInstructions
import com.akshaykadam.pixelboard.patches.shared.bytecodePatch

internal val gboardAccessPointContributionsPatch = bytecodePatch(
    description = "Inject the synthetic Access Point catalog and controller delegate in one place.",
) {
    compatibleWith(COMPATIBILITY_GBOARD)
    dependsOn(gboardPatchesExtensionCarrierPatch)

    execute {
        // Newest first: 18.8.4-beta shapes (Laagh/Laaig, catalog Laucu), then
        // the 18.8.3 shapes (Lmwr/Lmyf, catalog Lxaf). Absent targets skip
        // with a warning instead of failing the whole bundle.
        val betaOrder = findMutableMethodOrNull(GboardAccessPointContributionsTargets.orderFactory1884)
        if (betaOrder != null) {
            betaOrder.applyAccessPointOrderCatalogDelegate("Laucu;")
        } else {
            val stockOrder = findMutableMethodOrNull(GboardAccessPointContributionsTargets.orderFactory)
            if (stockOrder != null) {
                stockOrder.applyAccessPointOrderCatalogDelegate("Lxaf;")
            } else {
                System.err.println(
                    "⚠️ Warning: Access point order factory not found; " +
                        "skipping (stock behaviour kept)",
                )
            }
        }
        val betaController =
            findMutableMethodOrNull(GboardAccessPointContributionsTargets.controllerConstructor1884)
        if (betaController != null) {
            betaController.applyAccessPointControllerDelegate1884()
        } else {
            val stockController =
                findMutableMethodOrNull(GboardAccessPointContributionsTargets.controllerConstructor)
            if (stockController != null) {
                stockController.applyAccessPointControllerDelegate()
            } else {
                System.err.println(
                    "⚠️ Warning: Access point controller constructor not found; " +
                        "skipping (stock behaviour kept)",
                )
            }
        }
    }
}

internal fun MutableMethod.applyAccessPointOrderCatalogDelegate(catalogType: String = "Lxaf;") {
    val call = RuntimeCallId.ACCESS_POINT_CONTRIBUTIONS_INCLUDE_ORDER_CATALOG
    val abi = RuntimeAbiCatalog.abi(call)
    val instructions = implementation?.instructions ?: return
    if (instructions.any { it.isMethodReference(abi.reference) }) return
    addInstructions(
        0,
        """
            move-object/from16 v0, p0

            move-object/from16 v1, p3

            ${RuntimeCallEmitter.invoke(call, "v0, v1")}

            move-result-object v0

            move-object/from16 p3, v0

            check-cast p3, $catalogType
        """.trimIndent(),
    )
}

/**
 * Beta controller hook. At the sole return, p0/p1 have been reused (p0 holds
 * an int result), so the stock at-return injection would pass garbage. Hook
 * right after the order helper is stored (iput-object Laaig;->d:Laagh;):
 * this is still p0 and the context field i is already set. v3 is dead there.
 */
internal fun MutableMethod.applyAccessPointControllerDelegate1884() {
    val call = RuntimeCallId.ACCESS_POINT_CONTRIBUTIONS_AFTER_CONTROLLER_CREATED
    val abi = RuntimeAbiCatalog.abi(call)
    val instructions = implementation?.instructions ?: return
    if (instructions.any { it.isMethodReference(abi.reference) }) return
    val storeIndex = instructions.indexOfFirst {
        it.isOpcode("IPUT_OBJECT") && it.isFieldReference("Laaig;->d:Laagh;")
    }
    if (storeIndex < 0) {
        System.err.println(
            "⚠️ Warning: Access point controller order-helper store not found; " +
                "skipping (stock behaviour kept)",
        )
        return
    }
    addInstructions(
        storeIndex + 1,
        """
            iget-object v3, p0, Laaig;->i:Landroid/content/Context;

            ${RuntimeCallEmitter.invoke(call, "p0, v3")}
        """.trimIndent(),
    )
}

internal fun MutableMethod.applyAccessPointControllerDelegate() {
    val call = RuntimeCallId.ACCESS_POINT_CONTRIBUTIONS_AFTER_CONTROLLER_CREATED
    val abi = RuntimeAbiCatalog.abi(call)
    val instructions = implementation?.instructions ?: return
    val returns = returnInstructionIndices().filter { instructions[it].isOpcode("RETURN_VOID") }
    if (returns.size != 1) return
    if (instructions.any { it.isMethodReference(abi.reference) }) return
    addInstructions(
        returns.single(),
        RuntimeCallEmitter.invoke(call, "p0, p1"),
    )
}
