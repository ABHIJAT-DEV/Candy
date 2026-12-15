package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class bxx extends byd {
    final float a;
    final float b;
    final float c;
    final float d;
    boolean e;
    final int f;
    final int g;

    public bxx(int i, int i2, float f, float f2, float f3, float f4, int i3) {
        this.e = false;
        if (i == 2) {
            this.e = true;
        }
        this.f = i2;
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.g = i3;
    }

    public static void d(bsf bsfVar, int i, int i2, float f, float f2, float f3, float f4, int i3) {
        bsfVar.q(55);
        bsfVar.w(i);
        bsfVar.w(i2);
        bsfVar.w(0);
        bsfVar.w(0);
        bsfVar.v(f);
        bsfVar.v(f2);
        bsfVar.v(f3);
        bsfVar.v(f4);
        bsfVar.w(i3);
    }

    @Override // defpackage.brl
    public final void a(bsf bsfVar) {
        if (this.e) {
            d(bsfVar, 2, this.f, this.a, this.b, this.c, this.d, this.g);
        } else {
            d(bsfVar, 0, 0, this.a, this.b, this.c, this.d, this.g);
        }
    }

    public final String toString() {
        return "BackgroundModifierOperation(0.0 x 0.0)";
    }
}
