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
            check(replaced > 0) { "400-track pagination cap not found in tj0" }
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
        }
    }
