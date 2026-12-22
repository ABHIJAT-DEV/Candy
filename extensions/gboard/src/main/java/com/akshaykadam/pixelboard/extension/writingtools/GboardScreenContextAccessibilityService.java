package com.akshaykadam.pixelboard.extension.writingtools;

import android.accessibilityservice.AccessibilityService;
import android.accessibilityservice.AccessibilityServiceInfo;
import android.util.Log;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

/**
 * Optional non-root AccessibilityService that captures recent visible chat/screen text
 * from the active foreground app and exposes it to Writing Tools V2 when Pixel's
 * privileged Android System Intelligence context provider is unavailable.
 */
public final class GboardScreenContextAccessibilityService extends AccessibilityService {
    private static final String TAG = "GboardPatches";
    private static final String LOG_PREFIX = "[gboard-screen-context] ";
    private static final long MIN_SCAN_INTERVAL_MS = 400L;
    private static final long CONTEXT_TTL_MS = 120_000L;
    private static final int MAX_DEPTH = 32;
    private static final int MAX_NODES = 350;
    private static final int MAX_LINES = 20;
    private static final int MAX_CONTEXT_CHARS = 1500;

    private static volatile boolean connected = false;
    private static volatile String latestContext = "";
    private static volatile String latestPackage = "";
    private static volatile long latestTimestampMs = 0L;
    private static volatile long lastScanMs = 0L;
    private static volatile Class<?> cachedProtoClass = null;
    private static volatile Field cachedBitmaskField = null;
    private static volatile Field cachedRelatedTextField = null;

    @Override
    protected void onServiceConnected() {
        super.onServiceConnected();
        connected = true;
        try {
            AccessibilityServiceInfo info = getServiceInfo();
            if (info == null) {
                info = new AccessibilityServiceInfo();
            }
            info.eventTypes = AccessibilityEvent.TYPE_WINDOW_STATE_CHANGED
                    | AccessibilityEvent.TYPE_WINDOW_CONTENT_CHANGED;
            info.feedbackType = AccessibilityServiceInfo.FEEDBACK_GENERIC;
            info.flags = AccessibilityServiceInfo.DEFAULT
                    | AccessibilityServiceInfo.FLAG_REPORT_VIEW_IDS
                    | AccessibilityServiceInfo.FLAG_RETRIEVE_INTERACTIVE_WINDOWS;
            info.notificationTimeout = 300;
            setServiceInfo(info);
        } catch (Throwable ignored) {
        }
        Log.i(TAG, LOG_PREFIX + "AccessibilityService connected");
    }

    @Override
    public void onAccessibilityEvent(AccessibilityEvent event) {
        if (event == null) {
            return;
        }
        CharSequence pkgSeq = event.getPackageName();
        if (pkgSeq == null) {
            return;
        }
        String pkg = pkgSeq.toString();
        if (pkg.isEmpty()
                || pkg.equals(getPackageName())
                || "com.android.systemui".equals(pkg)
                || "com.google.android.inputmethod.latin".equals(pkg)) {
            return;
        }
        long now = System.currentTimeMillis();
        if (now - lastScanMs < MIN_SCAN_INTERVAL_MS) {
            return;
        }
        lastScanMs = now;

        AccessibilityNodeInfo root = null;
        try {
            root = getRootInActiveWindow();
            if (root == null) {
                return;
            }
            List<String> lines = new ArrayList<String>();
            int[] visited = new int[]{0};
            collectVisibleText(root, 0, visited, lines);
            if (lines.isEmpty()) {
                return;
            }
            int start = Math.max(0, lines.size() - MAX_LINES);
            StringBuilder sb = new StringBuilder();
            for (int i = start; i < lines.size(); i++) {
                String line = lines.get(i);
                if (sb.length() + line.length() + 1 > MAX_CONTEXT_CHARS) {
                    if (sb.length() == 0) {
                        sb.append(line, 0, Math.min(line.length(), MAX_CONTEXT_CHARS));
                    }
                    break;
                }
                if (sb.length() > 0) {
                    sb.append('\n');
                }
                sb.append(line);
            }
            String captured = sb.toString().trim();
            if (!captured.isEmpty()) {
                latestContext = captured;
                latestPackage = pkg;
                latestTimestampMs = now;
            }
        } catch (Throwable ignored) {
        } finally {
            if (root != null) {
                try {
                    root.recycle();
                } catch (Throwable ignored) {
                }
            }
        }
    }

