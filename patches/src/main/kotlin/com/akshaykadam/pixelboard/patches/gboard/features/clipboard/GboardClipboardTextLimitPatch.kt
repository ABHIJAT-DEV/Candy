package com.akshaykadam.pixelboard.patches.gboard.features.clipboard

import com.akshaykadam.pixelboard.patches.gboard.shared.GboardMethodTarget
import com.akshaykadam.pixelboard.patches.gboard.shared.runtimeabi.RuntimeCallEmitter
import com.akshaykadam.pixelboard.patches.gboard.shared.runtimeabi.RuntimeCallId
import com.akshaykadam.pixelboard.patches.gboard.shared.findMutableMethodOrNull
import com.akshaykadam.pixelboard.patches.gboard.shared.isInvoke
import com.akshaykadam.pixelboard.patches.gboard.shared.isRegisterOperation
import com.akshaykadam.pixelboard.patches.shared.BytecodePatchContext
import com.akshaykadam.pixelboard.patches.shared.Constants.COMPATIBILITY_GBOARD
import com.akshaykadam.pixelboard.patches.shared.Constants.GBOARD_18610_RELEASE
import com.akshaykadam.pixelboard.patches.shared.Constants.GBOARD_1883_RELEASE
import com.akshaykadam.pixelboard.patches.shared.Constants.GBOARD_1884_BETA
import com.akshaykadam.pixelboard.patches.shared.addInstruction
import com.akshaykadam.pixelboard.patches.shared.addInstructions
import com.akshaykadam.pixelboard.patches.shared.bytecodePatch

private const val CLIPBOARD_TEXT_LIMIT = 250_000
private const val CLIPBOARD_CARD_PREVIEW_LIMIT = 1_024

private val clipboardItemBuilderParameters = listOf(
    "Landroid/content/Context;",
    "Landroid/content/ClipData;",
    "Landroid/content/ClipDescription;",
    "Z",
)
private val clipboardItemBuilder = GboardMethodTarget("Lfok;", "b", clipboardItemBuilderParameters, "Lfmy;")
private val clipboardItemBuilder18610 = GboardMethodTarget("Ljbn;", "b", clipboardItemBuilderParameters, "Ljab;")
private val clipboardCardBinder = GboardMethodTarget("Lfob;", "p", listOf("Lks;", "I"), "V")
private val clipboardCardBinder18610 = GboardMethodTarget("Ljbe;", "p", listOf("Lks;", "I"), "V")

internal val gboardClipboardTextLimitPatch = bytecodePatch(
    description = "Keep up to 250,000 characters in each clipboard text entry.",
) {
    compatibleWith(COMPATIBILITY_GBOARD)

    execute {
        val (builder, binder) = when (packageMetadata.versionName) {
            // Gboard 18.8.4-beta: builder Llju.b(...)Llgq regs=22 (length v6 -> v12,
            // if-le v12, v8, subSequence v6, v5, v8: same registers as stock);
            // binder Llin.p(Lra, I)V regs=15, clip v14, text v0.
            GBOARD_1884_BETA -> GboardMethodTarget("Llju;", "b", clipboardItemBuilderParameters, "Llgq;") to
                GboardMethodTarget("Llin;", "p", listOf("Lra;", "I"), "V")
            GBOARD_1883_RELEASE -> GboardMethodTarget("Lfsl;", "b", clipboardItemBuilderParameters, "Lfqz;") to
                GboardMethodTarget("Lfsc;", "p", listOf("Lku;", "I"), "V")
            GBOARD_18610_RELEASE -> clipboardItemBuilder18610 to clipboardCardBinder18610
            else -> clipboardItemBuilder to clipboardCardBinder
        }
        val method = findMutableMethodOrNull(builder) ?: return@execute
        val instructions = method.implementation?.instructions ?: return@execute
        val compareIndex = (2 until instructions.lastIndex).firstOrNull { index ->
            instructions[index - 2].isInvoke("INVOKE_INTERFACE", "Ljava/lang/CharSequence;->length()I", 6) &&
                instructions[index - 1].isRegisterOperation("MOVE_RESULT", 12) &&
                instructions[index].isRegisterOperation("IF_LE", 12, 8) &&
                instructions[index + 1].isInvoke(
                    "INVOKE_INTERFACE", "Ljava/lang/CharSequence;->subSequence(II)Ljava/lang/CharSequence;", 6, 5, 8,
                )
        }
        if (compareIndex == null) {
            System.err.println(
                "⚠️ Warning: Clipboard text-limit shape did not match this " +
                    "Gboard build; skipping (stock behaviour kept)",
            )
            return@execute
        }

        method.addInstruction(compareIndex, "const v8, $CLIPBOARD_TEXT_LIMIT")
        limitClipboardCardPreview(binder, builder.returnType)
    }
}

