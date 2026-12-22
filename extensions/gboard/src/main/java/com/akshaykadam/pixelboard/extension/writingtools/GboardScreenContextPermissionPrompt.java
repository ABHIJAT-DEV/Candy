package com.akshaykadam.pixelboard.extension.writingtools;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;

import java.lang.ref.WeakReference;

/**
 * Visually polished Material 3 Expressive in-app permission prompt that guides
 * users to enable the optional Gboard Screen Context Accessibility Service when
 * Personalized Writing Tools V2 is active.
 */
public final class GboardScreenContextPermissionPrompt {
    private static final String TAG = "GboardPatches";
    private static final String PREF_KEY_LAST_DISMISSED_MS =
            "screen_context_prompt_dismissed_ms";
    private static final long DISMISS_COOLDOWN_MS = 24L * 60L * 60L * 1000L;

    private static volatile boolean shownThisSession = false;

    private GboardScreenContextPermissionPrompt() {
    }

    /**
     * Automatically shows the permission card when the user opens Gboard Settings,
     * provided AI Writing Tools + Personalized Replies are enabled and Screen Context
     * Accessibility is not yet granted.
     */
    public static void maybeShowOnSettingsEntry(Object receiver) {
        if (!(receiver instanceof Activity)) {
            return;
        }
        final Activity activity = (Activity) receiver;
        try {
            if (shownThisSession) {
                return;
            }
            SharedPreferences prefs = GboardAiWritingToolsSettings.preferences(activity);
            if (!GboardAiWritingToolsSettings.readEnabled(prefs)
                    || !GboardAiWritingToolsSettings.readPersonalizedSuggestionsEnabled(prefs)) {
                return;
            }
            if (GboardScreenContextAccessibilityService.isServiceEnabledInSettings(activity)) {
                prefs.edit().remove(PREF_KEY_LAST_DISMISSED_MS).apply();
                return;
            }
            long lastDismissed = prefs.getLong(PREF_KEY_LAST_DISMISSED_MS, 0L);
            if (lastDismissed > 0L
                    && (System.currentTimeMillis() - lastDismissed) < DISMISS_COOLDOWN_MS) {
                return;
            }

            shownThisSession = true;
            final WeakReference<Activity> ref = new WeakReference<Activity>(activity);
            View decor = activity.getWindow() != null ? activity.getWindow().getDecorView() : null;
            Runnable task = new Runnable() {
                @Override
                public void run() {
                    Activity current = ref.get();
                    if (current != null && !isFinishingOrDestroyed(current)) {
                        showDialog(current);
                    }
                }
            };
            if (decor != null) {
                decor.postDelayed(task, 360L);
            } else {
                task.run();
            }
        } catch (Throwable t) {
            Log.w(TAG, "[gboard-screen-context] failed to schedule permission prompt", t);
        }
    }

    /**
     * Shows the expressive permission prompt immediately when requested by a settings tap.
     */
    public static void showNow(Context context) {
        if (context instanceof Activity && !isFinishingOrDestroyed((Activity) context)) {
            showDialog((Activity) context);
            return;
        }
        GboardScreenContextAccessibilityService.openAccessibilitySettings(context);
    }

    private static boolean isFinishingOrDestroyed(Activity activity) {
        return activity == null
                || activity.isFinishing()
                || (Build.VERSION.SDK_INT >= 17 && activity.isDestroyed());
    }

