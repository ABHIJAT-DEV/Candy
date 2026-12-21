package com.akshaykadam.pixelboard.patches.gboard.features.writingtools

import com.akshaykadam.pixelboard.patches.shared.addInstructions
import com.akshaykadam.pixelboard.patches.shared.addInstructionsWithLabels
import com.akshaykadam.pixelboard.patches.shared.bytecodePatch
import com.akshaykadam.pixelboard.patches.shared.MutableMethod
import com.akshaykadam.pixelboard.patches.shared.ExternalLabel
import com.android.tools.smali.dexlib2.Opcode
import com.android.tools.smali.dexlib2.iface.instruction.FiveRegisterInstruction
import com.android.tools.smali.dexlib2.iface.instruction.OneRegisterInstruction
import com.android.tools.smali.dexlib2.iface.instruction.TwoRegisterInstruction
import com.akshaykadam.pixelboard.patches.gboard.shared.GboardFlagFamilyFeature
import com.akshaykadam.pixelboard.patches.gboard.shared.GboardMethodTarget
import com.akshaykadam.pixelboard.patches.gboard.shared.findMutableMethodOrNull
import com.akshaykadam.pixelboard.patches.gboard.shared.gboardFlagFamilyFeaturePatch
import com.akshaykadam.pixelboard.patches.gboard.shared.gboardPatchesExtensionCarrierPatch
import com.akshaykadam.pixelboard.patches.gboard.shared.isFieldReference
import com.akshaykadam.pixelboard.patches.gboard.shared.isMethodReference
import com.akshaykadam.pixelboard.patches.gboard.shared.runtimeabi.RuntimeCallEmitter
import com.akshaykadam.pixelboard.patches.gboard.shared.runtimeabi.RuntimeCallId
import com.akshaykadam.pixelboard.patches.gboard.shared.runtimeabi.RuntimeAbiCatalog
import com.akshaykadam.pixelboard.patches.shared.Constants.COMPATIBILITY_GBOARD

internal val gboardAiWritingToolsFlagValuePatch = gboardFlagFamilyFeaturePatch(
    description = "Enable Writing Tools and official backend selector with 18.0.3 typed flag tuple.",
    feature = GboardFlagFamilyFeature.AI_WRITING_TOOLS,
)

private val autoFixRouteBuilder = GboardMethodTarget(
    classType = "Lrzb;",
    name = "v",
    parameterTypes = emptyList(),
    returnType = "Lvvw;",
)

private val autoFixAmbiguityGate = GboardMethodTarget(
    classType = "Lgwf;",
    name = "a",
    parameterTypes = listOf("Lgwo;"),
    returnType = "Llyg;",
)

private val genAiVoiceEditInit = GboardMethodTarget(
    classType = "Lifn;",
    name = "c",
    parameterTypes = listOf(
        "Lcom/google/android/apps/inputmethod/libs/nga/impl/input/NgaInputManager;",
        "Lhmi;",
    ),
    returnType = "V",
)

private val smartEditInit = GboardMethodTarget(
    classType = "Lifn;",
    name = "d",
    parameterTypes = emptyList(),
    returnType = "V",
)

// 18.8.4-beta bindings (dex-verified). Candidate lists below are newest-first;
// each sub-hook fails soft with a warning when no candidate matches its shape.
private val autoFixRouteBuilder1884 = GboardMethodTarget(
    classType = "Lohz;",
    name = "<init>",
    parameterTypes = emptyList(),
    returnType = "V",
)

private val autoFixAmbiguityGate1884 = GboardMethodTarget(
    classType = "Lohz;",
    name = "a",
    parameterTypes = listOf("Loil;"),
    returnType = "Logx;",
)

private val genAiVoiceEditInit1884 = GboardMethodTarget(
    classType = "Lroh;",
    name = "c",
    parameterTypes = listOf(
        "Lcom/google/android/apps/inputmethod/libs/nga/impl/input/NgaInputManager;",
        "Lpuv;",
    ),
    returnType = "V",
)

