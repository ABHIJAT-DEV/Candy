// Muzo extension library: download reliability watcher, public
// Music/Muzo export and artist download.

extra["extensionCheckstyleSources"] = files()
extra["payloadClassesTask"] = "compileReleaseJavaWithJavac"

val catalog = rootProject.extensions.getByType<VersionCatalogsExtension>().named("libs")

dependencies {
    add("compileOnly", catalog.findLibrary("morphe-extensions-library").get())
    add("compileOnly", catalog.findLibrary("androidx-annotation").get())
    // MuzoContinuation extends ContinuationImpl so the extension can
    // call Muzo's suspend functions; the app provides the runtime.
    add("compileOnly", catalog.findLibrary("kotlin-stdlib").get())
}
