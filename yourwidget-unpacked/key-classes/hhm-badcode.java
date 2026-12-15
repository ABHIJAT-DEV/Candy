package defpackage;

import com.google.android.apps.yourwidget.R;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class hhm {
    public static final vd a = new vd(vo.a(null, 0.0f, 3), vo.c(null, 3), (xi) null, 12);
    private static final hhl b = new hhl();

    /* JADX WARN: Removed duplicated region for block: B:13:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:70:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(nyi nyiVar, cnv cnvVar, drs drsVar, drs drsVar2, boolean z, final pkd pkdVar, cbl cblVar, int i, int i2) {
        int i3;
        cnv cnvVar2;
        int i4;
        drs drsVar3;
        int i5;
        drs drsVar4;
        int i6;
        cnv cnvVar3;
        drs drsVar5;
        drs drsVar6;
        cei H;
        boolean z2 = z;
        nyiVar.getClass();
        int i7 = i & 6;
        cbl b2 = cblVar.b(-1876135706);
        if (i7 == 0) {
            i3 = (true != b2.C(nyiVar) ? 2 : 4) | i;
        } else {
            i3 = i;
        }
        int i8 = i2 & 2;
        if (i8 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            cnvVar2 = cnvVar;
            i3 |= true != b2.A(cnvVar2) ? 16 : 32;
            i4 = i2 & 4;
            if (i4 == 0) {
                i3 |= 384;
            } else if ((i & 384) == 0) {
                drsVar3 = drsVar;
                i3 |= true != b2.A(drsVar3) ? 128 : 256;
                i5 = i2 & 8;
                if (i5 != 0) {
                    i3 |= 3072;
                } else if ((i & 3072) == 0) {
                    drsVar4 = drsVar2;
                    i3 |= true != b2.A(drsVar4) ? 1024 : 2048;
                    i6 = i2 & 16;
                    boolean z3 = i6 != 0;
                    if (i6 == 0) {
                        i3 |= 24576;
                    } else if ((i & 24576) == 0) {
                        i3 |= true != b2.B(z2) ? 8192 : 16384;
                    }
                    if ((196608 & i) == 0) {
                        i3 |= true != b2.C(pkdVar) ? 65536 : 131072;
                    }
                    if (b2.G((74899 & i3) == 74898, i3 & 1)) {
                        b2.r();
                        cnvVar3 = cnvVar2;
                        drsVar5 = drsVar3;
                        drsVar6 = drsVar4;
                    } else {
                        cnv cnvVar4 = i8 != 0 ? cnv.e : cnvVar2;
                        drs drsVar7 = i4 != 0 ? null : drsVar3;
                        drsVar6 = i5 == 0 ? drsVar4 : null;
                        z2 = z3 & z2;
                        boolean z4 = (i3 & 896) == 256;
                        boolean z5 = (i3 & 7168) == 2048;
                        cck cckVar = (cck) b2;
                        Object P = cckVar.P();
                        if ((z4 | z5) || P == cbk.a) {
                            P = (drsVar7 == null || drsVar6 == null) ? aoj.m(cnv.e) : aoj.g(cnv.e, drsVar7.a, drsVar6.a);
                            cckVar.Z(P);
                        }
                        final cnv cnvVar5 = (cnv) P;
                        boolean A = b2.A(nyiVar) | ((57344 & i3) == 16384);
                        Object P2 = cckVar.P();
                        if (A || P2 == cbk.a) {
                            P2 = new pgh(nyiVar, Boolean.valueOf(z2));
                            cckVar.Z(P2);
                        }
                        pgh pghVar = (pgh) P2;
                        Object P3 = cckVar.P();
                        if (P3 == cbk.a) {
                            P3 = new hgs(5);
                            cckVar.Z(P3);
                        }
                        cnv cnvVar6 = cnvVar4;
                        ely.aY(pghVar, cnvVar6, (pkd) P3, null, "widget_preview", null, ely.J(-251934445, new pkj() { // from class: hhk
                            @Override // defpackage.pkj
                            public final Object a(Object obj, Object obj2, Object obj3, Object obj4) {
                                pgh pghVar2 = (pgh) obj2;
                                cbl cblVar2 = (cbl) obj3;
                                ((Integer) obj4).intValue();
                                vd vdVar = hhm.a;
                                ((uj) obj).getClass();
                                pghVar2.getClass();
                                nyi nyiVar2 = (nyi) pghVar2.a;
                                boolean booleanValue = ((Boolean) pghVar2.b).booleanValue();
                                cnv cnvVar7 = cnv.this;
                                if (booleanValue) {
                                    cblVar2.t(-2071095849);
                                    hhm.b(cnvVar7, cblVar2, 0);
                                    cblVar2.n();
                                } else if (nyiVar2.s()) {
                                    cblVar2.t(-2070372495);
                                    hhm.c(cnvVar7, cblVar2, 0);
                                    cblVar2.n();
                                } else {
                                    pkd pkdVar2 = pkdVar;
                                    cblVar2.t(-2070991844);
                                    boolean C = cblVar2.C(nyiVar2) | cblVar2.A(pkdVar2);
                                    Object f = cblVar2.f();
                                    if (C || f == cbk.a) {
                                        f = new gow(nyiVar2, pkdVar2, 14);
                                        cblVar2.v(f);
                                    }
                                    dss.b((pkd) f, cnvVar7, null, cblVar2, 0);
                                    cblVar2.n();
                                }
                                return pgt.a;
                            }
                        }, b2), b2, (i3 & 112) | 1597824, 40);
                        drsVar5 = drsVar7;
                        cnvVar3 = cnvVar6;
                    }
                    boolean z6 = z2;
                    H = b2.H();
                    if (H == null) {
                        H.c = new bnv(nyiVar, cnvVar3, drsVar5, drsVar6, z6, pkdVar, i, i2, 2);
                        return;
                    }
                    return;
                }
                drsVar4 = drsVar2;
                i6 = i2 & 16;
                if (i6 != 0) {
                }
                if (i6 == 0) {
                }
                if ((196608 & i) == 0) {
                }
                if (b2.G((74899 & i3) == 74898, i3 & 1)) {
                }
                boolean z62 = z2;
                H = b2.H();
                if (H == null) {
                }
            }
            drsVar3 = drsVar;
            i5 = i2 & 8;
            if (i5 != 0) {
            }
            drsVar4 = drsVar2;
            i6 = i2 & 16;
            if (i6 != 0) {
            }
            if (i6 == 0) {
            }
            if ((196608 & i) == 0) {
            }
            if (b2.G((74899 & i3) == 74898, i3 & 1)) {
            }
            boolean z622 = z2;
            H = b2.H();
            if (H == null) {
            }
        }
        cnvVar2 = cnvVar;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        drsVar3 = drsVar;
        i5 = i2 & 8;
        if (i5 != 0) {
        }
        drsVar4 = drsVar2;
        i6 = i2 & 16;
        if (i6 != 0) {
        }
        if (i6 == 0) {
        }
        if ((196608 & i) == 0) {
        }
        if (b2.G((74899 & i3) == 74898, i3 & 1)) {
        }
        boolean z6222 = z2;
        H = b2.H();
        if (H == null) {
        }
    }

    public static final void b(cnv cnvVar, cbl cblVar, int i) {
        int i2;
        int i3 = i & 6;
        cbl b2 = cblVar.b(-1964723926);
        if (i3 == 0) {
            i2 = (true != b2.A(cnvVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if (b2.G((i2 & 3) != 2, i2 & 1)) {
            alq.c(cnvVar, b2, i2 & 14);
        } else {
            b2.r();
        }
        cei H = b2.H();
        if (H != null) {
            H.c = new bky(cnvVar, i, 17);
        }
    }

    public static final void c(cnv cnvVar, cbl cblVar, int i) {
        int i2;
        cbl cblVar2;
        int i3 = i & 6;
        cbl b2 = cblVar.b(-77410773);
        if (i3 == 0) {
            i2 = (true != b2.A(cnvVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if (b2.G((i2 & 3) != 2, i2 & 1)) {
            long j = pz.e(b2).r;
            awa awaVar = hhq.a;
            cnv p = zj.p(cnvVar, j, hhq.b);
            float f = b.a;
            cnv p2 = akt.p(p, 16.0f);
            czh b3 = alq.b(cng.e, false);
            cck cckVar = (cck) b2;
            int f2 = a.f(cckVar.z);
            cjx ad = cckVar.ad();
            cnv l = pr.l(b2, p2);
            pjs pjsVar = dbp.a;
            b2.u();
            if (cckVar.y) {
                b2.i(pjsVar);
            } else {
                b2.w();
            }
            cft.b(b2, b3, dbp.e);
            cft.b(b2, ad, dbp.d);
            cft.b(b2, Integer.valueOf(f2), dbp.f);
            cft.a(b2, dbp.g);
            cft.b(b2, l, dbp.c);
            cblVar2 = b2;
            bnt.c(dgg.d(R.string.preview_unavailable, b2), null, pz.e(b2).s, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, pz.h(b2).j, cblVar2, 0, 0, 131066);
            cckVar.U(true);
        } else {
            cblVar2 = b2;
            cblVar2.r();
        }
        cei H = cblVar2.H();
        if (H != null) {
            H.c = new bky(cnvVar, i, 16);
        }
    }
}
