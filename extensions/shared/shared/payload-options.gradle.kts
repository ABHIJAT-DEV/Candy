// The shared payload also carries the classes the shared library was
// compiled against: the Morphe extensions library (Utils, settings, ...)
// and the relocated media3/Guava jar. Both are dexed into the payload
// next to the classes named in classes.list.
val catalog = rootProject.extensions.getByType<VersionCatalogsExtension>().named("libs")

dependencies {
    add("implementation", files("../libs/media3-isolated.jar"))
    add("implementation", catalog.findLibrary("morphe-extensions-library").get())
}
