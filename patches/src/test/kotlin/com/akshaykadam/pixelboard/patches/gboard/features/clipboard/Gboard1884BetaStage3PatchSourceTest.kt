package com.akshaykadam.pixelboard.patches.gboard.features.clipboard

import java.nio.file.Files
import java.nio.file.Path
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Stage 3 of the 18.8.4-beta re-port: clipboard, floating/access point,
 * settings carrier + extras, rambler leftovers. Beta bindings newest-first,
 * fail-soft with warning per sub-hook, 18.8.3 bindings untouched.
 */
class Gboard1884BetaStage3PatchSourceTest {
    @Test
    fun `clipboard beta bindings are present and tried before stock`() {
        val retention = readMain("features/clipboard/GboardClipboardDefaultRetentionPatch.kt")
        assertTrue(retention.contains("0x7f14090c"))
        assertTrue(retention.contains("GboardMethodTarget(\"Lliu;\", \"a\""))
        assertTrue(retention.indexOf("\"Lliu;\"") < retention.indexOf("CLIPBOARD_RETENTION_GETTER,"))

        val slider = readMain("features/clipboard/GboardClipboardHistorySliderPatch.kt")
        assertTrue(slider.contains("GboardMethodTarget(\"Ljxx;\", \"b\", listOf(\"Landroid/content/Context;\", \"Laihu;\"), \"V\")"))
        assertTrue(slider.indexOf("\"Ljxx;\"") < slider.indexOf("\"Lfbu;\""))

        val recent = readMain("features/clipboard/GboardClipboardRecentLimitPatch.kt")
        assertTrue(recent.contains("GboardMethodTarget(\"Lliu;\", \"k\""))
        assertTrue(recent.contains("GboardMethodTarget(\"Llin;\", \"F\", emptyList(), \"V\")"))

        val textLimit = readMain("features/clipboard/GboardClipboardTextLimitPatch.kt")
        assertTrue(textLimit.contains("GBOARD_1884_BETA -> GboardMethodTarget(\"Llju;\", \"b\""))
        assertTrue(textLimit.contains("GboardMethodTarget(\"Llin;\", \"p\", listOf(\"Lra;\", \"I\"), \"V\")"))
        assertTrue(textLimit.contains("val emptyResult = if (is1884) 5 else 0"))

        val sync = readMain("features/clipboard/GboardClipboardSyncPatch.kt")
        assertTrue(sync.contains("\"Llkd;\", \"n\""))
        assertTrue(sync.contains("ScreenshotObserverTargets(\"Llju;\", \"Lljm;\", \"v\", \"s\")"))
        assertTrue(sync.indexOf("\"Llkd;\"") < sync.indexOf("\"Lfsp;\""))

        val retentionText = readMain("features/clipboard/GboardClipboardRetentionTextPatch.kt")
        assertTrue(retentionText.contains("GboardMethodTarget(\"Llgq;\", \"f\", emptyList(), \"I\")"))
        assertTrue(retentionText.contains("\"Llnv;\", \"apply\""))

        val strings = readMain("features/clipboard/GboardClipboardRetentionStrings.kt")
        assertTrue(strings.contains("GBOARD_1884_BETA, GBOARD_1883_RELEASE -> PIN_TIP_1883_REGEX"))

        val clear = readMain("features/clipboard/GboardClipboardClearPatch.kt")
        assertTrue(clear.contains("!ref.definingClass.startsWith(\"Ljava/\")"))
        assertTrue(clear.contains("methodRef.parameterTypes != listOf(fieldRef.type)"))
        assertTrue(clear.contains("Clipboard clear structural targets not found"))
    }

    @Test
    fun `access point and floating beta shapes are present`() {
        val targets = readMain("shared/accesspoint/GboardAccessPointContributionsTargets.kt")
        assertTrue(targets.contains("classType = \"Laagh;\""))
        assertTrue(targets.contains("classType = \"Laaig;\""))
        assertTrue(targets.indexOf("orderFactory1884") < targets.indexOf("val orderFactory ="))

        val patch = readMain("shared/accesspoint/GboardAccessPointContributionsPatch.kt")
        assertTrue(patch.contains("applyAccessPointOrderCatalogDelegate(\"Laucu;\")"))
        assertTrue(patch.contains("applyAccessPointOrderCatalogDelegate(\"Lxaf;\")"))
        assertTrue(patch.contains("Laaig;->d:Laagh;"))
        assertTrue(patch.contains("iget-object v3, p0, Laaig;->i:Landroid/content/Context;"))

        val runtime = readExtension("accesspoint/GboardAccessPointContributionsRuntime.java")
        assertTrue(runtime.contains("\"aaig\".equals(controller.getClass().getName())"))
        assertTrue(runtime.contains("Class.forName(\"aucu\""))

        val floating = readExtension("websearch/GboardFloatingWebSearchAccessPointContribution.java")
        assertTrue(floating.contains("new String[]{\"aucu\", \"xaf\"}"))
        assertTrue(floating.contains("Class.forName(\"aadx\""))
        assertTrue(floating.contains("method(builder, \"q\""))
        assertTrue(floating.contains("method(builder, \"b\", descriptor, false)"))
        assertTrue(floating.contains("aajf.b:aajn"))

        val verbatim = readExtension("rambler/GboardRamblerVerbatimAccessPointRuntime.java")
        assertTrue(verbatim.contains("{\"aadx\", \"aads\", \"aaeo\"}"))
        assertTrue(verbatim.indexOf("\"aadx\"") < verbatim.indexOf("\"mvd\""))
        assertTrue(verbatim.contains("new String[]{\"zyw\", \"pwu\"}"))
        assertTrue(verbatim.contains("Class.forName(\"aaep\""))
    }

