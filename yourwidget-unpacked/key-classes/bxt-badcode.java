package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class bxt extends bwv {
    private int A;
    private int B;
    private int C;
    private final int u;
    private final int v;
    private final float w;
    private int x;
    private float y;
    private int z;

    public bxt(int i, int i2, int i3, int i4, float f, int i5, float f2, int i6, int i7, int i8, int i9) {
        super(i, i2, 0.0f, 0.0f);
        this.x = 0;
        this.y = 400.0f;
        this.z = -1;
        this.A = -1;
        this.B = 1;
        this.C = Integer.MAX_VALUE;
        this.u = i3;
        this.v = i4;
        this.w = f;
        this.x = i5;
        this.y = f2;
        this.z = i6;
        this.A = i7;
        this.B = i8;
        this.C = i9;
    }

    public static void h(bsf bsfVar, int i, int i2, int i3, int i4, float f, int i5, float f2, int i6, int i7, int i8, int i9) {
        bsfVar.q(208);
        bsfVar.w(i);
        bsfVar.w(i2);
        bsfVar.w(i3);
        bsfVar.w(i4);
        bsfVar.v(f);
        bsfVar.w(i5);
        bsfVar.v(f2);
        bsfVar.w(i6);
        bsfVar.w(i7);
        bsfVar.w(i8);
        bsfVar.w(i9);
    }

    @Override // defpackage.bwp, defpackage.brl
    public final void a(bsf bsfVar) {
        h(bsfVar, this.a, this.e, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C);
    }

    @Override // defpackage.bwv, defpackage.bwp
    public final String toString() {
        return "TEXT_LAYOUT [" + this.a + ':' + this.e + "] (0.0, 0.0 - " + this.b + " x " + this.c + ") " + pn.j(this.f);
    }
}
