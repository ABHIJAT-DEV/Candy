package defpackage;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.content.ClipData;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Size;
import android.webkit.URLUtil;
import android.widget.RemoteViews;
import com.google.android.apps.yourwidget.R;
import j$.time.Duration;
import j$.time.Instant;
import j$.time.ZoneId;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class hns implements hmv {
    public static final Duration a;
    private static final mta d = mta.h("com/google/android/apps/ai/llmwidgets/widgets/impl/LlmWidgetUpdateManagerImpl");
    private static final pmh e;
    public final hjh b;
    public final grq c;
    private final lfr f;
    private final poy g;
    private final hls h;
    private final hno i;
    private final pga j;

    static {
        Duration ofHours = Duration.ofHours(2L);
        ofHours.getClass();
        a = ofHours;
        e = new pmh();
    }

    public hns(ipa ipaVar, hjh hjhVar, lfr lfrVar, poy poyVar, hls hlsVar, grq grqVar, hno hnoVar, pga pgaVar) {
        ipaVar.getClass();
        lfrVar.getClass();
        poyVar.getClass();
        hnoVar.getClass();
        pgaVar.getClass();
        this.b = hjhVar;
        this.f = lfrVar;
        this.g = poyVar;
        this.h = hlsVar;
        this.c = grqVar;
        this.i = hnoVar;
        this.j = pgaVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:109:0x04e3, code lost:
    
        if (r14 != defpackage.gmc.LOGGED_OUT) goto L181;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00e1, code lost:
    
        if (r5.length() != 0) goto L36;
     */
    @Override // defpackage.hmv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ndx a(Context context, int i, hmq hmqVar, AppWidgetManager appWidgetManager) {
        Context context2;
        ndx ndxVar;
        ndx ndxVar2;
        lbs b;
        lbn lbnVar;
        gmc gmcVar;
        gmc gmcVar2;
        String string;
        gmc gmcVar3;
        String str;
        String string2;
        ArrayList arrayList;
        gmc gmcVar4;
        int i2;
        int b2;
        gmc gmcVar5;
        context.getClass();
        appWidgetManager.getClass();
        if (hmqVar instanceof hmp) {
            this.i.a(i);
            context2 = context;
            ndxVar = plb.ag(this.g, pit.a, new hnc(this, i, context2, (pio) null, 2));
        } else {
            context2 = context;
            ndxVar = ndt.a;
        }
        ndx ndxVar3 = ndxVar;
        try {
            float f = context2.getResources().getDisplayMetrics().density;
            hnn a2 = hob.a(i, appWidgetManager);
            Size size = new Size((int) (a2.a * f), (int) (a2.b * f));
            pln plnVar = new pln();
            int width = size.getWidth();
            int height = size.getHeight();
            dxr dxrVar = lcb.a;
            ZoneId.systemDefault().getClass();
            Instant.now().getClass();
            int i3 = brz.a;
            int i4 = dxrVar.a;
            lcs lcsVar = new lcs(width, height, dxrVar, new bsa(i4));
            mco mcoVar = new mco(f, lcsVar);
            if (i4 == 6) {
                ndxVar2 = ndxVar3;
                try {
                    bvr.d(lcsVar.b.a, 0, 34, 1, 6);
                } catch (Throwable th) {
                    th = th;
                    ((msx) ((msx) d.b()).h(th).i("com/google/android/apps/ai/llmwidgets/widgets/impl/LlmWidgetUpdateManagerImpl", "updateWidgetState", 117, "LlmWidgetUpdateManagerImpl.kt")).t("%sAura render failed", "[LlmWidgetUpdateManagerImpl] ");
                    return ndxVar2;
                }
            } else {
                ndxVar2 = ndxVar3;
            }
            lbk lbkVar = new lbk(lcsVar, f, mcoVar);
            if (lcsVar.d == -1) {
                lcsVar.d = lcsVar.b.a.d;
            }
            bsa bsaVar = lcsVar.b;
            int i5 = bsaVar.i();
            bsaVar.b = i5;
            bxa.e(bsaVar.a, i5);
            boolean z = hmqVar instanceof hml;
            if (z || (hmqVar instanceof hmo)) {
                b = new pdx(null).b();
            } else {
                if (hmqVar instanceof hmm) {
                    gmd gmdVar = ((hmm) hmqVar).a;
                    if (gmdVar != null) {
                        gmcVar5 = gmc.b(gmdVar.d);
                        if (gmcVar5 == null) {
                            gmcVar5 = gmc.UNRECOGNIZED;
                        }
                    } else {
                        gmcVar5 = null;
                    }
                    if (gmcVar5 != gmc.LOGGED_OUT) {
                        String str2 = gmdVar != null ? gmdVar.e : null;
                        if (str2 != null) {
                        }
                    }
                    b = new pdx(null).b();
                }
                b = null;
            }
            if (b != null) {
                plnVar.a = Integer.valueOf(b.b);
            } else {
                b = null;
            }
            lci lciVar = lbkVar.d;
            if (hmqVar instanceof hmn) {
                String string3 = context2.getString(R.string.llm_widget_loading_phrase_building);
                string3.getClass();
                String string4 = context2.getString(R.string.llm_widget_loading_phrase_adding_contents);
                string4.getClass();
                String string5 = context2.getString(R.string.llm_widget_loading_phrase_finishing_touches);
                string5.getClass();
                String string6 = context2.getString(R.string.llm_widget_loading_phrase_almost_ready);
                string6.getClass();
                String[] strArr = (String[]) Arrays.copyOf(new String[]{string3, string4, string5, string6}, 4);
                lcs lcsVar2 = lbkVar.a;
                strArr.getClass();
                ArrayList arrayList2 = new ArrayList(strArr.length);
                int i6 = 0;
                while (i6 < strArr.length) {
                    arrayList2.add(new lcn(strArr[i6], lcsVar2));
                    i6++;
                    strArr = strArr;
                }
                lcn[] lcnVarArr = (lcn[]) arrayList2.toArray(new lcn[0]);
                lcq lcqVar = new lcq((lcp[]) Arrays.copyOf(lcnVarArr, lcnVarArr.length), lcsVar2);
                lci a3 = lbkVar.a(12.0f);
                kwq.t(lbkVar, null, a3, a3, a3, a3, new gku(lbkVar, kte.Z(lbkVar.l(lbkVar.b.q(lbkVar.a(80.0f)), new jim(lbkVar, 9)), new lbj(lbkVar, a3, 5, null)), lcqVar, lciVar, 5), 97);
            } else if (hmqVar instanceof hmm) {
                gmd gmdVar2 = ((hmm) hmqVar).a;
                if (gmdVar2 != null) {
                    gmcVar = gmc.b(gmdVar2.d);
                    if (gmcVar == null) {
                        gmcVar = gmc.UNRECOGNIZED;
                    }
                } else {
                    gmcVar = null;
                }
                if (gmcVar == gmc.LOGGED_OUT) {
                    string = context2.getString(R.string.llm_widget_login_to_see_widget_title);
                } else {
                    String str3 = gmdVar2 != null ? gmdVar2.e : null;
                    if (str3 == null || str3.length() == 0) {
                        if (gmdVar2 != null) {
                            gmcVar2 = gmc.b(gmdVar2.d);
                            if (gmcVar2 == null) {
                                gmcVar2 = gmc.UNRECOGNIZED;
                            }
                        } else {
                            gmcVar2 = null;
                        }
                        string = gmcVar2 == gmc.UNAVAILABLE ? context2.getString(R.string.llm_widget_no_internet_title) : context2.getString(R.string.llm_widget_error_rendering_text);
                    } else {
                        string = context2.getString(R.string.llm_widget_account_error_title);
                    }
                }
                string.getClass();
                String str4 = gmdVar2 != null ? gmdVar2.e : null;
                if (str4 == null || str4.length() == 0) {
                    if (gmdVar2 != null) {
                        gmcVar3 = gmc.b(gmdVar2.d);
                        if (gmcVar3 == null) {
                            gmcVar3 = gmc.UNRECOGNIZED;
                        }
                    } else {
                        gmcVar3 = null;
                    }
                    string2 = gmcVar3 == gmc.UNAVAILABLE ? context2.getString(R.string.llm_widget_no_internet_details) : (gmdVar2 == null || (str = gmdVar2.c) == null || str.length() <= 0) ? null : gmdVar2.c;
                } else {
                    string2 = context2.getString(R.string.llm_widget_account_error_details);
                }
                hlv hlvVar = new hlv(string, string2);
                String str5 = hlvVar.a;
                String str6 = hlvVar.b;
                kwq.u(lbkVar, new lbp(lbkVar.e(str5), str6 != null ? lbkVar.e(str6) : null, b, null));
            } else if (z) {
                gmd gmdVar3 = ((hml) hmqVar).a;
                String str7 = gmdVar3 != null ? gmdVar3.c : null;
                String string7 = context2.getString(R.string.llm_widget_quick_question);
                string7.getClass();
                kwq.u(lbkVar, new lbp(lbkVar.e(string7), str7 != null ? lbkVar.e(str7) : null, b, new lbn(b)));
            } else if (hmqVar instanceof hmp) {
                String string8 = context2.getString(R.string.llm_widget_error_rendering_text);
                string8.getClass();
                lcp e2 = lbkVar.e(string8);
                String string9 = context2.getString(R.string.llm_widget_unavailable_details);
                string9.getClass();
                kwq.u(lbkVar, new lbp(e2, lbkVar.e(string9), null, null));
            } else {
                if (!(hmqVar instanceof hmo)) {
                    throw new pgf();
                }
                hmo hmoVar = (hmo) hmqVar;
                String str8 = hmoVar.b;
                if (str8 == null) {
                    str8 = context2.getString(R.string.llm_widget_hows_this);
                    str8.getClass();
                }
                lcp e3 = lbkVar.e(str8);
                lcp e4 = lbkVar.e(hmoVar.a);
                if (b != null) {
                    lbnVar = new lbn(b);
                } else {
                    b = null;
                    lbnVar = null;
                }
                kwq.u(lbkVar, new lbp(e3, e4, b, lbnVar));
            }
            lcsVar.b.b();
            brj brjVar = new brj();
            bsa bsaVar2 = lcsVar.b;
            brjVar.a = new ArrayList();
            bsaVar2.e(brjVar.a, new bzn());
            ArrayList arrayList3 = brjVar.a;
            int size2 = arrayList3.size();
            int i7 = 43;
            int i8 = 0;
            while (i8 < size2) {
                Object obj = (brl) arrayList3.get(i8);
                ArrayList arrayList4 = arrayList3;
                if ((obj instanceof bse) && (b2 = ((bse) obj).b()) < 2097152 && b2 > i7) {
                    i7 = b2;
                }
                i8++;
                arrayList3 = arrayList4;
            }
            int i9 = i7 + 10;
            brjVar.g.clear();
            brjVar.h.clear();
            HashMap hashMap = brjVar.i;
            hashMap.clear();
            ArrayList arrayList5 = brjVar.a;
            int size3 = arrayList5.size();
            int i10 = 0;
            while (i10 < size3) {
                ArrayList arrayList6 = arrayList5;
                brl brlVar = (brl) arrayList5.get(i10);
                int i11 = size3;
                if (brlVar instanceof buo) {
                    buo buoVar = (buo) brlVar;
                    i2 = i10;
                    buoVar.d(13, 0);
                    buoVar.d(12, 0);
                    int i12 = buoVar.a;
                    int i13 = buoVar.b;
                    int i14 = buoVar.c;
                    brjVar.c = buoVar;
                    brjVar.m = buoVar.g;
                } else {
                    i2 = i10;
                }
                if (brlVar instanceof bvy) {
                    bvy bvyVar = (bvy) brlVar;
                    hashMap.put(Integer.valueOf(bvyVar.a), bvyVar.b);
                }
                if (brlVar instanceof bvp) {
                    bvp bvpVar = (bvp) brlVar;
                    brjVar.j.put(Integer.valueOf(bvpVar.a), bvpVar);
                }
                i10 = i2 + 1;
                size3 = i11;
                arrayList5 = arrayList6;
            }
            brjVar.h((short) 15);
            brjVar.h((short) 23);
            brjVar.h((short) 24);
            brjVar.h((short) 30);
            brjVar.i((short) 17);
            brjVar.i((short) 28);
            brjVar.i((short) 18);
            brjVar.i((short) 27);
            brjVar.a = brjVar.b(brjVar.a, true);
            brjVar.e = i9;
            ArrayList arrayList7 = brjVar.a;
            brjVar.d = new bsb();
            brjVar.d(brjVar.a, brjVar.d);
            ecb ecbVar = brjVar.n;
            bzg bzgVar = new bzg(ecbVar, brjVar, new bzo(new HashMap(), brjVar, false), new HashMap(), 0);
            ArrayList arrayList8 = new ArrayList();
            bzgVar.b(arrayList7, arrayList8, ecbVar);
            brjVar.a = brjVar.b(arrayList8, false);
            brjVar.f(brjVar.a, null, null);
            brjVar.l = 0L;
            brjVar.k(brjVar.a, new qhr(brjVar));
            brjVar.f = bsaVar2;
            ArrayList arrayList9 = brjVar.a;
            int size4 = arrayList9.size();
            int i15 = 0;
            while (true) {
                if (i15 >= size4) {
                    break;
                }
                brl brlVar2 = (brl) arrayList9.get(i15);
                i15++;
                if (brlVar2 instanceof bxa) {
                    brjVar.b = (bxa) brlVar2;
                    break;
                }
            }
            bxa bxaVar = brjVar.b;
            if (bxaVar != null) {
                bxaVar.j = brjVar.k;
                bxaVar.h(bxaVar);
            }
            int i16 = 0;
            while (true) {
                int size5 = brjVar.a.size();
                arrayList = brjVar.a;
                if (i16 >= size5) {
                    break;
                }
                brl brlVar3 = (brl) arrayList.get(i16);
                if (brlVar3 instanceof bwp) {
                    brjVar.g((bwp) brlVar3);
                }
                i16++;
            }
            brjVar.e(arrayList);
            bsf bsfVar = new lbi(brjVar, lcsVar.g).a.f.a;
            byte[] bArr = bsfVar.b;
            bArr.getClass();
            byte[] copyOf = Arrays.copyOf(bArr, bsfVar.d);
            copyOf.getClass();
            RemoteViews.DrawInstructions build = new RemoteViews.DrawInstructions.Builder(pbt.d(copyOf)).build();
            build.getClass();
            RemoteViews remoteViews = new RemoteViews(build);
            Object obj2 = plnVar.a;
            if (obj2 != null) {
                int intValue = ((Number) obj2).intValue();
                if (!(hmqVar instanceof hml) && !(hmqVar instanceof hmo)) {
                    boolean z2 = hmqVar instanceof hmm;
                    if (z2) {
                        gmd gmdVar4 = ((hmm) hmqVar).a;
                        if (gmdVar4 != null) {
                            gmcVar4 = gmc.b(gmdVar4.d);
                            if (gmcVar4 == null) {
                                gmcVar4 = gmc.UNRECOGNIZED;
                            }
                        } else {
                            gmcVar4 = null;
                        }
                    }
                    if (z2) {
                        gmd gmdVar5 = ((hmm) hmqVar).a;
                        String str9 = gmdVar5 != null ? gmdVar5.e : null;
                        if (str9 != null && str9.length() != 0) {
                            gmdVar5.getClass();
                            String str10 = gmdVar5.e;
                            str10.getClass();
                            try {
                                Intent parseUri = Intent.parseUri(str10, 1);
                                parseUri.addFlags(268435456);
                                parseUri.setPackage("app.revanced.android.gms");
                                ClipData clipData = klq.a;
                                remoteViews.setOnClickPendingIntent(intValue, PendingIntent.getActivity(context2, i, parseUri, 201326592));
                            } catch (Throwable th2) {
                                ((msx) ((msx) d.c()).h(th2).i("com/google/android/apps/ai/llmwidgets/widgets/impl/LlmWidgetUpdateManagerImpl", "setRecoveryActionOnRemoteView", 449, "LlmWidgetUpdateManagerImpl.kt")).t("%sFailed to set recovery pending intent", "[LlmWidgetUpdateManagerImpl] ");
                            }
                        }
                    }
                }
                Intent intent = new Intent();
                intent.setComponent(new ComponentName(context2, "com.google.android.apps.ai.llmwidgets.widgetconfighome.LlmWidgetConfigActivity"));
                intent.putExtra("appWidgetId", i);
                intent.setFlags(268468224);
                ClipData clipData2 = klq.a;
                remoteViews.setOnClickPendingIntent(intValue, PendingIntent.getActivity(context2, i, intent, 201326592));
            }
            appWidgetManager.updateAppWidget(i, remoteViews);
        } catch (Throwable th3) {
            th = th3;
            ndxVar2 = ndxVar3;
        }
        return ndxVar2;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(19:0|1|(2:3|(15:5|6|7|(4:(1:(17:11|12|13|14|15|16|(10:18|19|20|21|(5:24|25|26|(4:28|(1:(2:31|(3:33|(3:35|(2:44|45)(1:37)|38)|53)(3:54|(1:56)(1:58)|57))(1:59))(3:(1:61)(1:73)|62|(2:72|53)(3:66|(1:70)|71))|(2:40|41)(1:43)|42)(3:74|75|76)|22)|80|81|(7:83|84|85|86|87|88|89)|50|51)|99|19|20|21|(1:22)|80|81|(0)|50|51)(2:107|108))(4:109|110|111|112)|49|50|51)(4:127|128|129|(13:134|(3:137|(8:139|140|141|142|143|144|145|(1:147))(1:152)|135)|153|154|115|20|21|(1:22)|80|81|(0)|50|51)(9:133|20|21|(1:22)|80|81|(0)|50|51))|113|(3:116|117|(14:119|15|16|(0)|99|19|20|21|(1:22)|80|81|(0)|50|51)(1:120))|115|20|21|(1:22)|80|81|(0)|50|51))|158|6|7|(0)(0)|113|(0)|115|20|21|(1:22)|80|81|(0)|50|51|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x0146, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0309, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x030a, code lost:
    
        r3 = r2;
        r17 = r12;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:0x00f4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0118 A[Catch: Exception -> 0x011d, all -> 0x0146, TRY_LEAVE, TryCatch #4 {all -> 0x0146, blocks: (B:16:0x0114, B:18:0x0118, B:101:0x0124, B:113:0x00ed, B:117:0x00f4, B:145:0x00df), top: B:7:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x016a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x02da A[Catch: all -> 0x0306, TRY_LEAVE, TryCatch #3 {all -> 0x0306, blocks: (B:45:0x01a5, B:38:0x01ac, B:40:0x02ae, B:37:0x01aa, B:56:0x01de, B:57:0x01e5, B:58:0x01e3, B:59:0x021d, B:61:0x023f, B:62:0x0246, B:64:0x0253, B:66:0x0259, B:68:0x026e, B:70:0x0274, B:71:0x0279, B:72:0x028d, B:73:0x0244, B:76:0x02bf, B:81:0x02c4, B:83:0x02da), top: B:44:0x01a5 }] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002e  */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v5, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r12v35, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v38, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r15v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v27, types: [android.content.Intent, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v30, types: [android.app.PendingIntent] */
    /* JADX WARN: Type inference failed for: r3v45, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v48 */
    /* JADX WARN: Type inference failed for: r3v49 */
    /* JADX WARN: Type inference failed for: r3v50 */
    /* JADX WARN: Type inference failed for: r3v51 */
    /* JADX WARN: Type inference failed for: r5v13, types: [pis] */
    /* JADX WARN: Type inference failed for: r5v22, types: [android.widget.RemoteViews] */
    @Override // defpackage.hmv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Context context, int i, nyi nyiVar, obc obcVar, Map map, AppWidgetManager appWidgetManager, pio pioVar) {
        hnr hnrVar;
        int i2;
        AppWidgetManager appWidgetManager2;
        Context context2;
        Object remoteViews;
        Collection values;
        obc obcVar2;
        Map map2;
        Throwable th;
        ?? r10;
        ldi ldiVar;
        obc obcVar3;
        ?? r13;
        ldi ldiVar2;
        Map map3;
        Object obj;
        int i3;
        Context context3;
        Iterator it;
        ?? r3;
        gnr gnrVar;
        Map map4;
        lfq lfqVar;
        hns hnsVar = this;
        int i4 = i;
        if (pioVar instanceof hnr) {
            hnrVar = (hnr) pioVar;
            int i5 = hnrVar.h;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                hnrVar.h = i5 - Integer.MIN_VALUE;
                Object obj2 = hnrVar.f;
                piv pivVar = piv.a;
                i2 = hnrVar.h;
                if (i2 != 0) {
                    pbt.bl(obj2);
                    try {
                        RemoteViews.DrawInstructions build = new RemoteViews.DrawInstructions.Builder(pbt.d(nyiVar.t())).build();
                        build.getClass();
                        remoteViews = new RemoteViews(build);
                        values = map.values();
                    } catch (Throwable th2) {
                        th = th2;
                        context2 = context;
                    }
                    if ((values instanceof Collection) && values.isEmpty()) {
                        context2 = context;
                        obcVar2 = obcVar;
                        map2 = map;
                        appWidgetManager2 = appWidgetManager;
                        th = null;
                        r10 = 0;
                        hls hlsVar = hnsVar.h;
                        it = map2.entrySet().iterator();
                        while (it.hasNext()) {
                        }
                        context3 = context2;
                        appWidgetManager2.updateAppWidget(i4, (RemoteViews) remoteViews);
                        if (!plb.d(obcVar2, occ.a)) {
                        }
                        return pgt.a;
                    }
                    Iterator it2 = values.iterator();
                    while (it2.hasNext()) {
                        if (fnm.I(((goz) it2.next()).b) == 1) {
                            hjh hjhVar = hnsVar.b;
                            context2 = context;
                            try {
                                hnrVar.a = context2;
                                obcVar2 = obcVar;
                                hnrVar.i = obcVar2;
                                map2 = map;
                                hnrVar.b = map2;
                                appWidgetManager2 = appWidgetManager;
                                hnrVar.c = appWidgetManager2;
                                hnrVar.d = remoteViews;
                                hnrVar.e = i4;
                                hnrVar.h = 1;
                                obj2 = hjhVar.a(i4, hnrVar);
                                if (obj2 == pivVar) {
                                    return pivVar;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                appWidgetManager2 = appWidgetManager;
                                ((msx) ((msx) d.b()).h(th).i("com/google/android/apps/ai/llmwidgets/widgets/impl/LlmWidgetUpdateManagerImpl", "updateWidgetWithDocument", 244, "LlmWidgetUpdateManagerImpl.kt")).u("%sError rendering widget %d", "[LlmWidgetUpdateManagerImpl] ", i4);
                                hnsVar.a(context2, i4, new hmm(null), appWidgetManager2);
                                return pgt.a;
                            }
                        }
                    }
                    context2 = context;
                    obcVar2 = obcVar;
                    map2 = map;
                    appWidgetManager2 = appWidgetManager;
                    th = null;
                    r10 = th;
                    hls hlsVar2 = hnsVar.h;
                    it = map2.entrySet().iterator();
                    while (it.hasNext()) {
                    }
                    context3 = context2;
                    appWidgetManager2.updateAppWidget(i4, (RemoteViews) remoteViews);
                    if (!plb.d(obcVar2, occ.a)) {
                    }
                    return pgt.a;
                }
                if (i2 != 1) {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i4 = hnrVar.e;
                    ldiVar2 = hnrVar.j;
                    remoteViews = hnrVar.d;
                    ?? r12 = hnrVar.c;
                    r13 = hnrVar.b;
                    obcVar3 = hnrVar.i;
                    ?? r32 = hnrVar.a;
                    try {
                        pbt.bl(obj2);
                        appWidgetManager2 = r12;
                        th = null;
                        context2 = r32;
                        r13 = r13;
                        try {
                            lfqVar = (lfq) obj2;
                            map3 = r13;
                        } catch (Exception e2) {
                            e = e2;
                            ((msx) ((msx) d.c()).h(e).i("com/google/android/apps/ai/llmwidgets/widgets/impl/LlmWidgetUpdateManagerImpl", "updateWidgetWithDocument$<anonymous>", 221, "LlmWidgetUpdateManagerImpl.kt")).v("%sFailed to get account email for accountId: %s", "[LlmWidgetUpdateManagerImpl] ", ldiVar2);
                            map3 = r13;
                            obj = th;
                            map4 = map3;
                            obc obcVar4 = obcVar3;
                            map2 = map4;
                            obcVar2 = obcVar4;
                            r10 = obj;
                            hls hlsVar22 = hnsVar.h;
                            it = map2.entrySet().iterator();
                            while (it.hasNext()) {
                            }
                            context3 = context2;
                            appWidgetManager2.updateAppWidget(i4, (RemoteViews) remoteViews);
                            if (!plb.d(obcVar2, occ.a)) {
                            }
                            return pgt.a;
                        }
                    } catch (Exception e3) {
                        e = e3;
                        appWidgetManager2 = r12;
                        th = null;
                        context2 = r32;
                        ((msx) ((msx) d.c()).h(e).i("com/google/android/apps/ai/llmwidgets/widgets/impl/LlmWidgetUpdateManagerImpl", "updateWidgetWithDocument$<anonymous>", 221, "LlmWidgetUpdateManagerImpl.kt")).v("%sFailed to get account email for accountId: %s", "[LlmWidgetUpdateManagerImpl] ", ldiVar2);
                        map3 = r13;
                        obj = th;
                        map4 = map3;
                        obc obcVar42 = obcVar3;
                        map2 = map4;
                        obcVar2 = obcVar42;
                        r10 = obj;
                        hls hlsVar222 = hnsVar.h;
                        it = map2.entrySet().iterator();
                        while (it.hasNext()) {
                        }
                        context3 = context2;
                        appWidgetManager2.updateAppWidget(i4, (RemoteViews) remoteViews);
                        if (!plb.d(obcVar2, occ.a)) {
                        }
                        return pgt.a;
                    } catch (Throwable th4) {
                        th = th4;
                        appWidgetManager2 = r12;
                        context2 = r32;
                    }
                    if (lfqVar != null) {
                        obj = lfqVar.b.g;
                        map4 = r13;
                        obc obcVar422 = obcVar3;
                        map2 = map4;
                        obcVar2 = obcVar422;
                        r10 = obj;
                        hls hlsVar2222 = hnsVar.h;
                        it = map2.entrySet().iterator();
                        while (it.hasNext()) {
                            try {
                                Map.Entry entry = (Map.Entry) it.next();
                                int intValue = ((Number) entry.getKey()).intValue();
                                goz gozVar = (goz) entry.getValue();
                                gozVar.getClass();
                                int i6 = gozVar.b;
                                int I = fnm.I(i6);
                                int i7 = I - 1;
                                if (I == 0) {
                                    throw th;
                                }
                                Iterator it3 = it;
                                Object obj3 = remoteViews;
                                context3 = context2;
                                if (i7 == 0) {
                                    String str = (i6 == 1 ? (gnx) gozVar.c : gnx.a).b;
                                    str.getClass();
                                    if (plb.z(str) || !URLUtil.isValidUrl(str)) {
                                        ((msx) hls.a.c().i("com/google/android/apps/ai/llmwidgets/widgets/LlmWidgetActionHandler", "createOpenUrlPendingIntent", 141, "LlmWidgetActionHandler.kt")).w("%sInvalid URL for widget %d: %s", "[LlmWidgetActionHandler] ", Integer.valueOf(i4), str);
                                        r3 = th;
                                    } else {
                                        Intent intent = new Intent();
                                        Context context4 = hlsVar2222.b;
                                        ?? className = intent.setClassName(context4, "com.google.android.apps.ai.llmwidgets.attributions.LlmWidgetAttributionsActivity");
                                        className.putExtra("appWidgetId", i4);
                                        className.putExtra("extra_url", str);
                                        if (r10 != 0 && r10.length() > 0) {
                                            className.putExtra("extra_account_email", r10);
                                        }
                                        className.addFlags(268435456);
                                        className.getClass();
                                        ClipData clipData = klq.a;
                                        r3 = PendingIntent.getActivity(context4, (i4 << 16) | intValue, className, 201326592);
                                    }
                                } else if (i7 == 1) {
                                    Intent intent2 = new Intent("com.google.android.apps.ai.llmwidgets.widgets.ACTION_APPWIDGET_REFRESH");
                                    Context context5 = hlsVar2222.b;
                                    intent2.setComponent(new ComponentName(context5, "com.google.android.apps.ai.llmwidgets.widgets.LlmWidgetProvider"));
                                    intent2.putExtra("appWidgetId", i4);
                                    ClipData clipData2 = klq.a;
                                    r3 = klq.a(context5, i4, intent2, 201326592, 0);
                                } else if (i7 != 2) {
                                    if (i7 == 3) {
                                        if (i6 == 4) {
                                            try {
                                                gnrVar = (gnr) gozVar.c;
                                            } catch (Throwable th5) {
                                                th = th5;
                                                i3 = i4;
                                                i4 = i3;
                                                context2 = context3;
                                                ((msx) ((msx) d.b()).h(th).i("com/google/android/apps/ai/llmwidgets/widgets/impl/LlmWidgetUpdateManagerImpl", "updateWidgetWithDocument", 244, "LlmWidgetUpdateManagerImpl.kt")).u("%sError rendering widget %d", "[LlmWidgetUpdateManagerImpl] ", i4);
                                                hnsVar.a(context2, i4, new hmm(null), appWidgetManager2);
                                                return pgt.a;
                                            }
                                        } else {
                                            gnrVar = gnr.a;
                                        }
                                        gnrVar.getClass();
                                        Intent intent3 = new Intent();
                                        Context context6 = hlsVar2222.b;
                                        Intent className2 = intent3.setClassName(context6, "com.google.android.apps.ai.llmwidgets.assistantprompt.LlmWidgetAssistantPromptActivity");
                                        className2.putExtra("appWidgetId", i4);
                                        mhp.br(className2, gnrVar);
                                        className2.addFlags(268468224);
                                        className2.getClass();
                                        r3 = PendingIntent.getActivity(context6, (i4 << 16) | intValue, klq.b(className2, 167772160, 1), 167772160);
                                    }
                                    r3 = th;
                                } else {
                                    nzs nzsVar = (i6 == 3 ? (gnw) gozVar.c : gnw.a).b;
                                    nzsVar.getClass();
                                    Intent intent4 = new Intent();
                                    Context context7 = hlsVar2222.b;
                                    Intent className3 = intent4.setClassName(context7, "com.google.android.apps.ai.llmwidgets.attributions.LlmWidgetAttributionsActivity");
                                    className3.putExtra("appWidgetId", i4);
                                    className3.putExtra("extra_show_attributions", true);
                                    className3.putStringArrayListExtra("extra_attribution_ids", new ArrayList<>(nzsVar));
                                    className3.addFlags(268435456);
                                    className3.getClass();
                                    ClipData clipData3 = klq.a;
                                    r3 = PendingIntent.getActivity(context7, (i4 << 16) | intValue, className3, 201326592);
                                }
                                if (r3 != 0) {
                                    ((RemoteViews) obj3).setOnClickPendingIntent(intValue, r3);
                                }
                                it = it3;
                                remoteViews = obj3;
                                context2 = context3;
                            } catch (Throwable th6) {
                                th = th6;
                                context3 = context2;
                            }
                        }
                        context3 = context2;
                        appWidgetManager2.updateAppWidget(i4, (RemoteViews) remoteViews);
                        if (!plb.d(obcVar2, occ.a)) {
                            int i8 = i4;
                            try {
                                i3 = i8;
                            } catch (Throwable th7) {
                                th = th7;
                                hnsVar = hnsVar;
                                i3 = i8;
                            }
                            try {
                                pla.j(hnsVar.g, th, 0, new hnq(hnsVar, i8, context3, obcVar2, null), 3);
                            } catch (Throwable th8) {
                                th = th8;
                                i4 = i3;
                                context2 = context3;
                                ((msx) ((msx) d.b()).h(th).i("com/google/android/apps/ai/llmwidgets/widgets/impl/LlmWidgetUpdateManagerImpl", "updateWidgetWithDocument", 244, "LlmWidgetUpdateManagerImpl.kt")).u("%sError rendering widget %d", "[LlmWidgetUpdateManagerImpl] ", i4);
                                hnsVar.a(context2, i4, new hmm(null), appWidgetManager2);
                                return pgt.a;
                            }
                        }
                        return pgt.a;
                    }
                    obj = th;
                    map4 = map3;
                    obc obcVar4222 = obcVar3;
                    map2 = map4;
                    obcVar2 = obcVar4222;
                    r10 = obj;
                    hls hlsVar22222 = hnsVar.h;
                    it = map2.entrySet().iterator();
                    while (it.hasNext()) {
                    }
                    context3 = context2;
                    appWidgetManager2.updateAppWidget(i4, (RemoteViews) remoteViews);
                    if (!plb.d(obcVar2, occ.a)) {
                    }
                    return pgt.a;
                }
                i4 = hnrVar.e;
                remoteViews = hnrVar.d;
                ?? r122 = hnrVar.c;
                ?? r132 = hnrVar.b;
                obc obcVar5 = hnrVar.i;
                ?? r15 = hnrVar.a;
                try {
                    pbt.bl(obj2);
                    appWidgetManager2 = r122;
                    context2 = r15;
                    map2 = r132;
                    obcVar2 = obcVar5;
                } catch (Throwable th9) {
                    th = th9;
                    appWidgetManager2 = r122;
                    context2 = r15;
                }
                ((msx) ((msx) d.b()).h(th).i("com/google/android/apps/ai/llmwidgets/widgets/impl/LlmWidgetUpdateManagerImpl", "updateWidgetWithDocument", 244, "LlmWidgetUpdateManagerImpl.kt")).u("%sError rendering widget %d", "[LlmWidgetUpdateManagerImpl] ", i4);
                hnsVar.a(context2, i4, new hmm(null), appWidgetManager2);
                return pgt.a;
                th = null;
                ldiVar = (ldi) obj2;
                if (ldiVar != null) {
                    try {
                        ndx c = hnsVar.f.c(ldiVar);
                        hnrVar.a = context2;
                        hnrVar.i = obcVar2;
                        hnrVar.b = map2;
                        hnrVar.c = appWidgetManager2;
                        hnrVar.d = remoteViews;
                        hnrVar.j = ldiVar;
                        hnrVar.e = i4;
                        hnrVar.h = 2;
                        obj2 = plb.ad(c, hnrVar);
                    } catch (Exception e4) {
                        e = e4;
                        Map map5 = map2;
                        obcVar3 = obcVar2;
                        r13 = map5;
                        ldiVar2 = ldiVar;
                        ((msx) ((msx) d.c()).h(e).i("com/google/android/apps/ai/llmwidgets/widgets/impl/LlmWidgetUpdateManagerImpl", "updateWidgetWithDocument$<anonymous>", 221, "LlmWidgetUpdateManagerImpl.kt")).v("%sFailed to get account email for accountId: %s", "[LlmWidgetUpdateManagerImpl] ", ldiVar2);
                        map3 = r13;
                        obj = th;
                        map4 = map3;
                        obc obcVar42222 = obcVar3;
                        map2 = map4;
                        obcVar2 = obcVar42222;
                        r10 = obj;
                        hls hlsVar222222 = hnsVar.h;
                        it = map2.entrySet().iterator();
                        while (it.hasNext()) {
                        }
                        context3 = context2;
                        appWidgetManager2.updateAppWidget(i4, (RemoteViews) remoteViews);
                        if (!plb.d(obcVar2, occ.a)) {
                        }
                        return pgt.a;
                    }
                    if (obj2 == pivVar) {
                        return pivVar;
                    }
                    Map map6 = map2;
                    obcVar3 = obcVar2;
                    r13 = map6;
                    ldiVar2 = ldiVar;
                    lfqVar = (lfq) obj2;
                    map3 = r13;
                    if (lfqVar != null) {
                    }
                    obj = th;
                    map4 = map3;
                    obc obcVar422222 = obcVar3;
                    map2 = map4;
                    obcVar2 = obcVar422222;
                    r10 = obj;
                    hls hlsVar2222222 = hnsVar.h;
                    it = map2.entrySet().iterator();
                    while (it.hasNext()) {
                    }
                    context3 = context2;
                    appWidgetManager2.updateAppWidget(i4, (RemoteViews) remoteViews);
                    if (!plb.d(obcVar2, occ.a)) {
                    }
                    return pgt.a;
                }
                r10 = th;
                hls hlsVar22222222 = hnsVar.h;
                it = map2.entrySet().iterator();
                while (it.hasNext()) {
                }
                context3 = context2;
                appWidgetManager2.updateAppWidget(i4, (RemoteViews) remoteViews);
                if (!plb.d(obcVar2, occ.a)) {
                }
                return pgt.a;
            }
        }
        hnrVar = new hnr(hnsVar, pioVar);
        Object obj22 = hnrVar.f;
        piv pivVar2 = piv.a;
        i2 = hnrVar.h;
        if (i2 != 0) {
        }
        th = null;
        ldiVar = (ldi) obj22;
        if (ldiVar != null) {
        }
        r10 = th;
        hls hlsVar222222222 = hnsVar.h;
        it = map2.entrySet().iterator();
        while (it.hasNext()) {
        }
        context3 = context2;
        appWidgetManager2.updateAppWidget(i4, (RemoteViews) remoteViews);
        if (!plb.d(obcVar2, occ.a)) {
        }
        return pgt.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a1  */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, java.util.Map] */
    @Override // defpackage.hmv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ndx c(Context context, ljx ljxVar, int i, String str, Duration duration, boolean z, Long l, isj isjVar, ofx ofxVar) {
        long cG;
        boolean z2;
        context.getClass();
        ljxVar.getClass();
        Integer valueOf = Integer.valueOf(i);
        Bundle appWidgetOptions = AppWidgetManager.getInstance(context).getAppWidgetOptions(i);
        int i2 = appWidgetOptions.getInt("appWidgetMinWidth");
        int i3 = appWidgetOptions.getInt("appWidgetMinHeight");
        float f = context.getResources().getDisplayMetrics().density;
        if (z) {
            cG = 0;
        } else {
            pmh pmhVar = e;
            plz plzVar = pma.a;
            pmhVar.getClass();
            plzVar.getClass();
            try {
                cG = plzVar.cG(30000L, 50001L);
            } catch (IllegalArgumentException e2) {
                throw new NoSuchElementException(e2.getMessage());
            }
        }
        long millis = (duration != null ? duration.toMillis() : 0L) + cG;
        lnw lnwVar = new lnw(millis, TimeUnit.MILLISECONDS);
        long epochMilli = Instant.now().toEpochMilli() + millis;
        if (z && millis == 0) {
            if (((Boolean) this.j.a()).booleanValue()) {
                millis = 0;
                z2 = true;
                ((msx) d.c().i("com/google/android/apps/ai/llmwidgets/widgets/impl/LlmWidgetUpdateManagerImpl", "enqueueWidgetUpdate", 300, "LlmWidgetUpdateManagerImpl.kt")).A("%senqueueWidgetUpdate for widget ID: %d, delay=%d ms (initial=%d ms, jitter=%d ms), trigger=%s, isUserInitiated=%b, expedited=%b", "[LlmWidgetUpdateManagerImpl] ", valueOf, Long.valueOf(millis), Long.valueOf(duration == null ? duration.toMillis() : 0L), Long.valueOf(cG), ofxVar == null ? Integer.valueOf(ofxVar.a()) : null, Boolean.valueOf(z), Boolean.valueOf(z2));
                hno hnoVar = this.i;
                String uuid = UUID.randomUUID().toString();
                hnoVar.a.put(valueOf, uuid);
                uuid.getClass();
                lnu a2 = lny.a(hni.class);
                Long valueOf2 = Long.valueOf(epochMilli);
                ejm ejmVar = new ejm((int[]) null);
                ejmVar.o("app_widget_id", i);
                ejmVar.o("min_width", i2);
                ejmVar.o("min_height", i3);
                ejmVar.n("density", f);
                ejmVar.m("should_generate_new_widget", str == null);
                ejmVar.k("query", str != null ? "" : str);
                ejmVar.m("is_user_initiated", z);
                ejmVar.k("client_session_id", isjVar.c);
                ejmVar.k("client_conversation_id", isjVar.d);
                ejmVar.k("server_session_id", isjVar.e);
                ejmVar.k("server_conversation_id", isjVar.f);
                if (l != null) {
                    ejmVar.l("logging_widget_instance_id", l.longValue());
                }
                if (ofxVar != null) {
                    ejmVar.o("refresh_trigger", ofxVar.a());
                }
                valueOf2.getClass();
                ejmVar.l("target_execution_epoch_ms", epochMilli);
                ejmVar.k("enqueue_token", uuid);
                a2.f = ejmVar.h();
                a2.e(pfy.l("com.google.android.apps.ai.llmwidgets.widgets.LlmWidgetUpdateWorker"));
                a2.d = lnwVar;
                eyj eyjVar = new eyj();
                eyjVar.b(2);
                a2.b(eyjVar.a());
                a2.f(new lnx(a.aN(i, "com.google.android.apps.ai.llmwidgets.widgets.LlmWidgetUpdateWorker_"), 4));
                if (z2) {
                    a2.c(ezm.a);
                }
                return ljxVar.b(a2.a());
            }
            millis = 0;
        }
        z2 = false;
        ((msx) d.c().i("com/google/android/apps/ai/llmwidgets/widgets/impl/LlmWidgetUpdateManagerImpl", "enqueueWidgetUpdate", 300, "LlmWidgetUpdateManagerImpl.kt")).A("%senqueueWidgetUpdate for widget ID: %d, delay=%d ms (initial=%d ms, jitter=%d ms), trigger=%s, isUserInitiated=%b, expedited=%b", "[LlmWidgetUpdateManagerImpl] ", valueOf, Long.valueOf(millis), Long.valueOf(duration == null ? duration.toMillis() : 0L), Long.valueOf(cG), ofxVar == null ? Integer.valueOf(ofxVar.a()) : null, Boolean.valueOf(z), Boolean.valueOf(z2));
        hno hnoVar2 = this.i;
        String uuid2 = UUID.randomUUID().toString();
        hnoVar2.a.put(valueOf, uuid2);
        uuid2.getClass();
        lnu a22 = lny.a(hni.class);
        Long valueOf22 = Long.valueOf(epochMilli);
        ejm ejmVar2 = new ejm((int[]) null);
        ejmVar2.o("app_widget_id", i);
        ejmVar2.o("min_width", i2);
        ejmVar2.o("min_height", i3);
        ejmVar2.n("density", f);
        ejmVar2.m("should_generate_new_widget", str == null);
        ejmVar2.k("query", str != null ? "" : str);
        ejmVar2.m("is_user_initiated", z);
        ejmVar2.k("client_session_id", isjVar.c);
        ejmVar2.k("client_conversation_id", isjVar.d);
        ejmVar2.k("server_session_id", isjVar.e);
        ejmVar2.k("server_conversation_id", isjVar.f);
        if (l != null) {
        }
        if (ofxVar != null) {
        }
        valueOf22.getClass();
        ejmVar2.l("target_execution_epoch_ms", epochMilli);
        ejmVar2.k("enqueue_token", uuid2);
        a22.f = ejmVar2.h();
        a22.e(pfy.l("com.google.android.apps.ai.llmwidgets.widgets.LlmWidgetUpdateWorker"));
        a22.d = lnwVar;
        eyj eyjVar2 = new eyj();
        eyjVar2.b(2);
        a22.b(eyjVar2.a());
        a22.f(new lnx(a.aN(i, "com.google.android.apps.ai.llmwidgets.widgets.LlmWidgetUpdateWorker_"), 4));
        if (z2) {
        }
        return ljxVar.b(a22.a());
    }
}