private val smartEditInit1884 = GboardMethodTarget(
    classType = "Lcom/google/android/apps/inputmethod/libs/nga/impl/input/NgaInputManager;",
    name = "<init>",
    parameterTypes = listOf(
        "Landroid/content/Context;", "Lakse;", "Lrpf;", "Lrtz;", "Lrop;", "Laksd;",
        "Landroid/view/inputmethod/EditorInfo;", "Lrsg;", "Lroo;", "Lwas;", "Lattg;", "Lanck;",
    ),
    returnType = "V",
)

private val genAiClientRefresh = GboardMethodTarget(
    classType = "Lcom/google/android/apps/inputmethod/libs/nga/impl/input/NgaInputManager;",
    name = "e",
    parameterTypes = emptyList(),
    returnType = "V",
)

private val genAiInitClientTypeRuntime =
    RuntimeCallId.AI_WRITING_TOOLS_VOICE_COMMAND_RUNTIME_APPLY_GEN_AI_INIT_CLIENT_TYPE
private val smartEditInitClientTypeRuntime =
    RuntimeCallId.AI_WRITING_TOOLS_VOICE_COMMAND_RUNTIME_APPLY_SMART_EDIT_INIT_CLIENT_TYPE
private val rememberGenAiInitRuntime =
    RuntimeCallId.AI_WRITING_TOOLS_VOICE_COMMAND_RUNTIME_REMEMBER_GEN_AI_INIT_CALL
private val beginGenAiRefreshRuntime =
    RuntimeCallId.AI_WRITING_TOOLS_VOICE_COMMAND_RUNTIME_BEGIN_GEN_AI_REFRESH
private val observeGenAiRefreshRuntime =
    RuntimeCallId.AI_WRITING_TOOLS_VOICE_COMMAND_RUNTIME_OBSERVE_GEN_AI_REFRESH_CLIENT_TYPE
private val finishGenAiRefreshRuntime =
    RuntimeCallId.AI_WRITING_TOOLS_VOICE_COMMAND_RUNTIME_FINISH_GEN_AI_REFRESH

internal val gboardAiWritingTools1803AutoFixRoutePatch = bytecodePatch(
    description = "Add 18.0.3 INTENT_AUTO_FIX to official Writing Tools v2 route set.",
) {
    compatibleWith(COMPATIBILITY_GBOARD)

    execute {
        val beta = findMutableMethodOrNull(autoFixRouteBuilder1884)
        if (beta != null) {
            beta.applyAutoFixRoute(
                enumField = "Lbaub;->c:Lbaub;",
                builderInit = "Lauba;-><init>(I)V",
                addMethod = "Lauba;->h(Ljava/lang/Object;)V",
                freezeMethod = "Lauba;->g()Laubf;",
                registerCount = 10,
                valueRegister = 2,
            )
            return@execute
        }
        val stock = findMutableMethodOrNull(autoFixRouteBuilder)
        if (stock == null) {
            warnWritingToolsSubHook("AutoFix route")
            return@execute
        }
        stock.applyAutoFixRoute(
            enumField = "Lzxi;->c:Lzxi;",
            builderInit = "Lvvl;-><init>(I)V",
            addMethod = "Lvvr;->h(Ljava/lang/Object;)V",
            freezeMethod = "Lvvr;->g()Lvvw;",
            registerCount = 3,
            valueRegister = 1,
        )
    }
}

