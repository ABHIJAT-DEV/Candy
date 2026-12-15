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
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void a(defpackage.nyi r18, defpackage.cnv r19, defpackage.drs r20, defpackage.drs r21, boolean r22, final defpackage.pkd r23, defpackage.cbl r24, int r25, int r26) {
        /*
            Method dump skipped, instructions count: 384
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hhm.a(nyi, cnv, drs, drs, boolean, pkd, cbl, int, int):void");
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
