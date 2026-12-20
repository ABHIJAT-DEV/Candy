/*
 * Copyright (C) 2026 piko <https://github.com/crimera/piko>
 *
 * See the included NOTICE file for GPLv3 §7(b) terms that apply to this code.
 */

package app.morphe.extension.muzo;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.widget.Toast;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/**
 * "Download Artist" menu item for Muzo 9.0.0.
 *
 * Stock Muzo can download a single song, an album or a playlist, but
 * an artist page has no download action at all. The artist overflow /
 * long-press menu is built by gg0.invoke (case e == 1: About, Search,
 * Share Artist); the patch appends this item after Share Artist.
 *
 * On click this fetches the artist page with Muzo's own suspend
 * lambdas (cm6 artist page, dm6 shelf expansion, fm6 collection page,
 * zl6 continuation pagination, all pinned to 9.0.0), collects the top
 * songs plus every album/single/EP shelf entry (expanding the shelf
 * when it has a browse id, capped at 50 collections), then enqueues
 * through Muzo's own download queue (jd1.a) so grouping, the download
 * service and the lossless/export patches all behave as stock.
 *
 * Songs are enqueued exactly once: album grouping wins, and the
 * top-songs group only receives top songs that are not already in an
 * album, because re-enqueueing a song resets it to Queued.
 */
public final class MuzoArtistDownload {

    private static final String TAG = "MuzoArtistDownload";
    private static final int MAX_ALBUMS = 50;
    private static final int MAX_PAGES_PER_ALBUM = 20;
    private static final Pattern DISCOGRAPHY_SHELF =
            Pattern.compile("\\b(albums?|singles?|eps?)\\b");

    private MuzoArtistDownload() {
    }

