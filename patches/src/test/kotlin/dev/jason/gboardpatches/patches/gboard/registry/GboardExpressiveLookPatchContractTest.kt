package dev.jason.gboardpatches.patches.gboard.registry

import com.google.gson.JsonParser
import dev.jason.gboardpatches.patches.gboard.features.expressivelook.gboardExpressiveLookBytecodePatch
import dev.jason.gboardpatches.patches.gboard.features.expressivelook.gboardExpressiveLookFeatureMarkerPatch
import dev.jason.gboardpatches.patches.gboard.features.writingtools.gboardAiWritingToolsFlagValuePatch
import dev.jason.gboardpatches.patches.gboard.shared.gboardPatchesSettingsPatch
import java.nio.charset.StandardCharsets
import java.nio.file.Files
import java.nio.file.Path
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class GboardExpressiveLookPatchContractTest {
    @Test
    fun `public patch defaults on and wires marker bytecode flag and settings`() {
        val patch = GboardPublishedPatchCatalog.morpheRegistrations
            .single { it.name == "Expressive Look" }
        assertTrue(patch.default)
        assertTrue(gboardExpressiveLookBytecodePatch in patch.dependencies)
        assertTrue(gboardExpressiveLookFeatureMarkerPatch in patch.dependencies)
        assertTrue(gboardAiWritingToolsFlagValuePatch in patch.dependencies)
        assertTrue(gboardPatchesSettingsPatch in patch.dependencies)
    }

    @Test
    fun `catalog exposes the expressive look contribution`() {
        val catalog = JsonParser.parseString(
            Files.readString(root().resolve(CATALOG), StandardCharsets.UTF_8),
        ).asJsonObject
        val features = catalog.getAsJsonArray("features").map { it.asJsonObject }
        assertEquals(23, features.size)
        val feature = features.single { it["feature_id"].asString == "expressive_look" }
        assertEquals("Expressive Look", feature["public_patch_name"].asString)
        assertEquals(
            "dev.jason.gboardpatches.feature.expressive_look",
            feature["feature_marker"].asString,
        )
        val contribution = feature.getAsJsonArray("contributions").single().asJsonObject
        assertEquals("expressive_look.bytecode", contribution["contribution_id"].asString)
        assertEquals(
            listOf(
                "EXPRESSIVE_LOOK_RUNTIME_ON_KEYBOARD_VIEW",
                "EXPRESSIVE_LOOK_RUNTIME_ON_COMPANION_WIDGET",
                "EXPRESSIVE_LOOK_RUNTIME_ON_SOFT_KEY_PRESSED",
                "EXPRESSIVE_LOOK_RUNTIME_ON_POPUP_VIEW",
            ),
            contribution.getAsJsonArray("runtime_calls").map { it.asString },
        )
    }

    @Test
    fun `bytecode source hooks the four expressive targets`() {
        val source = Files.readString(root().resolve(BYTECODE), StandardCharsets.UTF_8)
        // Gboard 18.8.3 TopRoundedKeyboard applyOutline.
        assertTrue(source.contains("Lrfo;"))
        assertTrue(source.contains("WidgetSoftKeyboardView"))
        assertTrue(source.contains("name = \"setPressed\""))
        assertTrue(source.contains("BasicPopupView"))
    }

    private fun root(): Path {
        val workingDirectory = Path.of("").toAbsolutePath().normalize()
        return generateSequence(workingDirectory) { directory -> directory.parent }
            .firstOrNull { candidate -> Files.isRegularFile(candidate.resolve("settings.gradle.kts")) }
            ?: error("Could not locate repository root from $workingDirectory")
    }

    private companion object {
        const val CATALOG =
            "patches/src/main/resources/gboard/gboard-port-product-catalog.json"
        const val BYTECODE =
            "patches/src/main/kotlin/dev/jason/gboardpatches/patches/gboard/features/" +
                "expressivelook/GboardExpressiveLookBytecodePatch.kt"
    }
}
