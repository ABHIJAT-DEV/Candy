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

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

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
    private static boolean dumpedFirstWidget;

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

            int convertedCoreText = 0;
            int skippedV7 = 0;
            boolean shouldDump = !dumpedFirstWidget && ops.size() > 20;
            if (shouldDump) {
                dumpedFirstWidget = true;
            }
            int opIndex = 0;

            for (Object op : ops) {
                if (op == null) {
                    continue;
                }
                if (shouldDump && opIndex < 120) {
                    Log.i("YourWidgetDump", "op[" + opIndex + "] "
                            + op.getClass().getName() + ": " + op);
                }
                if (buoClass.isInstance(op)) {
                    int width = getIntField(op, "d");
                    int height = getIntField(op, "e");
                    if (shouldDump) {
                        Log.i("YourWidgetDump", "HEADER raw=" + op);
                    }
                    headerWrite.invoke(
                            null,
                            outWire,
                            6,
                            new short[]{5, 6},
                            new Object[]{width, height});
                } else if (bxlClass.isInstance(op)) {
                    int aVal = getIntField(op, "a");
                    int eVal = getIntField(op, "e");
                    int textId = getIntField(op, "C");
                    int color = getIntField(op, "D");
                    int colorId = getIntField(op, "E");
                    float fontSize = getFloatField(op, "F");
                    float minFs = getFloatField(op, "G");
                    float maxFs = getFloatField(op, "H");
                    int fontStyle = getIntField(op, "I");
                    float fontWeight = getFloatField(op, "J");
                    int fontFamily = getIntField(op, "K");
                    int textAlign = getIntField(op, "L");
                    int overflow = getIntField(op, "M");
                    int maxLines = getIntField(op, "N");
                    if (shouldDump) {
                        Log.i("YourWidgetDump", "CORETEXT[" + convertedCoreText + "] "
                                + "id=" + aVal + " anim=" + eVal + " textId=" + textId
                                + " color=0x" + Integer.toHexString(color)
                                + " colorId=" + colorId
                                + " fontSize=" + fontSize
                                + "(nan=" + Float.isNaN(fontSize)
                                + ",bits=0x" + Integer.toHexString(Float.floatToRawIntBits(fontSize)) + ")"
                                + " minFs=" + minFs + " maxFs=" + maxFs
                                + " style=" + fontStyle + " weight=" + fontWeight
                                + " family=" + fontFamily + " align=" + textAlign
                                + " overflow=" + overflow + " maxLines=" + maxLines);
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
                } else {
                    int savedC = wirePosField.getInt(outWire);
                    int savedD = wireSizeField.getInt(outWire);
                    try {
                        Method writeOp = op.getClass().getMethod("a", bsfClass);
                        writeOp.invoke(op, outWire);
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
                opIndex++;
            }

            Method toBytes = bsfClass.getMethod("C");
            byte[] outBytes = (byte[]) toBytes.invoke(outWire);
            Log.i("YourWidgetPreview",
                    "Downgraded RemoteCompose buffer: in=" + raw.length
                            + "B out=" + outBytes.length
                            + "B ops=" + ops.size()
                            + " coreText->textLayout=" + convertedCoreText
                            + " skipped=" + skippedV7);
            return outBytes;
        } catch (Throwable t) {
            Log.e("YourWidgetPreview", "Failed to downgrade RemoteCompose buffer", t);
            return raw;
        }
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
