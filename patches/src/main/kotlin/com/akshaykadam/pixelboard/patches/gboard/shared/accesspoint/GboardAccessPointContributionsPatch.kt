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
        // Targets are the 18.8.3 shapes (Lmwr/Lmyf); on other versions they are
        // absent and this patch skips instead of failing the whole bundle.
        findMutableMethodOrNull(GboardAccessPointContributionsTargets.orderFactory)
            ?.applyAccessPointOrderCatalogDelegate()
        findMutableMethodOrNull(GboardAccessPointContributionsTargets.controllerConstructor)
            ?.applyAccessPointControllerDelegate()
    }
}

internal fun MutableMethod.applyAccessPointOrderCatalogDelegate() {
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

            check-cast p3, Lxaf;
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
