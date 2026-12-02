/*
 * Copyright (C) 2026 hxreborn
 * SPDX-License-Identifier: GPL-3.0-only
 */
package app.morphe.patches.gemini.misc.clonedgoogleapp

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.string

// The AgsaConfig package name: the field of bzf (shellapp/config/AgsaConfig)
// initialised with the literal "com.google.android.googlequicksearchbox" in
// <init>. Every handoff intent (setPackage), every shared-content
// grantUriPermission and the error screen's store link take the target
// package from this value, so this one literal retargets all three entry
// points (BardEntryPointActivity, RobinWidgetEntryPointActivity,
// VisualInterpreterShortcutActivity) at once. Verified against the target
// build: the literal occurs in exactly one instruction of Lbzf;.
internal object AgsaConfigPackageNameFingerprint : Fingerprint(
    definingClass = "Lbzf;",
    filters = listOf(string("com.google.android.googlequicksearchbox")),
)

// The AGSA presence probe in bzh.b(): getPackageInfo on the literal
// "com.google.android.googlequicksearchbox" decides whether the shell
// builds an AgsaConfig at all. Verified against the target build: the
// literal occurs in exactly one instruction of Lbzh;.
internal object AgsaProbePackageNameFingerprint : Fingerprint(
    definingClass = "Lbzh;",
    filters = listOf(string("com.google.android.googlequicksearchbox")),
)

// The Google Go fallback probe in bzh.b(): if the AGSA probe fails, the
// shell probes "com.google.android.apps.searchlite" and hands off to the
// stock Google Go app instead. Retargeting this literal to the cloned
// Google app package makes the fallback inert (it re-probes the clone and
// the shell falls through to its "no Google app" error), so the clone
// never opens a stock app.
internal object GoogleGoProbePackageNameFingerprint : Fingerprint(
    definingClass = "Lbzh;",
    filters = listOf(string("com.google.android.apps.searchlite")),
)