internal val gboardAiWritingTools1803AutoFixAcceptancePatch = bytecodePatch(
    description = "Allow 18.0.3 MobileBERT verified INTENT_AUTO_FIX to pass V2 disambiguation.",
) {
    compatibleWith(COMPATIBILITY_GBOARD)

    execute {
        val beta = findMutableMethodOrNull(autoFixAmbiguityGate1884)
        if (beta != null) {
            beta.applyAutoFixAcceptance(
                enumField = "Lbaub;->c:Lbaub;",
                acceptField = "Logx;->e:Logx;",
                intentLoad = """
                    invoke-virtual {p1}, Loil;->f()Lbaub;
                    move-result-object v0
                """.trimIndent(),
            )
            return@execute
        }
        val stock = findMutableMethodOrNull(autoFixAmbiguityGate)
        if (stock == null) {
            warnWritingToolsSubHook("AutoFix ambiguity gate")
            return@execute
        }
        stock.applyAutoFixAcceptance(
            enumField = "Lzxi;->c:Lzxi;",
            acceptField = "Llyg;->e:Llyg;",
            intentLoad = "iget-object v0, p1, Lgwo;->a:Lzxi;",
        )
    }
}

internal val gboardAiWritingTools1803GenAiInitPatch = bytecodePatch(
    description = "Support transient UNKNOWN client type at 18.0.3 GenAI voice-edit initialization point.",
) {
    compatibleWith(COMPATIBILITY_GBOARD)
    dependsOn(gboardPatchesExtensionCarrierPatch)

    execute {
        val beta = findMutableMethodOrNull(genAiVoiceEditInit1884)
        if (beta != null) {
            // v1 is reused for the 'clientType' string, so save the client type in v3.
            beta.applyGenAiInitClientTypeCompatibility(
                predicate = "Laldd;->g(Lwty;)Z",
                producerField = "Lrjy;->i:Lwty;",
                saveRegister = 3,
            )
            return@execute
        }
        val stock = findMutableMethodOrNull(genAiVoiceEditInit)
        if (stock == null) {
            warnWritingToolsSubHook("GenAI voice-edit init")
            return@execute
        }
        stock.applyGenAiInitClientTypeCompatibility(
            predicate = "Lunb;->cH(Lknm;)Z",
            producerField = "Lidr;->j:Lknm;",
            saveRegister = 1,
        )
    }
}

internal val gboardAiWritingTools1803SmartEditInitPatch = bytecodePatch(
    description = "Support transient UNKNOWN client type at 18.0.3 SmartEdit initialization point.",
) {
    compatibleWith(COMPATIBILITY_GBOARD)
    dependsOn(gboardPatchesExtensionCarrierPatch)

    execute {
        // 18.8.4-beta inlines SmartEdit init into NgaInputManager.<init> (regs=20):
        // producer Lrjy;->i:Lwty; at unit 6, predicate Laldd;->g(Lwty;)Z at unit 15.
        // v6 is free across the predicate (v1 is reused for the 'clientType' string).
        val beta = findMutableMethodOrNull(smartEditInit1884)
        if (beta != null) {
            beta.applySmartEditInitClientTypeCompatibility(
                registerCount = 20,
                predicate = "Laldd;->g(Lwty;)Z",
                producerField = "Lrjy;->i:Lwty;",
                clientRegister = 0,
                saveRegister = 6,
            )
            return@execute
        }
        val stock = findMutableMethodOrNull(smartEditInit)
        if (stock == null) {
            warnWritingToolsSubHook("SmartEdit init")
            return@execute
        }
        stock.applySmartEditInitClientTypeCompatibility(
            registerCount = 19,
            predicate = "Lunb;->cG(Lknm;)Z",
            producerField = "Lidr;->j:Lknm;",
            clientRegister = 10,
            saveRegister = 11,
        )
    }
}

