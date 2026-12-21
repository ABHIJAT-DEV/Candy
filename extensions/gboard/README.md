# Gboard patches (copied, not yet released)

Copied 2026-12-21 from https://github.com/jasonwu1994/Gboard-patches
(commit b699763, GPL-3.0, see LICENSE-GPL-3.0.txt and
NOTICE-gboard-patches.txt) into Candy for later modification.
No release has been made with these patches yet.

Layout in Candy:
- Patch code: `patches/src/main/kotlin/dev/jason/gboardpatches/`
  (original package kept), resources under
  `patches/src/main/resources/{gboard,custom-theme-assets,web-clipboard-assets,web-clipboard-res}/`,
  binding compiler + patch metadata source sets, tests under
  `patches/src/test/`.
- Extension: this directory is source `extensions/extension` (the
  calculator payload and the web clipboard, OCR, snippets/scripts,
  custom theme, second toolbar, and other slimmed features were removed
  2026-12-21). Payload group: `gboard/` ->
  `extensions/hxreborn/gboard-gboard.mpe`.
- Build logic adapted in `library.gradle.kts` and
  `patches/build.gradle.kts` (see comments there).

Not copied: upstream `.github/`, README/CHANGELOG, screenshot assets,
`release-assets/` custom-theme preview zip, `tools/` preview release
script, generated `patches-list.json`/`patches-bundle.json`, Gradle
wrapper. Build not yet verified in Candy CI.

AI Writing Tools + Rambler (2026-12-21): ported from
https://github.com/Akshayykadam/PixelBoard (Akshay Kadam, GPL-3.0),
`pixelboard-patches/` writingtools + rambler patch/extension code,
renamed to the `dev.jason.gboardpatches` packages above. PixelBoard
file headers are kept where present.
