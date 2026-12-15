package defpackage;

import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes2.dex */
public class bsf {
    public final boolean[] e;
    public int c = 0;
    public int d = 0;
    public final pn f = new pn();
    int a = 1048576;
    public byte[] b = new byte[1048576];

    public bsf() {
        boolean[] zArr = new boolean[256];
        this.e = zArr;
        Arrays.fill(zArr, true);
    }

    public boolean A() {
        return this.d - this.c > 0;
    }

    public boolean B() {
        byte[] bArr = this.b;
        int i = this.c;
        byte b = bArr[i];
        this.c = i + 1;
        return b == 1;
    }

    public final byte[] C() {
        return Arrays.copyOfRange(this.b, 0, this.d);
    }

    public byte[] D() {
        return this.b;
    }

    public byte[] E() {
        int i = i();
        byte[] bArr = this.b;
        int i2 = this.c;
        byte[] copyOfRange = Arrays.copyOfRange(bArr, i2, i2 + i);
        this.c += i;
        return copyOfRange;
    }

    public byte[] F(int i) {
        int i2 = i();
        if (i2 < 0 || i2 > i) {
            throw new RuntimeException(a.aK(i, i2, "attempt read a buff of invalid size 0 <= ", " > "));
        }
        byte[] bArr = this.b;
        int i3 = this.c;
        byte[] copyOfRange = Arrays.copyOfRange(bArr, i3, i3 + i2);
        this.c += i2;
        return copyOfRange;
    }

    public String G() {
        return new String(F(4000));
    }

    public float a() {
        return Float.intBitsToFloat(i());
    }

    public float b() {
        return a();
    }

    public int c() {
        return i();
    }

    public int d() {
        return this.c;
    }

    public int e() {
        return this.d;
    }

    public int f() {
        int i = this.c;
        byte[] bArr = this.b;
        return ((bArr[i] & 255) << 24) + ((bArr[i + 1] & 255) << 16) + ((bArr[i + 2] & 255) << 8) + (bArr[i + 3] & 255);
    }

    public int g() {
        byte[] bArr = this.b;
        int i = this.c;
        int i2 = bArr[i] & 255;
        this.c = i + 1;
        return i2;
    }

    public int h() {
        return i();
    }

    public int i() {
        byte[] bArr = this.b;
        int i = this.c;
        int i2 = i + 1;
        this.c = i2;
        int i3 = bArr[i] & 255;
        int i4 = i + 2;
        this.c = i4;
        int i5 = bArr[i2] & 255;
        int i6 = i + 3;
        this.c = i6;
        int i7 = bArr[i4] & 255;
        this.c = i + 4;
        return (i3 << 24) + (i5 << 16) + (i7 << 8) + (bArr[i6] & 255);
    }

    public int j() {
        byte[] bArr = this.b;
        int i = this.c;
        int i2 = i + 1;
        this.c = i2;
        int i3 = bArr[i] & 255;
        this.c = i + 2;
        return (i3 << 8) + (bArr[i2] & 255);
    }

    public long k() {
        byte[] bArr = this.b;
        int i = this.c;
        int i2 = i + 1;
        this.c = i2;
        long j = bArr[i];
        int i3 = i + 2;
        this.c = i3;
        long j2 = bArr[i2];
        int i4 = i + 3;
        this.c = i4;
        long j3 = bArr[i3];
        int i5 = i + 4;
        this.c = i5;
        long j4 = bArr[i4];
        int i6 = i + 5;
        this.c = i6;
        long j5 = bArr[i5];
        int i7 = i + 6;
        this.c = i7;
        long j6 = bArr[i6];
        this.c = i + 7;
        long j7 = bArr[i7];
        this.c = i + 8;
        return ((j & 255) << 56) + ((j2 & 255) << 48) + ((j3 & 255) << 40) + ((j4 & 255) << 32) + ((j5 & 255) << 24) + ((j6 & 255) << 16) + ((j7 & 255) << 8) + (bArr[r3] & 255);
    }

