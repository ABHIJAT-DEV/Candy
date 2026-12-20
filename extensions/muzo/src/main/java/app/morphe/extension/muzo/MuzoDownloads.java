/*
 * Copyright (C) 2026 piko <https://github.com/crimera/piko>
 *
 * See the included NOTICE file for GPLv3 §7(b) terms that apply to this code.
 */

package app.morphe.extension.muzo;

import android.app.AlarmManager;
import android.app.Notification;
import android.app.PendingIntent;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ServiceInfo;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import android.os.Build;
import android.os.PowerManager;
import android.provider.MediaStore;
import android.util.Log;

import java.io.File;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Download reliability + public-folder export for Muzo 9.0.0.
 *
 * Stock behaviour being fixed: DownloadService is a plain background
 * service (no startForeground, START_NOT_STICKY, no wakelock), so Android
 * or the OEM battery manager kills it a few minutes after the app leaves
 * the foreground and the queue stops midway. Songs that fail (the source
 * starts answering 403/429 after ~10 songs of unthrottled parallel chunk
 * requests) are marked Failed and never retried, and a hung song blocks
 * the serial queue forever because there is no watchdog.
 *
 * This extension is hooked at the top of DownloadService.onStartCommand.
 * Depending on which patches are applied it:
 *  - promotes the service to a dataSync foreground service and holds a
 *    partial wakelock while the queue is non-empty,
 *  - watches carmen.db: re-queues Failed songs with backoff (max 3
 *    attempts), restarts the service if it died with songs still queued,
 *    and restarts it if the downloading song makes no byte progress for
 *    three minutes,
 *  - copies every completed download into the public Music/Muzo folder
 *    via MediaStore so other music apps can play it. Muzo's own copy in
 *    its private downloads folder is left untouched.
 */
public final class MuzoDownloads {

    private static final String TAG = "MuzoDownloads";
    private static final String CHANNEL_ID = "muzo_downloads_patch";
    private static final int NOTIFICATION_ID = 4211;
    private static final String DB_NAME = "carmen.db";
    private static final String DOWNLOAD_SERVICE = "com.shashwat.muzo.downloads.DownloadService";
    private static final String PREFS = "muzo_downloads_patch";

    // download_state values in the songs table.
    private static final int STATE_QUEUED = 1;
    private static final int STATE_DOWNLOADING = 2;
    private static final int STATE_COMPLETED = 3;
    private static final int STATE_FAILED = 4;
    // Paused by the Download Center. Stock states are 0-4 and the
    // queue loop only picks up STATE_QUEUED, so a paused song is
    // never started until resume puts it back to queued.
    public static final int STATE_PAUSED = 5;
    // Waiting for FLAC: lossless resolve refused and lossy fallback is
    // forbidden for downloads, so the song parks here until its next
    // lossless retry instead of completing as .ogg/.webm.
    public static final int STATE_WAITING_FLAC = 6;
    private static final long[] FLAC_RETRY_BACKOFF_MS = {
            60_000L, 120_000L, 300_000L, 600_000L, 900_000L, 1_800_000L};
    private static final int MAX_FLAC_RETRY_CYCLES = 24;

    private static final int MAX_RETRIES = 3;
    private static final long[] RETRY_BACKOFF_MS = {30_000L, 60_000L, 120_000L};
    private static final long STUCK_MS = 180_000L;
    private static final int MAX_STUCK_RESTARTS = 3;
    private static final long POLL_MS = 5_000L;
    // Bulk-download pacing. FLAC transfers normally take far longer
    // than this, so the gap only bites when resolves would otherwise
    // fire back-to-back (cached/small songs, waiting-FLAC retries),
    // which is what makes the lossless source start refusing.
    private static final long MIN_RESOLVE_GAP_MS = 4_000L;
    // After a refusal, give the source a breather before the next
    // song's resolve instead of hammering it song after song.
    private static final long REFUSAL_COOLDOWN_MS = 10_000L;
    private static final int WAITING_ALARM_REQUEST_CODE = 4212;

    private static volatile boolean fixEnabled;
    private static volatile boolean exportEnabled;
    private static volatile boolean losslessEnabled;
    private static volatile boolean centerEnabled;

    // Active-download bookkeeping. This is NEVER used on its own to
    // decide that a resolve belongs to a download: the old code did
    // that with a 10-minute timestamp window and poisoned playback
    // (playing a song that had just failed to download lossless
    // threw "Waiting for FLAC", and playing any other song while a
    // download mark was fresh stalled in the retry loop). The only
    // authority for "this resolve is a download" is
    // isDownloadResolveOnStack(); these fields only name the song
    // for waiting-FLAC marking, pacing and logging, and are cleared
    // when the song leaves the downloading state.
    private static volatile String activeDownloadSongId;
    private static volatile boolean downloadResolveInProgress;
    private static volatile long downloadResolveStartedAt;
    private static volatile long lastDownloadResolveStartedAt;
    private static volatile long lastLosslessRefusalAt;
    private static volatile long lastAlarmDueAt;
    private static Method losslessResolveMethod;
    // Sniffed container per completed file, so the export scan does
    // not re-read 64 KB of every lossy song on every watcher cycle.
    private static final Map<String, String> sniffCache =
            new ConcurrentHashMap<>();
    private static volatile boolean watcherRunning;
    private static WeakReference<Service> serviceRef = new WeakReference<>(null);
    private static PowerManager.WakeLock wakeLock;

    private MuzoDownloads() {
    }

    /** Hooked at the top of DownloadService.onStartCommand (fix patch). */
    public static void onServiceStartFix(Service service) {
        fixEnabled = true;
        persistFlags(service);
        onServiceStart(service);
    }

    /** Hooked at the top of DownloadService.onStartCommand (export patch). */
    public static void onServiceStartExport(Service service) {
        exportEnabled = true;
        persistFlags(service);
        onServiceStart(service);
    }

    /** Hooked at the top of DownloadService.onStartCommand (center patch). */
    public static void onServiceStartCenter(Service service) {
        centerEnabled = true;
        persistFlags(service);
        onServiceStart(service);
    }

    /** Hooked at the top of DownloadService.onStartCommand (lossless patch). */
    public static void onServiceStartLossless(Service service) {
        losslessEnabled = true;
        persistFlags(service);
        onServiceStart(service);
    }

    // App-open entry points, for a CarmenApp.onCreate hook in each
    // patch (not wired in v1.21.0; see report). Stock app-open only
    // kicks DownloadService when songs are queued/downloading, so a
    // queue consisting solely of waiting-for-FLAC songs never wakes
    // the watcher after a process kill. These unstrand it.
    public static void onAppStartFix(Context context) {
        fixEnabled = true;
        persistFlags(context);
        ensureWatcher(context);
    }

    public static void onAppStartExport(Context context) {
        exportEnabled = true;
        persistFlags(context);
        ensureWatcher(context);
    }

    public static void onAppStartCenter(Context context) {
        centerEnabled = true;
        persistFlags(context);
        ensureWatcher(context);
    }

    public static void onAppStartLossless(Context context) {
        losslessEnabled = true;
        persistFlags(context);
        ensureWatcher(context);
    }

    /**
     * Called when the Download Center opens. After a process kill
     * the static patch flags are all false and no service hook has
     * fired, so restore them from prefs and make sure the watcher
     * is running: opening the Center must revive waiting-for-FLAC
     * retries, not just display them as "retrying now" forever.
     */
    public static void onDownloadCenterOpened(Context context) {
        centerEnabled = true;
        restoreFlags(context);
        ensureWatcher(context);
    }

    // The patch flags are process statics set by service hooks.
    // Persist them so a later process that enters through the
    // Download Center launcher icon (no service hook yet) still
    // knows which patches this install carries. A flag only ever
    // turns on here; removing a patch in a later build leaves a
    // stale flag until app data is cleared (see report).
    private static void persistFlags(Context context) {
        try {
            SharedPreferences.Editor editor = context
                    .getSharedPreferences(PREFS, Context.MODE_PRIVATE)
                    .edit();
            if (fixEnabled) editor.putBoolean("patch_fix", true);
            if (exportEnabled) editor.putBoolean("patch_export", true);
            if (losslessEnabled) {
                editor.putBoolean("patch_lossless", true);
            }
            if (centerEnabled) editor.putBoolean("patch_center", true);
            editor.apply();
        } catch (Throwable ignored) {
        }
    }

    private static void restoreFlags(Context context) {
        try {
            SharedPreferences prefs = context.getSharedPreferences(
                    PREFS, Context.MODE_PRIVATE);
            if (prefs.getBoolean("patch_fix", false)) fixEnabled = true;
            if (prefs.getBoolean("patch_export", false)) {
                exportEnabled = true;
            }
            if (prefs.getBoolean("patch_lossless", false)) {
                losslessEnabled = true;
            }
            if (prefs.getBoolean("patch_center", false)) {
                centerEnabled = true;
            }
        } catch (Throwable ignored) {
        }
    }

    /** Start the watcher if it is not already running. */
    public static void ensureWatcher(Context context) {
        if (context == null) return;
        restoreFlags(context);
        synchronized (MuzoDownloads.class) {
            if (watcherRunning) return;
            watcherRunning = true;
        }
        Context app = context.getApplicationContext();
        Thread thread = new Thread(
                () -> watchLoop(app), "muzo-downloads-watcher");
        thread.setDaemon(true);
        thread.start();
        Log.i(TAG, "Watcher started from "
                + context.getClass().getSimpleName());
    }

    /**
     * Hooked at the top of DownloadService.g(Song, ContinuationImpl),
     * the per-song download coroutine. The initial entry carries the
     * song; coroutine resume re-entries pass null. This only records
     * which song is downloading (for waiting-FLAC marking, pacing
     * and logs) — it does not gate any resolve behaviour, because a
     * time-window mark cannot tell a download resolve from the user
     * pressing play on the same song. That decision is made from
     * the call stack in isDownloadResolveOnStack().
     */
    public static void onDownloadSongStart(Object song) {
        if (song == null) return;
        String id = null;
        String title = null;
        try {
            Object value = song.getClass().getMethod("getId").invoke(song);
            if (value instanceof String) id = (String) value;
            Object name = song.getClass().getMethod("getTitle").invoke(song);
            if (name instanceof String) title = (String) name;
        } catch (Throwable ignored) {
        }
        if (id == null) return;
        activeDownloadSongId = id;
        downloadResolveInProgress = false;
        Log.i(TAG, "Download started: " + id
                + (title != null ? " (" + title + ")" : ""));
    }

