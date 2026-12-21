import com.android.tools.r8.CompilationMode
import com.android.tools.r8.D8
import com.android.tools.r8.D8Command
import com.android.tools.r8.OutputMode
import com.android.tools.r8.utils.ArchiveResourceProvider
import ru.vyarus.gradle.plugin.animalsniffer.AnimalSniffer
import java.util.zip.ZipEntry
import java.util.zip.ZipFile
import java.util.zip.ZipOutputStream

import java.io.File
import javax.inject.Inject
import org.gradle.api.DefaultTask
import org.gradle.api.file.ConfigurableFileCollection
import org.gradle.api.file.RegularFileProperty
import org.gradle.api.tasks.CacheableTask
import org.gradle.api.tasks.Classpath
import org.gradle.api.tasks.InputFile
import org.gradle.api.tasks.Optional
import org.gradle.api.tasks.OutputFile
import org.gradle.api.tasks.PathSensitive
import org.gradle.api.tasks.PathSensitivity
import org.gradle.api.tasks.TaskAction
import org.gradle.api.tasks.testing.Test
import org.gradle.jvm.tasks.Jar
import org.gradle.process.ExecOperations

@CacheableTask
abstract class GenerateTargetBindingsTask @Inject constructor(
    private val execOperations: ExecOperations,
) : DefaultTask() {
    @get:InputFile
    @get:PathSensitive(PathSensitivity.RELATIVE)
    abstract val profileFile: RegularFileProperty

    @get:InputFile
    @get:PathSensitive(PathSensitivity.RELATIVE)
    abstract val productCatalogFile: RegularFileProperty

    @get:Optional
    @get:InputFile
    @get:PathSensitive(PathSensitivity.RELATIVE)
    abstract val portBundleFile: RegularFileProperty

    @get:Classpath
    abstract val compilerClasspath: ConfigurableFileCollection

    @get:OutputFile
    abstract val bindingsOutputFile: RegularFileProperty

    @get:OutputFile
    abstract val admissionOutputFile: RegularFileProperty

    @TaskAction
    fun generate() {
        execOperations.javaexec {
            classpath(compilerClasspath)
            mainClass.set("dev.jason.gboardpatches.tools.bindings.TargetBindingGenerator")
            args(
                profileFile.get().asFile.absolutePath,
                productCatalogFile.get().asFile.absolutePath,
                portBundleFile.orNull?.asFile?.absolutePath ?: "-",
                bindingsOutputFile.get().asFile.absolutePath,
                admissionOutputFile.get().asFile.absolutePath,
            )
        }
    }
}

plugins {
    alias(libs.plugins.animalsniffer)
}

group = "app.hxreborn"

patches {
    about {
        name = "ABHIJAT Patches"
        description = "Patches for Instagram, Candy Crush Saga, Candy Crush Soda Saga and more, all in one bundle"
        source = "git@github.com:ABHIJAT-DEV/Candy.git"
        author = "ABHIJAT-DEV"
        contact = "https://github.com/ABHIJAT-DEV/Candy/issues"
        website = "https://github.com/ABHIJAT-DEV/Candy"
        license = "GPLv3"
    }
}

java {
    sourceCompatibility = JavaVersion.VERSION_11
}

sourceSets {
    create("tools") {
        java.srcDir("src/tools/java")
        compileClasspath += sourceSets["main"].compileClasspath
        runtimeClasspath += sourceSets["main"].runtimeClasspath
    }
}

dependencies {
    implementation(libs.morphe.patches.library)
    // Gboard patches (jasonwu1994/Gboard-patches, GPL-3.0).
    implementation(libs.gson)
    testImplementation(libs.gson)
    testImplementation("junit:junit:4.13.2")
    testImplementation("org.ow2.asm:asm-analysis:9.7.1")
    testImplementation("org.ow2.asm:asm-tree:9.7.1")
    implementation(libs.pngj)
    // Used directly by the Instagram theme patches (ARSCLib table encoding).
    compileOnly(libs.arsclib)
    testImplementation(kotlin("test"))
    testImplementation(libs.kotlinx.coroutines.core)
    testImplementation(libs.asm)
    testImplementation(libs.arsclib)
    testImplementation("app.morphe:morphe-patcher:${libs.versions.morphe.patcher.get()}")

    signature(libs.android.api.signature) { artifact { type = "signature" } }
}

animalsniffer {
    sourceSets = emptyList()
}