    /**
     * Called from gg0.invoke after the stock artist menu items are
     * added. list is the menu item list, menu the yf5 menu controller,
     * artist the Artist, channelId the stripped channel id gg0 holds.
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    public static void addDownloadArtistItem(
            List list, Object menu, Object artist, Context context, String channelId) {
        try {
            Class<?> by1 = Class.forName("by1");
            Object onClick = Proxy.newProxyInstance(
                    by1.getClassLoader(),
                    new Class<?>[]{by1},
                    (proxy, method, args) -> {
                        String name = method.getName();
                        if ("invoke".equals(name)) {
                            startDownload(menu, artist, context, channelId);
                            return unit();
                        }
                        if ("toString".equals(name)) return "DownloadArtist";
                        if ("hashCode".equals(name)) return System.identityHashCode(proxy);
                        if ("equals".equals(name)) return proxy == args[0];
                        return null;
                    });
            Class<?> fe3 = Class.forName("fe3");
            Constructor<?> ctor = fe3.getDeclaredConstructor(
                    String.class, String.class, String.class, String.class,
                    boolean.class, boolean.class, by1, List.class);
            ctor.setAccessible(true);
            Object item = ctor.newInstance(
                    "Download Artist", "arrow_down_circle",
                    null, null, false, false, onClick, Collections.emptyList());
            list.add(item);
        } catch (Throwable t) {
            Log.w(TAG, "Failed to add Download Artist menu item", t);
        }
    }

    private static void startDownload(
            Object menu, Object artist, Context context, String channelId) {
        try {
            // yf5.a() dismisses the menu, same as the stock items.
            Method dismiss = menu.getClass().getMethod("a");
            dismiss.setAccessible(true);
            dismiss.invoke(menu);
        } catch (Throwable t) {
            Log.w(TAG, "Menu dismiss failed", t);
        }
        Context appContext = context.getApplicationContext();
        toast(appContext, "Fetching artist downloads…");
        Thread thread = new Thread(
                () -> downloadArtist(appContext, artist, channelId),
                "muzo-artist-download");
        thread.setDaemon(true);
        thread.start();
    }

    private static void downloadArtist(Context context, Object artist, String channelId) {
        try {
            String artistTitle = callString(artist, "getTitle");
            if (artistTitle == null || artistTitle.trim().isEmpty()) {
                artistTitle = "Artist";
            }
            String thumbnail = callString(artist, "getThumbnail");
            String browseId = resolveBrowseId(artist, channelId);
            if (browseId == null || browseId.isEmpty()) {
                toast(context, "Could not find this artist's page");
                return;
            }
            Log.i(TAG, "Download artist " + artistTitle + " (" + browseId + ")");

            // cm6(browseId) -> fl6(artist, topSongs, shelves,
            // topSongsBrowseId, topSongsParams).
            Object page = runLambda("cm6",
                    new Class<?>[]{String.class}, new Object[]{browseId});
            if (page == null) {
                toast(context, "Could not load artist page");
                return;
            }
            List<Object> topSongs = new ArrayList<>();
            addSongs(topSongs, asList(field(page, "b")), new HashSet<>());
            List<?> shelves = asList(field(page, "c"));
            String topBrowseId = (String) field(page, "d");
            String topParams = (String) field(page, "e");
            if (nonEmpty(topBrowseId) || nonEmpty(topParams)) {
                try {
                    Object expanded = runLambda("dm6",
                            new Class<?>[]{String.class, String.class,
                                    String.class, String.class},
                            new Object[]{topBrowseId, "Top Songs", artistTitle, topParams});
                    Set<String> seen = new HashSet<>();
                    for (Object song : topSongs) seen.add(songId(song));
                    addSongs(topSongs, asList(expanded), seen);
                } catch (Throwable t) {
                    Log.w(TAG, "Top songs expansion failed", t);
                }
            }

            // Discography shelves: Albums / Singles / EPs.
            Map<String, Object> collections = new LinkedHashMap<>();
            for (Object shelf : shelves) {
                String shelfTitle = callString(shelf, "getTitle");
                if (shelfTitle == null
                        || !DISCOGRAPHY_SHELF.matcher(
                                shelfTitle.toLowerCase(Locale.ROOT)).find()
                        || shelfTitle.toLowerCase(Locale.ROOT).contains("episode")) {
                    continue;
                }
                addCollections(collections, asList(call(shelf, "getItems")));
                String shelfBrowseId = callString(shelf, "getBrowseId");
                if (nonEmpty(shelfBrowseId)) {
                    try {
                        Object expanded = runLambda("dm6",
                                new Class<?>[]{String.class, String.class,
                                        String.class, String.class},
                                new Object[]{shelfBrowseId, shelfTitle, artistTitle,
                                        callString(shelf, "getParams")});
                        addCollections(collections, asList(expanded));
                    } catch (Throwable t) {
                        Log.w(TAG, "Shelf expansion failed for " + shelfTitle, t);
                    }
                }
            }
            List<Object> albums = new ArrayList<>(collections.values());
            if (albums.size() > MAX_ALBUMS) {
                Log.w(TAG, "Artist has " + albums.size()
                        + " albums/singles, capping at " + MAX_ALBUMS);
                albums = albums.subList(0, MAX_ALBUMS);
            }

            // Fetch every album's tracks first so album grouping wins
            // the dedupe against top songs.
            List<List<Object>> albumTracks = new ArrayList<>();
            List<Object> albumGroups = new ArrayList<>();
            Set<String> albumSongIds = new HashSet<>();
            for (Object album : albums) {
                String albumId = callString(album, "getId");
                if (!nonEmpty(albumId)) continue;
                String albumTitle = callString(album, "getTitle");
                if (!nonEmpty(albumTitle)) albumTitle = artistTitle;
                String albumThumb = callString(album, "getThumbnail");
                List<Object> tracks = new ArrayList<>();
                try {
                    // fm6(collectionId) -> kl6(collection, uz3 tracks).
                    Object collectionPage = runLambda("fm6",
                            new Class<?>[]{String.class},
                            new Object[]{normalizeCollectionId(albumId)});
                    Object paged = collectionPage != null ? field(collectionPage, "b") : null;
                    int pages = 0;
                    while (paged != null && pages < MAX_PAGES_PER_ALBUM) {
                        int before = tracks.size();
                        addSongs(tracks, asList(field(paged, "a")), albumSongIds);
                        Object cursor = field(paged, "b");
                        if (cursor == null || tracks.size() == before) break;
                        pages++;
                        // zl6(cursor) -> uz3 next page.
                        paged = runLambda("zl6",
                                new Class<?>[]{Object.class}, new Object[]{cursor});
                    }
                } catch (Throwable t) {
                    Log.w(TAG, "Album fetch failed for " + albumTitle, t);
                }
                if (!tracks.isEmpty()) {
                    albumTracks.add(tracks);
                    albumGroups.add(downloadGroup(
                            albumId, "album", albumTitle, artistTitle, albumThumb));
                }
            }

            List<Object> topGroupSongs = new ArrayList<>();
            for (Object song : topSongs) {
                if (!albumSongIds.contains(songId(song))) topGroupSongs.add(song);
            }

            int total = topGroupSongs.size();
            for (List<Object> tracks : albumTracks) total += tracks.size();
            if (total == 0) {
                toast(context, "No songs found for this artist");
                return;
            }

            Log.i(TAG, "fetched top=" + topGroupSongs.size()
                    + " albums=" + albumTracks.size() + " total=" + total);
            Object downloader = newDownloader(context);
            if (!topGroupSongs.isEmpty()) {
                enqueue(downloader, topGroupSongs, downloadGroup(
                        "artist:" + browseId, "playlist", artistTitle,
                        "Top songs", thumbnail));
            }
            for (int i = 0; i < albumTracks.size(); i++) {
                enqueue(downloader, albumTracks.get(i), albumGroups.get(i));
            }
            Log.i(TAG, "Queued " + total + " songs (" + topGroupSongs.size()
                    + " top, " + albumTracks.size() + " albums) for " + artistTitle);
            toast(context, "Downloading " + total + " songs"
                    + (albumTracks.isEmpty()
                            ? "" : " from " + albumTracks.size() + " albums"));
        } catch (Throwable t) {
            Log.w(TAG, "Download artist failed", t);
            toast(context, "Artist download failed");
        }
    }

    // ---- Muzo internals (pinned to 9.0.0) ------------------------------

    private static Object newDownloader(Context context) throws Exception {
        // jd1(CarmenApp, lm.f()) is how Muzo builds its downloader.
        Object app = context.getApplicationContext();
        Object container = call(app, "a"); // CarmenApp.a() -> lm
        Object repository = call(container, "f"); // lm.f() -> pz2
        Class<?> jd1 = Class.forName("jd1");
        Constructor<?> ctor = jd1.getDeclaredConstructor(app.getClass(),
                Class.forName("pz2"));
        ctor.setAccessible(true);
        return ctor.newInstance(app, repository);
    }

    private static void enqueue(Object downloader, List<Object> songs, Object group)
            throws Exception {
        MuzoContinuation continuation = new MuzoContinuation();
        Method method = downloader.getClass().getMethod(
                "a", List.class, Class.forName("vc1"), ContinuationImpl.class);
        method.setAccessible(true);
        Log.i(TAG, "enqueue start: " + songs.size() + " songs");
        Object direct = method.invoke(downloader, songs, group, continuation);
        continuation.awaitResult(direct);
        Log.i(TAG, "enqueue done: " + songs.size() + " songs");
    }

    private static Object downloadGroup(
            String id, String kind, String title, String subtitle, String thumbnail)
            throws Exception {
        // vc1(id, kind, title, subtitle, thumbnail, artPath)
        Class<?> vc1 = Class.forName("vc1");
        Constructor<?> ctor = vc1.getDeclaredConstructor(
                String.class, String.class, String.class,
                String.class, String.class, String.class);
        ctor.setAccessible(true);
        return ctor.newInstance(id, kind, title, subtitle, thumbnail, null);
    }

    /** Runs a Muzo SuspendLambda (cm6/dm6/fm6/zl6) to completion. */
    private static Object runLambda(
            String className, Class<?>[] argTypes, Object[] args) throws Exception {
        MuzoContinuation continuation = new MuzoContinuation();
        Class<?>[] ctorTypes = new Class<?>[argTypes.length + 1];
        Object[] ctorArgs = new Object[args.length + 1];
        System.arraycopy(argTypes, 0, ctorTypes, 0, argTypes.length);
        System.arraycopy(args, 0, ctorArgs, 0, args.length);
        ctorTypes[argTypes.length] = Continuation.class;
        ctorArgs[args.length] = continuation;
        Constructor<?> ctor = Class.forName(className).getDeclaredConstructor(ctorTypes);
        ctor.setAccessible(true);
        Object lambda = ctor.newInstance(ctorArgs);
        Method invokeSuspend = lambda.getClass().getMethod("invokeSuspend", Object.class);
        invokeSuspend.setAccessible(true);
        Object direct = invokeSuspend.invoke(lambda, unit());
        return continuation.awaitResult(direct);
    }