    /** Clear the active-download record once a song leaves state 2. */
    private static void clearActiveDownload(String id, String outcome) {
        if (id != null && id.equals(activeDownloadSongId)) {
            activeDownloadSongId = null;
            downloadResolveInProgress = false;
            Log.i(TAG, "Download outcome: " + id + " -> " + outcome);
        }
    }

    /**
     * True only when this resolve is executing inside
     * DownloadService.g, the per-song download coroutine.
     *
     * Why the stack is exact here (verified in the 9.0.0 decompile):
     * both playback and downloads resolve through
     * ln6.q0 -> withContext(Dispatchers.IO) { xm6 } -> runBlocking
     * { u64 } -> a74.a/a74.b, so thread name and the xm6/u64 frames
     * are identical for both, and runBlocking severs the
     * continuation chain. But DownloadService's scope already runs
     * on Dispatchers.IO, and withContext with the same dispatcher
     * executes undispatched on the same thread, so the
     * DownloadService.g frame is physically on the stack below
     * ln6.q0 for a download resolve. Playback callers (yn5, h20,
     * ic0) never have that frame: dispatched, their stack bottoms
     * out in coroutine machinery; undispatched, it shows their own
     * lambda instead. No timestamp window, no song-id match, so
     * playing the very song that is downloading (or just failed)
     * is untouched.
     */
    private static boolean isDownloadResolveOnStack() {
        for (StackTraceElement frame
                : Thread.currentThread().getStackTrace()) {
            if (DOWNLOAD_SERVICE.equals(frame.getClassName())
                    && "g".equals(frame.getMethodName())) {
                return true;
            }
        }
        return false;
    }

    /**
     * Pace download resolves: enforce a minimum gap since the last
     * download resolve started, plus a cooldown after a refusal.
     * Only ever called on a stack-confirmed download resolve, so
     * playback never sleeps here.
     */
    private static void paceDownloadResolve(String id) {
        long now = System.currentTimeMillis();
        long earliest = Math.max(
                lastDownloadResolveStartedAt + MIN_RESOLVE_GAP_MS,
                lastLosslessRefusalAt + REFUSAL_COOLDOWN_MS);
        long waitMs = earliest - now;
        if (waitMs > 0) {
            Log.i(TAG, "Pacing download resolve for " + id
                    + ", waiting " + waitMs + "ms");
            try {
                Thread.sleep(waitMs);
            } catch (InterruptedException ignored) {
                Thread.currentThread().interrupt();
            }
        }
        lastDownloadResolveStartedAt = System.currentTimeMillis();
    }

    /**
     * Replacement for a74.a(id, lossless, set) in u64.invokeSuspend,
     * the single lossless resolve site. Stock code makes one attempt
     * and races the lossy sources on any failure (HTTP error, no
     * candidates, all mirrors failing their probe), so a transient
     * refusal during a bulk album download permanently saves that
     * song as lossy .ogg with no retry.
     *
     * Only a stack-confirmed download resolve is paced and retried;
     * every other resolve (playback, quality probe, deep link) makes
     * the stock single attempt immediately, whatever song it is and
     * whatever downloads are doing. Inline retries are deliberately
     * short (3s/8s): the old 5/15/30s loop head-of-line blocked the
     * whole album queue for up to ~150s per no-FLAC song. Longer
     * recovery belongs to the waiting-for-FLAC cycle, which retries
     * after the queue drains.
     */
    public static Object resolveLosslessWithRetry(String id, boolean lossless, Set<?> set) {
        // These hooks only exist under the lossless patch, which
        // forces downloads to request lossless; a download resolve
        // is therefore always treated as lossless here, so a stray
        // false can never save the Saavn m4a stream as a download.
        if (!isDownloadResolveOnStack()) {
            return invokeLosslessResolve(id, lossless, set);
        }
        Log.i(TAG, "Download lossless resolve: " + id
                + (id != null && !id.equals(activeDownloadSongId)
                        ? " (counterpart of " + activeDownloadSongId + ")"
                        : ""));
        downloadResolveInProgress = true;
        downloadResolveStartedAt = System.currentTimeMillis();
        long[] backoffMs = {3_000L, 8_000L};
        long deadline = System.currentTimeMillis() + 60_000L;
        try {
            paceDownloadResolve(id);
            for (int attempt = 0; ; attempt++) {
                Object result = null;
                try {
                    result = invokeLosslessResolve(id, true, set);
                } catch (Throwable t) {
                    Log.w(TAG, "Lossless resolve attempt " + (attempt + 1)
                            + " failed for " + id, t);
                }
                if (result != null) {
                    Log.i(TAG, "Download lossless resolve OK: " + id
                            + " (attempt " + (attempt + 1) + ")");
                    clearWaitingFlac(id);
                    if (activeDownloadSongId != null) {
                        clearWaitingFlac(activeDownloadSongId);
                    }
                    return result;
                }
                lastLosslessRefusalAt = System.currentTimeMillis();
                if (attempt >= backoffMs.length
                        || System.currentTimeMillis() + backoffMs[attempt]
                                > deadline) {
                    Log.w(TAG, "No lossless stream for " + id + " after "
                            + (attempt + 1) + " attempts; lossy fallback "
                            + "is blocked, song will wait for FLAC");
                    return null;
                }
                Log.i(TAG, "Lossless resolve refused for " + id
                        + ", retrying in " + (backoffMs[attempt] / 1000)
                        + "s");
                try {
                    Thread.sleep(backoffMs[attempt]);
                } catch (InterruptedException ignored) {
                    Thread.currentThread().interrupt();
                    return null;
                }
            }
        } finally {
            downloadResolveInProgress = false;
        }
    }

    private static Object invokeLosslessResolve(String id, boolean lossless, Set<?> set) {
        try {
            Method method = losslessResolveMethod;
            if (method == null) {
                method = Class.forName("a74").getMethod(
                        "a", String.class, boolean.class, Set.class);
                method.setAccessible(true);
                losslessResolveMethod = method;
            }
            return method.invoke(null, id, lossless, set);
        } catch (java.lang.reflect.InvocationTargetException e) {
            Throwable cause = e.getCause();
            if (cause instanceof RuntimeException) throw (RuntimeException) cause;
            throw new RuntimeException(cause);
        } catch (Throwable t) {
            throw new RuntimeException(t);
        }
    }


    /**
     * Replacement for a74.b(...) in u64.invokeSuspend, the lossy race
     * Muzo falls into when no FLAC was found. Hard rule for downloads:
     * never save lossy. If this resolve is executing inside
     * DownloadService.g, mark the song waiting-for-FLAC and throw,
     * so the download fails into the watcher's lossless retry cycle
     * instead of completing as .ogg/.webm/.m4a. Every other resolve
     * keeps the stock lossy race untouched — including playing the
     * same song while it downloads or after it parked waiting.
     *
     * id is the resolve target, which for a music video is the audio
     * counterpart; str2 is the original song id (u64.k). The old
     * id-equals-download-song check missed the counterpart case and
     * saved it lossy; marking must use the original id.
     */
    public static Object resolveLossyRaceOrThrow(
            String id, String str2, boolean z, boolean lossless,
            Set<?> set, Set<?> set2, Object continuation) {
        if (isDownloadResolveOnStack()) {
            String songId = str2 != null ? str2
                    : activeDownloadSongId != null
                            ? activeDownloadSongId : id;
            Log.w(TAG, "Blocking lossy fallback for download " + songId
                    + (id != null && !id.equals(songId)
                            ? " (resolve target " + id + ")" : "")
                    + "; waiting for FLAC");
            markWaitingFlac(songId);
            lastLosslessRefusalAt = System.currentTimeMillis();
            downloadResolveInProgress = false;
            throw new IllegalStateException(
                    "Waiting for FLAC: lossless unavailable for " + songId);
        }
        try {
            Class<?> continuationClass = Class.forName(
                    "kotlin.coroutines.jvm.internal.ContinuationImpl");
            Method method = Class.forName("a74").getMethod("b",
                    String.class, String.class, boolean.class,
                    boolean.class, Set.class, Set.class, continuationClass);
            method.setAccessible(true);
            return method.invoke(null, id, str2, z, lossless, set, set2,
                    continuation);
        } catch (java.lang.reflect.InvocationTargetException e) {
            Throwable cause = e.getCause();
            if (cause instanceof RuntimeException) throw (RuntimeException) cause;
            throw new RuntimeException(cause);
        } catch (Throwable t) {
            throw new RuntimeException(t);
        }
    }

    private static Context appContext() {
        Service service = serviceRef.get();
        return service != null ? service.getApplicationContext() : null;
    }

    private static void markWaitingFlac(String id) {
        Context context = appContext();
        if (context == null) return;
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit()
                .putBoolean("waiting_flac_" + id, true).apply();
        // Provisional wakeup in case the process dies before the
        // watcher parks the song and schedules the exact due time.
        scheduleWaitingAlarm(context,
                System.currentTimeMillis() + FLAC_RETRY_BACKOFF_MS[0]);
    }

