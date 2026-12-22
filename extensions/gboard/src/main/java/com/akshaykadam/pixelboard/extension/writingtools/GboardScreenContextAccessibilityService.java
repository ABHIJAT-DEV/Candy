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
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PixelFormat;
import android.graphics.RectF;
import android.graphics.SweepGradient;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.util.Log;
import android.view.RoundedCorner;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.LinearInterpolator;

import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

/**
 * Optional non-root AccessibilityService that captures recent visible chat/screen text
 * from the active foreground app and exposes it to Writing Tools V2 when Pixel's
 * privileged Android System Intelligence context provider is unavailable.
 *
 * Also renders a hardware-accelerated Material 3 Expressive neural edge-glow animation
 * around the screen perimeter via {@link WindowManager.LayoutParams#TYPE_ACCESSIBILITY_OVERLAY}
 * whenever screen context is fed into Writing Tools V2.
 */
public final class GboardScreenContextAccessibilityService extends AccessibilityService {
    private static final String TAG = "GboardPatches";
    private static final String LOG_PREFIX = "[gboard-screen-context] ";
    private static final long MIN_SCAN_INTERVAL_MS = 400L;
    private static final long LIVE_REFRESH_STALE_MS = 800L;
    private static final long CONTEXT_TTL_MS = 120_000L;
    private static final long GLOW_DURATION_MS = 1850L;
    private static final int MAX_DEPTH = 32;
    private static final int MAX_NODES = 350;
    private static final int MAX_LINES = 20;
    private static final int MAX_CONTEXT_CHARS = 1500;

    private static final Handler MAIN_HANDLER = new Handler(Looper.getMainLooper());
    private static volatile WeakReference<GboardScreenContextAccessibilityService> activeServiceRef =
            new WeakReference<GboardScreenContextAccessibilityService>(null);
    private static volatile boolean connected = false;
    private static volatile String latestContext = "";
    private static volatile String latestPackage = "";
    private static volatile long latestTimestampMs = 0L;
    private static volatile long lastScanMs = 0L;
    private static volatile Class<?> cachedProtoClass = null;
    private static volatile Field cachedBitmaskField = null;
    private static volatile Field cachedRelatedTextField = null;

