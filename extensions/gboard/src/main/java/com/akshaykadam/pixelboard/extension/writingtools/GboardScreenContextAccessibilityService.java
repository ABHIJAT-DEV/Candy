package com.akshaykadam.pixelboard.extension.writingtools;

import android.accessibilityservice.AccessibilityService;
import android.accessibilityservice.AccessibilityServiceInfo;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PixelFormat;
import android.graphics.Rect;
import android.graphics.Shader;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityWindowInfo;
import android.view.animation.LinearInterpolator;

import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

/**
 * Optional non-root AccessibilityService that captures clean recent chat messages
 * (with left/right sender alignment and contact name) from the active foreground app
 * and exposes them to Writing Tools V2 when Pixel's privileged Android System
 * Intelligence context provider is unavailable.
 *
 * Supplies context to both:
 * 1. ModularPromptTemplates ({@code adzb.d}, bitmask bit {@code 2}) in Gboard's exact
 *    native {@code aibf.a(aita)} thread format for Open Prompt / Proofread / Tone.
 * 2. SmartReplySuggestionFetcher ({@code qif.b(aicp)}) as a real
 *    {@code SuperIconConversationData} ({@code aita}) instance for Zero-State Smart Replies.
 *
 * Plays a slow, fluid Material You Expressive edge-glow wash around the screen
 * perimeter via {@link WindowManager.LayoutParams#TYPE_ACCESSIBILITY_OVERLAY}
 * strictly when Writing Tools V2 actually uses the captured context.
 */
public final class GboardScreenContextAccessibilityService extends AccessibilityService {
    private static final String TAG = "GboardPatches";
    private static final String LOG_PREFIX = "[gboard-screen-context] ";
    private static final long MIN_SCAN_INTERVAL_MS = 350L;
    private static final long LIVE_REFRESH_STALE_MS = 350L;
    private static final long CONTEXT_TTL_MS = 120_000L;
    private static final long GLOW_DURATION_MS = 3400L;
    private static final long GLOW_DEBOUNCE_MS = 2500L;
    private static final int MAX_DEPTH = 32;
    private static final int MAX_NODES = 350;
    private static final int MAX_LINES = 8;
    private static final int MAX_CONTEXT_CHARS = 700;

    private static final Pattern TIME_PATTERN = Pattern.compile(
            "^\\d{1,2}:\\d{2}(\\s*[apAP][mM])?$");
    private static final Pattern PURE_NUMBER_OR_PHONE = Pattern.compile(
            "^[+\\d\\s()\\-]{6,}$");

    private static final class MessageEntry {
        final boolean isSent;
        final String text;

        MessageEntry(boolean isSent, String text) {
            this.isSent = isSent;
            this.text = text;
        }
    }

    private static final Handler MAIN_HANDLER = new Handler(Looper.getMainLooper());
    private static volatile WeakReference<GboardScreenContextAccessibilityService> activeServiceRef =
            new WeakReference<GboardScreenContextAccessibilityService>(null);
    private static volatile boolean connected = false;
    private static volatile String latestContext = "";
    private static volatile List<MessageEntry> latestMessages = Collections.emptyList();
    private static volatile String latestContactName = "";
    private static volatile String latestPackage = "";
    private static volatile String latestCaptureMode = "";
    private static volatile int latestLineCount = 0;
    private static volatile long latestTimestampMs = 0L;
    private static volatile long lastScanMs = 0L;
    private static volatile long lastGlowMs = 0L;

    private static volatile Class<?> cachedProtoClass = null;
    private static volatile Field cachedBitmaskField = null;
    private static volatile Field cachedRelatedTextField = null;
    private static volatile Field cachedMemoizedSizeField = null;

    private static volatile String configuredConversationClassName = "";
    private static volatile String configuredMessageClassName = "";
    private static volatile Constructor<?> cachedConversationCtor = null;
    private static volatile Constructor<?> cachedMessageCtor = null;
    private static volatile Method cachedOptionalIsPresent = null;
    private static volatile Method cachedOptionalOf = null;
    private static volatile Class<?> cachedOptionalClass = null;

    private ExpressiveEdgeGlowView activeGlowView;

    @Override
    protected void onServiceConnected() {
        super.onServiceConnected();
        activeServiceRef = new WeakReference<GboardScreenContextAccessibilityService>(this);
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
        if (isIgnoredPackage(pkg)) {
            return;
        }
        long now = System.currentTimeMillis();
        if (now - lastScanMs < MIN_SCAN_INTERVAL_MS) {
            return;
        }
        lastScanMs = now;
        captureActiveWindowInternal(pkg, now);
    }

