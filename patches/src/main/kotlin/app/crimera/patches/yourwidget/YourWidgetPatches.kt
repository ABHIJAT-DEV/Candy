/*
 * Copyright (C) 2026 piko <https://github.com/crimera/piko>
 *
 * See the included NOTICE file for GPLv3 §7(b) terms that apply to this code.
 */

package app.crimera.patches.yourwidget

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.StringComparisonType
import app.morphe.patcher.StringFilter
import app.morphe.patcher.extensions.InstructionExtensions.getInstruction
import app.morphe.patcher.extensions.InstructionExtensions.replaceInstruction
import app.morphe.patcher.util.getReference
import app.morphe.patcher.util.matchAllMethodIndicesForEach
import com.android.tools.smali.dexlib2.builder.instruction.BuilderInstruction21c
import com.android.tools.smali.dexlib2.iface.instruction.OneRegisterInstruction
import com.android.tools.smali.dexlib2.iface.instruction.ReferenceInstruction
import com.android.tools.smali.dexlib2.iface.reference.FieldReference
import com.android.tools.smali.dexlib2.iface.reference.MethodReference
import com.android.tools.smali.dexlib2.iface.reference.StringReference
import com.android.tools.smali.dexlib2.iface.reference.TypeReference
import com.android.tools.smali.dexlib2.immutable.reference.ImmutableStringReference
import app.morphe.patcher.extensions.InstructionExtensions.addInstruction
import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.extensions.InstructionExtensions.instructions
import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility
import app.morphe.patcher.patch.SupportedAbi.ARM64_V8A
import app.morphe.patcher.methodCall
import app.morphe.patcher.patch.document
import app.morphe.patcher.patch.mutableClassDefBy
import app.morphe.patcher.patch.patch
import app.morphe.patcher.patch.stringOption
import app.morphe.patcher.string
import app.morphe.util.asSequence
import app.morphe.util.findElementByAttributeValue
import app.morphe.util.indexOfFirstInstructionOrThrow
import com.android.tools.smali.dexlib2.Opcode
import com.android.tools.smali.dexlib2.iface.instruction.FiveRegisterInstruction
import org.w3c.dom.Element

private val COMPATIBILITY_YOUR_WIDGET =
    Compatibility(
        name = "Create My Widget",
        packageName = "com.google.android.apps.yourwidget",
        apkFileType = ApkFileType.APKM,
        appIconColor = 0x4285F4,
        targets =
            listOf(
                AppTarget(
                    version = "1.78.1032634424.8-release",
                    versionCodes = mapOf(ARM64_V8A to 286046),
                ),
            ),
    )

private const val CONFIG_ACTIVITY =
    "com.google.android.apps.ai.llmwidgets.widgetconfighome.LlmWidgetConfigActivity"
private const val GEMINI_FEATURE = "com.google.android.feature.GEMINI_INTELLIGENCE_EXPERIENCE"

/**
 * GeminiFeatureCheckerImpl.isSupportedDevice() in the target build:
 * returns PackageManager.hasSystemFeature(GEMINI_INTELLIGENCE_EXPERIENCE),
 * which only exists on Pixel 10/11 firmware. The log tag string in the
 * same method makes the fingerprint stable across obfuscation.
 */
private object GeminiFeatureCheckerFingerprint : Fingerprint(
    returnType = "Z",
    parameters = listOf(),
    strings = listOf(GEMINI_FEATURE, "Gemini Intelligence feature not detected"),
)

private val applicationOnCreateFingerprint =
    Fingerprint(
        definingClass = "Lcom/google/android/apps/ai/llmwidgets/LlmWidgets_Application;",
        name = "onCreate",
    )

private val yourWidgetExtensionPatch =
    patch(
        default = false,
    ) {
        // Candy builds extensions as payloads named
        // extensions/hxreborn/<module>-<group>.mpe.
        extendWith("extensions/hxreborn/yourwidget-yourwidget.mpe")
    }