    private static String normalizeCollectionId(String id) {
        try {
            // ln6.b normalizes playlist/album ids to browse ids.
            Method method = Class.forName("ln6").getMethod("b", String.class);
            method.setAccessible(true);
            Object normalized = method.invoke(null, id);
            if (normalized instanceof String && nonEmpty((String) normalized)) {
                return (String) normalized;
            }
        } catch (Throwable t) {
            Log.w(TAG, "Collection id normalization failed for " + id, t);
        }
        return id;
    }

    private static String resolveBrowseId(Object artist, String channelId) {
        String id = callString(artist, "getId");
        if (isBrowseId(id)) return id;
        String stripped = stripChannelPrefix(channelId);
        if (isBrowseId(stripped)) return stripped;
        String url = callString(artist, "getUrl");
        if (url != null) {
            String fromUrl = stripChannelPrefix(url);
            int browse = fromUrl.indexOf("browse/");
            if (browse >= 0) fromUrl = fromUrl.substring(browse + "browse/".length());
            int slash = fromUrl.indexOf('/');
            if (slash >= 0) fromUrl = fromUrl.substring(0, slash);
            int query = fromUrl.indexOf('?');
            if (query >= 0) fromUrl = fromUrl.substring(0, query);
            if (isBrowseId(fromUrl)) return fromUrl;
        }
        if (nonEmpty(id)) return id;
        return stripped;
    }

