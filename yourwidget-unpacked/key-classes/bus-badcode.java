package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class bus extends brl implements bss, bse {
    public final int a;
    public final int[] b;
    private final int c;

    public bus(int i, int i2, int[] iArr) {
        dkd dkdVar = bzv.a;
        this.a = i;
        this.c = i2;
        this.b = iArr;
    }

    public static void d(bsf bsfVar, int i, int i2, int[] iArr) {
        bsfVar.q(144);
        bsfVar.w(i);
        bsfVar.w(i2);
        bsfVar.w(iArr.length);
        for (int i3 : iArr) {
            bsfVar.w(i3);
        }
    }

    @Override // defpackage.brl
    public final void a(bsf bsfVar) {
        d(bsfVar, this.a, this.c, this.b);
    }

    @Override // defpackage.bse
    public final int b() {
        return this.a;
    }

    public final String toString() {
        return "";
    }
}
