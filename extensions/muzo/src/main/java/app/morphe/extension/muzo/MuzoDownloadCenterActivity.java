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
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.Outline;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.provider.MediaStore;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.BaseAdapter;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/**
 * Download Center page added by the Download center patch, styled to
 * match Muzo (light background, large bold title, glassy rounded
 * cards, pill buttons).
 *
 * Entry points: profile menu "Download Center" row, second launcher
 * icon, and tapping the download foreground notification.
 *  - Downloading: queued/downloading/paused/waiting-for-FLAC with
 *    progress, speed, next FLAC retry time, pause/resume/cancel.
 *  - Downloaded: full history grouped by album, artwork, FLAC badge,
 *    search, sort (date/size/name), tap plays, multi-select delete.
 *  - Failed: retry, clear failed, multi-select retry.
 * Long-press a row to multi-select.
 */
public final class MuzoDownloadCenterActivity extends Activity {

    private static final int TAB_DOWNLOADING = 0;
    private static final int TAB_DOWNLOADED = 1;
    private static final int TAB_FAILED = 2;

    // Muzo light UI palette (from the app screenshots).
    private static final int BG = Color.rgb(244, 244, 247);
    private static final int CARD = Color.WHITE;
    private static final int TEXT = Color.rgb(17, 17, 20);
    private static final int MUTED = Color.rgb(110, 110, 120);
    private static final int PILL = Color.rgb(232, 232, 238);
    private static final int ACCENT = Color.rgb(20, 20, 24);
    private static final int FLAC_BG = Color.rgb(220, 242, 228);
    private static final int FLAC_TEXT = Color.rgb(18, 110, 55);
    private static final int WAIT_BG = Color.rgb(255, 240, 214);
    private static final int WAIT_TEXT = Color.rgb(150, 95, 0);

    private static final int SORT_DATE = 0;
    private static final int SORT_SIZE = 1;
    private static final int SORT_NAME = 2;

    private final Handler handler = new Handler(Looper.getMainLooper());
    private final List<Object> items = new ArrayList<>(); // Row or String header
    private final Map<String, long[]> speedSamples = new HashMap<>();
    private final Map<String, Bitmap> artCache = new HashMap<>();
    private final Set<String> selected = new HashSet<>();
    private int tab = TAB_DOWNLOADING;
    private int sort = SORT_DATE;
    private String query = "";
    private TextView summaryView;
    private TextView emptyView;
    private LinearLayout selectionBar;
    private TextView selectionLabel;
    private TextView[] tabButtons;
    private TextView[] sortButtons;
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
        long fileSize;
        long retryDueAt;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(BG);
        int pad = dp(20);
        root.setPadding(pad, dp(28), pad, dp(12));

        TextView title = new TextView(this);
        title.setText("Download Center");
        title.setTextColor(TEXT);
        title.setTextSize(34);
        title.setTypeface(Typeface.DEFAULT_BOLD);
        root.addView(title);

        summaryView = new TextView(this);
        summaryView.setTextColor(MUTED);
        summaryView.setTextSize(14);
        summaryView.setPadding(0, dp(4), 0, dp(14));
        root.addView(summaryView);