    private static void showDialog(final Activity activity) {
        try {
            boolean dark = (activity.getResources().getConfiguration().uiMode
                    & Configuration.UI_MODE_NIGHT_MASK) == Configuration.UI_MODE_NIGHT_YES;

            final Dialog dialog = new Dialog(activity);
            dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
            dialog.setCancelable(true);

            int surfaceColor = dark ? Color.rgb(28, 27, 32) : Color.rgb(253, 251, 255);
            int primaryText = dark ? Color.rgb(236, 234, 242) : Color.rgb(27, 27, 31);
            int secondaryText = dark ? Color.rgb(194, 191, 206) : Color.rgb(74, 70, 82);
            int pillBg = dark ? Color.rgb(42, 40, 50) : Color.rgb(240, 243, 252);
            int pillStroke = dark ? Color.rgb(68, 65, 82) : Color.rgb(214, 223, 245);

            LinearLayout card = new LinearLayout(activity);
            card.setOrientation(LinearLayout.VERTICAL);
            GradientDrawable cardBg = new GradientDrawable();
            cardBg.setColor(surfaceColor);
            cardBg.setCornerRadius(dp(activity, 28));
            cardBg.setStroke(dp(activity, 1), dark ? Color.argb(60, 155, 114, 203)
                    : Color.argb(50, 66, 133, 244));
            card.setBackground(cardBg);
            card.setClipToOutline(true);

            // Top neural iridescent ribbon accent
            View accentBar = new View(activity);
            GradientDrawable accentDrawable = new GradientDrawable(
                    GradientDrawable.Orientation.LEFT_RIGHT,
                    new int[]{0xFF4285F4, 0xFF24C1E0, 0xFF9B72CB, 0xFFD96570, 0xFFF9AB00});
            accentBar.setBackground(accentDrawable);
            card.addView(accentBar, new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, dp(activity, 5)));

            LinearLayout body = new LinearLayout(activity);
            body.setOrientation(LinearLayout.VERTICAL);
            int padH = dp(activity, 24);
            body.setPadding(padH, dp(activity, 22), padH, dp(activity, 20));

            // Glowing neural sparkle badge
            TextView badge = new TextView(activity);
            badge.setText("\u2726");
            badge.setTextSize(22f);
            badge.setTextColor(Color.WHITE);
            badge.setGravity(Gravity.CENTER);
            GradientDrawable badgeBg = new GradientDrawable(
                    GradientDrawable.Orientation.TL_BR,
                    new int[]{0xFF4285F4, 0xFF9B72CB, 0xFFD96570});
            badgeBg.setShape(GradientDrawable.OVAL);
            badge.setBackground(badgeBg);
            LinearLayout.LayoutParams badgeLp = new LinearLayout.LayoutParams(
                    dp(activity, 48), dp(activity, 48));
            badgeLp.bottomMargin = dp(activity, 16);
            body.addView(badge, badgeLp);

            // Headline
            TextView title = new TextView(activity);
            title.setText("Enable Screen Context");
            title.setTextSize(21f);
            title.setTypeface(Typeface.create("sans-serif-medium", Typeface.BOLD));
            title.setTextColor(primaryText);
            LinearLayout.LayoutParams titleLp = new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            titleLp.bottomMargin = dp(activity, 8);
            body.addView(title, titleLp);

            // Description
            TextView subtitle = new TextView(activity);
            subtitle.setText("Lets Writing Tools V2 read the active chat so replies match "
                    + "your conversation, with a neural edge-glow cue whenever context is used.");
            subtitle.setTextSize(14f);
            subtitle.setLineSpacing(dp(activity, 3), 1f);
            subtitle.setTextColor(secondaryText);
            LinearLayout.LayoutParams subLp = new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            subLp.bottomMargin = dp(activity, 16);
            body.addView(subtitle, subLp);

            // Step-by-step path hint pill
            TextView stepsPill = new TextView(activity);
            stepsPill.setText("Accessibility  \u2192  Downloaded apps  \u2192  Gboard Screen Context");
            stepsPill.setTextSize(12.5f);
            stepsPill.setTypeface(Typeface.create("sans-serif-medium", Typeface.NORMAL));
            stepsPill.setTextColor(dark ? Color.rgb(174, 203, 250) : Color.rgb(26, 86, 189));
            stepsPill.setPadding(dp(activity, 14), dp(activity, 10),
                    dp(activity, 14), dp(activity, 10));
            GradientDrawable pillDrawable = new GradientDrawable();
            pillDrawable.setColor(pillBg);
            pillDrawable.setCornerRadius(dp(activity, 16));
            pillDrawable.setStroke(dp(activity, 1), pillStroke);
            stepsPill.setBackground(pillDrawable);
            LinearLayout.LayoutParams pillLp = new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            pillLp.bottomMargin = dp(activity, 20);
            body.addView(stepsPill, pillLp);

            // Primary expressive pill CTA
            TextView enableBtn = new TextView(activity);
            enableBtn.setText("Enable in Accessibility");
            enableBtn.setTextSize(15f);
            enableBtn.setTypeface(Typeface.create("sans-serif-medium", Typeface.BOLD));
            enableBtn.setTextColor(Color.WHITE);
            enableBtn.setGravity(Gravity.CENTER);
            enableBtn.setPadding(dp(activity, 20), dp(activity, 13),
                    dp(activity, 20), dp(activity, 13));
            GradientDrawable ctaBg = new GradientDrawable(
                    GradientDrawable.Orientation.LEFT_RIGHT,
                    new int[]{0xFF4285F4, 0xFF7B61FF, 0xFFB85CD6});
            ctaBg.setCornerRadius(dp(activity, 24));
            enableBtn.setBackground(ctaBg);
            enableBtn.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    dialog.dismiss();
                    GboardScreenContextAccessibilityService.openAccessibilitySettings(activity);
                }
            });
            LinearLayout.LayoutParams ctaLp = new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            ctaLp.bottomMargin = dp(activity, 8);
            body.addView(enableBtn, ctaLp);

            // Secondary dismiss button
            TextView notNowBtn = new TextView(activity);
            notNowBtn.setText("Not now");
            notNowBtn.setTextSize(14f);
            notNowBtn.setTypeface(Typeface.create("sans-serif-medium", Typeface.NORMAL));
            notNowBtn.setTextColor(secondaryText);
            notNowBtn.setGravity(Gravity.CENTER);
            notNowBtn.setPadding(dp(activity, 16), dp(activity, 10),
                    dp(activity, 16), dp(activity, 10));
            notNowBtn.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    recordDismissed(activity);
                    dialog.dismiss();
                }
            });
            body.addView(notNowBtn, new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

            card.addView(body, new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

            dialog.setContentView(card);
            Window window = dialog.getWindow();
            if (window != null) {
                window.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
                int width = Math.min(
                        activity.getResources().getDisplayMetrics().widthPixels - dp(activity, 36),
                        dp(activity, 380));
                window.setLayout(width, WindowManager.LayoutParams.WRAP_CONTENT);
                window.setGravity(Gravity.CENTER);
            }
            dialog.show();
        } catch (Throwable t) {
            Log.w(TAG, "[gboard-screen-context] permission dialog failed", t);
        }
    }

    private static void recordDismissed(Context context) {
        try {
            SharedPreferences prefs = GboardAiWritingToolsSettings.preferences(context);
            prefs.edit().putLong(PREF_KEY_LAST_DISMISSED_MS, System.currentTimeMillis()).apply();
        } catch (Throwable ignored) {
        }
    }

    private static int dp(Context context, int value) {
        return Math.round(value * context.getResources().getDisplayMetrics().density);
    }
}
