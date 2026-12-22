package com.akshaykadam.pixelboard.patches.gboard.features.writingtools

import com.akshaykadam.pixelboard.patches.gboard.shared.gboardPatchesExtensionCarrierPatch
import com.akshaykadam.pixelboard.patches.gboard.shared.runtimeabi.RuntimeAbiCatalog
import com.akshaykadam.pixelboard.patches.gboard.shared.runtimeabi.RuntimeCallId
import com.akshaykadam.pixelboard.patches.shared.Constants.COMPATIBILITY_GBOARD
import com.akshaykadam.pixelboard.patches.shared.addInstructions
import com.akshaykadam.pixelboard.patches.shared.bytecodePatch
import com.android.tools.smali.dexlib2.AccessFlags

private const val MODULAR_PROMPT_TEMPLATES_SUFFIX = "/ModularPromptTemplates;"
private const val CONTEXT_TYPE = "Landroid/content/Context;"
private const val STRING_TYPE = "Ljava/lang/String;"

internal val gboardAiWritingToolsScreenContextPatch = bytecodePatch(
    description = "Inject optional Accessibility screen context into ModularPromptTemplates prompt proto when native ASI context is empty.",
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
            return@execute
        }

        val enrichRef = RuntimeAbiCatalog.abi(
            RuntimeCallId.AI_WRITING_TOOLS_SCREEN_CONTEXT_ENRICH_PROMPT_PROTO,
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
                "⚠️ Warning: No ModularPromptTemplates(Context, proto/String) methods found on ${targetClass.type}; skipping screen-context hook",
            )
        }
    }
}