tasks {
    jar {
        exclude("ar/com/hjg/pngj/pixels/ImageLine*.class")
        // Gson must stay bundled: Gboard patches use it at patch time and
        // the Morphe patcher host does not provide it.
        exclude(
            "app/morphe/util/PatchListGeneratorKt*.class",
            "app/morphe/util/JsonPatch*.class",
            "app/morphe/util/JsonCompatibility*.class",
        )
        exclude("LICENSE.txt", "NOTICE.txt")
        from(rootProject.file("LICENSE"))
        from(rootProject.file("NOTICE"))
        from(rootProject.file("third-party/licenses")) { into("META-INF/third-party/licenses") }

        doLast {
            val archive = archiveFile.get().asFile
            val stripped = File(archive.parentFile, archive.name + ".tmp")
            ZipFile(archive).use { zip ->
                ZipOutputStream(stripped.outputStream()).use { out ->
                    zip.entries().asSequence().filterNot { it.isDirectory }.forEach { entry ->
                        out.putNextEntry(ZipEntry(entry))
                        zip.getInputStream(entry).use { it.copyTo(out) }
                        out.closeEntry()
                    }
                }
            }
            stripped.renameTo(archive)
        }
    }

    processResources {
        inputs.property("version", project.version)
        filesMatching("proton-bundle-version.txt") {
            expand("version" to project.version)
        }
    }

    withType<Test> {
        useJUnitPlatform()
    }

    val strippedPayloadsDirectory = layout.buildDirectory.dir("strippedPayloads")
    val unstrippedResourcesDirectory = processResources.map { it.destinationDir }
    val stripPayloadClasses = register<JavaExec>("stripPayloadClasses") {
        description = "Removes the empty resource holder class and the classes a removed.list names from the payload dexes"
        classpath = sourceSets["tools"].runtimeClasspath
        mainClass.set("app.hxreborn.payloadtools.StripPayloadClasses")
        inputs.files(unstrippedResourcesDirectory.map { directory -> fileTree(directory) { include("**/*.mpe") } })
            .withPropertyName("payloads")
        inputs.files(fileTree(rootProject.file("extensions")) {
            include("*/*/removed.list")
        }).withPropertyName("removedLists")
        outputs.dir(strippedPayloadsDirectory).withPropertyName("strippedPayloads")
        doFirst {
            delete(strippedPayloadsDirectory)
            args(
                unstrippedResourcesDirectory.get().absolutePath,
                rootProject.file("extensions").absolutePath,
                strippedPayloadsDirectory.get().asFile.absolutePath,
            )
        }
    }

    jar {
        from(stripPayloadClasses)
        eachFile {
            if (name.endsWith(".mpe") && !file.startsWith(strippedPayloadsDirectory.get().asFile)) exclude()
        }
    }

    test {
        dependsOn(stripPayloadClasses)
        classpath = files(strippedPayloadsDirectory) + classpath
    }

    register<JavaExec>("generatePatchesList") {
        description = "Build patch with patch list"

        dependsOn("buildAndroid")

        classpath = sourceSets["main"].runtimeClasspath
        mainClass.set("app.morphe.util.PatchListGeneratorKt")
    }

    val desugarPatchesClasses = register("desugarPatchesClasses") {
        description = "Desugars the patches file classes to API level 26 for the Android API check"
        val patchesFile = jar.flatMap { it.archiveFile }
        val classpath = sourceSets["main"].compileClasspath
        val output = layout.buildDirectory.file("animalsniffer/patches-desugared.jar")

        inputs.file(patchesFile)
        inputs.files(classpath)
        outputs.file(output)

        doLast {
            val patchesPath = patchesFile.get().asFile.toPath()
            val outputPath = output.get().asFile.toPath()

            D8.run(
                D8Command.builder()
                    .addProgramResourceProvider(ArchiveResourceProvider.fromArchive(patchesPath, true))
                    .addClasspathFiles(classpath.files.filter { it.exists() }.map { it.toPath() })
                    .setMode(CompilationMode.DEBUG)
                    .setMinApiLevel(26)
                    .setOutput(outputPath, OutputMode.ClassFile)
                    .build()
            )
        }
    }

    val extractPatchesClasses = register<Sync>("extractPatchesClasses") {
        description = "Extracts the desugared patches classes for the Android API check"
        from(desugarPatchesClasses.map { zipTree(it.outputs.files.singleFile) }) {
            include("**/*.class")
        }
        into(layout.buildDirectory.dir("animalsniffer/patches-classes"))
    }

    val checkAndroidApi = register<AnimalSniffer>("checkAndroidApi") {
        description = "Checks that the patches file only uses APIs available on Android."
        group = "verification"

        source(extractPatchesClasses)
        classpath = sourceSets["main"].compileClasspath
        animalsnifferSignatures = configurations["signature"]
        animalsnifferClasspath = configurations["animalsniffer"]
        sourcesDirs = sourceSets["main"].allSource.sourceDirectories
        reports.text.outputLocation = layout.buildDirectory.file("reports/animalsniffer/patches.text")
        reports.csv.outputLocation = layout.buildDirectory.file("reports/animalsniffer/patches.csv")
    }

    check {
        dependsOn(checkAndroidApi)
    }

    named("buildAndroid") {
        dependsOn(checkAndroidApi)
    }

    publish {
        dependsOn("generatePatchesList")
    }
}

