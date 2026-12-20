/*
 * Copyright (C) 2026 piko <https://github.com/crimera/piko>
 *
 * See the included NOTICE file for GPLv3 §7(b) terms that apply to this code.
 */

package app.crimera.patches.muzo

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.StringComparisonType
import app.morphe.patcher.extensions.InstructionExtensions.getInstruction
import app.morphe.patcher.extensions.InstructionExtensions.addInstruction
import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.extensions.InstructionExtensions.instructions
import app.morphe.patcher.extensions.InstructionExtensions.replaceInstruction
import app.morphe.patcher.methodCall
import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility
import app.morphe.patcher.patch.SupportedAbi.ARM64_V8A
import app.morphe.patcher.patch.document
import app.morphe.patcher.patch.mutableClassDefBy
import app.morphe.patcher.patch.patch
import app.morphe.patcher.patch.stringOption
import app.morphe.patcher.string
import app.morphe.patcher.util.getReference
import app.morphe.patcher.util.matchAllMethodIndicesForEach
import app.morphe.util.asSequence
import com.android.tools.smali.dexlib2.Opcode
import app.morphe.patcher.util.proxy.mutableTypes.MutableMethod
import com.android.tools.smali.dexlib2.iface.instruction.ReferenceInstruction
import com.android.tools.smali.dexlib2.builder.instruction.BuilderInstruction21c
import com.android.tools.smali.dexlib2.iface.instruction.OneRegisterInstruction
import com.android.tools.smali.dexlib2.iface.instruction.formats.Instruction11n
import com.android.tools.smali.dexlib2.iface.instruction.formats.Instruction21s
import com.android.tools.smali.dexlib2.iface.reference.StringReference
import com.android.tools.smali.dexlib2.immutable.reference.ImmutableStringReference
import com.android.tools.smali.dexlib2.iface.reference.MethodReference
import org.w3c.dom.Element
import org.w3c.dom.Node

private val COMPATIBILITY_MUZO =
    Compatibility(
        name = "Muzo",
        packageName = "com.Shashwat.Muzo",
        apkFileType = ApkFileType.APKM,
        appIconColor = 0x7C4DFF,
        targets =
            listOf(
                AppTarget(
                    version = "9.0.0",
                    versionCodes = mapOf(ARM64_V8A to 65),
                ),
            ),
    )

private const val DOWNLOAD_SERVICE = "Lcom/shashwat/muzo/downloads/DownloadService;"
private const val EXTENSION = "Lapp/morphe/extension/muzo/MuzoDownloads;"
private const val ARTIST_EXTENSION =
    "Lapp/morphe/extension/muzo/MuzoArtistDownload;"

private val muzoExtensionPatch =
    patch(
        default = false,
    ) {
        // Candy builds extensions as payloads named
        // extensions/hxreborn/<module>-<group>.mpe.
        extendWith("extensions/hxreborn/muzo-muzo.mpe")
    }

/**
 * DownloadService.onStartCommand(Intent, int, int). The class name is not
 * obfuscated in Muzo, which makes this fingerprint stable for 9.0.0.
 */
private val onStartCommandFingerprint =
    Fingerprint(
        definingClass = DOWNLOAD_SERVICE,
        name = "onStartCommand",
        returnType = "I",
        parameters = listOf("Landroid/content/Intent;", "I", "I"),
    )

/** Register holding `this` in onStartCommand (this + Intent + int + int). */
private fun thisRegister(method: MutableMethod): Int {
    val registerCount = method.implementation?.registerCount
        ?: error("onStartCommand has no implementation")
    return registerCount - 4
}

/**
 * Hook CarmenApp.onCreate (unobfuscated Application subclass) so the
 * watcher revives on plain app open — stock app-open only kicks
 * DownloadService for queued/downloading songs, so Waiting-for-FLAC
 * songs strand after an app kill. Inserted after super.onCreate().
 */
private fun hookAppStart(extensionMethod: String) {
    val method = Fingerprint(
        definingClass = "Lcom/shashwat/muzo/CarmenApp;",
        name = "onCreate",
        returnType = "V",
        parameters = emptyList(),
    ).method
    val registerCount = method.implementation?.registerCount
        ?: error("CarmenApp.onCreate has no implementation")
    val thisReg = registerCount - 1
    val invoke =
        if (thisReg < 16) {
            "invoke-static {v$thisReg}, "
        } else {
            "invoke-static/range {v$thisReg .. v$thisReg}, "
        }
    // Dex-verified 9.0.0: 19 registers, this=v18, index 0 is
    // move-object/from16 v0, v18 and index 1 invoke-super
    // Application.onCreate. Insert at index 2, after super.
    method.addInstruction(
        2,
        invoke + EXTENSION + "->" + extensionMethod +
            "(Landroid/content/Context;)V",
    )
}

