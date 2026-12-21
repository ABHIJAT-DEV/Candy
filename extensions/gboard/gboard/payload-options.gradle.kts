// Gboard payload also carries the extension's runtime dependencies
// (Apache FTPServer/MINA for the LAN FTP server, HiddenApiBypass),
// dexed next to the classes named in classes.list, as the source
// extension build bundled them into gboard-patches.rve.
val catalog = rootProject.extensions.getByType<VersionCatalogsExtension>().named("libs")

dependencies {
    add("implementation", catalog.findLibrary("apache-ftpserver-core").get())
    add("implementation", catalog.findLibrary("apache-mina-core").get())
    add("implementation", catalog.findLibrary("hidden-api-bypass").get())
}
