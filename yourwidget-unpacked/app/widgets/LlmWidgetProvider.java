package com.google.android.apps.ai.llmwidgets.widgets;

import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.widget.Toast;
import com.google.android.apps.yourwidget.R;
import defpackage.ejm;
import defpackage.fnm;
import defpackage.gmc;
import defpackage.gmd;
import defpackage.gnt;
import defpackage.gpa;
import defpackage.hio;
import defpackage.hir;
import defpackage.hjj;
import defpackage.hlr;
import defpackage.hlx;
import defpackage.hlz;
import defpackage.hma;
import defpackage.hmb;
import defpackage.hmj;
import defpackage.hmk;
import defpackage.hml;
import defpackage.hmo;
import defpackage.hmq;
import defpackage.hmv;
import defpackage.isk;
import defpackage.itu;
import defpackage.kwq;
import defpackage.ldi;
import defpackage.ljx;
import defpackage.lpl;
import defpackage.mdx;
import defpackage.mhp;
import defpackage.msx;
import defpackage.mta;
import defpackage.nyi;
import defpackage.nzb;
import defpackage.nzh;
import defpackage.obc;
import defpackage.occ;
import defpackage.oes;
import defpackage.oft;
import defpackage.ofw;
import defpackage.ofx;
import defpackage.otr;
import defpackage.pbt;
import defpackage.pfy;
import defpackage.pgt;
import defpackage.pio;
import defpackage.piv;
import defpackage.pla;
import defpackage.plb;
import defpackage.poy;
import j$.util.DesugarCollections;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class LlmWidgetProvider extends AppWidgetProvider {
    public static final mta a = mta.h("com/google/android/apps/ai/llmwidgets/widgets/LlmWidgetProvider");

    private static final hmq i(gpa gpaVar) {
        if (gpaVar == null) {
            return null;
        }
        String str = gpaVar.l;
        str.getClass();
        if (str.length() <= 0) {
            str = null;
        }
        if (str != null && !gpaVar.j.s()) {
            nzb k = gmd.a.k();
            k.getClass();
            fnm.ac(gmc.UNKNOWN, k);
            fnm.ae(str, k);
            return new hml(str, fnm.ab(k));
        }
        String str2 = gpaVar.r;
        str2.getClass();
        if (str2.length() <= 0) {
            str2 = null;
        }
        if (str2 == null) {
            return null;
        }
        String str3 = gpaVar.t;
        str3.getClass();
        return new hmo(str2, str3.length() > 0 ? str3 : null);
    }

    private static final void j(Context context, int i, hmv hmvVar, ldi ldiVar, boolean z, ofx ofxVar) {
        hir hirVar = (hir) kwq.x(context, hir.class, ldiVar);
        ljx j = hirVar.j();
        hirVar.t();
        hmvVar.c(context, j, i, null, null, z, null, lpl.ap(), ofxVar);
    }

    private static final Object k(Context context, int i, gpa gpaVar, hmv hmvVar, AppWidgetManager appWidgetManager, hmq hmqVar, boolean z, pio pioVar) {
        if (gpaVar == null || gpaVar.f.s()) {
            new Integer(i);
            hmvVar.a(context, i, hmqVar, appWidgetManager);
            return pgt.a;
        }
        nyi nyiVar = gpaVar.f;
        nyiVar.getClass();
        obc b = z ? occ.b(gpaVar.n) : occ.a;
        b.getClass();
        Map unmodifiableMap = DesugarCollections.unmodifiableMap(gpaVar.h);
        unmodifiableMap.getClass();
        gnt gntVar = gpaVar.i;
        if (gntVar == null) {
            gntVar = gnt.a;
        }
        gntVar.getClass();
        Object b2 = hmvVar.b(context, i, nyiVar, b, unmodifiableMap, appWidgetManager, pioVar);
        return b2 != piv.a ? pgt.a : b2;
    }

    private static final void l(Context context, ldi ldiVar, long j, int i, Long l) {
        ejm q = ((hlr) kwq.x(context, hlr.class, ldiVar)).q();
        nzb k = oft.a.k();
        k.getClass();
        k.s();
        oft oftVar = (oft) k.b;
        oftVar.c = i - 2;
        oftVar.b |= 1;
        if (l != null) {
            long longValue = l.longValue();
            k.s();
            oft oftVar2 = (oft) k.b;
            oftVar2.b |= 2;
            oftVar2.d = longValue;
        }
        Object obj = q.a;
        nzh p = k.p();
        p.getClass();
        nzb k2 = oes.a.k();
        k2.getClass();
        otr.J(j, k2);
        nzb k3 = ofw.a.k();
        k3.getClass();
        k3.s();
        ofw ofwVar = (ofw) k3.b;
        ofwVar.c = (oft) p;
        ofwVar.b = 4;
        otr.H(mhp.aO(k3), k2);
        otr.I(isk.b(null), k2);
        ((lpl) obj).as(321589, new itu(oes.i, otr.F(k2)));
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|(1:(2:10|11)(2:17|18))(4:19|(2:21|(1:23))|13|14)|12|13|14))|26|6|7|(0)(0)|12|13|14) */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0066, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0067, code lost:
    
        ((defpackage.msx) ((defpackage.msx) com.google.android.apps.ai.llmwidgets.widgets.LlmWidgetProvider.a.c()).h(r4).i("com/google/android/apps/ai/llmwidgets/widgets/LlmWidgetProvider", "mergeStagedAccountMap", 350, "LlmWidgetProvider.kt")).t("%s Failed to merge staged restored WidgetAccountMap", "[LlmWidgetProvider] ");
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(android.content.Context r5, defpackage.hjh r6, defpackage.pio r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof defpackage.hly
            if (r0 == 0) goto L13
            r0 = r7
            hly r0 = (defpackage.hly) r0
            int r1 = r0.d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.d = r1
            goto L18
        L13:
            hly r0 = new hly
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r4 = r0.b
            piv r7 = defpackage.piv.a
            int r1 = r0.d
            r2 = 1
            if (r1 == 0) goto L31
            if (r1 != r2) goto L29
            java.lang.Object r5 = r0.a
            defpackage.pbt.bl(r4)     // Catch: java.lang.Throwable -> L66
            goto L60
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            defpackage.pbt.bl(r4)
            java.io.File r4 = r5.getFilesDir()
            r4.getClass()
            java.lang.String r5 = "staged_restored_account_map.pb"
            java.io.File r5 = defpackage.pkv.G(r4, r5)
            boolean r4 = r5.exists()
            if (r4 == 0) goto L88
            byte[] r4 = defpackage.pkv.F(r5)     // Catch: java.lang.Throwable -> L66
            hjq r1 = defpackage.hjq.a     // Catch: java.lang.Throwable -> L66
            nzh r4 = defpackage.nzh.q(r1, r4)     // Catch: java.lang.Throwable -> L66
            hjq r4 = (defpackage.hjq) r4     // Catch: java.lang.Throwable -> L66
            r4.getClass()     // Catch: java.lang.Throwable -> L66
            r0.a = r5     // Catch: java.lang.Throwable -> L66
            r0.d = r2     // Catch: java.lang.Throwable -> L66
            java.lang.Object r4 = r6.g(r4, r0)     // Catch: java.lang.Throwable -> L66
            if (r4 == r7) goto L8a
        L60:
            java.io.File r5 = (java.io.File) r5     // Catch: java.lang.Throwable -> L66
            r5.delete()     // Catch: java.lang.Throwable -> L66
            goto L88
        L66:
            r4 = move-exception
            mta r5 = com.google.android.apps.ai.llmwidgets.widgets.LlmWidgetProvider.a
            mto r5 = r5.c()
            msx r5 = (defpackage.msx) r5
            mto r4 = r5.h(r4)
            r5 = 350(0x15e, float:4.9E-43)
            java.lang.String r6 = "LlmWidgetProvider.kt"
            java.lang.String r7 = "com/google/android/apps/ai/llmwidgets/widgets/LlmWidgetProvider"
            java.lang.String r0 = "mergeStagedAccountMap"
            mto r4 = r4.i(r7, r0, r5, r6)
            msx r4 = (defpackage.msx) r4
            java.lang.String r5 = "%s Failed to merge staged restored WidgetAccountMap"
            java.lang.String r6 = "[LlmWidgetProvider] "
            r4.t(r5, r6)
        L88:
            pgt r7 = defpackage.pgt.a
        L8a:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.apps.ai.llmwidgets.widgets.LlmWidgetProvider.a(android.content.Context, hjh, pio):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(android.content.Context r17, int r18, defpackage.ldi r19, defpackage.gpa r20, defpackage.hmj r21, defpackage.hmv r22, android.appwidget.AppWidgetManager r23, defpackage.ofx r24, defpackage.pio r25) {
        /*
            Method dump skipped, instructions count: 390
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.apps.ai.llmwidgets.widgets.LlmWidgetProvider.b(android.content.Context, int, ldi, gpa, hmj, hmv, android.appwidget.AppWidgetManager, ofx, pio):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0227, code lost:
    
        if (defpackage.hob.d(r20, (android.content.Context) r6, r2, r5, r7, r10, r4) == r0) goto L46;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(android.content.Context r26, int r27, defpackage.ldi r28, int r29, defpackage.hmj r30, defpackage.pio r31) {
        /*
            Method dump skipped, instructions count: 642
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.apps.ai.llmwidgets.widgets.LlmWidgetProvider.c(android.content.Context, int, ldi, int, hmj, pio):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:0|1|(2:3|(4:5|6|7|8))|81|6|7|8|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0234, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0235, code lost:
    
        r3 = r4;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x01de A[Catch: Exception -> 0x0232, TryCatch #3 {Exception -> 0x0232, blocks: (B:14:0x0044, B:16:0x01c3, B:18:0x01cb, B:20:0x01d3, B:22:0x01de, B:24:0x01f5, B:25:0x0213), top: B:13:0x0044 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:51:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:74:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(android.content.Context r18, int r19, defpackage.hmj r20, defpackage.pio r21) {
        /*
            Method dump skipped, instructions count: 614
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.apps.ai.llmwidgets.widgets.LlmWidgetProvider.d(android.content.Context, int, hmj, pio):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:114|(3:31|32|(1:33))|(1:(15:36|37|38|39|40|41|42|43|44|45|(4:47|48|49|(1:53))(1:62)|(1:61)|(1:60)|20|26))(1:(7:86|87|88|(1:90)|79|13|14))|72|73|74|75|76|(1:78)|79|13|14) */
    /* JADX WARN: Can't wrap try/catch for region: R(8:0|1|(2:3|(4:5|6|7|8))|200|6|7|8|(2:(0)|(1:193))) */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x01fb, code lost:
    
        if (r0 != defpackage.piv.a) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x0066, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:199:0x0067, code lost:
    
        r18 = "performUpdate";
        r17 = "LlmWidgetProvider.kt";
        r10 = "[LlmWidgetProvider] ";
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x03cf, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x03d0, code lost:
    
        r4 = r23;
        r8 = r24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x03dd, code lost:
    
        r10 = r29;
        r2 = r4;
        r3 = r6;
        r5 = r8;
        r6 = r12;
        r7 = r14;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0476  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:149:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:150:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:158:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0427  */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x044e  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x03ce A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002e  */
    /* JADX WARN: Type inference failed for: r10v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r22v0, types: [com.google.android.apps.ai.llmwidgets.widgets.LlmWidgetProvider] */
    /* JADX WARN: Type inference failed for: r29v0, types: [pio] */
    /* JADX WARN: Type inference failed for: r29v10 */
    /* JADX WARN: Type inference failed for: r29v4 */
    /* JADX WARN: Type inference failed for: r29v5 */
    /* JADX WARN: Type inference failed for: r29v6 */
    /* JADX WARN: Type inference failed for: r29v7 */
    /* JADX WARN: Type inference failed for: r29v8 */
    /* JADX WARN: Type inference failed for: r29v9 */
    /* JADX WARN: Type inference failed for: r2v0, types: [com.google.android.apps.ai.llmwidgets.widgets.LlmWidgetProvider] */
    /* JADX WARN: Type inference failed for: r2v42, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v32, types: [gpa, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v34 */
    /* JADX WARN: Type inference failed for: r3v41 */
    /* JADX WARN: Type inference failed for: r3v43 */
    /* JADX WARN: Type inference failed for: r3v44 */
    /* JADX WARN: Type inference failed for: r3v45 */
    /* JADX WARN: Type inference failed for: r3v47, types: [gpa] */
    /* JADX WARN: Type inference failed for: r6v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference failed for: r7v28, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v30 */
    /* JADX WARN: Type inference failed for: r7v31 */
    /* JADX WARN: Type inference failed for: r7v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v21, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(android.content.Context r23, android.appwidget.AppWidgetManager r24, int r25, defpackage.hmj r26, boolean r27, defpackage.ofx r28, defpackage.pio r29) {
        /*
            Method dump skipped, instructions count: 1276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.apps.ai.llmwidgets.widgets.LlmWidgetProvider.e(android.content.Context, android.appwidget.AppWidgetManager, int, hmj, boolean, ofx, pio):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:0|1|(2:3|(4:5|6|7|8))|62|6|7|8) */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0179, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x017a, code lost:
    
        ((defpackage.msx) ((defpackage.msx) com.google.android.apps.ai.llmwidgets.widgets.LlmWidgetProvider.a.c()).h(r0).i("com/google/android/apps/ai/llmwidgets/widgets/LlmWidgetProvider", "processWidgetRestore", 329, "LlmWidgetProvider.kt")).t("%s Direct layout restore failed", "[LlmWidgetProvider] ");
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0154 A[Catch: all -> 0x0179, TRY_LEAVE, TryCatch #0 {all -> 0x0179, blocks: (B:16:0x003c, B:18:0x014e, B:20:0x0154, B:31:0x004a, B:32:0x0148, B:35:0x012f), top: B:7:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:47:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00bf A[LOOP:1: B:50:0x00bd->B:51:0x00bf, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* JADX WARN: Type inference failed for: r10v0, types: [com.google.android.apps.ai.llmwidgets.widgets.LlmWidgetProvider] */
    /* JADX WARN: Type inference failed for: r12v0, types: [hmj, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v16, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v2, types: [hjh] */
    /* JADX WARN: Type inference failed for: r12v20, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v23 */
    /* JADX WARN: Type inference failed for: r12v24 */
    /* JADX WARN: Type inference failed for: r13v0, types: [int[], java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v19, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v2, types: [hmj] */
    /* JADX WARN: Type inference failed for: r13v20, types: [hmj, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v22 */
    /* JADX WARN: Type inference failed for: r13v23 */
    /* JADX WARN: Type inference failed for: r14v0, types: [int[], java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v19 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v20 */
    /* JADX WARN: Type inference failed for: r14v25 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v8, types: [hmj, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object f(android.content.Context r11, defpackage.hmj r12, int[] r13, int[] r14, defpackage.pio r15) {
        /*
            Method dump skipped, instructions count: 454
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.apps.ai.llmwidgets.widgets.LlmWidgetProvider.f(android.content.Context, hmj, int[], int[], pio):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|(1:(1:(1:(7:12|13|14|(4:17|(3:22|23|(1:28)(2:25|26))|29|15)|32|33|34)(2:36|37))(9:38|39|40|41|14|(1:15)|32|33|34))(1:42))(2:48|(1:50))|43|44|(7:46|41|14|(1:15)|32|33|34)(1:47)))|53|6|7|(0)(0)|43|44|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00da, code lost:
    
        r5 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00db, code lost:
    
        ((defpackage.msx) ((defpackage.msx) com.google.android.apps.ai.llmwidgets.widgets.LlmWidgetProvider.a.c()).h(r5).i("com/google/android/apps/ai/llmwidgets/widgets/LlmWidgetProvider", "syncAndRestoreAccounts", 390, "LlmWidgetProvider.kt")).t("%s Failed to trigger account sync or enable accounts during restore.", "[LlmWidgetProvider] ");
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00ae A[Catch: all -> 0x00da, TryCatch #0 {all -> 0x00da, blocks: (B:13:0x0033, B:15:0x00a8, B:17:0x00ae, B:20:0x00c3, B:23:0x00c7, B:39:0x0048, B:41:0x009f, B:44:0x0089), top: B:7:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:47:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g(android.content.Context r6, defpackage.hmj r7, defpackage.hjh r8, defpackage.pio r9) {
        /*
            Method dump skipped, instructions count: 255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.apps.ai.llmwidgets.widgets.LlmWidgetProvider.g(android.content.Context, hmj, hjh, pio):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00cc A[LOOP:0: B:12:0x00c6->B:14:0x00cc, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0157 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [hmj] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object h(android.content.Context r18, int[] r19, android.appwidget.AppWidgetManager r20, defpackage.hmj r21, defpackage.pio r22) {
        /*
            Method dump skipped, instructions count: 358
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.apps.ai.llmwidgets.widgets.LlmWidgetProvider.h(android.content.Context, int[], android.appwidget.AppWidgetManager, hmj, pio):java.lang.Object");
    }

    @Override // android.appwidget.AppWidgetProvider
    public final void onDeleted(Context context, int[] iArr) {
        context.getClass();
        iArr.getClass();
        pbt.bh(iArr);
        BroadcastReceiver.PendingResult goAsync = goAsync();
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        hmk hmkVar = (hmk) mhp.aa(applicationContext, hmk.class);
        poy z = hmkVar.z();
        mdx e = hmkVar.p().e("LlmWidgetProvider.onDeleted", 51);
        try {
            pla.j(z, null, 0, new hlz(context, iArr, this, goAsync, null), 3);
            pfy.A(e, null);
        } finally {
        }
    }

    @Override // android.appwidget.AppWidgetProvider, android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        int intExtra;
        mdx e;
        context.getClass();
        intent.getClass();
        hjj.a.a(context);
        super.onReceive(context, intent);
        if (plb.d(intent.getAction(), "android.intent.action.MY_PACKAGE_REPLACED")) {
            AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(context);
            int[] appWidgetIds = appWidgetManager.getAppWidgetIds(new ComponentName(context, (Class<?>) LlmWidgetProvider.class));
            appWidgetIds.getClass();
            if (appWidgetIds.length == 0) {
                return;
            }
            BroadcastReceiver.PendingResult goAsync = goAsync();
            Context applicationContext = context.getApplicationContext();
            applicationContext.getClass();
            hmk hmkVar = (hmk) mhp.aa(applicationContext, hmk.class);
            poy z = hmkVar.z();
            e = hmkVar.p().e("LlmWidgetProvider.onPackageReplaced", 49);
            try {
                pla.j(z, null, 0, new hmb(context, appWidgetIds, this, appWidgetManager, goAsync, null, 1, null), 3);
                pfy.A(e, null);
            } finally {
            }
        } else {
            if (!plb.d(intent.getAction(), "com.google.android.apps.ai.llmwidgets.widgets.ACTION_PINNED_CONFIRM")) {
                if (plb.d(intent.getAction(), "com.google.android.apps.ai.llmwidgets.widgets.ACTION_SHOW_PINNED_SUCCESS_TOAST")) {
                    Toast.makeText(context, R.string.llm_widget_pinned_success, 1).show();
                    return;
                }
                if (!plb.d(intent.getAction(), "com.google.android.apps.ai.llmwidgets.widgets.ACTION_APPWIDGET_REFRESH") || (intExtra = intent.getIntExtra("appWidgetId", 0)) == 0) {
                    return;
                }
                BroadcastReceiver.PendingResult goAsync2 = goAsync();
                Context applicationContext2 = context.getApplicationContext();
                applicationContext2.getClass();
                hmk hmkVar2 = (hmk) mhp.aa(applicationContext2, hmk.class);
                poy z2 = hmkVar2.z();
                e = hmkVar2.p().e("LlmWidgetProvider.onRefresh", 48);
                try {
                    pla.j(z2, null, 0, new hio(context, this, intExtra, goAsync2, (pio) null, 2), 3);
                    pfy.A(e, null);
                    return;
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            }
            int intExtra2 = intent.getIntExtra("appWidgetId", 0);
            if (intExtra2 == 0) {
                return;
            }
            BroadcastReceiver.PendingResult goAsync3 = goAsync();
            Context applicationContext3 = context.getApplicationContext();
            applicationContext3.getClass();
            hmk hmkVar3 = (hmk) mhp.aa(applicationContext3, hmk.class);
            poy z3 = hmkVar3.z();
            e = hmkVar3.p().e("LlmWidgetProvider.onPinnedConfirm", 50);
            try {
                pla.j(z3, null, 0, new hlx(intent, context, this, intExtra2, goAsync3, null), 3);
                pfy.A(e, null);
            } finally {
            }
        }
    }

    @Override // android.appwidget.AppWidgetProvider
    public final void onRestored(Context context, int[] iArr, int[] iArr2) {
        if (iArr != null) {
            pbt.bh(iArr);
        }
        if (iArr2 != null) {
            pbt.bh(iArr2);
        }
        if (context == null || iArr == null || iArr2 == null) {
            return;
        }
        BroadcastReceiver.PendingResult goAsync = goAsync();
        hmj hmjVar = (hmj) mhp.aa(context, hmj.class);
        hmk hmkVar = (hmk) mhp.aa(context, hmk.class);
        poy y = hmkVar.y();
        mdx e = hmkVar.p().e("LlmWidgetProvider.onRestored", 52);
        try {
            pla.j(y, null, 0, new hma(this, context, hmjVar, iArr, iArr2, goAsync, null), 3);
            pfy.A(e, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                pfy.A(e, th);
                throw th2;
            }
        }
    }

    @Override // android.appwidget.AppWidgetProvider
    public final void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] iArr) {
        context.getClass();
        appWidgetManager.getClass();
        iArr.getClass();
        ((msx) a.c().i("com/google/android/apps/ai/llmwidgets/widgets/LlmWidgetProvider", "onUpdate", 61, "LlmWidgetProvider.kt")).v("%s onUpdate called for widget IDs: %s", "[LlmWidgetProvider] ", pbt.bh(iArr));
        BroadcastReceiver.PendingResult goAsync = goAsync();
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        hmk hmkVar = (hmk) mhp.aa(applicationContext, hmk.class);
        poy z = hmkVar.z();
        mdx e = hmkVar.p().e("LlmWidgetProvider.onUpdate", 53);
        try {
            pla.j(z, null, 0, new hmb(context, iArr, this, appWidgetManager, goAsync, null, 0), 3);
            pfy.A(e, null);
        } finally {
        }
    }
}
