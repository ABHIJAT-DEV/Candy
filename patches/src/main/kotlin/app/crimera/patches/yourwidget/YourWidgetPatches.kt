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
import app.morphe.patcher.fieldAccess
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
import com.android.tools.smali.dexlib2.iface.instruction.RegisterRangeInstruction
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

            // API 37 / hidden AccessibilityNodeInfo APIs blocked on Android 16:
            // ACTION_SET_EXTENDED_SELECTION throws NoSuchFieldError in
            // AccessibilityActionCompat.<clinit> and setExtraRenderingInfo is denied.
            val accessibilityActionType =
                "Landroid/view/accessibility/AccessibilityNodeInfo\$AccessibilityAction;"
            Fingerprint(
                filters =
                    listOf(
                        fieldAccess(
                            definingClass = accessibilityActionType,
                            type = accessibilityActionType,
                            opcode = Opcode.SGET_OBJECT,
                        ),
                    ),
            ).matchAllMethodIndicesForEach(requireMatches = false) { index ->
                val instruction = getInstruction(index)
                val reference = instruction.getReference<FieldReference>()
                if (reference?.name == "ACTION_SET_EXTENDED_SELECTION") {
                    val reg = (instruction as OneRegisterInstruction).registerA
                    replaceInstruction(
                        index,
                        if (reg < 16) "const/4 v$reg, 0x0" else "const/16 v$reg, 0x0",
                    )
                }
            }

            Fingerprint(
                filters =
                    listOf(
                        methodCall(
                            definingClass = "Landroid/view/accessibility/AccessibilityNodeInfo;",
                            name = "setExtraRenderingInfo",
                        ),
                    ),
            ).matchAllMethodIndicesForEach(requireMatches = false) { index ->
                replaceInstruction(index, "nop")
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
            // Rewrite Build identity at the very start of Application.onCreate
            // (index 0) so it runs on every branch before super.onCreate() and
            // before Hilt/TikTok/Phenotype read Build fields.
            applicationOnCreateFingerprint.method.addInstruction(
                0,
                "invoke-static {}, " +
                    "Lapp/morphe/extension/yourwidget/DeviceSpoof;->applyEarly()V",
            )

            // isSupportedDevice() always returns true.
            GeminiFeatureCheckerFingerprint.method.addInstructions(
                0,
                """
                    const/4 v0, 0x1
                    return v0
                """.trimIndent(),
            )

            // Wrap RemoteViews.apply(context, null) in gow case 14 with
            // DeviceSpoof.applyAndLog because D8 omits move-exception for
            // unused catch (Throwable) parameters.
            val previewApplyFingerprint =
                Fingerprint(
                    filters =
                        listOf(
                            methodCall(
                                definingClass =
                                    "Landroid/widget/RemoteViews\$DrawInstructions\$Builder;",
                                name = "build",
                            ),
                            methodCall(
                                definingClass = "Landroid/widget/RemoteViews;",
                                name = "apply",
                            ),
                        ),
                )
            previewApplyFingerprint.methodOrNull?.apply {
                val applyIndex =
                    indexOfFirstInstructionOrThrow {
                        val ref = (this as? ReferenceInstruction)?.reference as? MethodReference
                        ref?.definingClass == "Landroid/widget/RemoteViews;" && ref.name == "apply"
                    }
                val applyInst = getInstruction(applyIndex)
                val replacement =
                    when (applyInst) {
                        is FiveRegisterInstruction ->
                            "invoke-static {v${applyInst.registerC}, v${applyInst.registerD}, v${applyInst.registerE}}, "
                        is RegisterRangeInstruction -> {
                            val start = applyInst.startRegister
                            val end = start + applyInst.registerCount - 1
                            "invoke-static/range {v$start .. v$end}, "
                        }
                        else -> null
                    }
                if (replacement != null) {
                    replaceInstruction(
                        applyIndex,
                        replacement +
                            "Lapp/morphe/extension/yourwidget/DeviceSpoof;" +
                            "->applyAndLog(Landroid/widget/RemoteViews;Landroid/content/Context;Landroid/view/ViewGroup;)Landroid/view/View;",
                    )
                }
            }

            // Downgrade RemoteCompose v7 DrawInstructions byte buffers to v6
            // before every RemoteViews.DrawInstructions.Builder(List) call so
            // both in-app previews and home-screen widgets inflate on Android 16.
            Fingerprint(
                filters =
                    listOf(
                        methodCall(
                            definingClass =
                                "Landroid/widget/RemoteViews\$DrawInstructions\$Builder;",
                            name = "<init>",
                            parameters = listOf("Ljava/util/List;"),
                        ),
                    ),
            ).matchAllMethodIndicesForEach(requireMatches = false) { index ->
                val inst = getInstruction(index)
                val listReg =
                    when (inst) {
                        is FiveRegisterInstruction -> inst.registerD
                        is RegisterRangeInstruction -> inst.startRegister + 1
                        else -> return@matchAllMethodIndicesForEach
                    }
                val invoke =
                    if (listReg < 16) {
                        "invoke-static {v$listReg}, "
                    } else {
                        "invoke-static/range {v$listReg .. v$listReg}, "
                    }
                addInstructions(
                    index,
                    """
                        ${invoke}Lapp/morphe/extension/yourwidget/DeviceSpoof;->downgradeDrawInstructions(Ljava/util/List;)Ljava/util/List;
                        move-result-object v$listReg
                    """.trimIndent(),
                )
            }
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

        val spoofedSignature by stringOption(
            key = "spoofedSignature",
            default = "3a23ca98a73597dcbbd4de524f41227c5e36a7c9",
            title = "Spoofed package signature (SHA-1)",
            description = "Real SHA-1 certificate digest of Create My Widget declared to " +
                "microG via SPOOFED_PACKAGE_SIGNATURE so Google OAuth2 accepts token requests.",
            required = true,
        )

        execute {
            val target = gmsPackage!!
            val signature = spoofedSignature!!
            val vendorGroup =
                when {
                    target.endsWith(".android.gms") -> target.removeSuffix(".android.gms")
                    target.endsWith(".gms") -> target.removeSuffix(".gms")
                    else -> target
                }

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

            // Exact GMS string replacements only: NEVER rewrite AIDL Binder
            // interface descriptors (e.g. IGmsServiceBroker), service class
            // names (e.g. com.google.android.gms.auth.GetToken), or Phenotype
            // config package names, otherwise Binder throws SecurityException
            // and GoogleAuthUtil fails to bind.
            val exactReplacements: Map<String, String> =
                buildMap {
                    put("com.google", vendorGroup)
                    put("com.google.android.gms", target)
                    (GMS_PERMISSIONS + GMS_ACTIONS + GMS_AUTHORITIES).forEach { from ->
                        put(from, from.replaceFirst("com.google", vendorGroup))
                    }
                }

            val authorityUriPrefixes =
                GMS_AUTHORITIES.map { authority ->
                    "content://$authority" to
                        "content://${authority.replaceFirst("com.google", vendorGroup)}"
                }

            transformStringReferences(
                listOf(string("com.google", StringComparisonType.STARTS_WITH)),
            ) { value ->
                exactReplacements[value]
            }

            transformStringReferences(
                listOf(string("content://com.google", StringComparisonType.STARTS_WITH)),
            ) { value ->
                authorityUriPrefixes
                    .firstOrNull { (prefix, _) -> value.startsWith(prefix) }
                    ?.let { (prefix, replacement) -> replacement + value.removePrefix(prefix) }
            }

            // Manifest: rewrite GMS/GSF permissions (leave meta-data like
            // com.google.android.gms.version and phenotype registrations intact),
            // add microG spoofing metadata, account permissions, and <queries>.
            document("AndroidManifest.xml").use { document ->
                val manifest = document.documentElement
                val application =
                    manifest.getElementsByTagName("application").item(0) as Element

                listOf("uses-permission", "permission", "receiver", "service")
                    .forEach { tag ->
                        manifest.getElementsByTagName(tag).asSequence().forEach { node ->
                            val element = node as Element
                            listOf("android:name", "android:permission").forEach { attribute ->
                                val value = element.getAttribute(attribute)
                                val replaced = exactReplacements[value]
                                if (replaced != null) {
                                    element.setAttribute(attribute, replaced)
                                }
                            }
                        }
                    }

                // Declare GET_ACCOUNTS and microG EXTENDED_ACCESS permissions.
                val existingPerms =
                    manifest.getElementsByTagName("uses-permission").asSequence()
                        .map { (it as Element).getAttribute("android:name") }
                        .toSet()
                listOf(
                    "android.permission.GET_ACCOUNTS",
                    "$vendorGroup.gms.EXTENDED_ACCESS",
                ).forEach { perm ->
                    if (perm !in existingPerms) {
                        val permEl = document.createElement("uses-permission")
                        permEl.setAttribute("android:name", perm)
                        manifest.insertBefore(permEl, application)
                    }
                }

                // Spoofed identity metadata read by MicroG RE's PackageSpoofUtils
                // so callerHasExtendedAccess() succeeds for AccountContentProvider.
                listOf(
                    "$target.SPOOFED_PACKAGE_NAME" to "com.google.android.apps.yourwidget",
                    "$target.SPOOFED_PACKAGE_SIGNATURE" to signature,
                    "app.revanced.MICROG_PACKAGE_NAME" to target,
                ).forEach { (metaName, metaValue) ->
                    val meta = document.createElement("meta-data")
                    meta.setAttribute("android:name", metaName)
                    meta.setAttribute("android:value", metaValue)
                    application.appendChild(meta)
                }

                // Package visibility: without this the microG package is
                // invisible to the app and GMS calls fail SERVICE_MISSING.
                val queries = manifest.getElementsByTagName("queries").item(0) as Element
                val existingQueries =
                    queries.getElementsByTagName("package").asSequence()
                        .map { (it as Element).getAttribute("android:name") }
                        .toSet()
                if (target !in existingQueries) {
                    val packageElement = document.createElement("package")
                    packageElement.setAttribute("android:name", target)
                    queries.appendChild(packageElement)
                }
            }
        }
    }

