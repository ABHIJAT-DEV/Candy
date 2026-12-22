package com.akshaykadam.pixelboard.extension.writingtools;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.WeakHashMap;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;

/**
 * Injects a Personalized replies toggle into the stock Gboard
 * "Corrections &amp; suggestions" settings page — the page Writing Tools
 * Settings opens. Stock 18.8.4 has no personalized row there, so without
 * this the toggle only exists in Patch settings. Fail-soft: any mismatch
 * leaves the stock page untouched.
 */
public final class GboardPersonalizedSettingsRowRuntime {
    private static final String TAG = "GboardPatches";
    private static final String ROW_TAG = "gboard_personalized_replies_row";
    private static final String PAGE_TITLE = "Corrections & suggestions";
    private static final String PAGE_MARKER = "Suggestion strip";
    private static final java.util.Set<View> OBSERVED = Collections.newSetFromMap(
            new WeakHashMap<View, Boolean>());
    private static long lastScanMs;

    private GboardPersonalizedSettingsRowRuntime() {
    }

    public static void scheduleInstall(Object receiver) {
        if (!(receiver instanceof Activity)) {
            return;
        }
        final WeakReference<Activity> ref = new WeakReference<>((Activity) receiver);
        try {
            Activity activity = ref.get();
            if (activity == null || activity.getWindow() == null) {
                return;
            }
            final View decor = activity.getWindow().getDecorView();
            synchronized (OBSERVED) {
                if (!OBSERVED.add(decor)) {
                    return;
                }
            }
            decor.getViewTreeObserver().addOnGlobalLayoutListener(
                    new ViewTreeObserver.OnGlobalLayoutListener() {
                        @Override
                        public void onGlobalLayout() {
                            long now = System.currentTimeMillis();
                            if (now - lastScanMs < 250L) {
                                return;
                            }
                            lastScanMs = now;
                            Activity current = ref.get();
                            if (current != null) {
                                tryInstall(current);
                            }
                        }
                    });
        } catch (Throwable ignored) {
        }
    }

    static boolean isCorrectionsPage(boolean hasTitle, boolean hasMarker) {
        return hasTitle && hasMarker;
    }

    private static void tryInstall(Activity activity) {
        try {
            if (activity.isFinishing()
                    || (Build.VERSION.SDK_INT >= 17 && activity.isDestroyed())) {
                return;
            }
            View decor = activity.getWindow() != null
                    ? activity.getWindow().getDecorView() : null;
            if (!(decor instanceof ViewGroup)) {
                return;
            }
            ViewGroup root = (ViewGroup) decor;
            boolean hasTitle = containsText(root, PAGE_TITLE, 0);
            boolean hasMarker = containsText(root, PAGE_MARKER, 0);
            View existing = root.findViewWithTag(ROW_TAG);
            if (!isCorrectionsPage(hasTitle, hasMarker)) {
                if (existing != null && existing.getParent() instanceof ViewGroup) {
                    ((ViewGroup) existing.getParent()).removeView(existing);
                }
                return;
            }
            if (existing != null) {
                return;
            }
            View row = buildRow(activity);
            FrameLayout.LayoutParams params = new FrameLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT);
            params.gravity = Gravity.BOTTOM;
            int margin = dp(activity, 16);
            params.setMargins(margin, margin, margin, dp(activity, 28));
            root.addView(row, params);
            Log.w(TAG, "[gboard-personalized] settings row installed in "
                    + "Corrections & suggestions");
        } catch (Throwable throwable) {
            try {
                Log.w(TAG, "[gboard-personalized] settings row install failed",
                        throwable);
            } catch (Throwable ignored) {
            }
        }
    }

    private static View buildRow(final Activity activity) {
        boolean dark = (activity.getResources().getConfiguration().uiMode
                & android.content.res.Configuration.UI_MODE_NIGHT_MASK)
                == android.content.res.Configuration.UI_MODE_NIGHT_YES;
        LinearLayout row = new LinearLayout(activity);
        row.setTag(ROW_TAG);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setGravity(Gravity.CENTER_VERTICAL);
        int pad = dp(activity, 16);
        row.setPadding(pad, pad, pad, pad);
        GradientDrawable background = new GradientDrawable();
        background.setCornerRadius(dp(activity, 24));
        background.setColor(dark ? Color.rgb(38, 36, 34) : Color.WHITE);
        row.setBackground(background);
        row.setElevation(dp(activity, 6));

        LinearLayout texts = new LinearLayout(activity);
        texts.setOrientation(LinearLayout.VERTICAL);
        TextView title = new TextView(activity);
        title.setText("Personalized replies");
        title.setTextSize(16f);
        title.setTextColor(dark ? Color.WHITE : Color.rgb(28, 27, 31));
        TextView summary = new TextView(activity);
        summary.setText("Context-aware smart replies in Writing Tools");
        summary.setTextSize(13f);
        summary.setTextColor(dark ? Color.rgb(202, 196, 208)
                : Color.rgb(73, 69, 79));
        texts.addView(title);
        texts.addView(summary);
        row.addView(texts, new LinearLayout.LayoutParams(
                0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));

        final Switch toggle = new Switch(activity);
        toggle.setChecked(GboardAiWritingToolsSettings.readPersonalizedSuggestionsEnabled(
                GboardAiWritingToolsSettings.preferences(activity)));
        toggle.setOnCheckedChangeListener(
                new android.widget.CompoundButton.OnCheckedChangeListener() {
                    @Override
                    public void onCheckedChanged(
                            android.widget.CompoundButton button, boolean checked) {
                        GboardAiWritingToolsSettings.writePersonalizedSuggestionsEnabled(
                                GboardAiWritingToolsSettings.preferences(activity),
                                checked);
                        if (checked) {
                            GboardAiWritingToolsRuntime
                                    .applyPersonalizedConsentPrefs(activity);
                            if (!GboardScreenContextAccessibilityService
                                    .isServiceEnabledInSettings(activity)) {
                                GboardScreenContextPermissionPrompt.showNow(activity);
                            }
                        }
                        Log.w(TAG, "[gboard-personalized] toggle from Corrections "
                                + "page -> " + checked);
                    }
                });
        toggle.setContentDescription("Personalized replies");
        row.addView(toggle);
        row.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                toggle.setChecked(!toggle.isChecked());
            }
        });
        return row;
    }

    private static boolean containsText(View view, String needle, int depth) {
        if (view == null || depth > 40) {
            return false;
        }
        if (view instanceof TextView) {
            CharSequence text = ((TextView) view).getText();
            if (text != null && needle.equals(text.toString().trim())) {
                return true;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup group = (ViewGroup) view;
            for (int i = 0; i < group.getChildCount(); i++) {
                if (containsText(group.getChildAt(i), needle, depth + 1)) {
                    return true;
                }
            }
        }
        return false;
    }

    private static int dp(Context context, int value) {
        return Math.round(value * context.getResources().getDisplayMetrics().density);
    }
}
