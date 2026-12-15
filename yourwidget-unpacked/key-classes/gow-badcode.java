package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.RemoteViews;
import java.util.concurrent.atomic.AtomicBoolean;
import org.chromium.net.UrlRequest;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final /* synthetic */ class gow implements pkd {
    private final /* synthetic */ int $cid;
    public final /* synthetic */ Object a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gow(Object obj, Object obj2, int i) {
        this.$cid = i;
        this.a = obj;
        this.b = obj2;
    }

    /* JADX WARN: Type inference failed for: r0v20, types: [java.lang.Object, pjs] */
    /* JADX WARN: Type inference failed for: r0v23, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v25, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v37, types: [java.lang.Object, pkd] */
    /* JADX WARN: Type inference failed for: r1v8, types: [cdi, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v15, types: [cdi, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v17, types: [cdi, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v25, types: [java.lang.Object, pkd] */
    /* JADX WARN: Type inference failed for: r7v27, types: [java.lang.Object, pkd] */
    /* JADX WARN: Type inference failed for: r7v36, types: [cdi, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.lang.Object, pjs] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object, pjs] */
    /* JADX WARN: Type inference failed for: r7v52, types: [cdi, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v7, types: [java.lang.Object, pkd] */
    /* JADX WARN: Type inference failed for: r8v10, types: [cdi, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v15, types: [drp, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v18, types: [drp, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v21, types: [java.lang.Object, pjs] */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.lang.Object, java.util.Set] */
    /* JADX WARN: Type inference failed for: r8v55, types: [java.lang.Object, pjs] */
    @Override // defpackage.pkd
    public final Object a(Object obj) {
        boolean booleanValue;
        boolean booleanValue2;
        int i = 3;
        boolean z = false;
        switch (this.$cid) {
            case 0:
                ((hrw) this.a).a.remove(this.b);
                return pgt.a;
            case 1:
                boolean booleanValue3 = ((Boolean) obj).booleanValue();
                ((AtomicBoolean) this.a).set(true);
                if (booleanValue3) {
                    this.b.a();
                }
                return pgt.a;
            case 2:
                ((gug) this.a).e.b(Boolean.FALSE);
                this.b.a();
                return pgt.a;
            case 3:
                View view = (View) obj;
                view.getClass();
                hob.ah(view, new gtm(this.a, 17));
                this.b.a(view);
                return pgt.a;
            case 4:
                crx crxVar = (crx) obj;
                crxVar.getClass();
                xx xxVar = (xx) this.a;
                crxVar.w(((Number) xxVar.d()).floatValue());
                crxVar.x(((Number) xxVar.d()).floatValue());
                crxVar.o(((Number) ((xx) this.b).d()).floatValue());
                return pgt.a;
            case 5:
                long j = ((drz) obj).a & 4294967295L;
                int i2 = hbm.a;
                this.a.b(new drs(this.b.bI((int) j)));
                return pgt.a;
            case 6:
                this.a.b(new drs(this.b.bI((int) (((drz) obj).a & 4294967295L))));
                return pgt.a;
            case 7:
                ?? r8 = this.b;
                mdx e = ((mfd) this.a).e("SuggestedWidgetPromptsScreen:SuggestedWidgetItem:ClickToScroll", 32);
                try {
                    r8.a();
                    pfy.A(e, null);
                    return pgt.a;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        pfy.A(e, th);
                        throw th2;
                    }
                }
            case 8:
                View view2 = (View) obj;
                view2.getClass();
                hob.af(view2, false, this.b);
                hob.ah(view2, new has(this.a, 10));
                return pgt.a;
            case 9:
                int intValue = ((Integer) obj).intValue();
                hcv hcvVar = hcy.a;
                this.b.a(((hbx) this.a.get(intValue)).a);
                return pgt.a;
            case 10:
                int intValue2 = ((Integer) obj).intValue();
                hdm hdmVar = hdn.a;
                this.b.a(((hbx) this.a.get(intValue2)).a);
                return pgt.a;
            case 11:
                djz djzVar = (djz) obj;
                djzVar.getClass();
                dgk.v(djzVar);
                djzVar.a(djn.x, pbt.d(new djg((String) this.a, new gvb(this.b, 20))));
                return pgt.a;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                djz djzVar2 = (djz) obj;
                djzVar2.getClass();
                dgk.i(djzVar2, (String) this.a, new hdw(this.b, i));
                return pgt.a;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                dmc dmcVar = (dmc) obj;
                dmcVar.getClass();
                int e2 = dmcVar.e();
                ?? r1 = this.a;
                if (e2 > 1) {
                    booleanValue2 = ((Boolean) r1.a()).booleanValue();
                    if (!booleanValue2) {
                        r1.b(Boolean.TRUE);
                        return pgt.a;
                    }
                }
                if (dmcVar.e() == 1) {
                    booleanValue = ((Boolean) r1.a()).booleanValue();
                    if (booleanValue) {
                        ?? r7 = this.b;
                        if (hff.a(r7) == null) {
                            dmb dmbVar = dmcVar.a;
                            r7.b(Integer.valueOf(pkv.q(drn.b(dmbVar.j) - dmbVar.g.bP(32.0f), 1)));
                        }
                    }
                }
                return pgt.a;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                Context context = (Context) obj;
                vd vdVar = hhm.a;
                context.getClass();
                ?? r0 = this.b;
                try {
                    RemoteViews.DrawInstructions build = new RemoteViews.DrawInstructions.Builder(pbt.d(((nyi) this.a).t())).build();
                    build.getClass();
                    View apply = new RemoteViews(build).apply(context, null);
                    apply.getClass();
                    r0.a(apply);
                    return apply;
                } catch (Throwable unused) {
                    dgo dgoVar = new dgo(context);
                    dgoVar.a(hec.a);
                    r0.a(dgoVar);
                    return dgoVar;
                }
            case 15:
                gzr gzrVar = (gzr) obj;
                gzrVar.getClass();
                ((hkl) this.b).D.ar();
                nzs nzsVar = gzrVar.i;
                nzsVar.getClass();
                String str = (String) pbt.z(nzsVar);
                String str2 = gzrVar.d;
                str2.getClass();
                grw grwVar = grw.b;
                gzq b = gzq.b(gzrVar.f);
                if (b == null) {
                    b = gzq.UNRECOGNIZED;
                }
                if (b != gzq.PERSONAL && (str == null || plb.z(str))) {
                    z = true;
                }
                ((emc) this.a).l(new hlk(str2, grwVar, str, z).a());
                return pgt.a;
            case 16:
                Throwable th3 = (Throwable) obj;
                th3.getClass();
                ((emc) this.a).g(new hlj(hob.u(th3, ((hkl) this.b).h.y()), 4, 59).b(), new hjw(th3, 2));
                return pgt.a;
            case 17:
                ((cef) obj).getClass();
                Object obj2 = this.a;
                ls lsVar = new ls((ad) obj2, (cdi) this.b, i);
                ((lwi) obj2).c.b(lsVar);
                return new mi(obj2, lsVar, 6, null);
            case 18:
                ((cef) obj).getClass();
                this.a.a();
                return new bot(this.b, 5);
            case 19:
                String str3 = ((hps) this.a).e;
                if (str3 != null) {
                    ((jgl) this.b).a(str3);
                }
                return pgt.a;
            default:
                cw cwVar = (cw) obj;
                cwVar.getClass();
                View view3 = cwVar.R;
                if (view3 != null) {
                    ((jgz) this.a).d(view3, ((nrr) this.b).a);
                }
                return pgt.a;
        }
    }

    public /* synthetic */ gow(Object obj, Object obj2, int i, byte[] bArr) {
        this.$cid = i;
        this.b = obj;
        this.a = obj2;
    }
}
