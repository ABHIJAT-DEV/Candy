package com.akshaykadam.pixelboard.patches.gboard.features.writingtools

import com.akshaykadam.pixelboard.patches.gboard.shared.gboardPatchesExtensionCarrierPatch
import com.akshaykadam.pixelboard.patches.gboard.shared.isMethodReference
import com.akshaykadam.pixelboard.patches.gboard.shared.isOpcode
import com.akshaykadam.pixelboard.patches.gboard.shared.runtimeabi.RuntimeAbiCatalog
import com.akshaykadam.pixelboard.patches.gboard.shared.runtimeabi.RuntimeCallEmitter
import com.akshaykadam.pixelboard.patches.gboard.shared.runtimeabi.RuntimeCallId
import com.akshaykadam.pixelboard.patches.shared.BytecodePatchContext
import com.akshaykadam.pixelboard.patches.shared.Constants.COMPATIBILITY_GBOARD
import com.akshaykadam.pixelboard.patches.shared.MutableMethod
import com.akshaykadam.pixelboard.patches.shared.addInstructions
import com.akshaykadam.pixelboard.patches.shared.bytecodePatch
import com.akshaykadam.pixelboard.patches.shared.replaceInstruction
import com.android.tools.smali.dexlib2.Opcode
import com.android.tools.smali.dexlib2.iface.ClassDef
import com.android.tools.smali.dexlib2.iface.instruction.FiveRegisterInstruction
import com.android.tools.smali.dexlib2.iface.instruction.Instruction
import com.android.tools.smali.dexlib2.iface.instruction.OneRegisterInstruction
import com.android.tools.smali.dexlib2.iface.instruction.ReferenceInstruction
import com.android.tools.smali.dexlib2.iface.instruction.RegisterRangeInstruction
import com.android.tools.smali.dexlib2.iface.reference.StringReference

private const val PIXELBOARD_EXTENSION_PREFIX = "Lcom/akshaykadam/pixelboard/"
private const val CONVERSATIONAL_PROMPTER_DESCRIPTOR =
    "Lcom/google/android/libraries/inputmethod/genai/conversational/ConversationalRewritePrompterImpl;"
private const val NATIVE_PARSE_RESPONSE_DRAFTS_REF =
    "$CONVERSATIONAL_PROMPTER_DESCRIPTOR->nativeParseResponseDrafts(Ljava/lang/String;)[Ljava/lang/String;"
private const val GEN_AI_GRPC_CLIENT_TAG =
    "com/google/android/libraries/inputmethod/genai/GenAiGrpcClient"
private const val GENERATE_RESPONSE_LOG_LITERAL =
    "generateResponse request: modelVersion: %s, types: %s."

internal val gboardAiWritingToolsOpenPromptResponsePatch = bytecodePatch(
    description = "Normalize Writing Tools Open Prompt draft parsing and scope model version overrides to built-in style pills.",
) {
    compatibleWith(COMPATIBILITY_GBOARD)
    dependsOn(gboardPatchesExtensionCarrierPatch)

    execute {
        patchOpenPromptDraftParsers()
        patchGenAiGrpcClientOpenPromptScope()
    }
}

context(context: BytecodePatchContext)
private fun patchOpenPromptDraftParsers() {
    val visited = HashSet<String>()
    var patchedCallSites = 0

    while (true) {
        val targetClass = context.mutableClassDefByOrNull { classDef ->
            classDef.type !in visited &&
                !classDef.type.startsWith(PIXELBOARD_EXTENSION_PREFIX) &&
                classDef.type != CONVERSATIONAL_PROMPTER_DESCRIPTOR &&
                classDef.methods.any { method ->
                    method.implementation?.instructions?.any { instruction ->
                        instruction.isNativeParseResponseDraftsCall()
                    } == true
                }
        } ?: break

        visited += targetClass.type
        for (method in targetClass.methods) {
            val instructions = method.implementation?.instructions ?: continue
            val callIndices = instructions.indices
                .filter { idx -> instructions[idx].isNativeParseResponseDraftsCall() }
                .sortedDescending()
            for (callIdx in callIndices) {
                val argRegister = instructions[callIdx].singleStaticArgRegister() ?: continue
                method.replaceInstruction(
                    callIdx,
                    RuntimeCallEmitter.invoke(
                        RuntimeCallId.AI_WRITING_TOOLS_RUNTIME_PARSE_OPEN_PROMPT_DRAFTS,
                        "v$argRegister",
                    ),
                )
                patchedCallSites++
            }
        }
    }

    if (patchedCallSites == 0) {
        System.err.println(
            "⚠️ Warning: AI Writing Tools Open Prompt nativeParseResponseDrafts call site " +
                "not found; skipping response normalization (stock behaviour kept)",
        )
    }
}

