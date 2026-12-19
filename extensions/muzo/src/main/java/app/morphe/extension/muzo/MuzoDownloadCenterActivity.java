/*
 * Copyright (C) 2026 piko <https://github.com/crimera/piko>
 *
 * See the included NOTICE file for GPLv3 §7(b) terms that apply to this code.
 */

package app.morphe.extension.muzo;

import android.app.Activity;
import android.content.ContentUris;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Color;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.provider.MediaStore;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * Download Center page added by the Download center patch.
 *
 * Entry points: a second launcher icon ("Download Center") and tapping
 * the download foreground notification. Three tabs over Muzo's own
 * carmen.db songs table, so history survives restarts:
 *  - Downloading: queued/downloading/paused with progress, speed,
 *    per-song pause/resume/cancel and pause-all/resume-all.
 *  - Downloaded: full completed history with format, size, date and
 *    the exported Music/Muzo name; tap plays the exported file,
 *    Delete removes the public export.
 *  - Failed: failed songs with retry.
 *
 * Pause semantics live in MuzoDownloads: queued songs move to a paused
 * state the queue loop never picks up; pausing the in-flight song
 * aborts its transfer through Muzo's own cancelled set, and resume
 * re-queues it (the transfer restarts that song; the .part file is
 * kept but Muzo's chunk downloader does not resume from it).
 */
public final class MuzoDownloadCenterActivity extends Activity {

    private static final int TAB_DOWNLOADING = 0;
    private static final int TAB_DOWNLOADED = 1;
    private static final int TAB_FAILED = 2;

    private static final int BG = Color.rgb(18, 18, 20);
    private static final int CARD = Color.rgb(32, 32, 36);
    private static final int TEXT = Color.WHITE;
    private static final int MUTED = Color.rgb(170, 170, 178);
    private static final int ACCENT = Color.rgb(124, 77, 255);

    private final Handler handler = new Handler(Looper.getMainLooper());
    private final List<Row> rows = new ArrayList<>();
    private final Map<String, long[]> speedSamples = new HashMap<>();
    private int tab = TAB_DOWNLOADING;
    private TextView summaryView;
    private Button[] tabButtons;
    private RowAdapter adapter;
    private boolean running;

    private static final class Row {
        String id;
        String title;
        String artist;
        String album;
        int state;
        long bytes;
        long total;
        String path;
        long cachedAt;
        String exportName;
        long speedBps;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(BG);
        int pad = dp(16);
        root.setPadding(pad, pad, pad, pad);

        TextView title = new TextView(this);
        title.setText("Download Center");
        title.setTextColor(TEXT);
        title.setTextSize(24);
        title.setTypeface(Typeface.DEFAULT_BOLD);
        root.addView(title);

        summaryView = new TextView(this);
        summaryView.setTextColor(MUTED);
        summaryView.setTextSize(14);
        summaryView.setPadding(0, dp(4), 0, dp(12));
        root.addView(summaryView);

        LinearLayout tabs = new LinearLayout(this);
        tabs.setOrientation(LinearLayout.HORIZONTAL);
        tabButtons = new Button[3];
        String[] labels = {"Downloading", "Downloaded", "Failed"};
        for (int i = 0; i < 3; i++) {
            final int index = i;
            Button button = new Button(this);
            button.setText(labels[i]);
            button.setAllCaps(false);
            button.setOnClickListener(v -> {
                tab = index;
                refresh();
            });
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                    0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f);
            tabs.addView(button, params);
            tabButtons[i] = button;
        }
        root.addView(tabs);

        LinearLayout bulk = new LinearLayout(this);
        bulk.setOrientation(LinearLayout.HORIZONTAL);
        Button pauseAll = new Button(this);
        pauseAll.setText("Pause all");
        pauseAll.setAllCaps(false);
        pauseAll.setOnClickListener(v -> {
            MuzoDownloads.pauseAll(this);
            refresh();
        });
        Button resumeAll = new Button(this);
        resumeAll.setText("Resume all");
        resumeAll.setAllCaps(false);
        resumeAll.setOnClickListener(v -> {
            MuzoDownloads.resumeAll(this);
            refresh();
        });
        bulk.addView(pauseAll, new LinearLayout.LayoutParams(
                0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
        bulk.addView(resumeAll, new LinearLayout.LayoutParams(
                0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
        root.addView(bulk);

        ListView list = new ListView(this);
        list.setDividerHeight(dp(8));
        list.setDivider(null);
        adapter = new RowAdapter();
        list.setAdapter(adapter);
        root.addView(list, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f));

        setContentView(root);
    }

    @Override
    protected void onResume() {
        super.onResume();
        running = true;
        refresh();
        handler.postDelayed(this::tick, 1000L);
    }

    @Override
    protected void onPause() {
        running = false;
        handler.removeCallbacksAndMessages(null);
        super.onPause();
    }

    private void tick() {
        if (!running) return;
        refresh();
        handler.postDelayed(this::tick, 1000L);
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }

    private void refresh() {
        for (int i = 0; i < tabButtons.length; i++) {
            tabButtons[i].setTextColor(i == tab ? ACCENT : TEXT);
        }
        List<Row> all = loadRows();
        int downloading = 0;
        int downloaded = 0;
        int failed = 0;
        long totalSize = 0;
        rows.clear();
        for (Row row : all) {
            if (row.state == 1 || row.state == 2 || row.state == MuzoDownloads.STATE_PAUSED) {
                downloading++;
                if (tab == TAB_DOWNLOADING) rows.add(row);
            } else if (row.state == 3) {
                downloaded++;
                if (row.path != null) {
                    File file = new File(row.path);
                    if (file.isFile()) totalSize += file.length();
                }
                if (tab == TAB_DOWNLOADED) rows.add(row);
            } else if (row.state == 4) {
                failed++;
                if (tab == TAB_FAILED) rows.add(row);
            }
        }
        summaryView.setText("Downloading " + downloading
                + "  ·  Downloaded " + downloaded
                + "  ·  Failed " + failed
                + "  ·  " + formatSize(totalSize));
        adapter.notifyDataSetChanged();
    }

    private List<Row> loadRows() {
        List<Row> result = new ArrayList<>();
        SharedPreferences prefs = getSharedPreferences(
                "muzo_downloads_patch", MODE_PRIVATE);
        SQLiteDatabase db = null;
        try {
            File dbFile = getDatabasePath("carmen.db");
            if (!dbFile.exists()) return result;
            db = SQLiteDatabase.openDatabase(
                    dbFile.getAbsolutePath(), null,
                    SQLiteDatabase.OPEN_READONLY);
            try (Cursor cursor = db.query(
                    "songs",
                    new String[]{"id", "title", "artist", "album",
                            "download_state", "download_bytes",
                            "total_bytes", "download_path", "cached_at"},
                    "download_state != 0", null, null, null,
                    "cached_at DESC")) {
                long now = System.currentTimeMillis();
                while (cursor.moveToNext()) {
                    Row row = new Row();
                    row.id = cursor.getString(0);
                    row.title = cursor.getString(1);
                    row.artist = cursor.getString(2);
                    row.album = cursor.getString(3);
                    row.state = cursor.getInt(4);
                    row.bytes = cursor.getLong(5);
                    row.total = cursor.getLong(6);
                    row.path = cursor.getString(7);
                    row.cachedAt = cursor.getLong(8);
                    row.exportName = prefs.getString(
                            "exported_name_" + row.id, null);
                    if (row.state == 2) {
                        long[] sample = speedSamples.get(row.id);
                        if (sample != null && now > sample[1]) {
                            row.speedBps = Math.max(0,
                                    (row.bytes - sample[0]) * 1000L
                                            / (now - sample[1]));
                        }
                        speedSamples.put(row.id,
                                new long[]{row.bytes, now});
                    }
                    result.add(row);
                }
            }
        } catch (Throwable ignored) {
        } finally {
            if (db != null) {
                try {
                    db.close();
                } catch (Throwable ignored) {
                }
            }
        }
        return result;
    }

    private String formatSize(long bytes) {
        if (bytes < 1024) return bytes + " B";
        if (bytes < 1024 * 1024) {
            return String.format(Locale.US, "%.1f KB", bytes / 1024.0);
        }
        if (bytes < 1024L * 1024 * 1024) {
            return String.format(Locale.US, "%.1f MB",
                    bytes / (1024.0 * 1024));
        }
        return String.format(Locale.US, "%.2f GB",
                bytes / (1024.0 * 1024 * 1024));
    }

    private String formatOf(Row row) {
        String name = row.exportName != null ? row.exportName : row.path;
        if (name == null) return "";
        String lower = name.toLowerCase(Locale.US);
        if (lower.endsWith(".flac")) return "FLAC lossless";
        if (lower.endsWith(".m4a")) return "M4A";
        if (lower.endsWith(".mp3")) return "MP3";
        if (lower.endsWith(".ogg") || lower.endsWith(".webm")
                || lower.endsWith(".opus")) return "Lossy";
        return "";
    }

    private void playExport(Row row) {
        try {
            Uri uri = null;
            if (row.exportName != null) {
                try (Cursor cursor = getContentResolver().query(
                        MediaStore.Audio.Media.EXTERNAL_CONTENT_URI,
                        new String[]{MediaStore.Audio.Media._ID},
                        MediaStore.Audio.Media.RELATIVE_PATH + " = ? AND "
                                + MediaStore.Audio.Media.DISPLAY_NAME + " = ?",
                        new String[]{"Music/Muzo/", row.exportName},
                        null)) {
                    if (cursor != null && cursor.moveToFirst()) {
                        uri = ContentUris.withAppendedId(
                                MediaStore.Audio.Media.EXTERNAL_CONTENT_URI,
                                cursor.getLong(0));
                    }
                }
            }
            if (uri == null) {
                Toast.makeText(this,
                        "Export not found in Music/Muzo yet",
                        Toast.LENGTH_SHORT).show();
                return;
            }
            Intent intent = new Intent(Intent.ACTION_VIEW);
            intent.setDataAndType(uri, "audio/*");
            intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
            startActivity(intent);
        } catch (Throwable t) {
            Toast.makeText(this, "No player found",
                    Toast.LENGTH_SHORT).show();
        }
    }

    private void deleteExport(Row row) {
        try {
            if (row.exportName != null) {
                try (Cursor cursor = getContentResolver().query(
                        MediaStore.Audio.Media.EXTERNAL_CONTENT_URI,
                        new String[]{MediaStore.Audio.Media._ID},
                        MediaStore.Audio.Media.RELATIVE_PATH + " = ? AND "
                                + MediaStore.Audio.Media.DISPLAY_NAME + " = ?",
                        new String[]{"Music/Muzo/", row.exportName},
                        null)) {
                    if (cursor != null && cursor.moveToFirst()) {
                        getContentResolver().delete(
                                ContentUris.withAppendedId(
                                        MediaStore.Audio.Media
                                                .EXTERNAL_CONTENT_URI,
                                        cursor.getLong(0)),
                                null, null);
                    }
                }
            }
            // Keep exported3_ set so the watcher does not re-export it;
            // only the public copy is removed, Muzo's download stays.
            Toast.makeText(this, "Removed from Music/Muzo",
                    Toast.LENGTH_SHORT).show();
        } catch (Throwable t) {
            Toast.makeText(this, "Delete failed",
                    Toast.LENGTH_SHORT).show();
        }
        refresh();
    }

    private final class RowAdapter extends BaseAdapter {
        @Override
        public int getCount() {
            return rows.size();
        }

        @Override
        public Object getItem(int position) {
            return rows.get(position);
        }

        @Override
        public long getItemId(int position) {
            return position;
        }

        @Override
        public View getView(int position, View convertView,
                            ViewGroup parent) {
            Row row = rows.get(position);
            LinearLayout card = new LinearLayout(
                    MuzoDownloadCenterActivity.this);
            card.setOrientation(LinearLayout.VERTICAL);
            card.setBackgroundColor(CARD);
            int pad = dp(12);
            card.setPadding(pad, pad, pad, pad);

            TextView title = new TextView(MuzoDownloadCenterActivity.this);
            title.setText(row.title != null ? row.title : row.id);
            title.setTextColor(TEXT);
            title.setTextSize(16);
            title.setTypeface(Typeface.DEFAULT_BOLD);
            card.addView(title);

            TextView sub = new TextView(MuzoDownloadCenterActivity.this);
            String artistAlbum = (row.artist != null ? row.artist : "")
                    + (row.album != null && !row.album.isEmpty()
                            ? " · " + row.album : "");
            sub.setText(artistAlbum);
            sub.setTextColor(MUTED);
            sub.setTextSize(13);
            card.addView(sub);

            TextView status = new TextView(MuzoDownloadCenterActivity.this);
            status.setTextColor(MUTED);
            status.setTextSize(13);
            status.setPadding(0, dp(4), 0, dp(4));
            card.addView(status);

            if (row.state == 1 || row.state == 2
                    || row.state == MuzoDownloads.STATE_PAUSED) {
                ProgressBar bar = new ProgressBar(
                        MuzoDownloadCenterActivity.this, null,
                        android.R.attr.progressBarStyleHorizontal);
                bar.setMax(100);
                int percent = row.total > 0
                        ? (int) Math.min(100, row.bytes * 100 / row.total)
                        : 0;
                bar.setProgress(percent);
                card.addView(bar);
                String label = row.state == MuzoDownloads.STATE_PAUSED
                        ? "Paused"
                        : row.state == 2 ? "Downloading" : "Queued";
                status.setText(label + " · " + percent + "% · "
                        + formatSize(row.bytes)
                        + (row.total > 0
                                ? " / " + formatSize(row.total) : "")
                        + (row.speedBps > 0
                                ? " · " + formatSize(row.speedBps) + "/s"
                                : ""));
            } else if (row.state == 3) {
                long size = 0;
                long date = row.cachedAt;
                if (row.path != null) {
                    File file = new File(row.path);
                    if (file.isFile()) {
                        size = file.length();
                        if (date <= 0) date = file.lastModified();
                    }
                }
                String dateText = date > 0
                        ? new SimpleDateFormat("dd MMM yyyy, HH:mm",
                                Locale.US).format(new Date(date))
                        : "";
                status.setText(formatOf(row) + " · " + formatSize(size)
                        + (dateText.isEmpty() ? "" : " · " + dateText)
                        + (row.exportName != null
                                ? "\nMusic/Muzo/" + row.exportName : ""));
                card.setOnClickListener(v -> playExport(row));
            } else if (row.state == 4) {
                status.setText("Failed · tap Retry");
            }

            LinearLayout actions = new LinearLayout(
                    MuzoDownloadCenterActivity.this);
            actions.setOrientation(LinearLayout.HORIZONTAL);
            actions.setGravity(Gravity.END);
            if (row.state == 1 || row.state == 2) {
                actions.addView(actionButton("Pause", v -> {
                    MuzoDownloads.pauseSong(
                            MuzoDownloadCenterActivity.this, row.id);
                    refresh();
                }));
            }
            if (row.state == MuzoDownloads.STATE_PAUSED) {
                actions.addView(actionButton("Resume", v -> {
                    MuzoDownloads.resumeSong(
                            MuzoDownloadCenterActivity.this, row.id);
                    refresh();
                }));
            }
            if (row.state == 1 || row.state == 2
                    || row.state == MuzoDownloads.STATE_PAUSED) {
                actions.addView(actionButton("Cancel", v -> {
                    MuzoDownloads.cancelSong(
                            MuzoDownloadCenterActivity.this, row.id);
                    refresh();
                }));
            }
            if (row.state == 4) {
                actions.addView(actionButton("Retry", v -> {
                    MuzoDownloads.retrySong(
                            MuzoDownloadCenterActivity.this, row.id);
                    refresh();
                }));
            }
            if (row.state == 3) {
                actions.addView(actionButton("Play", v -> playExport(row)));
                actions.addView(actionButton("Delete export",
                        v -> deleteExport(row)));
            }
            if (actions.getChildCount() > 0) card.addView(actions);
            return card;
        }

        private Button actionButton(String label,
                                    View.OnClickListener listener) {
            Button button = new Button(MuzoDownloadCenterActivity.this);
            button.setText(label);
            button.setAllCaps(false);
            button.setTextColor(ACCENT);
            button.setOnClickListener(listener);
            return button;
        }
    }
}