private val GMS_PERMISSIONS =
    setOf(
        "com.google.android.c2dm.permission.RECEIVE",
        "com.google.android.c2dm.permission.SEND",
        "com.google.android.gms.auth.api.phone.permission.SEND",
        "com.google.android.gms.permission.AD_ID",
        "com.google.android.gms.permission.AD_ID_NOTIFICATION",
        "com.google.android.googleapps.permission.GOOGLE_AUTH",
        "com.google.android.googleapps.permission.GOOGLE_AUTH.cp",
        "com.google.android.googleapps.permission.GOOGLE_AUTH.local",
        "com.google.android.googleapps.permission.GOOGLE_AUTH.mail",
        "com.google.android.googleapps.permission.GOOGLE_AUTH.writely",
        "com.google.android.gtalkservice.permission.GTALK_SERVICE",
        "com.google.android.providers.gsf.permission.READ_GSERVICES",
    )

private val GMS_ACTIONS =
    setOf(
        "com.google.android.c2dm.intent.RECEIVE",
        "com.google.android.c2dm.intent.REGISTER",
        "com.google.android.c2dm.intent.UNREGISTER",
        "com.google.android.gcm.intent.SEND",
        "com.google.android.gms.accounts.ACCOUNT_SERVICE",
        "com.google.android.gms.accountsettings.ACCOUNT_PREFERENCES_SETTINGS",
        "com.google.android.gms.accountsettings.action.BROWSE_SETTINGS",
        "com.google.android.gms.accountsettings.action.VIEW_SETTINGS",
        "com.google.android.gms.accountsettings.MY_ACCOUNT",
        "com.google.android.gms.accountsettings.PRIVACY_SETTINGS",
        "com.google.android.gms.accountsettings.SECURITY_SETTINGS",
        "com.google.android.gms.auth.account.authapi.START",
        "com.google.android.gms.auth.account.data.service.START",
        "com.google.android.gms.auth.api.credentials.PICKER",
        "com.google.android.gms.auth.api.credentials.service.START",
        "com.google.android.gms.auth.api.identity.service.authorization.START",
        "com.google.android.gms.auth.api.identity.service.credentialsaving.START",
        "com.google.android.gms.auth.api.identity.service.signin.START",
        "com.google.android.gms.auth.api.signin.service.START",
        "com.google.android.gms.auth.be.appcert.AppCertService",
        "com.google.android.gms.auth.blockstore.service.START",
        "com.google.android.gms.auth.config.service.START",
        "com.google.android.gms.auth.GOOGLE_SIGN_IN",
        "com.google.android.gms.auth.login.LOGIN",
        "com.google.android.gms.auth.service.START",
        "com.google.android.gms.checkin.BIND_TO_SERVICE",
        "com.google.android.gms.clearcut.service.START",
        "com.google.android.gms.common.account.CHOOSE_ACCOUNT",
        "com.google.android.gms.common.service.START",
        "com.google.android.gms.common.telemetry.service.START",
        "com.google.android.gms.config.START",
        "com.google.android.gms.credential.manager.service.firstparty.START",
        "com.google.android.gms.audit.service.START",
        "com.google.android.gms.droidguard.service.INIT",
        "com.google.android.gms.droidguard.service.PING",
        "com.google.android.gms.droidguard.service.START",
        "com.google.android.gms.facs.cache.service.START",
        "com.google.android.gms.facs.internal.service.START",
        "com.google.android.gms.feedback.internal.IFeedbackService",
        "com.google.android.gms.fonts.service.START",
        "com.google.android.gms.gmscompliance.service.START",
        "com.google.android.gms.googlehelp.HELP",
        "com.google.android.gms.googlehelp.service.GoogleHelpService.START",
        "com.google.android.gms.growth.service.START",
        "com.google.android.gms.inappreach.service.START",
        "com.google.android.gms.languageprofile.service.START",
        "com.google.android.gms.lockbox.service.START",
        "com.google.android.gms.measurement.START",
        "com.google.android.gms.notifications.service.START",
        "com.google.android.gms.people.contactssync.service.START",
        "com.google.android.gms.people.service.START",
        "com.google.android.gms.phenotype.service.START",
        "com.google.android.gms.playlog.service.START",
        "com.google.android.gms.potokens.service.START",
        "com.google.android.gms.pseudonymous.service.START",
        "com.google.android.gms.safetynet.service.START",
        "com.google.android.gms.signin.service.START",
        "com.google.android.gms.udc.service.START",
        "com.google.android.gms.usagereporting.service.START",
        "com.google.android.gsf.action.GET_GLS",
        "com.google.android.mdd.service.START",
        "com.google.android.mdh.service.listener.START",
        "com.google.android.mdh.service.START",
        "com.google.android.mobstore.service.START",
        "com.google.iid.TOKEN_REQUEST",
    )

private val GMS_AUTHORITIES =
    setOf(
        "com.google.android.gms.auth.accounts",
        "com.google.android.gms.chimera",
        "com.google.android.gms.fonts",
        "com.google.android.gms.phenotype",
        "com.google.android.gsf.gservices",
        "com.google.android.gsf.subscribedfeeds",
        "com.google.settings",
    )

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
