package com.akshaykadam.pixelboard.patches.gboard.features.writingtools

import com.akshaykadam.pixelboard.patches.gboard.shared.gboardPatchesExtensionCarrierPatch
import com.akshaykadam.pixelboard.patches.gboard.shared.runtimeabi.RuntimeAbiCatalog
import com.akshaykadam.pixelboard.patches.gboard.shared.runtimeabi.RuntimeCallId
import com.akshaykadam.pixelboard.patches.shared.Constants.COMPATIBILITY_GBOARD
import com.akshaykadam.pixelboard.patches.shared.addInstructions
import com.akshaykadam.pixelboard.patches.shared.bytecodePatch
import com.android.tools.smali.dexlib2.AccessFlags
import com.android.tools.smali.dexlib2.Opcode
import com.android.tools.smali.dexlib2.iface.ClassDef
import com.android.tools.smali.dexlib2.iface.instruction.OneRegisterInstruction
import com.android.tools.smali.dexlib2.iface.instruction.ReferenceInstruction
import com.android.tools.smali.dexlib2.iface.reference.StringReference

private const val MODULAR_PROMPT_TEMPLATES_SUFFIX = "/ModularPromptTemplates;"
private const val SMART_REPLY_FETCHER_MARKER =
    "com/google/android/apps/inputmethod/libs/jarvis/suggestions/impl/SmartReplySuggestionFetcher"
private const val CONVERSATION_DATA_MARKER = "SuperIconConversationData(messages="
private const val CONVERSATION_MESSAGE_MARKER = "SuperIconConversationMessage(isSent="
private const val CONTEXT_TYPE = "Landroid/content/Context;"
private const val STRING_TYPE = "Ljava/lang/String;"
private const val LIST_TYPE = "Ljava/util/List;"
private const val DESUGARED_OPTIONAL_TYPE = "Lj$/util/Optional;"
private const val JAVA_OPTIONAL_TYPE = "Ljava/util/Optional;"

private fun ClassDef.containsStringLiteral(needle: String): Boolean = methods.any { method ->
    method.implementation?.instructions?.any { insn ->
        val ref = (insn as? ReferenceInstruction)?.reference
        (ref as? StringReference)?.string?.contains(needle) == true
    } == true
}

private fun String.toBinaryClassName(): String =
    removePrefix("L").removeSuffix(";").replace('/', '.')

