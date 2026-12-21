import com.android.build.api.dsl.ApplicationExtension
import com.android.build.api.dsl.LibraryExtension
import com.android.build.api.variant.AndroidComponentsExtension

abstract class GenerateWebAssets : DefaultTask() {

    @get:InputDirectory
    abstract val scripts: DirectoryProperty

    @get:Input
    abstract val packageName: Property<String>

    @get:OutputDirectory
    abstract val outputDirectory: DirectoryProperty

    @TaskAction
    fun generate() {
        val target = outputDirectory.get().asFile.resolve(packageName.get().replace('.', '/') + "/WebAssets.java")
        target.parentFile.mkdirs()

        val fields = scripts.get().asFile.listFiles { file -> file.extension == "js" }
            .orEmpty()
            .sortedBy { it.name }
            .joinToString("\n\n") { file ->
                val name = file.nameWithoutExtension.uppercase().replace('-', '_')
                val literal = file.readText()
                    .replace("\\", "\\\\")
                    .replace("\"", "\\\"")
                    .lines()
                    .joinToString("\n            + ") { "\"$it\\n\"" }
                "    public static final String $name =\n            $literal;"
            }

        target.writeText(
            """
            |package ${packageName.get()};
            |
            |public final class WebAssets {
            |
            |    private WebAssets() {}
            |
            |$fields
            |}
            |
            """.trimMargin(),
        )
    }
}

val catalog = libs

fun Project.payloadClassesTask() = extra.properties["payloadClassesTask"] as String? ?: "compileReleaseJavaWithJavac"

@Suppress("UNCHECKED_CAST")
fun Project.payloadClassesDirectory() = extra.properties["payloadClassesDir"] as Provider<Directory>?
    ?: provider { tasks.named(payloadClassesTask(), JavaCompile::class.java).get().destinationDirectory.get() }

val extensionProjects = subprojects.filter { it.path.startsWith(":extensions:") }
val extensionTestProjects = extensionProjects.filter { module ->
    listOf("src/test/java", "src/test/kotlin").any { module.file(it).isDirectory }
}

extensionProjects.filter { it.layout.projectDirectory.file("library.gradle.kts").asFile.isFile }.forEach { library ->
    library.apply(plugin = "com.android.library")
    library.extensions.configure<LibraryExtension> {
        namespace = "app.hxreborn.extension." + library.name.replace("-", "")
        compileSdk = 36
        defaultConfig.minSdk = 23
        compileOptions {
            sourceCompatibility = JavaVersion.VERSION_17
            targetCompatibility = JavaVersion.VERSION_17
        }
    }
    library.apply(from = library.layout.projectDirectory.file("library.gradle.kts"))
}

