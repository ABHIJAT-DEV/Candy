package com.google.android.apps.ai.llmwidgets.suggestedwidgets.data;

import com.google.android.libraries.mdi.search.g3appsearch.app.G3AttributionInfo;
import defpackage.lmm;
import defpackage.nh;
import defpackage.np;
import defpackage.nr;
import defpackage.nt;
import defpackage.nv;
import defpackage.nx;
import defpackage.ny;
import defpackage.qhd;
import java.util.ArrayList;
import java.util.List;

/* compiled from: PG */
/* renamed from: com.google.android.apps.ai.llmwidgets.suggestedwidgets.data.$$__AppSearch__SuggestionDocument, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C$$__AppSearch__SuggestionDocument implements nt {
    @Override // defpackage.nt
    public final nr a() {
        nh nhVar = new nh("SuggestionDocument");
        np npVar = new np("label");
        npVar.b(2);
        npVar.e(1);
        npVar.c(2);
        npVar.d(0);
        nhVar.c(npVar.a());
        np npVar2 = new np("serializedIntent");
        npVar2.b(2);
        npVar2.e(0);
        npVar2.c(0);
        npVar2.d(0);
        nhVar.c(npVar2.a());
        qhd qhdVar = new qhd("iconBytes");
        qhdVar.t(2);
        nhVar.c(qhdVar.s());
        lmm lmmVar = new lmm("g3attrinfo", "G3AttributionInfo");
        lmmVar.c(2);
        lmmVar.c = true;
        nhVar.c(lmmVar.b());
        return nhVar.a();
    }

    @Override // defpackage.nt
    public final /* bridge */ /* synthetic */ ny b(Object obj) {
        SuggestionDocument suggestionDocument = (SuggestionDocument) obj;
        nx nxVar = new nx(suggestionDocument.a, suggestionDocument.b, "SuggestionDocument");
        nxVar.b("label", suggestionDocument.c);
        nxVar.b("serializedIntent", suggestionDocument.d);
        byte[] bArr = suggestionDocument.e;
        if (bArr != null) {
            nxVar.f("iconBytes", bArr);
        }
        G3AttributionInfo g3AttributionInfo = suggestionDocument.f;
        if (g3AttributionInfo != null) {
            nxVar.a("g3attrinfo", ny.e(g3AttributionInfo));
        }
        return nxVar.d();
    }

    @Override // defpackage.nt
    public final /* bridge */ /* synthetic */ Object c(ny nyVar, nv nvVar) {
        String k = nyVar.k();
        String j = nyVar.j();
        String[] p = nyVar.p("label");
        String str = (p == null || p.length == 0) ? null : p[0];
        String[] p2 = nyVar.p("serializedIntent");
        String str2 = (p2 == null || p2.length == 0) ? null : p2[0];
        byte[][] q = nyVar.q("iconBytes");
        byte[] bArr = (q == null || q.length == 0) ? null : q[0];
        ny f = nyVar.f("g3attrinfo");
        return new SuggestionDocument(k, j, str, str2, bArr, f != null ? (G3AttributionInfo) f.i(G3AttributionInfo.class, nvVar) : null);
    }

    @Override // defpackage.nt
    public final String d() {
        return "SuggestionDocument";
    }

    @Override // defpackage.nt
    public final List e() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(G3AttributionInfo.class);
        return arrayList;
    }
}
