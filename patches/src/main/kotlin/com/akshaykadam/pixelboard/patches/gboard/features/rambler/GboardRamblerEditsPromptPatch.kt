package com.akshaykadam.pixelboard.patches.gboard.features.rambler

import com.akshaykadam.pixelboard.patches.gboard.shared.GboardMethodTarget
import com.akshaykadam.pixelboard.patches.gboard.shared.findMutableMethodOrNull
import com.akshaykadam.pixelboard.patches.gboard.shared.findMutableMethodOrThrow
import com.akshaykadam.pixelboard.patches.gboard.shared.isFieldReference
import com.akshaykadam.pixelboard.patches.gboard.shared.isInvoke
import com.akshaykadam.pixelboard.patches.gboard.shared.isRegisterOperation
import com.akshaykadam.pixelboard.patches.shared.Constants.GBOARD_18610_RELEASE
import com.akshaykadam.pixelboard.patches.shared.Constants.GBOARD_1883_RELEASE
import com.akshaykadam.pixelboard.patches.shared.Constants.GBOARD_1884_BETA
import com.akshaykadam.pixelboard.patches.shared.ExternalLabel
import com.akshaykadam.pixelboard.patches.shared.MutableMethod
import com.akshaykadam.pixelboard.patches.shared.addInstructions
import com.akshaykadam.pixelboard.patches.shared.addInstructionsWithLabels
import com.akshaykadam.pixelboard.patches.shared.bytecodePatch

private val editsPrompt = GboardMethodTarget("Lisp;", "a", listOf("I", "Ljava/lang/Runnable;"), "V")
private val editsPromptLimit = GboardMethodTarget(
    "Lirs;", "apply", listOf("Ljava/lang/Object;"), "Ljava/lang/Object;",
)

internal val gboardRamblerEditsPromptPatch = bytecodePatch(
    description = "Enable Rambler’s stock Edits prompt in supported Gboard versions.",
) {
    execute {
        if (packageMetadata.versionName == GBOARD_1884_BETA) {
            // 18.8.4-beta: Lkpm.a(I,Runnable) regs=8, flags Laasl.am (version)
            // and Laasl.ao (min draft length), already-shown field Lkpm.h;
            // impression Lkne.apply regs=4, flag Laasl.an.
            try {
                val prompt = findMutableMethodOrNull(
                    GboardMethodTarget("Lkpm;", "a", listOf("I", "Ljava/lang/Runnable;"), "V"),
                )
                val limit = findMutableMethodOrNull(
                    GboardMethodTarget("Lkne;", "apply", listOf("Ljava/lang/Object;"), "Ljava/lang/Object;"),
                )
                if (prompt == null || limit == null) {
                    warnEditsPrompt("targets not found")
                    return@execute
                }
                val versionResult = prompt.findEditsFlagResult(
                    "Laasl;->am:Ladfn;", "intValue()I", "MOVE_RESULT", 8, "Ladfn;",
                    shownField = "h",
                )
                val limitResult = limit.findEditsFlagResult(
                    "Laasl;->an:Ladfn;", "longValue()J", "MOVE_RESULT_WIDE", 4, "Ladfn;",
                    cmpLongRegisters = Triple(2, 2, 0),
                )
                prompt.allowShortDrafts1884()
                prompt.enablePromptVersion(versionResult)
                limit.allowPromptImpressions(limitResult, booleanRegister = 2, useIntMax = true)
            } catch (exception: IllegalStateException) {
                warnEditsPrompt(exception.message ?: "shape mismatch")
            }
            return@execute
        }
        if (packageMetadata.versionName == GBOARD_1883_RELEASE) {
            val prompt = findMutableMethodOrThrow(GboardMethodTarget("Lfjc;", "a", listOf("I", "Ljava/lang/Runnable;"), "V"))
            val limit = findMutableMethodOrThrow(GboardMethodTarget(
                "Lfhw;", "apply", listOf("Ljava/lang/Object;"), "Ljava/lang/Object;",
            ))
            val versionResult = prompt.findEditsFlagResult(
                "Lndf;->am:Lomh;", "intValue()I", "MOVE_RESULT", 8, "Lomh;",
            )
            val limitResult = limit.findEditsFlagResult(
                "Lndf;->an:Lomh;", "longValue()J", "MOVE_RESULT_WIDE", 9, "Lomh;",
            )
            prompt.allowShortDrafts("Lpfg;", "Lpgo;")
            prompt.enablePromptVersion(versionResult)
            limit.allowPromptImpressions(limitResult)
            return@execute
        }
        if (packageMetadata.versionName != GBOARD_18610_RELEASE) return@execute

        val prompt = findMutableMethodOrThrow(editsPrompt)
        val limit = findMutableMethodOrThrow(editsPromptLimit)
        val versionResult = prompt.findEditsFlagResult(
            "Lqhr;->al:Lrqg;", "intValue()I", "MOVE_RESULT", 8,
        )
        val limitResult = limit.findEditsFlagResult(
            "Lqhr;->am:Lrqg;", "longValue()J", "MOVE_RESULT_WIDE", 9,
        )

        prompt.allowShortDrafts()
        prompt.enablePromptVersion(versionResult)
        limit.allowPromptImpressions(limitResult)
    }
}