    public long l() {
        return k();
    }

    public String m() {
        return new String(E());
    }

    public final void n(int i) {
        int i2 = this.d + i;
        int i3 = this.a;
        if (i2 >= i3) {
            int max = Math.max(i3 << 1, i2);
            this.a = max;
            this.b = Arrays.copyOf(this.b, max);
        }
    }

    public void o(int i) {
        this.c = i;
    }

    public final void p(Set set) {
        boolean[] zArr = this.e;
        Arrays.fill(zArr, false);
        Iterator it = set.iterator();
        while (it.hasNext()) {
            zArr[((Integer) it.next()).intValue()] = true;
        }
    }

    public final void q(int i) {
        if (!this.e[i]) {
            throw new RuntimeException(a.aJ(i, "Operation ", " is not supported for this version"));
        }
        u(i);
    }

    public final void r(byte[] bArr) {
        int length = bArr.length;
        n(length);
        System.arraycopy(bArr, 0, this.b, this.c, length);
        this.c += length;
        this.d += length;
    }

    public final void s(boolean z) {
        n(1);
        byte[] bArr = this.b;
        int i = this.c;
        this.c = i + 1;
        bArr[i] = z ? (byte) 1 : (byte) 0;
        this.d++;
    }

    public void t(byte[] bArr) {
        int length = bArr.length;
        n(length + 4);
        w(length);
        for (byte b : bArr) {
            byte[] bArr2 = this.b;
            int i = this.c;
            this.c = i + 1;
            bArr2[i] = b;
        }
        this.d += length;
    }

    public void u(int i) {
        n(1);
        byte[] bArr = this.b;
        int i2 = this.c;
        this.c = i2 + 1;
        bArr[i2] = (byte) i;
        this.d++;
    }

    public final void v(float f) {
        w(Float.floatToRawIntBits(f));
    }

    public void w(int i) {
        n(4);
        byte[] bArr = this.b;
        int i2 = this.c;
        int i3 = i2 + 1;
        this.c = i3;
        bArr[i2] = (byte) (i >> 24);
        int i4 = i2 + 2;
        this.c = i4;
        bArr[i3] = (byte) ((i >>> 16) & 255);
        int i5 = i2 + 3;
        this.c = i5;
        bArr[i4] = (byte) ((i >>> 8) & 255);
        this.c = i2 + 4;
        bArr[i5] = (byte) (i & 255);
        this.d += 4;
    }

    public final void x(long j) {
        n(8);
        byte[] bArr = this.b;
        int i = this.c;
        int i2 = i + 1;
        this.c = i2;
        bArr[i] = (byte) (j >>> 56);
        int i3 = i + 2;
        this.c = i3;
        bArr[i2] = (byte) ((j >>> 48) & 255);
        int i4 = i + 3;
        this.c = i4;
        bArr[i3] = (byte) ((j >>> 40) & 255);
        int i5 = i + 4;
        this.c = i5;
        bArr[i4] = (byte) ((j >>> 32) & 255);
        int i6 = i + 5;
        this.c = i6;
        bArr[i5] = (byte) ((j >>> 24) & 255);
        int i7 = i + 6;
        this.c = i7;
        bArr[i6] = (byte) ((j >>> 16) & 255);
        int i8 = i + 7;
        this.c = i8;
        bArr[i7] = (byte) ((j >>> 8) & 255);
        this.c = i + 8;
        bArr[i8] = (byte) (j & 255);
        this.d += 8;
    }

    public final void y(int i) {
        n(2);
        byte[] bArr = this.b;
        int i2 = this.c;
        int i3 = i2 + 1;
        this.c = i3;
        bArr[i2] = (byte) ((i >>> 8) & 255);
        this.c = i2 + 2;
        bArr[i3] = (byte) (i & 255);
        this.d += 2;
    }

    public final void z(String str) {
        t(str.getBytes());
    }
}