    @Test
    fun `settings carrier and extras fail soft on beta`() {
        val settings = readMain("shared/GboardPatchesSettingsPatch.kt")
        assertTrue(settings.contains("GBOARD_1884_BETA, GBOARD_1883_RELEASE -> \"d79\""))
        assertTrue(settings.contains("GBOARD_1884_BETA, GBOARD_1883_RELEASE -> Triple"))

        val theme = readMain("features/themes/GboardCustomThemePatch.kt")
        assertTrue(theme.contains("packageMetadata.versionName == GBOARD_1884_BETA"))
        assertTrue(theme.contains("Custom theme preferences singleton did not match"))

        val emoji = readMain("features/emoji/GboardCandidateEmojiVibrancyPatch.kt")
        assertTrue(emoji.contains("listOf(\"Laehe;\", \"Z\")"))
        assertTrue(emoji.indexOf("\"Laehe;\"") < emoji.indexOf("\"Lozm;\""))

        val language = readMain("features/language/GboardLanguageCycleDedupePatch.kt")
        assertTrue(language.contains("Language cycle dedupe target not found"))

        val selection = readMain("features/keyboard/GboardKeyboardSelectionCapsPatch.kt")
        assertTrue(selection.contains("Selection caps target not found"))
    }

    @Test
    fun `rambler leftover beta bindings are present`() {
        val dictation = readMain("features/rambler/GboardRamblerDictationPromptFixPatch.kt")
        assertTrue(dictation.contains("GboardMethodTarget(\"Lkoy;\", \"j\", listOf(\"Lbbhr;\", \"Laksc;\""))
        assertTrue(dictation.indexOf("\"Lkoy;\"") < dictation.indexOf("\"Lfiu;\""))

        val locale = readMain("features/rambler/GboardRamblerLocaleScriptFixPatch.kt")
        assertTrue(locale.contains("GboardMethodTarget(\"Lwmi;\", \"a\", listOf(\"Lbbkp;\"), \"V\")"))
        assertTrue(locale.contains("patchS3PrimaryLanguage(\"Lwkx;\", \"Lakqa;\", \"Lwmr;->a(Lakqa;)Lbbkj;\")"))

        val selector = readMain("features/rambler/GboardRambler1803OfficialSelectorPatch.kt")
        assertTrue(selector.contains("RAMBLER_1884_BETA_TARGETS"))
        assertTrue(selector.contains("method(VOICE_SETTINGS, \"aE\", emptyList(), \"I\")"))
        assertTrue(selector.contains("selectionRead = method(\"Laasq;\""))
        assertTrue(selector.contains("micActivation = method(\"Lzyi;\", \"E\""))
        assertTrue(selector.contains("method(\"Lkns;\", \"b\""))
        assertTrue(
            selector.indexOf("RAMBLER_1884_BETA_TARGETS.selectionRead") <
                selector.indexOf("RAMBLER_1853_TARGETS.selectionRead"),
        )

        val official = readExtension("rambler/GboardRambler1803OfficialSelectionRuntime.java")
        assertTrue(official.contains("Class.forName(\"aasq\""))
        assertTrue(official.indexOf("\"aasq\"") < official.indexOf("\"nca\""))
    }

    private fun readMain(relative: String): String = Files.readString(
        repositoryRoot().resolve(
            "patches/src/main/kotlin/com/akshaykadam/pixelboard/patches/gboard/$relative",
        ),
    )

    private fun readExtension(relative: String): String = Files.readString(
        repositoryRoot().resolve(
            "extensions/gboard/src/main/java/com/akshaykadam/pixelboard/extension/$relative",
        ),
    )

    private fun repositoryRoot(): Path {
        val workingDirectory = Path.of("").toAbsolutePath().normalize()
        return generateSequence(workingDirectory) { it.parent }
            .firstOrNull { Files.isRegularFile(it.resolve("settings.gradle.kts")) }
            ?: error("Could not locate repository root from $workingDirectory")
    }
}