// ---------------------------------------------------------------------------
// Gboard patches, copied from jasonwu1994/Gboard-patches (GPL-3.0) at
// b699763. Build logic below is the source patches/build.gradle.kts adapted:
// Candy keeps its own about{}, group and generatePatchesList; the source
// syncExtension test wiring points at Candy payload projects instead of
// :extensions:extension/:extensions:calculator.
// ---------------------------------------------------------------------------

val generatedPatchInfoDir = layout.buildDirectory.dir("generated/sources/patchBuildInfo/kotlin/main")
val generatedVersionBindingsDir = layout.buildDirectory.dir("generated/sources/versionBindings/kotlin/main")
val generatedPreviewAssetsResourcesDir = layout.buildDirectory.dir("generated/resources/previewAssets/main")
val generatedLanFtpResourcesDir = layout.buildDirectory.dir("generated/resources/lanFtp/main")
val bindingCompilerSourceSet = sourceSets.create("bindingCompiler") {
    java.srcDir("src/bindingCompiler/kotlin")
}
val patchMetadataSourceSet = sourceSets.create("patchMetadata") {
    java.srcDir("src/patchMetadata/kotlin")
}
dependencies {
    add(bindingCompilerSourceSet.implementationConfigurationName, libs.gson)
    add(patchMetadataSourceSet.implementationConfigurationName, libs.gson)
}
patchMetadataSourceSet.compileClasspath += sourceSets.main.get().output
patchMetadataSourceSet.runtimeClasspath += sourceSets.main.get().output
val previewAssetsSourceDir = layout.projectDirectory.dir("src/main/resources/settings-previews")
val portBundleOverride = providers.gradleProperty("gboardPortBundleFile")
val versionBindingsOverride = providers.gradleProperty("gboardReviewedBindingsFile")
if (portBundleOverride.isPresent != versionBindingsOverride.isPresent) {
    throw GradleException(
        "gboardPortBundleFile and gboardReviewedBindingsFile must be provided together"
    )
}
val versionBindingsProfile = objects.fileProperty().apply {
    set(layout.projectDirectory.file("src/main/resources/gboard/gboard-version-bindings.json"))
    if (versionBindingsOverride.isPresent) {
        set(layout.file(versionBindingsOverride.map { path -> file(path) }))
    }
}
val gboardProductCatalog = layout.projectDirectory.file(
    "src/main/resources/gboard/gboard-port-product-catalog.json"
)
val compiledPatchClasses = layout.buildDirectory.dir("classes/kotlin/main")

configurations.named(patchMetadataSourceSet.implementationConfigurationName) {
    extendsFrom(configurations["implementation"])
}

sourceSets.test {
    compileClasspath += bindingCompilerSourceSet.output
    runtimeClasspath += bindingCompilerSourceSet.output
}

kotlin {
    compilerOptions {
        freeCompilerArgs.add("-Xcontext-parameters")
    }
}

sourceSets.named("main") {
    java.srcDir(generatedPatchInfoDir)
    java.srcDir(generatedVersionBindingsDir)
    resources.srcDir(generatedPreviewAssetsResourcesDir)
    resources.srcDir(generatedLanFtpResourcesDir)
}

val generatePatchBuildInfo = tasks.register("generatePatchBuildInfo") {
    val outputDir = generatedPatchInfoDir
    val patchVersion = project.version.toString()

    inputs.property("patchVersion", patchVersion)
    outputs.dir(outputDir)

    doLast {
        val packageDir = outputDir.get().file("dev/jason/gboardpatches/patches/shared").asFile
        packageDir.mkdirs()

        packageDir.resolve("PatchBuildInfo.kt").writeText(
            """
            package dev.jason.gboardpatches.patches.shared

            internal object PatchBuildInfo {
                const val VERSION = "$patchVersion"
            }
            """.trimIndent()
        )
    }
}

val generatePreviewAssetsIndex = tasks.register("generatePreviewAssetsIndex") {
    val sourceDir = previewAssetsSourceDir
    val outputFile = generatedPreviewAssetsResourcesDir.map { directory ->
        directory.file("settings-previews/index.txt")
    }

    inputs.dir(sourceDir)
    outputs.file(outputFile)

    doLast {
        val sourceRoot = sourceDir.asFile
        if (!sourceRoot.exists()) {
            throw GradleException("Preview assets directory not found: $sourceRoot")
        }

        val indexedAssets = sourceRoot.walkTopDown()
            .filter { file -> file.isFile && file.name != "index.txt" }
            .map { file -> file.relativeTo(sourceRoot).invariantSeparatorsPath }
            .sorted()
            .toList()

        if (indexedAssets.isEmpty()) {
            throw GradleException("No preview assets found under $sourceRoot")
        }

        val output = outputFile.get().asFile
        output.parentFile.mkdirs()
        output.writeText(
            indexedAssets.joinToString(
                separator = System.lineSeparator(),
                postfix = System.lineSeparator()
            ),
            Charsets.UTF_8
        )
    }
}

