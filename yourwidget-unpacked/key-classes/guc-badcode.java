package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final /* synthetic */ class guc implements pkh {
    private final /* synthetic */ int $cid;
    public final /* synthetic */ Object a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ guc(cdi cdiVar, cfp cfpVar, cfp cfpVar2, cfp cfpVar3, pki pkiVar, pi piVar, int i) {
        this.$cid = i;
        this.f = cdiVar;
        this.a = cfpVar;
        this.b = cfpVar2;
        this.c = cfpVar3;
        this.e = pkiVar;
        this.d = piVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, pki] */
    /* JADX WARN: Type inference failed for: r13v2, types: [cfp, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v1, types: [java.lang.Object, uw] */
    /* JADX WARN: Type inference failed for: r2v17, types: [gzx, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v39, types: [java.lang.Object, pjs] */
    /* JADX WARN: Type inference failed for: r3v41, types: [anv, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v18, types: [alu, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v6, types: [cfp, java.lang.Object] */
    @Override // defpackage.pkh
    public final Object a(Object obj, Object obj2) {
        boolean z;
        int i = this.$cid;
        int i2 = 7;
        int i3 = 4;
        byte[] bArr = null;
        if (i == 0) {
            cbl cblVar = (cbl) obj;
            int intValue = ((Integer) obj2).intValue();
            if (cblVar.G((intValue & 3) != 2, intValue & 1)) {
                ?? r7 = this.a;
                cnv cnvVar = cnv.e;
                cnv b = djq.b(cnvVar, true, new gtm((List) r7.a(), 9));
                czh b2 = alq.b(cng.a, false);
                int f = a.f(cblVar.a());
                cjx L = cblVar.L();
                cnv l = pr.l(cblVar, b);
                pjs pjsVar = dbp.a;
                cblVar.K();
                cblVar.u();
                if (cblVar.E()) {
                    cblVar.i(pjsVar);
                } else {
                    cblVar.w();
                }
                ?? r14 = this.d;
                Object obj3 = this.c;
                Object obj4 = this.b;
                cft.b(cblVar, b2, dbp.e);
                cft.b(cblVar, L, dbp.d);
                cft.b(cblVar, Integer.valueOf(f), dbp.f);
                cft.a(cblVar, dbp.g);
                cft.b(cblVar, l, dbp.c);
                gru gruVar = (gru) obj4;
                boolean b3 = gruVar.b(((gsn) obj3).p);
                cblVar.t(1802687585);
                if (r14 != 0) {
                    Object obj5 = this.f;
                    if (obj5 == null) {
                        cnvVar = hob.cB(cnvVar, r14);
                    } else {
                        fri k = xc.k("widget_preview_persistent_layer", cblVar);
                        vs a = vo.a(ely.aM(150, 350, null, 4), 0.0f, 2);
                        vt c = vo.c(null, 3);
                        Object f2 = cblVar.f();
                        if (f2 == cbk.a) {
                            f2 = new gvy(1);
                            cblVar.v(f2);
                        }
                        cnv bk = ely.bk((xc) obj5, cnvVar, k, r14, a, c, (va) f2, wz.a, 0.5f);
                        if (!k.l()) {
                            cnvVar = hob.cB(cnvVar, r14);
                        }
                        cnvVar = bk.a(cnvVar);
                    }
                }
                cblVar.n();
                cnv e = dge.e(cnvVar, "PromptWidgetPreview");
                Object f3 = cblVar.f();
                Object obj6 = cbk.a;
                if (f3 == obj6) {
                    z = true;
                    f3 = new guf(1 == true ? 1 : 0);
                    cblVar.v(f3);
                } else {
                    z = true;
                }
                int i4 = gruVar.d;
                int i5 = gruVar.c;
                cnv b4 = djq.b(e, z, (pkd) f3);
                drs drsVar = new drs(i5);
                drs drsVar2 = new drs(i4);
                boolean A = cblVar.A(r7);
                Object f4 = cblVar.f();
                if (A || f4 == obj6) {
                    f4 = new gtm(r7, 7);
                    cblVar.v(f4);
                }
                hhm.a((nyi) this.e, b4, drsVar, drsVar2, b3, (pkd) f4, cblVar, 0, 0);
                cblVar.m();
            } else {
                cblVar.r();
            }
            return pgt.a;
        }
        int i6 = 6;
        int i7 = 10;
        if (i != 1) {
            if (i != 2) {
                cbl cblVar2 = (cbl) obj;
                int intValue2 = ((Integer) obj2).intValue();
                if (cblVar2.G((intValue2 & 3) != 2, intValue2 & 1)) {
                    Object obj7 = this.c;
                    pjs b5 = irz.b(new itu[]{isk.d(ofi.CATEGORY_FREE_FORM, (isj) cblVar2.e(irz.c))}, this.e, cblVar2, 0);
                    boolean C = cblVar2.C(obj7) | cblVar2.A(b5);
                    Object f5 = cblVar2.f();
                    if (C || f5 == cbk.a) {
                        f5 = new gxw(obj7, b5, i7);
                        cblVar2.v(f5);
                    }
                    Object obj8 = this.b;
                    pjs pjsVar2 = (pjs) f5;
                    cnv r = akt.r(this.d.a(cnv.e, cng.h), 0.0f, 0.0f, 0.0f, this.f.a() + 7.0f + 0.0f);
                    boolean A2 = cblVar2.A(obj8);
                    Object f6 = cblVar2.f();
                    if (A2 || f6 == cbk.a) {
                        f6 = new gow(obj8, this.a, i6, bArr);
                        cblVar2.v(f6);
                    }
                    hob.bc(pjsVar2, cxk.k(r, (pkd) f6), cblVar2, 0);
                } else {
                    cblVar2.r();
                }
                return pgt.a;
            }
            cbl cblVar3 = (cbl) obj;
            int intValue3 = ((Integer) obj2).intValue();
            if (cblVar3.G((intValue3 & 3) != 2, intValue3 & 1)) {
                Object obj9 = this.d;
                gye gyeVar = (gye) obj9;
                gzt a2 = gyeVar.a();
                boolean C2 = cblVar3.C(obj9);
                Object f7 = cblVar3.f();
                if (C2 || f7 == cbk.a) {
                    f7 = new gwd(obj9, i3);
                    cblVar3.v(f7);
                }
                pkd pkdVar = (pkd) f7;
                boolean C3 = cblVar3.C(obj9);
                Object f8 = cblVar3.f();
                if (C3 || f8 == cbk.a) {
                    f8 = new gvb(obj9, i2);
                    cblVar3.v(f8);
                }
                Object obj10 = this.c;
                pjs pjsVar3 = (pjs) f8;
                boolean A3 = cblVar3.A(obj10);
                Object f9 = cblVar3.f();
                if (A3 || f9 == cbk.a) {
                    f9 = new gvb(obj10, 8);
                    cblVar3.v(f9);
                }
                Object obj11 = this.e;
                pjs pjsVar4 = (pjs) f9;
                boolean A4 = cblVar3.A(obj11);
                Object f10 = cblVar3.f();
                if (A4 || f10 == cbk.a) {
                    f10 = new gwd(obj11, 5);
                    cblVar3.v(f10);
                }
                hob.bK(a2, gyeVar.e, gyeVar.c, pkdVar, pjsVar3, (gzs) this.f, pjsVar4, (pkd) f10, null, (hin) this.b, this.a, cblVar3, 0, 0);
            } else {
                cblVar3.r();
            }
            return pgt.a;
        }
        cbl cblVar4 = (cbl) obj;
        int intValue4 = ((Integer) obj2).intValue();
        int i8 = intValue4 & 3;
        int i9 = intValue4 & 1;
        anv anvVar = bny.a;
        if (cblVar4.G(i8 != 2, i9)) {
            cns cnsVar = cnv.e;
            Object f11 = cblVar4.f();
            Object obj12 = cbk.a;
            if (f11 == obj12) {
                bgl bglVar = new bgl(this.f, 15);
                cblVar4.v(bglVar);
                f11 = bglVar;
            }
            cnv as = a.as(cnsVar, (pkd) f11);
            cni cniVar = cng.a;
            czh b6 = alq.b(cniVar, false);
            int f12 = a.f(cblVar4.a());
            cjx L2 = cblVar4.L();
            cnv l2 = pr.l(cblVar4, as);
            pjs pjsVar5 = dbp.a;
            cblVar4.K();
            cblVar4.u();
            if (cblVar4.E()) {
                cblVar4.i(pjsVar5);
            } else {
                cblVar4.w();
            }
            ?? r13 = this.c;
            Object obj13 = this.b;
            Object obj14 = this.a;
            pkh pkhVar = dbp.e;
            cft.b(cblVar4, b6, pkhVar);
            pkh pkhVar2 = dbp.d;
            cft.b(cblVar4, L2, pkhVar2);
            Integer valueOf = Integer.valueOf(f12);
            pkh pkhVar3 = dbp.f;
            cft.b(cblVar4, valueOf, pkhVar3);
            pkd pkdVar2 = dbp.g;
            cft.a(cblVar4, pkdVar2);
            pkh pkhVar4 = dbp.c;
            cft.b(cblVar4, l2, pkhVar4);
            cblVar4.s(-1350495383, Integer.valueOf(((Number) r13.a()).intValue()));
            boolean A5 = cblVar4.A(obj14) | cblVar4.A(obj13);
            Object f13 = cblVar4.f();
            if (A5 || f13 == obj12) {
                f13 = new mg(obj14, obj13, i7);
                cblVar4.v(f13);
            }
            cnv c2 = crm.c(cnsVar, (pkd) f13);
            czh b7 = alq.b(cniVar, false);
            int f14 = a.f(cblVar4.a());
            cjx L3 = cblVar4.L();
            cnv l3 = pr.l(cblVar4, c2);
            cblVar4.K();
            cblVar4.u();
            if (cblVar4.E()) {
                cblVar4.i(pjsVar5);
            } else {
                cblVar4.w();
            }
            Object obj15 = this.d;
            ?? r0 = this.e;
            cft.b(cblVar4, b7, pkhVar);
            cft.b(cblVar4, L3, pkhVar2);
            cft.b(cblVar4, Integer.valueOf(f14), pkhVar3);
            cft.a(cblVar4, pkdVar2);
            cft.b(cblVar4, l3, pkhVar4);
            r0.a(obj15, cblVar4, 6);
            cblVar4.m();
            cblVar4.l();
            cblVar4.m();
        } else {
            cblVar4.r();
        }
        return pgt.a;
    }

    public /* synthetic */ guc(cdi cdiVar, gru gruVar, gsn gsnVar, xc xcVar, uw uwVar, nyi nyiVar, int i) {
        this.$cid = i;
        this.a = cdiVar;
        this.b = gruVar;
        this.c = gsnVar;
        this.f = xcVar;
        this.d = uwVar;
        this.e = nyiVar;
    }

    public /* synthetic */ guc(gye gyeVar, gzs gzsVar, pjs pjsVar, pkd pkdVar, hin hinVar, gzx gzxVar, int i) {
        this.$cid = i;
        this.d = gyeVar;
        this.f = gzsVar;
        this.c = pjsVar;
        this.e = pkdVar;
        this.b = hinVar;
        this.a = gzxVar;
    }

    public /* synthetic */ guc(pjs pjsVar, mfd mfdVar, alu aluVar, anv anvVar, drp drpVar, cdi cdiVar, int i) {
        this.$cid = i;
        this.e = pjsVar;
        this.c = mfdVar;
        this.d = aluVar;
        this.f = anvVar;
        this.b = drpVar;
        this.a = cdiVar;
    }
}
