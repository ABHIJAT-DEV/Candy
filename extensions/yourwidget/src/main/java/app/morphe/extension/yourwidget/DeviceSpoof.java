/*
 * Copyright (C) 2026 piko <https://github.com/crimera/piko>
 *
 * See the included NOTICE file for GPLv3 §7(b) terms that apply to this code.
 */

package app.morphe.extension.yourwidget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.util.Log;
import java.util.Arrays;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RemoteViews;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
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
     * by parsing with the app's bundled RemoteCompose v7 buffer (bsa), converting
     * v7 CoreText (opcode 239, bxl) into v6 TextLayout (opcode 208, bxt), and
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
            Class<?> bxxClass = Class.forName("bxx", false, cl);
            Class<?> bycClass = Class.forName("byc", false, cl);
            Class<?> bxlClass = Class.forName("bxl", false, cl);
            Class<?> bxtClass = Class.forName("bxt", false, cl);

            // Parse incoming v7 bytes into an ArrayList of Operation objects.
            Object inBsa = bsaClass.getConstructor().newInstance();
            Method loadMethod = bsaClass.getMethod("f", InputStream.class, bsaClass);
            loadMethod.invoke(null, new ByteArrayInputStream(raw), inBsa);

            ArrayList<Object> ops = new ArrayList<>();
            Object idMap = bznClass.getConstructor().newInstance();
            Method parseMethod = bsaClass.getMethod("e", ArrayList.class, bzoClass);
            parseMethod.invoke(inBsa, ops, idMap);

            // Re-serialize into a v6 RemoteComposeBuffer (apiLevel = 6).
            Constructor<?> bsaV6Ctor = bsaClass.getConstructor(int.class);
            Object outBsa = bsaV6Ctor.newInstance(6);
            Object outWire = getFieldValue(outBsa, "a");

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

            // Pre-pass: resolve ColorConstant and ColorExpression tween pairs
            // using the current system light/dark mode so CoreText->TextLayout
            // gets real Material colors and theme color IDs are initialized.
            boolean isDark = (Resources.getSystem().getConfiguration().uiMode
                    & Configuration.UI_MODE_NIGHT_MASK) == Configuration.UI_MODE_NIGHT_YES;
            Map<Integer, Integer> colorMap = new HashMap<>();
            Map<Integer, Integer> themeColors = new HashMap<>();
            for (Object op : ops) {
                if (op == null) {
                    continue;
                }
                String s = op.toString();
                if (s.startsWith("ColorConstant[")) {
                    // Format: ColorConstant[44] = 0xffe3e2e9
                    int close = s.indexOf(']');
                    int hex = s.indexOf("0x");
                    if (close > 14 && hex > close) {
                        try {
                            int id = Integer.parseInt(s.substring(14, close));
                            int argb = (int) Long.parseLong(s.substring(hex + 2).trim(), 16);
                            colorMap.put(id, argb);
                        } catch (Throwable ignored) {
                        }
                    }
                } else if (s.startsWith("ColorExpression[") && s.contains("tween([")) {
                    // Format: ColorExpression[46] = tween([45], [44], 0.0)
                    // First arg is dark color ID, second arg is light color ID.
                    int close = s.indexOf(']');
                    int tIdx = s.indexOf("tween([");
                    if (close > 16 && tIdx > close) {
                        try {
                            int id = Integer.parseInt(s.substring(16, close));
                            int dEnd = s.indexOf(']', tIdx + 7);
                            int lStart = s.indexOf('[', dEnd);
                            int lEnd = s.indexOf(']', lStart);
                            if (dEnd > 0 && lStart > 0 && lEnd > lStart) {
                                int darkId = Integer.parseInt(s.substring(tIdx + 7, dEnd));
                                int lightId = Integer.parseInt(s.substring(lStart + 1, lEnd));
                                Integer chosen = colorMap.get(isDark ? darkId : lightId);
                                if (chosen != null) {
                                    colorMap.put(id, chosen);
                                    themeColors.put(id, chosen);
                                }
                            }
                        } catch (Throwable ignored) {
                        }
                    }
                }
            }

            DisplayMetrics dm = Resources.getSystem().getDisplayMetrics();
            float fontSizeVar33 = 14.0f * dm.scaledDensity;
            float densityVar27 = dm.density;

            // Pre-pass 2: evaluate FloatConstant and FloatExpression values so
            // CoreText->TextLayout receives concrete pixel font sizes and weights
            // (Android 16 v6 TextLayout does not resolve NaN expression IDs).
            Map<Integer, Float> floatMap = new HashMap<>();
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
                String s = op.toString();
                if (s.startsWith("FloatConstant[")) {
                    int close = s.indexOf(']');
                    int eq = s.indexOf('=');
                    if (close > 14 && eq > close) {
                        try {
                            int id = Integer.parseInt(s.substring(14, close));
                            float val = Float.parseFloat(s.substring(eq + 1).trim());
                            floatMap.put(id, val);
                        } catch (Throwable ignored) {
                        }
                    }
                } else if (s.startsWith("FloatExpression[")) {
                    int close = s.indexOf(']');
                    int openP = s.indexOf('(', close);
                    int closeP = s.lastIndexOf(')');
                    if (close > 16 && openP > close && closeP > openP) {
                        try {
                            int id = Integer.parseInt(s.substring(16, close));
                            Float val = evalRpn(s.substring(openP + 1, closeP), floatMap);
                            if (val != null && !Float.isNaN(val) && !Float.isInfinite(val)) {
                                floatMap.put(id, val);
                            }
                        } catch (Throwable ignored) {
                        }
                    }
                }
            }

            long nowMs = SystemClock.elapsedRealtime();
            boolean logDiag = (nowMs - lastDiagDumpMs) > 30_000L;
            if (logDiag) {
                lastDiagDumpMs = nowMs;
                Log.i("YourWidgetDiag", "=== DUMP ops=" + ops.size()
                        + " in=" + raw.length + "B isDark=" + isDark
                        + " density=" + densityVar27 + " scaled=" + dm.scaledDensity + " ===");
                for (int idx = 0; idx < ops.size(); idx++) {
                    Object o = ops.get(idx);
                    if (o == null) continue;
                    if (busClass.isInstance(o)) {
                        try {
                            int id = getIntField(o, "a");
                            int mask = getIntField(o, "c");
                            int[] arr = (int[]) getFieldValue(o, "b");
                            Log.i("YourWidgetDiag", "op[" + idx + "] bus IntExpr[" + id
                                    + "] mask=0x" + Integer.toHexString(mask)
                                    + " arr=" + Arrays.toString(arr));
                        } catch (Throwable ignored) {
                        }
                    } else if (idx >= 90 || bxxClass.isInstance(o) || bycClass.isInstance(o)) {
                        String str = o.toString();
                        if (str.length() > 140) str = str.substring(0, 140) + "...";
                        Log.i("YourWidgetDiag", "op[" + idx + "] "
                                + o.getClass().getSimpleName() + ": " + str);
                    }
                }
            }

            int convertedCoreText = 0;
            int convertedBg = 0;
            int emittedVis = 0;
            int patchedExprVars = 0;
            int patchedIntRefs = 0;
            int skippedV7 = 0;
            int zeroByteOps = 0;

            for (Object op : ops) {
                if (op == null) {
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
                    // (opcode 138) so background/component colors never default to 0.
                    for (Map.Entry<Integer, Integer> entry : themeColors.entrySet()) {
                        writeOpByte.invoke(outWire, 138);
                        writeInt.invoke(outWire, entry.getKey());
                        writeInt.invoke(outWire, entry.getValue());
                    }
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
                                ? resolvedFw : 500.0f;
                    }
                    int fontFamily = getIntField(op, "K");
                    int textAlign = getIntField(op, "L");
                    int overflow = getIntField(op, "M");
                    int maxLines = getIntField(op, "N");
                    if (logDiag && convertedCoreText < 6) {
                        Log.i("YourWidgetDiag", "CoreText[" + convertedCoreText
                                + "] textId=" + textId + " color=0x" + Integer.toHexString(color)
                                + " fs=" + fontSize + " fw=" + fontWeight);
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
                    writeOpByte.invoke(outWire, 211);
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
                } else if (busClass.isInstance(op)) {
                    // Android 16 (v6) IntegerExpression cannot read FloatExpression IDs
                    // from mFloatMap (returns 0). Inline evaluated FloatExpression values
                    // as integer literals and clear their mask bits.
                    int id = getIntField(op, "a");
                    int mask = getIntField(op, "c");
                    int[] origArr = (int[]) getFieldValue(op, "b");
                    int[] arr = origArr != null ? Arrays.copyOf(origArr, origArr.length) : new int[0];
                    for (int i = 0; i < arr.length && i < 32; i++) {
                        if (((mask >>> i) & 1) != 0) {
                            int refId = arr[i];
                            if (refId >= 0 && refId < 65536) {
                                Float fv = floatMap.get(refId);
                                if (fv != null) {
                                    arr[i] = Math.round(fv);
                                    mask &= ~(1 << i);
                                    patchedIntRefs++;
                                }
                            }
                        }
                    }
                    intExprWrite.invoke(null, outWire, id, mask, arr);
                } else {
                    String opStr = op.toString();
                    if (opStr != null && opStr.startsWith("ScrollModifierOperation")) {
                        // Avoid Android 16 RemoteComposeCanvas ScrollModifierOperation.onTouchUp
                        // ArrayIndexOutOfBoundsException (-1) crash in launcher.
                        skippedV7++;
                        continue;
                    }
                    if (buiClass.isInstance(op)) {
                        patchedExprVars += patchFloatExpressionSystemVars(
                                op, fontSizeVar33, densityVar27);
                    }
                    int savedC = wirePosField.getInt(outWire);
                    int savedD = wireSizeField.getInt(outWire);
                    try {
                        Method writeOp = op.getClass().getMethod("a", bsfClass);
                        writeOp.invoke(op, outWire);
                        if (wirePosField.getInt(outWire) == savedC) {
                            zeroByteOps++;
                            if (logDiag && zeroByteOps <= 15) {
                                Log.w("YourWidgetDiag", "Zero-byte op: "
                                        + op.getClass().getName() + " -> " + op);
                            }
                        }
                    } catch (Throwable writeErr) {
                        wirePosField.setInt(outWire, savedC);
                        wireSizeField.setInt(outWire, savedD);
                        Throwable cause = writeErr.getCause() != null ? writeErr.getCause() : writeErr;
                        skippedV7++;
                        Log.w("YourWidgetPreview",
                                "Skipped unsupported v7 op " + op.getClass().getName()
                                        + ": " + cause.getMessage());
                    }
                }
            }

            Method toBytes = bsfClass.getMethod("C");
            byte[] outBytes = (byte[]) toBytes.invoke(outWire);
            Log.i("YourWidgetPreview",
                    "Downgraded RemoteCompose buffer: in=" + raw.length
                            + "B out=" + outBytes.length
                            + "B ops=" + ops.size()
                            + " coreText->textLayout=" + convertedCoreText
                            + " bg=" + convertedBg
                            + " vis=" + emittedVis
                            + " patchedVars=" + patchedExprVars
                            + " patchedIntRefs=" + patchedIntRefs
                            + " zeroOps=" + zeroByteOps
                            + " skipped=" + skippedV7);
            return outBytes;
        } catch (Throwable t) {
            Log.e("YourWidgetPreview", "Failed to downgrade RemoteCompose buffer", t);
            return raw;
        }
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
                                    if (bits == 0xFF800021) { // [33] ID_FONT_SIZE
                                        arr[i] = fontSizeVar33;
                                        count++;
                                    } else if (bits == 0xFF80001B) { // [27] ID_DENSITY
                                        arr[i] = densityVar27;
                                        count++;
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

    private static Float evalRpn(String expr, Map<Integer, Float> floatMap) {
        String[] tokens = expr.trim().split("\\s+");
        float[] stack = new float[64];
        int sp = 0;
        for (String tok : tokens) {
            if (tok.isEmpty()) {
                continue;
            }
            if (tok.startsWith("[") && tok.endsWith("]")) {
                int id = Integer.parseInt(tok.substring(1, tok.length() - 1));
                Float v = floatMap.get(id);
                if (v == null) {
                    return null;
                }
                stack[sp++] = v;
            } else if ("+".equals(tok)) {
                if (sp < 2) return null;
                float b = stack[--sp];
                float a = stack[--sp];
                stack[sp++] = a + b;
            } else if ("-".equals(tok)) {
                if (sp < 2) return null;
                float b = stack[--sp];
                float a = stack[--sp];
                stack[sp++] = a - b;
            } else if ("*".equals(tok)) {
                if (sp < 2) return null;
                float b = stack[--sp];
                float a = stack[--sp];
                stack[sp++] = a * b;
            } else if ("/".equals(tok)) {
                if (sp < 2) return null;
                float b = stack[--sp];
                float a = stack[--sp];
                if (b == 0.0f) return null;
                stack[sp++] = a / b;
            } else if ("min".equals(tok)) {
                if (sp < 2) return null;
                float b = stack[--sp];
                float a = stack[--sp];
                stack[sp++] = Math.min(a, b);
            } else if ("max".equals(tok)) {
                if (sp < 2) return null;
                float b = stack[--sp];
                float a = stack[--sp];
                stack[sp++] = Math.max(a, b);
            } else if ("ifElse".equals(tok)) {
                if (sp < 3) return null;
                float cond = stack[--sp];
                float ifTrue = stack[--sp];
                float ifFalse = stack[--sp];
                stack[sp++] = cond > 0.0f ? ifTrue : ifFalse;
            } else {
                try {
                    stack[sp++] = Float.parseFloat(tok);
                } catch (NumberFormatException e) {
                    return null;
                }
            }
            if (sp >= stack.length) {
                return null;
            }
        }
        return sp == 1 ? stack[0] : null;
    }

    private static void logObjectFields(String tag, String label, Object obj) {
        StringBuilder sb = new StringBuilder(label).append(": ");
        Class<?> cls = obj.getClass();
        while (cls != null && cls != Object.class) {
            for (Field f : cls.getDeclaredFields()) {
                try {
                    f.setAccessible(true);
                    sb.append(f.getName()).append('=').append(f.get(obj)).append(' ');
                } catch (Throwable ignored) {
                }
            }
            cls = cls.getSuperclass();
        }
        Log.i(tag, sb.toString());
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