    private NeuralEdgeGlowView activeGlowView;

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
        MAIN_HANDLER.postDelayed(new Runnable() {
            @Override
            public void run() {
                if (connected) {
                    showGlowOverlayOnMainThread();
                }
            }
        }, 300L);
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
        return pkg == null
                || pkg.isEmpty()
                || pkg.equals(getPackageName())
                || "com.android.systemui".equals(pkg)
                || "com.google.android.inputmethod.latin".equals(pkg);
    }

    private void captureActiveWindowInternal(String fallbackPkg, long now) {
        AccessibilityNodeInfo root = null;
        try {
            root = getRootInActiveWindow();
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
                latestPackage = resolvedPkg;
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

    /**
     * Populates the conversation-context field ({@code adzb.d}, bitmask bit {@code 2})
     * on the ModularPromptTemplates input proto when no native ASI conversation text
     * is present and recent Accessibility screen text is available.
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
                cachedBitmaskField = bitmaskField;
                cachedRelatedTextField = relatedTextField;
                cachedProtoClass = cls;
            }
            Object existing = relatedTextField.get(promptProto);
            if (existing instanceof String && !((String) existing).trim().isEmpty()) {
                Log.i(TAG, LOG_PREFIX
                        + "prompt proto already has relatedText (len="
                        + ((String) existing).length() + "); keeping native context");
                return;
            }
            relatedTextField.set(promptProto, screenContext);
            int bitmask = bitmaskField.getInt(promptProto);
            bitmaskField.setInt(promptProto, bitmask | 2);
            Log.w(TAG, LOG_PREFIX
                    + "injected screen context into ModularPromptTemplates proto"
                    + " (pkg=" + latestPackage + ", len=" + screenContext.length() + ")");
            triggerEdgeGlowAnimation();
        } catch (Throwable t) {
            Log.w(TAG, LOG_PREFIX + "failed to enrich prompt proto", t);
        }
    }

    /**
     * Plays a smooth Material 3 Expressive neural edge-glow sweep around the screen
     * perimeter using {@link WindowManager.LayoutParams#TYPE_ACCESSIBILITY_OVERLAY}.
     */
    public static void triggerEdgeGlowAnimation() {
        final GboardScreenContextAccessibilityService service = activeServiceRef.get();
        if (service == null || !connected) {
            return;
        }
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

            final NeuralEdgeGlowView view = new NeuralEdgeGlowView(this);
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
            params.setTitle("GboardNeuralScreenContextGlow");

            wm.addView(view, params);
            activeGlowView = view;
            view.startPulseAnimation(GLOW_DURATION_MS, new Runnable() {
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
        NeuralEdgeGlowView view = activeGlowView;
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
     * Hardware-accelerated Material 3 Expressive neural edge-glow view.
     * Draws concentric iridescent sweep-gradient ribbons hugging the screen edges
     * and rounded display corners.
     */
    private static final class NeuralEdgeGlowView extends View {
        private static final int[] NEURAL_COLORS = new int[]{
                0xFF4285F4, // Google Blue
                0xFF24C1E0, // Luminous Cyan
                0xFF9B72CB, // Gemini Violet
                0xFFD96570, // Expressive Coral/Magenta
                0xFFF9AB00, // Warm Amber Glow
                0xFF4285F4  // Seamless loop back to Blue
        };
        private static final float[] NEURAL_POSITIONS = new float[]{
                0.00f, 0.20f, 0.44f, 0.66f, 0.84f, 1.00f
        };

        private final Paint[] glowPaints = new Paint[5];
        private final float[] strokeWidthsDp = new float[]{24f, 15f, 9f, 4.2f, 1.8f};
        private final float[] baseAlphas = new float[]{0.14f, 0.25f, 0.44f, 0.92f, 0.65f};
        private final Matrix gradientMatrix = new Matrix();
        private final RectF borderRect = new RectF();
        private SweepGradient sweepGradient;
        private ValueAnimator animator;
        private float progress = 0f;
        private float cornerRadiusPx = -1f;

        NeuralEdgeGlowView(Context context) {
            super(context);
            float density = context.getResources().getDisplayMetrics().density;
            for (int i = 0; i < glowPaints.length; i++) {
                Paint p = new Paint(Paint.ANTI_ALIAS_FLAG);
                p.setStyle(Paint.Style.STROKE);
                p.setStrokeCap(Paint.Cap.ROUND);
                p.setStrokeJoin(Paint.Join.ROUND);
                p.setStrokeWidth(strokeWidthsDp[i] * density);
                if (i == glowPaints.length - 1) {
                    p.setColor(0xFFFFFFFF);
                }
                glowPaints[i] = p;
            }
        }

        @Override
        protected void onSizeChanged(int w, int h, int oldw, int oldh) {
            super.onSizeChanged(w, h, oldw, oldh);
            if (w > 0 && h > 0) {
                sweepGradient = new SweepGradient(
                        w * 0.5f, h * 0.5f, NEURAL_COLORS, NEURAL_POSITIONS);
                for (int i = 0; i < glowPaints.length - 1; i++) {
                    glowPaints[i].setShader(sweepGradient);
                }
                cornerRadiusPx = resolveDisplayCornerRadiusPx();
            }
        }

        private float resolveDisplayCornerRadiusPx() {
            if (Build.VERSION.SDK_INT >= 31) {
                try {
                    WindowInsets insets = getRootWindowInsets();
                    if (insets != null) {
                        RoundedCorner topLeft =
                                insets.getRoundedCorner(RoundedCorner.POSITION_TOP_LEFT);
                        if (topLeft != null && topLeft.getRadius() > 0) {
                            return topLeft.getRadius();
                        }
                    }
                } catch (Throwable ignored) {
                }
            }
            return 36f * getResources().getDisplayMetrics().density;
        }

        void startPulseAnimation(long durationMs, final Runnable onComplete) {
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

        @Override
        protected void onDraw(Canvas canvas) {
            super.onDraw(canvas);
            int w = getWidth();
            int h = getHeight();
            if (w <= 0 || h <= 0 || sweepGradient == null) {
                return;
            }

            // Smooth cubic fade-in (0..15%), gentle neural breath (15..76%), cubic fade-out (76..100%)
            float envelope;
            if (progress < 0.15f) {
                float t = progress / 0.15f;
                envelope = 1f - (1f - t) * (1f - t) * (1f - t);
            } else if (progress > 0.76f) {
                float t = (1f - progress) / 0.24f;
                envelope = t * t * (3f - 2f * t);
            } else {
                float breath = (float) Math.sin((progress - 0.15f) / 0.61f * Math.PI * 2.0);
                envelope = 0.88f + 0.12f * breath;
            }
            if (envelope <= 0.005f) {
                return;
            }

            float angle = -90f + (progress * 420f);
            gradientMatrix.reset();
            gradientMatrix.setRotate(angle, w * 0.5f, h * 0.5f);
            sweepGradient.setLocalMatrix(gradientMatrix);

            float density = getResources().getDisplayMetrics().density;
            float baseRadius = cornerRadiusPx > 0 ? cornerRadiusPx : (36f * density);

            for (int i = 0; i < glowPaints.length; i++) {
                Paint paint = glowPaints[i];
                int alpha = Math.max(0, Math.min(255, Math.round(255f * baseAlphas[i] * envelope)));
                paint.setAlpha(alpha);
                float inset = Math.max(1.5f * density, paint.getStrokeWidth() * 0.35f);
                borderRect.set(inset, inset, w - inset, h - inset);
                float radius = Math.max(8f * density, baseRadius - inset * 0.45f);
                canvas.drawRoundRect(borderRect, radius, radius, paint);
            }
        }
    }
}
