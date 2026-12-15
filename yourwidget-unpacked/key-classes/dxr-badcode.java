package defpackage;

import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class dxr {
    public final int a;
    public final int b;
    public final Object c;
    public final Object d;

    public dxr(ColorStateList colorStateList, Configuration configuration, Resources.Theme theme) {
        this.c = colorStateList;
        this.d = configuration;
        this.a = theme == null ? 0 : theme.hashCode();
        this.b = configuration.uiMode;
    }

    public dxr(po poVar) {
        this.d = new qhr(this);
        this.a = 7;
        this.b = 257;
        this.c = poVar;
    }
}
