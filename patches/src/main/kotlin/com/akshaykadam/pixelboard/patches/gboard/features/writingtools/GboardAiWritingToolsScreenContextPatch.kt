package com.akshaykadam.pixelboard.patches.gboard.features.writingtools

import com.akshaykadam.pixelboard.patches.gboard.shared.gboardPatchesExtensionCarrierPatch
import com.akshaykadam.pixelboard.patches.gboard.shared.runtimeabi.RuntimeAbiCatalog
import com.akshaykadam.pixelboard.patches.gboard.shared.runtimeabi.RuntimeCallId
import com.akshaykadam.pixelboard.patches.shared.Constants.COMPATIBILITY_GBOARD
import com.akshaykadam.pixelboard.patches.shared.addInstructions
import com.akshaykadam.pixelboard.patches.shared.bytecodePatch
import com.android.tools.smali.dexlib2.AccessFlags

private const val MODULAR_PROMPT_TEMPLATES_SUFFIX = "/ModularPromptTemplates;"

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

        val targetMethod = targetClass.methods.firstOrNull { method ->
            AccessFlags.STATIC.isSet(method.accessFlags) &&
                method.returnType == "Ljava/lang/String;" &&
                method.parameterTypes.size == 3 &&
                method.parameterTypes[0].toString() == "Landroid/content/Context;" &&
                method.parameterTypes[1].toString().startsWith("L") &&
                method.parameterTypes[1].toString() != "Ljava/lang/String;" &&
                method.parameterTypes[2].toString() == "Ljava/lang/String;"
        }
        if (targetMethod == null) {
            System.err.println(
                "⚠️ Warning: ModularPromptTemplates.a(Context, proto, String) not found on ${targetClass.type}; skipping screen-context hook",
            )
            return@execute
        }

        val enrichRef = RuntimeAbiCatalog.abi(
            RuntimeCallId.AI_WRITING_TOOLS_SCREEN_CONTEXT_ENRICH_PROMPT_PROTO,
        ).reference
        targetMethod.addInstructions(
            0,
            """
                invoke-static/range { p1 .. p1 }, $enrichRef
            """.trimIndent(),
        )
    }
}