    private static void collectVisibleText(
            AccessibilityNodeInfo node,
            int depth,
            int[] visited,
            List<String> out) {
        if (node == null || depth > MAX_DEPTH || visited[0] >= MAX_NODES) {
            return;
        }
        visited[0]++;
        if (!node.isVisibleToUser()) {
            return;
        }
        if (!node.isEditable()) {
            CharSequence text = node.getText();
            if (text != null) {
                String normalized = text.toString().replace('\r', ' ').trim();
                if (normalized.length() >= 2) {
                    if (out.isEmpty() || !normalized.equals(out.get(out.size() - 1))) {
                        out.add(normalized);
                    }
                }
            }
        }
        int childCount = node.getChildCount();
        for (int i = 0; i < childCount && visited[0] < MAX_NODES; i++) {
            AccessibilityNodeInfo child = null;
            try {
                child = node.getChild(i);
                if (child != null) {
                    collectVisibleText(child, depth + 1, visited, out);
                }
            } catch (Throwable ignored) {
            } finally {
                if (child != null) {
                    try {
                        child.recycle();
                    } catch (Throwable ignored) {
                    }
                }
            }
        }
    }

    @Override
    public void onInterrupt() {
    }

    @Override
    public void onDestroy() {
        connected = false;
        super.onDestroy();
    }

    public static boolean isConnected() {
        return connected;
    }

    public static String getLatestPackage() {
        return latestPackage;
    }

    public static String getRecentContext() {
        String ctx = latestContext;
        if (ctx == null || ctx.isEmpty()) {
            return "";
        }
        long age = System.currentTimeMillis() - latestTimestampMs;
        if (age < 0L || age > CONTEXT_TTL_MS) {
            return "";
        }
        return ctx;
    }

    /**
     * Populates the conversation-context field ({@code adzb.d}, bitmask bit {@code 2})
     * on the ModularPromptTemplates input proto when no native ASI conversation text
     * is present and recent Accessibility screen text is available.
     */
    public static void enrichPromptProto(Object promptProto) {
        if (promptProto == null) {
            return;
        }
        String screenContext = getRecentContext();
        if (screenContext == null || screenContext.isEmpty()) {
            return;
        }
        try {
            Class<?> cls = promptProto.getClass();
            Field bitmaskField = cachedBitmaskField;
            Field relatedTextField = cachedRelatedTextField;
            if (cachedProtoClass != cls || bitmaskField == null || relatedTextField == null) {
                bitmaskField = cls.getDeclaredField("b");
                bitmaskField.setAccessible(true);
                relatedTextField = cls.getDeclaredField("d");
                relatedTextField.setAccessible(true);
                if (bitmaskField.getType() != int.class
                        || relatedTextField.getType() != String.class) {
                    return;
                }
                cachedBitmaskField = bitmaskField;
                cachedRelatedTextField = relatedTextField;
                cachedProtoClass = cls;
            }
            Object existing = relatedTextField.get(promptProto);
            if (existing instanceof String && !((String) existing).trim().isEmpty()) {
                return;
            }
            relatedTextField.set(promptProto, screenContext);
            int bitmask = bitmaskField.getInt(promptProto);
            bitmaskField.setInt(promptProto, bitmask | 2);
            Log.w(TAG, LOG_PREFIX
                    + "injected screen context into ModularPromptTemplates proto"
                    + " (pkg=" + latestPackage + ", len=" + screenContext.length() + ")");
        } catch (Throwable t) {
            Log.w(TAG, LOG_PREFIX + "failed to enrich prompt proto", t);
        }
    }

    static void setContextForTesting(String context, long timestampMs) {
        latestContext = context == null ? "" : context;
        latestTimestampMs = timestampMs;
    }
}