@Suppress("unused")
val downloadFullAlbumPatch =
    patch(
        name = "Download full album",
        description = "Muzo already has a Download button on album and playlist " +
            "pages, but it only queues the tracks loaded so far and collection " +
            "pagination stops loading after 400 tracks, so long playlists can " +
            "never be downloaded in full. This removes the 400-track loading " +
            "cap so the whole album or playlist loads and the Download button " +
            "queues every track.",
    ) {
        compatibleWith(COMPATIBILITY_MUZO)

        execute {
            // tj0 is the collection pagination lambda in 9.0.0: it only
            // fetches the next page while tracks.size() <= 400. Raise the
            // cap so full collections load.
            val paginationClass = mutableClassDefBy("Ltj0;")
            var replaced = 0
            paginationClass.methods.forEach { method ->
                method.instructions.toList().forEachIndexed { index, instruction ->
                    // const/16 is format 21s in dexlib2, not 11n
                    // (verified in the 9.0.0 APK: const/16 v7, 400).
                    if (instruction is Instruction21s &&
                        instruction.opcode == Opcode.CONST_16 &&
                        instruction.narrowLiteral == 400
                    ) {
                        method.replaceInstruction(
                            index,
                            "const/16 v${instruction.registerA}, 30000",
                        )
                        replaced++
                    }
                }
            }
            // Verified in the 9.0.0 dex (classes2.dex): exactly one
            // const/16 v7, 400 in tj0.invokeSuspend (idx 125), in the
            // zj0 collection-pagination case. Pagination itself is
            // driven by a LaunchedEffect keyed on the zj0 cursor in
            // xj0.d, so pages chain automatically until the cursor
            // is null; this cap was the only stop. Note the album /
            // playlist Download click (fj0.invoke) queues only the
            // tracks loaded at click time, so tapping Download
            // before pagination finishes still queues a partial
            // collection even with the cap raised.
            check(replaced == 1) {
                "400-track pagination cap in tj0 replaced $replaced " +
                    "times, expected exactly 1"
            }

            // Log every album/playlist Download click so a device
            // logcat (tag MuzoArtistDownload) shows whether the
            // click reached the enqueue path at all, separate from
            // the per-song lossless-waiting logs. fj0.invoke is the
            // click handler (verified in classes2.dex: 11 registers,
            // this v10, strings "Still loading" / "Downloading " /
            // " tracks"); v0/v1 are dead locals at entry.
            val clickMethod = Fingerprint(
                definingClass = "Lfj0;",
                name = "invoke",
                returnType = "Ljava/lang/Object;",
                parameters = emptyList<String>(),
                strings = listOf("Still loading", "Downloading "),
            ).method
            val clickRegisters = clickMethod.implementation?.registerCount
                ?: error("fj0.invoke has no implementation")
            check(clickRegisters == 11) {
                "fj0.invoke register count $clickRegisters, expected 11"
            }
            clickMethod.addInstructions(
                0,
                """
                    const-string v0, "MuzoArtistDownload"
                    const-string v1, "album/playlist Download click (fj0.invoke)"
                    invoke-static {v0, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I
                """.trimIndent(),
            )
        }
    }

@Suppress("unused")
val fixDownloadsStoppingPatch =
    patch(
        name = "Fix downloads stopping midway",
        description = "Downloads stop after roughly 10 songs because " +
            "DownloadService is a plain background service: Android or the " +
            "battery manager kills it minutes after the app is backgrounded, " +
            "failed songs are never retried when the source starts refusing " +
            "requests, and a hung song blocks the queue forever. This runs " +
            "the service in the foreground with a wakelock, retries failed " +
            "songs with backoff, restarts the service if it dies with songs " +
            "still queued, and restarts it if a song makes no progress for " +
            "three minutes.",
    ) {
        dependsOn(muzoExtensionPatch)
        compatibleWith(COMPATIBILITY_MUZO)

        execute {
            // Manifest: declare the dataSync foreground service type and
            // its permission so startForeground is legal on Android 14+.
            document("AndroidManifest.xml").use { document ->
                val manifest = document.documentElement
                val permission = document.createElement("uses-permission")
                permission.setAttribute(
                    "android:name",
                    "android.permission.FOREGROUND_SERVICE_DATA_SYNC",
                )
                manifest.appendChild(permission)

                val application =
                    manifest.getElementsByTagName("application").item(0) as Element
                application.getElementsByTagName("service").asSequence()
                    .map { it as Element }
                    .firstOrNull {
                        it.getAttribute("android:name") ==
                            "com.shashwat.muzo.downloads.DownloadService"
                    }
                    ?.setAttribute("android:foregroundServiceType", "dataSync")
                    ?: error("DownloadService not found in manifest")
            }

            // Hook the top of onStartCommand: promote to foreground,
            // wakelock, start the queue watcher.
            val method = onStartCommandFingerprint.method
            val thisReg = thisRegister(method)
            val invoke =
                if (thisReg < 16) {
                    "invoke-static {v$thisReg}, "
                } else {
                    "invoke-static/range {v$thisReg .. v$thisReg}, "
                }
            method.addInstruction(
                0,
                invoke + EXTENSION +
                    "->onServiceStartFix(Landroid/app/Service;)V",
            )
            hookAppStart("onAppStartFix")

            // Return START_STICKY (1) instead of START_NOT_STICKY (2) so
            // Android recreates the service after a kill.
            method.instructions.toList().forEachIndexed { index, instruction ->
                if (instruction.opcode == Opcode.RETURN && index > 0) {
                    val previous = method.instructions[index - 1]
                    if (previous is Instruction11n &&
                        previous.opcode == Opcode.CONST_4 &&
                        previous.narrowLiteral == 2
                    ) {
                        method.replaceInstruction(
                            index - 1,
                            "const/4 v${previous.registerA}, 0x1",
                        )
                    }
                }
            }

            // Kick the service with startForegroundService instead of
            // startService, so background kicks (app-start resume, watcher
            // restarts) are legal. The kick helper is the method holding
            // the "Failed to start DownloadService: " log string.
            Fingerprint(
                strings = listOf("Failed to start DownloadService: "),
                filters =
                    listOf(
                        methodCall(
                            definingClass = "Landroid/content/Context;",
                            name = "startService",
                        ),
                    ),
            ).method.apply {
                instructions.toList().forEachIndexed { index, instruction ->
                    val reference =
                        (instruction as? ReferenceInstruction)?.reference
                    if (reference is MethodReference &&
                        reference.definingClass == "Landroid/content/Context;" &&
                        reference.name == "startService"
                    ) {
                        val registers = when (instruction) {
                            is com.android.tools.smali.dexlib2.iface.instruction.FiveRegisterInstruction ->
                                "invoke-virtual {v${instruction.registerC}, " +
                                    "v${instruction.registerD}}, "
                            is com.android.tools.smali.dexlib2.iface.instruction.RegisterRangeInstruction -> {
                                val start = instruction.startRegister
                                val end = start + instruction.registerCount - 1
                                "invoke-virtual/range {v$start .. v$end}, "
                            }
                            else -> null
                        }
                        if (registers != null) {
                            replaceInstruction(
                                index,
                                registers +
                                    "Landroid/content/Context;->startForegroundService" +
                                    "(Landroid/content/Intent;)Landroid/content/ComponentName;",
                            )
                        }
                    }
                }
            }
        }
    }