    private static boolean isBrowseId(String id) {
        return id != null && (id.startsWith("UC") || id.startsWith("FEmusic"));
    }

    private static String stripChannelPrefix(String value) {
        if (value == null) return null;
        String result = value.trim();
        int channel = result.indexOf("channel/");
        if (channel >= 0) result = result.substring(channel + "channel/".length());
        int slash = result.indexOf('/');
        if (slash >= 0) result = result.substring(0, slash);
        int query = result.indexOf('?');
        if (query >= 0) result = result.substring(0, query);
        return result;
    }

    // ---- Small helpers ---------------------------------------------------

    private static void addSongs(List<Object> out, List<?> items, Set<String> seen) {
        for (Object item : items) {
            if (item == null
                    || !"com.shashwat.muzo.yt.Song".equals(item.getClass().getName())) {
                continue;
            }
            String id = songId(item);
            if (id != null && seen.add(id)) out.add(item);
        }
    }

    private static void addCollections(Map<String, Object> out, List<?> items) {
        for (Object item : items) {
            if (item == null
                    || !"com.shashwat.muzo.yt.YtCollection".equals(
                            item.getClass().getName())) {
                continue;
            }
            String id = callString(item, "getId");
            if (nonEmpty(id) && !out.containsKey(id)) out.put(id, item);
        }
    }

    private static String songId(Object song) {
        return callString(song, "getId");
    }

    private static List<?> asList(Object value) {
        return value instanceof List ? (List<?>) value : Collections.emptyList();
    }

    private static boolean nonEmpty(String value) {
        return value != null && !value.trim().isEmpty();
    }

    private static Object field(Object target, String name) throws Exception {
        Field field = target.getClass().getDeclaredField(name);
        field.setAccessible(true);
        return field.get(target);
    }

    private static Object call(Object target, String name) {
        try {
            Method method = target.getClass().getMethod(name);
            method.setAccessible(true);
            return method.invoke(target);
        } catch (Throwable t) {
            Log.w(TAG, "Call " + name + " failed on " + target.getClass().getName(), t);
            return null;
        }
    }

    private static String callString(Object target, String name) {
        Object value = call(target, name);
        return value instanceof String ? (String) value : null;
    }

    private static Object unit() throws Exception {
        // kotlin.Unit is obfuscated to x86 in Muzo 9.0.0.
        Field field = Class.forName("x86").getDeclaredField("a");
        field.setAccessible(true);
        return field.get(null);
    }

    private static void toast(Context context, String message) {
        new Handler(Looper.getMainLooper()).post(() ->
                Toast.makeText(context, message, Toast.LENGTH_LONG).show());
    }
}