@Suppress("unused")
val android16SupportPatch =
    patch(
        name = "Android 16 support",
        description = "Lowers the minimum Android version from 17 (API 37) to 16 (API 36) " +
            "and makes the Gemini Intelligence system feature optional, so the app " +
            "installs on Android 16 phones. Runtime calls into API 37-only framework " +
            "methods, if any, can still crash; this only clears the install gate.",
    ) {
        compatibleWith(COMPATIBILITY_YOUR_WIDGET)

        execute {

            // API 37 added View.CalledFromWrongThreadListener; Primes'
            // AppLifecycleTracker registers one unconditionally and the
            // field access crashes on Android 16 with NoClassDefFoundError.
            // Neutralise the registration and the field accesses, and drop
            // the missing interface from the listener class.
            val missingListener = "Landroid/view/View\$CalledFromWrongThreadListener;"
            val registerFingerprint =
                Fingerprint(
                    filters =
                        listOf(
                            methodCall(
                                definingClass = "Landroid/view/View;",
                                name = "registerCalledFromWrongThreadListener",
                            ),
                        ),
                )
            registerFingerprint.method.apply {
                instructions.toList().forEachIndexed { index, instruction ->
                    val reference = (instruction as? ReferenceInstruction)?.reference
                    if (reference is MethodReference &&
                        reference.name == "registerCalledFromWrongThreadListener"
                    ) {
                        replaceInstruction(index, "nop")
                    }
                    if (reference is FieldReference && reference.type == missingListener) {
                        when (instruction.opcode) {
                            Opcode.IGET_OBJECT ->
                                replaceInstruction(
                                    index,
                                    "const/4 v${(instruction as OneRegisterInstruction).registerA}, 0x0",
                                )
                            Opcode.IPUT_OBJECT -> replaceInstruction(index, "nop")
                            else -> Unit
                        }
                    }
                    if (instruction.opcode == Opcode.NEW_INSTANCE && reference is TypeReference) {
                        mutableClassDefBy(reference.type).interfaces.remove(missingListener)
                    }
                }
            }

            document("AndroidManifest.xml").use { document ->
                val manifest = document.documentElement

                manifest.getElementsByTagName("uses-sdk").asSequence().forEach { element ->
                    (element as Element).apply {
                        setAttribute("android:minSdkVersion", "36")
                        setAttribute("android:targetSdkVersion", "36")
                    }
                }


                // As a Pixel system app it could see Play Services without
                // declaring it. As a sideloaded app, package visibility
                // hides com.google.android.gms and every GMS call fails
                // with SERVICE_MISSING.
                val queries = manifest.getElementsByTagName("queries").item(0) as Element
                listOf(
                    "com.google.android.gms",
                    "com.android.vending",
                    "com.google.android.gsf",
                ).forEach { packageName ->
                    val element = document.createElement("package")
                    element.setAttribute("android:name", packageName)
                    queries.appendChild(element)
                }

                manifest.getElementsByTagName("uses-feature").asSequence().forEach { element ->
                    (element as Element).apply {
                        if (getAttribute("android:name") == GEMINI_FEATURE) {
                            setAttribute("android:required", "false")
                        }
                    }
                }
            }
        }
    }

@Suppress("unused")
val deviceSpoofingPatch =
    patch(
        name = "Device spoofing",
        description = "Reports a Pixel 10 Pro XL identity to Create My Widget and " +
            "bypasses the Gemini Intelligence system-feature check that finishes " +
            "the app on non-Pixel phones. Server-side eligibility on " +
            "llmwidgets.googleapis.com can still reject the device or account.",
    ) {
        dependsOn(yourWidgetExtensionPatch)
        compatibleWith(COMPATIBILITY_YOUR_WIDGET)

        execute {
            // Rewrite Build identity in Application.onCreate, right after
            // super, before the app reads it.
            applicationOnCreateFingerprint.method.apply {
                val superIndex = instructions.indexOfFirst { it.opcode == Opcode.INVOKE_SUPER }
                addInstruction(
                    superIndex + 1,
                    "invoke-static {}, " +
                        "Lapp/morphe/extension/yourwidget/DeviceSpoof;->applyEarly()V",
                )
            }

            // isSupportedDevice() always returns true.
            GeminiFeatureCheckerFingerprint.method.addInstructions(
                0,
                """
                    const/4 v0, 0x1
                    return v0
                """.trimIndent(),
            )
        }
    }