    private boolean isIgnoredPackage(String pkg) {
        if (pkg == null || pkg.isEmpty()) {
            return true;
        }
        if (pkg.equals(getPackageName())
                || "com.android.systemui".equals(pkg)
                || "com.google.android.inputmethod.latin".equals(pkg)
                || "com.android.settings".equals(pkg)
                || "com.android.permissioncontroller".equals(pkg)) {
            return true;
        }
        String lower = pkg.toLowerCase(Locale.US);
        return lower.contains("launcher")
                || lower.contains("inputmethod")
                || lower.contains("logfox")
                || lower.contains("logcat")
                || lower.contains("matlog");
    }

    private static boolean isWhatsAppPackage(String pkg) {
        return "com.whatsapp".equals(pkg) || "com.whatsapp.w4b".equals(pkg);
    }

    /**
     * Finds the largest visible foreground {@code TYPE_APPLICATION} window whose
     * package is not ignored (skipping launchers, IME, SystemUI, and floating overlays
     * such as LogFox). Falls back to {@link #getRootInActiveWindow()}.
     */
    private AccessibilityNodeInfo findForegroundAppRoot() {
        AccessibilityNodeInfo bestRoot = null;
        long bestArea = -1L;
        try {
            List<AccessibilityWindowInfo> windows = getWindows();
            if (windows != null) {
                Rect bounds = new Rect();
                for (int i = 0; i < windows.size(); i++) {
                    AccessibilityWindowInfo win = windows.get(i);
                    if (win == null || win.getType() != AccessibilityWindowInfo.TYPE_APPLICATION) {
                        continue;
                    }
                    AccessibilityNodeInfo candidate = null;
                    try {
                        candidate = win.getRoot();
                        if (candidate == null) {
                            continue;
                        }
                        CharSequence pkgSeq = candidate.getPackageName();
                        String pkg = pkgSeq == null ? "" : pkgSeq.toString();
                        if (isIgnoredPackage(pkg)) {
                            candidate.recycle();
                            candidate = null;
                            continue;
                        }
                        win.getBoundsInScreen(bounds);
                        long area = (long) Math.max(0, bounds.width())
                                * (long) Math.max(0, bounds.height());
                        if (area > bestArea) {
                            if (bestRoot != null) {
                                try {
                                    bestRoot.recycle();
                                } catch (Throwable ignored) {
                                }
                            }
                            bestRoot = candidate;
                            bestArea = area;
                            candidate = null;
                        }
                    } catch (Throwable ignored) {
                    } finally {
                        if (candidate != null) {
                            try {
                                candidate.recycle();
                            } catch (Throwable ignored) {
                            }
                        }
                    }
                }
            }
        } catch (Throwable ignored) {
        }
        if (bestRoot != null) {
            return bestRoot;
        }
        try {
            AccessibilityNodeInfo active = getRootInActiveWindow();
            if (active != null) {
                CharSequence pkgSeq = active.getPackageName();
                String pkg = pkgSeq == null ? "" : pkgSeq.toString();
                if (!isIgnoredPackage(pkg)) {
                    return active;
                }
                active.recycle();
            }
        } catch (Throwable ignored) {
        }
        return null;
    }

