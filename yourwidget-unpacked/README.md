# Create My Widget (com.google.android.apps.yourwidget) — unpacked reference

Version 1.78.1032634424.8-release (versionCode 286046), minSdk/targetSdk 37, arm64.
Decompiled with jadx from the APKM base.apk. Most code is obfuscated into
`defpackage`; only the app package (app/) and the key gate classes
(key-classes/) are included here, plus the decoded AndroidManifest.xml and
the current Morphe patch source (YourWidgetPatches.kt, Candy bundle).

## Goal
Run on a non-Pixel Android 16 phone (vivo) via Morphe patches in this repo:
Android 16 support, Device spoofing (Pixel 10 Pro XL), Standalone app,
microG support (MicroG RE, app.revanced.android.gms, already installed and
signed in).

## Gates found and status (2026-12-15)
1. minSdk 37 -> lowered to 36 in manifest. Installs.
2. uses-feature com.google.android.feature.GEMINI_INTELLIGENCE_EXPERIENCE
   required=true -> required=false. Runtime check
   GeminiFeatureCheckerImpl.isSupportedDevice() (key-classes/isv.java)
   patched to return true.
3. API 37 class View.CalledFromWrongThreadListener used by Primes
   AppLifecycleTracker (key-classes/ejm.java, jzb.java, jzd.java) crashed
   startup -> registration and field accesses neutralised, interface dropped.
4. Package visibility: gms/vending/gsf and the microG package added to
   manifest <queries>; otherwise SERVICE_MISSING.
5. Real Play Services refuses account tokens: GoogleCertificatesRslt not
   allowed, "Caller isn't signed with recognized keys", onNoAccountAvailable.
   -> microG route.
6. Bundled GMS client verifies Play Services signature, SERVICE_INVALID
   against microG (key-classes/htq.java) -> availability check patched to
   return success (Candy v1.14.4, awaiting device test).
7. Server: llmwidgets.googleapis.com, account eligibility/attestation unknown.

## Layout
- app/ — com.google.android.apps.ai.llmwidgets (Application, config activity)
- key-classes/ — obfuscated gate classes named above
- AndroidManifest.xml — decoded manifest
- YourWidgetPatches.kt — current patch source