internal val gboardAiWritingTools1803GenAiRefreshPatch = bytecodePatch(
    description = "Retry missing GenAI manager after 18.0.3 Smart Dictation client refresh.",
) {
    compatibleWith(COMPATIBILITY_GBOARD)
    dependsOn(gboardPatchesExtensionCarrierPatch)

    execute {
        val method = findMutableMethodOrNull(genAiClientRefresh)
        if (method == null) {
            warnWritingToolsSubHook("GenAI client refresh")
            return@execute
        }
        // Same NgaInputManager.e()V target on both lines; only the client-type
        // predicate/producer pair changed (18.8.4-beta: Laldd;->e + Lrjy;->i).
        val instructions = method.implementation?.instructions.orEmpty()
        when {
            instructions.any { it.isMethodReference("Laldd;->e(Lwty;)Z") } ->
                method.applyGenAiClientRefreshRetry(
                    predicate = "Laldd;->e(Lwty;)Z",
                    producerField = "Lrjy;->i:Lwty;",
                )
            instructions.any { it.isMethodReference("Lunb;->cH(Lknm;)Z") } ->
                method.applyGenAiClientRefreshRetry(
                    predicate = "Lunb;->cH(Lknm;)Z",
                    producerField = "Lidr;->j:Lknm;",
                )
            else -> warnWritingToolsSubHook("GenAI client refresh")
        }
    }
}

private fun warnWritingToolsSubHook(name: String) {
    System.err.println(
        "⚠️ Warning: AI Writing Tools sub-hook '$name' did not match this Gboard " +
            "build; skipping it (stock behaviour kept)",
    )
}

private fun MutableMethod.applyAutoFixRoute(
    enumField: String,
    builderInit: String,
    addMethod: String,
    freezeMethod: String,
    registerCount: Int,
    valueRegister: Int,
) {
    val instructions = implementation?.instructions
    if (instructions == null || implementation?.registerCount != registerCount) {
        warnWritingToolsSubHook("AutoFix route")
        return
    }

    val existing = instructions.count { it.isFieldReference(enumField) }
    if (existing != 0) {
        check(existing == 1) { "Duplicate INTENT_AUTO_FIX route entries" }
        return
    }

    val builderInitIndices = instructions.indices.filter {
        instructions[it].isMethodReference(builderInit)
    }
    if (builderInitIndices.size != 1) {
        warnWritingToolsSubHook("AutoFix route")
        return
    }
    val builderInitInstruction =
        instructions[builderInitIndices.single()] as? FiveRegisterInstruction
    if (builderInitInstruction == null || builderInitInstruction.registerCount != 2 ||
        builderInitInstruction.registerC != 0 || builderInitInstruction.registerD != 1
    ) {
        warnWritingToolsSubHook("AutoFix route")
        return
    }

    val freezeCalls = instructions.count { it.isMethodReference(freezeMethod) }
    if (freezeCalls != 1) {
        warnWritingToolsSubHook("AutoFix route")
        return
    }
    addInstructions(
        builderInitIndices.single() + 1,
        """
            sget-object v$valueRegister, $enumField
            invoke-virtual {v0, v$valueRegister}, $addMethod
        """.trimIndent(),
    )
}

private fun MutableMethod.applyAutoFixAcceptance(
    enumField: String,
    acceptField: String,
    intentLoad: String,
) {
    val instructions = implementation?.instructions
    if (instructions == null || implementation?.registerCount != 6) {
        warnWritingToolsSubHook("AutoFix ambiguity gate")
        return
    }

    val existing = instructions.count { it.isFieldReference(enumField) }
    if (existing != 0) {
        check(existing == 1) { "Duplicate INTENT_AUTO_FIX ambiguity delegates" }
        return
    }

    val continuation = instructions.firstOrNull() ?: return
    addInstructionsWithLabels(
        0,
        """
            $intentLoad
            sget-object v1, $enumField
            if-ne v0, v1, :jasondev_auto_fix_stock_ambiguity
            sget-object v0, $acceptField
            return-object v0
        """.trimIndent(),
        ExternalLabel("jasondev_auto_fix_stock_ambiguity", continuation),
    )
}

