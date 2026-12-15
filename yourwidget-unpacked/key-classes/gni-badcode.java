package defpackage;

import android.content.Context;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class gni {
    public static final mta a = mta.h("com/google/android/apps/ai/llmwidgets/grpc/LlmWidgetGrpcService");
    public final Context b;
    public final hrw c;
    private final iss d;
    private final boolean e;
    private final ldi f;
    private final gln g;
    private final pge h;
    private final iqt i;
    private final lpl j;

    public gni(iss issVar, Context context, boolean z, iqt iqtVar, lpl lplVar, ldi ldiVar, gln glnVar, hrw hrwVar) {
        lplVar.getClass();
        glnVar.getClass();
        hrwVar.getClass();
        this.d = issVar;
        this.b = context;
        this.e = z;
        this.i = iqtVar;
        this.j = lplVar;
        this.f = ldiVar;
        this.g = glnVar;
        this.c = hrwVar;
        this.h = new pgl(new gkf(this, 8));
    }

    public static /* synthetic */ Object g(gni gniVar, hlu hluVar, int i, Boolean bool, pio pioVar) {
        iqt iqtVar = gniVar.i;
        lpl lplVar = gniVar.j;
        return gniVar.e(hluVar, i, iqt.z(lpl.ap()), bool, pioVar);
    }

    private final nlv h() {
        return (nlv) this.h.a();
    }

    private final void i() {
        if (hob.x(this.b)) {
            return;
        }
        ((msx) a.c().i("com/google/android/apps/ai/llmwidgets/grpc/LlmWidgetGrpcService", "ensureNetworkAvailable", 636, "LlmWidgetGrpcService.kt")).t("%sNo active network connection; failing RPC fast", "[LlmWidgetGrpcService] ");
        throw new ors(orr.l.f("No active network connection"), null);
    }

    private static final gnn j(int i, nxv nxvVar) {
        gnn gnnVar;
        nyi nyiVar;
        obc obcVar;
        LinkedHashMap linkedHashMap;
        List list;
        List list2;
        if (nxvVar == null) {
            ((msx) a.c().i("com/google/android/apps/ai/llmwidgets/grpc/LlmWidgetGrpcService", "extractDataFromWidgetState", 691, "LlmWidgetGrpcService.kt")).u("%sWidgetState is null for widget %d", "[LlmWidgetGrpcService] ", i);
            return null;
        }
        if (!plb.d(nxvVar.b, "type.googleapis.com/wireless.clockwork.llmwidgets.surface.android.proto.AndroidWidget")) {
            ((msx) a.c().i("com/google/android/apps/ai/llmwidgets/grpc/LlmWidgetGrpcService", "extractDataFromWidgetState", 697, "LlmWidgetGrpcService.kt")).x("%sUnexpected payload type for widget %d: %s. Expected %s. Attempting to parse anyway.", "[LlmWidgetGrpcService] ", Integer.valueOf(i), nxvVar.b, "type.googleapis.com/wireless.clockwork.llmwidgets.surface.android.proto.AndroidWidget");
        }
        try {
            oga ogaVar = (oga) nzh.s(oga.a, nxvVar.c, nyv.a());
            ogaVar.getClass();
            nyiVar = ogaVar.c;
            nyiVar.getClass();
            obc obcVar2 = ogaVar.d;
            if (obcVar2 == null) {
                obcVar2 = obc.a;
            }
            obcVar = obcVar2;
            obcVar.getClass();
            Map unmodifiableMap = DesugarCollections.unmodifiableMap(ogaVar.e);
            unmodifiableMap.getClass();
            linkedHashMap = new LinkedHashMap(pfy.o(unmodifiableMap.size()));
            for (Map.Entry entry : unmodifiableMap.entrySet()) {
                Object key = entry.getKey();
                Object value = entry.getValue();
                value.getClass();
                ogi ogiVar = (ogi) value;
                nzb k = goz.a.k();
                k.getClass();
                gnnVar = null;
                try {
                    int i2 = ogiVar.b;
                    int i3 = i2 != 0 ? i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? 0 : 4 : 3 : 2 : 1 : 5;
                    if (i3 == 0) {
                        throw null;
                    }
                    int i4 = i3 - 1;
                    if (i4 == 0) {
                        nzb k2 = gnx.a.k();
                        k2.getClass();
                        String str = (ogiVar.b == 1 ? (ogg) ogiVar.c : ogg.a).b;
                        str.getClass();
                        k2.s();
                        ((gnx) k2.b).b = str;
                        nzh p = k2.p();
                        p.getClass();
                        k.s();
                        goz gozVar = (goz) k.b;
                        gozVar.c = (gnx) p;
                        gozVar.b = 1;
                    } else if (i4 == 1) {
                        nzb k3 = gov.a.k();
                        k3.getClass();
                        nzh p2 = k3.p();
                        p2.getClass();
                        k.s();
                        goz gozVar2 = (goz) k.b;
                        gozVar2.c = (gov) p2;
                        gozVar2.b = 2;
                    } else if (i4 == 2) {
                        nzb k4 = gnw.a.k();
                        k4.getClass();
                        List unmodifiableList = DesugarCollections.unmodifiableList(((gnw) k4.b).b);
                        unmodifiableList.getClass();
                        new obp(unmodifiableList);
                        nzs nzsVar = (ogiVar.b == 3 ? (ogf) ogiVar.c : ogf.a).b;
                        nzsVar.getClass();
                        k4.s();
                        gnw gnwVar = (gnw) k4.b;
                        nzs nzsVar2 = gnwVar.b;
                        if (!nzsVar2.c()) {
                            gnwVar.b = nzh.A(nzsVar2);
                        }
                        nxr.f(nzsVar, gnwVar.b);
                        nzh p3 = k4.p();
                        p3.getClass();
                        k.s();
                        goz gozVar3 = (goz) k.b;
                        gozVar3.c = (gnw) p3;
                        gozVar3.b = 3;
                    } else if (i4 == 3) {
                        nzb k5 = gnr.a.k();
                        k5.getClass();
                        String str2 = (ogiVar.b == 4 ? (oge) ogiVar.c : oge.a).b;
                        str2.getClass();
                        fnm.T(str2, k5);
                        fnm.U((ogiVar.b == 4 ? (oge) ogiVar.c : oge.a).c, k5);
                        gnr S = fnm.S(k5);
                        k.s();
                        goz gozVar4 = (goz) k.b;
                        gozVar4.c = S;
                        gozVar4.b = 4;
                    } else if (i4 != 4) {
                        throw new pgf();
                    }
                    nzh p4 = k.p();
                    p4.getClass();
                    linkedHashMap.put(key, (goz) p4);
                } catch (Exception e) {
                    e = e;
                    ((msx) ((msx) a.b()).h(e).i("com/google/android/apps/ai/llmwidgets/grpc/LlmWidgetGrpcService", "extractDataFromWidgetState", 733, "LlmWidgetGrpcService.kt")).u("%sFailed to parse widget response for widget %d", "[LlmWidgetGrpcService] ", i);
                    return gnnVar;
                }
            }
            gnnVar = null;
            if ((ogaVar.b & 4) != 0) {
                ogc ogcVar = ogaVar.f;
                if (ogcVar == null) {
                    ogcVar = ogc.a;
                }
                nzs<ogb> nzsVar3 = ogcVar.b;
                nzsVar3.getClass();
                list = new ArrayList(pbt.l(nzsVar3, 10));
                for (ogb ogbVar : nzsVar3) {
                    String str3 = "";
                    if (ogbVar.b == 1) {
                        str3 = (String) ogbVar.c;
                    }
                    str3.getClass();
                    list.add(new lbz(str3, ogbVar.d, ogbVar.e));
                }
            } else {
                list = phj.a;
            }
            list2 = list;
        } catch (Exception e2) {
            e = e2;
            gnnVar = null;
        }
        if (nyiVar.s()) {
            ((msx) a.c().i("com/google/android/apps/ai/llmwidgets/grpc/LlmWidgetGrpcService", "extractDataFromWidgetState", 725, "LlmWidgetGrpcService.kt")).u("%sDocument is empty for widget %d", "[LlmWidgetGrpcService] ", i);
            return gnnVar;
        }
        gnt gntVar = gnt.a;
        gntVar.getClass();
        return new gnn(nyiVar, obcVar, linkedHashMap, gntVar, list2);
    }

    private static final nly k(hlu hluVar) {
        nzb k = nly.a.k();
        k.getClass();
        float f = hluVar.e;
        float f2 = hluVar.b;
        int i = plu.i(f * f2);
        k.s();
        ((nly) k.b).c = i;
        int i2 = plu.i(hluVar.f * f2);
        k.s();
        ((nly) k.b).d = i2;
        k.s();
        ((nly) k.b).e = f2;
        k.s();
        ((nly) k.b).f = hluVar.g;
        k.s();
        ((nly) k.b).g = hluVar.c;
        k.s();
        ((nly) k.b).h = hluVar.d;
        k.s();
        nly nlyVar = (nly) k.b;
        nlyVar.b |= 1;
        nlyVar.i = hluVar.i;
        k.s();
        nly nlyVar2 = (nly) k.b;
        int i3 = hluVar.j;
        nlyVar2.j = i3 == 1 ? nzt.b() : i3 - 2;
        nlyVar2.b |= 2;
        nzh p = k.p();
        p.getClass();
        return (nly) p;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final gmx l(int i, nno nnoVar, List list) {
        String str;
        String str2;
        nlr nlrVar;
        nzs nzsVar;
        boolean z;
        Map map;
        nyi nyiVar;
        obc obcVar;
        nlr nlrVar2;
        String str3 = nnoVar.e;
        String str4 = str3.length() == 0 ? null : str3;
        if (str4 == null) {
            throw new IllegalStateException(a.aN(i, "serverWidgetId is null or empty in generateResponse for widget "));
        }
        nxv nxvVar = nnoVar.c;
        if (nxvVar == null) {
            nxvVar = nxv.a;
        }
        gnn j = j(i, nxvVar);
        if ((nnoVar.b & 16) != 0) {
            nnl nnlVar = nnoVar.h;
            if (nnlVar == null) {
                nnlVar = nnl.a;
            }
            String str5 = nnlVar.c;
            str5.getClass();
            if (str5.length() != 0) {
                nnl nnlVar2 = nnoVar.h;
                if (nnlVar2 == null) {
                    nnlVar2 = nnl.a;
                }
                str = nnlVar2.c;
                if ((nnoVar.b & 16) != 0) {
                    nnl nnlVar3 = nnoVar.h;
                    if (nnlVar3 == null) {
                        nnlVar3 = nnl.a;
                    }
                    if ((nnlVar3.b & 1) != 0) {
                        nnl nnlVar4 = nnoVar.h;
                        if (nnlVar4 == null) {
                            nnlVar4 = nnl.a;
                        }
                        String str6 = nnlVar4.d;
                        str6.getClass();
                        if (str6.length() != 0) {
                            nnl nnlVar5 = nnoVar.h;
                            if (nnlVar5 == null) {
                                nnlVar5 = nnl.a;
                            }
                            str2 = nnlVar5.d;
                            nlrVar = nnoVar.d;
                            if (nlrVar == null) {
                                nlrVar = nlr.a;
                            }
                            nzsVar = nlrVar.b;
                            nzsVar.getClass();
                            if (!nzsVar.isEmpty()) {
                                Iterator<E> it = nzsVar.iterator();
                                while (it.hasNext()) {
                                    if (((nlq) it.next()).c == 13) {
                                        z = true;
                                        break;
                                    }
                                }
                            }
                            z = false;
                            if (j != null) {
                                nyi nyiVar2 = j.a;
                                obc obcVar2 = j.b;
                                map = j.c;
                                obcVar = obcVar2;
                                nyiVar = nyiVar2;
                            } else {
                                map = phk.a;
                                nyiVar = null;
                                obcVar = null;
                            }
                            Map map2 = map;
                            nlrVar2 = nnoVar.d;
                            if (nlrVar2 == null) {
                                nlrVar2 = nlr.a;
                            }
                            nlrVar2.getClass();
                            gnt df = hob.df(nlrVar2);
                            nyi nyiVar3 = nnoVar.f;
                            nyiVar3.getClass();
                            return new gmx(str4, nyiVar, obcVar, map2, df, nyiVar3, j != null ? j.d : phj.a, str, str2, z, list, iqt.s(nnoVar));
                        }
                    }
                }
                str2 = null;
                nlrVar = nnoVar.d;
                if (nlrVar == null) {
                }
                nzsVar = nlrVar.b;
                nzsVar.getClass();
                if (!nzsVar.isEmpty()) {
                }
                z = false;
                if (j != null) {
                }
                Map map22 = map;
                nlrVar2 = nnoVar.d;
                if (nlrVar2 == null) {
                }
                nlrVar2.getClass();
                gnt df2 = hob.df(nlrVar2);
                nyi nyiVar32 = nnoVar.f;
                nyiVar32.getClass();
                return new gmx(str4, nyiVar, obcVar, map22, df2, nyiVar32, j != null ? j.d : phj.a, str, str2, z, list, iqt.s(nnoVar));
            }
        }
        str = null;
        if ((nnoVar.b & 16) != 0) {
        }
        str2 = null;
        nlrVar = nnoVar.d;
        if (nlrVar == null) {
        }
        nzsVar = nlrVar.b;
        nzsVar.getClass();
        if (!nzsVar.isEmpty()) {
        }
        z = false;
        if (j != null) {
        }
        Map map222 = map;
        nlrVar2 = nnoVar.d;
        if (nlrVar2 == null) {
        }
        nlrVar2.getClass();
        gnt df22 = hob.df(nlrVar2);
        nyi nyiVar322 = nnoVar.f;
        nyiVar322.getClass();
        return new gmx(str4, nyiVar, obcVar, map222, df22, nyiVar322, j != null ? j.d : phj.a, str, str2, z, list, iqt.s(nnoVar));
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x00ad, code lost:
    
        if (r10 != false) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Boolean bool, pio pioVar) {
        gnc gncVar;
        piv pivVar;
        int i;
        Object a2;
        boolean z;
        if (pioVar instanceof gnc) {
            gncVar = (gnc) pioVar;
            int i2 = gncVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                gncVar.d = i2 - Integer.MIN_VALUE;
                Object obj = gncVar.b;
                pivVar = piv.a;
                i = gncVar.d;
                if (i != 0) {
                    pbt.bl(obj);
                    gln glnVar = this.g;
                    gncVar.e = bool;
                    gncVar.d = 1;
                    obj = glnVar.b();
                    if (obj == pivVar) {
                        return pivVar;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        z = gncVar.a;
                        bool = gncVar.e;
                        pbt.bl(obj);
                        boolean booleanValue = ((Boolean) obj).booleanValue();
                        nzb k = nmx.a.k();
                        k.getClass();
                        int i3 = 3;
                        int i4 = !booleanValue ? 3 : 4;
                        k.s();
                        nmx nmxVar = (nmx) k.b;
                        nmxVar.c = mhp.ak(i4);
                        nmxVar.b |= 1;
                        int i5 = !z ? 3 : 2;
                        k.s();
                        nmx nmxVar2 = (nmx) k.b;
                        nmxVar2.e = mhp.ak(i5);
                        nmxVar2.b |= 4;
                        if (plb.d(bool, Boolean.TRUE)) {
                            if (!plb.d(bool, Boolean.FALSE)) {
                                if (bool != null) {
                                    throw new pgf();
                                }
                                i3 = 2;
                            }
                            i3 = 4;
                        } else {
                            if (z) {
                            }
                            i3 = 4;
                        }
                        k.s();
                        nmx nmxVar3 = (nmx) k.b;
                        nmxVar3.d = mhp.ak(i3);
                        nmxVar3.b |= 2;
                        nzh p = k.p();
                        p.getClass();
                        return (nmx) p;
                    }
                    bool = gncVar.e;
                    pbt.bl(obj);
                }
                boolean booleanValue2 = ((Boolean) obj).booleanValue();
                gln glnVar2 = this.g;
                ldi ldiVar = this.f;
                gncVar.e = bool;
                gncVar.a = booleanValue2;
                gncVar.d = 2;
                a2 = glnVar2.a(ldiVar, gncVar);
                if (a2 != pivVar) {
                    return pivVar;
                }
                obj = a2;
                z = booleanValue2;
                boolean booleanValue3 = ((Boolean) obj).booleanValue();
                nzb k2 = nmx.a.k();
                k2.getClass();
                int i32 = 3;
                if (!booleanValue3) {
                }
                k2.s();
                nmx nmxVar4 = (nmx) k2.b;
                nmxVar4.c = mhp.ak(i4);
                nmxVar4.b |= 1;
                if (!z) {
                }
                k2.s();
                nmx nmxVar22 = (nmx) k2.b;
                nmxVar22.e = mhp.ak(i5);
                nmxVar22.b |= 4;
                if (plb.d(bool, Boolean.TRUE)) {
                }
                k2.s();
                nmx nmxVar32 = (nmx) k2.b;
                nmxVar32.d = mhp.ak(i32);
                nmxVar32.b |= 2;
                nzh p2 = k2.p();
                p2.getClass();
                return (nmx) p2;
            }
        }
        gncVar = new gnc(this, pioVar);
        Object obj2 = gncVar.b;
        pivVar = piv.a;
        i = gncVar.d;
        if (i != 0) {
        }
        boolean booleanValue22 = ((Boolean) obj2).booleanValue();
        gln glnVar22 = this.g;
        ldi ldiVar2 = this.f;
        gncVar.e = bool;
        gncVar.a = booleanValue22;
        gncVar.d = 2;
        a2 = glnVar22.a(ldiVar2, gncVar);
        if (a2 != pivVar) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:130:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0397  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(int i, String str, hlu hluVar, nlw nlwVar, byte[] bArr, String str2, Boolean bool, pio pioVar) {
        gnd gndVar;
        Object obj;
        Object obj2;
        int i2;
        ejm ejmVar;
        hlu hluVar2;
        nlw nlwVar2;
        ejm ejmVar2;
        int i3;
        ejm ejmVar3;
        nmd nmdVar;
        nnm nnmVar;
        nme nmeVar;
        nnf nnfVar;
        int i4;
        List list;
        Object gnaVar;
        ofj ofjVar;
        if (pioVar instanceof gnd) {
            gndVar = (gnd) pioVar;
            int i5 = gndVar.d;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                gndVar.d = i5 - Integer.MIN_VALUE;
                obj = gndVar.b;
                obj2 = piv.a;
                i2 = gndVar.d;
                if (i2 != 0) {
                    pbt.bl(obj);
                    i();
                    nzb k = nmc.a.k();
                    k.getClass();
                    ejmVar = new ejm(k, (char[]) null);
                    nzb k2 = nma.a.k();
                    k2.getClass();
                    str.getClass();
                    k2.s();
                    nma nmaVar = (nma) k2.b;
                    nmaVar.b |= 1;
                    nmaVar.e = str;
                    if (bArr != null) {
                        try {
                            nme nmeVar2 = (nme) nzh.q(nme.a, bArr);
                            nmeVar2.getClass();
                            k2.s();
                            nma nmaVar2 = (nma) k2.b;
                            nmaVar2.d = nmeVar2;
                            nmaVar2.c = 3;
                        } catch (nzy e) {
                            ((msx) ((msx) a.b()).h(e).i("com/google/android/apps/ai/llmwidgets/grpc/LlmWidgetGrpcService", "generateWidget$<anonymous>$<anonymous>", 268, "LlmWidgetGrpcService.kt")).u("%sFailed to parse GenerationContext for widget %d", "[LlmWidgetGrpcService] ", i);
                        }
                    } else if (str2 != null && str2.length() != 0) {
                        k2.s();
                        nma nmaVar3 = (nma) k2.b;
                        nmaVar3.c = 2;
                        nmaVar3.d = str2;
                    }
                    nzh p = k2.p();
                    p.getClass();
                    nzb nzbVar = (nzb) ejmVar.a;
                    nzbVar.s();
                    nmc nmcVar = (nmc) nzbVar.b;
                    nmcVar.d = (nma) p;
                    nmcVar.c = 1;
                    gndVar.e = hluVar;
                    gndVar.f = nlwVar;
                    gndVar.g = ejmVar;
                    gndVar.h = ejmVar;
                    gndVar.i = ejmVar;
                    gndVar.a = i;
                    gndVar.d = 1;
                    Object a2 = a(bool, gndVar);
                    if (a2 == obj2) {
                        return obj2;
                    }
                    hluVar2 = hluVar;
                    nlwVar2 = nlwVar;
                    ejmVar2 = ejmVar;
                    obj = a2;
                    i3 = i;
                    ejmVar3 = ejmVar2;
                } else {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        i3 = gndVar.a;
                        pbt.bl(obj);
                        nmdVar = (nmd) obj;
                        nnmVar = nmdVar.c;
                        if (nnmVar == null) {
                            nnmVar = nnm.a;
                        }
                        nnmVar.getClass();
                        nmdVar.getClass();
                        if ((nmdVar.b & 2) != 0) {
                            nmeVar = nmdVar.d;
                            if (nmeVar == null) {
                                nmeVar = nme.a;
                            }
                        } else {
                            nmeVar = null;
                        }
                        byte[] g = nmeVar != null ? nmeVar.g() : null;
                        nnfVar = nmdVar.e;
                        if (nnfVar == null) {
                            nnfVar = nnf.a;
                        }
                        if ((nmdVar.b & 4) == 0) {
                            nnfVar = null;
                        }
                        i4 = nnmVar.b;
                        if (i4 == 2) {
                            String str3 = ((nls) nnmVar.c).c;
                            str3.getClass();
                            String str4 = str3.length() != 0 ? str3 : null;
                            String str5 = (nnmVar.b == 2 ? (nls) nnmVar.c : nls.a).b;
                            str5.getClass();
                            return new gmy(str4, str5, g, nnfVar);
                        }
                        if (i4 == 3) {
                            nlz nlzVar = ((nmb) nnmVar.c).b;
                            if (nlzVar == null) {
                                nlzVar = nlz.a;
                            }
                            String str6 = nlzVar.c;
                            str6.getClass();
                            nlz nlzVar2 = (nnmVar.b == 3 ? (nmb) nnmVar.c : nmb.a).b;
                            if (nlzVar2 == null) {
                                nlzVar2 = nlz.a;
                            }
                            String str7 = nlzVar2.b;
                            str7.getClass();
                            if (str6.length() == 0) {
                                str6 = null;
                            }
                            gnaVar = new gmz(str6, str7.length() != 0 ? str7 : null, gmc.UNKNOWN, g, nnfVar);
                        } else {
                            byte[] bArr2 = g;
                            nnb nnbVar = nnmVar.d;
                            if (nnbVar == null) {
                                nnbVar = nnb.a;
                            }
                            nnbVar.getClass();
                            nzs<String> nzsVar = nnbVar.b;
                            nzsVar.getClass();
                            ArrayList arrayList = new ArrayList(pbt.l(nzsVar, 10));
                            for (String str8 : nzsVar) {
                                try {
                                    str8.getClass();
                                    String upperCase = str8.toUpperCase(Locale.ROOT);
                                    upperCase.getClass();
                                    ofjVar = (ofj) Enum.valueOf(ofj.class, a.aU(upperCase, "WIDGET_TOPIC_"));
                                } catch (IllegalArgumentException unused) {
                                    ofjVar = ofj.WIDGET_TOPIC_UNSPECIFIED;
                                }
                                arrayList.add(ofjVar);
                            }
                            List L = pbt.L(pbt.F(arrayList), new bsi(11));
                            int i6 = nnmVar.b;
                            if (i6 == 5) {
                                if ((i6 == 5 ? (nmt) nnmVar.c : nmt.a).b.size() > 0) {
                                    nzs nzsVar2 = (nnmVar.b == 5 ? (nmt) nnmVar.c : nmt.a).b;
                                    nzsVar2.getClass();
                                    if (this.e) {
                                        list = new ArrayList(pbt.l(nzsVar2, 10));
                                        Iterator<E> it = nzsVar2.iterator();
                                        while (it.hasNext()) {
                                            nno nnoVar = ((nms) it.next()).b;
                                            if (nnoVar == null) {
                                                nnoVar = nno.a;
                                            }
                                            nnoVar.getClass();
                                            list.add(l(i3, nnoVar, L));
                                        }
                                    } else {
                                        nno nnoVar2 = ((nms) pbt.x(nzsVar2)).b;
                                        if (nnoVar2 == null) {
                                            nnoVar2 = nno.a;
                                        }
                                        nnoVar2.getClass();
                                        list = pbt.d(l(i3, nnoVar2, L));
                                    }
                                    if (list.isEmpty()) {
                                        if (!list.isEmpty()) {
                                            Iterator it2 = list.iterator();
                                            while (it2.hasNext() && !((gmx) it2.next()).j) {
                                            }
                                        }
                                        list.size();
                                        gnaVar = new gna(list, bArr2, nnfVar);
                                    } else {
                                        gnaVar = new gmz(null, "No widgets in generation result", gmc.UNKNOWN, bArr2, nnfVar);
                                    }
                                }
                            }
                            int i7 = nnmVar.b;
                            if (i7 == 1) {
                                nno nnoVar3 = i7 == 1 ? (nno) nnmVar.c : nno.a;
                                nnoVar3.getClass();
                                list = pbt.d(l(i3, nnoVar3, L));
                            } else {
                                list = phj.a;
                            }
                            if (list.isEmpty()) {
                            }
                        }
                        return gnaVar;
                    }
                    i3 = gndVar.a;
                    ejmVar3 = gndVar.i;
                    ejmVar2 = gndVar.h;
                    ejmVar = gndVar.g;
                    nlwVar2 = gndVar.f;
                    hluVar2 = gndVar.e;
                    pbt.bl(obj);
                }
                nmx nmxVar = (nmx) obj;
                nmxVar.getClass();
                nzb nzbVar2 = (nzb) ejmVar3.a;
                nzbVar2.s();
                nmc nmcVar2 = (nmc) nzbVar2.b;
                nmc nmcVar3 = nmc.a;
                nmcVar2.i = nmxVar;
                nmcVar2.b |= 16;
                nly k3 = k(hluVar2);
                nzb nzbVar3 = (nzb) ejmVar2.a;
                nzbVar3.s();
                nmc nmcVar4 = (nmc) nzbVar3.b;
                nmcVar4.e = k3;
                nmcVar4.b |= 1;
                nlv h = h();
                h.getClass();
                nzbVar3.s();
                nmc nmcVar5 = (nmc) nzbVar3.b;
                nmcVar5.f = h;
                nmcVar5.b |= 2;
                nzb k4 = nne.a.k();
                k4.getClass();
                nzb k5 = nxv.a.k();
                k5.getClass();
                nub.Y(k5);
                nzb k6 = ofz.a.k();
                k6.getClass();
                mhp.aN(hluVar2.h, k6);
                mhp.aM(this.e, k6);
                nub.X(mhp.aL(k6).e(), k5);
                nmk.p(nub.W(k5), k4);
                nne o = nmk.o(k4);
                nzbVar3.s();
                nmc nmcVar6 = (nmc) nzbVar3.b;
                nmcVar6.g = o;
                nmcVar6.b |= 4;
                nlwVar2.getClass();
                nzbVar3.s();
                nmc nmcVar7 = (nmc) nzbVar3.b;
                nmcVar7.h = nlwVar2;
                nmcVar7.b |= 8;
                nzh p2 = ((nzb) ejmVar.a).p();
                p2.getClass();
                new Integer(i3);
                iss issVar = this.d;
                gndVar.e = null;
                gndVar.f = null;
                gndVar.g = null;
                gndVar.h = null;
                gndVar.i = null;
                gndVar.a = i3;
                gndVar.d = 2;
                obj = issVar.b(new erm(issVar, nph.CRITICAL, (nmc) p2, (pio) null, 2), gndVar);
                if (obj == obj2) {
                    return obj2;
                }
                nmdVar = (nmd) obj;
                nnmVar = nmdVar.c;
                if (nnmVar == null) {
                }
                nnmVar.getClass();
                nmdVar.getClass();
                if ((nmdVar.b & 2) != 0) {
                }
                if (nmeVar != null) {
                }
                nnfVar = nmdVar.e;
                if (nnfVar == null) {
                }
                if ((nmdVar.b & 4) == 0) {
                }
                i4 = nnmVar.b;
                if (i4 == 2) {
                }
            }
        }
        gndVar = new gnd(this, pioVar);
        obj = gndVar.b;
        obj2 = piv.a;
        i2 = gndVar.d;
        if (i2 != 0) {
        }
        nmx nmxVar2 = (nmx) obj;
        nmxVar2.getClass();
        nzb nzbVar22 = (nzb) ejmVar3.a;
        nzbVar22.s();
        nmc nmcVar22 = (nmc) nzbVar22.b;
        nmc nmcVar32 = nmc.a;
        nmcVar22.i = nmxVar2;
        nmcVar22.b |= 16;
        nly k32 = k(hluVar2);
        nzb nzbVar32 = (nzb) ejmVar2.a;
        nzbVar32.s();
        nmc nmcVar42 = (nmc) nzbVar32.b;
        nmcVar42.e = k32;
        nmcVar42.b |= 1;
        nlv h2 = h();
        h2.getClass();
        nzbVar32.s();
        nmc nmcVar52 = (nmc) nzbVar32.b;
        nmcVar52.f = h2;
        nmcVar52.b |= 2;
        nzb k42 = nne.a.k();
        k42.getClass();
        nzb k52 = nxv.a.k();
        k52.getClass();
        nub.Y(k52);
        nzb k62 = ofz.a.k();
        k62.getClass();
        mhp.aN(hluVar2.h, k62);
        mhp.aM(this.e, k62);
        nub.X(mhp.aL(k62).e(), k52);
        nmk.p(nub.W(k52), k42);
        nne o2 = nmk.o(k42);
        nzbVar32.s();
        nmc nmcVar62 = (nmc) nzbVar32.b;
        nmcVar62.g = o2;
        nmcVar62.b |= 4;
        nlwVar2.getClass();
        nzbVar32.s();
        nmc nmcVar72 = (nmc) nzbVar32.b;
        nmcVar72.h = nlwVar2;
        nmcVar72.b |= 8;
        nzh p22 = ((nzb) ejmVar.a).p();
        p22.getClass();
        new Integer(i3);
        iss issVar2 = this.d;
        gndVar.e = null;
        gndVar.f = null;
        gndVar.g = null;
        gndVar.h = null;
        gndVar.i = null;
        gndVar.a = i3;
        gndVar.d = 2;
        obj = issVar2.b(new erm(issVar2, nph.CRITICAL, (nmc) p22, (pio) null, 2), gndVar);
        if (obj == obj2) {
        }
        nmdVar = (nmd) obj;
        nnmVar = nmdVar.c;
        if (nnmVar == null) {
        }
        nnmVar.getClass();
        nmdVar.getClass();
        if ((nmdVar.b & 2) != 0) {
        }
        if (nmeVar != null) {
        }
        nnfVar = nmdVar.e;
        if (nnfVar == null) {
        }
        if ((nmdVar.b & 4) == 0) {
        }
        i4 = nnmVar.b;
        if (i4 == 2) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(hlu hluVar, pio pioVar) {
        gne gneVar;
        int i;
        if (pioVar instanceof gne) {
            gneVar = (gne) pioVar;
            int i2 = gneVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                gneVar.c = i2 - Integer.MIN_VALUE;
                Object obj = gneVar.a;
                piv pivVar = piv.a;
                i = gneVar.c;
                if (i != 0) {
                    pbt.bl(obj);
                    i();
                    nzb k = nmf.a.k();
                    k.getClass();
                    nly k2 = k(hluVar);
                    k.s();
                    nmf nmfVar = (nmf) k.b;
                    nmfVar.c = k2;
                    nmfVar.b |= 1;
                    nlv h = h();
                    h.getClass();
                    k.s();
                    nmf nmfVar2 = (nmf) k.b;
                    nmfVar2.d = h;
                    nmfVar2.b |= 2;
                    nlw z = iqt.z(lpl.ap());
                    k.s();
                    nmf nmfVar3 = (nmf) k.b;
                    nmfVar3.e = z;
                    nmfVar3.b |= 4;
                    nzh p = k.p();
                    p.getClass();
                    nmf nmfVar4 = (nmf) p;
                    ((msx) a.c().i("com/google/android/apps/ai/llmwidgets/grpc/LlmWidgetGrpcService", "getWidgetGenerationPrerequisiteState", 591, "LlmWidgetGrpcService.kt")).v("%sSending getWidgetGenerationPrerequisiteState request: %s", "[LlmWidgetGrpcService] ", nmfVar4);
                    iss issVar = this.d;
                    gneVar.c = 1;
                    obj = issVar.b(new erm(issVar, nph.CRITICAL, nmfVar4, (pio) null, 3), gneVar);
                    if (obj == pivVar) {
                        return pivVar;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    pbt.bl(obj);
                }
                nmg nmgVar = (nmg) obj;
                ((msx) a.c().i("com/google/android/apps/ai/llmwidgets/grpc/LlmWidgetGrpcService", "getWidgetGenerationPrerequisiteState", 595, "LlmWidgetGrpcService.kt")).v("%sReceived getWidgetGenerationPrerequisiteState response: %s", "[LlmWidgetGrpcService] ", nmgVar);
                int i3 = nmgVar.b;
                nmv nmvVar = i3 == 0 ? i3 != 1 ? i3 != 2 ? i3 != 3 ? i3 != 4 ? null : nmv.PERSONAL_CONSENT_UI_STATE_OPTED_OUT : nmv.PERSONAL_CONSENT_UI_STATE_OPTED_IN : nmv.PERSONAL_CONSENT_UI_STATE_NEVER_SET : nmv.PERSONAL_CONSENT_UI_STATE_INELIGIBLE : nmv.PERSONAL_CONSENT_UI_STATE_UNSPECIFIED;
                return nmvVar != null ? nmv.UNRECOGNIZED : nmvVar;
            }
        }
        gneVar = new gne(this, pioVar);
        Object obj2 = gneVar.a;
        piv pivVar2 = piv.a;
        i = gneVar.c;
        if (i != 0) {
        }
        nmg nmgVar2 = (nmg) obj2;
        ((msx) a.c().i("com/google/android/apps/ai/llmwidgets/grpc/LlmWidgetGrpcService", "getWidgetGenerationPrerequisiteState", 595, "LlmWidgetGrpcService.kt")).v("%sReceived getWidgetGenerationPrerequisiteState response: %s", "[LlmWidgetGrpcService] ", nmgVar2);
        int i32 = nmgVar2.b;
        nmv nmvVar2 = i32 == 0 ? i32 != 1 ? i32 != 2 ? i32 != 3 ? i32 != 4 ? null : nmv.PERSONAL_CONSENT_UI_STATE_OPTED_OUT : nmv.PERSONAL_CONSENT_UI_STATE_OPTED_IN : nmv.PERSONAL_CONSENT_UI_STATE_NEVER_SET : nmv.PERSONAL_CONSENT_UI_STATE_INELIGIBLE : nmv.PERSONAL_CONSENT_UI_STATE_UNSPECIFIED;
        if (nmvVar2 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:74:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(int i, String str, hlu hluVar, nlw nlwVar, nyi nyiVar, boolean z, Boolean bool, pio pioVar) {
        gng gngVar;
        Object obj;
        Object obj2;
        int i2;
        ejm ejmVar;
        int i3;
        boolean z2;
        hlu hluVar2;
        nlw nlwVar2;
        ejm ejmVar2;
        ejm ejmVar3;
        int i4;
        nnd nndVar;
        nnf nnfVar;
        nnr nnrVar;
        int n;
        Map map;
        nyi nyiVar2;
        obc obcVar;
        if (pioVar instanceof gng) {
            gngVar = (gng) pioVar;
            int i5 = gngVar.e;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                gngVar.e = i5 - Integer.MIN_VALUE;
                obj = gngVar.c;
                obj2 = piv.a;
                i2 = gngVar.e;
                if (i2 != 0) {
                    pbt.bl(obj);
                    i();
                    nzb k = nnc.a.k();
                    k.getClass();
                    ejmVar = new ejm(k, (char[]) null);
                    str.getClass();
                    nzb nzbVar = (nzb) ejmVar.a;
                    nzbVar.s();
                    nnc nncVar = (nnc) nzbVar.b;
                    nncVar.b |= 1;
                    nncVar.c = str;
                    nly k2 = k(hluVar);
                    nzbVar.s();
                    nnc nncVar2 = (nnc) nzbVar.b;
                    nncVar2.d = k2;
                    nncVar2.b |= 2;
                    nlv h = h();
                    h.getClass();
                    nzbVar.s();
                    nnc nncVar3 = (nnc) nzbVar.b;
                    nncVar3.e = h;
                    nncVar3.b |= 4;
                    if (!nyiVar.s()) {
                        nyiVar.getClass();
                        nzbVar.s();
                        ((nnc) nzbVar.b).f = nyiVar;
                    }
                    gngVar.f = hluVar;
                    gngVar.g = nlwVar;
                    gngVar.h = ejmVar;
                    gngVar.i = ejmVar;
                    gngVar.j = ejmVar;
                    i3 = i;
                    gngVar.a = i3;
                    z2 = z;
                    gngVar.b = z2;
                    gngVar.e = 1;
                    Object a2 = a(bool, gngVar);
                    if (a2 == obj2) {
                        return obj2;
                    }
                    hluVar2 = hluVar;
                    nlwVar2 = nlwVar;
                    ejmVar2 = ejmVar;
                    obj = a2;
                    ejmVar3 = ejmVar2;
                } else {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        i4 = gngVar.a;
                        pbt.bl(obj);
                        nndVar = (nnd) obj;
                        nnfVar = nndVar.d;
                        if (nnfVar == null) {
                            nnfVar = nnf.a;
                        }
                        if ((nndVar.b & 4) == 0) {
                            nnfVar = null;
                        }
                        nnrVar = nndVar.c;
                        if (nnrVar == null) {
                            nnrVar = nnr.a;
                        }
                        n = nmk.n(nnrVar.b);
                        if (n != 0) {
                            throw null;
                        }
                        int i6 = n - 1;
                        if (i6 != 0) {
                            if (i6 != 1) {
                                nnr nnrVar2 = nndVar.c;
                                if (nnrVar2 == null) {
                                    nnrVar2 = nnr.a;
                                }
                                int n2 = nmk.n(nnrVar2.b);
                                nmk.m(n2);
                                msx msxVar = (msx) a.c().i("com/google/android/apps/ai/llmwidgets/grpc/LlmWidgetGrpcService", "refreshWidget", 566, "LlmWidgetGrpcService.kt");
                                String concat = "Unknown WidgetRefreshResult kind: ".concat(nmk.m(n2));
                                msxVar.v("%s%s", "[LlmWidgetGrpcService] ", concat);
                                return new gnj(concat);
                            }
                            nnr nnrVar3 = nndVar.c;
                            if (nnrVar3 == null) {
                                nnrVar3 = nnr.a;
                            }
                            nnq nnqVar = nnrVar3.b == 2 ? (nnq) nnrVar3.c : nnq.a;
                            nnqVar.getClass();
                            String str2 = nnqVar.b;
                            str2.getClass();
                            nyi nyiVar3 = nnqVar.c;
                            nyiVar3.getClass();
                            return new gnk(str2, nyiVar3, nnfVar);
                        }
                        nnr nnrVar4 = nndVar.c;
                        if (nnrVar4 == null) {
                            nnrVar4 = nnr.a;
                        }
                        nno nnoVar = nnrVar4.b == 1 ? (nno) nnrVar4.c : nno.a;
                        nnoVar.getClass();
                        nxv nxvVar = nnoVar.c;
                        if (nxvVar == null) {
                            nxvVar = nxv.a;
                        }
                        gnn j = j(i4, nxvVar);
                        if (j != null) {
                            nyi nyiVar4 = j.a;
                            obc obcVar2 = j.b;
                            map = j.c;
                            obcVar = obcVar2;
                            nyiVar2 = nyiVar4;
                        } else {
                            map = phk.a;
                            nyiVar2 = null;
                            obcVar = null;
                        }
                        Map map2 = map;
                        nlr nlrVar = nnoVar.d;
                        if (nlrVar == null) {
                            nlrVar = nlr.a;
                        }
                        nlrVar.getClass();
                        gnt df = hob.df(nlrVar);
                        nyi nyiVar5 = nnoVar.f;
                        nyiVar5.getClass();
                        return new gnl(nyiVar2, obcVar, map2, df, nyiVar5, j != null ? j.d : phj.a, nnfVar, iqt.s(nnoVar));
                    }
                    boolean z3 = gngVar.b;
                    i3 = gngVar.a;
                    ejmVar = gngVar.j;
                    ejm ejmVar4 = gngVar.i;
                    ejmVar3 = gngVar.h;
                    nlwVar2 = gngVar.g;
                    hluVar2 = gngVar.f;
                    pbt.bl(obj);
                    z2 = z3;
                    ejmVar2 = ejmVar4;
                }
                nmx nmxVar = (nmx) obj;
                nmxVar.getClass();
                nzb nzbVar2 = (nzb) ejmVar.a;
                nzbVar2.s();
                nnc nncVar4 = (nnc) nzbVar2.b;
                nnc nncVar5 = nnc.a;
                nncVar4.i = nmxVar;
                nncVar4.b |= 32;
                nzb k3 = nne.a.k();
                k3.getClass();
                nzb k4 = nxv.a.k();
                k4.getClass();
                nub.Y(k4);
                nzb k5 = ofz.a.k();
                k5.getClass();
                mhp.aN(hluVar2.h, k5);
                mhp.aM(false, k5);
                nub.X(mhp.aL(k5).e(), k4);
                nmk.p(nub.W(k4), k3);
                nne o = nmk.o(k3);
                nzb nzbVar3 = (nzb) ejmVar2.a;
                nzbVar3.s();
                nnc nncVar6 = (nnc) nzbVar3.b;
                nncVar6.g = o;
                nncVar6.b |= 8;
                nlwVar2.getClass();
                nzbVar3.s();
                nnc nncVar7 = (nnc) nzbVar3.b;
                nncVar7.h = nlwVar2;
                nncVar7.b |= 16;
                nzh p = ((nzb) ejmVar3.a).p();
                p.getClass();
                nnc nncVar8 = (nnc) p;
                nph nphVar = !z2 ? nph.CRITICAL : nph.SHEDDABLE_PLUS;
                iss issVar = this.d;
                gngVar.f = null;
                gngVar.g = null;
                gngVar.h = null;
                gngVar.i = null;
                gngVar.j = null;
                gngVar.a = i3;
                gngVar.e = 2;
                obj = issVar.b(new erm(issVar, nphVar, nncVar8, (pio) null, 5), gngVar);
                if (obj != obj2) {
                    return obj2;
                }
                i4 = i3;
                nndVar = (nnd) obj;
                nnfVar = nndVar.d;
                if (nnfVar == null) {
                }
                if ((nndVar.b & 4) == 0) {
                }
                nnrVar = nndVar.c;
                if (nnrVar == null) {
                }
                n = nmk.n(nnrVar.b);
                if (n != 0) {
                }
            }
        }
        gngVar = new gng(this, pioVar);
        obj = gngVar.c;
        obj2 = piv.a;
        i2 = gngVar.e;
        if (i2 != 0) {
        }
        nmx nmxVar2 = (nmx) obj;
        nmxVar2.getClass();
        nzb nzbVar22 = (nzb) ejmVar.a;
        nzbVar22.s();
        nnc nncVar42 = (nnc) nzbVar22.b;
        nnc nncVar52 = nnc.a;
        nncVar42.i = nmxVar2;
        nncVar42.b |= 32;
        nzb k32 = nne.a.k();
        k32.getClass();
        nzb k42 = nxv.a.k();
        k42.getClass();
        nub.Y(k42);
        nzb k52 = ofz.a.k();
        k52.getClass();
        mhp.aN(hluVar2.h, k52);
        mhp.aM(false, k52);
        nub.X(mhp.aL(k52).e(), k42);
        nmk.p(nub.W(k42), k32);
        nne o2 = nmk.o(k32);
        nzb nzbVar32 = (nzb) ejmVar2.a;
        nzbVar32.s();
        nnc nncVar62 = (nnc) nzbVar32.b;
        nncVar62.g = o2;
        nncVar62.b |= 8;
        nlwVar2.getClass();
        nzbVar32.s();
        nnc nncVar72 = (nnc) nzbVar32.b;
        nncVar72.h = nlwVar2;
        nncVar72.b |= 16;
        nzh p2 = ((nzb) ejmVar3.a).p();
        p2.getClass();
        nnc nncVar82 = (nnc) p2;
        if (!z2) {
        }
        iss issVar2 = this.d;
        gngVar.f = null;
        gngVar.g = null;
        gngVar.h = null;
        gngVar.i = null;
        gngVar.j = null;
        gngVar.a = i3;
        gngVar.e = 2;
        obj = issVar2.b(new erm(issVar2, nphVar, nncVar82, (pio) null, 5), gngVar);
        if (obj != obj2) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:138:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(hlu hluVar, int i, nlw nlwVar, Boolean bool, pio pioVar) {
        gnf gnfVar;
        Object obj;
        Object obj2;
        int i2;
        ejm ejmVar;
        ejm ejmVar2;
        nmi nmiVar;
        String str;
        String str2;
        String str3;
        if (pioVar instanceof gnf) {
            gnfVar = (gnf) pioVar;
            int i3 = gnfVar.c;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                gnfVar.c = i3 - Integer.MIN_VALUE;
                obj = gnfVar.a;
                obj2 = piv.a;
                i2 = gnfVar.c;
                int i4 = 4;
                if (i2 != 0) {
                    pbt.bl(obj);
                    i();
                    nzb k = nmh.a.k();
                    k.getClass();
                    ejmVar = new ejm(k, (char[]) null);
                    nly k2 = k(hluVar);
                    nzb nzbVar = (nzb) ejmVar.a;
                    nzbVar.s();
                    nmh nmhVar = (nmh) nzbVar.b;
                    nmhVar.c = k2;
                    nmhVar.b |= 1;
                    nlv h = h();
                    h.getClass();
                    nzbVar.s();
                    nmh nmhVar2 = (nmh) nzbVar.b;
                    nmhVar2.d = h;
                    nmhVar2.b |= 2;
                    if (i == 0) {
                        throw null;
                    }
                    nzbVar.s();
                    nmh nmhVar3 = (nmh) nzbVar.b;
                    nmhVar3.e = mhp.ak(i);
                    nmhVar3.b |= 4;
                    nlwVar.getClass();
                    nzbVar.s();
                    nmh nmhVar4 = (nmh) nzbVar.b;
                    nmhVar4.g = nlwVar;
                    nmhVar4.b |= 16;
                    gnfVar.d = ejmVar;
                    gnfVar.e = ejmVar;
                    gnfVar.c = 1;
                    obj = a(bool, gnfVar);
                    if (obj == obj2) {
                        return obj2;
                    }
                    ejmVar2 = ejmVar;
                } else {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        pbt.bl(obj);
                        nmiVar = (nmi) obj;
                        nzb k3 = gzs.a.k();
                        k3.getClass();
                        if ((nmiVar.b & 2) != 0) {
                            obc obcVar = nmiVar.e;
                            if (obcVar == null) {
                                obcVar = obc.a;
                            }
                            long a2 = occ.a(obcVar);
                            k3.s();
                            ((gzs) k3.b).d = a2;
                        }
                        if ((nmiVar.b & 1) != 0) {
                            obc obcVar2 = nmiVar.d;
                            if (obcVar2 == null) {
                                obcVar2 = obc.a;
                            }
                            long a3 = occ.a(obcVar2);
                            k3.s();
                            ((gzs) k3.b).e = a3;
                        }
                        for (nnt nntVar : nmiVar.c) {
                            hob.bM(k3);
                            nntVar.getClass();
                            nzb k4 = gzt.a.k();
                            k4.getClass();
                            String str4 = nntVar.b;
                            str4.getClass();
                            hob.bv(str4, k4);
                            String str5 = nntVar.e;
                            str5.getClass();
                            hob.bt(str5, k4);
                            nnh nnhVar = nntVar.d;
                            if (nnhVar == null) {
                                nnhVar = nnh.a;
                            }
                            nnhVar.getClass();
                            int i5 = nnhVar.b;
                            if (i5 == 2) {
                                str = ((nmr) nnhVar.c).b;
                            } else if (i5 == 3) {
                                nmr nmrVar = ((nlx) nnhVar.c).b;
                                if (nmrVar == null) {
                                    nmrVar = nmr.a;
                                }
                                str = nmrVar.b;
                            } else {
                                str = "";
                            }
                            str.getClass();
                            hob.bu(hob.ca(str), k4);
                            String str6 = nnhVar.b == 1 ? (String) nnhVar.c : "";
                            str6.getClass();
                            if (str6.length() > 0) {
                                str2 = nnhVar.b == 1 ? (String) nnhVar.c : "";
                                str2.getClass();
                            } else {
                                int i6 = nnhVar.b;
                                if (i6 == 3) {
                                    str2 = (i6 == 3 ? (nlx) nnhVar.c : nlx.a).c;
                                    str2.getClass();
                                } else {
                                    str2 = "";
                                }
                            }
                            str2.getClass();
                            k4.s();
                            ((gzt) k4.b).g = str2;
                            Map map = isl.a;
                            String str7 = nntVar.f;
                            str7.getClass();
                            Map map2 = isl.a;
                            String upperCase = plb.r(str7).toString().toUpperCase(Locale.ROOT);
                            upperCase.getClass();
                            ofi ofiVar = (ofi) map2.get(upperCase);
                            if (ofiVar == null) {
                                ofiVar = ofi.CATEGORY_UNSPECIFIED;
                            }
                            hob.bw(ofiVar, k4);
                            for (nns nnsVar : nntVar.c) {
                                hob.by(k4);
                                nnsVar.getClass();
                                nzb k5 = gzr.a.k();
                                k5.getClass();
                                String str8 = nnsVar.e;
                                str8.getClass();
                                hob.bP(str8, k5);
                                String str9 = nnsVar.f;
                                str9.getClass();
                                hob.bR(str9, k5);
                                hob.bQ(ofiVar, k5);
                                int i7 = nnsVar.c;
                                hob.bS(i7 == 5 ? gzq.HERO : i7 == i4 ? gzq.PERSONAL : i7 == 3 ? gzq.STATIC : gzq.TYPE_UNSPECIFIED, k5);
                                int i8 = nnsVar.c;
                                if (i8 == 5) {
                                    nnh nnhVar2 = ((nmj) nnsVar.d).b;
                                    if (nnhVar2 == null) {
                                        nnhVar2 = nnh.a;
                                    }
                                    str3 = (nnhVar2.b == 2 ? (nmr) nnhVar2.c : nmr.a).b;
                                } else if (i8 == 3) {
                                    nnh nnhVar3 = ((nng) nnsVar.d).b;
                                    if (nnhVar3 == null) {
                                        nnhVar3 = nnh.a;
                                    }
                                    str3 = (nnhVar3.b == 2 ? (nmr) nnhVar3.c : nmr.a).b;
                                } else {
                                    str3 = "";
                                }
                                str3.getClass();
                                hob.bO(hob.ca(str3), k5);
                                if ((nnsVar.b & i4) != 0) {
                                    nnp nnpVar = nnsVar.g;
                                    if (nnpVar == null) {
                                        nnpVar = nnp.a;
                                    }
                                    nxv nxvVar = nnpVar.b;
                                    if (nxvVar == null) {
                                        nxvVar = nxv.a;
                                    }
                                    nxvVar.getClass();
                                    if (plb.d(nxvVar.b, "type.googleapis.com/wireless.clockwork.llmwidgets.surface.android.proto.AndroidWidget")) {
                                        try {
                                            oga ogaVar = (oga) nzh.s(oga.a, nxvVar.c, nyv.a());
                                            ogaVar.getClass();
                                            if (!ogaVar.c.s()) {
                                                nzb k6 = gzp.a.k();
                                                k6.getClass();
                                                nyi nyiVar = ogaVar.c;
                                                nyiVar.getClass();
                                                k6.s();
                                                ((gzp) k6.b).b = nyiVar;
                                                nzh p = k6.p();
                                                p.getClass();
                                                k5.s();
                                                gzr gzrVar = (gzr) k5.b;
                                                gzrVar.h = (gzp) p;
                                                gzrVar.b |= 1;
                                            }
                                        } catch (nzy e) {
                                            ((msx) ((msx) a.c()).h(e).i("com/google/android/apps/ai/llmwidgets/grpc/LlmWidgetGrpcService", "toSuggestedWidget$<anonymous>", 805, "LlmWidgetGrpcService.kt")).v("%sFailed to parse static preview for %s", "[LlmWidgetGrpcService] ", nnsVar.e);
                                        }
                                    }
                                }
                                if ((nnsVar.b & 8) != 0) {
                                    hob.bT(k5);
                                    nlt nltVar = nnsVar.h;
                                    if (nltVar == null) {
                                        nltVar = nlt.a;
                                    }
                                    nzs nzsVar = nltVar.b;
                                    nzsVar.getClass();
                                    ArrayList arrayList = new ArrayList();
                                    for (Object obj3 : nzsVar) {
                                        String str10 = (String) obj3;
                                        str10.getClass();
                                        if (!plb.z(str10)) {
                                            arrayList.add(obj3);
                                        }
                                    }
                                    k5.s();
                                    gzr gzrVar2 = (gzr) k5.b;
                                    gzrVar2.b();
                                    nxr.f(arrayList, gzrVar2.i);
                                }
                                k4.G(hob.bN(k5));
                                i4 = 4;
                            }
                            k3.E(hob.bs(k4));
                            i4 = 4;
                        }
                        return hob.bL(k3);
                    }
                    ejmVar = gnfVar.e;
                    ejmVar2 = gnfVar.d;
                    pbt.bl(obj);
                }
                nmx nmxVar = (nmx) obj;
                nmxVar.getClass();
                nzb nzbVar2 = (nzb) ejmVar.a;
                nzbVar2.s();
                nmh nmhVar5 = (nmh) nzbVar2.b;
                nmh nmhVar6 = nmh.a;
                nmhVar5.f = nmxVar;
                nmhVar5.b |= 8;
                nzh p2 = ((nzb) ejmVar2.a).p();
                p2.getClass();
                iss issVar = this.d;
                gnfVar.d = null;
                gnfVar.e = null;
                gnfVar.c = 2;
                obj = issVar.b(new erm(issVar, nph.CRITICAL, (nmh) p2, (pio) null, 4), gnfVar);
                if (obj == obj2) {
                    return obj2;
                }
                nmiVar = (nmi) obj;
                nzb k32 = gzs.a.k();
                k32.getClass();
                if ((nmiVar.b & 2) != 0) {
                }
                if ((nmiVar.b & 1) != 0) {
                }
                while (r1.hasNext()) {
                }
                return hob.bL(k32);
            }
        }
        gnfVar = new gnf(this, pioVar);
        obj = gnfVar.a;
        obj2 = piv.a;
        i2 = gnfVar.c;
        int i42 = 4;
        if (i2 != 0) {
        }
        nmx nmxVar2 = (nmx) obj;
        nmxVar2.getClass();
        nzb nzbVar22 = (nzb) ejmVar.a;
        nzbVar22.s();
        nmh nmhVar52 = (nmh) nzbVar22.b;
        nmh nmhVar62 = nmh.a;
        nmhVar52.f = nmxVar2;
        nmhVar52.b |= 8;
        nzh p22 = ((nzb) ejmVar2.a).p();
        p22.getClass();
        iss issVar2 = this.d;
        gnfVar.d = null;
        gnfVar.e = null;
        gnfVar.c = 2;
        obj = issVar2.b(new erm(issVar2, nph.CRITICAL, (nmh) p22, (pio) null, 4), gnfVar);
        if (obj == obj2) {
        }
        nmiVar = (nmi) obj;
        nzb k322 = gzs.a.k();
        k322.getClass();
        if ((nmiVar.b & 2) != 0) {
        }
        if ((nmiVar.b & 1) != 0) {
        }
        while (r1.hasNext()) {
        }
        return hob.bL(k322);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(hlu hluVar, int i, int i2, pio pioVar) {
        gnh gnhVar;
        int i3;
        int i4;
        nnj nnjVar;
        nnj nnjVar2;
        if (pioVar instanceof gnh) {
            gnhVar = (gnh) pioVar;
            int i5 = gnhVar.c;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                gnhVar.c = i5 - Integer.MIN_VALUE;
                Object obj = gnhVar.a;
                piv pivVar = piv.a;
                i3 = gnhVar.c;
                if (i3 != 0) {
                    pbt.bl(obj);
                    i();
                    nzb k = nni.a.k();
                    k.getClass();
                    nly k2 = k(hluVar);
                    k.s();
                    nni nniVar = (nni) k.b;
                    nniVar.c = k2;
                    nniVar.b |= 1;
                    nlv h = h();
                    h.getClass();
                    k.s();
                    nni nniVar2 = (nni) k.b;
                    nniVar2.d = h;
                    nniVar2.b |= 2;
                    nzb k3 = nmy.a.k();
                    k3.getClass();
                    if (i == 0) {
                        throw null;
                    }
                    k3.s();
                    nmy nmyVar = (nmy) k3.b;
                    nmyVar.c = mhp.ak(i);
                    nmyVar.b |= 1;
                    if (i2 == 0) {
                        throw null;
                    }
                    k3.s();
                    nmy nmyVar2 = (nmy) k3.b;
                    nmyVar2.d = mhp.ak(i2);
                    nmyVar2.b |= 2;
                    nzh p = k3.p();
                    p.getClass();
                    k.s();
                    nni nniVar3 = (nni) k.b;
                    nniVar3.e = (nmy) p;
                    nniVar3.b |= 4;
                    nlw z = iqt.z(lpl.ap());
                    k.s();
                    nni nniVar4 = (nni) k.b;
                    nniVar4.f = z;
                    nniVar4.b |= 8;
                    nzh p2 = k.p();
                    p2.getClass();
                    nni nniVar5 = (nni) p2;
                    ((msx) a.c().i("com/google/android/apps/ai/llmwidgets/grpc/LlmWidgetGrpcService", "updateWidgetGenerationPrerequisiteState", 625, "LlmWidgetGrpcService.kt")).v("%sSending updateWidgetGenerationPrerequisiteState request: %s", "[LlmWidgetGrpcService] ", nniVar5);
                    iss issVar = this.d;
                    gnhVar.c = 1;
                    obj = issVar.b(new erm(issVar, nph.CRITICAL, nniVar5, (pio) null, 6), gnhVar);
                    if (obj == pivVar) {
                        return pivVar;
                    }
                } else {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    pbt.bl(obj);
                }
                nnk nnkVar = (nnk) obj;
                ((msx) a.c().i("com/google/android/apps/ai/llmwidgets/grpc/LlmWidgetGrpcService", "updateWidgetGenerationPrerequisiteState", 629, "LlmWidgetGrpcService.kt")).v("%sReceived updateWidgetGenerationPrerequisiteState response: %s", "[LlmWidgetGrpcService] ", nnkVar);
                i4 = nnkVar.b;
                if (i4 != 0) {
                    nnjVar = nnj.PERSONAL_CONSENT_UPDATE_RESULT_UNSPECIFIED;
                } else if (i4 == 1) {
                    nnjVar = nnj.PERSONAL_CONSENT_UPDATE_RESULT_SUCCESS;
                } else {
                    if (i4 != 2) {
                        nnjVar2 = null;
                        return nnjVar2 == null ? nnj.UNRECOGNIZED : nnjVar2;
                    }
                    nnjVar = nnj.PERSONAL_CONSENT_UPDATE_RESULT_FAILURE;
                }
                nnjVar2 = nnjVar;
                if (nnjVar2 == null) {
                }
            }
        }
        gnhVar = new gnh(this, pioVar);
        Object obj2 = gnhVar.a;
        piv pivVar2 = piv.a;
        i3 = gnhVar.c;
        if (i3 != 0) {
        }
        nnk nnkVar2 = (nnk) obj2;
        ((msx) a.c().i("com/google/android/apps/ai/llmwidgets/grpc/LlmWidgetGrpcService", "updateWidgetGenerationPrerequisiteState", 629, "LlmWidgetGrpcService.kt")).v("%sReceived updateWidgetGenerationPrerequisiteState response: %s", "[LlmWidgetGrpcService] ", nnkVar2);
        i4 = nnkVar2.b;
        if (i4 != 0) {
        }
        nnjVar2 = nnjVar;
        if (nnjVar2 == null) {
        }
    }
}
