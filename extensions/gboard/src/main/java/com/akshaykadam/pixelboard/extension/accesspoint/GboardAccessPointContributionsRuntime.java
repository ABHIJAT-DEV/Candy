/**
 * PixelBoard - Gboard Enhancement Mod
 *
 * Maintained and customized by Akshay Kadam (@Akshayykadam)
 * Repository: https://github.com/Akshayykadam/PixelBoard
 * Licensed under the GNU General Public License v3.0 (GPLv3)
 */
package com.akshaykadam.pixelboard.extension.accesspoint;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.Set;

import com.akshaykadam.pixelboard.extension.settings.GboardPatchesFeatureAvailability;
import com.akshaykadam.pixelboard.extension.websearch.GboardFloatingWebSearchAccessPointContribution;

public final class GboardAccessPointContributionsRuntime {
    private static final String TAG = "GboardPatches";
    private static volatile WeakReference<Object> activeControllerRef;

    private GboardAccessPointContributionsRuntime() {
    }

    public static Object activeController() {
        WeakReference<Object> ref = activeControllerRef;
        return ref != null ? ref.get() : null;
    }

    public static Object includeOrderCatalog(Context context, Object original) {
        Object result = original;
        try {
            if (hasFeature(context,
                    GboardPatchesFeatureAvailability.FEATURE_FLOATING_WEB_SEARCH)) {
                result = GboardFloatingWebSearchAccessPointContribution.INSTANCE
                        .extendOrderCatalog(context, result);
            }
        } catch (Throwable failure) {
            logFailure("Floating Web Search catalog contribution failed", failure);
        }
        return result;
    }

    public static void afterControllerCreated(Object controller, Context context) {
        if (controller != null) {
            activeControllerRef = new WeakReference<>(controller);
        }
        contributeWithRetry(controller, context, 0);
    }

    private static void contributeWithRetry(Object controller, Context context, int attempt) {
        if (contribute(controller, context) || attempt >= 5) {
            return;
        }
        // Hook can fire mid-constructor before the register receiver's
        // back-reference is assigned (18.8.4-beta); retry until it lands.
        try {
            new Handler(Looper.getMainLooper()).postDelayed(
                    () -> contributeWithRetry(controller, context, attempt + 1), 300L);
        } catch (Throwable failure) {
            logFailure("Access Point contribution retry scheduling failed", failure);
        }
    }

    private static boolean contribute(Object controller, Context context) {
        boolean ok = true;
        try {
            synchronizeControllerOrderCatalog(controller, context);
        } catch (Throwable failure) {
            logFailure("Access Point controller catalog synchronization failed", failure);
            ok = false;
        }
        try {
            if (hasFeature(context,
                    GboardPatchesFeatureAvailability.FEATURE_FLOATING_WEB_SEARCH)) {
                ok &= GboardFloatingWebSearchAccessPointContribution.INSTANCE.register(
                        controller, context);
            }
        } catch (Throwable failure) {
            logFailure("Floating Web Search controller contribution failed", failure);
            ok = false;
        }
        return ok;
    }

    static void synchronizeControllerOrderCatalog(Object controller, Context context)
            throws Throwable {
        if (controller == null || context == null) {
            return;
        }
        ClassLoader loader = controller.getClass().getClassLoader();
        // Gboard 18.8.4-beta: controller aaig holds the master catalog
        // directly in field b:aucu (the order helper aa gh has no catalog
        // field). Registration checks that catalog, so expand it in place.
        if ("aaig".equals(controller.getClass().getName())) {
            Class<?> catalogType1884 = Class.forName("aucu", false, loader);
            Field catalogField = controller.getClass().getDeclaredField("b");
            if (catalogField.getType() != catalogType1884) {
                throw new NoSuchFieldException("aaig.b:aucu");
            }
            catalogField.setAccessible(true);
            Object stockCatalog = catalogField.get(controller);
            if (!(stockCatalog instanceof Set<?>)
                    || !catalogType1884.isInstance(stockCatalog)) {
                throw new IllegalStateException("AP master catalog must be an immutable Set");
            }
            Object expandedCatalog = includeOrderCatalog(context, stockCatalog);
            if (!(expandedCatalog instanceof Set<?>)
                    || !catalogType1884.isInstance(expandedCatalog)) {
                throw new IllegalStateException("AP contribution must retain immutable Set");
            }
            if (expandedCatalog != stockCatalog) {
                catalogField.set(controller, expandedCatalog);
            }
            return;
        }
        Class<?> controllerType = Class.forName("myf", false, loader);
        Class<?> orderType = Class.forName("mxq", false, loader);
        Class<?> catalogType = Class.forName("xaf", false, loader);
        if (!controllerType.isInstance(controller)) {
            throw new IllegalArgumentException("Not the exact AP controller");
        }
        Field orderHelperField = controllerType.getDeclaredField("g");
        if (orderHelperField.getType() != orderType) throw new NoSuchFieldException("mwv.g:mwg");
        orderHelperField.setAccessible(true);
        Object orderHelper = orderHelperField.get(controller);
        if (orderHelper == null) {
            return;
        }
        Field masterCatalogField = orderType.getDeclaredField("b");
        if (masterCatalogField.getType() != catalogType) throw new NoSuchFieldException("mwg.c:wpa");
        masterCatalogField.setAccessible(true);
        Object stockCatalog = masterCatalogField.get(orderHelper);
        if (!(stockCatalog instanceof Set<?>) || !catalogType.isInstance(stockCatalog)) {
            throw new IllegalStateException("AP master catalog must be an immutable Set");
        }
        Object expandedCatalog = includeOrderCatalog(context, stockCatalog);
        if (!(expandedCatalog instanceof Set<?>) || !catalogType.isInstance(expandedCatalog)) {
            throw new IllegalStateException("AP contribution must retain immutable Set");
        }
        if (expandedCatalog != stockCatalog) {
            masterCatalogField.set(orderHelper, expandedCatalog);
        }
    }

    private static boolean hasFeature(Context context, String feature) {
        try {
            return GboardPatchesFeatureAvailability.hasFeature(context, feature);
        } catch (Throwable failure) {
            logFailure("Access Point feature availability failed", failure);
            return false;
        }
    }

    private static void logFailure(String message, Throwable failure) {
        try {
            Log.w(TAG, message, failure);
        } catch (Throwable ignored) {
            // Logging cannot affect Gboard's Access Point construction path.
        }
    }
}