    private void captureActiveWindowInternal(String fallbackPkg, long now) {
        AccessibilityNodeInfo root = null;
        try {
            root = findForegroundAppRoot();
            if (root == null) {
                return;
            }
            String resolvedPkg = fallbackPkg;
            CharSequence rootPkg = root.getPackageName();
            if (rootPkg != null && rootPkg.length() > 0) {
                resolvedPkg = rootPkg.toString();
            }
            if (isIgnoredPackage(resolvedPkg)) {
                return;
            }

            int screenWidth = getResources().getDisplayMetrics().widthPixels;
            int screenHeight = getResources().getDisplayMetrics().heightPixels;
            List<MessageEntry> whatsappMessages = new ArrayList<MessageEntry>();
            List<MessageEntry> genericLines = new ArrayList<MessageEntry>();
            String[] contactNameOut = new String[]{""};
            int[] visited = new int[]{0};
            collectVisibleText(
                    root,
                    0,
                    visited,
                    isWhatsAppPackage(resolvedPkg),
                    screenWidth,
                    screenHeight,
                    contactNameOut,
                    whatsappMessages,
                    genericLines);

            List<MessageEntry> chosen;
            String mode;
            if (!whatsappMessages.isEmpty()) {
                chosen = whatsappMessages;
                mode = "whatsapp_ids";
            } else {
                chosen = genericLines;
                mode = "generic";
            }
            if (chosen.isEmpty()) {
                return;
            }

            // Keep the most recent tail within MAX_LINES and MAX_CONTEXT_CHARS
            int start = Math.max(0, chosen.size() - MAX_LINES);
            List<MessageEntry> tail = new ArrayList<MessageEntry>();
            int totalChars = 0;
            for (int i = chosen.size() - 1; i >= start; i--) {
                MessageEntry entry = chosen.get(i);
                int addedLen = entry.text.length() + 18;
                if (totalChars + addedLen > MAX_CONTEXT_CHARS && !tail.isEmpty()) {
                    break;
                }
                tail.add(entry);
                totalChars += addedLen;
            }
            Collections.reverse(tail);

            String contactName = contactNameOut[0] == null ? "" : contactNameOut[0].trim();
            String formatted = formatNativeMessageThread(tail, contactName);
            if (!formatted.isEmpty()) {
                latestMessages = Collections.unmodifiableList(tail);
                latestContactName = contactName;
                latestContext = formatted;
                latestPackage = resolvedPkg;
                latestCaptureMode = mode;
                latestLineCount = tail.size();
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

    /**
     * Formats captured chat messages in Gboard's exact native {@code aibf.a(aita)}
     * conversation thread syntax so {@code {RELATED_TEXT}} templates parse speaker
     * turns cleanly.
     */
    private static String formatNativeMessageThread(
            List<MessageEntry> entries, String contactName) {
        if (entries == null || entries.isEmpty()) {
            return "";
        }
        String safeContact = contactName == null ? "" : contactName.trim();
        StringBuilder sb = new StringBuilder("On-screen message thread:\n");
        for (int i = 0; i < entries.size(); i++) {
            MessageEntry entry = entries.get(i);
            if (entry.isSent) {
                sb.append("User: ");
            } else if (!safeContact.isEmpty()) {
                sb.append(safeContact).append(": ");
            } else {
                sb.append("Partner: ");
            }
            sb.append(entry.text).append('\n');
        }
        return sb.toString();
    }

    private static void collectVisibleText(
            AccessibilityNodeInfo node,
            int depth,
            int[] visited,
            boolean isWhatsApp,
            int screenWidth,
            int screenHeight,
            String[] contactNameOut,
            List<MessageEntry> whatsappOut,
            List<MessageEntry> genericOut) {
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
                String normalized = text.toString()
                        .replace('\r', ' ')
                        .replace('\n', ' ')
                        .trim();
                String viewId = node.getViewIdResourceName();
                if (isWhatsApp
                        && contactNameOut[0].isEmpty()
                        && isWhatsAppContactNameViewId(viewId)
                        && !normalized.isEmpty()) {
                    contactNameOut[0] = normalized;
                } else if (isUsefulChatLine(normalized)) {
                    Rect bounds = new Rect();
                    try {
                        node.getBoundsInScreen(bounds);
                    } catch (Throwable ignored) {
                    }
                    boolean isSent = isRightAlignedBubble(bounds, screenWidth);
                    if (isWhatsApp && isWhatsAppMessageViewId(viewId)) {
                        appendUniqueEntry(whatsappOut, isSent, normalized);
                    } else if (!isInChromeRegion(bounds, screenHeight)) {
                        appendUniqueEntry(genericOut, isSent, normalized);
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
                    collectVisibleText(
                            child, depth + 1, visited, isWhatsApp, screenWidth, screenHeight,
                            contactNameOut, whatsappOut, genericOut);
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

    private static boolean isRightAlignedBubble(Rect bounds, int screenWidth) {
        if (bounds == null || screenWidth <= 0 || bounds.width() <= 0) {
            return false;
        }
        int leftMargin = bounds.left;
        int rightMargin = screenWidth - bounds.right;
        return leftMargin > rightMargin + Math.round(screenWidth * 0.04f);
    }

    private static boolean isWhatsAppContactNameViewId(String viewId) {
        if (viewId == null || viewId.isEmpty()) {
            return false;
        }
        return viewId.endsWith(":id/conversation_contact_name");
    }

    private static boolean isWhatsAppMessageViewId(String viewId) {
        if (viewId == null || viewId.isEmpty()) {
            return false;
        }
        return viewId.endsWith(":id/message_text")
                || viewId.endsWith(":id/caption")
                || viewId.endsWith(":id/quoted_text");
    }

    private static boolean isInChromeRegion(Rect bounds, int screenHeight) {
        if (bounds == null || screenHeight <= 0) {
            return false;
        }
        if (bounds.bottom <= screenHeight * 0.11f) {
            return true;
        }
        if (bounds.top >= screenHeight * 0.88f) {
            return true;
        }
        return false;
    }

    private static boolean isUsefulChatLine(String line) {
        if (line == null || line.length() < 2) {
            return false;
        }
        if (TIME_PATTERN.matcher(line).matches()) {
            return false;
        }
        if (PURE_NUMBER_OR_PHONE.matcher(line).matches()) {
            return false;
        }
        String lower = line.toLowerCase(Locale.US);
        if ("today".equals(lower)
                || "yesterday".equals(lower)
                || "online".equals(lower)
                || "typing...".equals(lower)
                || "message".equals(lower)
                || "type a message".equals(lower)
                || "unread messages".equals(lower)
                || lower.startsWith("last seen ")
                || lower.contains("end-to-end encrypted")
                || lower.contains("security code changed")
                || lower.contains("tap to learn more")) {
            return false;
        }
        return true;
    }

    private static void appendUniqueEntry(List<MessageEntry> out, boolean isSent, String value) {
        if (out.isEmpty() || !value.equals(out.get(out.size() - 1).text)) {
            out.add(new MessageEntry(isSent, value));
        }
    }

    @Override
    public void onInterrupt() {
    }

    @Override
    public void onDestroy() {
        connected = false;
        removeGlowOverlayOnMainThread();
        activeServiceRef = new WeakReference<GboardScreenContextAccessibilityService>(null);
        super.onDestroy();
    }

    public static boolean isConnected() {
        return connected;
    }

    public static boolean isServiceEnabledInSettings(Context context) {
        if (connected) {
            return true;
        }
        if (context == null) {
            return false;
        }
        try {
            String enabledServices = Settings.Secure.getString(
                    context.getContentResolver(),
                    Settings.Secure.ENABLED_ACCESSIBILITY_SERVICES);
            if (enabledServices == null || enabledServices.isEmpty()) {
                return false;
            }
            String fullClassName = GboardScreenContextAccessibilityService.class.getName();
            String pkg = context.getPackageName();
            String flat = new ComponentName(pkg, fullClassName).flattenToString();
            String flatShort = new ComponentName(pkg, fullClassName).flattenToShortString();
            return enabledServices.contains(flat)
                    || enabledServices.contains(flatShort)
                    || enabledServices.contains(fullClassName);
        } catch (Throwable ignored) {
            return false;
        }
    }

    public static void openAccessibilitySettings(Context context) {
        if (context == null) {
            return;
        }
        try {
            Intent intent = new Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS);
            String componentKey = new ComponentName(
                    context.getPackageName(),
                    GboardScreenContextAccessibilityService.class.getName()).flattenToString();
            Bundle args = new Bundle();
            args.putString(":settings:fragment_args_key", componentKey);
            intent.putExtra(":settings:fragment_args_key", componentKey);
            intent.putExtra(":settings:show_fragment_args", args);
            if (!(context instanceof android.app.Activity)) {
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            }
            context.startActivity(intent);
        } catch (Throwable t) {
            try {
                Intent fallback = new Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS);
                fallback.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                context.startActivity(fallback);
            } catch (Throwable ignored) {
            }
        }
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

    private static List<MessageEntry> getRecentMessages() {
        List<MessageEntry> msgs = latestMessages;
        if (msgs == null || msgs.isEmpty()) {
            return Collections.emptyList();
        }
        long age = System.currentTimeMillis() - latestTimestampMs;
        if (age < 0L || age > CONTEXT_TTL_MS) {
            return Collections.emptyList();
        }
        return msgs;
    }

    private static void refreshIfStale() {
        GboardScreenContextAccessibilityService service = activeServiceRef.get();
        if (service == null || !connected) {
            return;
        }
        long now = System.currentTimeMillis();
        if (latestContext == null
                || latestContext.isEmpty()
                || (now - latestTimestampMs) > LIVE_REFRESH_STALE_MS) {
            service.captureActiveWindowInternal(latestPackage, now);
        }
    }

    private static Field findMemoizedSizeField(Class<?> cls) {
        Class<?> cur = cls;
        while (cur != null && cur != Object.class) {
            try {
                Field f = cur.getDeclaredField("memoizedSerializedSize");
                if (f.getType() == int.class) {
                    f.setAccessible(true);
                    return f;
                }
            } catch (Throwable ignored) {
            }
            cur = cur.getSuperclass();
        }
        return null;
    }

    /**
     * Registers the obfuscated binary class names of Gboard's
     * {@code SuperIconConversationData} ({@code aita}) and
     * {@code SuperIconConversationMessage} ({@code aitd}) classes from
     * {@code SmartReplySuggestionFetcher.<clinit>}.
     */
    public static void configureConversationClasses(
            String conversationClassName, String messageClassName) {
        if (conversationClassName != null && !conversationClassName.isEmpty()) {
            configuredConversationClassName = conversationClassName;
        }
        if (messageClassName != null && !messageClassName.isEmpty()) {
            configuredMessageClassName = messageClassName;
        }
    }

    /**
     * Hooked into {@code SmartReplySuggestionFetcher.b(aicp)}: when Gboard's native
     * {@code Optional<SuperIconConversationData>} is empty, synthesizes a real
     * {@code SuperIconConversationData} from the captured chat bubbles so Zero-State
     * Smart Reply chips trigger natively.
     */
    public static Object provideConversationDataIfEmpty(Object existingOptional) {
        if (existingOptional == null) {
            return null;
        }
        try {
            Class<?> optClass = existingOptional.getClass();
            Method isPresentMethod = cachedOptionalIsPresent;
            Method ofMethod = cachedOptionalOf;
            if (cachedOptionalClass != optClass || isPresentMethod == null || ofMethod == null) {
                isPresentMethod = optClass.getMethod("isPresent");
                ofMethod = optClass.getMethod("of", Object.class);
                cachedOptionalIsPresent = isPresentMethod;
                cachedOptionalOf = ofMethod;
                cachedOptionalClass = optClass;
            }
            Object present = isPresentMethod.invoke(existingOptional);
            if (Boolean.TRUE.equals(present)) {
                return existingOptional;
            }

            refreshIfStale();
            List<MessageEntry> messages = getRecentMessages();
            if (messages.isEmpty()) {
                return existingOptional;
            }

            String convClassName = configuredConversationClassName;
            String msgClassName = configuredMessageClassName;
            if (convClassName == null || convClassName.isEmpty()
                    || msgClassName == null || msgClassName.isEmpty()) {
                return existingOptional;
            }

            Constructor<?> convCtor = cachedConversationCtor;
            Constructor<?> msgCtor = cachedMessageCtor;
            if (convCtor == null || msgCtor == null) {
                ClassLoader loader = optClass.getClassLoader();
                if (loader == null) {
                    loader = GboardScreenContextAccessibilityService.class.getClassLoader();
                }
                Class<?> convClass = Class.forName(convClassName, false, loader);
                Class<?> msgClass = Class.forName(msgClassName, false, loader);
                convCtor = convClass.getDeclaredConstructor(List.class, String.class);
                convCtor.setAccessible(true);
                msgCtor = msgClass.getDeclaredConstructor(
                        boolean.class, String.class, String.class, String.class);
                msgCtor.setAccessible(true);
                cachedConversationCtor = convCtor;
                cachedMessageCtor = msgCtor;
            }

            String safeContact = latestContactName == null ? "" : latestContactName.trim();
            List<Object> builtMessages = new ArrayList<Object>(messages.size());
            boolean lastIsSent = false;
            for (int i = 0; i < messages.size(); i++) {
                MessageEntry entry = messages.get(i);
                lastIsSent = entry.isSent;
                String contact = entry.isSent ? "" : safeContact;
                builtMessages.add(msgCtor.newInstance(entry.isSent, "", contact, entry.text));
            }

            String pkg = latestPackage == null ? "" : latestPackage;
            Object conversationData = convCtor.newInstance(builtMessages, pkg);
            Object wrapped = ofMethod.invoke(null, conversationData);
            if (wrapped != null) {
                Log.w(TAG, LOG_PREFIX
                        + "provided SuperIconConversationData for SmartReply"
                        + " (pkg=" + pkg
                        + ", mode=" + latestCaptureMode
                        + ", msgs=" + builtMessages.size()
                        + ", lastIsSent=" + lastIsSent + ")");
                triggerEdgeGlowAnimation();
                return wrapped;
            }
        } catch (Throwable t) {
            Log.w(TAG, LOG_PREFIX + "failed to provide SmartReply conversation data", t);
        }
        return existingOptional;
    }

    /**
     * Populates {@code adzb.d} ({@code {RELATED_TEXT}}, bitmask bit {@code 2}) of the
     * ModularPromptTemplates input proto with the native {@code aibf.a(aita)}-formatted
     * conversation thread when native ASI context is empty.
     */
    public static void enrichPromptProto(Object promptProto) {
        if (promptProto == null) {
            return;
        }
        refreshIfStale();
        String screenContext = getRecentContext();
        if (screenContext == null || screenContext.isEmpty()) {
            Log.i(TAG, LOG_PREFIX
                    + "skipping prompt enrichment: no recent screen context (connected="
                    + connected + ")");
            return;
        }
        try {
            Class<?> cls = promptProto.getClass();
            Field bitmaskField = cachedBitmaskField;
            Field relatedTextField = cachedRelatedTextField;
            Field memoizedSizeField = cachedMemoizedSizeField;
            if (cachedProtoClass != cls || bitmaskField == null || relatedTextField == null) {
                bitmaskField = cls.getDeclaredField("b");
                bitmaskField.setAccessible(true);
                relatedTextField = cls.getDeclaredField("d");
                relatedTextField.setAccessible(true);
                if (bitmaskField.getType() != int.class
                        || relatedTextField.getType() != String.class) {
                    Log.w(TAG, LOG_PREFIX + "unexpected prompt proto field types on "
                            + cls.getName());
                    return;
                }
                memoizedSizeField = findMemoizedSizeField(cls);
                cachedBitmaskField = bitmaskField;
                cachedRelatedTextField = relatedTextField;
                cachedMemoizedSizeField = memoizedSizeField;
                cachedProtoClass = cls;
            }
            Object existingObj = relatedTextField.get(promptProto);
            String existing = existingObj instanceof String ? ((String) existingObj).trim() : "";
            if (!existing.isEmpty()) {
                return;
            }
            relatedTextField.set(promptProto, screenContext);
            int bitmask = bitmaskField.getInt(promptProto);
            bitmaskField.setInt(promptProto, bitmask | 2);
            if (memoizedSizeField != null) {
                try {
                    memoizedSizeField.setInt(promptProto, -1);
                } catch (Throwable ignored) {
                }
            }
            Log.w(TAG, LOG_PREFIX
                    + "injected native thread context into adzb.d"
                    + " (pkg=" + latestPackage
                    + ", mode=" + latestCaptureMode
                    + ", lines=" + latestLineCount
                    + ", contact=" + (latestContactName.isEmpty() ? "<none>" : "set")
                    + ", ctxLen=" + screenContext.length() + ")");
            triggerEdgeGlowAnimation();
        } catch (Throwable t) {
            Log.w(TAG, LOG_PREFIX + "failed to enrich prompt proto", t);
        }
    }

    /**
     * Post-return check on {@code ModularPromptTemplates.a/.b}: verifies whether the
     * rendered prompt template actually included the {@code adzb.d} thread context.
     * If the built-in template omitted {@code adzb.d}, prepends the thread context
     * cleanly to the rendered prompt so the LLM still receives the conversation.
     */
    public static String inspectAndEnrichRenderedPrompt(String renderedPrompt) {
        if (renderedPrompt == null || renderedPrompt.isEmpty()) {
            return renderedPrompt;
        }
        String screenContext = getRecentContext();
        if (screenContext == null || screenContext.isEmpty()) {
            return renderedPrompt;
        }
        boolean hasThread = renderedPrompt.contains("On-screen message thread:");
        if (hasThread) {
            Log.w(TAG, LOG_PREFIX
                    + "rendered prompt includes thread context"
                    + " (renderedLen=" + renderedPrompt.length()
                    + ", pkg=" + latestPackage + ")");
            return renderedPrompt;
        }
        String enriched = screenContext.trim() + "\n\n" + renderedPrompt;
        Log.w(TAG, LOG_PREFIX
                + "built-in template omitted adzb.d; prepended thread context to rendered prompt"
                + " (origLen=" + renderedPrompt.length()
                + ", newLen=" + enriched.length()
                + ", pkg=" + latestPackage + ")");
        return enriched;
    }

    /**
     * Plays a slow, fluid Material You Expressive edge-glow wash around the screen
     * perimeter using {@link WindowManager.LayoutParams#TYPE_ACCESSIBILITY_OVERLAY}.
     */
    private static void triggerEdgeGlowAnimation() {
        final GboardScreenContextAccessibilityService service = activeServiceRef.get();
        if (service == null || !connected) {
            return;
        }
        long now = System.currentTimeMillis();
        if (now - lastGlowMs < GLOW_DEBOUNCE_MS) {
            return;
        }
        lastGlowMs = now;
        MAIN_HANDLER.post(new Runnable() {
            @Override
            public void run() {
                service.showGlowOverlayOnMainThread();
            }
        });
    }

    private void showGlowOverlayOnMainThread() {
        try {
            WindowManager wm = (WindowManager) getSystemService(WINDOW_SERVICE);
            if (wm == null) {
                return;
            }
            removeGlowOverlayOnMainThread();

            final ExpressiveEdgeGlowView view = new ExpressiveEdgeGlowView(this);
            WindowManager.LayoutParams params = new WindowManager.LayoutParams(
                    WindowManager.LayoutParams.MATCH_PARENT,
                    WindowManager.LayoutParams.MATCH_PARENT,
                    WindowManager.LayoutParams.TYPE_ACCESSIBILITY_OVERLAY,
                    WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE
                            | WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE
                            | WindowManager.LayoutParams.FLAG_NOT_TOUCH_MODAL
                            | WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN
                            | WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS,
                    PixelFormat.TRANSLUCENT);
            if (Build.VERSION.SDK_INT >= 30) {
                params.layoutInDisplayCutoutMode =
                        WindowManager.LayoutParams.LAYOUT_IN_DISPLAY_CUTOUT_MODE_ALWAYS;
            } else if (Build.VERSION.SDK_INT >= 28) {
                params.layoutInDisplayCutoutMode =
                        WindowManager.LayoutParams.LAYOUT_IN_DISPLAY_CUTOUT_MODE_SHORT_EDGES;
            }
            params.setTitle("GboardExpressiveScreenEdgeGlow");

            wm.addView(view, params);
            activeGlowView = view;
            view.startFluidAnimation(GLOW_DURATION_MS, new Runnable() {
                @Override
                public void run() {
                    if (activeGlowView == view) {
                        removeGlowOverlayOnMainThread();
                    }
                }
            });
        } catch (Throwable t) {
            Log.w(TAG, LOG_PREFIX + "edge glow overlay failed", t);
        }
    }

    private void removeGlowOverlayOnMainThread() {
        ExpressiveEdgeGlowView view = activeGlowView;
        activeGlowView = null;
        if (view == null) {
            return;
        }
        try {
            view.cancelAnimation();
        } catch (Throwable ignored) {
        }
        try {
            WindowManager wm = (WindowManager) getSystemService(WINDOW_SERVICE);
            if (wm != null) {
                wm.removeViewImmediate(view);
            }
        } catch (Throwable ignored) {
        }
    }

    static void setContextForTesting(String context, long timestampMs) {
        latestContext = context == null ? "" : context;
        latestTimestampMs = timestampMs;
    }

    /**
     * Fluid, slow Material You Expressive edge-glow view.
     * Pulls live Monet dynamic accent colors from the system wallpaper on Android 12+
     * and draws soft, atmospheric inward-bleeding gradients along all four screen edges
     * that gently drift and breathe without hard borders.
     */
    private static final class ExpressiveEdgeGlowView extends View {
        private final int[] palette;
        private final Paint edgePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        private ValueAnimator animator;
        private float progress = 0f;

        ExpressiveEdgeGlowView(Context context) {
            super(context);
            this.palette = resolveMaterialYouPalette(context);
        }

        private static int[] resolveMaterialYouPalette(Context context) {
            if (Build.VERSION.SDK_INT >= 31) {
                try {
                    int c1 = context.getColor(android.R.color.system_accent1_400);
                    int c2 = context.getColor(android.R.color.system_accent1_200);
                    int c3 = context.getColor(android.R.color.system_accent2_300);
                    int c4 = context.getColor(android.R.color.system_accent3_300);
                    return new int[]{c1, c2, c3, c4};
                } catch (Throwable ignored) {
                }
            }
            // Soft Material 3 Expressive tonal fallback
            return new int[]{
                    0xFF7B9EFF,
                    0xFFB4A0FF,
                    0xFFF29BC3,
                    0xFF8CD5F8
            };
        }

        void startFluidAnimation(long durationMs, final Runnable onComplete) {
            cancelAnimation();
            animator = ValueAnimator.ofFloat(0f, 1f);
            animator.setDuration(durationMs);
            animator.setInterpolator(new LinearInterpolator());
            animator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                @Override
                public void onAnimationUpdate(ValueAnimator animation) {
                    progress = (Float) animation.getAnimatedValue();
                    invalidate();
                }
            });
            animator.addListener(new AnimatorListenerAdapter() {
                @Override
                public void onAnimationEnd(Animator animation) {
                    if (onComplete != null) {
                        onComplete.run();
                    }
                }
            });
            animator.start();
        }

        void cancelAnimation() {
            if (animator != null) {
                animator.cancel();
                animator = null;
            }
        }

        private static int blendColors(int c1, int c2, float ratio) {
            float inv = 1f - ratio;
            int r = Math.round(Color.red(c1) * inv + Color.red(c2) * ratio);
            int g = Math.round(Color.green(c1) * inv + Color.green(c2) * ratio);
            int b = Math.round(Color.blue(c1) * inv + Color.blue(c2) * ratio);
            return Color.rgb(r, g, b);
        }

        private int samplePalette(float phase) {
            float wrapped = phase - (float) Math.floor(phase);
            float scaled = wrapped * palette.length;
            int idx0 = ((int) Math.floor(scaled)) % palette.length;
            int idx1 = (idx0 + 1) % palette.length;
            return blendColors(palette[idx0], palette[idx1], scaled - (float) Math.floor(scaled));
        }

        private static int withAlpha(int rgb, float alpha01) {
            int a = Math.max(0, Math.min(255, Math.round(alpha01 * 255f)));
            return Color.argb(a, Color.red(rgb), Color.green(rgb), Color.blue(rgb));
        }

        @Override
        protected void onDraw(Canvas canvas) {
            super.onDraw(canvas);
            int w = getWidth();
            int h = getHeight();
            if (w <= 0 || h <= 0) {
                return;
            }

            // Slow, organic fade-in (0..18%), gentle breathing sustain (18..72%), soft dissolve (72..100%)
            float envelope;
            if (progress < 0.18f) {
                float t = progress / 0.18f;
                envelope = t * t * (3f - 2f * t);
            } else if (progress > 0.72f) {
                float t = (1f - progress) / 0.28f;
                envelope = t * t * (3f - 2f * t);
            } else {
                float wave = (float) Math.sin((progress - 0.18f) / 0.54f * Math.PI * 2.0);
                envelope = 0.86f + 0.14f * wave;
            }
            if (envelope <= 0.004f) {
                return;
            }

            float density = getResources().getDisplayMetrics().density;
            float breathDepth = 1f + 0.16f * (float) Math.sin(progress * Math.PI * 2.0);
            float bleedV = 34f * density * breathDepth;
            float bleedH = 26f * density * breathDepth;

            // Slowly drift Material You colors across the 4 edges out of phase
            float drift = progress * 0.85f;
            int topColor = samplePalette(drift);
            int rightColor = samplePalette(drift + 0.25f);
            int bottomColor = samplePalette(drift + 0.50f);
            int leftColor = samplePalette(drift + 0.75f);

            float peakAlpha = 0.42f * envelope;
            float midAlpha = 0.15f * envelope;

            // Top soft edge wash
            edgePaint.setShader(new LinearGradient(
                    0f, 0f, 0f, bleedV,
                    new int[]{withAlpha(topColor, peakAlpha), withAlpha(topColor, midAlpha), Color.TRANSPARENT},
                    new float[]{0f, 0.42f, 1f},
                    Shader.TileMode.CLAMP));
            canvas.drawRect(0f, 0f, w, bleedV, edgePaint);

            // Bottom soft edge wash
            edgePaint.setShader(new LinearGradient(
                    0f, h, 0f, h - bleedV,
                    new int[]{withAlpha(bottomColor, peakAlpha), withAlpha(bottomColor, midAlpha), Color.TRANSPARENT},
                    new float[]{0f, 0.42f, 1f},
                    Shader.TileMode.CLAMP));
            canvas.drawRect(0f, h - bleedV, w, h, edgePaint);

            // Left soft edge wash
            edgePaint.setShader(new LinearGradient(
                    0f, 0f, bleedH, 0f,
                    new int[]{withAlpha(leftColor, peakAlpha), withAlpha(leftColor, midAlpha), Color.TRANSPARENT},
                    new float[]{0f, 0.42f, 1f},
                    Shader.TileMode.CLAMP));
            canvas.drawRect(0f, 0f, bleedH, h, edgePaint);

            // Right soft edge wash
            edgePaint.setShader(new LinearGradient(
                    w, 0f, w - bleedH, 0f,
                    new int[]{withAlpha(rightColor, peakAlpha), withAlpha(rightColor, midAlpha), Color.TRANSPARENT},
                    new float[]{0f, 0.42f, 1f},
                    Shader.TileMode.CLAMP));
            canvas.drawRect(w - bleedH, 0f, w, h, edgePaint);
        }
    }
}
