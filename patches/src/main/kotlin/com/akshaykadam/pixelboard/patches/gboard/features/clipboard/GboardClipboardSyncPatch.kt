package com.akshaykadam.pixelboard.patches.gboard.features.clipboard

import com.akshaykadam.pixelboard.patches.shared.Constants.COMPATIBILITY_GBOARD
import com.akshaykadam.pixelboard.patches.shared.Constants.GBOARD_18610_RELEASE
import com.akshaykadam.pixelboard.patches.shared.Constants.GBOARD_1883_RELEASE
import com.akshaykadam.pixelboard.patches.shared.Constants.GBOARD_1884_BETA
import com.akshaykadam.pixelboard.patches.shared.BytecodePatchContext
import com.akshaykadam.pixelboard.patches.shared.ExternalLabel
import com.akshaykadam.pixelboard.patches.shared.addInstructions
import com.akshaykadam.pixelboard.patches.shared.addInstructionsWithLabels
import com.akshaykadam.pixelboard.patches.shared.bytecodePatch
import com.akshaykadam.pixelboard.patches.gboard.shared.GboardMethodTarget
import com.akshaykadam.pixelboard.patches.gboard.shared.findMutableMethodOrNull
import com.akshaykadam.pixelboard.patches.gboard.shared.gboardPatchesExtensionCarrierPatch
import com.akshaykadam.pixelboard.patches.gboard.shared.isFieldReference
import com.akshaykadam.pixelboard.patches.gboard.shared.isMethodReference
import com.akshaykadam.pixelboard.patches.gboard.shared.runtimeabi.RuntimeAbiCatalog
import com.akshaykadam.pixelboard.patches.gboard.shared.runtimeabi.RuntimeCallEmitter
import com.akshaykadam.pixelboard.patches.gboard.shared.runtimeabi.RuntimeCallId
import com.android.tools.smali.dexlib2.Opcode
import com.android.tools.smali.dexlib2.builder.BuilderOffsetInstruction
import com.android.tools.smali.dexlib2.iface.instruction.ReferenceInstruction
import com.android.tools.smali.dexlib2.iface.instruction.TwoRegisterInstruction
import com.android.tools.smali.dexlib2.iface.reference.FieldReference

private val clipboardOnStartInputViewTargets = listOf(
    // Gboard 18.8.4-beta: Llkd.n(Laeup, EditorInfo, Z, Map, Ladbj)Z regs=7,
    // iget-object f:Llju; (the ClipboardDataHandler) near the top.
    GboardMethodTarget(
        "Llkd;", "n",
        listOf("Laeup;", "Landroid/view/inputmethod/EditorInfo;", "Z", "Ljava/util/Map;", "Ladbj;"), "Z",
    ),
    GboardMethodTarget(
        "Lfsp;", "fH", listOf("Lpho;", "Landroid/view/inputmethod/EditorInfo;", "Z", "Ljava/util/Map;", "Lojw;"), "Z",
    ),
    GboardMethodTarget(
        classType = "Lfrc;",
        name = "ft",
        parameterTypes = listOf(
            "Lpev;",
            "Landroid/view/inputmethod/EditorInfo;",
            "Z",
            "Ljava/util/Map;",
            "Lohr;",
        ),
        returnType = "Z",
    ),
    GboardMethodTarget(
        classType = "Lfml;",
        name = "ft",
        parameterTypes = listOf(
            "Loyg;",
            "Landroid/view/inputmethod/EditorInfo;",
            "Z",
            "Ljava/util/Map;",
            "Lobf;",
        ),
        returnType = "Z",
    ),
)

internal val gboardClipboardSyncPatch = bytecodePatch(
    description = "Synchronize clipboard history on input view start and import newly published screenshots promptly.",
) {
    compatibleWith(COMPATIBILITY_GBOARD)
    dependsOn(gboardPatchesExtensionCarrierPatch)

    execute {
        installScreenshotClipboardObserver()
        val method = clipboardOnStartInputViewTargets.firstNotNullOfOrNull { findMutableMethodOrNull(it) }
        if (method == null) {
            System.err.println(
                "⚠️ Warning: Clipboard sync onStartInputView target not found; " +
                    "skipping (stock behaviour kept)",
            )
            return@execute
        }
        val implementation = method.implementation ?: return@execute
        val instructions = implementation.instructions
        val call = RuntimeCallId.CLIPBOARD_SYNC_RUNTIME_SYNC_ON_START_INPUT_VIEW
        if (instructions.any { it.isMethodReference(RuntimeAbiCatalog.abi(call).reference) }) {
            return@execute
        }

        val igetFIndex = instructions.indexOfFirst { instruction ->
            instruction.isFieldReference("Llkd;->f:Llju;") ||
                instruction.isFieldReference("Lfsp;->f:Lfsl;") ||
                instruction.isFieldReference("Lfrc;->f:Lfqx;") ||
                instruction.isFieldReference("Lfml;->f:Lfmg;") ||
                (instruction.opcode == Opcode.IGET_OBJECT &&
                    ((instruction as? ReferenceInstruction)?.reference as? FieldReference)?.name == "f")
        }
        if (igetFIndex == -1) return@execute

        val igetInstruction = instructions[igetFIndex]
        val handlerReg = if (igetInstruction is TwoRegisterInstruction) {
            "v${igetInstruction.registerA}"
        } else {
            "p4"
        }

        // Beta keeps the 18.8.3 observer-start name: Llju.v(Z)V regs=8.
        val observerStart = if (
            packageMetadata.versionName == GBOARD_1883_RELEASE ||
            packageMetadata.versionName == GBOARD_1884_BETA
        ) "v" else "q"
        method.addInstructions(
            igetFIndex + 1,
            """
                const-string v0, "$observerStart"
                ${RuntimeCallEmitter.invoke(call, "$handlerReg, v0")}
            """.trimIndent(),
        )
    }
}

