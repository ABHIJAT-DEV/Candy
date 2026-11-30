// Small extension library shared by all apps, ported from ABHIJAT-DEV/piko
// (extensions/all/change-version-code there). Currently a single class:
// the Disable Play Store updates extension class.

extra["extensionCheckstyleSources"] = files()

// Treat the plain compile output as the payload class pool.
extra["payloadClassesTask"] = "compileReleaseJavaWithJavac"

val catalog = rootProject.extensions.getByType<VersionCatalogsExtension>().named("libs")

dependencies {
    add("compileOnly", catalog.findLibrary("androidx-annotation").get())
}