    /**
     * Wakeup backstop for waiting-for-FLAC songs. The watcher is a
     * plain thread: if Android kills the process while songs wait,
     * nothing re-queues them (stock app-open only kicks the service
     * for queued/downloading songs, and waiting is neither). This
     * alarm restarts DownloadService at the next retry due time;
     * its onStartCommand hook revives the watcher, which re-queues
     * due songs and kicks the queue again. Exact when the user has
     * granted exact-alarm access (which also carries the Android
     * 12+ foreground-service start exemption), inexact otherwise —
     * never requests a permission.
     */
    private static void scheduleWaitingAlarm(Context context, long dueAt) {
        try {
            AlarmManager alarms = (AlarmManager)
                    context.getSystemService(Context.ALARM_SERVICE);
            if (alarms == null) return;
            PendingIntent pending = waitingAlarmPendingIntent(context);
            if (dueAt <= 0) {
                if (lastAlarmDueAt != 0) {
                    lastAlarmDueAt = 0;
                    alarms.cancel(pending);
                }
                return;
            }
            // The watcher calls this every cycle; only touch the
            // alarm when the due time actually moves.
            if (Math.abs(dueAt - lastAlarmDueAt) < 60_000L) return;
            lastAlarmDueAt = dueAt;
            long when = Math.max(dueAt,
                    System.currentTimeMillis() + 5_000L);
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S
                    && alarms.canScheduleExactAlarms()) {
                alarms.setExactAndAllowWhileIdle(
                        AlarmManager.RTC_WAKEUP, when, pending);
            } else {
                alarms.setAndAllowWhileIdle(
                        AlarmManager.RTC_WAKEUP, when, pending);
            }
            Log.i(TAG, "Waiting-FLAC wakeup scheduled in "
                    + ((when - System.currentTimeMillis()) / 1000) + "s");
        } catch (Throwable t) {
            Log.w(TAG, "scheduleWaitingAlarm failed", t);
        }
    }

    private static PendingIntent waitingAlarmPendingIntent(
            Context context) {
        Intent intent = new Intent();
        intent.setClassName(context, DOWNLOAD_SERVICE);
        intent.setAction("app.morphe.extension.muzo.WAITING_FLAC_DUE");
        int flags = PendingIntent.FLAG_UPDATE_CURRENT
                | PendingIntent.FLAG_IMMUTABLE;
        // getForegroundService obliges the service to call
        // startForeground within seconds. Only the fix patch
        // declares the foreground type and promotes, so only use
        // it then; otherwise a plain service start (which the
        // system may refuse in background, leaving Center/app-open
        // as the recovery path) is safer than a foreground timeout
        // crash.
        if (fixEnabled
                && Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            return PendingIntent.getForegroundService(
                    context, WAITING_ALARM_REQUEST_CODE, intent, flags);
        }
        return PendingIntent.getService(
                context, WAITING_ALARM_REQUEST_CODE, intent, flags);
    }

    public static boolean isWaitingFlac(Context context, String id) {
        try {
            return context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
                    .getBoolean("waiting_flac_" + id, false);
        } catch (Throwable t) {
            return false;
        }
    }

    public static long flacRetryDueAt(Context context, String id) {
        try {
            return context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
                    .getLong("waiting_flac_due_" + id, 0);
        } catch (Throwable t) {
            return 0;
        }
    }

    private static void clearWaitingFlac(String id) {
        Context context = appContext();
        if (context == null) return;
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit()
                .remove("waiting_flac_" + id)
                .remove("waiting_flac_due_" + id)
                .remove("waiting_flac_attempts_" + id).apply();
    }

    private static void clearWaitingFlac(Context context, String id) {
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit()
                .remove("waiting_flac_" + id)
                .remove("waiting_flac_due_" + id)
                .remove("waiting_flac_attempts_" + id).apply();
    }

    /** Manual pause/resume/cancel resets automatic retry budgets. */
    private static void clearRetryCounters(Context context, String id) {
        try {
            context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
                    .edit()
                    .remove("generic_retry_attempts_" + id)
                    .remove("generic_retry_due_" + id)
                    .apply();
        } catch (Throwable ignored) {
        }
    }

    /**
     * Adds a "Download Center" row to Muzo's profile menu, right after
     * Settings. Called from inside the menu's Compose lambda with its
     * composer; reuses Muzo's own menu-row composable ys2.f with the
     * same changed/default flags as the Settings row, so the row
     * matches the app UI exactly. Click opens the Download Center.
     */
    public static void addDownloadCenterMenuItem(Object composer) {
        try {
            Class<?> by1 = Class.forName("by1");
            Object onClick = java.lang.reflect.Proxy.newProxyInstance(
                    by1.getClassLoader(), new Class<?>[]{by1},
                    (proxy, method, args) -> {
                        if ("invoke".equals(method.getName())) {
                            openDownloadCenter();
                        }
                        return null;
                    });
            Object icon = Class.forName("pk2").getField("g").get(null);
            Method row = Class.forName("ys2").getMethod("f",
                    String.class, by1, String.class, boolean.class,
                    boolean.class, Class.forName("ry1"),
                    Class.forName("ry1"), Class.forName("jq0"),
                    int.class, int.class);
            row.setAccessible(true);
            row.invoke(null, "Download Center", onClick, null, false,
                    false, icon, null, composer, 1572870, 188);
        } catch (Throwable t) {
            Log.w(TAG, "addDownloadCenterMenuItem failed", t);
        }
    }

    private static void openDownloadCenter() {
        try {
            Context context = null;
            try {
                Object value = Class.forName("pk2").getField("a").get(null);
                if (value instanceof Context) context = (Context) value;
            } catch (Throwable ignored) {
            }
            if (context == null) context = appContext();
            if (context == null) return;
            Intent intent = new Intent();
            intent.setClassName(context,
                    "app.morphe.extension.muzo.MuzoDownloadCenterActivity");
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            context.startActivity(intent);
        } catch (Throwable t) {
            Log.w(TAG, "openDownloadCenter failed", t);
        }
    }

    private static synchronized void onServiceStart(Service service) {
        try {
            serviceRef = new WeakReference<>(service);
            if (fixEnabled) {
                promoteToForeground(service);
                acquireWakeLock(service);
            }
            ensureWatcher(service);
        } catch (Throwable t) {
            Log.w(TAG, "onServiceStart failed", t);
        }
    }

    private static void promoteToForeground(Service service) {
        try {
            NotificationManager manager =
                    (NotificationManager) service.getSystemService(Context.NOTIFICATION_SERVICE);
            if (manager != null && manager.getNotificationChannel(CHANNEL_ID) == null) {
                NotificationChannel channel = new NotificationChannel(
                        CHANNEL_ID, "Downloads", NotificationManager.IMPORTANCE_LOW);
                channel.setShowBadge(false);
                manager.createNotificationChannel(channel);
            }
            Notification.Builder builder =
                    new Notification.Builder(service, CHANNEL_ID)
                    .setContentTitle("Muzo")
                    .setContentText("Downloading songs")
                    .setSmallIcon(android.R.drawable.stat_sys_download)
                    .setOngoing(true);
            // Tapping the notification opens the Download Center when
            // that patch declared the activity; without it the intent
            // would not resolve, so only attach it when it does.
            try {
                Intent centerIntent = new Intent();
                centerIntent.setClassName(service,
                        "app.morphe.extension.muzo.MuzoDownloadCenterActivity");
                if (service.getPackageManager().resolveActivity(
                        centerIntent, 0) != null) {
                    builder.setContentIntent(PendingIntent.getActivity(
                            service, 0, centerIntent,
                            PendingIntent.FLAG_UPDATE_CURRENT
                                    | PendingIntent.FLAG_IMMUTABLE));
                }
            } catch (Throwable ignored) {
            }
            Notification notification = builder
                    .build();
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                service.startForeground(
                        NOTIFICATION_ID, notification, ServiceInfo.FOREGROUND_SERVICE_TYPE_DATA_SYNC);
            } else {
                service.startForeground(NOTIFICATION_ID, notification);
            }
        } catch (Throwable t) {
            Log.w(TAG, "startForeground failed", t);
        }
    }

    private static void acquireWakeLock(Context context) {
        try {
            if (wakeLock == null) {
                PowerManager power =
                        (PowerManager) context.getSystemService(Context.POWER_SERVICE);
                if (power == null) return;
                wakeLock = power.newWakeLock(
                        PowerManager.PARTIAL_WAKE_LOCK, "muzo:downloads-patch");
                wakeLock.setReferenceCounted(false);
            }
            // Refreshed by the watcher while the queue is non-empty.
            wakeLock.acquire(10 * 60 * 1000L);
        } catch (Throwable t) {
            Log.w(TAG, "wakelock failed", t);
        }
    }

    private static void releaseWakeLock() {
        try {
            if (wakeLock != null && wakeLock.isHeld()) wakeLock.release();
        } catch (Throwable ignored) {
        }
    }

    private static String stateName(int state) {
        switch (state) {
            case STATE_QUEUED:
                return "queued";
            case STATE_DOWNLOADING:
                return "downloading";
            case STATE_COMPLETED:
                return "completed";
            case STATE_FAILED:
                return "failed";
            case STATE_PAUSED:
                return "paused";
            case STATE_WAITING_FLAC:
                return "waiting-for-FLAC";
            default:
                return "none(" + state + ")";
        }
    }

    /**
     * Per-song outcome logging: watch state transitions of every
     * non-completed song and log each change, plus the final outcome
     * (completed with format/size, cancelled, deleted) when a song
     * leaves the active set. Also clears the active-download record
     * when its song leaves the downloading state, so no stale mark
     * can outlive the download.
     */
    private static void logTransitions(
            Context context, SQLiteDatabase db,
            Map<String, Integer> seenStates) {
        Map<String, Integer> current = new HashMap<>();
        try (Cursor cursor = db.query(
                "songs", new String[]{"id", "title", "download_state"},
                "download_state IN (?, ?, ?, ?, ?)",
                new String[]{String.valueOf(STATE_QUEUED),
                        String.valueOf(STATE_DOWNLOADING),
                        String.valueOf(STATE_FAILED),
                        String.valueOf(STATE_PAUSED),
                        String.valueOf(STATE_WAITING_FLAC)},
                null, null, null)) {
            while (cursor.moveToNext()) {
                String id = cursor.getString(0);
                String title = cursor.getString(1);
                int state = cursor.getInt(2);
                current.put(id, state);
                Integer previous = seenStates.get(id);
                if (previous != null && previous != state) {
                    Log.i(TAG, "Song " + id
                            + (title != null ? " (" + title + ")" : "")
                            + ": " + stateName(previous)
                            + " -> " + stateName(state));
                    if (previous == STATE_DOWNLOADING) {
                        clearActiveDownload(id, stateName(state));
                    }
                }
            }
        }
        for (String id : new ArrayList<>(seenStates.keySet())) {
            if (current.containsKey(id)) continue;
            int previous = seenStates.get(id);
            String outcome = "removed";
            try (Cursor cursor = db.query(
                    "songs",
                    new String[]{"download_state", "download_path",
                            "download_bytes"},
                    "id = ?", new String[]{id}, null, null, null)) {
                if (cursor.moveToFirst()) {
                    int state = cursor.getInt(0);
                    String path = cursor.getString(1);
                    long bytes = cursor.getLong(2);
                    if (state == STATE_COMPLETED) {
                        outcome = "completed "
                                + (path != null
                                        ? path.substring(
                                                path.lastIndexOf('.') + 1)
                                        : "?")
                                + " " + (bytes / 1024) + "KB";
                        SharedPreferences prefs =
                                context.getSharedPreferences(
                                        PREFS, Context.MODE_PRIVATE);
                        SharedPreferences.Editor editor = prefs.edit()
                                .remove("generic_retry_attempts_" + id)
                                .remove("generic_retry_due_" + id);
                        if (path != null && path.endsWith(".flac")) {
                            editor.remove("lossy_retry_" + id)
                                    .remove("lossy_retry_at_" + id);
                        }
                        editor.apply();
                    } else {
                        outcome = stateName(state);
                    }
                }
            } catch (Throwable ignored) {
            }
            Log.i(TAG, "Song " + id + ": " + stateName(previous)
                    + " -> " + outcome);
            if (previous == STATE_DOWNLOADING) {
                clearActiveDownload(id, outcome);
            }
        }
        seenStates.clear();
        seenStates.putAll(current);
    }

    private static void watchLoop(Context context) {
        Map<String, Integer> stuckRestarts = new HashMap<>();
        Map<String, Integer> seenStates = new HashMap<>();
        String stuckId = null;
        long stuckBytes = -1;
        long stuckSince = 0;
        long lastRestartAt = 0;
        int emptyCycles = 0;
        int failedCycles = 0;
        boolean loggedDeferredWaiting = false;
        boolean loggedDeferredRetry = false;

        try {
            while (true) {
                boolean queueActive = false;
                boolean retryPending = false;
                boolean cycleOk = false;
                boolean requeuedThisCycle = false;
                int exportRemaining = 0;
                int waitingCount = 0;
                long nextWaitingDue = Long.MAX_VALUE;
                long nextRetryDue = Long.MAX_VALUE;
                SQLiteDatabase db = null;
                try {
                    File dbFile = context.getDatabasePath(DB_NAME);
                    if (!dbFile.exists()) {
                        Thread.sleep(POLL_MS);
                        continue;
                    }
                    db = SQLiteDatabase.openDatabase(
                            dbFile.getAbsolutePath(), null, SQLiteDatabase.OPEN_READWRITE);
                    try (Cursor pragma = db.rawQuery("PRAGMA busy_timeout = 5000", null)) {
                        pragma.moveToFirst();
                    }

                    int queued = countState(db, STATE_QUEUED);
                    int downloading = countState(db, STATE_DOWNLOADING);
                    queueActive = queued + downloading > 0;
                    boolean queueIdle = !queueActive;

                    logTransitions(context, db, seenStates);

                    // Queued/downloading songs but no queue loop:
                    // revive it whatever the patch combo. (The fix
                    // block below also does this; this covers
                    // center/lossless-only installs entered after a
                    // process kill, where nothing else kicks.)
                    if (queueActive && !isServiceRunning()
                            && System.currentTimeMillis() - lastRestartAt
                                    > 20_000L) {
                        lastRestartAt = System.currentTimeMillis();
                        Log.i(TAG, "Queue has " + (queued + downloading)
                                + " song(s) but download service is not"
                                + " running; kicking it");
                        kickService(context);
                    }

                    // Download Center: a paused in-flight song aborts
                    // into Failed/Downloading; park it as paused.
                    if (centerEnabled) {
                        SharedPreferences centerPrefs =
                                context.getSharedPreferences(
                                        PREFS, Context.MODE_PRIVATE);
                        try (Cursor cursor = db.query(
                                "songs", new String[]{"id"},
                                "download_state IN (?, ?)",
                                new String[]{String.valueOf(STATE_FAILED),
                                        String.valueOf(STATE_DOWNLOADING)},
                                null, null, null)) {
                            while (cursor.moveToNext()) {
                                String id = cursor.getString(0);
                                if (centerPrefs.getBoolean(
                                        "paused_" + id, false)) {
                                    ContentValues paused =
                                            new ContentValues();
                                    paused.put("download_state",
                                            STATE_PAUSED);
                                    db.update("songs", paused, "id = ?",
                                            new String[]{id});
                                }
                            }
                        }
                    }

                    if (losslessEnabled) {
                        // Waiting-for-FLAC cycle: a download whose
                        // lossless resolve was refused failed into
                        // STATE_FAILED with the waiting flag set (the
                        // lossy race is blocked). Park it in
                        // STATE_WAITING_FLAC and re-queue it for a
                        // lossless retry with growing backoff
                        // (1/2/5/10/15/30 min, capped), up to
                        // MAX_FLAC_RETRY_CYCLES, then leave it Failed
                        // for manual retry in the Download Center.
                        //
                        // Re-queueing is deliberately one song at a
                        // time and only while the queue is idle. The
                        // stock queue loop picks the first queued/
                        // downloading row with no ORDER BY, so a
                        // waiting song re-queued mid-album jumps
                        // ahead of the remaining tracks and, if FLAC
                        // is still unavailable, head-of-line blocks
                        // them again every retry cycle. Deferring
                        // retries until the album drains keeps fresh
                        // downloads flowing; the waiting songs then
                        // retry serially, earliest due first.
                        long nowMs = System.currentTimeMillis();
                        SharedPreferences waitPrefs =
                                context.getSharedPreferences(
                                        PREFS, Context.MODE_PRIVATE);
                        List<String> dueIds = new ArrayList<>();
                        Map<String, Long> dueAtById = new HashMap<>();
                        int parkedThisCycle = 0;
                        try (Cursor cursor = db.query(
                                "songs", new String[]{"id", "download_state"},
                                "download_state IN (?, ?)",
                                new String[]{String.valueOf(STATE_FAILED),
                                        String.valueOf(STATE_WAITING_FLAC)},
                                null, null, null)) {
                            while (cursor.moveToNext()) {
                                String id = cursor.getString(0);
                                int state = cursor.getInt(1);
                                if (!waitPrefs.getBoolean(
                                        "waiting_flac_" + id, false)) {
                                    continue;
                                }
                                if (isPaused(context, id)) continue;
                                int attempts = waitPrefs.getInt(
                                        "waiting_flac_attempts_" + id, 0);
                                if (state == STATE_FAILED) {
                                    if (attempts >= MAX_FLAC_RETRY_CYCLES) {
                                        clearWaitingFlac(context, id);
                                        Log.w(TAG, "Giving up FLAC retry for "
                                                + id + " after " + attempts
                                                + " cycles; left Failed");
                                        continue;
                                    }
                                    long backoff = FLAC_RETRY_BACKOFF_MS[
                                            Math.min(attempts,
                                                    FLAC_RETRY_BACKOFF_MS.length - 1)];
                                    // Stagger songs parked in the same
                                    // cycle so a whole album does not
                                    // come due in the same minute.
                                    long due = nowMs + backoff
                                            + parkedThisCycle * 20_000L;
                                    parkedThisCycle++;
                                    waitPrefs.edit()
                                            .putInt("waiting_flac_attempts_" + id,
                                                    attempts + 1)
                                            .putLong("waiting_flac_due_" + id,
                                                    due)
                                            .apply();
                                    setState(db, id, STATE_WAITING_FLAC);
                                    waitingCount++;
                                    nextWaitingDue = Math.min(
                                            nextWaitingDue, due);
                                    Log.i(TAG, "Waiting for FLAC: " + id
                                            + " retry in "
                                            + ((due - nowMs) / 1000)
                                            + "s (cycle " + (attempts + 1)
                                            + ")");
                                } else {
                                    waitingCount++;
                                    long due = waitPrefs.getLong(
                                            "waiting_flac_due_" + id, 0);
                                    if (nowMs >= due) {
                                        dueIds.add(id);
                                        dueAtById.put(id, due);
                                    } else {
                                        nextWaitingDue = Math.min(
                                                nextWaitingDue, due);
                                    }
                                }
                            }
                        }
                        if (!dueIds.isEmpty()) {
                            dueIds.sort((a, b) -> Long.compare(
                                    dueAtById.get(a), dueAtById.get(b)));
                            if (queueIdle && !requeuedThisCycle) {
                                String id = dueIds.get(0);
                                ContentValues values = new ContentValues();
                                values.put("download_state", STATE_QUEUED);
                                values.put("download_bytes", 0);
                                db.update("songs", values, "id = ?",
                                        new String[]{id});
                                clearCancelled(id);
                                queueActive = true;
                                requeuedThisCycle = true;
                                waitingCount--;
                                kickService(context);
                                Log.i(TAG, "FLAC retry due, re-queued "
                                        + id + " (" + (dueIds.size() - 1)
                                        + " more due, " + waitingCount
                                        + " waiting)");
                                if (dueIds.size() > 1) {
                                    // Alarm backstop for the rest if
                                    // the process dies mid-retry.
                                    nextWaitingDue = Math.min(
                                            nextWaitingDue,
                                            nowMs + 300_000L);
                                }
                            } else {
                                if (!loggedDeferredWaiting) {
                                    loggedDeferredWaiting = true;
                                    Log.i(TAG, dueIds.size()
                                            + " waiting-for-FLAC song(s) due"
                                            + " but queue is busy; retry"
                                            + " deferred until it drains");
                                }
                                nextWaitingDue = Math.min(
                                        nextWaitingDue, nowMs + 300_000L);
                            }
                        }
                        if (waitingCount > 0) retryPending = true;
                        // Completed FLAC clears any waiting state.
                        // Scan the waiting flags, not every completed
                        // song in the library.
                        for (Map.Entry<String, ?> entry
                                : waitPrefs.getAll().entrySet()) {
                            String key = entry.getKey();
                            if (!key.startsWith("waiting_flac_")
                                    || key.startsWith("waiting_flac_due_")
                                    || key.startsWith(
                                            "waiting_flac_attempts_")
                                    || !(entry.getValue() instanceof Boolean)
                                    || !((Boolean) entry.getValue())) {
                                continue;
                            }
                            String id = key.substring(
                                    "waiting_flac_".length());
                            try (Cursor cursor = db.query(
                                    "songs",
                                    new String[]{"download_state",
                                            "download_path"},
                                    "id = ?", new String[]{id},
                                    null, null, null)) {
                                if (cursor.moveToFirst()
                                        && cursor.getInt(0)
                                                == STATE_COMPLETED
                                        && cursor.getString(1) != null
                                        && cursor.getString(1)
                                                .endsWith(".flac")) {
                                    clearWaitingFlac(context, id);
                                }
                            }
                        }
                    } else {
                        // No lossless patch in this install: waiting
                        // rows from a previous build would strand
                        // forever (stock queue ignores state 6).
                        // Re-queue them so they download normally.
                        int rescued = 0;
                        try (Cursor cursor = db.query(
                                "songs", new String[]{"id"},
                                "download_state = ?",
                                new String[]{String.valueOf(
                                        STATE_WAITING_FLAC)},
                                null, null, null)) {
                            while (cursor.moveToNext()) {
                                String id = cursor.getString(0);
                                clearWaitingFlac(context, id);
                                setState(db, id, STATE_QUEUED);
                                clearCancelled(id);
                                rescued++;
                            }
                        }
                        if (rescued > 0) {
                            queueActive = true;
                            Log.w(TAG, "Lossless patch off: re-queued "
                                    + rescued + " stranded waiting song(s)");
                            kickService(context);
                        }
                    }

                    if (fixEnabled) {
                        // Re-queue failed songs with backoff instead of
                        // leaving them Failed forever after a 403/429
                        // burst. Attempts/due are persisted (the old
                        // in-memory maps reset the cap on every
                        // watcher restart), and re-queueing is one at
                        // a time while the queue is idle, for the same
                        // head-of-line reason as waiting-FLAC.
                        long now = System.currentTimeMillis();
                        SharedPreferences retryPrefs =
                                context.getSharedPreferences(
                                        PREFS, Context.MODE_PRIVATE);
                        List<String> dueIds = new ArrayList<>();
                        int scheduledThisCycle = 0;
                        try (Cursor cursor = db.query(
                                "songs", new String[]{"id"},
                                "download_state = ?", new String[]{String.valueOf(STATE_FAILED)},
                                null, null, null)) {
                            while (cursor.moveToNext()) {
                                String id = cursor.getString(0);
                                if (isWaitingFlac(context, id)) {
                                    // Handled by the waiting-for-FLAC
                                    // cycle above, not generic retry.
                                    continue;
                                }
                                if (isPaused(context, id)) {
                                    ContentValues paused = new ContentValues();
                                    paused.put("download_state", STATE_PAUSED);
                                    db.update("songs", paused, "id = ?",
                                            new String[]{id});
                                    continue;
                                }
                                int attempts = retryPrefs.getInt(
                                        "generic_retry_attempts_" + id, 0);
                                if (attempts >= MAX_RETRIES) continue;
                                long due = retryPrefs.getLong(
                                        "generic_retry_due_" + id, 0);
                                if (due == 0) {
                                    due = now + RETRY_BACKOFF_MS[attempts]
                                            + scheduledThisCycle * 15_000L;
                                    scheduledThisCycle++;
                                    retryPrefs.edit()
                                            .putLong("generic_retry_due_" + id,
                                                    due)
                                            .apply();
                                    retryPending = true;
                                    nextRetryDue = Math.min(
                                            nextRetryDue, due);
                                } else if (now >= due) {
                                    dueIds.add(id);
                                } else {
                                    retryPending = true;
                                    nextRetryDue = Math.min(
                                            nextRetryDue, due);
                                }
                            }
                        }
                        if (!dueIds.isEmpty()) {
                            if (queueIdle && !requeuedThisCycle) {
                                String id = dueIds.get(0);
                                int attempts = retryPrefs.getInt(
                                        "generic_retry_attempts_" + id, 0);
                                ContentValues values = new ContentValues();
                                values.put("download_state", STATE_QUEUED);
                                values.put("download_bytes", 0);
                                db.update("songs", values, "id = ?",
                                        new String[]{id});
                                retryPrefs.edit()
                                        .putInt("generic_retry_attempts_" + id,
                                                attempts + 1)
                                        .remove("generic_retry_due_" + id)
                                        .apply();
                                clearCancelled(id);
                                queueActive = true;
                                requeuedThisCycle = true;
                                if (dueIds.size() > 1) {
                                    retryPending = true;
                                }
                                kickService(context);
                                Log.i(TAG, "Re-queued failed song " + id
                                        + " (attempt " + (attempts + 1)
                                        + ", " + (dueIds.size() - 1)
                                        + " more due)");
                            } else {
                                retryPending = true;
                                if (!loggedDeferredRetry) {
                                    loggedDeferredRetry = true;
                                    Log.i(TAG, dueIds.size()
                                            + " failed song(s) due for retry"
                                            + " but queue is busy; deferred"
                                            + " until it drains");
                                }
                            }
                        }

                        // Watchdog: a downloading song whose byte count
                        // has not moved for STUCK_MS is hung; restart
                        // the service so the queue moves again. Time
                        // spent in a stack-confirmed lossless resolve
                        // does not count: bytes are legitimately 0
                        // while pacing/retries run, and restarting
                        // mid-resolve just re-resolves from scratch.
                        String currentId = null;
                        long currentBytes = -1;
                        try (Cursor cursor = db.query(
                                "songs", new String[]{"id", "download_bytes"},
                                "download_state = ?", new String[]{String.valueOf(STATE_DOWNLOADING)},
                                null, null, null, "1")) {
                            if (cursor.moveToFirst()) {
                                currentId = cursor.getString(0);
                                currentBytes = cursor.getLong(1);
                            }
                        }
                        boolean resolving = downloadResolveInProgress
                                && currentId != null
                                && currentId.equals(activeDownloadSongId)
                                && now - downloadResolveStartedAt < 240_000L;
                        if (currentId == null) {
                            stuckId = null;
                        } else if (resolving) {
                            stuckId = currentId;
                            stuckBytes = currentBytes;
                            stuckSince = now;
                        } else if (!currentId.equals(stuckId)
                                || currentBytes != stuckBytes) {
                            stuckId = currentId;
                            stuckBytes = currentBytes;
                            stuckSince = now;
                        } else if (now - stuckSince > STUCK_MS
                                && now - lastRestartAt > 30_000L) {
                            int restarts = stuckRestarts.getOrDefault(
                                    currentId, 0);
                            if (restarts < MAX_STUCK_RESTARTS) {
                                stuckRestarts.put(currentId, restarts + 1);
                                stuckSince = now;
                                lastRestartAt = now;
                                Log.w(TAG, "Song " + currentId + " stuck at "
                                        + currentBytes + " bytes, restarting"
                                        + " download service ("
                                        + (restarts + 1) + "/"
                                        + MAX_STUCK_RESTARTS + ")");
                                restartService(context);
                            } else {
                                // Restarts exhausted: fail the song so
                                // the queue advances instead of one
                                // hung song blocking the album forever.
                                // Generic retry picks it up after drain.
                                Log.w(TAG, "Song " + currentId
                                        + " still stuck after " + restarts
                                        + " restarts; marking failed so"
                                        + " the queue advances");
                                setState(db, currentId, STATE_FAILED);
                                clearActiveDownload(currentId, "failed");
                                stuckId = null;
                                lastRestartAt = now;
                                // Marking failed alone does not
                                // unblock the hung g coroutine the
                                // queue loop is awaiting; restart so
                                // the loop picks the next song.
                                restartService(context);
                            }
                        }

                        // Service died (killed in background) with songs
                        // still queued: bring it back.
                        if (queueActive && !isServiceRunning()
                                && now - lastRestartAt > 20_000L) {
                            lastRestartAt = now;
                            Log.i(TAG, "Download service not running with "
                                    + (queued + downloading) + " songs left, restarting");
                            startService(context);
                        }

                        if (queueActive) acquireWakeLock(context);
                    }

                    // Export after queue decisions, in the same cycle
                    // that sees the queue empty, so a song that just
                    // completed is copied before the watcher decides
                    // to stop, and a slow export cannot delay a due
                    // waiting-FLAC re-queue. Also backfills downloads
                    // completed before patching.
                    if (exportEnabled) {
                        exportRemaining = exportCompleted(context, db);
                    }
                    cycleOk = true;

                    // Lossy recovery (lossless patch): a completed
                    // song saved as .webm/.ogg means the lossless
                    // resolve was refused and the lossy race won
                    // (pre-patch downloads, counterpart misses in old
                    // versions). Once the queue drains and no song is
                    // waiting for FLAC, re-queue those songs one at
                    // a time, a bounded number of times, so a
                    // transient refusal does not permanently leave
                    // .ogg files in an album and the recovery itself
                    // does not hammer the source with 50 re-queues.
                    if (losslessEnabled && !queueActive
                            && waitingCount == 0 && !requeuedThisCycle) {
                        long now = System.currentTimeMillis();
                        SharedPreferences prefs = context.getSharedPreferences(
                                PREFS, Context.MODE_PRIVATE);
                        try (Cursor cursor = db.query(
                                "songs", new String[]{"id", "download_path"},
                                "download_state = ? AND (download_path LIKE ?"
                                        + " OR download_path LIKE ?"
                                        + " OR download_path LIKE ?)",
                                new String[]{String.valueOf(STATE_COMPLETED),
                                        "%.webm", "%.ogg", "%.mp3"},
                                null, null, null)) {
                            while (cursor.moveToNext()) {
                                String id = cursor.getString(0);
                                if (isPaused(context, id)) continue;
                                int attempts = prefs.getInt("lossy_retry_" + id, 0);
                                if (attempts >= MAX_FLAC_RETRY_CYCLES) continue;
                                long lastAt = prefs.getLong("lossy_retry_at_" + id, 0);
                                long backoff = FLAC_RETRY_BACKOFF_MS[
                                        Math.min(attempts,
                                                FLAC_RETRY_BACKOFF_MS.length - 1)];
                                if (attempts > 0 && now - lastAt < backoff) {
                                    retryPending = true;
                                    nextRetryDue = Math.min(nextRetryDue,
                                            lastAt + backoff);
                                    continue;
                                }
                                ContentValues values = new ContentValues();
                                values.put("download_state", STATE_QUEUED);
                                values.put("download_bytes", 0);
                                db.update("songs", values, "id = ?",
                                        new String[]{id});
                                prefs.edit()
                                        .putInt("lossy_retry_" + id, attempts + 1)
                                        .putLong("lossy_retry_at_" + id, now)
                                        .remove("exported3_" + id)
                                        .commit();
                                clearCancelled(id);
                                queueActive = true;
                                requeuedThisCycle = true;
                                kickService(context);
                                Log.i(TAG, "Re-queued lossy download " + id
                                        + " for lossless retry (attempt "
                                        + (attempts + 1) + ")");
                                break;
                            }
                        }
                    }

                    // Alarm backstop tracks the next waiting due time
                    // so a process kill cannot strand the queue.
                    if (losslessEnabled) {
                        if (waitingCount > 0
                                && nextWaitingDue != Long.MAX_VALUE) {
                            scheduleWaitingAlarm(context, nextWaitingDue);
                        } else if (waitingCount == 0) {
                            scheduleWaitingAlarm(context, 0);
                        }
                    }
                } catch (Throwable t) {
                    Log.w(TAG, "watcher cycle failed", t);
                    failedCycles++;
                } finally {
                    if (db != null) {
                        try {
                            db.close();
                        } catch (Throwable ignored) {
                        }
                    }
                }

                if (cycleOk) failedCycles = 0;
                // Count consecutive drained cycles. Export ran in each,
                // so a just-completed song gets copied before stopping.
                // While exports are still failing, keep retrying for
                // about a minute after the queue drains; the next
                // download run backfills whatever is left.
                if (cycleOk && !queueActive && !retryPending) {
                    emptyCycles++;
                } else if (queueActive || retryPending) {
                    emptyCycles = 0;
                }
                boolean drained = emptyCycles >= 2 && exportRemaining == 0;
                boolean exportGaveUp = emptyCycles >= 14;
                // A failed cycle never stops the watcher; give up only
                // after ~10 minutes of continuous failure.
                if (drained || exportGaveUp || failedCycles >= 120) {
                    // Queue drained. Detach the foreground notification so
                    // Muzo's own completion notification stays, then stop
                    // watching until the next download starts the service.
                    Service service = serviceRef.get();
                    if (service != null && fixEnabled) {
                        try {
                            service.stopForeground(Service.STOP_FOREGROUND_DETACH);
                        } catch (Throwable ignored) {
                        }
                    }
                    releaseWakeLock();
                    break;
                }
                // Poll fast while downloading; while only waiting for
                // a retry due time, sleep until near it (capped, so
                // state changes are still noticed promptly).
                long sleepMs = POLL_MS;
                if (!queueActive && retryPending) {
                    long nextDue = Math.min(nextWaitingDue, nextRetryDue);
                    if (nextDue != Long.MAX_VALUE) {
                        sleepMs = Math.max(POLL_MS, Math.min(30_000L,
                                nextDue - System.currentTimeMillis()));
                    }
                }
                Thread.sleep(sleepMs);
            }
        } catch (InterruptedException ignored) {
        } finally {
            watcherRunning = false;
            Log.i(TAG, "Watcher stopped");
        }
    }

    private static int countState(SQLiteDatabase db, int state) {
        try (Cursor cursor = db.rawQuery(
                "SELECT COUNT(*) FROM songs WHERE download_state = ?",
                new String[]{String.valueOf(state)})) {
            return cursor.moveToFirst() ? cursor.getInt(0) : 0;
        }
    }

    /** DownloadService.i is the stock "queue loop running" flag. */
    private static boolean isServiceRunning() {
        try {
            Field field = Class.forName(DOWNLOAD_SERVICE).getField("i");
            return field.getBoolean(null);
        } catch (Throwable t) {
            return true; // Unknown: do not fight the stock service.
        }
    }

    private static void startService(Context context) {
        try {
            Intent intent = new Intent();
            intent.setClassName(context, DOWNLOAD_SERVICE);
            context.startForegroundService(intent);
        } catch (Throwable t) {
            Log.w(TAG, "startForegroundService failed", t);
        }
    }

    private static void restartService(Context context) {
        try {
            Intent intent = new Intent();
            intent.setClassName(context, DOWNLOAD_SERVICE);
            context.stopService(intent);
            Thread.sleep(1_000L);
            context.startForegroundService(intent);
        } catch (Throwable t) {
            Log.w(TAG, "restartService failed", t);
        }
    }

    /** DownloadService.j is the cancelled-song set; jd1.a clears it on enqueue. */
    private static void clearCancelled(String id) {
        try {
            Field field = Class.forName(DOWNLOAD_SERVICE).getField("j");
            Object set = field.get(null);
            if (set instanceof Set) ((Set<?>) set).remove(id);
        } catch (Throwable ignored) {
        }
    }

    private static void kickService(Context context) {
        // startForegroundService is only legal with the fix patch's
        // foreground declaration + promotion; otherwise a plain start
        // (which may be refused in background, hence the catch).
        if (fixEnabled) {
            startService(context);
            return;
        }
        try {
            Intent intent = new Intent();
            intent.setClassName(context, DOWNLOAD_SERVICE);
            context.startService(intent);
        } catch (Throwable t) {
            Log.w(TAG, "startService failed", t);
        }
    }

    // ---- Download Center pause/resume/cancel ---------------------------

    private static void recordExportName(Context context, String id,
                                         String displayName) {
        try {
            context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
                    .edit().putString("exported_name_" + id, displayName)
                    .apply();
        } catch (Throwable ignored) {
        }
    }

    public static boolean isPaused(Context context, String id) {
        try {
            return context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
                    .getBoolean("paused_" + id, false);
        } catch (Throwable t) {
            return false;
        }
    }

    private static void setPausedFlag(Context context, String id,
                                      boolean paused) {
        SharedPreferences.Editor editor = context
                .getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit();
        if (paused) editor.putBoolean("paused_" + id, true);
        else editor.remove("paused_" + id);
        editor.apply();
    }

    private static SQLiteDatabase openDb(Context context) {
        File dbFile = context.getDatabasePath(DB_NAME);
        if (!dbFile.exists()) return null;
        SQLiteDatabase db = SQLiteDatabase.openDatabase(
                dbFile.getAbsolutePath(), null,
                SQLiteDatabase.OPEN_READWRITE);
        try (Cursor pragma = db.rawQuery(
                "PRAGMA busy_timeout = 5000", null)) {
            pragma.moveToFirst();
        }
        return db;
    }

    private static void setState(SQLiteDatabase db, String id, int state) {
        ContentValues values = new ContentValues();
        values.put("download_state", state);
        db.update("songs", values, "id = ?", new String[]{id});
    }

    /** DownloadService.j is the cancelled-song set the chunk loop polls. */
    private static void addCancelled(String id) {
        try {
            Field field = Class.forName(DOWNLOAD_SERVICE).getField("j");
            Object set = field.get(null);
            if (set instanceof Set) ((Set<String>) set).add(id);
        } catch (Throwable ignored) {
        }
    }

    /**
     * Pause one song. Queued: parked in STATE_PAUSED, never picked up.
     * In-flight: added to Muzo's cancelled set so the chunk loop aborts
     * the transfer, then parked; resume re-queues and the song's
     * transfer restarts (Muzo's downloader does not resume .part files).
     */
    public static void pauseSong(Context context, String id) {
        try {
            clearWaitingFlac(context, id);
            clearRetryCounters(context, id);
            setPausedFlag(context, id, true);
            addCancelled(id);
            SQLiteDatabase db = openDb(context);
            if (db != null) {
                try {
                    setState(db, id, STATE_PAUSED);
                } finally {
                    db.close();
                }
            }
        } catch (Throwable t) {
            Log.w(TAG, "pauseSong failed", t);
        }
    }

    public static void resumeSong(Context context, String id) {
        try {
            clearWaitingFlac(context, id);
            clearRetryCounters(context, id);
            ensureWatcher(context);
            setPausedFlag(context, id, false);
            clearCancelled(id);
            SQLiteDatabase db = openDb(context);
            if (db != null) {
                try {
                    ContentValues values = new ContentValues();
                    values.put("download_state", STATE_QUEUED);
                    values.put("download_bytes", 0);
                    db.update("songs", values, "id = ?", new String[]{id});
                } finally {
                    db.close();
                }
            }
            kickService(context);
        } catch (Throwable t) {
            Log.w(TAG, "resumeSong failed", t);
        }
    }

    public static void cancelSong(Context context, String id) {
        try {
            clearWaitingFlac(context, id);
            clearRetryCounters(context, id);
            setPausedFlag(context, id, false);
            addCancelled(id);
            SQLiteDatabase db = openDb(context);
            if (db != null) {
                try {
                    setState(db, id, 0);
                } finally {
                    db.close();
                }
            }
        } catch (Throwable t) {
            Log.w(TAG, "cancelSong failed", t);
        }
    }

    public static void retrySong(Context context, String id) {
        resumeSong(context, id);
    }

    /** Clear all failed songs (state back to none) from the Center. */
    public static void clearFailed(Context context) {
        try {
            SQLiteDatabase db = openDb(context);
            if (db == null) return;
            try (Cursor cursor = db.query(
                    "songs", new String[]{"id"},
                    "download_state = ?",
                    new String[]{String.valueOf(STATE_FAILED)},
                    null, null, null)) {
                while (cursor.moveToNext()) {
                    clearWaitingFlac(context, cursor.getString(0));
                    clearRetryCounters(context, cursor.getString(0));
                }
            }
            ContentValues values = new ContentValues();
            values.put("download_state", 0);
            db.update("songs", values, "download_state = ?",
                    new String[]{String.valueOf(STATE_FAILED)});
            db.close();
        } catch (Throwable t) {
            Log.w(TAG, "clearFailed failed", t);
        }
    }

    public static void pauseAll(Context context) {
        try {
            SQLiteDatabase db = openDb(context);
            if (db == null) return;
            try (Cursor cursor = db.query(
                    "songs", new String[]{"id"},
                    "download_state IN (?, ?, ?)",
                    new String[]{String.valueOf(STATE_QUEUED),
                            String.valueOf(STATE_DOWNLOADING),
                            String.valueOf(STATE_WAITING_FLAC)},
                    null, null, null)) {
                while (cursor.moveToNext()) {
                    String id = cursor.getString(0);
                    clearWaitingFlac(context, id);
                    setPausedFlag(context, id, true);
                    addCancelled(id);
                    setState(db, id, STATE_PAUSED);
                }
            } finally {
                db.close();
            }
        } catch (Throwable t) {
            Log.w(TAG, "pauseAll failed", t);
        }
    }

    public static void resumeAll(Context context) {
        try {
            SQLiteDatabase db = openDb(context);
            if (db == null) return;
            boolean any = false;
            try (Cursor cursor = db.query(
                    "songs", new String[]{"id"},
                    "download_state = ?",
                    new String[]{String.valueOf(STATE_PAUSED)},
                    null, null, null)) {
                while (cursor.moveToNext()) {
                    String id = cursor.getString(0);
                    setPausedFlag(context, id, false);
                    clearCancelled(id);
                    ContentValues values = new ContentValues();
                    values.put("download_state", STATE_QUEUED);
                    values.put("download_bytes", 0);
                    db.update("songs", values, "id = ?", new String[]{id});
                    any = true;
                }
            } finally {
                db.close();
            }
            if (any) kickService(context);
        } catch (Throwable t) {
            Log.w(TAG, "resumeAll failed", t);
        }
    }

    // ---- Public Music/Muzo export -------------------------------------

    private static int exportCompleted(Context context, SQLiteDatabase db) {
        int remaining = 0;
        SharedPreferences prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        try (Cursor cursor = db.query(
                "songs",
                new String[]{"id", "title", "artist", "album", "download_path"},
                "download_state = ? AND download_path IS NOT NULL",
                new String[]{String.valueOf(STATE_COMPLETED)},
                null, null, null)) {
            while (cursor.moveToNext()) {
                String id = cursor.getString(0);
                if (prefs.getBoolean("exported3_" + id, false)) continue;
                String title = cursor.getString(1);
                String artist = cursor.getString(2);
                String album = cursor.getString(3);
                String path = cursor.getString(4);
                if (path == null) continue;
                File file = new File(path);
                if (!file.isFile() || file.length() == 0) continue;
                if (losslessEnabled
                        && !"flac".equals(cachedSniffExtension(id, file))) {
                    // Hard rule: no lossy file in Music/Muzo. The
                    // song stays for FLAC recovery; its old lossy
                    // export (if any) is replaced only when FLAC lands.
                    continue;
                }
                if (!exportFile(context, id, file, title, artist, album)) {
                    remaining++;
                } else {
                    prefs.edit().putBoolean("exported3_" + id, true).apply();
                }
            }
        } catch (Throwable t) {
            Log.w(TAG, "exportCompleted failed", t);
            remaining++;
        }
        return remaining;
    }

    private static boolean exportFile(
            Context context, String id, File file,
            String title, String artist, String album) {
        // Trust the file bytes, not Muzo's private filename: a FLAC
        // stream whose mime contains "mp4" is saved privately as .m4a,
        // and exporting that name makes other players label lossless
        // audio as AAC. Sniff the container and name the export after
        // what the file actually is.
        String extension = sniffExtension(file);
        String baseName = sanitize(
                (artist != null && !artist.trim().isEmpty() ? artist.trim() + " - " : "")
                        + (title != null && !title.trim().isEmpty() ? title.trim() : file.getName()));
        String displayName = baseName + "." + extension;
        String relativePath = "Music/Muzo";

        try {
            // Dedupe across every name this song may already have in
            // Music/Muzo, including misnamed exports from older
            // versions (.m4a holding FLAC, .webm.oga from MediaStore
            // appending an extension). A same-size row under a wrong
            // name is our own earlier export: remove it and re-export
            // under the correct name instead of leaving a duplicate.
            String[] legacyExtensions =
                    {"flac", "m4a", "mp3", "ogg", "opus", "webm", "webm.oga"};
            for (String legacy : legacyExtensions) {
                String legacyName = baseName + "." + legacy;
                try (Cursor cursor = context.getContentResolver().query(
                        MediaStore.Audio.Media.EXTERNAL_CONTENT_URI,
                        new String[]{MediaStore.Audio.Media._ID,
                                MediaStore.Audio.Media.SIZE},
                        MediaStore.Audio.Media.RELATIVE_PATH + " = ? AND "
                                + MediaStore.Audio.Media.DISPLAY_NAME + " = ? AND "
                                + MediaStore.Audio.Media.IS_PENDING + " = 0",
                        new String[]{relativePath + "/", legacyName},
                        null)) {
                    if (cursor == null || !cursor.moveToFirst()) continue;
                    if (legacyName.equals(displayName)) {
                        recordExportName(context, id, displayName);
                        return true;
                    }
                    long size = cursor.getLong(1);
                    boolean lossyLegacy = "flac".equals(extension)
                            && ("ogg".equals(legacy) || "webm".equals(legacy)
                                    || "webm.oga".equals(legacy)
                                    || "opus".equals(legacy));
                    if (size == file.length() || lossyLegacy) {
                        Uri stale = Uri.withAppendedPath(
                                MediaStore.Audio.Media.EXTERNAL_CONTENT_URI,
                                String.valueOf(cursor.getLong(0)));
                        context.getContentResolver().delete(stale, null, null);
                        Log.i(TAG, "Removed "
                                + (lossyLegacy ? "lossy" : "misnamed")
                                + " export " + legacyName
                                + ", re-exporting as " + displayName);
                    } else {
                        // Different size: not provably our copy of this
                        // download; leave it and skip to avoid duplicates.
                        Log.w(TAG, "Existing " + legacyName + " has different"
                                + " size, skipping export of " + displayName);
                        return true;
                    }
                }
            }

            ContentValues values = new ContentValues();
            values.put(MediaStore.Audio.Media.DISPLAY_NAME, displayName);
            values.put(MediaStore.Audio.Media.MIME_TYPE, mimeOf(extension));
            values.put(MediaStore.Audio.Media.RELATIVE_PATH, relativePath);
            if (title != null) values.put(MediaStore.Audio.Media.TITLE, title);
            if (artist != null) values.put(MediaStore.Audio.Media.ARTIST, artist);
            if (album != null) values.put(MediaStore.Audio.Media.ALBUM, album);
            values.put(MediaStore.Audio.Media.IS_PENDING, 1);

            // Extension and MIME type always agree now (.flac with
            // audio/flac, .ogg with audio/ogg, .m4a with audio/mp4),
            // so MediaStore neither rejects the insert nor appends a
            // second extension like the old .webm + audio/ogg pairing
            // did (.webm.oga).
            Uri uri = context.getContentResolver().insert(
                    MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, values);
            if (uri == null) {
                Log.w(TAG, "MediaStore insert returned null for " + displayName);
                return false;
            }
            File exportSource = file;
            File tagged = null;
            if ("flac".equals(extension)) {
                tagged = tagFlac(context, id, file, title, artist, album);
                if (tagged != null) exportSource = tagged;
            }
            try {
                try (InputStream in = new FileInputStream(exportSource);
                     OutputStream out = context.getContentResolver().openOutputStream(uri)) {
                    if (out == null) throw new IllegalStateException("openOutputStream null");
                    byte[] buffer = new byte[64 * 1024];
                    int read;
                    while ((read = in.read(buffer)) != -1) {
                        out.write(buffer, 0, read);
                    }
                }
                ContentValues done = new ContentValues();
                done.put(MediaStore.Audio.Media.IS_PENDING, 0);
                context.getContentResolver().update(uri, done, null, null);
            } catch (Throwable t) {
                // Remove the pending row so it cannot be mistaken for a
                // finished export (invisible file, never retried).
                try {
                    context.getContentResolver().delete(uri, null, null);
                } catch (Throwable ignored) {
                }
                throw t;
            }
            recordExportName(context, id, displayName);
            Log.i(TAG, "Exported " + displayName + " to " + relativePath
                    + (tagged != null ? " (tagged)" : ""));
            if ("flac".equals(extension) && file.getParentFile() != null) {
                // A lossless retry landed: drop the private lossy copy
                // it replaced so it cannot resurface.
                for (String lossy : new String[]{"webm", "ogg"}) {
                    File sibling = new File(file.getParentFile(), id + "." + lossy);
                    if (sibling.isFile() && !sibling.equals(file)) sibling.delete();
                }
            }
            return true;
        } catch (Throwable t) {
            Log.w(TAG, "exportFile failed for " + displayName, t);
            return false;
        } finally {
            // tagged temp is recreated per export; never keep it
            try {
                File tmp = new File(context.getCacheDir(), "muzo_tagged.flac");
                if (tmp.exists()) tmp.delete();
            } catch (Throwable ignored) {
            }
        }
    }

    private static String cachedSniffExtension(String id, File file) {
        String key = id + "|" + file.getAbsolutePath() + "|"
                + file.length() + "|" + file.lastModified();
        String cached = sniffCache.get(key);
        if (cached != null) return cached;
        String sniffed = sniffExtension(file);
        if (sniffCache.size() > 2000) sniffCache.clear();
        sniffCache.put(key, sniffed);
        return sniffed;
    }

    /**
     * True container of a downloaded file, from its magic bytes.
     * Falls back to the private filename extension when unknown.
     */
    private static String sniffExtension(File file) {
        byte[] head = new byte[64 * 1024];
        int length = 0;
        try (InputStream in = new FileInputStream(file)) {
            int read;
            while (length < head.length
                    && (read = in.read(head, length, head.length - length)) != -1) {
                length += read;
            }
        } catch (Throwable t) {
            Log.w(TAG, "sniff failed for " + file.getName(), t);
        }
        if (length >= 4) {
            // Raw FLAC stream.
            if (startsWith(head, "fLaC")) return "flac";
            // Ogg container (Opus/Vorbis). Exported as .ogg so the
            // name matches the audio/ogg MIME type MediaStore accepts;
            // .opus/.webm names make it append a second extension.
            if (startsWith(head, "OggS")) return "ogg";
            // EBML: WebM/Matroska, here always Opus audio from YouTube.
            // Same .ogg export naming as above; players sniff the
            // Opus stream inside.
            if ((head[0] & 0xFF) == 0x1A && (head[1] & 0xFF) == 0x45
                    && (head[2] & 0xFF) == 0xDF && (head[3] & 0xFF) == 0xA3) {
                return "ogg";
            }
            // MP3 with ID3 tag, or bare MPEG frame sync.
            if (startsWith(head, "ID3")) return "mp3";
            if ((head[0] & 0xFF) == 0xFF && (head[1] & 0xE0) == 0xE0) return "mp3";
        }
        if (length >= 12 && regionMatches(head, 4, "ftyp")) {
            // MP4 container. Muzo's lossless stream can arrive as
            // FLAC-in-MP4 (mime contains "mp4", hence the private
            // .m4a name): an fLaC sample entry in the header boxes
            // means the audio is FLAC, so export it as .flac.
            if (indexOf(head, length, "fLaC") >= 0) return "flac";
            return "m4a";
        }
        String fallback = extensionOf(file.getName());
        return "webm".equals(fallback) ? "ogg" : fallback;
    }

    private static boolean startsWith(byte[] data, String prefix) {
        return regionMatches(data, 0, prefix);
    }

    private static boolean regionMatches(byte[] data, int offset, String text) {
        if (data.length < offset + text.length()) return false;
        for (int i = 0; i < text.length(); i++) {
            if (data[offset + i] != (byte) text.charAt(i)) return false;
        }
        return true;
    }

    private static int indexOf(byte[] data, int length, String text) {
        outer:
        for (int i = 0; i + text.length() <= length; i++) {
            for (int j = 0; j < text.length(); j++) {
                if (data[i + j] != (byte) text.charAt(j)) continue outer;
            }
            return i;
        }
        return -1;
    }

    private static String extensionOf(String name) {
        int dot = name.lastIndexOf('.');
        return dot >= 0 && dot < name.length() - 1
                ? name.substring(dot + 1).toLowerCase()
                : "m4a";
    }

    private static String mimeOf(String extension) {
        switch (extension) {
            case "mp3":
                return "audio/mpeg";
            case "ogg":
            case "opus":
            case "webm":
                // MediaStore Audio rejects "audio/webm" (Unsupported
                // MIME type) even though the file is Opus audio, and
                // appends ".oga" when the display name extension does
                // not match the MIME type. Exports are therefore named
                // .ogg with audio/ogg; scanners/players sniff the
                // Opus stream, so the file still plays.
                return "audio/ogg";
            case "flac":
                return "audio/flac";
            case "m4a":
            default:
                return "audio/mp4";
        }
    }


    // ---- FLAC tagging -------------------------------------------------
    // Muzo downloads carry no embedded metadata, so exported files show
    // as "Unknown Artist" with no cover in other players. Muzo itself
    // caches everything needed next to the download: artwork at
    // files/downloads/artwork/<id>.jpg and lyrics at
    // files/downloads/lyrics/<id>.json ({"plain":..., "lines":
    // [{"time":ms,"text":...}]}). Rewrite the FLAC metadata blocks
    // with a Vorbis comment + PICTURE block, audio frames untouched.
    // Any failure returns null and the export proceeds untagged.

    private static File tagFlac(
            Context context, String id, File file,
            String title, String artist, String album) {
        try {
            byte[] head = new byte[4];
            try (InputStream in = new FileInputStream(file)) {
                if (in.read(head) != 4 || !startsWith(head, "fLaC")) {
                    // FLAC-in-MP4 or unknown container: do not touch.
                    return null;
                }
            }
            List<byte[]> keptBlocks = new ArrayList<>();
            long audioOffset;
            try (InputStream in = new FileInputStream(file)) {
                byte[] magic = new byte[4];
                if (in.read(magic) != 4) return null;
                long offset = 4;
                boolean last = false;
                while (!last) {
                    byte[] header = new byte[4];
                    if (readFully(in, header) != 4) return null;
                    last = (header[0] & 0x80) != 0;
                    int type = header[0] & 0x7F;
                    int length = ((header[1] & 0xFF) << 16)
                            | ((header[2] & 0xFF) << 8) | (header[3] & 0xFF);
                    if (length < 0 || length > 64 * 1024 * 1024) return null;
                    byte[] body = new byte[length];
                    if (readFully(in, body) != length) return null;
                    offset += 4L + length;
                    // Drop old comment/picture/padding; keep STREAMINFO
                    // and everything else (seektable, cuesheet, ...).
                    if (type != 1 && type != 4 && type != 6) {
                        keptBlocks.add(body);
                        keptBlocks.add(new byte[]{(byte) type});
                    }
                }
                audioOffset = offset;
            }
            if (keptBlocks.isEmpty()) return null;

            List<String> comments = new ArrayList<>();
            if (title != null && !title.trim().isEmpty()) {
                comments.add("TITLE=" + title.trim());
            }
            if (artist != null && !artist.trim().isEmpty()) {
                comments.add("ARTIST=" + artist.trim());
            }
            if (album != null && !album.trim().isEmpty()) {
                comments.add("ALBUM=" + album.trim());
            }
            String lyrics = readLyrics(context, id);
            if (lyrics != null && !lyrics.trim().isEmpty()) {
                comments.add("LYRICS=" + lyrics);
                comments.add("UNSYNCEDLYRICS=" + lyrics);
            }
            byte[] picture = readPictureBlock(context, id);
            if (comments.isEmpty() && picture == null) return null;

            File tmp = new File(context.getCacheDir(), "muzo_tagged.flac");
            try (OutputStream out = new FileOutputStream(tmp)) {
                out.write(new byte[]{'f', 'L', 'a', 'C'});
                // Kept blocks first (STREAMINFO must stay first).
                for (int i = 0; i < keptBlocks.size(); i += 2) {
                    writeBlock(out, keptBlocks.get(i + 1)[0], keptBlocks.get(i), false);
                }
                if (!comments.isEmpty()) {
                    writeBlock(out, 4, vorbisComment(comments), picture == null);
                }
                if (picture != null) {
                    writeBlock(out, 6, picture, false);
                }
                writeBlock(out, 1, new byte[4096], true);
                try (InputStream in = new FileInputStream(file)) {
                    skipFully(in, audioOffset);
                    byte[] buffer = new byte[64 * 1024];
                    int read;
                    while ((read = in.read(buffer)) != -1) {
                        out.write(buffer, 0, read);
                    }
                }
            }
            if (!validateFlac(tmp)) {
                tmp.delete();
                return null;
            }
            return tmp;
        } catch (Throwable t) {
            Log.w(TAG, "tagFlac failed, exporting untagged", t);
            return null;
        }
    }

    private static byte[] vorbisComment(List<String> comments) throws Exception {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        byte[] vendor = "Muzo".getBytes(StandardCharsets.UTF_8);
        writeLe32(out, vendor.length);
        out.write(vendor);
        writeLe32(out, comments.size());
        for (String comment : comments) {
            byte[] bytes = comment.getBytes(StandardCharsets.UTF_8);
            writeLe32(out, bytes.length);
            out.write(bytes);
        }
        return out.toByteArray();
    }

    private static byte[] readPictureBlock(Context context, String id) {
        try {
            File art = new File(context.getFilesDir(),
                    "downloads/artwork/" + id + ".jpg");
            if (!art.isFile() || art.length() == 0 || art.length() > 8 * 1024 * 1024) {
                return null;
            }
            byte[] image = readAll(art);
            String mime = "image/jpeg";
            if (image.length >= 8 && (image[0] & 0xFF) == 0x89
                    && image[1] == 'P' && image[2] == 'N' && image[3] == 'G') {
                mime = "image/png";
            }
            android.graphics.BitmapFactory.Options options =
                    new android.graphics.BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            android.graphics.BitmapFactory.decodeByteArray(image, 0, image.length, options);
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            writeBe32(out, 3); // front cover
            byte[] mimeBytes = mime.getBytes(StandardCharsets.UTF_8);
            writeBe32(out, mimeBytes.length);
            out.write(mimeBytes);
            writeBe32(out, 0); // description
            writeBe32(out, Math.max(options.outWidth, 0));
            writeBe32(out, Math.max(options.outHeight, 0));
            writeBe32(out, 24); // colour depth
            writeBe32(out, 0); // colours used
            writeBe32(out, image.length);
            out.write(image);
            return out.toByteArray();
        } catch (Throwable t) {
            Log.w(TAG, "readPictureBlock failed", t);
            return null;
        }
    }

    private static String readLyrics(Context context, String id) {
        try {
            File lyricsFile = new File(context.getFilesDir(),
                    "downloads/lyrics/" + id + ".json");
            if (!lyricsFile.isFile() || lyricsFile.length() == 0) return null;
            org.json.JSONObject json = new org.json.JSONObject(
                    new String(readAll(lyricsFile), StandardCharsets.UTF_8));
            org.json.JSONArray lines = json.optJSONArray("lines");
            if (lines != null && lines.length() > 0) {
                StringBuilder lrc = new StringBuilder();
                for (int i = 0; i < lines.length(); i++) {
                    org.json.JSONObject line = lines.optJSONObject(i);
                    if (line == null) continue;
                    long time = line.optLong("time", -1);
                    String text = line.optString("text", "");
                    if (time >= 0) {
                        long minutes = time / 60000;
                        long seconds = (time % 60000) / 1000;
                        long centis = (time % 1000) / 10;
                        lrc.append(String.format(
                                "[%02d:%02d.%02d]", minutes, seconds, centis));
                    }
                    lrc.append(text).append('\n');
                }
                if (lrc.length() > 0) return lrc.toString();
            }
            String plain = json.optString("plain", "");
            return plain.isEmpty() ? null : plain;
        } catch (Throwable t) {
            Log.w(TAG, "readLyrics failed", t);
            return null;
        }
    }

    private static boolean validateFlac(File file) {
        try (InputStream in = new FileInputStream(file)) {
            byte[] magic = new byte[4];
            if (readFully(in, magic) != 4 || !startsWith(magic, "fLaC")) return false;
            boolean last = false;
            boolean first = true;
            while (!last) {
                byte[] header = new byte[4];
                if (readFully(in, header) != 4) return false;
                last = (header[0] & 0x80) != 0;
                int type = header[0] & 0x7F;
                if (first && type != 0) return false; // STREAMINFO first
                first = false;
                int length = ((header[1] & 0xFF) << 16)
                        | ((header[2] & 0xFF) << 8) | (header[3] & 0xFF);
                skipFully(in, length);
            }
            return in.read() != -1; // audio frames follow
        } catch (Throwable t) {
            return false;
        }
    }

    private static void writeBlock(
            OutputStream out, int type, byte[] body, boolean last) throws Exception {
        out.write((last ? 0x80 : 0) | (type & 0x7F));
        out.write((body.length >> 16) & 0xFF);
        out.write((body.length >> 8) & 0xFF);
        out.write(body.length & 0xFF);
        out.write(body);
    }

    private static void writeLe32(ByteArrayOutputStream out, int value) {
        out.write(value & 0xFF);
        out.write((value >> 8) & 0xFF);
        out.write((value >> 16) & 0xFF);
        out.write((value >> 24) & 0xFF);
    }

    private static void writeBe32(ByteArrayOutputStream out, int value) {
        out.write((value >> 24) & 0xFF);
        out.write((value >> 16) & 0xFF);
        out.write((value >> 8) & 0xFF);
        out.write(value & 0xFF);
    }

    private static byte[] readAll(File file) throws Exception {
        try (InputStream in = new FileInputStream(file);
             ByteArrayOutputStream out = new ByteArrayOutputStream()) {
            byte[] buffer = new byte[64 * 1024];
            int read;
            while ((read = in.read(buffer)) != -1) out.write(buffer, 0, read);
            return out.toByteArray();
        }
    }

    private static int readFully(InputStream in, byte[] buffer) throws Exception {
        int total = 0;
        while (total < buffer.length) {
            int read = in.read(buffer, total, buffer.length - total);
            if (read == -1) break;
            total += read;
        }
        return total;
    }

    private static void skipFully(InputStream in, long count) throws Exception {
        long remaining = count;
        while (remaining > 0) {
            long skipped = in.skip(remaining);
            if (skipped <= 0) {
                if (in.read() == -1) break;
                skipped = 1;
            }
            remaining -= skipped;
        }
    }

    private static String sanitize(String name) {
        String cleaned = name.replaceAll("[\\\\/:*?\"<>|]", "_").trim();
        if (cleaned.length() > 120) cleaned = cleaned.substring(0, 120).trim();
        return cleaned.isEmpty() ? "song" : cleaned;
    }
}

