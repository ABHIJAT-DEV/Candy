/*
 * Copyright (C) 2026 piko <https://github.com/crimera/piko>
 *
 * See the included NOTICE file for GPLv3 §7(b) terms that apply to this code.
 */

package app.morphe.extension.yourwidget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Color;
import android.os.Build;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RemoteViews;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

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

    private static final int RC_SYSTEM_ID_MAX = 41;
    private static final int RC_OP_HEADER = 0;
    private static final int RC_OP_COLOR_CONSTANT = 138;
    private static final int RC_OP_ROW = 203;
    private static final int RC_OP_COMPONENT_VISIBILITY = 211;
    private static final int RC_FLOAT_OP_BASE = 3211264;
    private static final int RC_FLOAT_OP_MAX = 3211343;

    private static boolean applied;
    private static long lastDiagDumpMs;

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

    /**
     * Downgrades RemoteCompose v7 DrawInstructions byte buffers to Android 16 (v6)
     * by parsing with the app's bundled RemoteCompose v7 buffer (bsa), resolving
     * v7 theme/color/float expressions, transpiling v7-only operations (CORE_TEXT,
     * FLOW, ColorTheme, colorId-based Background/Border modifiers,
     * ComponentVisibilityOperation), rolling back any remaining opcodes absent from
     * the v6 op table (brx.b(6, 0)) with balanced container-depth skipping, and
     * re-serializing through a v6 RemoteComposeBuffer (bsa(6)).
     */
    public static List<byte[]> downgradeDrawInstructions(List<byte[]> instructions) {
        if (instructions == null || instructions.isEmpty()) {
            return instructions;
        }
        ArrayList<byte[]> result = new ArrayList<>(instructions.size());
        for (byte[] raw : instructions) {
            result.add(downgradeSingleBuffer(raw));
        }
        return result;
    }

    private static byte[] downgradeSingleBuffer(byte[] raw) {
        if (raw == null || raw.length == 0) {
            return raw;
        }
        try {
            ClassLoader cl = DeviceSpoof.class.getClassLoader();
            Class<?> bsaClass = Class.forName("bsa", false, cl);
            Class<?> bsfClass = Class.forName("bsf", false, cl);
            Class<?> bznClass = Class.forName("bzn", false, cl);
            Class<?> bzoClass = Class.forName("bzo", false, cl);
            Class<?> buoClass = Class.forName("buo", false, cl);
            Class<?> buiClass = Class.forName("bui", false, cl);
            Class<?> busClass = Class.forName("bus", false, cl);
            Class<?> bsqClass = Class.forName("bsq", false, cl);
            Class<?> bsrClass = Class.forName("bsr", false, cl);
            Class<?> bslClass = Class.forName("bsl", false, cl);
            Class<?> bxxClass = Class.forName("bxx", false, cl);
            Class<?> bxyClass = Class.forName("bxy", false, cl);
            Class<?> bycClass = Class.forName("byc", false, cl);
            Class<?> byxClass = Class.forName("byx", false, cl);
            Class<?> bxlClass = Class.forName("bxl", false, cl);
            Class<?> bxtClass = Class.forName("bxt", false, cl);
            Class<?> bxpClass = Class.forName("bxp", false, cl);
            Class<?> bxrClass = Class.forName("bxr", false, cl);
            Class<?> bwrClass = Class.forName("bwr", false, cl);
            Class<?> bwsClass = Class.forName("bws", false, cl);
            Class<?> dkdClass = Class.forName("dkd", false, cl);

            // Parse incoming v7 bytes into a flat ArrayList of Operation objects.
            Object inBsa = bsaClass.getConstructor().newInstance();
            Method loadMethod = bsaClass.getMethod("f", InputStream.class, bsaClass);
            loadMethod.invoke(null, new ByteArrayInputStream(raw), inBsa);

            ArrayList<Object> ops = new ArrayList<>();
            Object idMap = bznClass.getConstructor().newInstance();
            Method parseMethod = bsaClass.getMethod("e", ArrayList.class, bzoClass);
            parseMethod.invoke(inBsa, ops, idMap);

            // Build v6 RemoteComposeBuffer (apiLevel = 6) and grab its exact op table.
            Constructor<?> bsaV6Ctor = bsaClass.getConstructor(int.class);
            Object outBsa = bsaV6Ctor.newInstance(6);
            Object outWire = getFieldValue(outBsa, "a");
            Object v6OpTable = getFieldValue(outBsa, "f");
            Method v6OpLookup = dkdClass.getMethod("d", int.class);

            Field wireBufField = findField(bsfClass, "b");
            Field wirePosField = findField(bsfClass, "c");
            Field wireSizeField = findField(bsfClass, "d");

            Method headerWrite = buoClass.getMethod(
                    "g",
                    bsfClass, int.class, short[].class, Object[].class);
            Method textLayoutWrite = bxtClass.getMethod(
                    "h",
                    bsfClass,
                    int.class, int.class, int.class, int.class,
                    float.class, int.class, float.class,
                    int.class, int.class, int.class, int.class);
            Method bgWrite = bxxClass.getMethod(
                    "d",
                    bsfClass,
                    int.class, int.class,
                    float.class, float.class, float.class, float.class,
                    int.class);
            Method intExprWrite = busClass.getMethod(
                    "d",
                    bsfClass,
                    int.class, int.class, int[].class);

            Method writeOpByte = bsfClass.getMethod("q", int.class);
            Method writeInt = bsfClass.getMethod("w", int.class);
            Method writeFloat = bsfClass.getMethod("v", float.class);

            boolean isDark = (Resources.getSystem().getConfiguration().uiMode
                    & Configuration.UI_MODE_NIGHT_MASK) == Configuration.UI_MODE_NIGHT_YES;
            DisplayMetrics dm = Resources.getSystem().getDisplayMetrics();
            float fontSizeVar33 = 14.0f * dm.scaledDensity;
            float densityVar27 = dm.density;

            // Pre-pass 1: evaluate FloatConstant (bsl) and FloatExpression (bui)
            // directly from fields across multiple passes so forward references resolve.
            // Keep system variables in floatMap for evaluating expressions, and keep
            // ONLY user-allocated float IDs (> RC_SYSTEM_ID_MAX) in userFloatMap so
            // IntegerExpression operator IDs (0..27) and system IDs are never clobbered.
            Map<Integer, Float> floatMap = new HashMap<>();
            Map<Integer, Float> userFloatMap = new HashMap<>();
            floatMap.put(27, densityVar27);
            floatMap.put(33, fontSizeVar33);
            for (Object op : ops) {
                if (buoClass.isInstance(op)) {
                    floatMap.put(5, (float) getIntField(op, "d"));
                    floatMap.put(6, (float) getIntField(op, "e"));
                    break;
                }
            }
            for (Object op : ops) {
                if (op == null) {
                    continue;
                }
                if (bslClass.isInstance(op)) {
                    try {
                        int id = getIntField(op, "a");
                        float val = getFloatField(op, "d");
                        if (!Float.isNaN(val) && !Float.isInfinite(val)) {
                            floatMap.put(id, val);
                            if (id > RC_SYSTEM_ID_MAX) {
                                userFloatMap.put(id, val);
                            }
                        }
                    } catch (Throwable ignored) {
                    }
                } else {
                    String s = op.toString();
                    if (s != null && s.startsWith("FloatConstant[")) {
                        int close = s.indexOf(']');
                        int eq = s.indexOf('=');
                        if (close > 14 && eq > close) {
                            try {
                                int id = Integer.parseInt(s.substring(14, close).trim());
                                float val = Float.parseFloat(s.substring(eq + 1).trim());
                                if (!Float.isNaN(val) && !Float.isInfinite(val)) {
                                    floatMap.put(id, val);
                                    if (id > RC_SYSTEM_ID_MAX) {
                                        userFloatMap.put(id, val);
                                    }
                                }
                            } catch (Throwable ignored) {
                            }
                        }
                    }
                }
            }
            for (int pass = 0; pass < 6; pass++) {
                boolean progressed = false;
                for (Object op : ops) {
                    if (buiClass.isInstance(op)) {
                        try {
                            int id = getIntField(op, "a");
                            if (floatMap.containsKey(id)) {
                                continue;
                            }
                            float[] expr = (float[]) getFieldValue(op, "b");
                            Float val = evalFloatRpn(expr, floatMap);
                            if (val != null && !Float.isNaN(val) && !Float.isInfinite(val)) {
                                floatMap.put(id, val);
                                if (id > RC_SYSTEM_ID_MAX) {
                                    userFloatMap.put(id, val);
                                }
                                progressed = true;
                            }
                        } catch (Throwable ignored) {
                        }
                    }
                }
                if (!progressed) {
                    break;
                }
            }

            // Pre-pass 2: resolve ColorConstant (bwa), ColorExpression (bsq, all modes),
            // and ColorTheme (bsr, op 196) directly from fields across multiple passes.
            Map<Integer, Integer> colorMap = new HashMap<>();
            Map<Integer, Integer> themeColors = new LinkedHashMap<>();
            for (int pass = 0; pass < 4; pass++) {
                boolean progressed = false;
                for (Object op : ops) {
                    if (op == null) {
                        continue;
                    }
                    String s = op.toString();
                    if (s != null && s.startsWith("ColorConstant[")) {
                        try {
                            int id = getIntField(op, "b");
                            int argb = getIntField(op, "a");
                            if (!colorMap.containsKey(id)) {
                                colorMap.put(id, argb);
                                progressed = true;
                            }
                        } catch (Throwable ignored) {
                        }
                    } else if (bsrClass.isInstance(op)) {
                        try {
                            int id = getIntField(op, "a");
                            if (colorMap.containsKey(id)) {
                                continue;
                            }
                            int lightId = findField(op.getClass(), "d").getShort(op);
                            int darkId = findField(op.getClass(), "c").getShort(op);
                            int lightFallback = getIntField(op, "f");
                            int darkFallback = getIntField(op, "e");
                            int targetId = isDark ? darkId : lightId;
                            Integer chosen = colorMap.get(targetId);
                            if (chosen == null) {
                                if (targetId >= 0 && pass < 3) {
                                    continue;
                                }
                                chosen = isDark ? darkFallback : lightFallback;
                            }
                            colorMap.put(id, chosen);
                            themeColors.put(id, chosen);
                            progressed = true;
                        } catch (Throwable ignored) {
                        }
                    } else if (bsqClass.isInstance(op)) {
                        try {
                            int id = getIntField(op, "a");
                            if (colorMap.containsKey(id)) {
                                continue;
                            }
                            Integer resolved = resolveColorExpression(op, colorMap, floatMap, isDark, pass == 3);
                            if (resolved != null) {
                                colorMap.put(id, resolved);
                                if (getIntField(op, "b") == 3) {
                                    themeColors.put(id, resolved);
                                }
                                progressed = true;
                            }
                        } catch (Throwable ignored) {
                        }
                    }
                }
                if (!progressed) {
                    break;
                }
            }

            long nowMs = SystemClock.elapsedRealtime();
            boolean logDiag = (nowMs - lastDiagDumpMs) > 30_000L;
            if (logDiag) {
                lastDiagDumpMs = nowMs;
                Log.i("YourWidgetDiag", "=== DUMP ops=" + ops.size()
                        + " in=" + raw.length + "B isDark=" + isDark
                        + " density=" + densityVar27 + " scaled=" + dm.scaledDensity
                        + " colors=" + colorMap.size()
                        + " themeColors=" + themeColors.size()
                        + " floats=" + floatMap.size()
                        + " userFloats=" + userFloatMap.size() + " ===");
            }

            int convertedCoreText = 0;
            int convertedFlow = 0;
            int convertedTheme = 0;
            int convertedBg = 0;
            int convertedBorder = 0;
            int emittedVis = 0;
            int patchedExprVars = 0;
            int patchedIntRefs = 0;
            int skippedV7 = 0;
            int zeroByteOps = 0;
            int skipContainerDepth = 0;
            Map<String, Integer> skippedSummary = logDiag ? new LinkedHashMap<>() : null;

            for (int idx = 0; idx < ops.size(); idx++) {
                Object op = ops.get(idx);
                if (op == null) {
                    continue;
                }

                // When skipping an unsupported container (e.g. ScrollModifierOperation,
                // LayoutComputeOperation, ReferencedOperations), consume all nested ops
                // and its matching CONTAINER_END (op 214) so parent layouts never break.
                if (skipContainerDepth > 0) {
                    if (bwrClass.isInstance(op)) {
                        skipContainerDepth++;
                    } else if (bwsClass.isInstance(op)) {
                        skipContainerDepth--;
                    }
                    skippedV7++;
                    continue;
                }

                if (buoClass.isInstance(op)) {
                    int width = getIntField(op, "d");
                    int height = getIntField(op, "e");
                    headerWrite.invoke(
                            null,
                            outWire,
                            6,
                            new short[]{5, 6},
                            new Object[]{width, height});
                    // Initialize resolved theme color IDs at top-level as ColorConstant
                    // (opcode 138) so background/border/paint colors never default to 0.
                    for (Map.Entry<Integer, Integer> entry : themeColors.entrySet()) {
                        writeOpByte.invoke(outWire, RC_OP_COLOR_CONSTANT);
                        writeInt.invoke(outWire, entry.getKey());
                        writeInt.invoke(outWire, entry.getValue());
                    }
                } else if (bsrClass.isInstance(op)) {
                    // v7 ColorTheme (op 196) is unknown in Android 16 (v6).
                    int id = getIntField(op, "a");
                    Integer argb = colorMap.get(id);
                    if (argb != null) {
                        writeOpByte.invoke(outWire, RC_OP_COLOR_CONSTANT);
                        writeInt.invoke(outWire, id);
                        writeInt.invoke(outWire, argb);
                        convertedTheme++;
                    } else {
                        skippedV7++;
                        recordSkip(skippedSummary, "ColorTheme(196)");
                    }
                } else if (bxpClass.isInstance(op)) {
                    // v7 FLOW (op 240) is a bwr container unknown in Android 16 (v6).
                    // Transpile to ROW (op 203) so all children and CONTAINER_END stay intact.
                    int id = getIntField(op, "a");
                    int animId = getIntField(op, "e");
                    int horiz = getIntField(op, "w");
                    int vert = getIntField(op, "x");
                    float spacedBy = getFloatField(op, "y");
                    writeOpByte.invoke(outWire, RC_OP_ROW);
                    writeInt.invoke(outWire, id);
                    writeInt.invoke(outWire, animId);
                    writeInt.invoke(outWire, horiz);
                    writeInt.invoke(outWire, vert);
                    writeFloat.invoke(outWire, spacedBy);
                    convertedFlow++;
                } else if (bxlClass.isInstance(op)) {
                    int aVal = getIntField(op, "a");
                    int eVal = getIntField(op, "e");
                    int textId = getIntField(op, "C");
                    int color = getIntField(op, "D");
                    int colorId = getIntField(op, "E");
                    if (colorId != -1) {
                        Integer resolved = colorMap.get(colorId);
                        if (resolved != null) {
                            color = resolved;
                        } else if ((color & 0xFF000000) == 0) {
                            color = isDark ? 0xFFE3E2E9 : 0xFF1C1B1F;
                        }
                    }
                    float fontSize = getFloatField(op, "F");
                    float minFs = getFloatField(op, "G");
                    if (Float.isNaN(fontSize)) {
                        int fsId = Float.floatToRawIntBits(fontSize) & 0x3FFFFF;
                        Float resolvedFs = floatMap.get(fsId);
                        if (resolvedFs != null && resolvedFs > 0.0f) {
                            fontSize = resolvedFs;
                        } else if (minFs > 0.0f) {
                            fontSize = minFs;
                        } else {
                            fontSize = 14.0f * dm.scaledDensity;
                        }
                    }
                    int fontStyle = getIntField(op, "I");
                    float fontWeight = getFloatField(op, "J");
                    if (Float.isNaN(fontWeight)) {
                        int fwId = Float.floatToRawIntBits(fontWeight) & 0x3FFFFF;
                        Float resolvedFw = floatMap.get(fwId);
                        fontWeight = (resolvedFw != null && resolvedFw > 0.0f)
                                ? resolvedFw : 400.0f;
                    }
                    int fontFamily = getIntField(op, "K");
                    int textAlign = getIntField(op, "L");
                    int overflow = getIntField(op, "M");
                    int maxLines = getIntField(op, "N");
                    if (logDiag && convertedCoreText < 6) {
                        Log.i("YourWidgetDiag", "CoreText[" + convertedCoreText
                                + "] textId=" + textId + " colorId=" + colorId
                                + " color=0x" + Integer.toHexString(color)
                                + " fs=" + fontSize + " fw=" + fontWeight
                                + " align=" + textAlign + " maxLines=" + maxLines);
                    }
                    textLayoutWrite.invoke(
                            null,
                            outWire,
                            aVal,
                            eVal,
                            textId,
                            color,
                            fontSize,
                            fontStyle,
                            fontWeight,
                            fontFamily,
                            textAlign,
                            overflow,
                            maxLines);
                    convertedCoreText++;
                } else if (bycClass.isInstance(op)) {
                    // byc.a(bsf) is an empty no-op in the APK; write opcode 211 + visId
                    // explicitly so responsive layout visibility switching works.
                    int visId = getIntField(op, "a");
                    writeOpByte.invoke(outWire, RC_OP_COMPONENT_VISIBILITY);
                    writeInt.invoke(outWire, visId);
                    emittedVis++;
                } else if (bxxClass.isInstance(op)) {
                    // Android 16 (v6) BackgroundModifierOperation only reads static RGBA;
                    // resolve v7 colorId (flags=2) into r,g,b,a and write flags=0.
                    boolean useColorId = getBooleanField(op, "e");
                    int colorId = getIntField(op, "f");
                    float r = getFloatField(op, "a");
                    float g = getFloatField(op, "b");
                    float b = getFloatField(op, "c");
                    float a = getFloatField(op, "d");
                    int shapeType = getIntField(op, "g");
                    if (useColorId) {
                        Integer argb = colorMap.get(colorId);
                        if (argb != null) {
                            a = ((argb >>> 24) & 0xFF) / 255.0f;
                            r = ((argb >>> 16) & 0xFF) / 255.0f;
                            g = ((argb >>> 8) & 0xFF) / 255.0f;
                            b = (argb & 0xFF) / 255.0f;
                        }
                    }
                    bgWrite.invoke(null, outWire, 0, 0, r, g, b, a, shapeType);
                    convertedBg++;
                } else if (bxyClass.isInstance(op)) {
                    // Android 16 (v6) BorderModifierOperation (op 107) only reads static RGBA;
                    // resolve v7 colorId (g=true, h=colorId) into r,g,b,a and write flags=0.
                    boolean useColorId = getBooleanField(op, "g");
                    int colorId = getIntField(op, "h");
                    boolean isRoundRect = getBooleanField(op, "j");
                    float borderWidth = getFloatField(op, "a");
                    float roundedCorner = getFloatField(op, "b");
                    float r = getFloatField(op, "c");
                    float g = getFloatField(op, "d");
                    float b = getFloatField(op, "e");
                    float a = getFloatField(op, "f");
                    int shapeType = getIntField(op, "i");
                    if (useColorId) {
                        Integer argb = colorMap.get(colorId);
                        if (argb != null) {
                            a = ((argb >>> 24) & 0xFF) / 255.0f;
                            r = ((argb >>> 16) & 0xFF) / 255.0f;
                            g = ((argb >>> 8) & 0xFF) / 255.0f;
                            b = (argb & 0xFF) / 255.0f;
                        }
                    }
                    writeOpByte.invoke(outWire, 107);
                    writeInt.invoke(outWire, 0);
                    writeInt.invoke(outWire, 0);
                    writeInt.invoke(outWire, isRoundRect ? 0 : 1);
                    writeInt.invoke(outWire, 0);
                    writeFloat.invoke(outWire, borderWidth);
                    writeFloat.invoke(outWire, roundedCorner);
                    writeFloat.invoke(outWire, r);
                    writeFloat.invoke(outWire, g);
                    writeFloat.invoke(outWire, b);
                    writeFloat.invoke(outWire, a);
                    writeInt.invoke(outWire, shapeType);
                    convertedBorder++;
                } else if (busClass.isInstance(op)) {
                    // Android 16 (v6) IntegerExpression cannot read FloatExpression IDs
                    // from mFloatMap. Inline ONLY user-allocated float IDs (> 41) so
                    // IntegerExpression operators (0..27) and system IDs are never corrupted.
                    int id = getIntField(op, "a");
                    int mask = getIntField(op, "c");
                    int[] origArr = (int[]) getFieldValue(op, "b");
                    int[] arr = origArr != null ? Arrays.copyOf(origArr, origArr.length) : new int[0];
                    for (int i = 0; i < arr.length && i < 32; i++) {
                        if (((mask >>> i) & 1) != 0) {
                            int refId = arr[i];
                            if (refId > RC_SYSTEM_ID_MAX && refId < 65536) {
                                Float fv = userFloatMap.get(refId);
                                if (fv != null) {
                                    arr[i] = Math.round(fv);
                                    mask &= ~(1 << i);
                                    patchedIntRefs++;
                                }
                            }
                        }
                    }
                    intExprWrite.invoke(null, outWire, id, mask, arr);
                } else if (byxClass.isInstance(op)) {
                    // Avoid Android 16 RemoteComposeCanvas ScrollModifierOperation.onTouchUp
                    // ArrayIndexOutOfBoundsException (-1) crash AND consume its CONTAINER_END.
                    if (bwrClass.isInstance(op)) {
                        skipContainerDepth++;
                    }
                    skippedV7++;
                    recordSkip(skippedSummary, "ScrollModifier(226)");
                } else {
                    if (buiClass.isInstance(op)) {
                        patchedExprVars += patchFloatExpressionSystemVars(
                                op, fontSizeVar33, densityVar27);
                    }
                    int savedC = wirePosField.getInt(outWire);
                    int savedD = wireSizeField.getInt(outWire);
                    try {
                        Method writeOp = op.getClass().getMethod("a", bsfClass);
                        writeOp.invoke(op, outWire);
                        int newD = wireSizeField.getInt(outWire);
                        if (newD == savedD) {
                            zeroByteOps++;
                            if (logDiag && zeroByteOps <= 15) {
                                Log.w("YourWidgetDiag", "Zero-byte op: "
                                        + op.getClass().getName() + " -> " + op);
                            }
                        } else {
                            byte[] wireBuf = (byte[]) wireBufField.get(outWire);
                            int opcode = wireBuf[savedD] & 0xFF;
                            if (opcode != RC_OP_HEADER && v6OpLookup.invoke(v6OpTable, opcode) == null) {
                                // Roll back any opcode absent from Android 16's v6 op table
                                // (brx.b(6, 0)) so the launcher parser never aborts on it.
                                wirePosField.setInt(outWire, savedC);
                                wireSizeField.setInt(outWire, savedD);
                                if (bwrClass.isInstance(op)) {
                                    skipContainerDepth++;
                                }
                                skippedV7++;
                                recordSkip(skippedSummary, op.getClass().getSimpleName() + "(" + opcode + ")");
                            }
                        }
                    } catch (Throwable writeErr) {
                        wirePosField.setInt(outWire, savedC);
                        wireSizeField.setInt(outWire, savedD);
                        if (bwrClass.isInstance(op)) {
                            skipContainerDepth++;
                        }
                        Throwable cause = writeErr.getCause() != null ? writeErr.getCause() : writeErr;
                        skippedV7++;
                        recordSkip(skippedSummary, op.getClass().getSimpleName() + "(err)");
                        Log.w("YourWidgetPreview",
                                "Skipped unsupported v7 op " + op.getClass().getName()
                                        + ": " + cause.getMessage());
                    }
                }
            }

            if (logDiag && skippedSummary != null && !skippedSummary.isEmpty()) {
                Log.i("YourWidgetDiag", "Skipped v7 ops: " + skippedSummary
                        + " remainingSkipDepth=" + skipContainerDepth);
            }

            Method toBytes = bsfClass.getMethod("C");
            byte[] outBytes = (byte[]) toBytes.invoke(outWire);
            Log.i("YourWidgetPreview",
                    "Downgraded RemoteCompose buffer: in=" + raw.length
                            + "B out=" + outBytes.length
                            + "B ops=" + ops.size()
                            + " coreText->textLayout=" + convertedCoreText
                            + " flow->row=" + convertedFlow
                            + " colorTheme=" + convertedTheme
                            + " bg=" + convertedBg
                            + " border=" + convertedBorder
                            + " vis=" + emittedVis
                            + " patchedVars=" + patchedExprVars
                            + " patchedIntRefs=" + patchedIntRefs
                            + " zeroOps=" + zeroByteOps
                            + " skipped=" + skippedV7
                            + " skipDepthEnd=" + skipContainerDepth);
            return outBytes;
        } catch (Throwable t) {
            Log.e("YourWidgetPreview", "Failed to downgrade RemoteCompose buffer", t);
            return raw;
        }
    }

    private static void recordSkip(Map<String, Integer> summary, String key) {
        if (summary == null) {
            return;
        }
        Integer prev = summary.get(key);
        summary.put(key, prev == null ? 1 : prev + 1);
    }

    private static Integer resolveColorExpression(
            Object op,
            Map<Integer, Integer> colorMap,
            Map<Integer, Float> floatMap,
            boolean isDark,
            boolean allowPartial) throws Exception {
        int mode = getIntField(op, "b");
        if (mode >= 0 && mode <= 3) {
            int rawC = getIntField(op, "c");
            int rawD = getIntField(op, "d");
            float t = getFloatField(op, "e");
            Integer c1 = (mode & 1) != 0 ? colorMap.get(rawC) : rawC;
            Integer c2 = (mode & 2) != 0 ? colorMap.get(rawD) : rawD;
            if (c1 == null && c2 == null) {
                return null;
            }
            if (!allowPartial && (c1 == null || c2 == null)) {
                return null;
            }
            if (c1 == null) {
                return c2;
            }
            if (c2 == null) {
                return c1;
            }
            if (Float.isNaN(t)) {
                int tId = Float.floatToRawIntBits(t) & 0x3FFFFF;
                Float resolvedT = floatMap.get(tId);
                if (resolvedT != null) {
                    t = resolvedT;
                } else {
                    return isDark ? c1 : c2;
                }
            }
            if (t <= 0.0f) {
                return c1;
            }
            if (t >= 1.0f) {
                return c2;
            }
            int a1 = (c1 >>> 24) & 0xFF, r1 = (c1 >>> 16) & 0xFF, g1 = (c1 >>> 8) & 0xFF, b1 = c1 & 0xFF;
            int a2 = (c2 >>> 24) & 0xFF, r2 = (c2 >>> 16) & 0xFF, g2 = (c2 >>> 8) & 0xFF, b2 = c2 & 0xFF;
            int a = Math.round(a1 + (a2 - a1) * t);
            int r = Math.round(r1 + (r2 - r1) * t);
            int g = Math.round(g1 + (g2 - g1) * t);
            int b = Math.round(b1 + (b2 - b1) * t);
            return (a << 24) | (r << 16) | (g << 8) | b;
        }
        if (mode == 4) {
            Float h = resolveFloatVal(getFloatField(op, "f"), floatMap);
            Float s = resolveFloatVal(getFloatField(op, "g"), floatMap);
            Float v = resolveFloatVal(getFloatField(op, "h"), floatMap);
            if (h == null || s == null || v == null) {
                return null;
            }
            int alpha = getIntField(op, "i") & 0xFF;
            float hue = h <= 1.0f ? h * 360.0f : h;
            return Color.HSVToColor(alpha, new float[]{hue, clamp01(s), clamp01(v)});
        }
        if (mode == 5) {
            Float r = resolveFloatVal(getFloatField(op, "j"), floatMap);
            Float g = resolveFloatVal(getFloatField(op, "k"), floatMap);
            Float b = resolveFloatVal(getFloatField(op, "l"), floatMap);
            Float a = resolveFloatVal(getFloatField(op, "m"), floatMap);
            if (r == null || g == null || b == null || a == null) {
                return null;
            }
            return (Math.round(clamp01(a) * 255.0f) << 24)
                    | (Math.round(clamp01(r) * 255.0f) << 16)
                    | (Math.round(clamp01(g) * 255.0f) << 8)
                    | Math.round(clamp01(b) * 255.0f);
        }
        return null;
    }

    private static Float resolveFloatVal(float val, Map<Integer, Float> floatMap) {
        if (!Float.isNaN(val)) {
            return val;
        }
        int id = Float.floatToRawIntBits(val) & 0x3FFFFF;
        return floatMap.get(id);
    }

    private static float clamp01(float v) {
        return Math.max(0.0f, Math.min(1.0f, v));
    }

    private static boolean isFloatRpnOp(int rawBits) {
        int masked = rawBits & 0x7FFFFF;
        return masked > RC_FLOAT_OP_BASE && masked <= RC_FLOAT_OP_MAX;
    }

    private static int patchFloatExpressionSystemVars(
            Object op, float fontSizeVar33, float densityVar27) {
        int count = 0;
        Class<?> cls = op.getClass();
        while (cls != null && cls != Object.class) {
            for (Field f : cls.getDeclaredFields()) {
                if (f.getType() == float[].class) {
                    try {
                        f.setAccessible(true);
                        float[] arr = (float[]) f.get(op);
                        if (arr != null) {
                            for (int i = 0; i < arr.length; i++) {
                                if (Float.isNaN(arr[i])) {
                                    int bits = Float.floatToRawIntBits(arr[i]);
                                    if (!isFloatRpnOp(bits)) {
                                        int varId = bits & 0x3FFFFF;
                                        if (varId == 33) { // [33] ID_FONT_SIZE
                                            arr[i] = fontSizeVar33;
                                            count++;
                                        } else if (varId == 27) { // [27] ID_DENSITY
                                            arr[i] = densityVar27;
                                            count++;
                                        }
                                    }
                                }
                            }
                        }
                    } catch (Throwable ignored) {
                    }
                }
            }
            cls = cls.getSuperclass();
        }
        return count;
    }

    /**
     * Evaluates a RemoteCompose FloatExpression RPN array (see bzt.java) directly
     * without fragile toString() parsing.
     */
    private static Float evalFloatRpn(float[] expr, Map<Integer, Float> floatMap) {
        if (expr == null || expr.length == 0) {
            return null;
        }
        float[] stack = new float[64];
        int sp = 0;
        for (float tok : expr) {
            if (!Float.isNaN(tok)) {
                if (sp >= stack.length) return null;
                stack[sp++] = tok;
                continue;
            }
            int bits = Float.floatToRawIntBits(tok);
            if (!isFloatRpnOp(bits)) {
                int id = bits & 0x3FFFFF;
                Float v = floatMap.get(id);
                if (v == null || sp >= stack.length) {
                    return null;
                }
                stack[sp++] = v;
                continue;
            }
            int op = (bits & 0x7FFFFF) - RC_FLOAT_OP_BASE;
            switch (op) {
                case 0: // NOP
                case 55: // nop
                    break;
                case 1: // +
                    if (sp < 2) return null;
                    { float b = stack[--sp], a = stack[--sp]; stack[sp++] = a + b; }
                    break;
                case 2: // -
                    if (sp < 2) return null;
                    { float b = stack[--sp], a = stack[--sp]; stack[sp++] = a - b; }
                    break;
                case 3: // *
                    if (sp < 2) return null;
                    { float b = stack[--sp], a = stack[--sp]; stack[sp++] = a * b; }
                    break;
                case 4: // /
                    if (sp < 2) return null;
                    { float b = stack[--sp], a = stack[--sp]; if (b == 0.0f) return null; stack[sp++] = a / b; }
                    break;
                case 5: // %
                    if (sp < 2) return null;
                    { float b = stack[--sp], a = stack[--sp]; if (b == 0.0f) return null; stack[sp++] = a % b; }
                    break;
                case 6: // min
                    if (sp < 2) return null;
                    { float b = stack[--sp], a = stack[--sp]; stack[sp++] = Math.min(a, b); }
                    break;
                case 7: // max
                    if (sp < 2) return null;
                    { float b = stack[--sp], a = stack[--sp]; stack[sp++] = Math.max(a, b); }
                    break;
                case 8: // pow
                    if (sp < 2) return null;
                    { float b = stack[--sp], a = stack[--sp]; stack[sp++] = (float) Math.pow(a, b); }
                    break;
                case 9: // sqrt
                    if (sp < 1) return null;
                    stack[sp - 1] = (float) Math.sqrt(stack[sp - 1]);
                    break;
                case 10: // abs
                    if (sp < 1) return null;
                    stack[sp - 1] = Math.abs(stack[sp - 1]);
                    break;
                case 11: // sign
                    if (sp < 1) return null;
                    stack[sp - 1] = Math.signum(stack[sp - 1]);
                    break;
                case 12: // copySign
                    if (sp < 2) return null;
                    { float b = stack[--sp], a = stack[--sp]; stack[sp++] = Math.copySign(a, b); }
                    break;
                case 13: // exp
                    if (sp < 1) return null;
                    stack[sp - 1] = (float) Math.exp(stack[sp - 1]);
                    break;
                case 14: // floor
                    if (sp < 1) return null;
                    stack[sp - 1] = (float) Math.floor(stack[sp - 1]);
                    break;
                case 15: // log10
                    if (sp < 1) return null;
                    stack[sp - 1] = (float) Math.log10(stack[sp - 1]);
                    break;
                case 16: // ln
                    if (sp < 1) return null;
                    stack[sp - 1] = (float) Math.log(stack[sp - 1]);
                    break;
                case 17: // round
                    if (sp < 1) return null;
                    stack[sp - 1] = Math.round(stack[sp - 1]);
                    break;
                case 18: // sin
                    if (sp < 1) return null;
                    stack[sp - 1] = (float) Math.sin(stack[sp - 1]);
                    break;
                case 19: // cos
                    if (sp < 1) return null;
                    stack[sp - 1] = (float) Math.cos(stack[sp - 1]);
                    break;
                case 20: // tan
                    if (sp < 1) return null;
                    stack[sp - 1] = (float) Math.tan(stack[sp - 1]);
                    break;
                case 21: // asin
                    if (sp < 1) return null;
                    stack[sp - 1] = (float) Math.asin(stack[sp - 1]);
                    break;
                case 22: // acos
                    if (sp < 1) return null;
                    stack[sp - 1] = (float) Math.acos(stack[sp - 1]);
                    break;
                case 23: // atan
                    if (sp < 1) return null;
                    stack[sp - 1] = (float) Math.atan(stack[sp - 1]);
                    break;
                case 24: // atan2
                    if (sp < 2) return null;
                    { float x = stack[--sp], y = stack[--sp]; stack[sp++] = (float) Math.atan2(y, x); }
                    break;
                case 25: // mad (a * b + c)
                    if (sp < 3) return null;
                    { float c = stack[--sp], b = stack[--sp], a = stack[--sp]; stack[sp++] = a * b + c; }
                    break;
                case 26: // ifElse
                    if (sp < 3) return null;
                    { float cond = stack[--sp], ifTrue = stack[--sp], ifFalse = stack[--sp]; stack[sp++] = cond > 0.0f ? ifTrue : ifFalse; }
                    break;
                case 27: // clamp (val, min, max)
                    if (sp < 3) return null;
                    { float maxV = stack[--sp], minV = stack[--sp], val = stack[--sp]; stack[sp++] = Math.max(minV, Math.min(maxV, val)); }
                    break;
                case 28: // cbrt
                    if (sp < 1) return null;
                    stack[sp - 1] = (float) Math.cbrt(stack[sp - 1]);
                    break;
                case 29: // deg
                    if (sp < 1) return null;
                    stack[sp - 1] = (float) Math.toDegrees(stack[sp - 1]);
                    break;
                case 30: // rad
                    if (sp < 1) return null;
                    stack[sp - 1] = (float) Math.toRadians(stack[sp - 1]);
                    break;
                case 31: // ceil
                    if (sp < 1) return null;
                    stack[sp - 1] = (float) Math.ceil(stack[sp - 1]);
                    break;
                case 44: // step (edge, x)
                    if (sp < 2) return null;
                    { float x = stack[--sp], edge = stack[--sp]; stack[sp++] = x < edge ? 0.0f : 1.0f; }
                    break;
                case 45: // square
                    if (sp < 1) return null;
                    { float a = stack[sp - 1]; stack[sp - 1] = a * a; }
                    break;
                case 46: // dup
                    if (sp < 1 || sp >= stack.length) return null;
                    stack[sp] = stack[sp - 1];
                    sp++;
                    break;
                case 47: // hypot
                    if (sp < 2) return null;
                    { float b = stack[--sp], a = stack[--sp]; stack[sp++] = (float) Math.hypot(a, b); }
                    break;
                case 48: // swap
                    if (sp < 2) return null;
                    { float tmp = stack[sp - 1]; stack[sp - 1] = stack[sp - 2]; stack[sp - 2] = tmp; }
                    break;
                case 49: // lerp (a, b, t)
                    if (sp < 3) return null;
                    { float t = stack[--sp], b = stack[--sp], a = stack[--sp]; stack[sp++] = a + (b - a) * t; }
                    break;
                case 50: // smooth_step (e0, e1, x)
                    if (sp < 3) return null;
                    {
                        float x = stack[--sp], e1 = stack[--sp], e0 = stack[--sp];
                        if (e1 == e0) return null;
                        float t = clamp01((x - e0) / (e1 - e0));
                        stack[sp++] = t * t * (3.0f - 2.0f * t);
                    }
                    break;
                case 51: // log2
                    if (sp < 1) return null;
                    stack[sp - 1] = (float) (Math.log(stack[sp - 1]) / Math.log(2.0));
                    break;
                case 52: // inv
                    if (sp < 1 || stack[sp - 1] == 0.0f) return null;
                    stack[sp - 1] = 1.0f / stack[sp - 1];
                    break;
                case 53: // fract
                    if (sp < 1) return null;
                    { float a = stack[sp - 1]; stack[sp - 1] = (float) (a - Math.floor(a)); }
                    break;
                case 73: // change_sign
                    if (sp < 1) return null;
                    stack[sp - 1] = -stack[sp - 1];
                    break;
                default:
                    return null;
            }
        }
        return sp == 1 ? stack[0] : null;
    }

    private static Field findField(Class<?> cls, String name) throws NoSuchFieldException {
        Class<?> current = cls;
        while (current != null) {
            try {
                Field f = current.getDeclaredField(name);
                f.setAccessible(true);
                return f;
            } catch (NoSuchFieldException ignored) {
                current = current.getSuperclass();
            }
        }
        throw new NoSuchFieldException(name + " in " + cls.getName());
    }

    private static Object getFieldValue(Object obj, String name) throws Exception {
        return findField(obj.getClass(), name).get(obj);
    }

    private static int getIntField(Object obj, String name) throws Exception {
        return findField(obj.getClass(), name).getInt(obj);
    }

    private static float getFloatField(Object obj, String name) throws Exception {
        return findField(obj.getClass(), name).getFloat(obj);
    }

    private static boolean getBooleanField(Object obj, String name) throws Exception {
        return findField(obj.getClass(), name).getBoolean(obj);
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