private fun MutableMethod.applyGenAiInitClientTypeCompatibility(
    predicate: String,
    producerField: String,
    saveRegister: Int,
) {
    val instructions = implementation?.instructions
    if (instructions == null || implementation?.registerCount != 7) {
        warnWritingToolsSubHook("GenAI voice-edit init")
        return
    }

    val rememberRuntimeReference = RuntimeAbiCatalog.abi(rememberGenAiInitRuntime).reference
    val rememberCalls = instructions.count { it.isMethodReference(rememberRuntimeReference) }
    if (rememberCalls == 0) {
        addInstructions(
            0,
            RuntimeCallEmitter.invoke(rememberGenAiInitRuntime, "p0, p1, p2"),
        )
    } else {
        check(rememberCalls == 1) { "Duplicate 18.0.3 GenAI init remember delegates" }
    }

    val runtimeReference = RuntimeAbiCatalog.abi(genAiInitClientTypeRuntime).reference
    val existing = instructions.count { it.isMethodReference(runtimeReference) }
    if (existing != 0) {
        check(existing == 1) { "Duplicate 18.0.3 GenAI init compatibility delegates" }
        return
    }

    val predicateIndices = instructions.indices.filter {
        instructions[it].isMethodReference(predicate)
    }
    if (predicateIndices.size != 1) {
        warnWritingToolsSubHook("GenAI voice-edit init")
        return
    }
    val predicateIndex = predicateIndices.single()
    val predicateInstruction = instructions[predicateIndex] as? FiveRegisterInstruction
    if (predicateInstruction == null || predicateInstruction.registerCount != 1 ||
        predicateInstruction.registerC != 0
    ) {
        warnWritingToolsSubHook("GenAI voice-edit init")
        return
    }
    val moveResult = instructions.getOrNull(predicateIndex + 1) as? OneRegisterInstruction
    if (moveResult == null || moveResult.opcode != Opcode.MOVE_RESULT || moveResult.registerA != 0) {
        warnWritingToolsSubHook("GenAI voice-edit init")
        return
    }

    val clientProducerIndices = instructions.indices.filter { index ->
        index < predicateIndex &&
            instructions[index].isFieldReference(producerField) &&
            (instructions[index] as? TwoRegisterInstruction)?.let { producer ->
                producer.opcode == Opcode.IGET_OBJECT && producer.registerA == 0
            } == true
    }
    if (clientProducerIndices.size != 1) {
        warnWritingToolsSubHook("GenAI voice-edit init")
        return
    }

    addInstructions(
        predicateIndex + 2,
        """
            ${RuntimeCallEmitter.invoke(genAiInitClientTypeRuntime, "v$saveRegister, v0")}
            move-result v0
        """.trimIndent(),
    )
    addInstructions(clientProducerIndices.single() + 1, "move-object v$saveRegister, v0")
}