        // Search pill.
        EditText search = new EditText(this);
        search.setHint("Search downloads");
        search.setSingleLine(true);
        search.setTextColor(TEXT);
        search.setHintTextColor(MUTED);
        search.setTextSize(15);
        search.setBackground(pill(PILL, 28));
        search.setPadding(dp(18), dp(10), dp(18), dp(10));
        search.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int a, int b, int c) {}
            @Override public void onTextChanged(CharSequence s, int a, int b, int c) {
                query = s.toString().trim().toLowerCase(Locale.US);
                refresh();
            }
            @Override public void afterTextChanged(Editable s) {}
        });
        root.addView(search);

        // Tabs as pills.
        LinearLayout tabs = new LinearLayout(this);
        tabs.setOrientation(LinearLayout.HORIZONTAL);
        tabs.setPadding(0, dp(12), 0, dp(8));
        tabButtons = new TextView[3];
        String[] labels = {"Downloading", "Downloaded", "Failed"};
        for (int i = 0; i < 3; i++) {
            final int index = i;
            TextView button = pillButton(labels[i], v -> {
                tab = index;
                selected.clear();
                refresh();
            });
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                    0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f);
            params.setMargins(i == 0 ? 0 : dp(6), 0, 0, 0);
            tabs.addView(button, params);
            tabButtons[i] = button;
        }
        root.addView(tabs);

        // Bulk + sort row.
        LinearLayout bulk = new LinearLayout(this);
        bulk.setOrientation(LinearLayout.HORIZONTAL);
        bulk.setGravity(Gravity.CENTER_VERTICAL);
        bulk.addView(smallPill("Pause all", v -> {
            MuzoDownloads.pauseAll(this);
            refresh();
        }));
        bulk.addView(smallPill("Resume all", v -> {
            MuzoDownloads.resumeAll(this);
            refresh();
        }));
        bulk.addView(smallPill("Clear failed", v -> {
            MuzoDownloads.clearFailed(this);
            refresh();
        }));
        root.addView(bulk);

        LinearLayout sortRow = new LinearLayout(this);
        sortRow.setOrientation(LinearLayout.HORIZONTAL);
        sortRow.setGravity(Gravity.CENTER_VERTICAL);
        sortRow.setPadding(0, dp(8), 0, dp(4));
        TextView sortLabel = new TextView(this);
        sortLabel.setText("Sort");
        sortLabel.setTextColor(MUTED);
        sortLabel.setTextSize(13);
        sortRow.addView(sortLabel);
        sortButtons = new TextView[3];
        String[] sortLabels = {"Date", "Size", "Name"};
        for (int i = 0; i < 3; i++) {
            final int index = i;
            TextView button = smallPill(sortLabels[i], v -> {
                sort = index;
                refresh();
            });
            sortRow.addView(button);
            sortButtons[i] = button;
        }
        root.addView(sortRow);

        // Multi-select bar (hidden until long-press selects).
        selectionBar = new LinearLayout(this);
        selectionBar.setOrientation(LinearLayout.HORIZONTAL);
        selectionBar.setGravity(Gravity.CENTER_VERTICAL);
        selectionBar.setBackground(pill(ACCENT, 24));
        selectionBar.setPadding(dp(16), dp(8), dp(8), dp(8));
        selectionLabel = new TextView(this);
        selectionLabel.setTextColor(Color.WHITE);
        selectionLabel.setTextSize(14);
        selectionLabel.setTypeface(Typeface.DEFAULT_BOLD);
        selectionBar.addView(selectionLabel, new LinearLayout.LayoutParams(
                0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
        selectionBar.addView(darkPill("Retry", v -> {
            for (String id : new ArrayList<>(selected)) {
                MuzoDownloads.retrySong(this, id);
            }
            selected.clear();
            refresh();
        }));
        selectionBar.addView(darkPill("Delete", v -> {
            for (Row row : currentRows()) {
                if (selected.contains(row.id)) deleteExport(row, false);
            }
            selected.clear();
            refresh();
        }));
        selectionBar.addView(darkPill("Done", v -> {
            selected.clear();
            refresh();
        }));
        selectionBar.setVisibility(View.GONE);
        LinearLayout.LayoutParams selParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT);
        selParams.setMargins(0, dp(6), 0, dp(6));
        root.addView(selectionBar, selParams);

        emptyView = new TextView(this);
        emptyView.setTextColor(MUTED);
        emptyView.setTextSize(15);
        emptyView.setGravity(Gravity.CENTER);
        emptyView.setPadding(dp(24), dp(48), dp(24), dp(24));
        root.addView(emptyView);

        ListView list = new ListView(this);
        list.setDividerHeight(dp(10));
        list.setDivider(null);
        list.setClipToPadding(false);
        adapter = new RowAdapter();
        list.setAdapter(adapter);
        root.addView(list, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f));

        setContentView(root);
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Revive the download watcher: after a process kill, songs
        // waiting for FLAC (and deferred retries) have nothing
        // running to re-queue them, and stock app-open only kicks
        // DownloadService for queued/downloading songs. Opening the
        // Center must restart that machinery, not just display it.
        MuzoDownloads.onDownloadCenterOpened(this);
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

    private GradientDrawable pill(int color, int radiusDp) {
        GradientDrawable drawable = new GradientDrawable();
        drawable.setColor(color);
        drawable.setCornerRadius(dp(radiusDp));
        return drawable;
    }

    private TextView pillButton(String label, View.OnClickListener listener) {
        TextView button = new TextView(this);
        button.setText(label);
        button.setGravity(Gravity.CENTER);
        button.setTextSize(14);
        button.setTypeface(Typeface.DEFAULT_BOLD);
        button.setPadding(dp(8), dp(10), dp(8), dp(10));
        button.setOnClickListener(listener);
        return button;
    }

    private TextView smallPill(String label, View.OnClickListener listener) {
        TextView button = new TextView(this);
        button.setText(label);
        button.setGravity(Gravity.CENTER);
        button.setTextSize(13);
        button.setTextColor(TEXT);
        button.setBackground(pill(PILL, 20));
        button.setPadding(dp(14), dp(7), dp(14), dp(7));
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT,
                ViewGroup.LayoutParams.WRAP_CONTENT);
        params.setMargins(0, 0, dp(8), 0);
        button.setLayoutParams(params);
        button.setOnClickListener(listener);
        return button;
    }

    private TextView darkPill(String label, View.OnClickListener listener) {
        TextView button = smallPill(label, listener);
        button.setTextColor(Color.WHITE);
        button.setBackground(pill(Color.rgb(60, 60, 68), 20));
        return button;
    }

    private List<Row> currentRows() {
        List<Row> rows = new ArrayList<>();
        for (Object item : items) {
            if (item instanceof Row) rows.add((Row) item);
        }
        return rows;
    }

    private void refresh() {
        for (int i = 0; i < tabButtons.length; i++) {
            boolean active = i == tab;
            tabButtons[i].setBackground(pill(active ? ACCENT : PILL, 24));
            tabButtons[i].setTextColor(active ? Color.WHITE : TEXT);
        }
        for (int i = 0; i < sortButtons.length; i++) {
            boolean active = i == sort;
            sortButtons[i].setBackground(pill(active ? ACCENT : PILL, 20));
            sortButtons[i].setTextColor(active ? Color.WHITE : TEXT);
        }
        List<Row> all = loadRows();
        int downloading = 0;
        int waiting = 0;
        int downloaded = 0;
        int failed = 0;
        long totalSize = 0;
        List<Row> visible = new ArrayList<>();
        for (Row row : all) {
            boolean inTab;
            if (row.state == 1 || row.state == 2
                    || row.state == MuzoDownloads.STATE_PAUSED
                    || row.state == MuzoDownloads.STATE_WAITING_FLAC) {
                downloading++;
                if (row.state == MuzoDownloads.STATE_WAITING_FLAC) waiting++;
                inTab = tab == TAB_DOWNLOADING;
            } else if (row.state == 3) {
                downloaded++;
                totalSize += row.fileSize;
                inTab = tab == TAB_DOWNLOADED;
            } else if (row.state == 4) {
                failed++;
                inTab = tab == TAB_FAILED;
            } else {
                inTab = false;
            }
            if (inTab && matches(row)) visible.add(row);
        }
        sortRows(visible);
        items.clear();
        if (tab == TAB_DOWNLOADED && sort == SORT_DATE) {
            // Group downloaded history by album.
            Map<String, List<Row>> groups = new LinkedHashMap<>();
            for (Row row : visible) {
                String key = row.album != null && !row.album.trim().isEmpty()
                        ? row.album.trim() : "Singles";
                List<Row> group = groups.get(key);
                if (group == null) {
                    group = new ArrayList<>();
                    groups.put(key, group);
                }
                group.add(row);
            }
            for (Map.Entry<String, List<Row>> entry : groups.entrySet()) {
                items.add(entry.getKey());
                items.addAll(entry.getValue());
            }
        } else {
            items.addAll(visible);
        }
        summaryView.setText("Downloading " + downloading
                + (waiting > 0 ? " (" + waiting + " waiting for FLAC)" : "")
                + "  ·  Downloaded " + downloaded
                + "  ·  Failed " + failed
                + "  ·  " + formatSize(totalSize));
        emptyView.setVisibility(visible.isEmpty() ? View.VISIBLE : View.GONE);
        emptyView.setText(tab == TAB_DOWNLOADING
                ? "Nothing downloading.\nSongs waiting for FLAC will appear here."
                : tab == TAB_DOWNLOADED
                        ? "No downloaded songs yet."
                        : "No failed downloads.");
        selectionBar.setVisibility(selected.isEmpty() ? View.GONE : View.VISIBLE);
        selectionLabel.setText(selected.size() + " selected");
        adapter.notifyDataSetChanged();
    }

    private boolean matches(Row row) {
        if (query.isEmpty()) return true;
        String haystack = ((row.title != null ? row.title : "") + " "
                + (row.artist != null ? row.artist : "") + " "
                + (row.album != null ? row.album : ""))
                .toLowerCase(Locale.US);
        return haystack.contains(query);
    }

    private void sortRows(List<Row> rows) {
        Comparator<Row> comparator;
        if (sort == SORT_SIZE) {
            comparator = (a, b) -> Long.compare(b.fileSize, a.fileSize);
        } else if (sort == SORT_NAME) {
            comparator = (a, b) -> String.valueOf(a.title)
                    .compareToIgnoreCase(String.valueOf(b.title));
        } else {
            comparator = (a, b) -> Long.compare(b.cachedAt, a.cachedAt);
        }
        Collections.sort(rows, comparator);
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
                    row.retryDueAt = prefs.getLong(
                            "waiting_flac_due_" + row.id, 0);
                    if (row.path != null) {
                        File file = new File(row.path);
                        if (file.isFile()) {
                            row.fileSize = file.length();
                            if (row.cachedAt <= 0) {
                                row.cachedAt = file.lastModified();
                            }
                        }
                    }
                    if (row.state == 2) {
                        long[] sample = speedSamples.get(row.id);
                        if (sample != null && now > sample[1]) {
                            row.speedBps = Math.max(0,
                                    (row.bytes - sample[0]) * 1000L
                                            / (now - sample[1]));
                        }
                        speedSamples.put(row.id, new long[]{row.bytes, now});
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

    private Bitmap artwork(String id) {
        Bitmap cached = artCache.get(id);
        if (cached != null) return cached;
        try {
            File file = new File(getFilesDir(),
                    "downloads/artwork/" + id + ".jpg");
            if (!file.isFile()) return null;
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inSampleSize = 4;
            Bitmap bitmap = BitmapFactory.decodeFile(
                    file.getAbsolutePath(), options);
            if (bitmap != null) artCache.put(id, bitmap);
            return bitmap;
        } catch (Throwable t) {
            return null;
        }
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

    private boolean isFlac(Row row) {
        String name = row.exportName != null ? row.exportName : row.path;
        return name != null
                && name.toLowerCase(Locale.US).endsWith(".flac");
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

    private void deleteExport(Row row, boolean toast) {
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
            if (toast) {
                Toast.makeText(this, "Removed from Music/Muzo",
                        Toast.LENGTH_SHORT).show();
            }
        } catch (Throwable t) {
            if (toast) {
                Toast.makeText(this, "Delete failed",
                        Toast.LENGTH_SHORT).show();
            }
        }
        if (toast) refresh();
    }

    private final class RowAdapter extends BaseAdapter {
        @Override
        public int getCount() {
            return items.size();
        }

        @Override
        public Object getItem(int position) {
            return items.get(position);
        }

        @Override
        public long getItemId(int position) {
            return position;
        }

        @Override
        public int getViewTypeCount() {
            return 2;
        }

        @Override
        public int getItemViewType(int position) {
            return items.get(position) instanceof String ? 1 : 0;
        }

        @Override
        public View getView(int position, View convertView,
                            ViewGroup parent) {
            Object item = items.get(position);
            if (item instanceof String) {
                TextView header = new TextView(
                        MuzoDownloadCenterActivity.this);
                header.setText((String) item);
                header.setTextColor(TEXT);
                header.setTextSize(17);
                header.setTypeface(Typeface.DEFAULT_BOLD);
                header.setPadding(dp(4), dp(10), dp(4), dp(2));
                return header;
            }
            Row row = (Row) item;
            LinearLayout card = new LinearLayout(
                    MuzoDownloadCenterActivity.this);
            card.setOrientation(LinearLayout.HORIZONTAL);
            card.setGravity(Gravity.CENTER_VERTICAL);
            boolean isSelected = selected.contains(row.id);
            card.setBackground(pill(isSelected
                    ? Color.rgb(226, 232, 255) : CARD, 24));
            card.setElevation(dp(2));
            int pad = dp(14);
            card.setPadding(pad, pad, pad, pad);

            ImageView art = new ImageView(MuzoDownloadCenterActivity.this);
            Bitmap bitmap = artwork(row.id);
            if (bitmap != null) {
                art.setImageBitmap(bitmap);
            } else {
                art.setBackground(pill(PILL, 16));
            }
            art.setScaleType(ImageView.ScaleType.CENTER_CROP);
            art.setClipToOutline(true);
            art.setOutlineProvider(new ViewOutlineProvider() {
                @Override
                public void getOutline(View view, Outline outline) {
                    outline.setRoundRect(0, 0, view.getWidth(),
                            view.getHeight(), dp(16));
                }
            });
            card.addView(art, new LinearLayout.LayoutParams(dp(56), dp(56)));

            LinearLayout body = new LinearLayout(
                    MuzoDownloadCenterActivity.this);
            body.setOrientation(LinearLayout.VERTICAL);
            LinearLayout.LayoutParams bodyParams = new LinearLayout.LayoutParams(
                    0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f);
            bodyParams.setMargins(dp(12), 0, 0, 0);
            card.addView(body, bodyParams);

            LinearLayout titleRow = new LinearLayout(
                    MuzoDownloadCenterActivity.this);
            titleRow.setOrientation(LinearLayout.HORIZONTAL);
            titleRow.setGravity(Gravity.CENTER_VERTICAL);
            TextView title = new TextView(MuzoDownloadCenterActivity.this);
            title.setText(row.title != null ? row.title : row.id);
            title.setTextColor(TEXT);
            title.setTextSize(16);
            title.setTypeface(Typeface.DEFAULT_BOLD);
            title.setSingleLine(true);
            title.setEllipsize(android.text.TextUtils.TruncateAt.END);
            titleRow.addView(title, new LinearLayout.LayoutParams(
                    0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
            if (row.state == 3 && isFlac(row)) {
                titleRow.addView(badge("FLAC", FLAC_BG, FLAC_TEXT));
            }
            if (row.state == MuzoDownloads.STATE_WAITING_FLAC) {
                titleRow.addView(badge("Waiting for FLAC",
                        WAIT_BG, WAIT_TEXT));
            }
            body.addView(titleRow);

            TextView sub = new TextView(MuzoDownloadCenterActivity.this);
            sub.setText((row.artist != null ? row.artist : "")
                    + (row.album != null && !row.album.isEmpty()
                            ? " · " + row.album : ""));
            sub.setTextColor(MUTED);
            sub.setTextSize(13);
            sub.setSingleLine(true);
            sub.setEllipsize(android.text.TextUtils.TruncateAt.END);
            body.addView(sub);

            TextView status = new TextView(MuzoDownloadCenterActivity.this);
            status.setTextColor(MUTED);
            status.setTextSize(13);
            status.setPadding(0, dp(3), 0, dp(3));
            body.addView(status);

            if (row.state == 1 || row.state == 2
                    || row.state == MuzoDownloads.STATE_PAUSED
                    || row.state == MuzoDownloads.STATE_WAITING_FLAC) {
                ProgressBar bar = new ProgressBar(
                        MuzoDownloadCenterActivity.this, null,
                        android.R.attr.progressBarStyleHorizontal);
                bar.setMax(100);
                int percent = row.total > 0
                        ? (int) Math.min(100, row.bytes * 100 / row.total)
                        : 0;
                bar.setProgress(percent);
                body.addView(bar);
                if (row.state == MuzoDownloads.STATE_WAITING_FLAC) {
                    long remainMs = row.retryDueAt
                            - System.currentTimeMillis();
                    String when = remainMs > 60_000L
                            ? "retry in " + (remainMs / 60_000L) + " min"
                            : remainMs > 0
                                    ? "retry in " + (remainMs / 1000L) + "s"
                                    // Due retries run one at a time
                                    // after the current queue drains.
                                    : "retry due";
                    status.setText("Lossless unavailable · " + when
                            + " · lossy not saved");
                } else {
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
                }
            } else if (row.state == 3) {
                String dateText = row.cachedAt > 0
                        ? new SimpleDateFormat("dd MMM yyyy, HH:mm",
                                Locale.US).format(new Date(row.cachedAt))
                        : "";
                status.setText(formatSize(row.fileSize)
                        + (dateText.isEmpty() ? "" : " · " + dateText)
                        + (row.exportName != null
                                ? "\nMusic/Muzo/" + row.exportName : ""));
                card.setOnClickListener(v -> {
                    if (!selected.isEmpty()) toggleSelect(row);
                    else playExport(row);
                });
            } else if (row.state == 4) {
                status.setText("Failed · FLAC retries exhausted or error");
                card.setOnClickListener(v -> {
                    if (!selected.isEmpty()) toggleSelect(row);
                });
            }
            card.setOnLongClickListener(v -> {
                toggleSelect(row);
                return true;
            });

            LinearLayout actions = new LinearLayout(
                    MuzoDownloadCenterActivity.this);
            actions.setOrientation(LinearLayout.HORIZONTAL);
            if (row.state == 1 || row.state == 2
                    || row.state == MuzoDownloads.STATE_WAITING_FLAC) {
                actions.addView(smallPill("Pause", v -> {
                    MuzoDownloads.pauseSong(
                            MuzoDownloadCenterActivity.this, row.id);
                    refresh();
                }));
            }
            if (row.state == MuzoDownloads.STATE_PAUSED) {
                actions.addView(smallPill("Resume", v -> {
                    MuzoDownloads.resumeSong(
                            MuzoDownloadCenterActivity.this, row.id);
                    refresh();
                }));
            }
            if (row.state == MuzoDownloads.STATE_WAITING_FLAC) {
                actions.addView(smallPill("Retry now", v -> {
                    MuzoDownloads.retrySong(
                            MuzoDownloadCenterActivity.this, row.id);
                    refresh();
                }));
            }
            if (row.state == 1 || row.state == 2
                    || row.state == MuzoDownloads.STATE_PAUSED
                    || row.state == MuzoDownloads.STATE_WAITING_FLAC) {
                actions.addView(smallPill("Cancel", v -> {
                    MuzoDownloads.cancelSong(
                            MuzoDownloadCenterActivity.this, row.id);
                    refresh();
                }));
            }
            if (row.state == 4) {
                actions.addView(smallPill("Retry", v -> {
                    MuzoDownloads.retrySong(
                            MuzoDownloadCenterActivity.this, row.id);
                    refresh();
                }));
            }
            if (row.state == 3) {
                actions.addView(smallPill("Play", v -> playExport(row)));
                actions.addView(smallPill("Delete",
                        v -> deleteExport(row, true)));
            }
            if (actions.getChildCount() > 0) body.addView(actions);
            return card;
        }

        private void toggleSelect(Row row) {
            if (!selected.remove(row.id)) selected.add(row.id);
            refresh();
        }

        private TextView badge(String label, int bg, int fg) {
            TextView badge = new TextView(MuzoDownloadCenterActivity.this);
            badge.setText(label);
            badge.setTextColor(fg);
            badge.setTextSize(11);
            badge.setTypeface(Typeface.DEFAULT_BOLD);
            badge.setBackground(pill(bg, 12));
            badge.setPadding(dp(8), dp(3), dp(8), dp(3));
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.WRAP_CONTENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT);
            params.setMargins(dp(8), 0, 0, 0);
            badge.setLayoutParams(params);
            return badge;
        }
    }
}
