package com.akshaykadam.pixelboard.patches.gboard.features.settingshomepage

import com.akshaykadam.pixelboard.patches.gboard.shared.applyFeatureMarker
import com.akshaykadam.pixelboard.patches.gboard.shared.gboardPatchesExtensionCarrierPatch
import com.akshaykadam.pixelboard.patches.gboard.shared.isMethodReference
import com.akshaykadam.pixelboard.patches.gboard.shared.mutableClass
import com.akshaykadam.pixelboard.patches.gboard.shared.runtimeabi.RuntimeAbiCatalog
import com.akshaykadam.pixelboard.patches.gboard.shared.runtimeabi.RuntimeCallEmitter
import com.akshaykadam.pixelboard.patches.gboard.shared.runtimeabi.RuntimeCallId
import com.akshaykadam.pixelboard.patches.shared.Constants.COMPATIBILITY_GBOARD
import com.akshaykadam.pixelboard.patches.shared.addInstructions
import com.akshaykadam.pixelboard.patches.shared.bytecodePatch
import com.akshaykadam.pixelboard.patches.shared.resourcePatch
import com.android.tools.smali.dexlib2.AccessFlags

internal const val SETTINGS_HOMEPAGE_FEATURE_MARKER =
    "com.akshaykadam.pixelboard.feature.settings_homepage"

private const val SETTINGS_ACTIVITY_CLASS =
    "Lcom/google/android/apps/inputmethod/latin/preference/SettingsActivity;"

internal val gboardSettingsHomepageFeatureMarkerPatch = resourcePatch(
    description = "Mark the Settings Style feature as patched into the target APK.",
) {
    compatibleWith(COMPATIBILITY_GBOARD)
    finalize {
        applyFeatureMarker(SETTINGS_HOMEPAGE_FEATURE_MARKER)
    }
}

// Ported from jasonwu1994/Gboard-patches (GPL-3.0), adapted for 18.8.4-beta:
// onCreate is public final (was protected final), superclass Ljyy; (was Lfcg;),
// policy class Lgpv; (was Ldsu;). Registers (7, p0=v5) and the getIntent-first
// body shape are identical in both versions (dex-verified).
internal val gboardSettingsHomepageBytecodePatch = bytecodePatch(
    description = "Allow overriding the Gboard settings new/legacy style selection.",
) {
    compatibleWith(COMPATIBILITY_GBOARD)
    dependsOn(gboardPatchesExtensionCarrierPatch)

    execute {
        val call = RuntimeCallId.SETTINGS_HOMEPAGE_RUNTIME_APPLY_SETTINGS_HOMEPAGE_POLICY
        val target = try {
            mutableClass(SETTINGS_ACTIVITY_CLASS).methods.singleOrNull { method ->
                method.name == "onCreate" &&
                    method.parameterTypes == listOf("Landroid/os/Bundle;") &&
                    method.returnType == "V" &&
                    (method.accessFlags == (AccessFlags.PROTECTED.value or AccessFlags.FINAL.value) ||
                        method.accessFlags == (AccessFlags.PUBLIC.value or AccessFlags.FINAL.value))
            }
        } catch (_: Throwable) {
            null
        }
        val implementation = target?.implementation
        val firstIsGetIntent = implementation?.instructions?.firstOrNull()
            ?.isMethodReference("$SETTINGS_ACTIVITY_CLASS->getIntent()Landroid/content/Intent;") == true
        if (target == null || implementation == null ||
            implementation.registerCount != 7 || !firstIsGetIntent
        ) {
            System.err.println(
                "⚠️ Warning: Settings Style target not found; skipping it (stock behaviour kept)",
            )
            return@execute
        }
        if (implementation.instructions.none {
                it.isMethodReference(RuntimeAbiCatalog.abi(call).reference)
            }
        ) {
            target.addInstructions(0, RuntimeCallEmitter.invoke(call, "p0"))
        }
    }
}
