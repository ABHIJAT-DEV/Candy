package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class nlv extends nzh implements oai {
    public static final nlv a;
    public int b;
    public int c;
    public nlu d;

    static {
        nlv nlvVar = new nlv();
        a = nlvVar;
        nzh.H(nlv.class, nlvVar);
    }

    private nlv() {
    }

    @Override // defpackage.nzh
    protected final Object a(int i, Object obj) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new oar(a, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဉ\u0001", new Object[]{"b", "c", "d"});
        }
        if (i2 == 3) {
            return new nlv();
        }
        if (i2 == 4) {
            return new nzb(a);
        }
        if (i2 == 5) {
            return a;
        }
        if (i2 != 6) {
            return null;
        }
        return nzh.D(nlv.class);
    }
}
