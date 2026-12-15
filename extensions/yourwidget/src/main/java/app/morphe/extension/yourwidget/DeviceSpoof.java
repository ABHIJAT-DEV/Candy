/*
 * Copyright (C) 2026 piko <https://github.com/crimera/piko>
 *
 * See the included NOTICE file for GPLv3 §7(b) terms that apply to this code.
 */

package app.morphe.extension.yourwidget;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RemoteViews;

import java.lang.reflect.Field;

/**
 * Reports a Pixel 10 Pro XL identity to Create My Widget, rewritten into
 * {@link Build} at Application.onCreate before the app reads it. The tuple
 * is one complete identity from a real firmware dump, so every field
 * agrees with every other field. Build.VERSION.SDK_INT and RELEASE are
 * deliberately left real: faking the SDK level changes API behaviour
 * across the whole app, and the Android 16 support patch already clears
 * the install gate honestly.
 */
public final class DeviceSpoof {

    private static final String TAG = "Piko";

    private static boolean applied;

    private DeviceSpoof() {
    }

    public static synchronized void applyEarly() {
        if (applied) {
            return;
        }
        applied = true;
        try {
            set("MANUFACTURER", "Google");
            set("BRAND", "google");
            set("MODEL", "Pixel 10 Pro XL");
            set("DEVICE", "mustang");
            set("PRODUCT", "mustang");
            set("BOARD", "laguna");
            set("ID", "BD3A.251005.003.W3");
            set("DISPLAY", "BD3A.251005.003.W3");
            set("FINGERPRINT",
                    "google/mustang/mustang:16/BD3A.251005.003.W3/14147046:user/release-keys");
            setVersion("INCREMENTAL", "14147046");
        } catch (Throwable t) {
            Log.w(TAG, "Device spoof failed", t);
        }
    }

    public static View applyAndLog(RemoteViews rv, Context ctx, ViewGroup parent) {
        try {
            View v = rv.apply(ctx, parent);
            Log.i("YourWidgetPreview", "RemoteViews.apply succeeded: " + v);
            return v;
        } catch (Throwable t) {
            Log.e("YourWidgetPreview", "RemoteViews.apply failed", t);
            throw t;
        }
    }

    private static void set(String field, String value) throws Exception {
        Field f = Build.class.getDeclaredField(field);
        f.setAccessible(true);
        f.set(null, value);
    }

    private static void setVersion(String field, String value) throws Exception {
        Field f = Build.VERSION.class.getDeclaredField(field);
        f.setAccessible(true);
        f.set(null, value);
    }
}
