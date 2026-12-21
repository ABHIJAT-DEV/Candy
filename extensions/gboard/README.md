# Gboard patches (copied, not yet released)

Copied 2026-12-21 from https://github.com/Akshayykadam/PixelBoard
(Akshay Kadam, `pixelboard-patches/`, GPL-3.0, see
LICENSE-GPL-3.0.txt) into Candy for later modification. PixelBoard's
Gboard work builds on https://github.com/jasonwu1994/Gboard-patches by
Jason Wu and contributors (GPL-3.0); the upstream NOTICE is kept as
NOTICE-gboard-patches.txt. No release has been made with these patches
yet.

Layout in Candy:
- Patch code: `patches/src/main/kotlin/com/akshaykadam/pixelboard/`
  (original package kept), resources under
  `patches/src/main/resources/{gboard,icons}/`, binding compiler under
  `patches/src/bindingCompiler/`, tests under `patches/src/test/`.
- Extension: this directory is source `extensions/extension`, including
  AI Writing Tools and Rambler. Settings text is the single multi-locale
  authority `src/main/settings-text/gboard_settings_text.xml`, expanded
  by the `generateSettingsText` task in `library.gradle.kts`. Payload
  group: `gboard/` -> `extensions/hxreborn/gboard-gboard.mpe`.
- Build logic adapted in `library.gradle.kts` and
  `patches/build.gradle.kts` (see comments there).

Not copied: upstream `.github/`, README/CHANGELOG, screenshot assets,
generated `patches-list.json`/`patches-bundle.json`, Gradle wrapper.
Build not yet verified in Candy CI.
