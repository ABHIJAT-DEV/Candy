/*
 * Copyright (C) 2026 piko <https://github.com/crimera/piko>
 *
 * See the included NOTICE file for GPLv3 §7(b) terms that apply to this code.
 *
 * Adapted for the ABHIJAT Patches repository: extensions here are built as
 * payloads named extensions/hxreborn/<module>-<group>.mpe, so this patch
 * extends with the shared and instagram payloads under those names instead
 * of the upstream extensions/shared.mpe / extensions/instagram.mpe names.
 * Everything else mirrors sharedExtensionPatch in morphe-patches-library,
 * including the patches release version stamp on the extension Utils class.
 */

package app.crimera.patches.instagram.misc.extension

import app.crimera.patches.instagram.misc.extension.hooks.instagramInitHook
import app.morphe.patcher.Fingerprint
import app.morphe.patcher.patch.classDefBy
import app.morphe.patcher.patch.patch
import app.morphe.patcher.util.returnEarly
import app.morphe.patches.all.misc.extension.SHARED_UTILS_EXTENSION_CLASS
import com.android.tools.smali.dexlib2.AccessFlags
import java.net.URLDecoder
import java.util.jar.JarFile

// Same fingerprint as MorpheUtilsPatchesVersionFingerprint in
// morphe-patches-library (internal there, so it is restated here).
private val utilsPatchesVersionFingerprint =
    Fingerprint(
        definingClass = SHARED_UTILS_EXTENSION_CLASS,
        name = "getPatchesReleaseVersion",
        accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.STATIC),
        returnType = "Ljava/lang/String;",
        parameters = listOf(),
    )

@Suppress("unused")
val sharedExtensionPatch =
    patch(
        default = false,
    ) {
        extendWith("extensions/hxreborn/shared-shared.mpe")
        extendWith("extensions/hxreborn/instagram-instagram.mpe")

        execute {
            // Verify the extension class exists.
            classDefBy(SHARED_UTILS_EXTENSION_CLASS)
        }

        finalize {
            // The hooks are made in finalize to ensure that the context is
            // hooked before any other patches.
            instagramInitHook(SHARED_UTILS_EXTENSION_CLASS)

            // Modify Utils method to include the patches release version.
            utilsPatchesVersionFingerprint.method.apply {
                /**
                 * @return The file path for the jar this classfile is contained inside.
                 */
                fun getCurrentJarFilePath(): String {
                    val className = object {}::class.java.enclosingClass.name.replace('.', '/') + ".class"
                    val classUrl = object {}::class.java.classLoader?.getResource(className)
                    if (classUrl != null) {
                        val urlString = classUrl.toString()

                        if (urlString.startsWith("jar:file:")) {
                            val end = urlString.lastIndexOf('!')

                            return URLDecoder.decode(urlString.substring("jar:file:".length, end), "UTF-8")
                        }
                    }
                    throw IllegalStateException("Not running from inside a JAR file.")
                }

                /**
                 * @return The value for the manifest entry,
                 * or "Unknown" if the entry does not exist or is blank.
                 */
                @Suppress("SameParameterValue")
                fun getPatchesManifestEntry(attributeKey: String) = JarFile(getCurrentJarFilePath()).use { jarFile ->
                    jarFile.manifest.mainAttributes.entries.firstOrNull {
                        it.key.toString() == attributeKey
                    }?.value?.toString()
                        ?: "Unknown"
                }

                val manifestValue = getPatchesManifestEntry("Version")
                returnEarly(manifestValue)
            }
        }
    }