@Suppress("unused")
val downloadToPublicMusicPatch =
    patch(
        name = "Download to public Music folder",
        description = "Copies every completed download into the public " +
            "Music/Muzo folder with its artist and title as the file name, " +
            "so other music apps can see and play the songs. Muzo keeps " +
            "its own copy for offline playback. Songs downloaded before " +
            "patching are copied the next time a download runs.",
    ) {
        dependsOn(muzoExtensionPatch)
        compatibleWith(COMPATIBILITY_MUZO)

        execute {
            val method = onStartCommandFingerprint.method
            val thisReg = thisRegister(method)
            val invoke =
                if (thisReg < 16) {
                    "invoke-static {v$thisReg}, "
                } else {
                    "invoke-static/range {v$thisReg .. v$thisReg}, "
                }
            method.addInstruction(
                0,
                invoke + EXTENSION +
                    "->onServiceStartExport(Landroid/app/Service;)V",
            )
            hookAppStart("onAppStartExport")
        }
    }


@Suppress("unused")
val downloadLosslessPatch =
    patch(
        name = "Download lossless (FLAC)",
        description = "Songs can play in Lossless quality but downloads " +
            "always resolve the lossy stream, so a downloaded song is a " +
            "small m4a even when it plays as FLAC. This makes downloads " +
            "request the lossless stream too, falling back to the normal " +
            "sources when no FLAC is available, and saves it with a " +
            ".flac extension. During album downloads the lossless source " +
            "starts refusing requests and refused songs silently landed " +
            "as lossy .ogg, so downloads also retry the lossless resolve " +
            "with backoff, pause briefly between tracks, and re-queue " +
            "songs that still landed lossy. Lossy downloads are " +
            "never saved: if FLAC is unavailable the song waits and " +
            "retries lossless with backoff instead of completing as " +
            ".ogg/.webm.",
    ) {
        dependsOn(muzoExtensionPatch)
        compatibleWith(COMPATIBILITY_MUZO)

        execute {
            // Start the watcher (lossy-song recovery) with downloads.
            val serviceMethod = onStartCommandFingerprint.method
            val serviceThisReg = thisRegister(serviceMethod)
            val serviceInvoke =
                if (serviceThisReg < 16) {
                    "invoke-static {v$serviceThisReg}, "
                } else {
                    "invoke-static/range {v$serviceThisReg .. v$serviceThisReg}, "
                }
            serviceMethod.addInstruction(
                0,
                serviceInvoke + EXTENSION +
                    "->onServiceStartLossless(Landroid/app/Service;)V",
            )
            hookAppStart("onAppStartLossless")

            // DownloadService.g(Song, ContinuationImpl) is the per-song
            // download coroutine in 9.0.0. It resolves the stream with
            // ln6.q0(id, true, false, continuation, 28): the second
            // boolean is the lossless flag (it reaches u64.h, which
            // gates the cached/Muzo Data FLAC lookup; false goes
            // straight to the Saavn m4a cache and the lossy race).
            // Playback passes true there when Lossless quality is
            // selected, downloads hardcode false. Verified in the
            // 9.0.0 APK dex: invoke-static {v4, v11, v0, v8, v2},
            // Lln6;->q0 with v11 = 1 and v0 = 0.
            val method = Fingerprint(
                definingClass = DOWNLOAD_SERVICE,
                name = "g",
                returnType = "Ljava/lang/Object;",
                parameters = listOf(
                    "Lcom/shashwat/muzo/yt/Song;",
                    "Lkotlin/coroutines/jvm/internal/ContinuationImpl;",
                ),
            ).method

            var resolverIndex = -1
            var losslessRegister = -1
            var maskRegister = -1
            var defaultExtensionIndex = -1
            var defaultExtensionRegister = -1
            method.instructions.toList().forEachIndexed { index, instruction ->
                val reference =
                    (instruction as? ReferenceInstruction)?.reference
                if (reference is MethodReference &&
                    reference.definingClass == "Lln6;" &&
                    reference.name == "q0"
                ) {
                    resolverIndex = index
                    val fiveRegister = instruction as
                        com.android.tools.smali.dexlib2.iface
                            .instruction.FiveRegisterInstruction
                    losslessRegister = fiveRegister.registerE
                    maskRegister = fiveRegister.registerG
                }
                if (instruction is com.android.tools.smali.dexlib2.iface
                        .instruction.formats.Instruction21c &&
                    instruction.opcode == Opcode.CONST_STRING &&
                    (instruction.reference as? StringReference)?.string == "m4a"
                ) {
                    defaultExtensionIndex = index
                    defaultExtensionRegister = instruction.registerA
                }
            }
            check(resolverIndex >= 0) { "ln6.q0 resolver call not found in DownloadService.g" }
            check(defaultExtensionIndex >= 0) { "m4a default extension not found in DownloadService.g" }

            // Extension selection after the resolver returns: the
            // default extension is "m4a", replaced by "webm"/"mp3"
            // when the mime type contains those, and the mp4 branch
            // six instructions after the default just moves the
            // default register into the result. A FLAC stream
            // (mime audio/flac) matches none of them, so it would be
            // saved as .m4a. Make "flac" the default and give the
            // mp4 branch its own explicit "m4a".
            val mp4Branch = method.instructions[defaultExtensionIndex + 6]
            check(
                mp4Branch.opcode == Opcode.MOVE_OBJECT &&
                    (mp4Branch as com.android.tools.smali.dexlib2.iface
                        .instruction.TwoRegisterInstruction)
                        .registerB == defaultExtensionRegister,
            ) { "mp4 extension branch not found in DownloadService.g" }
            val extensionRegister =
                (mp4Branch as com.android.tools.smali.dexlib2.iface
                    .instruction.TwoRegisterInstruction).registerA
            method.replaceInstruction(
                defaultExtensionIndex,
                "const-string v$defaultExtensionRegister, \"flac\"",
            )
            method.replaceInstruction(
                defaultExtensionIndex + 6,
                "const-string v$extensionRegister, \"m4a\"",
            )

            // Request the lossless stream for downloads. The register
            // is reused as the ignoreCase flag of the mime checks
            // below, where true is harmless.
            //
            // The boolean alone is not enough: q0 is a Kotlin
            // $default wrapper and the call passes mask 28, whose
            // bit 4 marks the lossless parameter as defaulted, so q0
            // forces it back to false no matter what the register
            // holds (that is why v1.19.0 downloads still resolved
            // lossy: "stream acquired from MuzoData
            // (lossless=false)"). Clear that bit: mask 28 -> 24,
            // the same mask playback passes. Verified in the 9.0.0
            // dex: the single invoke-static in DownloadService.g is
            // {v4, v11, v0, v8, v2}, Lln6;->q0 with v11 = 1,
            // v0 = 0 and v2 = 28.
            method.addInstruction(
                resolverIndex,
                "const/16 v$maskRegister, 24",
            )
            method.addInstruction(
                resolverIndex,
                "const/4 v$losslessRegister, 0x1",
            )

            // Mark download resolves and throttle bulk queues. The
            // song parameter is v(registerCount - 2); resume
            // re-entries pass null there, which the extension
            // handles. Verified in the 9.0.0 dex: g has 29
            // registers, this/song/continuation at v26/v27/v28.
            val songRegister = (method.implementation?.registerCount
                ?: error("DownloadService.g has no implementation")) - 2
            method.addInstruction(
                0,
                "invoke-static/range {v$songRegister .. v$songRegister}, " +
                    EXTENSION + "->onDownloadSongStart(Ljava/lang/Object;)V",
            )

            // Retry the lossless resolve during downloads instead of
            // falling back to the lossy race on the first refusal.
            // u64.invokeSuspend is the resolver lambda; its single
            // a74.a(id, true, set) call (verified in the 9.0.0 dex:
            // invoke-static {v13, v2, v4}, La74;->a) is redirected
            // to the extension, which retries with backoff only
            // while a download is active and otherwise makes the
            // stock single attempt, so playback is unchanged.
            val resolverLambda = Fingerprint(
                definingClass = "Lu64;",
                name = "invokeSuspend",
                returnType = "Ljava/lang/Object;",
                parameters = listOf("Ljava/lang/Object;"),
                strings = listOf(" no Muzo Data FLAC; racing the lossy sources"),
            ).method
            var redirected = 0
            resolverLambda.instructions.toList().forEachIndexed { index, instruction ->
                val reference = (instruction as? ReferenceInstruction)
                    ?.reference as? MethodReference
                if (reference != null &&
                    reference.definingClass == "La74;" &&
                    reference.name == "a" &&
                    reference.parameterTypes.map { it.toString() } ==
                        listOf("Ljava/lang/String;", "Z", "Ljava/util/Set;")
                ) {
                    val registers = when (instruction) {
                        is com.android.tools.smali.dexlib2.iface.instruction
                            .formats.Instruction35c ->
                            listOf(
                                instruction.registerC,
                                instruction.registerD,
                                instruction.registerE,
                            )
                        is com.android.tools.smali.dexlib2.iface.instruction
                            .formats.Instruction3rc ->
                            (instruction.startRegister until
                                instruction.startRegister + instruction.registerCount)
                                .toList()
                        else -> error("Unexpected a74.a invoke format: $instruction")
                    }
                    check(registers.size == 3) { "a74.a invoke registers: $registers" }
                    val invoke = if (registers.all { it < 16 }) {
                        "invoke-static {v${registers[0]}, v${registers[1]}, " +
                            "v${registers[2]}}, "
                    } else {
                        check(
                            registers[1] == registers[0] + 1 &&
                                registers[2] == registers[0] + 2,
                        ) { "a74.a registers not contiguous: $registers" }
                        "invoke-static/range {v${registers[0]} .. v${registers[2]}}, "
                    }
                    resolverLambda.replaceInstruction(
                        index,
                        invoke + EXTENSION +
                            "->resolveLosslessWithRetry(Ljava/lang/String;Z" +
                            "Ljava/util/Set;)Ljava/lang/Object;",
                    )
                    redirected++
                }
            }
            check(redirected == 1) {
                "Lossless resolve a74.a not found exactly once in u64 " +
                    "(found $redirected)"
            }

            // Block the lossy fallback for downloads. When a74.a
            // finds no FLAC, u64 races the lossy sources via
            // a74.b(id, str, z, lossless, set, set, continuation)
            // (verified in the 9.0.0 decompile/dex, classes2.dex).
            // Redirect it to the extension: for the active download
            // song it throws, so the song waits and retries lossless
            // instead of saving .ogg; playback keeps the stock race.
            var lossyRedirected = 0
            resolverLambda.instructions.toList().forEachIndexed { index, instruction ->
                val reference = (instruction as? ReferenceInstruction)
                    ?.reference as? MethodReference
                if (reference != null &&
                    reference.definingClass == "La74;" &&
                    reference.name == "b" &&
                    reference.parameterTypes.size == 7
                ) {
                    val range = instruction as?
                        com.android.tools.smali.dexlib2.iface.instruction
                            .formats.Instruction3rc
                        ?: error("Unexpected a74.b invoke format: $instruction")
                    check(range.registerCount == 7) {
                        "a74.b register count ${range.registerCount}"
                    }
                    val start = range.startRegister
                    resolverLambda.replaceInstruction(
                        index,
                        "invoke-static/range {v$start .. v${start + 6}}, " +
                            EXTENSION +
                            "->resolveLossyRaceOrThrow(Ljava/lang/String;" +
                            "Ljava/lang/String;ZZLjava/util/Set;" +
                            "Ljava/util/Set;Ljava/lang/Object;)" +
                            "Ljava/lang/Object;",
                    )
                    lossyRedirected++
                }
            }
            check(lossyRedirected == 1) {
                "Lossy race a74.b not found exactly once in u64 " +
                    "(found $lossyRedirected)"
            }
        }
    }


