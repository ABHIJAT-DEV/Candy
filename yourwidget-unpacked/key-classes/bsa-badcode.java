package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import java.util.Stack;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class bsa {
    public final bsf a;
    public int b;
    public int c;
    public int d;
    protected boolean e;
    public dkd f;
    private int g;

    public bsa() {
        this.a = new bsf();
        this.b = 0;
        this.g = -1;
        this.c = 8;
        new Stack();
        this.d = 0;
        this.e = false;
        this.f = new dkd(null);
        this.f = brx.b(this.c, this.d);
    }

    public static void f(InputStream inputStream, bsa bsaVar) {
        try {
            byte[] bArr = new byte[32768];
            int i = 0;
            while (true) {
                int length = bArr.length;
                int read = inputStream.read(bArr, i, length - i);
                if (read == -1) {
                    break;
                }
                i += read;
                if (i == length) {
                    bArr = Arrays.copyOf(bArr, length << 1);
                }
            }
            inputStream.close();
            byte[] copyOf = Arrays.copyOf(bArr, i);
            int length2 = copyOf.length;
            bsf bsfVar = bsaVar.a;
            bsfVar.c = 0;
            bsfVar.d = 0;
            if (length2 >= bsfVar.a) {
                bsfVar.n(length2);
            }
            bsaVar.b = 0;
            bsaVar.g = -1;
            System.arraycopy(copyOf, 0, bsfVar.b, 0, length2);
            bsfVar.d = length2;
            bsfVar.c = 0;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public final void a(int i, short s, short s2, float f) {
        new bsq(i, 3, (int) s, (int) s2, f).a(this.a);
    }

    public final void b() {
        this.a.q(214);
    }

    public final void c(short[] sArr, Object[] objArr) {
        buo.g(this.a, this.c, sArr, objArr);
    }

    public final void d(int i, String str) {
        bvy.d(this.a, i, str);
    }

    public final void e(ArrayList arrayList, bzo bzoVar) {
        int i;
        bsf bsfVar = this.a;
        bsfVar.c = 0;
        if (bsfVar.A() && (bsfVar.b[0] & 255) == 0) {
            int e = buo.e(bsfVar);
            this.c = e;
            if (e >= 7) {
                try {
                    buo f = buo.f(bsfVar);
                    i = f.g;
                    Object j = f.j();
                    if (j != null) {
                        Integer num = 0;
                        if (!num.equals(j)) {
                            byte[] i2 = buo.i(bsfVar.b, bsfVar.d);
                            bsfVar.b = i2;
                            int length = i2.length;
                            bsfVar.a = length;
                            bsfVar.d = length;
                            bsfVar.c = 0;
                        }
                    }
                } catch (IOException e2) {
                    throw new RuntimeException(e2);
                }
            } else {
                i = 0;
            }
            this.a.c = 0;
            int i3 = this.c;
            if (i3 == -1) {
                return;
            }
            if (!this.e) {
                h(i3, i, null);
            }
        }
        if (this.f != null) {
            bsf e3 = bzoVar.e(this.a);
            while (e3.A()) {
                int g = e3.g();
                bri briVar = (bri) this.f.d(g);
                if (briVar == null) {
                    throw new RuntimeException(a.aN(g, "Unknown operation encountered "));
                }
                briVar.a(e3, arrayList);
            }
        }
    }

    public final void g(int i, String str, int i2) {
        bvd.d(this.a, i, i2, str);
    }

    public final void h(int i, int i2, Set set) {
        this.c = i;
        this.d = i2;
        if (set == null) {
            dkd b = brx.b(i, i2);
            if (b != null) {
                this.f = b;
                set = b.e();
            }
            if (set != null) {
                this.a.p(set);
                return;
            }
            return;
        }
        dkd a = brx.a(i);
        dkd dkdVar = new dkd(null);
        if (a != null) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                Integer num = (Integer) it.next();
                if (num != null) {
                    int intValue = num.intValue();
                    bri briVar = (bri) a.d(intValue);
                    if (briVar != null) {
                        dkdVar.f(intValue, briVar);
                    }
                }
            }
        }
        this.f = dkdVar;
        this.e = true;
        this.a.p(set);
    }

    public final int i() {
        int i = this.g - 1;
        this.g = i;
        return i;
    }

    public bsa(int i) {
        this.a = new bsf();
        this.b = 0;
        this.g = -1;
        this.c = 8;
        new Stack();
        this.d = 0;
        this.e = false;
        this.f = new dkd(null);
        this.c = i;
        this.f = brx.b(i, this.d);
    }
}