internal val gboardAiWritingToolsScreenContextPatch = bytecodePatch(
    description = "Inject optional Accessibility screen context into ModularPromptTemplates (adzb.d) and SmartReplySuggestionFetcher when native ASI context is empty.",
) {
    compatibleWith(COMPATIBILITY_GBOARD)
    dependsOn(gboardPatchesExtensionCarrierPatch)

    execute {
        val targetClass = mutableClassDefByOrNull { classDef ->
            classDef.type.endsWith(MODULAR_PROMPT_TEMPLATES_SUFFIX)
        }
        if (targetClass == null) {
            System.err.println(
                "⚠️ Warning: ModularPromptTemplates class not found; skipping screen-context hook",
            )
        } else {
            val enrichRef = RuntimeAbiCatalog.abi(
                RuntimeCallId.AI_WRITING_TOOLS_SCREEN_CONTEXT_ENRICH_PROMPT_PROTO,
            ).reference
            val inspectRenderedRef = RuntimeAbiCatalog.abi(
                RuntimeCallId.AI_WRITING_TOOLS_SCREEN_CONTEXT_INSPECT_RENDERED_PROMPT,
            ).reference

            var hookedCount = 0
            for (method in targetClass.methods) {
                if (!AccessFlags.STATIC.isSet(method.accessFlags) ||
                    method.returnType != STRING_TYPE ||
                    method.parameterTypes.size != 3 ||
                    method.parameterTypes[0].toString() != CONTEXT_TYPE
                ) {
                    continue
                }

                val p1 = method.parameterTypes[1].toString()
                val p2 = method.parameterTypes[2].toString()
                val protoRegister = when {
                    // a(Context, adzb, String) -> downloaded template path
                    p1.startsWith("L") && p1 != STRING_TYPE && p2 == STRING_TYPE -> "p1"
                    // b(Context, String, adzb) -> built-in fallback template path
                    p1 == STRING_TYPE && p2.startsWith("L") && p2 != STRING_TYPE -> "p2"
                    else -> null
                } ?: continue

                // Hook return sites first (reverse order) so index 0 insertion doesn't shift indices
                val instructions = method.implementation?.instructions
                if (instructions != null) {
                    val returnIndices = instructions.mapIndexedNotNull { index, insn ->
                        if (insn.opcode == Opcode.RETURN_OBJECT) index else null
                    }.reversed()
                    for (retIdx in returnIndices) {
                        val reg = (instructions.elementAt(retIdx) as OneRegisterInstruction).registerA
                        if (reg > 255) continue
                        method.addInstructions(
                            retIdx,
                            """
                                invoke-static/range { v$reg .. v$reg }, $inspectRenderedRef
                                move-result-object v$reg
                            """.trimIndent(),
                        )
                    }
                }

                method.addInstructions(
                    0,
                    """
                        invoke-static/range { $protoRegister .. $protoRegister }, $enrichRef
                    """.trimIndent(),
                )
                hookedCount++
            }

            if (hookedCount == 0) {
                System.err.println(
                    "⚠️ Warning: No ModularPromptTemplates(Context, proto/String) methods found on ${targetClass.type}; skipping prompt-proto hook",
                )
            }
        }

        // Hook SmartReplySuggestionFetcher.b(aicp) to supply SuperIconConversationData when empty
        val smartReplyFetcherClass = mutableClassDefByOrNull { classDef ->
            classDef.containsStringLiteral(SMART_REPLY_FETCHER_MARKER) &&
                classDef.methods.any { it.name == "<clinit>" } &&
                classDef.methods.any { m ->
                    AccessFlags.STATIC.isSet(m.accessFlags) &&
                        m.parameterTypes.size == 1 &&
                        (m.returnType == DESUGARED_OPTIONAL_TYPE ||
                            m.returnType == JAVA_OPTIONAL_TYPE)
                }
        }
        val conversationDataClass = mutableClassDefByOrNull { classDef ->
            classDef.containsStringLiteral(CONVERSATION_DATA_MARKER) &&
                classDef.methods.any { m ->
                    m.name == "<init>" &&
                        m.parameterTypes.size == 2 &&
                        m.parameterTypes[0].toString() == LIST_TYPE &&
                        m.parameterTypes[1].toString() == STRING_TYPE
                }
        }
        val conversationMessageClass = mutableClassDefByOrNull { classDef ->
            classDef.containsStringLiteral(CONVERSATION_MESSAGE_MARKER) &&
                classDef.methods.any { m ->
                    m.name == "<init>" &&
                        m.parameterTypes.size == 4 &&
                        m.parameterTypes[0].toString() == "Z" &&
                        m.parameterTypes[1].toString() == STRING_TYPE &&
                        m.parameterTypes[2].toString() == STRING_TYPE &&
                        m.parameterTypes[3].toString() == STRING_TYPE
                }
        }

        if (smartReplyFetcherClass == null ||
            conversationDataClass == null ||
            conversationMessageClass == null
        ) {
            System.err.println(
                "⚠️ Warning: SmartReplySuggestionFetcher or SuperIconConversationData classes not found; skipping Smart Reply hook",
            )
            return@execute
        }

        val configureRef = RuntimeAbiCatalog.abi(
            RuntimeCallId.AI_WRITING_TOOLS_SCREEN_CONTEXT_CONFIGURE_CONVERSATION_CLASSES,
        ).reference
        val provideRef = RuntimeAbiCatalog.abi(
            RuntimeCallId.AI_WRITING_TOOLS_SCREEN_CONTEXT_PROVIDE_CONVERSATION_DATA,
        ).reference

        val clinit = smartReplyFetcherClass.methods.firstOrNull { it.name == "<clinit>" }
        if (clinit != null && (clinit.implementation?.registerCount ?: 0) >= 2) {
            val convBinaryName = conversationDataClass.type.toBinaryClassName()
            val msgBinaryName = conversationMessageClass.type.toBinaryClassName()
            clinit.addInstructions(
                0,
                """
                    const-string v0, "$convBinaryName"
                    const-string v1, "$msgBinaryName"
                    invoke-static { v0, v1 }, $configureRef
                """.trimIndent(),
            )
        } else {
            System.err.println(
                "⚠️ Warning: SmartReplySuggestionFetcher.<clinit> unavailable; skipping Smart Reply hook",
            )
            return@execute
        }

        var smartReplyHooked = 0
        for (method in smartReplyFetcherClass.methods) {
            if (!AccessFlags.STATIC.isSet(method.accessFlags) ||
                method.parameterTypes.size != 1 ||
                (method.returnType != DESUGARED_OPTIONAL_TYPE &&
                    method.returnType != JAVA_OPTIONAL_TYPE)
            ) {
                continue
            }
            val instructions = method.implementation?.instructions ?: continue
            val returnIndices = instructions.mapIndexedNotNull { index, insn ->
                if (insn.opcode == Opcode.RETURN_OBJECT) index else null
            }.reversed()

            for (retIdx in returnIndices) {
                val reg = (instructions.elementAt(retIdx) as OneRegisterInstruction).registerA
                if (reg > 255) continue
                method.addInstructions(
                    retIdx,
                    """
                        invoke-static/range { v$reg .. v$reg }, $provideRef
                        move-result-object v$reg
                        check-cast v$reg, ${method.returnType}
                    """.trimIndent(),
                )
                smartReplyHooked++
            }
        }

        if (smartReplyHooked == 0) {
            System.err.println(
                "⚠️ Warning: No static Optional SmartReplySuggestionFetcher getter found on ${smartReplyFetcherClass.type}",
            )
        }
    }
}