private data class ScreenshotObserverTargets(
    val handler: String,
    val importer: String,
    val start: String,
    val stop: String,
)

private fun BytecodePatchContext.installScreenshotClipboardObserver() {
    val version = packageMetadata.versionName
    val (handler, importerOwner, startName, stopName) = when (version) {
        // Gboard 18.8.4-beta: handler Llju (p observer, q name, b context, as
        // 18.8.3), importer Lljm.call regs=8, start v(Z) regs=8, stop s() regs=4.
        GBOARD_1884_BETA -> ScreenshotObserverTargets("Llju;", "Lljm;", "v", "s")
        GBOARD_1883_RELEASE -> ScreenshotObserverTargets("Lfsl;", "Lffi;", "v", "s")
        GBOARD_18610_RELEASE -> ScreenshotObserverTargets("Ljbn;", "Lipj;", "q", "n")
        else -> ScreenshotObserverTargets("Lfok;", "Lfch;", "q", "n")
    }
    val is1884 = version == GBOARD_1884_BETA
    // Beta stop s() is regs=4 with this in v3 (iput p: v1, v3).
    val stopReceiver = if (is1884) 3 else if (
        version == GBOARD_1883_RELEASE || version == GBOARD_18610_RELEASE
    ) 5 else 4
    val is1883 = version == GBOARD_1883_RELEASE
    val importScratch = if (is1883 || is1884) "v4" else if (stopReceiver == 5) "v2" else "v1"
    val observerField = "$handler->p:Landroid/database/ContentObserver;"
    val contextField = "$handler->${if (is1883 || is1884) "b" else "c"}:Landroid/content/Context;"
    // Beta importer: uri v7, name v1 (iput q: v1, v0), regs=8.
    val importUri = if (is1884) "v7" else if (is1883) "v9" else "v4"
    val importName = if (is1883 || is1884) "v1" else "p0"
    val importNameRegister = if (is1883 || is1884) 1 else 13
    val importRegisterCount = if (is1884) 8 else if (is1883) 10 else 14
    val startMethod = findMutableMethodOrNull(GboardMethodTarget(handler, startName, listOf("Z"), "V"))
    val stopMethod = findMutableMethodOrNull(GboardMethodTarget(handler, stopName, emptyList(), "V"))
    val importMethod = findMutableMethodOrNull(
        GboardMethodTarget(importerOwner, "call", emptyList(), "Ljava/lang/Object;"),
    )
    if (startMethod == null || stopMethod == null || importMethod == null) {
        System.err.println(
            "⚠️ Warning: Screenshot clipboard observer targets not found; " +
                "skipping (stock behaviour kept)",
        )
        return
    }

    val start = startMethod.implementation ?: return
    val stop = stopMethod.implementation ?: return
    val importer = importMethod.implementation ?: return
    if (start.registerCount != 8 || stop.registerCount != stopReceiver + 1 || importer.registerCount != importRegisterCount) return

    val startIndex = start.instructions.indexOfFirst {
        it.isFieldReference(observerField) && it.opcode == Opcode.IPUT_OBJECT &&
            (it as? TwoRegisterInstruction)?.registerA == 7 && it.registerB == 6
    }
    val stopIndex = stop.instructions.indexOfFirst {
        it.isFieldReference(observerField) && it.opcode == Opcode.IPUT_OBJECT &&
            (it as? TwoRegisterInstruction)?.registerA == 1 && it.registerB == stopReceiver
    }
    val importIndex = importer.instructions.indexOfFirst {
        it.isFieldReference("$handler->q:Ljava/lang/String;") && it.opcode == Opcode.IPUT_OBJECT &&
            (it as? TwoRegisterInstruction)?.registerA == importNameRegister && it.registerB == 0
    }
    if (startIndex < 0 || stopIndex < 0 || importIndex < 1) return
    val existingGuard = importer.instructions[importIndex - 1] as? BuilderOffsetInstruction ?: return
    if (existingGuard.opcode != Opcode.IF_NEZ) return
    val skipImport = importer.instructions.getOrNull(existingGuard.target.location.index) ?: return
    if (skipImport.opcode != Opcode.RETURN_OBJECT) return

    val startCall = RuntimeCallId.SCREENSHOT_CLIPBOARD_START_WATCHING
    if (start.instructions.any { it.isMethodReference(RuntimeAbiCatalog.abi(startCall).reference) }) return
    startMethod.addInstructions(
        startIndex + 1,
        """
            iget-object v2, p0, $contextField
            ${RuntimeCallEmitter.invoke(startCall, "v2, p1")}
        """.trimIndent(),
    )
    stopMethod.addInstructions(
        stopIndex + 1,
        RuntimeCallEmitter.invoke(RuntimeCallId.SCREENSHOT_CLIPBOARD_STOP_WATCHING, "v0"),
    )
    importMethod.addInstructionsWithLabels(
        importIndex,
        """
            iget-object $importScratch, v0, $contextField
            ${RuntimeCallEmitter.invoke(RuntimeCallId.SCREENSHOT_CLIPBOARD_SHOULD_IMPORT, "$importScratch, $importUri, $importName")}
            move-result $importScratch
            if-eqz $importScratch, :pixelboard_skip_screenshot
        """.trimIndent(),
        ExternalLabel("pixelboard_skip_screenshot", skipImport),
    )
}
