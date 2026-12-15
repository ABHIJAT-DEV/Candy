package defpackage;

import android.accounts.Account;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.net.ConnectivityManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import j$.time.Duration;
import j$.time.Instant;
import j$.util.DesugarCollections;
import j$.util.Map;
import j$.util.Optional;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Random;
import java.util.Set;
import java.util.StringTokenizer;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class ejm {
    public final Object a;

    public ejm(fyx fyxVar) {
        String str = fcn.a;
        List g = pbt.g(new fcp((fda) fyxVar.b), new fcq((fcv) fyxVar.a), new fcs((fda) fyxVar.c));
        Object systemService = ((Context) fyxVar.d).getSystemService("connectivity");
        systemService.getClass();
        g.add(new fch((ConnectivityManager) systemService));
        this.a = g;
    }

    public static boolean V(jrv jrvVar) {
        return jrvVar.d;
    }

    public static ejm aS(ndx ndxVar) {
        return new ejm(nca.f(ndxVar, new miu(null), ncu.a), (char[]) null);
    }

    public static int aT(qou qouVar, Object obj, Object obj2) {
        return qoc.a(qouVar.a, 1, obj) + qoc.a(qouVar.c, 2, obj2);
    }

    public static void aU(qnl qnlVar, qou qouVar, Object obj, Object obj2) {
        qoc.e(qnlVar, qouVar.a, 1, obj);
        qoc.e(qnlVar, qouVar.c, 2, obj2);
    }

    public static final void ac(boolean z) {
        if (z) {
            return;
        }
        kwq.bg(new IllegalStateException());
    }

    public static ejm al(int i) {
        nzb k = mzv.a.k();
        k.s();
        mzv mzvVar = (mzv) k.b;
        mzvVar.b |= 8;
        mzvVar.d = i;
        return new ejm(k);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final mey aq(String str) {
        mdh mdhVar = new mdh(0);
        mec b = mee.b();
        b.a(men.c, mdhVar);
        return mhp.F(216, str, ((mee) b).f(), true);
    }

    public static boolean ay(lpt lptVar, lqn lqnVar, Instant instant) {
        return lptVar.d() && lptVar.e() && lptVar.b().isAfter(instant.minus(lqnVar.k));
    }

    public static final nco az(lpu lpuVar, String str) {
        mea G = mhp.G(134, str);
        try {
            nco a = lpuVar.a();
            G.a(a);
            G.close();
            return a;
        } catch (Throwable th) {
            try {
                G.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static int[] bn(String str) {
        try {
            if (str.isEmpty()) {
                throw new IllegalArgumentException("Version string is empty");
            }
            StringTokenizer stringTokenizer = new StringTokenizer(str, ".");
            int countTokens = stringTokenizer.countTokens();
            int[] iArr = new int[countTokens];
            for (int i = 0; i < countTokens; i++) {
                iArr[i] = Integer.parseInt(stringTokenizer.nextToken());
            }
            return iArr;
        } catch (RuntimeException e) {
            throw new IllegalArgumentException(a.aP((byte) 96, str, "Unable to parse HTTP flags version string: `"), e);
        }
    }

    public static final ejm p(String... strArr) {
        return new ejm(pbt.aN(strArr), (byte[]) null);
    }

    public final synchronized void A(String str) {
        Object obj = this.a;
        gkn gknVar = (gkn) ((AtomicReference) obj).get();
        if (gknVar != null && plb.d(gknVar.a, str)) {
            ((AtomicReference) obj).set(null);
        }
    }

    public final synchronized boolean B(String str) {
        Object obj = this.a;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        gkn gknVar = (gkn) ((AtomicReference) obj).get();
        if (gknVar != null && plb.d(gknVar.a, str)) {
            long j = gknVar.b;
            if (elapsedRealtime >= j && elapsedRealtime - j < 500) {
                return false;
            }
        }
        ((AtomicReference) obj).set(new gkn(str, elapsedRealtime));
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r6v3, types: [fxx, java.lang.Object] */
    public final synchronized fxx C(Class cls) {
        ?? r0 = this.a;
        int size = r0.size();
        for (int i = 0; i < size; i++) {
            hno hnoVar = (hno) r0.get(i);
            if (((Class) hnoVar.b).isAssignableFrom(cls)) {
                return hnoVar.a;
            }
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object, java.util.List] */
    public final synchronized void D(Class cls, fxx fxxVar) {
        this.a.add(new hno(cls, fxxVar, (byte[]) null));
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List] */
    public final synchronized List E() {
        return this.a;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
    public final synchronized void F(fxk fxkVar) {
        this.a.add(fxkVar);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r4v3, types: [fxi, java.lang.Object] */
    public final synchronized fxi G(Class cls) {
        for (hno hnoVar : this.a) {
            if (((Class) hnoVar.a).isAssignableFrom(cls)) {
                return hnoVar.b;
            }
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object, java.util.List] */
    public final synchronized void H(Class cls, fxi fxiVar) {
        this.a.add(new hno(cls, fxiVar));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r4v6, types: [gfy] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    public final synchronized gfy I(Class cls, Class cls2) {
        ?? r4;
        if (!cls2.isAssignableFrom(cls)) {
            for (mco mcoVar : this.a) {
                if (mcoVar.z(cls, cls2)) {
                    r4 = mcoVar.a;
                }
            }
            throw new IllegalArgumentException("No transcoder registered to transcode from " + String.valueOf(cls) + " to " + String.valueOf(cls2));
        }
        r4 = gfz.a;
        return r4;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.List] */
    public final synchronized List J(Class cls, Class cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        if (cls2.isAssignableFrom(cls)) {
            arrayList.add(cls2);
        } else {
            for (mco mcoVar : this.a) {
                if (mcoVar.z(cls, cls2)) {
                    Object obj = mcoVar.b;
                    if (!arrayList.contains(obj)) {
                        arrayList.add(obj);
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object, java.util.List] */
    public final synchronized void K(Class cls, Class cls2, gfy gfyVar) {
        this.a.add(new mco(cls, cls2, gfyVar, (char[]) null));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.Queue] */
    public final synchronized fxf L(ByteBuffer byteBuffer) {
        fxf fxfVar;
        fxfVar = (fxf) this.a.poll();
        if (fxfVar == null) {
            fxfVar = new fxf();
        }
        fxfVar.b = null;
        Arrays.fill(fxfVar.a, (byte) 0);
        fxfVar.c = new fxe();
        fxfVar.d = 0;
        fxfVar.b = byteBuffer.asReadOnlyBuffer();
        fxfVar.b.position(0);
        fxfVar.b.order(ByteOrder.LITTLE_ENDIAN);
        return fxfVar;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Queue] */
    public final synchronized void M(fxf fxfVar) {
        fxfVar.b = null;
        fxfVar.c = null;
        this.a.offer(fxfVar);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map] */
    public final void N() {
        this.a.clear();
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.Map] */
    public final void O(fxq fxqVar, fzv fzvVar) {
        ?? r1 = this.a;
        if (fzvVar.equals(r1.get(fxqVar))) {
            r1.remove(fxqVar);
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map] */
    public final boolean P(Class cls) {
        return this.a.containsKey(cls);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, pga] */
    public final kfu Q(float f) {
        Random random = (Random) this.a.a();
        random.getClass();
        return new kfu(random, f);
    }

    public final void R(jza jzaVar) {
        jzaVar.getClass();
        jzc jzcVar = ((jzd) this.a).a;
        int i = jzc.c;
        jzcVar.a.add(jzaVar);
    }

    public final void S(jza jzaVar) {
        jzc jzcVar = ((jzd) this.a).a;
        int i = jzc.c;
        jzcVar.a.remove(jzaVar);
    }

    public final ndx T(jtv jtvVar, String str, int i) {
        mgs g = mgs.g(jtvVar.a(((jba) this.a).a(new Account(str, "com.google")), new jaq(), kte.au(i)));
        jau jauVar = new jau(12);
        ncu ncuVar = ncu.a;
        mgs h = g.d(jar.class, jauVar, ncuVar).e(hua.class, new jao(7), ncuVar).e(IOException.class, new jao(8), ncuVar).h(new jau(13), ncuVar);
        mhp.y(h, new jtp(2), ncuVar);
        return h;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [boolean, int] */
    public final Bitmap U(jrv jrvVar, int i) {
        mwd.aI((~i) >>> 31, "Size must be bigger or equal to 0");
        mwd.aI(V(jrvVar), "handles(key) must be true");
        ArrayList arrayList = new ArrayList();
        String str = jrvVar.b;
        if (str != null) {
            arrayList.add(str);
        }
        if (i == 0) {
            i = 120;
        }
        String str2 = jrvVar.a;
        arrayList.add(str2);
        String[] strArr = new String[arrayList.size()];
        arrayList.toArray(strArr);
        kqm kqmVar = new kqm(new kqo(((Context) this.a).getApplicationContext(), new ncv()));
        int[] iArr = kql.a;
        kqm kqmVar2 = new kqm(kqmVar);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setTextAlign(Paint.Align.CENTER);
        paint.setTypeface(Typeface.create(Typeface.SANS_SERIF, 0));
        Rect rect = new Rect();
        kqmVar2.b(null);
        kqm.a(null);
        Bitmap createBitmap = Bitmap.createBitmap(i, i, Bitmap.Config.ARGB_8888);
        int a = kqm.a(str2);
        CharSequence b = kqmVar2.b(new qhr(strArr));
        Canvas canvas = new Canvas(createBitmap);
        int height = createBitmap.getHeight();
        int width = createBitmap.getWidth();
        paint.setColor(a);
        int height2 = canvas.getHeight();
        int width2 = canvas.getWidth();
        canvas.drawCircle(width2 / 2, height2 / 2, Math.min(width2, height2) / 2, paint);
        if (b != null) {
            paint.setColor(-1);
            paint.setTextSize(Math.min(height, width) * 0.47f);
            paint.getTextBounds(b.toString(), 0, b.length(), rect);
            canvas.drawText(b, 0, b.length(), width / 2, (height / 2) - rect.exactCenterY(), paint);
        }
        return createBitmap;
    }

    public final ndx W() {
        return ((kov) this.a).d();
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.Map] */
    public final void X(String str, String str2, String str3) {
        ?? r1 = this.a;
        Object obj = r1.get(str);
        if (obj == null) {
            obj = new rq();
            r1.put(str, obj);
        }
        Map map = (Map) obj;
        Object obj2 = map.get(str2);
        if (obj2 == null) {
            obj2 = new rs(0);
            map.put(str2, obj2);
        }
        ((Set) obj2).add(str3);
    }

    public final void Y(String str, String str2, String str3) {
        Set set;
        tu tuVar = (tu) this.a;
        Map map = (Map) tuVar.get(str);
        if (map == null || (set = (Set) map.get(str2)) == null) {
            return;
        }
        set.remove(str3);
        if (set.isEmpty()) {
            map.remove(str2);
            if (map.isEmpty()) {
                tuVar.remove(str);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Object, java.util.Set] */
    public final void Z(Object obj) {
        ?? r7 = this.a;
        if (r7.isEmpty()) {
            return;
        }
        Iterator it = r7.iterator();
        while (it.hasNext()) {
            Object obj2 = ((qhr) it.next()).a;
            long r = iqt.r();
            if (r != -1) {
                nzd nzdVar = ((itt) obj).c;
                nzdVar.s();
                ity ityVar = (ity) nzdVar.b;
                ity ityVar2 = ity.a;
                ityVar.b |= 4;
                ityVar.f = r * 1000;
            }
            itt ittVar = (itt) obj;
            iuo iuoVar = ittVar.a;
            if (iuoVar instanceof iub) {
                iub iubVar = (iub) iuoVar;
                if (!ittVar.c.aE(iwt.a)) {
                    iubVar.p(false);
                } else if (!iuoVar.n()) {
                    iubVar.p(true);
                }
            }
            iuq iuqVar = (iuq) obj2;
            iut iutVar = iuqVar.c;
            iuo iuoVar2 = ittVar.a;
            nzd nzdVar2 = ittVar.c;
            mzv mzvVar = ((ity) nzdVar2.b).d;
            if (mzvVar == null) {
                mzvVar = mzv.a;
            }
            if ((mzvVar.b & 2048) != 0) {
                int q = iuoVar2.q();
                int U = a.U(((ity) nzdVar2.b).e);
                if ((U != 0 ? U : 1) != q && iutVar.d(ittVar, q)) {
                }
            } else {
                iutVar.a.add(obj);
            }
            iuqVar.b();
        }
    }

    public final Object a(String str) {
        return ((hrw) this.a).J(str);
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, java.util.Map] */
    public final cfp aA(llj lljVar, elz elzVar) {
        kmn.c();
        Object computeIfAbsent = Map.EL.computeIfAbsent(this.a, lljVar, new ilx(new kzx(18), 8));
        computeIfAbsent.getClass();
        lma lmaVar = (lma) computeIfAbsent;
        if (lmaVar instanceof lmb) {
            return ((lmb) lmaVar).a(elzVar.c);
        }
        throw new IllegalStateException(a.aM(lljVar, "Key=", " is already associated with a StateFragment that doesn't use Navigation. Use the get(key) overload to retrieve the right StateFragment."));
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, java.util.Map] */
    public final void aB(llj lljVar, ad adVar, String str) {
        kmn.c();
        Object computeIfAbsent = Map.EL.computeIfAbsent(this.a, lljVar, new ilx(new kzx(19), 9));
        computeIfAbsent.getClass();
        lma lmaVar = (lma) computeIfAbsent;
        if (!(lmaVar instanceof lmb)) {
            throw new IllegalStateException(a.aM(lljVar, "Existing StateFragment presence for key=", " indicates that the StateFragment is not used with navigation libraries, but the fragment became present as a result of navigation. Use registry.get(key, navBackStackEntry) to retrieve the StateFragment presence instead."));
        }
        cdi a = ((lmb) lmaVar).a(str);
        Object a2 = a.a();
        if (a2 == null || plb.d(a2, adVar)) {
            a.b(adVar);
            return;
        }
        throw new IllegalStateException("onFragmentPresentWithNav called when a different fragment was already present. Key=" + lljVar + ", existing fragment=" + a2 + ", new fragment=" + adVar);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, java.util.Map] */
    public final void aC(llj lljVar, String str) {
        kmn.c();
        lma lmaVar = (lma) this.a.get(lljVar);
        if (lmaVar == null) {
            Objects.toString(lljVar);
            throw new IllegalStateException("onFragmentAbsentWithNav called before onFragmentPresentWithNav. Key=".concat(lljVar.toString()));
        }
        if (!(lmaVar instanceof lmb)) {
            throw new IllegalStateException(a.aM(lljVar, "Existing StateFragment presence for key=", " indicates that the StateFragment is not used with navigation libraries, but the fragment became absent as a result of navigation. Use registry.get(key, navBackStackEntry) to retrieve the StateFragment presence instead."));
        }
        cdi cdiVar = (cdi) ((lmb) lmaVar).a.get(str);
        if (cdiVar != null) {
            cdiVar.b(null);
            return;
        }
        throw new IllegalStateException("onFragmentAbsentWithNav called before onFragmentPresentWithNav. Key=" + lljVar + ", navBackStackEntryId=" + str);
    }

    public final void aD(pkh pkhVar, cbl cblVar, int i) {
        int i2;
        pkhVar.getClass();
        int i3 = i & 6;
        cbl b = cblVar.b(22423536);
        if (i3 == 0) {
            i2 = (true != b.C(pkhVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != b.C(this) ? 16 : 32;
        }
        int i4 = 18;
        if (b.G((i2 & 19) != 18, i2 & 1)) {
            cef.r(new ceh[]{beg.b.b(this.a), llh.a.b(new kte())}, ely.J(1759955760, new hep(pkhVar, i4), b), b, 48);
        } else {
            b.r();
        }
        cei H = b.H();
        if (H != null) {
            H.c = new gxx(this, pkhVar, i, 13, null);
        }
    }

    public final boolean aE() {
        return ((mjc) this.a).f();
    }

    public final ndx aF() {
        mjc mjcVar = (mjc) this.a;
        return mjcVar.f() ? ((llc) mjcVar.b()).a() : ndt.a;
    }

    public final String aG(lfw lfwVar) {
        if (((String) ((mjf) this.a).a).equals(lfwVar.k)) {
            return lfwVar.g;
        }
        return null;
    }

    public final void aH(Intent intent) {
        ldk ldkVar;
        Activity activity = (Activity) this.a;
        if (kte.P(activity.getIntent())) {
            Intent intent2 = activity.getIntent();
            intent2.getClass();
            if (!kte.P(intent2)) {
                throw new IllegalStateException("AccountOperationContext not stored in the intent");
            }
            Object parcelableExtra = intent2.getParcelableExtra("tiktok_account_operation_contexts", ldk.class);
            if (parcelableExtra == null) {
                throw new IllegalStateException("Required value was null.");
            }
            ldkVar = (ldk) parcelableExtra;
        } else {
            ldkVar = null;
        }
        if (ldkVar != null) {
            intent.getClass();
            intent.putExtra("tiktok_account_operation_contexts", ldkVar);
        }
    }

    public final ldi aI() {
        return (ldi) ((ejm) this.a).a;
    }

    public final ndx aJ(ldi ldiVar) {
        ndx r = ((lpl) this.a).r(ldiVar);
        mit a = mfz.a(new kec(10));
        ncu ncuVar = ncu.a;
        return nca.f(nbh.f(r, IllegalArgumentException.class, a, ncuVar), mfz.a(new kec(11)), ncuVar);
    }

    public final long aK() {
        return ((lcm) this.a).a();
    }

    public final int aL() {
        return ((AtomicInteger) this.a).get();
    }

    public final void aM(kju kjuVar) {
        kjuVar.a((kjy) this.a);
    }

    public final String aN(Uri uri, String str, String str2) {
        tu tuVar;
        if (uri != null) {
            tuVar = (tu) ((tu) this.a).get(uri.toString());
        } else {
            tuVar = null;
        }
        if (tuVar == null) {
            return null;
        }
        if (str != null) {
            str2 = str.concat(str2);
        }
        return (String) tuVar.get(str2);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, kgz] */
    public final void aO() {
        this.a.f();
    }

    public final nco aP(lpl lplVar) {
        return ((kpn) this.a).c().b(mfz.d(new kpc(lplVar, 1)), ncu.a);
    }

    public final ndx aQ(lpl lplVar) {
        return ((kpn) this.a).c().b(mfz.d(new kpc(lplVar, 0)), ncu.a).g();
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, oir] */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, oir] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, oir] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object, oir] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Object, oir] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.Object, oir] */
    public final oad aR(lro lroVar, pkd pkdVar, java.util.Map map, pkd pkdVar2, ncg ncgVar, pjs pjsVar, Set set) {
        lyi lyiVar = (lyi) this.a;
        ?? r1 = lyiVar.c;
        return new oad(((oia) lyiVar.a).a(), (ejm) ((oin) lyiVar.h).a, (java.util.Map) r1.a(), (qhr) lyiVar.e.a(), (nea) lyiVar.b.a(), (grz) lyiVar.g.a(), (mjc) lyiVar.f.a(), (java.util.Map) lyiVar.d.a(), lroVar, pkdVar, map, pkdVar2, ncgVar, pjsVar, set);
    }

    public final void aV(int i, boolean z) {
        ((qnl) this.a).p(i, z);
    }

    public final void aW(int i, qnq qnqVar) {
        ((qnl) this.a).q(i, qnqVar);
    }

    public final void aX(int i, double d) {
        ((qnl) this.a).i(i, d);
    }

    public final void aY(int i, int i2) {
        ((qnl) this.a).w(i, i2);
    }

    public final void aZ(int i, int i2) {
        ((qnl) this.a).s(i, i2);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.Set] */
    public final void aa(Object obj) {
        ?? r1 = this.a;
        if (r1.isEmpty()) {
            return;
        }
        for (qhr qhrVar : r1) {
            ((itt) obj).e();
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Set] */
    public final boolean ab() {
        return !this.a.isEmpty();
    }

    public final void ad(int i, itr[] itrVarArr, its[] itsVarArr, pkh pkhVar, pkh pkhVar2, cbl cblVar, int i2, int i3) {
        pkh pkhVar3;
        itt ittVar;
        boolean z;
        itt ittVar2;
        iul iulVar;
        pjs pjsVar;
        cbl b = cblVar.b(-1554603852);
        int i4 = (i2 & 6) == 0 ? (true != b.y(i) ? 2 : 4) | i2 : i2;
        if ((i2 & 48) == 0) {
            i4 |= true != ((i2 & 64) == 0 ? b.A(null) : b.C(null)) ? 16 : 32;
        }
        if ((i2 & 384) == 0) {
            i4 |= true != b.C(itrVarArr) ? 128 : 256;
        }
        if ((i2 & 3072) == 0) {
            i4 |= true != b.C(itsVarArr) ? 1024 : 2048;
        }
        if ((i2 & 24576) == 0) {
            i4 |= true != b.C(null) ? 8192 : 16384;
        }
        if ((196608 & i2) == 0) {
            i4 |= true != b.C(null) ? 65536 : 131072;
        }
        if ((1572864 & i2) == 0) {
            i4 |= true != b.B(false) ? 524288 : 1048576;
        }
        if ((12582912 & i2) == 0) {
            pkhVar3 = pkhVar;
            i4 |= true != b.C(pkhVar3) ? 4194304 : 8388608;
        } else {
            pkhVar3 = pkhVar;
        }
        if ((100663296 & i2) == 0) {
            i4 |= true != ((134217728 & i2) == 0 ? b.A(null) : b.C(null)) ? 33554432 : 67108864;
        }
        if ((805306368 & i2) == 0) {
            i4 |= true != b.C(pkhVar2) ? 268435456 : 536870912;
        }
        int i5 = i4;
        int i6 = (i3 & 6) == 0 ? i3 | (true != b.A(this) ? 2 : 4) : i3;
        if (b.G(((i5 & 306783379) == 306783378 && (i6 & 3) == 2) ? false : true, i5 & 1)) {
            cck cckVar = (cck) b;
            cckVar.X(-127, null, 0, null);
            if ((i2 & 1) != 0 && !b.D()) {
                b.r();
            }
            b.k();
            b.t(674337548);
            cbt cbtVar = ium.a;
            int length = itsVarArr.length;
            int i7 = 0;
            while (true) {
                if (i7 < length) {
                    Object obj = itsVarArr[0].a;
                    if ((obj instanceof iws) && ((iws) obj).d) {
                        b.t(-570308692);
                        cckVar.U(false);
                        ittVar = null;
                        break;
                    }
                    i7 = 1;
                } else {
                    cbt cbtVar2 = ium.a;
                    if (b.e(cbtVar2) != null) {
                        b.t(-570177035);
                        ittVar = (itt) b.e(cbtVar2);
                        cckVar.U(false);
                    } else {
                        b.t(-570056321);
                        View view = (View) b.e(dfq.f);
                        itt ittVar3 = null;
                        while (view != null) {
                            ittVar3 = iub.b(view);
                            if (ittVar3 != null || view.getId() == 16908290) {
                                break;
                            }
                            Object parent = view.getParent();
                            view = parent instanceof View ? (View) parent : null;
                        }
                        ittVar = ittVar3;
                        cckVar.U(false);
                    }
                }
            }
            cckVar.U(false);
            b.t(-569091849);
            boolean A = b.A(new iuk(i, itrVarArr, itsVarArr));
            Object P = cckVar.P();
            if (A || P == cbk.a) {
                z = false;
                itq itqVar = new itq(al(i), new ibu(11), (ejm) this.a);
                int length2 = itrVarArr.length;
                for (int i8 = 0; i8 < length2; i8 = 1) {
                    itqVar.a(itrVarArr[0]);
                }
                for (int i9 = 0; i9 < length; i9 = 1) {
                    itqVar.b(itsVarArr[0]);
                }
                P = (itt) itqVar.a.a(itqVar.c(itqVar.c));
                cckVar.Z(P);
            } else {
                z = false;
            }
            itt ittVar4 = (itt) P;
            boolean z2 = z;
            cckVar.U(z2);
            cef.q(ium.a.b(ittVar4), pkhVar2, b, (i5 >> 24) & 112);
            boolean C = b.C(ittVar) | b.C(ittVar4);
            boolean z3 = (i5 & 29360128) == 8388608 ? true : z2;
            boolean z4 = (i5 & 14) == 4 ? true : z2;
            boolean z5 = (i5 & 3670016) == 1048576;
            boolean z6 = (i6 & 14) == 4;
            Object P2 = cckVar.P();
            if ((((C | z3 | z4) || z5) || z6) || P2 == cbk.a) {
                ittVar2 = ittVar;
                P2 = new iuj(ittVar2, ittVar4, pkhVar3, i, 1);
                cckVar.Z(P2);
            } else {
                ittVar2 = ittVar;
            }
            pjs pjsVar2 = (pjs) P2;
            ittVar4.getClass();
            iul iulVar2 = new iul(ittVar2, ittVar4);
            boolean C2 = b.C(ittVar2) | b.C(ittVar4);
            Object P3 = cckVar.P();
            if (((C2 || z3) || z4) || P3 == cbk.a) {
                iulVar = iulVar2;
                pjsVar = pjsVar2;
                iuj iujVar = new iuj(ittVar2, ittVar4, pkhVar, i, 0);
                cckVar.Z(iujVar);
                P3 = iujVar;
            } else {
                pjsVar = pjsVar2;
                iulVar = iulVar2;
            }
            pjs pjsVar3 = (pjs) P3;
            boolean z7 = true;
            boolean B = b.B(true) | b.A(pjsVar);
            if ((i5 & 112) != 32 && ((i5 & 64) == 0 || !b.C(null))) {
                z7 = false;
            }
            boolean C3 = B | z7 | b.C(iulVar) | z5 | z6 | b.A(pjsVar3);
            Object P4 = cckVar.P();
            if (C3 || P4 == cbk.a) {
                P4 = new gow(pjsVar, pjsVar3, 18);
                cckVar.Z(P4);
            }
            ccf.c(iulVar, (pkd) P4, b);
        } else {
            b.r();
        }
        cei H = b.H();
        if (H != null) {
            H.c = new hbo(this, i, itrVarArr, itsVarArr, pkhVar, pkhVar2, i2, i3, 3, null);
        }
    }

    public final void ae(int i, itr[] itrVarArr, its[] itsVarArr, pkh pkhVar, pkh pkhVar2, cbl cblVar, int i2, int i3) {
        int i4;
        itr[] itrVarArr2;
        its[] itsVarArr2;
        pkh pkhVar3;
        its[] itsVarArr3;
        itr[] itrVarArr3;
        its[] itsVarArr4;
        its[] itsVarArr5;
        itr[] itrVarArr4;
        pkh pkhVar4;
        pkhVar2.getClass();
        int i5 = i2 & 6;
        cbl b = cblVar.b(-2099895634);
        if (i5 == 0) {
            i4 = (true != b.y(i) ? 2 : 4) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            int i6 = 16;
            if ((i3 & 2) == 0) {
                itrVarArr2 = itrVarArr;
                if (b.C(itrVarArr2)) {
                    i6 = 32;
                }
            } else {
                itrVarArr2 = itrVarArr;
            }
            i4 |= i6;
        } else {
            itrVarArr2 = itrVarArr;
        }
        if ((i2 & 384) == 0) {
            int i7 = 128;
            if ((i3 & 4) == 0) {
                itsVarArr2 = itsVarArr;
                if (b.C(itsVarArr2)) {
                    i7 = 256;
                }
            } else {
                itsVarArr2 = itsVarArr;
            }
            i4 |= i7;
        } else {
            itsVarArr2 = itsVarArr;
        }
        int i8 = i4 | 1797120;
        if ((12582912 & i2) == 0) {
            i8 |= true != b.C(pkhVar2) ? 4194304 : 8388608;
        }
        if ((100663296 & i2) == 0) {
            i8 |= true != b.A(this) ? 33554432 : 67108864;
        }
        int i9 = 0;
        if (b.G((37748883 & i8) != 37748882, i8 & 1)) {
            int i10 = i3 & 4;
            int i11 = i3 & 2;
            cck cckVar = (cck) b;
            cckVar.X(-127, null, 0, null);
            if ((i2 & 1) == 0 || b.D()) {
                if (i11 != 0) {
                    i8 &= -113;
                    itrVarArr2 = new itr[0];
                }
                if (i10 != 0) {
                    itsVarArr4 = new its[0];
                    i8 &= -897;
                } else {
                    itsVarArr4 = itsVarArr2;
                }
                Object P = cckVar.P();
                if (P == cbk.a) {
                    P = new iui(i9);
                    cckVar.Z(P);
                }
                itsVarArr5 = itsVarArr4;
                itrVarArr4 = itrVarArr2;
                pkhVar4 = (pkh) P;
            } else {
                b.r();
                if (i11 != 0) {
                    i8 &= -113;
                }
                if (i10 != 0) {
                    i8 &= -897;
                }
                pkhVar4 = pkhVar;
                itrVarArr4 = itrVarArr2;
                itsVarArr5 = itsVarArr2;
            }
            b.k();
            int i12 = i8 << 3;
            ad(i, itrVarArr4, itsVarArr5, pkhVar4, pkhVar2, b, (i8 & 14) | 100663344 | (i12 & 896) | (i12 & 7168) | (57344 & i12) | (458752 & i12) | (3670016 & i12) | (i12 & 29360128) | ((i8 << 6) & 1879048192), (i8 >> 24) & 14);
            itrVarArr3 = itrVarArr4;
            itsVarArr3 = itsVarArr5;
            pkhVar3 = pkhVar4;
        } else {
            b.r();
            pkhVar3 = pkhVar;
            itsVarArr3 = itsVarArr2;
            itrVarArr3 = itrVarArr2;
        }
        cei H = b.H();
        if (H != null) {
            H.c = new hbo(this, i, itrVarArr3, itsVarArr3, pkhVar3, pkhVar2, i2, i3, 2);
        }
    }

    public final itv af() {
        return new itv((itx) ((nzb) this.a).p());
    }

    public final void ag(itu ituVar) {
        ituVar.getClass();
        Object obj = this.a;
        nzd nzdVar = (nzd) obj;
        oad oadVar = ituVar.b;
        mwd.aQ(!nzdVar.aE(oadVar));
        int a = oadVar.a();
        ((nzb) obj).s();
        itx itxVar = (itx) nzdVar.b;
        itx itxVar2 = itx.a;
        nzo nzoVar = itxVar.d;
        if (!nzoVar.c()) {
            itxVar.d = nzh.y(nzoVar);
        }
        itxVar.d.g(a);
        nzdVar.aF(oadVar, ituVar.a);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.Map] */
    public final ipl ah(iph iphVar) {
        ipm ipmVar = new ipm(iphVar);
        this.a.put(iphVar, ipmVar);
        return ipmVar;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [inh, java.lang.Object] */
    public final neb ai(neb nebVar) {
        ?? r0 = this.a;
        return r0 != 0 ? r0.a() : nebVar;
    }

    public final ejm aj(ViewGroup viewGroup) {
        jmo R = ((lpl) this.a).R(viewGroup);
        viewGroup.addView(R.r);
        return new ejm(R, (char[]) null);
    }

    public final void ak(lpl lplVar) {
        ((itf) this.a).c(new iup(lplVar, 3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void am(Object obj, Executor executor) {
        if (obj != 0) {
            ((ncj) this.a).a(obj, executor);
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, java.util.List] */
    public final void an(mrk mrkVar) {
        mwd.aM(!mrkVar.b(), "range must not be empty, but was %s", mrkVar);
        this.a.add(mrkVar);
    }

    public final ndx ao(Callable callable, Executor executor) {
        return ((orc) this.a).b(mfz.i(callable), executor);
    }

    public final ndx ap(ncf ncfVar, Executor executor) {
        return ((orc) this.a).c(mfz.b(ncfVar), executor);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, java.util.concurrent.Executor, java.util.concurrent.ScheduledExecutorService] */
    public final ndx ar(ncf ncfVar, mom momVar) {
        ?? r3;
        int i;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HashSet<mbm> hashSet = new HashSet();
        Iterator it = momVar.iterator();
        while (true) {
            r3 = this.a;
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            mbn mbnVar = (mbn) it.next();
            mbnVar.getClass();
            ndx v = mhp.v(mfz.b(new ljb(mbnVar, 18)), r3);
            lmi.d(205, v, "Future Monitor failed", new Object[0]);
            hashSet.add(new mbm(mbnVar, v));
        }
        ncf b = mfz.b(ncfVar);
        ncu ncuVar = ncu.a;
        ndx v2 = mhp.v(b, ncuVar);
        ndx Q = ktx.Q(v2, mfz.i(new mbl(elapsedRealtime, i)), ncuVar);
        HashSet hashSet2 = new HashSet();
        for (mbm mbmVar : hashSet) {
            ndx ap = mhp.bz(mbmVar.b, Q, v2).ap(new kom(mbmVar, Q, v2, 13), r3);
            lmi.d(204, ap, "Future Monitor failed", new Object[0]);
            hashSet2.add(ap);
        }
        return mhp.bz(v2, nmk.P(nmk.K(nmk.U(hashSet2).b(mfz.i(new kkk(12)), ncuVar)), 10L, TimeUnit.SECONDS, r3)).ap(mfz.b(new ljb(v2, 17)), ncuVar);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [ekd, java.lang.Object] */
    public final ekb as(ldi ldiVar) {
        return new ekb((ekd) this.a, new lxg(this, ldiVar));
    }

    public final Object at(ldi ldiVar) {
        return kwq.y(ldiVar, (ad) this.a).a.ch();
    }

    public final void au() {
        Object obj = ((oin) this.a).a;
        obj.getClass();
        if (((kwq) ((Optional) obj).orElse(null)) != null) {
            throw null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, ogj] */
    public final String av(lfw lfwVar) {
        String aG = ((ejm) this.a.a()).aG(lfwVar);
        return aG == null ? "" : aG;
    }

    public final lsx aw() {
        return ((lsq) ((AtomicReference) this.a).get()).a;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Set] */
    public final boolean ax(String str) {
        return this.a.contains(str);
    }

    public final void b(String str, esl eslVar) {
        hrw hrwVar = (hrw) this.a;
        ((grz) hrwVar.a).A(str, new ekk((Bundle) hrwVar.J(str), eslVar));
    }

    public final void ba(int i, long j) {
        ((qnl) this.a).u(i, j);
    }

    public final void bb(int i, float f) {
        ((qnl) this.a).k(i, f);
    }

    public final void bc(int i, Object obj, qph qphVar) {
        int i2 = i << 3;
        qnl qnlVar = (qnl) this.a;
        qnlVar.C(i2 | 3);
        qphVar.j((qnh) obj, this);
        qnlVar.C(i2 | 4);
    }

    public final void bd(int i, int i2) {
        ((qnl) this.a).w(i, i2);
    }

    public final void be(int i, long j) {
        ((qnl) this.a).D(i, j);
    }

    public final void bf(int i, Object obj, qph qphVar) {
        qnh qnhVar = (qnh) obj;
        qnl qnlVar = (qnl) this.a;
        qnlVar.C((i << 3) | 2);
        qnlVar.C(qnhVar.b(qphVar));
        qphVar.j(qnhVar, this);
    }

    public final void bg(int i, int i2) {
        ((qnl) this.a).s(i, i2);
    }

    public final void bh(int i, long j) {
        ((qnl) this.a).u(i, j);
    }

    public final void bi(int i, int i2) {
        ((qnl) this.a).B(i, (i2 << 1) ^ (i2 >> 31));
    }

    public final void bj(int i, long j) {
        ((qnl) this.a).D(i, (j << 1) ^ (j >> 63));
    }

    public final void bk(int i, int i2) {
        ((qnl) this.a).B(i, i2);
    }

    public final void bl(int i, long j) {
        ((qnl) this.a).D(i, j);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map] */
    public final java.util.Map bm() {
        return DesugarCollections.unmodifiableMap(this.a);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, java.util.List] */
    public final void c() {
        ?? r2 = this.a;
        for (int e = pbt.e(r2); e >= 0; e--) {
            ((dep) ((qhr) ((ArrayList) r2).get(e)).a).g();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(defpackage.pth r5, defpackage.pio r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof defpackage.eqc
            if (r0 == 0) goto L13
            r0 = r6
            eqc r0 = (defpackage.eqc) r0
            int r1 = r0.b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.b = r1
            goto L18
        L13:
            eqc r0 = new eqc
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.a
            piv r1 = defpackage.piv.a
            int r2 = r0.b
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 == r3) goto L2b
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2b:
            defpackage.pbt.bl(r6)
            goto L3f
        L2f:
            defpackage.pbt.bl(r6)
            java.lang.Object r4 = r4.a
            r0.b = r3
            pux r4 = (defpackage.pux) r4
            java.lang.Object r4 = r4.cX(r5, r0)
            if (r4 != r1) goto L3f
            return r1
        L3f:
            pgd r4 = new pgd
            r4.<init>()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ejm.d(pth, pio):java.lang.Object");
    }

    public final String e(int i) {
        try {
            String resourceName = ((Context) this.a).getResources().getResourceName(i);
            resourceName.getClass();
            return resourceName;
        } catch (Resources.NotFoundException unused) {
            return String.valueOf(i);
        }
    }

    public final qje f() {
        return ((fwv) this.a).c(0);
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Iterable, java.lang.Object] */
    public final ptg g(fef fefVar) {
        fefVar.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.a) {
            if (((fcr) obj).b(fefVar)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(pbt.l(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((fcr) it.next()).a(fefVar.k));
        }
        return ptj.a(new fcl((ptg[]) pbt.N(arrayList2).toArray(new ptg[0]), 0));
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.Map] */
    public final eyn h() {
        eyn eynVar = new eyn((java.util.Map) this.a);
        pn.s(eynVar);
        return eynVar;
    }

    public final void i(eyn eynVar) {
        eynVar.getClass();
        j(eynVar.b);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.Map] */
    public final void j(java.util.Map map) {
        Object[] objArr;
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            str.getClass();
            ?? r2 = this.a;
            if (value == null) {
                value = null;
            } else {
                int i = plo.a;
                pkt pktVar = new pkt(value.getClass());
                if (!plb.d(pktVar, new pkt(Boolean.TYPE)) && !plb.d(pktVar, new pkt(Byte.TYPE)) && !plb.d(pktVar, new pkt(Integer.TYPE)) && !plb.d(pktVar, new pkt(Long.TYPE)) && !plb.d(pktVar, new pkt(Float.TYPE)) && !plb.d(pktVar, new pkt(Double.TYPE)) && !plb.d(pktVar, new pkt(String.class)) && !plb.d(pktVar, new pkt(Boolean[].class)) && !plb.d(pktVar, new pkt(Byte[].class)) && !plb.d(pktVar, new pkt(Integer[].class)) && !plb.d(pktVar, new pkt(Long[].class)) && !plb.d(pktVar, new pkt(Float[].class)) && !plb.d(pktVar, new pkt(Double[].class)) && !plb.d(pktVar, new pkt(String[].class))) {
                    int i2 = 0;
                    if (plb.d(pktVar, new pkt(boolean[].class))) {
                        boolean[] zArr = (boolean[]) value;
                        int length = zArr.length;
                        String str2 = eyo.a;
                        objArr = new Boolean[length];
                        while (i2 < length) {
                            objArr[i2] = Boolean.valueOf(zArr[i2]);
                            i2++;
                        }
                    } else if (plb.d(pktVar, new pkt(byte[].class))) {
                        byte[] bArr = (byte[]) value;
                        int length2 = bArr.length;
                        String str3 = eyo.a;
                        objArr = new Byte[length2];
                        while (i2 < length2) {
                            objArr[i2] = Byte.valueOf(bArr[i2]);
                            i2++;
                        }
                    } else if (plb.d(pktVar, new pkt(int[].class))) {
                        int[] iArr = (int[]) value;
                        int length3 = iArr.length;
                        String str4 = eyo.a;
                        objArr = new Integer[length3];
                        while (i2 < length3) {
                            objArr[i2] = Integer.valueOf(iArr[i2]);
                            i2++;
                        }
                    } else if (plb.d(pktVar, new pkt(long[].class))) {
                        long[] jArr = (long[]) value;
                        int length4 = jArr.length;
                        String str5 = eyo.a;
                        objArr = new Long[length4];
                        while (i2 < length4) {
                            objArr[i2] = Long.valueOf(jArr[i2]);
                            i2++;
                        }
                    } else if (plb.d(pktVar, new pkt(float[].class))) {
                        float[] fArr = (float[]) value;
                        int length5 = fArr.length;
                        String str6 = eyo.a;
                        objArr = new Float[length5];
                        while (i2 < length5) {
                            objArr[i2] = Float.valueOf(fArr[i2]);
                            i2++;
                        }
                    } else {
                        if (!plb.d(pktVar, new pkt(double[].class))) {
                            throw new IllegalArgumentException("Key " + str + " has invalid type " + pktVar);
                        }
                        double[] dArr = (double[]) value;
                        int length6 = dArr.length;
                        String str7 = eyo.a;
                        objArr = new Double[length6];
                        while (i2 < length6) {
                            objArr[i2] = Double.valueOf(dArr[i2]);
                            i2++;
                        }
                    }
                    value = objArr;
                }
            }
            r2.put(str, value);
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map] */
    public final void k(String str, Object obj) {
        this.a.put(str, obj);
    }

    public final void l(String str, long j) {
        k(str, Long.valueOf(j));
    }

    public final void m(String str, boolean z) {
        k(str, Boolean.valueOf(z));
    }

    public final void n(String str, float f) {
        k(str, Float.valueOf(f));
    }

    public final void o(String str, int i) {
        k(str, Integer.valueOf(i));
    }

    public final void q(int i, itu ituVar) {
        ((lpl) this.a).as(i, ituVar);
    }

    public final void r(long j, isj isjVar) {
        isjVar.getClass();
        ((lpl) this.a).as(316077, isk.h(j, isjVar));
    }

    public final void s(isj isjVar) {
        itu i;
        isjVar.getClass();
        i = isk.i(isjVar, phj.a);
        ((lpl) this.a).as(320577, i);
    }

    public final void t(ofn ofnVar, ofo ofoVar, isj isjVar) {
        ofnVar.getClass();
        ofoVar.getClass();
        isjVar.getClass();
        nzb k = ofq.a.k();
        k.getClass();
        k.s();
        ofq ofqVar = (ofq) k.b;
        ofqVar.c = ofnVar.a();
        ofqVar.b |= 1;
        k.s();
        ofq ofqVar2 = (ofq) k.b;
        ofqVar2.d = ofoVar.a();
        ofqVar2.b |= 2;
        nzh p = k.p();
        p.getClass();
        nzb k2 = oes.a.k();
        k2.getClass();
        otr.I(isk.a(isjVar), k2);
        nzb k3 = ofr.a.k();
        k3.getClass();
        k3.s();
        ofr ofrVar = (ofr) k3.b;
        ofrVar.c = (ofq) p;
        ofrVar.b = 1;
        otr.G(mhp.aP(k3), k2);
        ((lpl) this.a).as(316079, new itu(oes.i, otr.F(k2)));
    }

    public final void u(isj isjVar, List list) {
        isjVar.getClass();
        list.getClass();
        ((lpl) this.a).as(320575, isk.i(isjVar, list));
    }

    public final void v(isj isjVar, List list) {
        isjVar.getClass();
        list.getClass();
        ((lpl) this.a).as(316080, isk.i(isjVar, list));
    }

    public final void w(isj isjVar, List list) {
        isjVar.getClass();
        list.getClass();
        ((lpl) this.a).as(342117, isk.i(isjVar, list));
    }

    public final void x(ofy ofyVar, isj isjVar, Long l, List list) {
        ofyVar.getClass();
        isjVar.getClass();
        list.getClass();
        nzb k = ofv.a.k();
        k.getClass();
        k.s();
        ofv ofvVar = (ofv) k.b;
        ofvVar.c = mhp.ak(3);
        ofvVar.b |= 1;
        k.s();
        ofv ofvVar2 = (ofv) k.b;
        ofvVar2.d = ofyVar.a();
        ofvVar2.b |= 2;
        if (l != null) {
            long longValue = l.longValue();
            k.s();
            ofv ofvVar3 = (ofv) k.b;
            ofvVar3.b |= 4;
            ofvVar3.e = longValue;
        }
        Object obj = this.a;
        nzh p = k.p();
        p.getClass();
        nzb k2 = oes.a.k();
        k2.getClass();
        nzb k3 = ofw.a.k();
        k3.getClass();
        k3.s();
        ofw ofwVar = (ofw) k3.b;
        ofwVar.c = (ofv) p;
        ofwVar.b = 2;
        otr.H(mhp.aO(k3), k2);
        otr.I(isk.a(isjVar), k2);
        otr.L(k2);
        otr.K(list, k2);
        ((lpl) obj).as(320580, new itu(oes.i, otr.F(k2)));
    }

    public final void y(int i, isj isjVar, List list) {
        isjVar.getClass();
        list.getClass();
        nzb k = ofp.a.k();
        k.getClass();
        k.s();
        ofp ofpVar = (ofp) k.b;
        ofpVar.c = mhp.aj(i);
        ofpVar.b |= 1;
        nzh p = k.p();
        p.getClass();
        nzb k2 = oes.a.k();
        k2.getClass();
        otr.I(isk.a(isjVar), k2);
        nzb k3 = ofr.a.k();
        k3.getClass();
        k3.s();
        ofr ofrVar = (ofr) k3.b;
        ofrVar.c = (ofp) p;
        ofrVar.b = 2;
        otr.G(mhp.aP(k3), k2);
        otr.L(k2);
        otr.K(list, k2);
        ((lpl) this.a).as(320576, new itu(oes.i, otr.F(k2)));
    }

    public final void z(Duration duration, int i, isj isjVar, Integer num, List list) {
        duration.getClass();
        isjVar.getClass();
        list.getClass();
        nzb k = ofs.a.k();
        k.getClass();
        k.s();
        ofs ofsVar = (ofs) k.b;
        ofsVar.c = mhp.ak(3);
        ofsVar.b |= 1;
        k.s();
        ofs ofsVar2 = (ofs) k.b;
        ofsVar2.d = mhp.aj(i);
        ofsVar2.b |= 2;
        if (num != null) {
            int intValue = num.intValue();
            k.s();
            ofs ofsVar3 = (ofs) k.b;
            ofsVar3.b |= 4;
            ofsVar3.e = intValue;
        }
        Object obj = this.a;
        nzh p = k.p();
        p.getClass();
        nzb k2 = oes.a.k();
        k2.getClass();
        nzb k3 = ofw.a.k();
        k3.getClass();
        k3.s();
        ofw ofwVar = (ofw) k3.b;
        ofwVar.c = (ofs) p;
        ofwVar.b = 3;
        otr.H(mhp.aO(k3), k2);
        otr.I(isk.a(isjVar), k2);
        otr.L(k2);
        otr.K(list, k2);
        ((lpl) obj).as(320594, new itu(oes.i, otr.F(k2)));
    }

    public ejm(TextView textView) {
        this.a = new egq(textView);
    }

    public ejm(Object obj, byte[] bArr) {
        this.a = obj;
    }

    public ejm(Object obj, char[] cArr) {
        this.a = obj;
    }

    public ejm(qpy qpyVar, qpy qpyVar2, Object obj) {
        this.a = new qou(qpyVar, qpyVar2, obj);
    }

    public ejm(byte[] bArr, byte[] bArr2, byte[] bArr3, char[] cArr) {
        this.a = "tiktok_sync_reduce_jitter";
    }

    public ejm(int i) {
        this.a = puy.a(new int[i]);
    }

    public ejm(mjc mjcVar, mjc mjcVar2) {
        this.a = mjcVar;
        ((Boolean) mjcVar2.d(Boolean.FALSE)).booleanValue();
    }

    public ejm(byte[] bArr) {
        this.a = new AtomicReference(null);
    }

    public ejm(char[] cArr) {
        this.a = new ArrayList();
    }

    public ejm(char[] cArr, byte[] bArr, char[] cArr2) {
        this.a = DesugarCollections.synchronizedSet(new HashSet());
    }

    public ejm(short[] sArr, byte[] bArr) {
        this.a = new gcl();
    }

    public ejm() {
        this.a = new hrw((java.util.Map) phk.a, (byte[]) null);
    }

    public ejm(String str, byte[] bArr, byte[] bArr2) {
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = new ArrayList();
        sb.append(str);
        this.a = kte.v(sb, arrayList);
    }

    public ejm(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        this.a = new HashMap();
    }

    public /* synthetic */ ejm(byte[] bArr, byte[] bArr2, short[] sArr) {
        this.a = new lnw(5L, TimeUnit.MINUTES);
    }

    public ejm(int[] iArr) {
        this.a = new LinkedHashMap();
    }

    public ejm(fdv fdvVar) {
        fdvVar.getClass();
        this.a = fdvVar;
    }

    public ejm(java.util.Map map) {
        this.a = new hrw(map, (byte[]) null);
    }

    public ejm(mjc mjcVar, byte[] bArr) {
        mjcVar.getClass();
        this.a = mjcVar;
    }

    public ejm(char[] cArr, byte[] bArr, byte[] bArr2) {
        char[] cArr2 = gik.a;
        this.a = new ArrayDeque(0);
    }

    public ejm(ad adVar, pis pisVar) {
        adVar.getClass();
        pisVar.getClass();
        this.a = pisVar;
    }

    public ejm(Context context, byte[] bArr) {
        this.a = new gbd(context);
    }

    public ejm(Object obj) {
        this.a = new WeakReference(obj);
    }

    public ejm(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        this.a = new ArrayList();
    }

    public ejm(int[] iArr, byte[] bArr) {
        this.a = new LinkedHashMap();
    }

    public ejm(short[] sArr) {
        this.a = new AtomicInteger(0);
    }

    public ejm(ndx ndxVar) {
        kmn.c();
        ndxVar.getClass();
        this.a = ndxVar;
    }

    public ejm(char[] cArr, byte[] bArr) {
        this.a = new ArrayList();
    }

    public ejm(byte[] bArr, byte[] bArr2) {
        this.a = new ArrayList();
    }

    public ejm(Set set, byte[] bArr) {
        set.getClass();
        this.a = set;
    }

    public ejm(boolean[] zArr) {
        this.a = new ArrayList();
    }

    public ejm(ipa ipaVar) {
        ipaVar.getClass();
        this.a = new AtomicReference();
    }

    public ejm(java.util.Map map, lsx lsxVar) {
        this.a = new AtomicReference(new lsq(map, lsxVar, false));
    }

    public ejm(char[] cArr, char[] cArr2) {
        this.a = new HashMap();
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, java.util.Map] */
    public ejm(ejm ejmVar) {
        this.a = DesugarCollections.unmodifiableMap(new HashMap((java.util.Map) ejmVar.a));
    }

    public ejm(short[] sArr, char[] cArr) {
        Set m = mwd.m();
        m.getClass();
        this.a = m;
    }

    public ejm(mjc mjcVar) {
        this.a = (inh) mjcVar.e();
    }

    public ejm(ogj ogjVar) {
        ogjVar.getClass();
        this.a = ogjVar;
    }

    public ejm(byte[] bArr, byte[] bArr2, char[] cArr) {
        this.a = new HashMap();
    }

    public ejm(char[] cArr, short[] sArr) {
        this.a = new ConcurrentHashMap();
        ah(new iph("Main", 1, true, ipj.a)).d(Process.myPid());
    }

    public ejm(pga pgaVar, pga pgaVar2) {
        pgaVar.getClass();
        this.a = pgaVar;
        new LinkedHashMap();
    }

    public ejm(byte[] bArr, char[] cArr) {
        this.a = new ArrayDeque();
    }

    public ejm(mfd mfdVar, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        mfdVar.getClass();
        this.a = mfdVar;
    }

    public ejm(Context context, short[] sArr) {
        this.a = context.getApplicationContext();
    }

    public ejm(char[] cArr, int[] iArr) {
        this.a = new tu(0);
    }

    private ejm(nzb nzbVar) {
        mwd.aI(((mzv) nzbVar.b).d != 0, "VeIdentifier must be non-zero");
        this.a = nzbVar;
    }

    public ejm(byte[] bArr, int[] iArr) {
        this.a = new pyp();
    }

    public ejm(byte[][] bArr) {
        this.a = new ArrayList();
    }

    public ejm(int i, byte[] bArr) {
        nzd nzdVar = (nzd) itx.a.k();
        this.a = nzdVar;
        nzdVar.s();
        itx itxVar = (itx) nzdVar.b;
        itxVar.c = i - 1;
        itxVar.b |= 1;
    }

    public ejm(oqn oqnVar) {
        oqnVar.getClass();
        this.a = oqnVar;
    }

    public ejm(qnl qnlVar) {
        byte[] bArr = qom.a;
        this.a = qnlVar;
        qnlVar.a = this;
    }

    public ejm(ejm ejmVar, byte[] bArr) {
        this.a = ejmVar;
        Collections.newSetFromMap(new ConcurrentHashMap()).getClass();
    }

    public ejm(oo ooVar) {
        ooVar.getClass();
        this.a = ooVar;
        ooVar.b.getClass();
    }

    public ejm(byte[] bArr, short[] sArr) {
        this.a = new rq();
    }

    public ejm(float[] fArr) {
        this.a = new rq();
    }

    public ejm(Context context, boolean z) {
        this.a = new lva(context, z);
    }

    public ejm(Context context, jzd jzdVar) {
        this.a = jzdVar;
        Application application = (Application) context;
        application.registerActivityLifecycleCallbacks(jzdVar.a);
        application.registerComponentCallbacks(jzdVar.a);
        if (jzdVar.b == null) {
            jzdVar.b = new jzb();
            View.registerCalledFromWrongThreadListener(jzdVar.b);
        }
    }

    public ejm(Context context, byte[] bArr, byte[] bArr2) {
        this.a = mwd.aF(new kac(context, 0));
    }

    public ejm(mjp mjpVar, kgz kgzVar) {
        mwd.aF(mjpVar);
        this.a = kgzVar;
    }

    public ejm(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        this.a = new AtomicInteger();
    }
}
