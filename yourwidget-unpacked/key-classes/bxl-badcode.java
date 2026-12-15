package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class bxl extends bwv {
    private boolean A;
    private boolean B;
    private final int C;
    private final int D;
    private final int E;
    private final float F;
    private final float G;
    private final float H;
    private int I;
    private float J;
    private int K;
    private int L;
    private int M;
    private int N;
    private int O;
    private int P;
    private int Q;
    private int R;
    private final int S;
    private final int[] u;
    private final float[] v;
    private float w;
    private float x;
    private float y;
    private boolean z;

    public bxl(int i, int i2, int i3, int i4, int i5, float f, float f2, float f3, int i6, float f4, int i7, int i8, int i9, int i10, float f5, float f6, float f7, int i11, int i12, int i13, boolean z, boolean z2, int[] iArr, float[] fArr, boolean z3, int i14, int i15) {
        super(i, i2, 0.0f, 0.0f);
        this.w = 0.0f;
        this.x = 0.0f;
        this.y = 1.0f;
        this.z = false;
        this.A = false;
        this.B = false;
        this.I = 0;
        this.J = 400.0f;
        this.K = -1;
        this.L = 1;
        this.M = 1;
        this.N = Integer.MAX_VALUE;
        this.O = 0;
        this.P = 0;
        this.Q = 0;
        this.R = -1;
        this.C = i3;
        this.D = i4;
        this.E = i5;
        this.F = f;
        this.G = f2;
        this.H = f3;
        this.I = i6;
        this.J = f4;
        this.K = i7;
        this.L = i8;
        this.M = i9;
        this.N = i10;
        this.w = f5;
        this.x = f6;
        this.y = f7;
        this.O = i11;
        this.P = i12;
        this.Q = i13;
        this.A = z;
        this.B = z2;
        this.z = z3;
        this.u = iArr;
        this.v = fArr;
        this.S = i14;
        this.R = i15;
    }

    public static void h(bsf bsfVar, int i, int i2, int i3, int i4, int i5, float f, float f2, float f3, int i6, float f4, int i7, int i8, int i9, int i10, float f5, float f6, float f7, int i11, int i12, int i13, boolean z, boolean z2, int[] iArr, float[] fArr, boolean z3, int i14, int i15) {
        bsfVar.q(239);
        bsfVar.w(i3);
        nar narVar = bxv.y;
        int h = narVar.h((byte) 1, i) + narVar.h((byte) 2, i2) + narVar.h((byte) 3, i4) + narVar.h((byte) 4, i5) + narVar.g((byte) 5, f) + narVar.g((byte) 25, f2) + narVar.g((byte) 26, f3) + narVar.h((byte) 6, i6) + narVar.g((byte) 7, f4) + narVar.h((byte) 8, i7) + narVar.h((byte) 9, i8) + narVar.h((byte) 10, i9) + narVar.h((byte) 11, i10) + narVar.g((byte) 12, f5) + narVar.g((byte) 13, f6) + narVar.g((byte) 14, f7) + narVar.h((byte) 15, i11) + narVar.h((byte) 16, i12) + narVar.h((byte) 17, i13) + narVar.i((byte) 18, z) + narVar.i((byte) 19, z2);
        boolean z4 = iArr != null && iArr.length > 0;
        if (iArr != null) {
            if (iArr.length != fArr.length) {
                throw new IllegalStateException("fontAxis and fontAxisValues must be the same length");
            }
        }
        if (z4) {
            h += 2;
        }
        bsfVar.y(h + narVar.i((byte) 22, z3) + narVar.h((byte) 23, i14) + narVar.h((byte) 24, i15));
        narVar.l(bsfVar, (byte) 1, i);
        narVar.l(bsfVar, (byte) 2, i2);
        narVar.l(bsfVar, (byte) 3, i4);
        narVar.l(bsfVar, (byte) 4, i5);
        narVar.k(bsfVar, (byte) 5, f);
        narVar.k(bsfVar, (byte) 25, f2);
        narVar.k(bsfVar, (byte) 26, f3);
        narVar.l(bsfVar, (byte) 6, i6);
        narVar.k(bsfVar, (byte) 7, f4);
        narVar.l(bsfVar, (byte) 8, i7);
        narVar.l(bsfVar, (byte) 9, i8);
        narVar.l(bsfVar, (byte) 10, i9);
        narVar.l(bsfVar, (byte) 11, i10);
        narVar.k(bsfVar, (byte) 12, f5);
        narVar.k(bsfVar, (byte) 13, f6);
        narVar.k(bsfVar, (byte) 14, f7);
        narVar.l(bsfVar, (byte) 15, i11);
        narVar.l(bsfVar, (byte) 16, i12);
        narVar.l(bsfVar, (byte) 17, i13);
        narVar.m(bsfVar, (byte) 18, z);
        narVar.m(bsfVar, (byte) 19, z2);
        if (z4) {
            cad cadVar = ((cad[]) narVar.a)[20];
            byte b = cadVar.b;
            if (b != 6) {
                throw new IllegalArgumentException(a.aN(b, "Unknown parameter type "));
            }
            bsfVar.u(cadVar.a);
            bsfVar.y(iArr.length);
            for (int i16 : iArr) {
                bsfVar.w(i16);
            }
            cad cadVar2 = ((cad[]) narVar.a)[21];
            byte b2 = cadVar2.b;
            if (b2 != 7) {
                throw new IllegalArgumentException(a.aN(b2, "Unknown parameter type "));
            }
            bsfVar.u(cadVar2.a);
            bsfVar.y(fArr.length);
            for (float f8 : fArr) {
                bsfVar.v(f8);
            }
        }
        narVar.m(bsfVar, (byte) 22, z3);
        narVar.l(bsfVar, (byte) 23, i14);
        narVar.l(bsfVar, (byte) 24, i15);
    }

    @Override // defpackage.bwp, defpackage.brl
    public final void a(bsf bsfVar) {
        h(bsfVar, this.a, this.e, this.C, this.D, this.E, this.F, this.G, this.H, this.I, this.J, this.K, this.L, this.M, this.N, this.w, this.x, this.y, this.O, this.P, this.Q, this.A, this.B, this.u, this.v, this.z, this.S, this.R);
    }

    @Override // defpackage.bwv, defpackage.bwp
    public final String toString() {
        return "CORE_TEXT [" + this.a + ':' + this.e + "] (0.0, 0.0 - " + this.b + " x " + this.c + ") " + pn.j(this.f);
    }
}
