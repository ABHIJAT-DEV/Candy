package com.akshaykadam.pixelboard.patches.gboard.features.writingtools

import java.nio.file.Files
import java.nio.file.Path
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Stage 2 of the 18.8.4-beta re-port: AI Writing Tools + Rambler/Advanced
 * Voice beta bindings, newest-first candidates, fail-soft with warning per
 * sub-hook, 18.8.3 bindings untouched.
 */
class Gboard1884BetaStage2PatchSourceTest {
    @Test
    fun `writing tools beta bindings are present and tried before stock`() {
        val source = readMain(
            "features/writingtools/GboardAiWritingToolsFlagValuePatch.kt",
        )
        // AutoFix route + ambiguity.
        assertTrue(source.contains("classType = \"Lohz;\""))
        assertTrue(source.contains("Lbaub;->c:Lbaub;"))
        assertTrue(source.contains("Lauba;-><init>(I)V"))
        assertTrue(source.contains("Lauba;->h(Ljava/lang/Object;)V"))
        assertTrue(source.contains("Lauba;->g()Laubf;"))
        assertTrue(source.contains("Loil;->f()Lbaub;"))
        assertTrue(source.contains("Logx;->e:Logx;"))
        // SmartEdit inlined into NgaInputManager.<init>, GenAI init, refresh.
        assertTrue(source.contains("classType = \"Lroh;\""))
        assertTrue(source.contains("\"Lpuv;\""))
        assertTrue(source.contains("Laldd;->g(Lwty;)Z"))
        assertTrue(source.contains("Laldd;->e(Lwty;)Z"))
        assertTrue(source.contains("Lrjy;->i:Lwty;"))
        assertTrue(source.contains("registerCount = 20"))
        // Stock bindings retained.
        assertTrue(source.contains("Lzxi;->c:Lzxi;"))
        assertTrue(source.contains("Lunb;->cH(Lknm;)Z"))
        assertTrue(source.contains("Lunb;->cG(Lknm;)Z"))
        // Newest-first: beta candidate resolved before the stock fallback.
        assertTrue(
            source.indexOf("autoFixRouteBuilder1884") <
                source.indexOf("findMutableMethodOrNull(autoFixRouteBuilder)"),
        )
        assertTrue(source.contains("warnWritingToolsSubHook"))
    }

    @Test
    fun `handler tag and fused readiness fail soft on beta`() {
        val handlerTag = readMain(
            "features/writingtools/GboardAiWritingTools1883HandlerTagPatch.kt",
        )
        assertTrue(handlerTag.contains("ProofreadModelProvisionedTag"))
        assertTrue(handlerTag.contains("HandlerEverProvisionedTag"))
        assertTrue(handlerTag.contains("catch (exception: IllegalStateException)"))

        val advancedVoice = readMain(
            "features/advancedvoice/GboardAdvancedVoice1803ZhTwPatch.kt",
        )
        assertTrue(advancedVoice.contains("GboardMethodTarget(\"Lalyo;\", \"a\", emptyList(), \"Z\")"))
        assertTrue(
            advancedVoice.indexOf("\"Lalyo;\"") < advancedVoice.indexOf("\"Lsye;\""),
        )
    }

    @Test
    fun `rambler edits and minimize beta bindings are present`() {
        val edits = readMain("features/rambler/GboardRamblerEditsPromptPatch.kt")
        assertTrue(edits.contains("GBOARD_1884_BETA"))
        assertTrue(edits.contains("GboardMethodTarget(\"Lkpm;\", \"a\""))
        assertTrue(edits.contains("Laasl;->am:Ladfn;"))
        assertTrue(edits.contains("Laasl;->an:Ladfn;"))
        assertTrue(edits.contains("Laasl;->ao:Ladfn;") || edits.contains("Laesr;->o()"))
        assertTrue(edits.contains("warnEditsPrompt"))
        // 18.8.3 branch retained.
        assertTrue(edits.contains("GBOARD_1883_RELEASE"))
        assertTrue(edits.contains("Lndf;->am:Lomh;"))

        val minimize = readMain("features/rambler/GboardRamblerMinimizeKeyPatch.kt")
        assertTrue(minimize.contains("RAMBLER_MINIMIZE_KEY_1884_TARGETS"))
        assertTrue(minimize.contains("GboardMethodTarget(\"Lkyz;\", \"I\", emptyList(), \"Laadx;\")"))
        assertTrue(minimize.contains("GboardMethodTarget(\"Lkyk;\", \"I\", emptyList(), \"Laadx;\")"))
        assertTrue(minimize.contains("Lkwa;->K(ILjava/lang/Runnable;)Laadx;"))
        assertTrue(
            minimize.indexOf("RAMBLER_MINIMIZE_KEY_1884_TARGETS,") <
                minimize.indexOf("RAMBLER_MINIMIZE_KEY_1883_TARGETS,"),
        )
    }

    @Test
    fun `expressive popup and emoji beta bindings are present`() {
        val expressive = readMain("features/keyboard/GboardExpressiveLookPatch.kt")
        assertTrue(expressive.contains("classType = \"Laihk;\""))
        assertTrue(expressive.contains("listOf(\"Lagpf;\", \"Landroid/view/View;\")"))
        assertTrue(expressive.indexOf("\"Laihk;\"") < expressive.indexOf("\"Lrfo;\""))

        val popup = readMain("features/keyboard/GboardKeyboardPopupGuardPatch.kt")
        assertTrue(popup.contains("handlerClass = \"Lagzc;\""))
        assertTrue(popup.contains("GboardMethodTarget(\"Lagyt;\", \"r\", emptyList(), \"Z\")"))
        assertTrue(popup.contains("GBOARD_1884_BETA"))
        assertTrue(popup.contains("\"0x7f140960\""))

        val emoji = readMain("features/emoji/GboardEmojiSearchFallbackPatch.kt")
        assertTrue(emoji.contains("GboardMethodTarget(\"Lmzj;\", \"d\""))
        assertTrue(emoji.contains("GboardMethodTarget(\"Lsxp;\", \"f\", emptyList(), \"Z\")"))
        assertTrue(emoji.contains("GBOARD_1884_BETA"))
    }

    private fun readMain(relative: String): String = Files.readString(
        repositoryRoot().resolve(
            "patches/src/main/kotlin/com/akshaykadam/pixelboard/patches/gboard/$relative",
        ),
    )

    private fun repositoryRoot(): Path {
        val workingDirectory = Path.of("").toAbsolutePath().normalize()
        return generateSequence(workingDirectory) { it.parent }
            .firstOrNull { Files.isRegularFile(it.resolve("settings.gradle.kts")) }
            ?: error("Could not locate repository root from $workingDirectory")
    }
}
