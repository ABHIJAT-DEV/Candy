// Muzo extension library: download reliability watcher and public
// Music/Muzo export.

extra["extensionCheckstyleSources"] = files()
extra["payloadClassesTask"] = "compileReleaseJavaWithJavac"

val catalog = rootProject.extensions.getByType<VersionCatalogsExtension>().named("libs")

dependencies {
    add("compileOnly", catalog.findLibrary("morphe-extensions-library").get())
    add("compileOnly", catalog.findLibrary("androidx-annotation").get())
}