private fun MutableMethod.applyGenAiClientRefreshRetry(
    predicate: String,
    producerField: String,
) {
    val instructions = implementation?.instructions
    if (instructions == null || implementation?.registerCount != 4) {
        warnWritingToolsSubHook("GenAI client refresh")
        return
    }

    val beginReference = RuntimeAbiCatalog.abi(beginGenAiRefreshRuntime).reference
    val observeReference = RuntimeAbiCatalog.abi(observeGenAiRefreshRuntime).reference
    val finishReference = RuntimeAbiCatalog.abi(finishGenAiRefreshRuntime).reference
    val beginCalls = instructions.count { it.isMethodReference(beginReference) }
    val observeCalls = instructions.count { it.isMethodReference(observeReference) }
    val finishCalls = instructions.count { it.isMethodReference(finishReference) }
    if (beginCalls + observeCalls + finishCalls != 0) {
        check(beginCalls == 1 && observeCalls == 1 && finishCalls == 1) {
            "Incomplete 18.0.3 GenAI client refresh delegates"
        }
        return
    }

    val predicateIndices = instructions.indices.filter {
        instructions[it].isMethodReference(predicate)
    }
    if (predicateIndices.size != 1) {
        warnWritingToolsSubHook("GenAI client refresh")
        return
    }
    val predicateIndex = predicateIndices.single()
    val predicateInstruction = instructions[predicateIndex] as? FiveRegisterInstruction
    if (predicateInstruction == null || predicateInstruction.registerCount != 1 ||
        predicateInstruction.registerC != 0
    ) {
        warnWritingToolsSubHook("GenAI client refresh")
        return
    }
    val clientProducerIndices = instructions.indices.filter { index ->
        index < predicateIndex &&
            instructions[index].isFieldReference(producerField) &&
            (instructions[index] as? TwoRegisterInstruction)?.let { producer ->
                producer.opcode == Opcode.IGET_OBJECT && producer.registerA == 0
            } == true
    }
    if (clientProducerIndices.size != 1) {
        warnWritingToolsSubHook("GenAI client refresh")
        return
    }
    val returns = instructions.indices.filter { instructions[it].opcode == Opcode.RETURN_VOID }
    if (returns.size != 1) {
        warnWritingToolsSubHook("GenAI client refresh")
        return
    }

    addInstructions(
        returns.single(),
        RuntimeCallEmitter.invoke(finishGenAiRefreshRuntime, "p0"),
    )
    addInstructions(
        clientProducerIndices.single() + 1,
        RuntimeCallEmitter.invoke(observeGenAiRefreshRuntime, "p0, v0"),
    )
    addInstructions(0, RuntimeCallEmitter.invoke(beginGenAiRefreshRuntime, "p0"))
}

private fun MutableMethod.applySmartEditInitClientTypeCompatibility(
    registerCount: Int,
    predicate: String,
    producerField: String,
    clientRegister: Int,
    saveRegister: Int,
) {
    val instructions = implementation?.instructions
    if (instructions == null || implementation?.registerCount != registerCount) {
        warnWritingToolsSubHook("SmartEdit init")
        return
    }

    val runtimeReference = RuntimeAbiCatalog.abi(smartEditInitClientTypeRuntime).reference
    val existing = instructions.count { it.isMethodReference(runtimeReference) }
    if (existing != 0) {
        check(existing == 1) { "Duplicate 18.0.3 SmartEdit init compatibility delegates" }
        return
    }

    val predicateIndices = instructions.indices.filter {
        instructions[it].isMethodReference(predicate)
    }
    if (predicateIndices.size != 1) {
        warnWritingToolsSubHook("SmartEdit init")
        return
    }
    val predicateIndex = predicateIndices.single()
    val predicateInstruction = instructions[predicateIndex] as? FiveRegisterInstruction
    if (predicateInstruction == null || predicateInstruction.registerCount != 1 ||
        predicateInstruction.registerC != clientRegister
    ) {
        warnWritingToolsSubHook("SmartEdit init")
        return
    }
    val moveResult = instructions.getOrNull(predicateIndex + 1) as? OneRegisterInstruction
    if (moveResult == null || moveResult.opcode != Opcode.MOVE_RESULT ||
        moveResult.registerA != clientRegister
    ) {
        warnWritingToolsSubHook("SmartEdit init")
        return
    }

    val clientProducerIndices = instructions.indices.filter { index ->
        index < predicateIndex &&
            instructions[index].isFieldReference(producerField) &&
            (instructions[index] as? TwoRegisterInstruction)?.let { producer ->
                producer.opcode == Opcode.IGET_OBJECT && producer.registerA == clientRegister
            } == true
    }
    if (clientProducerIndices.size != 1) {
        warnWritingToolsSubHook("SmartEdit init")
        return
    }

    addInstructions(
        predicateIndex + 2,
        """
            ${RuntimeCallEmitter.invoke(
                smartEditInitClientTypeRuntime,
                "v$saveRegister, v$clientRegister",
            )}
            move-result v$clientRegister
        """.trimIndent(),
    )
    addInstructions(
        clientProducerIndices.single() + 1,
        "move-object v$saveRegister, v$clientRegister",
    )
}