private fun BytecodePatchContext.limitClipboardCardPreview(binder: GboardMethodTarget, clipboardItemType: String) {
    val method = findMutableMethodOrNull(binder) ?: return
    val implementation = method.implementation ?: return
    val is1883 = binder.ownerDescriptor == "Lfsc;"
    val is1884 = binder.ownerDescriptor == "Llin;"
    if (implementation.registerCount != if (is1883) 16 else 15) return
    val clip = if (is1884) 14 else if (is1883) 2 else 3
    val text = if (is1884) 0 else if (is1883) 14 else 13
    // Beta moves the isEmpty result to v5 and branches on v5; stock uses v0.
    val emptyResult = if (is1884) 5 else 0
    val instructions = implementation.instructions
    val textIndex = (0 until instructions.size - 5).firstOrNull { index ->
        instructions[index].isInvoke("INVOKE_VIRTUAL", "$clipboardItemType->i()Ljava/lang/String;", clip) &&
            instructions[index + 1].isRegisterOperation("MOVE_RESULT_OBJECT", text) &&
            instructions[index + 2].isInvoke(
                "INVOKE_STATIC", "Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z", text,
            ) &&
            instructions[index + 3].isRegisterOperation("MOVE_RESULT", emptyResult) &&
            instructions[index + 4].isRegisterOperation("IF_NEZ", emptyResult) &&
            instructions[index + 5].isInvoke("INVOKE_VIRTUAL", "$clipboardItemType->m()Z", clip)
    }
    if (textIndex == null) {
        System.err.println(
            "⚠️ Warning: Clipboard card-preview shape did not match this " +
                "Gboard build; skipping preview bound (stock behaviour kept)",
        )
        return
    }

    // Strip any legacy timer/order metadata prefix, then bound the text
    // handed to TextView. The card's click listener still holds the full clip item.
    // Stock: text is p1 (v14/v13), v7 holds 0. Beta: text is v0, v5 is the
    // spent isEmpty result and v4/v6 are dead scratch before the m() call.
    val cleanCall = RuntimeCallId.CLIPBOARD_PREVIEW_TEXT_RUNTIME_CLEAN_PREVIEW
    method.addInstructions(
        textIndex + 5,
        if (is1884) {
            """
                ${RuntimeCallEmitter.invoke(cleanCall, "v0")}
                move-result-object v0
                invoke-virtual {v0}, Ljava/lang/String;->length()I
                move-result v4
                const/16 v6, $CLIPBOARD_CARD_PREVIEW_LIMIT
                invoke-static {v4, v6}, Ljava/lang/Math;->min(II)I
                move-result v4
                const/4 v5, 0x0
                invoke-virtual {v0, v5, v4}, Ljava/lang/String;->substring(II)Ljava/lang/String;
                move-result-object v0
            """.trimIndent()
        } else {
            """
                ${RuntimeCallEmitter.invoke(cleanCall, "p1")}
                move-result-object p1
                invoke-virtual {p1}, Ljava/lang/String;->length()I
                move-result v0
                const/16 v1, $CLIPBOARD_CARD_PREVIEW_LIMIT
                invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I
                move-result v0
                invoke-virtual {p1, v7, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;
                move-result-object p1
            """.trimIndent()
        },
    )
}