private fun MutableMethod.enablePromptVersion(versionResult: Int) {
    // Use version 2 so users updating from earlier builds get a fresh 5-impression counter.
    addInstructions(
        versionResult + 1,
        """
            const/4 v1, 0x2
            invoke-static {v0, v1}, Ljava/lang/Math;->max(II)I
            move-result v0
        """.trimIndent(),
    )
}

private fun warnEditsPrompt(reason: String) {
    System.err.println(
        "⚠️ Warning: Rambler Edits prompt sub-hook skipped ($reason); " +
            "stock behaviour kept",
    )
}

private fun MutableMethod.allowPromptImpressions(
    limitResult: Int,
    booleanRegister: Int = 7,
    useIntMax: Boolean = false,
) {
    // Allow up to 5 impressions instead of forcing the prompt to show forever.
    val resultIndex = limitResult + 3
    check(implementation!!.instructions[resultIndex].isInvoke(
        "INVOKE_STATIC", "Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;", booleanRegister,
    )) { "Could not identify Rambler Edits impression result" }
    addInstructions(
        limitResult + 1,
        if (useIntMax) {
            // 18.8.4-beta Lkne.apply has only 4 registers: v0/v1 = limit,
            // v2/v3 = count, no free wide scratch pair. Clamp via int math.
            """
                long-to-int v0, v0
                const/4 v1, 0x5
                invoke-static {v0, v1}, Ljava/lang/Math;->max(II)I
                move-result v0
                int-to-long v0, v0
            """.trimIndent()
        } else {
            """
                const-wide/16 v2, 0x5
                invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->max(JJ)J
                move-result-wide v0
            """.trimIndent()
        },
    )
}

private fun MutableMethod.allowShortDrafts(contextProvider: String = "Lsji;", editorContext: String = "Lskr;") {
    val instructions = checkNotNull(implementation).instructions
    val contextRead = instructions.indices.single { index ->
        instructions[index].isInvoke("INVOKE_INTERFACE", "${contextProvider}->m(III)$editorContext", 2, 3, 3, 4) &&
            instructions[index + 1].isRegisterOperation("MOVE_RESULT_OBJECT", 2) &&
            instructions[index + 2].isRegisterOperation("IF_EQZ", 2)
    }
    val contextCheck = (contextRead + 3 until instructions.lastIndex).single { index ->
        instructions[index - 1].isRegisterOperation("ADD_INT_2ADDR", 3, 2) &&
            instructions[index].isRegisterOperation("IF_GT", 3, 1) &&
            instructions[index + 1].isInvoke("INVOKE_INTERFACE", "Ljava/lang/Runnable;->run()V", 7)
    }
    // The surrounding text includes the selection. Keep Gboard's null-context fallback.
    addInstructionsWithLabels(
        contextRead + 2,
        """
            const/4 v1, 0x0
            if-eqz v2, :missing_context
            iget-object v3, v2, ${editorContext}->b:Ljava/lang/CharSequence;
            invoke-interface {v3}, Ljava/lang/CharSequence;->length()I
            move-result v3
            goto :compare_length
        """.trimIndent(),
        ExternalLabel("missing_context", instructions[contextRead + 2]),
        ExternalLabel("compare_length", instructions[contextCheck]),
    )
}