configure(extensionProjects) {
    val extensionProject = this

    tasks.withType<Test>().configureEach {
        systemProperty("user.timezone", "UTC")
        maxHeapSize = "2g"
        jvmArgs(
            "--add-opens=java.base/java.lang=ALL-UNNAMED",
            "--add-opens=java.base/java.util=ALL-UNNAMED",
            "--add-opens=java.base/java.io=ALL-UNNAMED",
            "--add-opens=java.base/java.net=ALL-UNNAMED",
            "--add-opens=java.base/java.security=ALL-UNNAMED",
            "--add-opens=java.base/java.text=ALL-UNNAMED",
            "--add-opens=java.base/jdk.internal.access=ALL-UNNAMED",
            "--add-opens=java.desktop/java.awt.font=ALL-UNNAMED",
        )
    }

    configurations.matching {
        it.name == "debugRuntimeClasspath" || it.name == "releaseRuntimeClasspath"
    }.configureEach {
        exclude(group = "org.jetbrains.kotlin")
        exclude(group = "org.jetbrains", module = "annotations")
    }

    for (androidPlugin in listOf("com.android.application", "com.android.library")) {
        pluginManager.withPlugin(androidPlugin) {
            dependencies {
                add("testImplementation", catalog.junit)
                add("testImplementation", catalog.robolectric)
                add("testImplementation", catalog.json)
            }

            if (androidPlugin == "com.android.library") {
                val libraryDirectory = layout.projectDirectory.asFile
                val lists = libraryDirectory.listFiles().orEmpty().map { it.resolve("classes.list") }.filter { it.isFile }
                if (lists.isNotEmpty()) {
                    val unusedList = libraryDirectory.resolve("unused.list")
                    val compiledClasses = payloadClassesDirectory()
                    val checksUnlistedClasses = !extra.has("payloadClassesTask")
                    tasks.register("verifyPayloadClasses") {
                        description = "Fails when a payload class list names a missing class or a class sits in no list or in two"
                        dependsOn(payloadClassesTask())
                        inputs.dir(compiledClasses).withPathSensitivity(PathSensitivity.RELATIVE)
                        inputs.files(lists)
                        inputs.files(unusedList)
                        doLast {
                            val directory = compiledClasses.get().asFile
                            val compiled = directory.walkTopDown().filter { it.extension == "class" }
                                .map { it.relativeTo(directory).invariantSeparatorsPath.removeSuffix(".class") }.toSet()
                            val owners = mutableMapOf<String, MutableList<String>>()
                            lists.forEach { list ->
                                list.readLines().filter { it.isNotBlank() }.forEach { owners.getOrPut(it) { mutableListOf() }.add(list.parentFile.name) }
                            }
                            // A list entry ending in /** or * is a wildcard covering
                            // every compiled class under that prefix (used by the
                            // Gboard extension, whose ~700 classes cannot be listed
                            // by hand); exact entries keep the checks below.
                            val wildcards = owners.keys.filter { it.endsWith("*") }
                            fun covered(name: String) = wildcards.any {
                                name.startsWith(it.removeSuffix("/**").removeSuffix("*"))
                            }
                            val missing = owners.keys.filter { !it.endsWith("*") && it !in compiled }
                            val twice = owners.filterKeys { !it.endsWith("*") }.filterValues { it.size > 1 }
                            val unused = if (unusedList.isFile) unusedList.readLines().filter { it.isNotBlank() }.toSet() else emptySet()
                            val unlisted = if (checksUnlistedClasses) {
                                compiled.filter { it !in owners.keys && it !in unused && !covered(it) }.toSet()
                            } else emptySet()
                            val unusedAndListed = unused.intersect(owners.keys)
                            val missingUnused = unused - compiled
                            check(missing.isEmpty() && twice.isEmpty() && unlisted.isEmpty() && unusedAndListed.isEmpty() && missingUnused.isEmpty()) {
                                "Payload class lists of ${project.path} disagree with the compiled classes: " +
                                    "listed but absent $missing, listed twice $twice, in no list $unlisted, " +
                                    "listed and unused $unusedAndListed, absent unused $missingUnused"
                            }
                        }
                    }
                }
            }

            val classList = layout.projectDirectory.file("classes.list").asFile
            if (androidPlugin == "com.android.application" && classList.isFile) {
                val library = checkNotNull(parent)
                val patterns = classList.readLines().filter { it.isNotBlank() }.map {
                    when {
                        it.endsWith("/**") -> "$it/*.class"
                        it.endsWith("*") -> "$it.class"
                        else -> "$it.class"
                    }
                }
                check(patterns.isNotEmpty()) { "No classes listed in $classList" }
                val classesDirectory = library.payloadClassesDirectory()
                val payloadClasses = tasks.register<Jar>("payloadClasses") {
                    archiveFileName.set("payload-classes.jar")
                    destinationDirectory.set(layout.buildDirectory.dir("payload"))
                    dependsOn("${library.path}:verifyPayloadClasses")
                    duplicatesStrategy = DuplicatesStrategy.EXCLUDE
                    from(classesDirectory) {
                        include(patterns)
                    }
                    // AGP compiles a library's R class into a separate R jar,
                    // not into the javac destination directory above, so
                    // extension code referencing R (Gboard settings text uses
                    // R.string/R.plurals as catalog keys) shipped with the
                    // reference but no definition and crashed on device with
                    // NoClassDefFoundError. Carry the generated R classes in
                    // the payload next to the listed classes.
                    from({
                        val intermediates = library.layout.buildDirectory
                            .dir("intermediates").get().asFile
                        if (intermediates.isDirectory) {
                            intermediates.walkTopDown()
                                .filter {
                                    it.isFile && it.name == "R.jar" &&
                                        it.path.contains("r_class_jar")
                                }
                                .map { zipTree(it) }
                                .toList()
                        } else {
                            emptyList()
                        }
                    }) {
                        include("**/R.class", "**/R\$*.class")
                    }
                    // A library R class carries no values: its fields are
                    // non-final with no initializer, so every R.string in
                    // the payload was 0 at runtime. The Gboard settings
                    // text catalog is keyed by resId, so all entries
                    // collapsed onto key 0 and every label rendered the
                    // last catalog string ("Apply"). Rewrite the R classes
                    // in the payload jar with distinct assigned ids, the
                    // way an application build would.
                    doLast {
                        val jarFile = archiveFile.get().asFile
                        val entries = linkedMapOf<String, ByteArray>()
                        java.util.zip.ZipFile(jarFile).use { zip ->
                            val enumeration = zip.entries()
                            while (enumeration.hasMoreElements()) {
                                val entry = enumeration.nextElement()
                                entries[entry.name] =
                                    zip.getInputStream(entry).readBytes()
                            }
                        }
                        val rEntryPattern = Regex(""".*/R(\$[^/]+)?\.class""")
                        val rEntries = entries.keys.filter {
                            rEntryPattern.matches(it)
                        }
                        if (rEntries.isNotEmpty()) {
                            fun staticIntFields(bytes: ByteArray): List<String> {
                                val input = java.io.DataInputStream(
                                    java.io.ByteArrayInputStream(bytes)
                                )
                                check(input.readInt() == 0xCAFEBABE.toInt())
                                input.readUnsignedShort()
                                input.readUnsignedShort()
                                val cpCount = input.readUnsignedShort()
                                val utf = mutableMapOf<Int, String>()
                                var index = 1
                                while (index < cpCount) {
                                    when (input.readUnsignedByte()) {
                                        1 -> utf[index] = input.readUTF()
                                        3, 4 -> input.skipBytes(4)
                                        5, 6 -> {
                                            input.skipBytes(8)
                                            index++
                                        }
                                        7, 8, 16, 19, 20 -> input.skipBytes(2)
                                        9, 10, 11, 12, 17, 18 -> input.skipBytes(4)
                                        15 -> input.skipBytes(3)
                                        else -> error("Unknown constant pool tag")
                                    }
                                    index++
                                }
                                input.skipBytes(6)
                                input.skipBytes(input.readUnsignedShort() * 2)
                                val fields = mutableListOf<String>()
                                repeat(input.readUnsignedShort()) {
                                    val access = input.readUnsignedShort()
                                    val name = utf[input.readUnsignedShort()]
                                    val descriptor = utf[input.readUnsignedShort()]
                                    if (access and 0x0008 != 0 && descriptor == "I" && name != null) {
                                        fields.add(name)
                                    }
                                    repeat(input.readUnsignedShort()) {
                                        input.skipBytes(2)
                                        input.skipBytes(input.readInt())
                                    }
                                }
                                return fields
                            }
                            // package path -> type name -> field names
                            val packages = sortedMapOf<String, MutableMap<String, List<String>>>()
                            for (entry in rEntries) {
                                val dir = entry.substringBeforeLast('/')
                                val fileName = entry.substringAfterLast('/')
                                val type = fileName.removeSuffix(".class")
                                    .substringAfter("R\$", "")
                                if (type.isNotEmpty()) {
                                    packages.getOrPut(dir) { sortedMapOf() }[type] =
                                        staticIntFields(entries.getValue(entry))
                                } else {
                                    packages.getOrPut(dir) { sortedMapOf() }
                                }
                            }
                            val workDir = layout.buildDirectory
                                .dir("payload-r").get().asFile
                            val srcDir = workDir.resolve("src")
                            val outDir = workDir.resolve("classes")
                            workDir.deleteRecursively()
                            srcDir.mkdirs()
                            outDir.mkdirs()
                            val sources = mutableListOf<java.io.File>()
                            for ((dir, types) in packages) {
                                val source = srcDir.resolve("$dir/R.java")
                                source.parentFile.mkdirs()
                                val text = StringBuilder()
                                text.appendLine("package ${dir.replace('/', '.')};")
                                text.appendLine("public final class R {")
                                text.appendLine("    private R() { }")
                                types.entries.forEachIndexed { typeIndex, (type, fields) ->
                                    check(fields.size < 0x10000)
                                    text.appendLine("    public static final class $type {")
                                    text.appendLine("        private $type() { }")
                                    fields.forEachIndexed { fieldIndex, field ->
                                        val id = 0x7f010000 +
                                            typeIndex * 0x10000 + fieldIndex + 1
                                        text.appendLine(
                                            "        public static final int $field = $id;"
                                        )
                                    }
                                    text.appendLine("    }")
                                }
                                text.appendLine("}")
                                source.writeText(text.toString())
                                sources.add(source)
                            }
                            val compiler = javax.tools.ToolProvider
                                .getSystemJavaCompiler()
                                ?: error("No system Java compiler available")
                            val result = compiler.run(
                                null, null, null,
                                "-d", outDir.absolutePath,
                                *sources.map { it.absolutePath }.toTypedArray()
                            )
                            check(result == 0) { "Compiling payload R classes failed" }
                            rEntries.forEach { entries.remove(it) }
                            outDir.walkTopDown()
                                .filter { it.isFile && it.extension == "class" }
                                .forEach { file ->
                                    val name = file.relativeTo(outDir)
                                        .invariantSeparatorsPath
                                    entries[name] = file.readBytes()
                                }
                            val rewritten = workDir.resolve("payload-classes.jar")
                            java.util.zip.ZipOutputStream(
                                java.io.FileOutputStream(rewritten)
                            ).use { zip ->
                                for ((name, bytes) in entries) {
                                    zip.putNextEntry(java.util.zip.ZipEntry(name))
                                    zip.write(bytes)
                                    zip.closeEntry()
                                }
                            }
                            rewritten.copyTo(jarFile, overwrite = true)
                        }
                    }
                }
                dependencies {
                    add("implementation", files(payloadClasses.flatMap { it.archiveFile }))
                    add("compileOnly", project(library.path))
                }
            }

            if (androidPlugin == "com.android.application") {
                extensions.configure<ApplicationExtension> {
                    testOptions.unitTests.isIncludeAndroidResources = true
                    sourceSets.getByName("main").manifest.srcFile(rootProject.file("config/extension/AndroidManifest.xml"))
                }
            } else {
                extensions.configure<LibraryExtension> {
                    testOptions.unitTests.isIncludeAndroidResources = true
                }
            }

            if (layout.projectDirectory.dir("src/main/js").asFile.isDirectory) {
                (extensions.getByName("androidComponents") as AndroidComponentsExtension<*, *, *>).onVariants { variant ->
                    val generate = tasks.register<GenerateWebAssets>("generate${variant.name.replaceFirstChar { it.uppercase() }}WebAssets") {
                        scripts.set(layout.projectDirectory.dir("src/main/js"))
                        packageName.set(
                            providers.provider {
                                extensionProject.extra.properties["webAssetsPackage"] as String?
                                    ?: "app.hxreborn.extension.${extensionProject.name.replace("-", "")}"
                            },
                        )
                        outputDirectory.set(layout.buildDirectory.dir("generated/webAssets/${variant.name}"))
                    }
                    variant.sources.java?.addGeneratedSourceDirectory(generate, GenerateWebAssets::outputDirectory)
                }
            }
        }
    }

    val checkstyleSources = extra.properties["extensionCheckstyleSources"] as? FileCollection ?: files("src/main/java")
    if (layout.projectDirectory.dir("src/main/java").asFile.isDirectory && !checkstyleSources.isEmpty) {
        apply(plugin = "checkstyle")
        dependencies {
            add("checkstyle", catalog.spring.javaformat.checkstyle)
        }
        val checkstyle = tasks.register<Checkstyle>("checkstyle") {
            source(checkstyleSources)
            classpath = files()
        }
        tasks.matching { it.name == "check" }.configureEach {
            dependsOn(checkstyle)
        }
    }
}

tasks.register("testExtensions") {
    description = "Runs the unit tests of every extension module"
    dependsOn(
        extensionTestProjects.map { module ->
            module.tasks.matching { it.name.startsWith("test") && it.name.endsWith("UnitTest") }
        },
    )
}

tasks.register("checkExtensions") {
    description = "Runs Checkstyle, lint and the MovieBox API level check of every extension module"
    dependsOn(
        extensionProjects.map { module ->
            module.tasks.matching {
                it.name == "checkstyle" ||
                    it.name == "verifyPayloadClasses" ||
                    it.name == "checkMovieBoxApiLevel" ||
                    (it.name == "lintRelease" && module.file("src/main/java").isDirectory)
            }
        },
    )
}
