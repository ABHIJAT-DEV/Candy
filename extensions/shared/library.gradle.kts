// Shared extension library, ported from ABHIJAT-DEV/piko
// (extensions/shared/library there). Its classes ship in the shared payload
// together with the Morphe extensions library and the relocated media3 jar,
// which the payload adds as its own dependencies (see the payload group).

extra["extensionCheckstyleSources"] = files()

// Treat the plain compile output as the payload class pool.
extra["payloadClassesTask"] = "compileReleaseJavaWithJavac"

val catalog = rootProject.extensions.getByType<VersionCatalogsExtension>().named("libs")

dependencies {
    add("compileOnly", catalog.findLibrary("morphe-extensions-library").get())
    add("compileOnly", catalog.findLibrary("androidx-annotation").get())
    add("compileOnly", catalog.findLibrary("appcompat").get())
    add("compileOnly", catalog.findLibrary("fragment").get())
    // Media3 (muxer/common/container) and Guava, relocated to
    // app.morphe.extension.crimera.internal, exactly as piko's shadow build
    // produced them. Prebuilt because this repository has no shadow setup;
    // the class set is identical to piko's shipped shared extension.
    add("compileOnly", files("libs/media3-isolated.jar"))
}
