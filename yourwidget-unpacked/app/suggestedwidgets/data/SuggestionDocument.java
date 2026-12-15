package com.google.android.apps.ai.llmwidgets.suggestedwidgets.data;

import com.google.android.libraries.mdi.search.g3appsearch.app.G3AttributionInfo;
import defpackage.plb;
import java.util.Arrays;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class SuggestionDocument {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final byte[] e;
    public final G3AttributionInfo f;

    public SuggestionDocument(String str, String str2, String str3, String str4, byte[] bArr, G3AttributionInfo g3AttributionInfo) {
        str3.getClass();
        str4.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = bArr;
        this.f = g3AttributionInfo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SuggestionDocument) {
            SuggestionDocument suggestionDocument = (SuggestionDocument) obj;
            if (plb.d(this.a, suggestionDocument.a) && plb.d(this.b, suggestionDocument.b) && plb.d(this.c, suggestionDocument.c) && plb.d(this.d, suggestionDocument.d) && plb.d(this.e, suggestionDocument.e) && plb.d(this.f, suggestionDocument.f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = (((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode();
        byte[] bArr = this.e;
        int hashCode2 = ((hashCode * 31) + (bArr == null ? 0 : Arrays.hashCode(bArr))) * 31;
        G3AttributionInfo g3AttributionInfo = this.f;
        return hashCode2 + (g3AttributionInfo != null ? g3AttributionInfo.hashCode() : 0);
    }

    public final String toString() {
        return "SuggestionDocument(namespace=" + this.a + ", id=" + this.b + ", displayText=" + this.c + ", creatorQuery=" + this.d + ", iconBytes=" + Arrays.toString(this.e) + ", g3AttributionInfo=" + this.f + ')';
    }
}