val generateGboardVersionBindings = tasks.register<GenerateTargetBindingsTask>(
    "generateGboardVersionBindings"
) {
    val outputFile = generatedVersionBindingsDir.map { directory ->
        directory.file(
            "dev/jason/gboardpatches/patches/gboard/shared/generated/GboardVersionBindings.kt"
        )
    }
    val admissionOutputFile = generatedVersionBindingsDir.map { directory ->
        directory.file(
            "dev/jason/gboardpatches/patches/gboard/shared/generated/GboardTargetAdmission.kt"
        )
    }

    dependsOn(bindingCompilerSourceSet.classesTaskName)
    profileFile.set(versionBindingsProfile)
    productCatalogFile.set(gboardProductCatalog)
    if (portBundleOverride.isPresent) {
        portBundleFile.set(layout.file(portBundleOverride.map { path -> file(path) }))
    }
    compilerClasspath.from(bindingCompilerSourceSet.runtimeClasspath)
    bindingsOutputFile.set(outputFile)
    this.admissionOutputFile.set(admissionOutputFile)
}


// Source extracted FtpStatus.properties during extension syncExtension into
// build/morphe/lan-ftp-res, which the Morphe plugin packaged as the
// lan-ftp-res patch resource. Candy payloads have no such step, so extract
// it here from a detached configuration (not bundled into the .mpp).
val gboardFtpServerConfiguration = configurations.create("gboardFtpServer") {
    isCanBeConsumed = false
}
dependencies {
    add("gboardFtpServer", libs.apache.ftpserver.core)
}
val extractGboardFtpStatus = tasks.register("extractGboardFtpStatus") {
    val outputFile = generatedLanFtpResourcesDir.map {
        it.file("lan-ftp-res/FtpStatus.properties")
    }
    inputs.files(gboardFtpServerConfiguration)
    outputs.file(outputFile)
    doLast {
        val ftpServerJar = gboardFtpServerConfiguration.files
            .singleOrNull { file ->
                file.name.startsWith("ftpserver-core-") && file.extension == "jar"
            } ?: throw GradleException(
                "Apache FTPServer core dependency was not resolved exactly once"
            )
        val messageOutput = outputFile.get().asFile
        messageOutput.parentFile.mkdirs()
        ZipFile(ftpServerJar).use { archive ->
            val entry = archive.getEntry("org/apache/ftpserver/message/FtpStatus.properties")
                ?: throw GradleException("Apache FTPServer status messages are missing")
            archive.getInputStream(entry).use { input ->
                messageOutput.outputStream().use(input::copyTo)
            }
        }
    }
}

tasks {
    val verifyGboardCapabilityWiring = register<JavaExec>("verifyGboardCapabilityWiring") {
        description = "Fails packaging when admitted Gboard contributions are not wired."
        dependsOn("compileKotlin")
        classpath = sourceSets.main.get().runtimeClasspath
        mainClass.set(
            "dev.jason.gboardpatches.patches.gboard.registry.GboardCapabilityWiringVerifier"
        )
        args(gboardProductCatalog.asFile.absolutePath)
    }

    named<Jar>("jar") {
        dependsOn(verifyGboardCapabilityWiring)
    }

    named<Test>("test") {
        val builtMpp = named<Jar>("jar").flatMap { task -> task.archiveFile }
        dependsOn(named<Jar>("jar"))
        inputs.file(builtMpp)
        inputs.dir(compiledPatchClasses)
            .withPathSensitivity(PathSensitivity.RELATIVE)
        doFirst {
            systemProperty("gboard.test.mpp", builtMpp.get().asFile.absolutePath)
            systemProperty(
                "gboard.compiledPatchClasses",
                compiledPatchClasses.get().asFile
                    .relativeTo(projectDir)
                    .invariantSeparatorsPath,
            )
        }
    }

    named("compileKotlin") {
        dependsOn(generatePatchBuildInfo, generateGboardVersionBindings)
    }

    named("processResources") {
        dependsOn(generatePreviewAssetsIndex, extractGboardFtpStatus)
    }

    matching { it.name == "sourcesJar" }.configureEach {
        dependsOn(
            generatePatchBuildInfo,
            generateGboardVersionBindings,
            generatePreviewAssetsIndex
        )
    }
}