context(context: BytecodePatchContext)
private fun patchGenAiGrpcClientOpenPromptScope() {
    val grpcClientClass = context.mutableClassDefByOrNull { classDef ->
        classDef.hasStringConstant(GEN_AI_GRPC_CLIENT_TAG)
    }
    if (grpcClientClass == null) {
        System.err.println(
            "⚠️ Warning: AI Writing Tools GenAiGrpcClient not found; " +
                "skipping Open Prompt model-version scoping",
        )
        return
    }

    val generateResponseMethod = grpcClientClass.methods.firstOrNull { method ->
        method.hasStringConstant(GENERATE_RESPONSE_LOG_LITERAL)
    }
    if (generateResponseMethod == null) {
        System.err.println(
            "⚠️ Warning: AI Writing Tools GenAiGrpcClient.generateResponse not found; " +
                "skipping Open Prompt model-version scoping",
        )
        return
    }

    val instructions = generateResponseMethod.implementation?.instructions ?: return
    val enterRef = RuntimeAbiCatalog.abi(
        RuntimeCallId.AI_WRITING_TOOLS_RUNTIME_ENTER_OPEN_PROMPT_REQUEST_SCOPE,
    ).reference
    if (instructions.any { it.isMethodReference(enterRef) }) {
        return
    }

    val exitCall = RuntimeCallEmitter.invoke(
        RuntimeCallId.AI_WRITING_TOOLS_RUNTIME_EXIT_OPEN_PROMPT_REQUEST_SCOPE,
        "",
    )
    val exitIndices = instructions.indices
        .filter { idx ->
            val opcode = instructions[idx].opcode
            opcode == Opcode.RETURN_OBJECT || opcode == Opcode.THROW
        }
        .sortedDescending()

    for (exitIdx in exitIndices) {
        val exitInstruction = instructions[exitIdx]
        val reg = (exitInstruction as OneRegisterInstruction).registerA
        val trailingInstruction = if (exitInstruction.opcode == Opcode.RETURN_OBJECT) {
            "return-object v$reg"
        } else {
            "throw v$reg"
        }
        generateResponseMethod.addInstructions(exitIdx + 1, trailingInstruction)
        generateResponseMethod.replaceInstruction(exitIdx, exitCall)
    }

    generateResponseMethod.addInstructions(
        0,
        RuntimeCallEmitter.invoke(
            RuntimeCallId.AI_WRITING_TOOLS_RUNTIME_ENTER_OPEN_PROMPT_REQUEST_SCOPE,
            "",
        ),
    )
}

private fun Instruction.isNativeParseResponseDraftsCall(): Boolean =
    (isOpcode("INVOKE_STATIC") || opcode == Opcode.INVOKE_STATIC_RANGE) &&
        isMethodReference(NATIVE_PARSE_RESPONSE_DRAFTS_REF)

private fun Instruction.singleStaticArgRegister(): Int? =
    when (this) {
        is RegisterRangeInstruction -> if (registerCount == 1) startRegister else null
        is FiveRegisterInstruction -> if (registerCount == 1) registerC else null
        else -> null
    }

private fun ClassDef.hasStringConstant(expected: String): Boolean =
    methods.any { method ->
        method.implementation?.instructions?.any { instruction ->
            (instruction.opcode == Opcode.CONST_STRING || instruction.opcode == Opcode.CONST_STRING_JUMBO) &&
                ((instruction as? ReferenceInstruction)?.reference as? StringReference)?.string == expected
        } == true
    }

private fun MutableMethod.hasStringConstant(expected: String): Boolean =
    implementation?.instructions?.any { instruction ->
        (instruction.opcode == Opcode.CONST_STRING || instruction.opcode == Opcode.CONST_STRING_JUMBO) &&
            ((instruction as? ReferenceInstruction)?.reference as? StringReference)?.string == expected
    } == true
