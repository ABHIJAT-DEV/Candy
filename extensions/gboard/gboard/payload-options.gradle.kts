// Gboard payload also carries the extension's runtime dependencies
// (HiddenApiBypass),
// dexed next to the classes named in classes.list, as the source
// extension build bundled them into gboard-patches.rve.
val catalog = rootProject.extensions.getByType<VersionCatalogsExtension>().named("libs")

dependencies {
    add("implementation", catalog.findLibrary("hidden-api-bypass").get())
}