private const val ORIGINAL_PACKAGE_NAME = "com.Shashwat.Muzo"

@Suppress("unused")
val changePackageNamePatch =
    patch(
        name = "Change package name",
        description = "Changes the app package name so the renamed app " +
            "installs separately with its own data, alongside the original " +
            "Muzo. Google sign-in and Firebase features are bound to the " +
            "original package and may not work in the renamed install.",
    ) {
        compatibleWith(COMPATIBILITY_MUZO)

        val packageName by stringOption(
            key = "packageName",
            default = "com.muzo.uno",
            title = "Package name",
            description = "A new package name for the patched app.",
            required = true,
        ) {
            it?.matches(Regex("^[a-z]\\w*(\\.[a-z]\\w*)+$")) == true
        }

        execute {
            val newPackageName = packageName!!
            if (newPackageName == ORIGINAL_PACKAGE_NAME) return@execute

            // Pairs of the original authority and the renamed authority,
            // for the bytecode string pass below.
            val providerReplacements = mutableListOf<Pair<String, String>>()

            document("AndroidManifest.xml").use { document ->
                val manifest = document.documentElement
                val oldPackageName = manifest.getAttribute("package")
                    .ifEmpty { ORIGINAL_PACKAGE_NAME }
                manifest.setAttribute("package", newPackageName)

                val classAttributes =
                    setOf("name", "targetActivity", "backupAgent", "manageSpaceActivity")
                val classTags = setOf(
                    "application", "activity", "activity-alias", "service",
                    "receiver", "provider", "instrumentation",
                )

                fun rewriteNode(node: Node) {
                    if (node is Element) {
                        val tag = node.tagName
                        val attributes = node.attributes
                        for (i in 0 until attributes.length) {
                            val attr = attributes.item(i)
                            val localName = attr.nodeName.substringAfter(':')
                            val value = attr.nodeValue ?: continue

                            // Package attribute already set above; the blanket
                            // replace below would rename it a second time.
                            if (node === manifest && localName == "package") continue

                            // Relative class names resolve against the manifest
                            // package, so pin them to the original package
                            // (the classes themselves do not move).
                            if (tag in classTags && localName in classAttributes) {
                                if (value.startsWith(".")) {
                                    attr.nodeValue = oldPackageName + value
                                } else if (!value.contains(".")) {
                                    attr.nodeValue = "$oldPackageName.$value"
                                }
                                continue
                            }

                            // Provider authorities, custom permissions
                            // (DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION) and
                            // any other package-prefixed value.
                            if (value.contains(oldPackageName)) {
                                val newValue = value.replace(oldPackageName, newPackageName)
                                if (localName == "authorities") {
                                    providerReplacements.add(value to newValue)
                                }
                                attr.nodeValue = newValue
                            }
                        }
                    }
                    val children = node.childNodes
                    for (i in 0 until children.length) {
                        rewriteNode(children.item(i))
                    }
                }

                rewriteNode(manifest)
            }

            // Bytecode: exact package string and renamed provider
            // authorities (FileProvider URIs are built from these).
            val targets = listOf(
                string(ORIGINAL_PACKAGE_NAME),
            ) + providerReplacements.map { string(it.first, StringComparisonType.CONTAINS) }
            targets.forEach { stringFilter ->
                Fingerprint(filters = listOf(stringFilter))
                    .matchAllMethodIndicesForEach(requireMatches = false) { index ->
                        val instruction = getInstruction(index)
                        val found = instruction.getReference<StringReference>()!!.string
                        val transformed = when {
                            found == ORIGINAL_PACKAGE_NAME -> newPackageName
                            else -> providerReplacements
                                .firstOrNull { found.contains(it.first) }
                                ?.let { found.replaceFirst(it.first, it.second) }
                        } ?: return@matchAllMethodIndicesForEach
                        replaceInstruction(
                            index,
                            BuilderInstruction21c(
                                Opcode.CONST_STRING,
                                (instruction as OneRegisterInstruction).registerA,
                                ImmutableStringReference(transformed),
                            ),
                        )
                    }
            }
        }
    }


