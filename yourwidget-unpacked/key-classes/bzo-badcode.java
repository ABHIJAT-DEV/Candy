package defpackage;

import java.util.HashMap;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes2.dex */
public class bzo {
    private Map a;
    private boolean b = false;
    private final brj c;
    private final boolean d;

    public bzo(Map map, brj brjVar, boolean z) {
        this.a = map;
        this.c = brjVar;
        this.d = z;
    }

    private final int i(int i) {
        brj brjVar = this.c;
        if (brjVar == null) {
            throw new IllegalStateException("Cannot allocate ID without a document");
        }
        int i2 = brjVar.e + 1;
        brjVar.e = i2;
        g(i, i2);
        return i2;
    }

    public float a(float f) {
        int floatToRawIntBits;
        int c;
        return (!Float.isNaN(f) || (c = c((floatToRawIntBits = Float.floatToRawIntBits(f) & 4194303))) == floatToRawIntBits) ? f : Float.intBitsToFloat(c | (-8388608));
    }

    public int b(int i) {
        if (i == -1) {
            return -1;
        }
        Integer num = (Integer) this.a.get(Integer.valueOf(i));
        return num == null ? (i < 16384 || i > 20479) ? this.d ? (i < 0 || i > 41) ? i(i) : i : i : i(i) : num.intValue();
    }

    public int c(int i) {
        Integer num = (Integer) this.a.get(Integer.valueOf(i));
        return num != null ? num.intValue() : i;
    }

    public long d(long j) {
        int c;
        long j2 = (-4294967296L) + j;
        int i = (int) j2;
        return (((long) i) != j2 || (c = c(i)) == i) ? j : c + 4294967296L;
    }

    public bsf e(bsf bsfVar) {
        return new bzh(bsfVar, this);
    }

    public final bzo f() {
        this.b = true;
        bzo bzoVar = new bzo(this.a, this.c, this.d);
        bzoVar.b = true;
        return bzoVar;
    }

    public final void g(int i, int i2) {
        if (this.b) {
            this.a = new HashMap(this.a);
            this.b = false;
        }
        this.a.put(Integer.valueOf(i), Integer.valueOf(i2));
    }

    public final bzo h() {
        if (this.d) {
            return this;
        }
        this.b = true;
        bzo bzoVar = new bzo(this.a, this.c, true);
        bzoVar.b = true;
        return bzoVar;
    }
}
