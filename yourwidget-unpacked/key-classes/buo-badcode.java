package defpackage;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class buo extends brl {
    public static final /* synthetic */ int h = 0;
    private static final short[] i = {5, 6, 7, 8, 9, 11, 12, 13, 14, 15, 16, 17, 18, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32};
    private static final String[] j = {"DOC_WIDTH", "DOC_HEIGHT", "DOC_DENSITY_AT_GENERATION", "DOC_DESIRED_FPS", "DOC_CONTENT_DESCRIPTION", "DOC_SOURCE", "DOC_DATA_UPDATE", "HOST_EXCEPTION_HANDLER", "DOC_PROFILES", "PAINT_MEASURE", "DEBUG", "MEASURE_VERSION", "TOUCH_VERSION", "PRIORITY_FIX", "LT_RESIZE", "ARRAY_LISTENERS", "CLICK_VERSION", "DENSITY_BEHAVIOR", "OPTIMIZATION_LEVEL", "DISALLOW_INTERCEPT_TOUCH", "DATA_PASS_CANVAS_OPS", "COMPRESS", "DOC_SCROLL"};
    public final int a;
    public final int b;
    public final int c;
    int d;
    int e;
    final long f;
    public int g;
    private dkd k;

    public buo(int i2, int i3, int i4, dkd dkdVar) {
        Float f;
        this.d = 256;
        this.e = 256;
        this.f = 0L;
        this.g = 0;
        this.a = i2;
        this.b = i3;
        this.c = i4;
        this.k = dkdVar;
        this.d = d(5, 256);
        this.e = d(6, 256);
        dkd dkdVar2 = this.k;
        if (dkdVar2 != null && (f = (Float) dkdVar2.d(7)) != null) {
            f.floatValue();
        }
        this.g = d(14, 0);
    }

    public static int e(bsf bsfVar) {
        if (bsfVar.c != 0) {
            throw new IllegalStateException("Invalid buffer reading position; can't read the header");
        }
        if (bsfVar.g() != 0) {
            bsfVar.c = 0;
            return -1;
        }
        int i2 = bsfVar.i();
        int i3 = bsfVar.i();
        bsfVar.c = 0;
        return l(i2, i3);
    }

    public static buo f(bsf bsfVar) {
        if (bsfVar.c != 0) {
            throw new IllegalStateException("Invalid buffer reading position; can't read the header.");
        }
        int g = bsfVar.g();
        if (g != 0) {
            throw new IOException(a.aJ(g, "Invalid header ", " != 0"));
        }
        int i2 = bsfVar.i();
        int i3 = bsfVar.i();
        int i4 = bsfVar.i();
        if (i2 < 65536) {
            return new buo(i2, i3, i4, bsfVar.i(), bsfVar.i(), bsfVar.k());
        }
        int i5 = (-65536) & i2;
        if (i5 != 76283904) {
            throw new IOException(a.aJ(i5, "Invalid header MAGIC_NUMBER ", " != 76283904"));
        }
        char c = (char) i2;
        int i6 = bsfVar.i();
        if (i6 < 0 || i6 > 1000) {
            throw new IOException(a.aN(i6, "Invalid table size "));
        }
        short[] sArr = new short[i6];
        Object[] objArr = new Object[i6];
        h(bsfVar, sArr, objArr);
        dkd dkdVar = new dkd(null);
        for (int i7 = 0; i7 < i6; i7++) {
            dkdVar.f(sArr[i7], objArr[i7]);
        }
        return new buo(c, i3, i4, dkdVar);
    }

    public static void g(bsf bsfVar, int i2, short[] sArr, Object[] objArr) {
        bsfVar.q(0);
        if (i2 < 7) {
            if (i2 != 6) {
                throw new RuntimeException(a.aN(i2, "Unsupported API level "));
            }
            bsfVar.w(1);
            bsfVar.w(0);
            bsfVar.w(0);
            int k = k(sArr, objArr, 5);
            int k2 = k(sArr, objArr, 6);
            bsfVar.w(k);
            bsfVar.w(k2);
            bsfVar.x(0L);
            return;
        }
        bsfVar.w(76283905);
        bsfVar.w(1);
        bsfVar.w(0);
        int length = sArr.length;
        bsfVar.w(length);
        for (int i3 = 0; i3 < length; i3++) {
            short s = sArr[i3];
            Object obj = objArr[i3];
            if (obj instanceof String) {
                bsfVar.y((short) (s | 3072));
                byte[] bytes = ((String) objArr[i3]).getBytes();
                bsfVar.y(bytes.length + 4);
                bsfVar.t(bytes);
            } else if (obj instanceof Integer) {
                bsfVar.y(s);
                bsfVar.y(4);
                bsfVar.w(((Integer) objArr[i3]).intValue());
            } else if (obj instanceof Float) {
                bsfVar.y((short) (s | 1024));
                bsfVar.y(4);
                bsfVar.v(((Float) objArr[i3]).floatValue());
            } else {
                if (!(obj instanceof Long)) {
                    throw new IllegalArgumentException("Unsupported property type: ".concat(String.valueOf(obj == null ? "null" : obj.getClass().getName())));
                }
                bsfVar.y((short) (s | 2048));
                bsfVar.y(8);
                bsfVar.x(((Long) objArr[i3]).longValue());
            }
        }
    }

    public static void h(bsf bsfVar, short[] sArr, Object[] objArr) {
        for (int i2 = 0; i2 < sArr.length; i2++) {
            short j2 = (short) bsfVar.j();
            bsfVar.j();
            sArr[i2] = (short) (j2 & 63);
            int i3 = j2 >> 10;
            if (i3 == 0) {
                objArr[i2] = Integer.valueOf(bsfVar.i());
            } else if (i3 == 1) {
                objArr[i2] = Float.valueOf(bsfVar.a());
            } else if (i3 == 2) {
                objArr[i2] = Long.valueOf(bsfVar.k());
            } else if (i3 == 3) {
                objArr[i2] = bsfVar.G();
            }
        }
    }

    public static byte[] i(byte[] bArr, int i2) {
        char c;
        buo buoVar;
        int i3;
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr, 0, i2);
        DataInputStream dataInputStream = new DataInputStream(byteArrayInputStream);
        try {
            byte readByte = dataInputStream.readByte();
            if (readByte != 0) {
                throw new IOException(a.aJ(readByte, "Invalid header ", " != 0"));
            }
            int readInt = dataInputStream.readInt();
            int readInt2 = dataInputStream.readInt();
            int readInt3 = dataInputStream.readInt();
            char c2 = 2;
            if (readInt < 65536) {
                buoVar = new buo(readInt, readInt2, readInt3, dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readLong());
                dataInputStream.close();
                c = 2;
            } else {
                int i4 = (-65536) & readInt;
                if (i4 != 76283904) {
                    throw new IOException(a.aJ(i4, "Invalid header MAGIC_NUMBER ", " != 76283904"));
                }
                char c3 = (char) readInt;
                int readInt4 = dataInputStream.readInt();
                if (readInt4 < 0 || readInt4 > 1000) {
                    throw new IOException(a.aN(readInt4, "Invalid table size "));
                }
                short[] sArr = new short[readInt4];
                Object[] objArr = new Object[readInt4];
                for (int i5 = 0; i5 < readInt4; i5++) {
                    short readShort = dataInputStream.readShort();
                    dataInputStream.readShort();
                    int i6 = readShort >> 10;
                    sArr[i5] = (short) (readShort & 63);
                    if (i6 == 0) {
                        objArr[i5] = Integer.valueOf(dataInputStream.readInt());
                    } else if (i6 == 1) {
                        objArr[i5] = Float.valueOf(dataInputStream.readFloat());
                    } else if (i6 == 2) {
                        objArr[i5] = Long.valueOf(dataInputStream.readLong());
                    } else if (i6 != 3) {
                        continue;
                    } else {
                        int readInt5 = dataInputStream.readInt();
                        if (readInt5 < 0 || readInt5 > 4000) {
                            throw new IOException(a.aN(readInt5, "String length exceeds limit: "));
                        }
                        byte[] bArr2 = new byte[readInt5];
                        dataInputStream.readFully(bArr2);
                        objArr[i5] = new String(bArr2);
                    }
                }
                dkd dkdVar = new dkd(null);
                int i7 = 0;
                while (i7 < readInt4) {
                    dkdVar.f(sArr[i7], objArr[i7]);
                    i7++;
                    c2 = c2;
                }
                c = c2;
                buo buoVar2 = new buo(c3, readInt2, readInt3, dkdVar);
                dataInputStream.close();
                buoVar = buoVar2;
            }
            int available = i2 - byteArrayInputStream.available();
            Object j2 = buoVar.j();
            if (j2 != null) {
                Integer num = 0;
                if (!num.equals(j2)) {
                    Integer num2 = 1;
                    if (!num2.equals(j2)) {
                        throw new IOException("Unsupported document compression ".concat(j2.toString()));
                    }
                    byte[] bArr3 = new byte[available];
                    ByteBuffer wrap = ByteBuffer.wrap(bArr, 0, available);
                    int i8 = wrap.getInt(13);
                    System.arraycopy(bArr, 0, bArr3, 0, 13);
                    int i9 = 17;
                    int i10 = 0;
                    int i11 = 0;
                    int i12 = 17;
                    while (i10 < i8) {
                        int i13 = i9 + 4;
                        if (i13 > available || (i3 = i13 + ((char) wrap.getShort(i9 + 2))) > available) {
                            break;
                        }
                        if ((wrap.getShort(i9) & 63) != 31) {
                            int i14 = i3 - i9;
                            System.arraycopy(bArr, i9, bArr3, i12, i14);
                            i12 += i14;
                            i11++;
                        }
                        i10++;
                        i9 = i3;
                    }
                    if (i10 != i8 || i9 != available) {
                        throw new IOException("Malformed header properties");
                    }
                    ByteBuffer.wrap(bArr3).putInt(13, i11);
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream((int) Math.min(i2 << c, 1048576L));
                    byteArrayOutputStream.write(bArr3, 0, i12);
                    Inflater inflater = new Inflater();
                    try {
                        try {
                            inflater.setInput(bArr, available, i2 - available);
                            byte[] bArr4 = new byte[8192];
                            long j3 = 0;
                            while (!inflater.finished()) {
                                int inflate = inflater.inflate(bArr4);
                                if (inflate == 0) {
                                    if (!inflater.finished()) {
                                        throw new IOException(inflater.needsInput() ? "Truncated compressed document" : "Invalid compressed document");
                                    }
                                    inflate = 0;
                                }
                                j3 += inflate;
                                if (j3 > 33554432) {
                                    throw new IOException(a.aJ(33554432, "Decompressed document exceeds ", " bytes"));
                                }
                                byteArrayOutputStream.write(bArr4, 0, inflate);
                            }
                            if (inflater.getRemaining() > 0) {
                                throw new IOException("Unexpected data after the compressed document");
                            }
                            inflater.end();
                            return byteArrayOutputStream.toByteArray();
                        } catch (DataFormatException e) {
                            throw new IOException("Corrupted compressed document", e);
                        }
                    } catch (Throwable th) {
                        inflater.end();
                        throw th;
                    }
                }
            }
            return Arrays.copyOf(bArr, i2);
        } catch (Throwable th2) {
            dataInputStream.close();
            throw th2;
        }
    }

    private static int k(short[] sArr, Object[] objArr, int i2) {
        for (int i3 = 0; i3 < sArr.length; i3++) {
            if (sArr[i3] == i2) {
                Object obj = objArr[i3];
                if (obj instanceof Integer) {
                    return ((Integer) obj).intValue();
                }
                return 0;
            }
        }
        return 0;
    }

    private static int l(int i2, int i3) {
        if (i2 >= 65536) {
            if (((-65536) & i2) != 76283904) {
                return -1;
            }
            i2 = (char) i2;
        }
        if (i2 == 1) {
            if (i3 == 2) {
                return 8;
            }
            i2 = 1;
        }
        if (i2 == 1) {
            if (i3 == 1) {
                return 7;
            }
            i2 = 1;
        }
        if (i2 != 1 || i3 != 0) {
            if (i2 != 0) {
                return -1;
            }
            if (i3 > 3 && i3 != 0) {
                return -1;
            }
        }
        return 6;
    }

    @Override // defpackage.brl
    public final void a(bsf bsfVar) {
        int i2;
        dkd dkdVar = this.k;
        int i3 = 0;
        if (dkdVar == null || (i2 = dkdVar.a) <= 0) {
            int i4 = this.d;
            int i5 = this.e;
            long j2 = this.f;
            bsfVar.q(0);
            bsfVar.w(1);
            bsfVar.w(1);
            bsfVar.w(0);
            bsfVar.w(i4);
            bsfVar.w(i5);
            bsfVar.x(j2);
            return;
        }
        short[] sArr = new short[i2];
        Object[] objArr = new Object[i2];
        ArrayList arrayList = new ArrayList(dkdVar.e());
        Collections.sort(arrayList);
        int size = arrayList.size();
        int i6 = 0;
        while (i3 < size) {
            Integer num = (Integer) arrayList.get(i3);
            sArr[i6] = num.shortValue();
            objArr[i6] = this.k.d(num.intValue());
            i3++;
            i6++;
        }
        int l = l(1, 1);
        if (l < 7) {
            throw new IllegalStateException(a.aJ(l, "Header has properties but apiLevel is ", " which is less than 7"));
        }
        g(bsfVar, l, sArr, objArr);
    }

    public final int d(int i2, int i3) {
        Integer num;
        dkd dkdVar = this.k;
        return (dkdVar == null || (num = (Integer) dkdVar.d(i2)) == null) ? i3 : num.intValue();
    }

    public final Object j() {
        dkd dkdVar = this.k;
        if (dkdVar == null) {
            return null;
        }
        return dkdVar.d(31);
    }

    public final String toString() {
        if (this.k == null) {
            return "HEADER v" + this.a + '.' + this.b + '.' + this.c + ", " + this.d + " x " + this.e + " [" + this.f + ']';
        }
        String str = "";
        for (int i2 = 0; i2 < 23; i2++) {
            Object d = this.k.d(i[i2]);
            if (d != null) {
                str = str + "\n  " + j[i2] + ' ' + d.toString();
            }
        }
        return "HEADER v" + this.a + '.' + this.b + '.' + this.c + str;
    }

    public buo(int i2, int i3, int i4, int i5, int i6, long j2) {
        this.g = 0;
        this.a = i2;
        this.b = i3;
        this.c = i4;
        this.d = i5;
        this.e = i6;
        this.f = j2;
    }
}