@Suppress("unused")
val microGSupportPatch =
    patch(
        name = "microG support",
        description = "Routes Google Play Services calls to microG/GmsCore " +
            "instead of the real Play Services, so Continue with Google " +
            "uses the account signed into microG. Sign-in bypasses " +
            "Android Credential Manager (which only asks Play Services " +
            "unless microG is selected as a credential provider, a " +
            "setting some phones hide) and opens microG's account " +
            "picker directly. Email and password sign-in is " +
            "unaffected. Leave this off if your phone already has " +
            "Play Services with your account.",
        default = false,
    ) {
        dependsOn(muzoExtensionPatch)
        compatibleWith(COMPATIBILITY_MUZO)

        val gmsPackage by stringOption(
            key = "gmsPackage",
            default = "app.revanced.android.gms",
            title = "microG package name",
            description = "Package name of the installed microG/GmsCore app.",
            required = true,
        )

        val spoofedSignature by stringOption(
            key = "spoofedSignature",
            default = "dff28573046cf07263b1b316fc856d475f112a03",
            title = "Spoofed package signature (SHA-1)",
            description = "Real SHA-1 certificate digest of Muzo declared to " +
                "microG via SPOOFED_PACKAGE_SIGNATURE so Google OAuth2 " +
                "accepts token requests for the original package.",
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
            // interface descriptors or service class names, otherwise Binder
            // throws SecurityException. The one exception is the Google ID
            // credential type: MicroG-RE's Credential Manager provider
            // declares capability
            // "<vendor>.android.libraries.identity.googleid.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL"
            // (custom capability string bypassing the system check), so the
            // stock com.google type only matches Play Services' provider and
            // Credential Manager reports no Google account. Rewriting the
            // exact type string fixes both the request and the response
            // type check; BUNDLE_KEY_* strings stay com.google, matching
            // what microG reads and returns.
            val exactReplacements: Map<String, String> =
                listOf(
                    "com.google",
                    "com.google.android.gms",
                    "com.google.android.c2dm.permission.RECEIVE",
                    "com.google.android.c2dm.intent.RECEIVE",
                    "com.google.android.c2dm.intent.REGISTER",
                    "com.google.android.gms.permission.AD_ID",
                    "com.google.android.gms.auth.api.identity.service.signin.START",
                    "com.google.android.gms.auth.api.signin.service.START",
                    "com.google.android.gms.credential.manager.service.firstparty.START",
                    "com.google.android.gms.common.service.START",
                    "com.google.android.gms.auth.service.START",
                    "com.google.android.gms.accounts.ACCOUNT_SERVICE",
                ).associateWith { it.replaceFirst("com.google", vendorGroup) } +
                    mapOf(
                        "com.google.android.gms" to target,
                        "com.google.android.libraries.identity.googleid.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL" to
                            "$vendorGroup.android.libraries.identity.googleid.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL",
                    )

            val targets = listOf(
                string("com.google", StringComparisonType.STARTS_WITH),
            )
            targets.forEach { stringFilter ->
                Fingerprint(filters = listOf(stringFilter))
                    .matchAllMethodIndicesForEach(requireMatches = false) { index ->
                        val instruction = getInstruction(index)
                        val found = instruction.getReference<StringReference>()!!.string
                        val transformed = exactReplacements[found]
                            ?: return@matchAllMethodIndicesForEach
                        replaceInstruction(
                            index,
                            BuilderInstruction21c(
                                Opcode.CONST_STRING,
                                (instruction as OneRegisterInstruction).registerA,
                                ImmutableStringReference(transformed),
                            ),
                        )
                    }
            }


            // Bypass Credential Manager for Google sign-in. Muzo's
            // auth lambda kv.invokeSuspend calls
            // sj.q(Context, a12, kv) - the Credential Manager
            // getCredential suspend call (verified in the 9.0.0 dex:
            // Lsj;->q(Landroid/content/Context;La12;Lkv;)
            // Ljava/lang/Object;). Credential Manager only queries
            // providers selected in system settings; vivo/OriginOS
            // hides that screen and reverts the secure setting, so
            // it only ever asks Play Services and fails with "No
            // credentials available". Redirect the call to the
            // extension, which launches microG's assisted sign-in
            // account picker directly and resumes the coroutine with
            // the same credential response shape.
            val authMethod = Fingerprint(
                definingClass = "Lkv;",
                name = "invokeSuspend",
                returnType = "Ljava/lang/Object;",
                parameters = listOf("Ljava/lang/Object;"),
            ).method
            var redirected = 0
            authMethod.instructions.toList().forEachIndexed { index, instruction ->
                val reference = (instruction as? ReferenceInstruction)
                    ?.reference as? MethodReference
                if (reference != null &&
                    reference.definingClass == "Lsj;" &&
                    reference.name == "q" &&
                    reference.parameterTypes.map { it.toString() } ==
                        listOf("Landroid/content/Context;", "La12;", "Lkv;")
                ) {
                    val registers = when (instruction) {
                        is com.android.tools.smali.dexlib2.iface.instruction
                            .formats.Instruction35c ->
                            listOf(
                                instruction.registerC,
                                instruction.registerD,
                                instruction.registerE,
                            )
                        is com.android.tools.smali.dexlib2.iface.instruction
                            .formats.Instruction3rc ->
                            (instruction.startRegister until
                                instruction.startRegister + instruction.registerCount)
                                .toList()
                        else -> error("Unexpected sj.q invoke format: $instruction")
                    }
                    check(registers.size == 3) { "sj.q invoke registers: $registers" }
                    val invoke = if (registers.all { it < 16 }) {
                        "invoke-static {v${registers[0]}, v${registers[1]}, " +
                            "v${registers[2]}}, "
                    } else {
                        check(
                            registers[1] == registers[0] + 1 &&
                                registers[2] == registers[0] + 2,
                        ) { "sj.q registers not contiguous: $registers" }
                        "invoke-static/range {v${registers[0]} .. v${registers[2]}}, "
                    }
                    authMethod.replaceInstruction(
                        index,
                        invoke +
                            "Lapp/morphe/extension/muzo/MuzoGoogleAuth;" +
                            "->getCredential(Landroid/content/Context;" +
                            "Ljava/lang/Object;Ljava/lang/Object;)" +
                            "Ljava/lang/Object;",
                    )
                    redirected++
                }
            }
            check(redirected == 1) {
                "Credential Manager call sj.q not found exactly once in kv " +
                    "(found $redirected)"
            }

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

                // Spoofed identity metadata read by microG RE so OAuth2
                // token requests are made as the original Muzo package.
                listOf(
                    "$target.SPOOFED_PACKAGE_NAME" to ORIGINAL_PACKAGE_NAME,
                    "$target.SPOOFED_PACKAGE_SIGNATURE" to signature,
                    "app.revanced.MICROG_PACKAGE_NAME" to target,
                ).forEach { (metaName, metaValue) ->
                    val meta = document.createElement("meta-data")
                    meta.setAttribute("android:name", metaName)
                    meta.setAttribute("android:value", metaValue)
                    application.appendChild(meta)
                }


                // Trampoline activity the extension launches to show
                // microG's account picker for Google sign-in.
                val authActivity = document.createElement("activity")
                authActivity.setAttribute(
                    "android:name",
                    "app.morphe.extension.muzo.MuzoGoogleAuthActivity",
                )
                authActivity.setAttribute("android:exported", "false")
                authActivity.setAttribute(
                    "android:theme",
                    "@android:style/Theme.Translucent.NoTitleBar",
                )
                authActivity.setAttribute(
                    "android:configChanges",
                    "keyboardHidden|orientation|screenSize",
                )
                application.appendChild(authActivity)

                // Package visibility: without this microG is invisible to
                // the app and GMS calls fail SERVICE_MISSING.
                val queries = manifest.getElementsByTagName("queries").item(0) as? Element
                    ?: document.createElement("queries").also {
                        manifest.insertBefore(it, application)
                    }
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


@Suppress("unused")
val downloadArtistPatch =
    patch(
        name = "Download artist",
        description = "Adds a Download Artist item to the artist menu " +
            "(overflow and long-press), which downloads the artist's " +
            "top songs plus their albums, singles and EPs through " +
            "Muzo's normal download queue, grouped per album. Songs " +
            "are queued once even when they appear in both top songs " +
            "and an album.",
    ) {
        dependsOn(muzoExtensionPatch)
        compatibleWith(COMPATIBILITY_MUZO)

        execute {
            // gg0.invoke builds the artist menu in its e == 1 case
            // (About / Search / Share Artist). Append the download
            // item after Share Artist, before that case returns.
            // Register layout verified in the 9.0.0 dex: invoke has
            // 25 registers (this v23, list v24); at the Share Artist
            // return v15 is the menu list, v10 the yf5 menu
            // controller, v13 the Artist, v12 the Context and v14
            // the stripped channel id.
            val method = Fingerprint(
                definingClass = "Lgg0;",
                name = "invoke",
                returnType = "Ljava/lang/Object;",
                parameters = listOf("Ljava/lang/Object;"),
                strings = listOf("About", "Search", "Share Artist"),
            ).method
            val registerCount = method.implementation?.registerCount
                ?: error("gg0.invoke has no implementation")
            check(registerCount == 25) {
                "gg0.invoke register count $registerCount, expected 25"
            }
            val instructions = method.instructions.toList()
            val shareIndex = instructions.indexOfFirst { instruction ->
                instruction is com.android.tools.smali.dexlib2.iface
                    .instruction.formats.Instruction21c &&
                    instruction.opcode == Opcode.CONST_STRING &&
                    (instruction.reference as? StringReference)?.string ==
                        "Share Artist"
            }
            check(shareIndex >= 0) { "Share Artist menu item not found in gg0" }
            val returnIndex = (shareIndex until instructions.size).firstOrNull {
                instructions[it].opcode == Opcode.RETURN_OBJECT
            } ?: error("Artist menu return not found in gg0")
            // Byte-verified against the 9.0.0 dex (classes2.dex,
            // gg0.invoke, 25 registers): the e == 1 artist case is
            // idx 156-205. check-cast v10 yf5 (156), v13 Artist
            // (158-159), v12 Context (160-161), v14 String channel
            // id (162-163), v15 menu List (164-165); "Share Artist"
            // const-string at idx 201, its us1.u call at idx 204,
            // return-object v4 at idx 205. So the hook registers
            // {v15, v10, v13, v12, v14} are correct as shipped;
            // the on-device failure is in the extension's blocking
            // continuation (see MuzoContinuation), not here. Fail
            // the patch loudly if this layout ever shifts instead
            // of silently passing wrong registers on device.
            check(returnIndex == shareIndex + 4) {
                "gg0 artist menu layout shifted: Share Artist at " +
                    "$shareIndex, return at $returnIndex, expected " +
                    "return == share + 4"
            }
            // v0/v1 are dead at the return (v0 last held the list
            // copy consumed at idx 203), so they can carry the log
            // line. Tag MuzoArtistDownload matches the extension
            // logs: if this line appears but no extension lines
            // follow, the extension call itself is failing; if it
            // never appears, the menu being opened is not gg0.
            method.addInstructions(
                returnIndex,
                """
                    const-string v0, "MuzoArtistDownload"
                    const-string v1, "artist menu hook: adding Download Artist item"
                    invoke-static {v0, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I
                    invoke-static {v15, v10, v13, v12, v14}, $ARTIST_EXTENSION->addDownloadArtistItem(Ljava/util/List;Ljava/lang/Object;Ljava/lang/Object;Landroid/content/Context;Ljava/lang/String;)V
                """.trimIndent(),
            )
        }
    }

@Suppress("unused")
val downloadCenterPatch =
    patch(
        name = "Download center",
        description = "Adds a Download Center page (profile menu " +
            "button, second launcher icon, and tapping the download " +
            "notification opens it), styled like Muzo: " +
            "downloading songs with progress and speed, pause/resume " +
            "per song and for all, cancel, full downloaded history " +
            "with format, size, date and Music/Muzo path, and failed " +
            "songs with retry. Pausing the in-flight song stops its " +
            "transfer; resuming re-queues it and that song restarts.",
    ) {
        dependsOn(muzoExtensionPatch)
        compatibleWith(COMPATIBILITY_MUZO)

        execute {
            // Manifest: declare the Download Center activity with its
            // own launcher entry, the least invasive entry point (no
            // Compose UI hook to break). The download notification
            // also opens it via content intent.
            document("AndroidManifest.xml").use { document ->
                val manifest = document.documentElement
                val application =
                    manifest.getElementsByTagName("application").item(0)
                        as Element
                val activity = document.createElement("activity")
                activity.setAttribute(
                    "android:name",
                    "app.morphe.extension.muzo.MuzoDownloadCenterActivity",
                )
                activity.setAttribute("android:label", "Download Center")
                activity.setAttribute("android:exported", "true")
                activity.setAttribute(
                    "android:theme",
                    "@android:style/Theme.Material.Light.NoActionBar",
                )
                activity.setAttribute(
                    "android:configChanges",
                    "keyboardHidden|orientation|screenSize",
                )
                val intentFilter = document.createElement("intent-filter")
                val action = document.createElement("action")
                action.setAttribute(
                    "android:name",
                    "android.intent.action.MAIN",
                )
                intentFilter.appendChild(action)
                val category = document.createElement("category")
                category.setAttribute(
                    "android:name",
                    "android.intent.category.LAUNCHER",
                )
                intentFilter.appendChild(category)
                activity.appendChild(intentFilter)
                application.appendChild(activity)
            }

            // Hook the top of onStartCommand so the watcher enforces
            // paused state even without the other download patches.
            val method = onStartCommandFingerprint.method
            val thisReg = thisRegister(method)
            val invoke =
                if (thisReg < 16) {
                    "invoke-static {v$thisReg}, "
                } else {
                    "invoke-static/range {v$thisReg .. v$thisReg}, "
                }
            method.addInstruction(
                0,
                invoke + EXTENSION +
                    "->onServiceStartCenter(Landroid/app/Service;)V",
            )
            hookAppStart("onAppStartCenter")

            // Profile menu button: the menu lambda is the only method
            // holding the exact strings "Friends & messages",
            // "Notifications" and "Settings" (verified unique in
            // classes2.dex of the 9.0.0 APK). Its rows are built with
            // ys2.f(label, onClick, subtitle, bool, bool, icon,
            // trailing, composer, changed, default). Insert a call
            // to the extension right after the Settings row, passing
            // the composer register that row received, so the
            // extension adds a matching "Download Center" row below
            // Settings.
            val menuMethod = Fingerprint(
                strings = listOf(
                    "Friends & messages", "Notifications", "Settings",
                ),
            ).method
            val menuInstructions = menuMethod.instructions.toList()
            val settingsIndex = menuInstructions.indexOfFirst { instruction ->
                instruction is com.android.tools.smali.dexlib2.iface
                    .instruction.formats.Instruction21c &&
                    instruction.opcode == Opcode.CONST_STRING &&
                    (instruction.reference as? StringReference)?.string ==
                        "Settings"
            }
            check(settingsIndex >= 0) {
                "Settings profile-menu row not found"
            }
            var rowIndex = -1
            var composerRegister = -1
            for (i in settingsIndex until menuInstructions.size) {
                val instruction = menuInstructions[i]
                val reference = (instruction as? ReferenceInstruction)
                    ?.reference as? MethodReference
                if (reference != null &&
                    reference.definingClass == "Lys2;" &&
                    reference.name == "f" &&
                    reference.parameterTypes.size == 10
                ) {
                    rowIndex = i
                    val range = instruction as?
                        com.android.tools.smali.dexlib2.iface.instruction
                            .formats.Instruction3rc
                        ?: error("Unexpected ys2.f invoke format: $instruction")
                    check(range.registerCount == 10) {
                        "ys2.f register count ${range.registerCount}"
                    }
                    // Composer is parameter 8 (index 7), all single
                    // registers.
                    composerRegister = range.startRegister + 7
                    break
                }
            }
            check(rowIndex >= 0) { "ys2.f Settings row call not found" }
            val menuInvoke = if (composerRegister < 16) {
                "invoke-static {v$composerRegister}, "
            } else {
                "invoke-static/range " +
                    "{v$composerRegister .. v$composerRegister}, "
            }
            menuMethod.addInstruction(
                rowIndex + 1,
                menuInvoke + EXTENSION +
                    "->addDownloadCenterMenuItem(Ljava/lang/Object;)V",
            )
        }
    }