// 18.8.4-beta shape: Laeqc.m(III)Laesr context, before/after text via
// Laesr.o()/n(), total length in v3+v4 compared against the ao threshold in v1.
private fun MutableMethod.allowShortDrafts1884() {
    val instructions = checkNotNull(implementation).instructions
    val contextRead = instructions.indices.singleOrNull { index ->
        instructions[index].isInvoke("INVOKE_INTERFACE", "Laeqc;->m(III)Laesr;", 2, 3, 3, 4) &&
            instructions[index + 1].isRegisterOperation("MOVE_RESULT_OBJECT", 2) &&
            instructions[index + 2].isRegisterOperation("IF_EQZ", 2)
    } ?: error("Could not identify Rambler Edits beta context read")
    val contextCheck = (contextRead + 3 until instructions.lastIndex).singleOrNull { index ->
        instructions[index - 1].isRegisterOperation("ADD_INT_2ADDR", 3, 4) &&
            instructions[index].isRegisterOperation("IF_GT", 3, 1) &&
            instructions[index + 1].isInvoke("INVOKE_INTERFACE", "Ljava/lang/Runnable;->run()V", 7)
    } ?: error("Could not identify Rambler Edits beta length check")
    // The surrounding text includes the selection. Keep Gboard's null-context fallback.
    addInstructionsWithLabels(
        contextRead + 2,
        """
            const/4 v1, 0x0
            if-eqz v2, :missing_context
            invoke-virtual {v2}, Laesr;->o()Ljava/lang/CharSequence;
            move-result-object v3
            if-eqz v3, :before_empty
            invoke-interface {v3}, Ljava/lang/CharSequence;->length()I
            move-result v3
            goto :have_before
            :before_empty
            const/4 v3, 0x0
            :have_before
            invoke-virtual {v2}, Laesr;->n()Ljava/lang/CharSequence;
            move-result-object v4
            if-eqz v4, :after_empty
            invoke-interface {v4}, Ljava/lang/CharSequence;->length()I
            move-result v4
            goto :compare_length
            :after_empty
            const/4 v4, 0x0
            goto :compare_length
        """.trimIndent(),
        ExternalLabel("missing_context", instructions[contextRead + 2]),
        ExternalLabel("compare_length", instructions[contextCheck - 1]),
    )
}

private fun MutableMethod.findEditsFlagResult(
    flagField: String,
    unboxMethod: String,
    moveResultOpcode: String,
    registerCount: Int,
    flagType: String = "Lrqg;",
    shownField: String = "g",
    cmpLongRegisters: Triple<Int, Int, Int> = Triple(7, 7, 0),
): Int {
    val body = checkNotNull(implementation)
    check(body.registerCount == registerCount) { "Unexpected Rambler Edits register count in $definingClass->$name" }
    val instructions = body.instructions
    val loadIndex = (0 until instructions.size - 6).singleOrNull { index ->
        instructions[index].isRegisterOperation("SGET_OBJECT", 0) &&
            instructions[index].isFieldReference(flagField) &&
            instructions[index + 1].isInvoke("INVOKE_INTERFACE", "${flagType}->g()Ljava/lang/Object;", 0) &&
            instructions[index + 4].isInvoke("INVOKE_VIRTUAL", "Ljava/lang/Long;->$unboxMethod", 0) &&
            instructions[index + 5].isRegisterOperation(moveResultOpcode, 0) &&
            if (moveResultOpcode == "MOVE_RESULT") {
                instructions[index + 6].isRegisterOperation("IGET_BOOLEAN", 1, 5) &&
                    instructions[index + 6].isFieldReference("${definingClass}->$shownField:Z")
            } else {
                instructions[index + 6].isRegisterOperation(
                    "CMP_LONG",
                    cmpLongRegisters.first,
                    cmpLongRegisters.second,
                    cmpLongRegisters.third,
                )
            }
    } ?: error("Could not identify Rambler Edits flag read for $flagField")
    return loadIndex + 5
}