@Suppress("unused")
val standaloneAppPatch =
    patch(
        name = "Standalone app",
        description = "Adds a home-screen launcher entry for the widget creator, " +
            "so it opens directly without Pixel Launcher's widget picker. " +
            "Generating and previewing works standalone; placing the finished " +
            "widget still goes through your launcher's widget host.",
    ) {
        compatibleWith(COMPATIBILITY_YOUR_WIDGET)

        execute {
            document("AndroidManifest.xml").use { document ->
                val application =
                    document.documentElement.getElementsByTagName("application").item(0) as Element
                val activity =
                    application.getElementsByTagName("activity")
                        .findElementByAttributeValue("android:name", CONFIG_ACTIVITY)
                        ?: error("Config activity not found in manifest")

                activity.setAttribute("android:exported", "true")

                val intentFilter = document.createElement("intent-filter")
                val action = document.createElement("action")
                action.setAttribute("android:name", "android.intent.action.MAIN")
                val category = document.createElement("category")
                category.setAttribute("android:name", "android.intent.category.LAUNCHER")
                intentFilter.appendChild(action)
                intentFilter.appendChild(category)
                activity.appendChild(intentFilter)
            }
        }
    }

@Suppress("unused")
val microGSupportPatch =
    patch(
        name = "microG support",
        description = "Routes Google Play Services calls to microG/GmsCore instead of " +
            "the real Play Services, for phones without Google services. Leave this " +
            "off if your phone already has Play Services: the real one is more " +
            "likely to pass Google's account and attestation checks.",
        default = false,
    ) {
        compatibleWith(COMPATIBILITY_YOUR_WIDGET)

        val gmsPackage by stringOption(
            key = "gmsPackage",
            default = "app.revanced.android.gms",
            title = "microG package name",
            description = "Package name of the installed microG/GmsCore app.",
            required = true,
        )

        execute {
            val target = gmsPackage!!
            val original = "com.google.android.gms"


            // The bundled GMS client verifies Play Services' signing
            // certificate and reports SERVICE_INVALID against microG's
            // certificate. Report success instead; microG is present.
            Fingerprint(
                returnType = "I",
                strings =
                    listOf(
                        " requires Google Play services, but their signature is invalid.",
                    ),
            ).method.addInstructions(
                0,
                """
                    const/4 v0, 0x0
                    return v0
                """.trimIndent(),
            )

            // Bytecode string references: service actions, provider
            // authorities and package lookups.
            transformStringReferences(listOf(string(original, StringComparisonType.CONTAINS))) { value ->
                if (value == original) target else value.replace(original, target)
            }

            // Manifest: permissions and meta-data names that point at GMS.
            document("AndroidManifest.xml").use { document ->
                val manifest = document.documentElement
                listOf("uses-permission", "permission", "meta-data", "receiver", "service")
                    .forEach { tag ->
                        manifest.getElementsByTagName(tag).asSequence().forEach { node ->
                            val element = node as Element
                            listOf("android:name", "android:permission").forEach { attribute ->
                                val value = element.getAttribute(attribute)
                                if (value.contains(original)) {
                                    element.setAttribute(
                                        attribute,
                                        value.replace(original, target),
                                    )
                                }
                            }
                        }
                    }

                // Package visibility: without this the microG package is
                // invisible to the app and GMS calls fail SERVICE_MISSING.
                val queries = manifest.getElementsByTagName("queries").item(0) as Element
                val packageElement = document.createElement("package")
                packageElement.setAttribute("android:name", target)
                queries.appendChild(packageElement)
            }
        }
    }

private fun transformStringReferences(
    targetStrings: List<StringFilter>,
    transform: (str: String) -> String?,
) {
    targetStrings.forEach { stringFilter ->
        Fingerprint(
            filters = listOf(stringFilter),
        ).matchAllMethodIndicesForEach(requireMatches = false) { index ->
            val instruction = getInstruction(index)
            val foundString = instruction.getReference<StringReference>()!!.string
            val transformedString = transform(foundString) ?: return@matchAllMethodIndicesForEach

            replaceInstruction(
                index,
                BuilderInstruction21c(
                    Opcode.CONST_STRING,
                    (instruction as OneRegisterInstruction).registerA,
                    ImmutableStringReference(transformedString),
                ),
            )
        }
    }
}
