// Instagram extension library, ported from ABHIJAT-DEV/piko.
// Sources: the piko instagram extension plus its compile-time stub classes.

extra["extensionCheckstyleSources"] = files()

// Treat the plain compile output as the payload class pool. Listing this
// task explicitly disables the unlisted-class check, so classes that are
// compiled but not shipped (the Instagram stub classes) need no unused.list.
extra["payloadClassesTask"] = "compileReleaseJavaWithJavac"

val catalog = rootProject.extensions.getByType<VersionCatalogsExtension>().named("libs")

dependencies {
    add("compileOnly", project(":extensions:shared"))
    add("compileOnly", catalog.findLibrary("morphe-extensions-library").get())
    add("compileOnly", catalog.findLibrary("androidx-annotation").get())
    add("compileOnly", catalog.findLibrary("appcompat").get())
    add("compileOnly", catalog.findLibrary("fragment").get())
    add("compileOnly", files("../shared/libs/media3-isolated.jar"))
}
