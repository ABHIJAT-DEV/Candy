package defpackage;

import android.app.Activity;
import android.app.LocaleConfig;
import android.appwidget.AppWidgetManager;
import android.content.ContentResolver;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.AssetFileDescriptor;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Insets;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.icu.text.ListFormatter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.os.ext.SdkExtensions;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.SizeF;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimationController;
import android.view.WindowInsetsController;
import android.widget.FrameLayout;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import com.google.android.apps.yourwidget.R;
import com.google.android.gms.auth.UserRecoverableAuthException;
import com.google.android.libraries.onegoogle.account.disc.AccountParticleDisc;
import com.google.android.libraries.onegoogle.accountmenu.SelectedAccountDisc;
import j$.util.Collection;
import j$.util.DesugarCollections;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.RandomAccess;
import java.util.Set;
import java.util.TimeZone;

/* compiled from: PG */
/* loaded from: classes2.dex */
public class hob {
    private static cts a;
    private static cts b;
    public static volatile oqr c;
    private static cts d;
    private static cts e;

    private hob() {
    }

    public static UserRecoverableAuthException A(Throwable th) {
        while (th != null) {
            if (th instanceof UserRecoverableAuthException) {
                return (UserRecoverableAuthException) th;
            }
            th = th.getCause();
        }
        return null;
    }

    public static void B(pjs pjsVar, cbl cblVar, int i) {
        int i2;
        cbl cblVar2;
        int i3 = i & 6;
        cbl b2 = cblVar.b(1464338290);
        if (i3 == 0) {
            i2 = (true != b2.C(pjsVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if (b2.G((i2 & 3) != 2, i2 & 1)) {
            cnv n = aoj.n(cnv.e);
            czh a2 = aoe.a(alj.b, cng.m, b2, 6);
            cck cckVar = (cck) b2;
            int f = a.f(cckVar.z);
            cjx ad = cckVar.ad();
            cnv l = pr.l(b2, n);
            pjs pjsVar2 = dbp.a;
            b2.u();
            if (cckVar.y) {
                b2.i(pjsVar2);
            } else {
                b2.w();
            }
            cft.b(b2, a2, dbp.e);
            cft.b(b2, ad, dbp.d);
            cft.b(b2, Integer.valueOf(f), dbp.f);
            cft.a(b2, dbp.g);
            cft.b(b2, l, dbp.c);
            anv anvVar = bgy.a;
            pr.c(pjsVar, null, false, null, bgy.d(pz.e(b2).a, pz.e(b2).b, 0L, 0L, b2, 12), null, null, null, hib.b, b2, (i2 & 14) | 805306368, 494);
            cblVar2 = b2;
            cckVar.U(true);
        } else {
            cblVar2 = b2;
            cblVar2.r();
        }
        cei H = cblVar2.H();
        if (H != null) {
            H.c = new bky(pjsVar, i, 19);
        }
    }

    public static void C(cbl cblVar, int i) {
        cbl b2 = cblVar.b(-142038172);
        if (b2.G(i != 0, i & 1)) {
            cts ctsVar = pj.b;
            if (ctsVar == null) {
                float f = 24.0f;
                ctr ctrVar = new ctr("Outlined.Error", f, f, f, f, 0L, 0, false, 96);
                csc cscVar = new csc(-72057594037927936L);
                ArrayList arrayList = new ArrayList(32);
                cgg.r(12.0f, 2.0f, arrayList);
                cgg.l(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f, arrayList);
                cgg.w(4.48f, 10.0f, 10.0f, 10.0f, arrayList);
                cgg.w(10.0f, -4.48f, 10.0f, -10.0f, arrayList);
                cgg.v(arrayList);
                cgg.k(arrayList);
                cgg.r(13.0f, 17.0f, arrayList);
                cgg.o(-2.0f, arrayList);
                cgg.A(-2.0f, arrayList);
                cgg.o(2.0f, arrayList);
                cgg.A(2.0f, arrayList);
                cgg.k(arrayList);
                cgg.r(13.0f, 13.0f, arrayList);
                cgg.o(-2.0f, arrayList);
                cgg.p(11.0f, 7.0f, arrayList);
                cgg.o(2.0f, arrayList);
                cgg.A(6.0f, arrayList);
                cgg.k(arrayList);
                ctrVar.c(arrayList, 0, "", cscVar, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 0.0f, 1.0f, 0.0f);
                pj.b = ctrVar.a();
                ctsVar = pj.b;
                ctsVar.getClass();
            }
            bip.b(ctsVar, null, null, pz.e(b2).a, b2, 48, 4);
        } else {
            b2.r();
        }
        cei H = b2.H();
        if (H != null) {
            H.c = new gkl(i, 3);
        }
    }

    public static void D(hie hieVar, cbl cblVar, int i) {
        int i2;
        cbl cblVar2;
        String d2;
        int i3 = i & 6;
        cbl b2 = cblVar.b(-203918906);
        if (i3 == 0) {
            i2 = (true != ((i & 8) == 0 ? b2.A(hieVar) : b2.C(hieVar)) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if (b2.G((i2 & 3) != 2, i2 & 1)) {
            int G = G(hieVar);
            if (G == 0) {
                b2.t(1602431735);
                d2 = dgg.d(R.string.widget_limit_instruction, b2);
                ((cck) b2).U(false);
            } else {
                if (G != 1) {
                    b2.t(1602429802);
                    ((cck) b2).U(false);
                    throw new pgf();
                }
                b2.t(1602435250);
                d2 = dgg.e(R.string.daily_limit_instruction, new Object[]{((hic) hieVar).a}, b2);
                ((cck) b2).U(false);
            }
            dmf dmfVar = pz.h(b2).k;
            cblVar2 = b2;
            bnt.c(d2, aoj.n(cnv.e), pz.e(b2).s, null, 0L, null, 0L, new drc(5), 0L, 0, false, 0, 0, null, dmfVar, cblVar2, 48, 0, 130040);
        } else {
            cblVar2 = b2;
            cblVar2.r();
        }
        cei H = cblVar2.H();
        if (H != null) {
            H.c = new bky(hieVar, i, 20);
        }
    }

    public static void E(hie hieVar, cbl cblVar, int i) {
        int i2;
        cbl cblVar2;
        int i3;
        int i4 = i & 6;
        cbl b2 = cblVar.b(1290858428);
        if (i4 == 0) {
            i2 = (true != ((i & 8) == 0 ? b2.A(hieVar) : b2.C(hieVar)) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if (b2.G((i2 & 3) != 2, i2 & 1)) {
            int G = G(hieVar);
            if (G == 0) {
                i3 = R.string.widget_limit_reached_title;
            } else {
                if (G != 1) {
                    throw new pgf();
                }
                i3 = R.string.daily_limit_reached_title;
            }
            cblVar2 = b2;
            bnt.c(dgg.d(i3, b2), null, pz.e(b2).q, null, 0L, null, 0L, new drc(3), 0L, 0, false, 1, 0, null, pz.h(b2).f, cblVar2, 0, 24576, 113658);
        } else {
            cblVar2 = b2;
            cblVar2.r();
        }
        cei H = cblVar2.H();
        if (H != null) {
            H.c = new bky(hieVar, i, 18);
        }
    }

    public static void F(hie hieVar, pjs pjsVar, cnv cnvVar, cbl cblVar, int i) {
        int i2;
        pjs pjsVar2;
        cnv cnvVar2;
        int i3 = i & 6;
        cbl b2 = cblVar.b(-1766566863);
        if (i3 == 0) {
            i2 = (true != ((i & 8) == 0 ? b2.A(hieVar) : b2.C(hieVar)) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != b2.C(pjsVar) ? 16 : 32;
        }
        int i4 = i2 | 384;
        if (b2.G((i4 & 19) != 18, i4 & 1)) {
            cns cnsVar = cnv.e;
            int i5 = i4 >> 3;
            pjsVar2 = pjsVar;
            hex.c(pjsVar2, cnsVar, false, hib.a, ely.J(-918837515, new hep(hieVar, 7), b2), ely.J(1335454676, new hep(hieVar, 8), b2), ely.J(-705220429, new hep(pjsVar, 9), b2), b2, (i5 & 14) | 14376960 | (i5 & 112), 12);
            cnvVar2 = cnsVar;
        } else {
            pjsVar2 = pjsVar;
            b2.r();
            cnvVar2 = cnvVar;
        }
        cei H = b2.H();
        if (H != null) {
            H.c = new gwf(hieVar, pjsVar2, cnvVar2, i, 16);
        }
    }

    public static /* synthetic */ int G(Object obj) {
        if (obj instanceof hid) {
            return 0;
        }
        return obj instanceof hic ? 1 : -2;
    }

    public static void H(final int i, final int i2, cbl cblVar, final int i3) {
        int i4;
        cbl cblVar2;
        int i5 = i3 & 6;
        cbl b2 = cblVar.b(-228239893);
        if (i5 == 0) {
            i4 = (true != b2.y(i) ? 2 : 4) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= true != b2.y(i2) ? 16 : 32;
        }
        if (b2.G((i4 & 19) != 18, i4 & 1)) {
            String e2 = dgg.e(R.string.usage_limits_info_text, new Object[]{Integer.valueOf(i), Integer.valueOf(i2)}, b2);
            dmf dmfVar = pz.h(b2).f;
            long j = hhw.a;
            cblVar2 = b2;
            bnt.c(e2, null, 0L, null, 0L, null, 0L, null, 0L, 2, false, hhw.c, 0, null, dmf.x(dmfVar, pz.e(b2).q, hhw.a, null, null, null, 0L, null, 0, 0, hhw.b, null, null, 0, 0, 16646140), cblVar2, 0, 24960, 110590);
        } else {
            cblVar2 = b2;
            cblVar2.r();
        }
        cei H = cblVar2.H();
        if (H != null) {
            H.c = new pkh() { // from class: hhx
                @Override // defpackage.pkh
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int i6 = i3 | 1;
                    int i7 = 306783378 & i6;
                    int i8 = i;
                    int i9 = 613566756 & i6;
                    int i10 = i2;
                    hob.H(i8, i10, (cbl) obj, (i6 & (-920350135)) | i7 | (i9 >> 1) | ((i7 << 1) & i9));
                    return pgt.a;
                }
            };
        }
    }

    public static void I(int i, int i2, mfd mfdVar, hin hinVar, cbl cblVar, int i3) {
        int i4;
        int i5 = i3 & 6;
        cbl b2 = cblVar.b(81671196);
        if (i5 == 0) {
            i4 = (true != b2.y(i) ? 2 : 4) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= true != b2.y(i2) ? 16 : 32;
        }
        if ((i3 & 384) == 0) {
            i4 |= true != b2.C(mfdVar) ? 128 : 256;
        }
        if ((i3 & 3072) == 0) {
            i4 |= true != ((i3 & 4096) == 0 ? b2.A(hinVar) : b2.C(hinVar)) ? 1024 : 2048;
        }
        if (b2.G((i4 & 1171) != 1170, i4 & 1)) {
            irz.a(301978, null, ely.J(777804534, new hby(mfdVar, hinVar, i, i2, 2), b2), b2, 390, 2);
        } else {
            b2.r();
        }
        cei H = b2.H();
        if (H != null) {
            H.c = new iry(i, i2, mfdVar, hinVar, i3, 1);
        }
    }

    public static void J(final int i, cbl cblVar, final int i2) {
        int i3;
        cbl cblVar2;
        int i4 = i2 & 6;
        cbl b2 = cblVar.b(-1776262862);
        if (i4 == 0) {
            i3 = (true != b2.y(i) ? 2 : 4) | i2;
        } else {
            i3 = i2;
        }
        if (b2.G((i3 & 3) != 2, i3 & 1)) {
            String e2 = dgg.e(R.string.usage_limits_description_text, new Object[]{Integer.valueOf(i)}, b2);
            dmf dmfVar = pz.h(b2).k;
            long j = hhw.a;
            cblVar2 = b2;
            bnt.c(e2, null, 0L, null, 0L, null, 0L, null, 0L, 2, false, hhw.f, 0, null, dmf.x(dmfVar, pz.e(b2).s, hhw.d, null, null, null, 0L, null, 0, 0, hhw.e, null, null, 0, 0, 16646140), cblVar2, 0, 24960, 110590);
        } else {
            cblVar2 = b2;
            cblVar2.r();
        }
        cei H = cblVar2.H();
        if (H != null) {
            H.c = new pkh() { // from class: hhz
                @Override // defpackage.pkh
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int i5 = i2 | 1;
                    int i6 = 306783378 & i5;
                    int i7 = 613566756 & i5;
                    int i8 = i;
                    hob.J(i8, (cbl) obj, (i5 & (-920350135)) | i6 | (i7 >> 1) | ((i6 << 1) & i7));
                    return pgt.a;
                }
            };
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:93:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void K(cnv cnvVar, cnv cnvVar2, cnv cnvVar3, final pkh pkhVar, final pkh pkhVar2, String str, long j, long j2, float f, float f2, float f3, float f4, cbl cblVar, final int i, final int i2, final int i3) {
        cnv cnvVar4;
        int i4;
        cnv cnvVar5;
        int i5;
        pkh pkhVar3;
        int i6;
        String str2;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        float f5;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        final long j3;
        final float f6;
        cbl cblVar2;
        final float f7;
        final cnv cnvVar6;
        final cnv cnvVar7;
        final String str3;
        final cnv cnvVar8;
        final long j4;
        final float f8;
        final float f9;
        cei H;
        cnv cnvVar9;
        boolean z;
        cnv cnvVar10;
        pkhVar.getClass();
        pkhVar2.getClass();
        int i19 = i3 & 1;
        cbl b2 = cblVar.b(-728189760);
        if (i19 != 0) {
            i4 = i | 6;
            cnvVar4 = cnvVar;
        } else if ((i & 6) == 0) {
            cnvVar4 = cnvVar;
            i4 = (true != b2.A(cnvVar4) ? 2 : 4) | i;
        } else {
            cnvVar4 = cnvVar;
            i4 = i;
        }
        int i20 = i3 & 2;
        if (i20 != 0) {
            i4 |= 48;
        } else if ((i & 48) == 0) {
            cnvVar5 = cnvVar2;
            i4 |= true != b2.A(cnvVar5) ? 16 : 32;
            i5 = i3 & 4;
            if (i5 == 0) {
                i4 |= 384;
            } else if ((i & 384) == 0) {
                i4 |= true != b2.A(cnvVar3) ? 128 : 256;
            }
            if ((i & 3072) == 0) {
                i4 |= true != b2.C(pkhVar) ? 1024 : 2048;
            }
            if ((i & 24576) != 0) {
                pkhVar3 = pkhVar2;
                i4 |= true != b2.C(pkhVar3) ? 8192 : 16384;
            } else {
                pkhVar3 = pkhVar2;
            }
            i6 = i3 & 32;
            if (i6 == 0) {
                i4 |= 196608;
                str2 = str;
                i7 = i19;
            } else {
                str2 = str;
                i7 = i19;
                if ((i & 196608) == 0) {
                    i4 |= true != b2.A(str2) ? 65536 : 131072;
                }
            }
            if ((i3 & 64) == 0) {
                i4 |= 1572864;
            } else if ((i & 1572864) == 0) {
                i4 |= true != b2.A(null) ? 524288 : 1048576;
            }
            i8 = i3 & 128;
            if (i8 == 0) {
                i4 |= 12582912;
            } else if ((12582912 & i) == 0) {
                i9 = i8;
                i4 |= true != b2.z(j) ? 4194304 : 8388608;
                i10 = i3 & 256;
                if (i10 != 0) {
                    i4 |= 100663296;
                } else if ((100663296 & i) == 0) {
                    i11 = i10;
                    i4 |= true != b2.z(j2) ? 33554432 : 67108864;
                    i12 = i3 & 512;
                    if (i12 == 0) {
                        i4 |= 805306368;
                    } else if ((805306368 & i) == 0) {
                        f5 = f;
                        i13 = i12;
                        i4 |= true != b2.x(f5) ? 268435456 : 536870912;
                        i14 = i3 & 1024;
                        if (i14 != 0) {
                            i15 = i14;
                            i16 = i2 | 6;
                        } else if ((i2 & 6) == 0) {
                            i15 = i14;
                            i16 = i2 | (true != b2.x(f2) ? 2 : 4);
                        } else {
                            i15 = i14;
                            i16 = i2;
                        }
                        i17 = i3 & 2048;
                        if (i17 != 0) {
                            i16 |= 48;
                        } else if ((i2 & 48) == 0) {
                            i16 |= true != b2.x(f3) ? 16 : 32;
                        }
                        i18 = i3 & 4096;
                        if (i18 != 0) {
                            i16 |= 384;
                        } else if ((i2 & 384) == 0) {
                            i16 |= true != b2.x(f4) ? 128 : 256;
                        }
                        if (b2.G((306783379 & i4) == 306783378 || (i16 & 147) != 146, i4 & 1)) {
                            cnv cnvVar11 = i7 != 0 ? cnv.e : cnvVar4;
                            cnv cnvVar12 = i20 != 0 ? cnv.e : cnvVar5;
                            cnv cnvVar13 = i5 != 0 ? cnv.e : cnvVar3;
                            if (i6 != 0) {
                                str2 = null;
                            }
                            long g = i9 != 0 ? qc.g(0) : j;
                            long g2 = i11 != 0 ? qc.g(0) : j2;
                            if (i13 != 0) {
                                f5 = 0.37f;
                            }
                            float f10 = i15 != 0 ? 24.0f : f2;
                            float f11 = i17 != 0 ? 0.0f : f3;
                            float f12 = i18 != 0 ? 0.0f : f4;
                            if (str2 != null) {
                                b2.t(379296092);
                                int i21 = i4 & 458752;
                                cck cckVar = (cck) b2;
                                Object P = cckVar.P();
                                cnvVar9 = cnvVar13;
                                if (i21 == 131072 || P == cbk.a) {
                                    P = new heo(str2, 17);
                                    cckVar.Z(P);
                                }
                                z = false;
                                cnvVar10 = djq.b(cnvVar12, false, (pkd) P);
                                cckVar.U(false);
                            } else {
                                cnvVar9 = cnvVar13;
                                z = false;
                                b2.t(379370244);
                                ((cck) b2).U(false);
                                cnvVar10 = cnvVar12;
                            }
                            b2.t(379535939);
                            cck cckVar2 = (cck) b2;
                            cckVar2.U(z);
                            final boolean booleanValue = ((Boolean) b2.e(hho.a)).booleanValue();
                            final cnv cnvVar14 = cnvVar10;
                            final float f13 = f11;
                            final float f14 = f5;
                            final float f15 = f10;
                            final long j5 = g;
                            cjt J = ely.J(913072895, new pki() { // from class: hhh
                                @Override // defpackage.pki
                                public final Object a(Object obj, Object obj2, Object obj3) {
                                    cnv a2;
                                    cnv a3;
                                    aog aogVar = (aog) obj;
                                    cbl cblVar3 = (cbl) obj2;
                                    int intValue = ((Integer) obj3).intValue();
                                    aogVar.getClass();
                                    if ((intValue & 6) == 0) {
                                        intValue |= true != cblVar3.A(aogVar) ? 2 : 4;
                                    }
                                    if (cblVar3.G((intValue & 19) != 18, intValue & 1)) {
                                        cnv cnvVar15 = cnvVar14;
                                        if (booleanValue) {
                                            float f16 = f15;
                                            float f17 = f13;
                                            cblVar3.t(1326781118);
                                            a2 = aoj.i(cnvVar15, (((((drs) pfy.N(new drs((him.f(cblVar3) * 0.33f) + 0.0f), new drs(468.0f))).a - f17) + 0.0f) - f16) + 0.0f);
                                            cblVar3.n();
                                        } else {
                                            float f18 = f14;
                                            cblVar3.t(1327101162);
                                            cblVar3.n();
                                            a2 = aogVar.a(cnvVar15, f18, true);
                                        }
                                        a3 = a2.a(new abv(j5, null, crw.a, 2));
                                        cni cniVar = cng.a;
                                        czh b3 = alq.b(cniVar, true);
                                        int f19 = a.f(cblVar3.a());
                                        cjx L = cblVar3.L();
                                        cnv l = pr.l(cblVar3, a3);
                                        pjs pjsVar = dbp.a;
                                        cblVar3.K();
                                        cblVar3.u();
                                        if (cblVar3.E()) {
                                            cblVar3.i(pjsVar);
                                        } else {
                                            cblVar3.w();
                                        }
                                        pkh pkhVar4 = dbp.e;
                                        cft.b(cblVar3, b3, pkhVar4);
                                        pkh pkhVar5 = dbp.d;
                                        cft.b(cblVar3, L, pkhVar5);
                                        Integer valueOf = Integer.valueOf(f19);
                                        pkh pkhVar6 = dbp.f;
                                        cft.b(cblVar3, valueOf, pkhVar6);
                                        pkd pkdVar = dbp.g;
                                        cft.a(cblVar3, pkdVar);
                                        pkh pkhVar7 = dbp.c;
                                        cft.b(cblVar3, l, pkhVar7);
                                        cnv l2 = aoj.l(cnv.e);
                                        czh b4 = alq.b(cniVar, false);
                                        int f20 = a.f(cblVar3.a());
                                        cjx L2 = cblVar3.L();
                                        cnv l3 = pr.l(cblVar3, l2);
                                        cblVar3.K();
                                        cblVar3.u();
                                        if (cblVar3.E()) {
                                            cblVar3.i(pjsVar);
                                        } else {
                                            cblVar3.w();
                                        }
                                        pkh pkhVar8 = pkhVar;
                                        cft.b(cblVar3, b4, pkhVar4);
                                        cft.b(cblVar3, L2, pkhVar5);
                                        cft.b(cblVar3, Integer.valueOf(f20), pkhVar6);
                                        cft.a(cblVar3, pkdVar);
                                        cft.b(cblVar3, l3, pkhVar7);
                                        pkhVar8.a(cblVar3, 0);
                                        cblVar3.m();
                                        cblVar3.m();
                                    } else {
                                        cblVar3.r();
                                    }
                                    return pgt.a;
                                }
                            }, b2);
                            final cnv cnvVar15 = cnvVar9;
                            final float f16 = f5;
                            final pkh pkhVar4 = pkhVar3;
                            final long j6 = g2;
                            cjt J2 = ely.J(-231096468, new pki() { // from class: hhi
                                @Override // defpackage.pki
                                public final Object a(Object obj, Object obj2, Object obj3) {
                                    cnv a2;
                                    aog aogVar = (aog) obj;
                                    cbl cblVar3 = (cbl) obj2;
                                    int intValue = ((Integer) obj3).intValue();
                                    aogVar.getClass();
                                    if ((intValue & 6) == 0) {
                                        intValue |= true != cblVar3.A(aogVar) ? 2 : 4;
                                    }
                                    if (cblVar3.G((intValue & 19) != 18, intValue & 1)) {
                                        cnv cnvVar16 = cnvVar15;
                                        a2 = (booleanValue ? aogVar.a(cnvVar16, 1.0f, true) : aogVar.a(cnvVar16, 1.0f - f16, true)).a(new abv(j6, null, crw.a, 2));
                                        cni cniVar = cng.a;
                                        czh b3 = alq.b(cniVar, true);
                                        int f17 = a.f(cblVar3.a());
                                        cjx L = cblVar3.L();
                                        cnv l = pr.l(cblVar3, a2);
                                        pjs pjsVar = dbp.a;
                                        cblVar3.K();
                                        cblVar3.u();
                                        if (cblVar3.E()) {
                                            cblVar3.i(pjsVar);
                                        } else {
                                            cblVar3.w();
                                        }
                                        pkh pkhVar5 = dbp.e;
                                        cft.b(cblVar3, b3, pkhVar5);
                                        pkh pkhVar6 = dbp.d;
                                        cft.b(cblVar3, L, pkhVar6);
                                        Integer valueOf = Integer.valueOf(f17);
                                        pkh pkhVar7 = dbp.f;
                                        cft.b(cblVar3, valueOf, pkhVar7);
                                        pkd pkdVar = dbp.g;
                                        cft.a(cblVar3, pkdVar);
                                        pkh pkhVar8 = dbp.c;
                                        cft.b(cblVar3, l, pkhVar8);
                                        cnv l2 = aoj.l(cnv.e);
                                        czh b4 = alq.b(cniVar, false);
                                        int f18 = a.f(cblVar3.a());
                                        cjx L2 = cblVar3.L();
                                        cnv l3 = pr.l(cblVar3, l2);
                                        cblVar3.K();
                                        cblVar3.u();
                                        if (cblVar3.E()) {
                                            cblVar3.i(pjsVar);
                                        } else {
                                            cblVar3.w();
                                        }
                                        pkh pkhVar9 = pkhVar4;
                                        cft.b(cblVar3, b4, pkhVar5);
                                        cft.b(cblVar3, L2, pkhVar6);
                                        cft.b(cblVar3, Integer.valueOf(f18), pkhVar7);
                                        cft.a(cblVar3, pkdVar);
                                        cft.b(cblVar3, l3, pkhVar8);
                                        pkhVar9.a(cblVar3, 0);
                                        cblVar3.m();
                                        cblVar3.m();
                                    } else {
                                        cblVar3.r();
                                    }
                                    return pgt.a;
                                }
                            }, b2);
                            cnv r = akt.r(cnvVar11, f13, 0.0f, f12, 0.0f);
                            cnv cnvVar16 = cnvVar11;
                            cnv cnvVar17 = cnvVar12;
                            czh a2 = aoe.a(alj.f(f10), cng.m, b2, 0);
                            float f17 = f5;
                            int f18 = a.f(cckVar2.z);
                            cjx ad = cckVar2.ad();
                            cnv l = pr.l(b2, r);
                            pjs pjsVar = dbp.a;
                            b2.u();
                            if (cckVar2.y) {
                                b2.i(pjsVar);
                            } else {
                                b2.w();
                            }
                            cft.b(b2, a2, dbp.e);
                            cft.b(b2, ad, dbp.d);
                            cft.b(b2, Integer.valueOf(f18), dbp.f);
                            cft.a(b2, dbp.g);
                            cft.b(b2, l, dbp.c);
                            aoh aohVar = aoh.a;
                            J.a(aohVar, b2, 54);
                            J2.a(aohVar, b2, 54);
                            cckVar2.U(true);
                            f8 = f10;
                            j4 = g;
                            f7 = f17;
                            cblVar2 = b2;
                            str3 = str2;
                            cnvVar6 = cnvVar16;
                            cnvVar7 = cnvVar17;
                            cnvVar8 = cnvVar15;
                            f9 = f12;
                            f6 = f13;
                            j3 = g2;
                        } else {
                            b2.r();
                            j3 = j2;
                            f6 = f3;
                            cblVar2 = b2;
                            f7 = f5;
                            cnvVar6 = cnvVar4;
                            cnvVar7 = cnvVar5;
                            str3 = str2;
                            cnvVar8 = cnvVar3;
                            j4 = j;
                            f8 = f2;
                            f9 = f4;
                        }
                        H = cblVar2.H();
                        if (H != null) {
                            H.c = new pkh() { // from class: hhj
                                @Override // defpackage.pkh
                                public final Object a(Object obj, Object obj2) {
                                    ((Integer) obj2).intValue();
                                    cnv cnvVar18 = cnv.this;
                                    cnv cnvVar19 = cnvVar7;
                                    cnv cnvVar20 = cnvVar8;
                                    pkh pkhVar5 = pkhVar;
                                    pkh pkhVar6 = pkhVar2;
                                    String str4 = str3;
                                    long j7 = j4;
                                    long j8 = j3;
                                    int i22 = i;
                                    float f19 = f7;
                                    int i23 = i2;
                                    int i24 = i22 | 1;
                                    int i25 = i23 & 306783378;
                                    int i26 = i25 << 1;
                                    int i27 = i24 & 306783378;
                                    float f20 = f6;
                                    int i28 = i23 & 613566756;
                                    int i29 = i23 & (-920350135);
                                    int i30 = i24 & 613566756;
                                    float f21 = f9;
                                    hob.K(cnvVar18, cnvVar19, cnvVar20, pkhVar5, pkhVar6, str4, j7, j8, f19, f8, f20, f21, (cbl) obj, (i24 & (-920350135)) | i27 | (i30 >> 1) | ((i27 << 1) & i30), i29 | i25 | (i28 >> 1) | (i26 & i28), i3);
                                    return pgt.a;
                                }
                            };
                            return;
                        }
                        return;
                    }
                    f5 = f;
                    i13 = i12;
                    i14 = i3 & 1024;
                    if (i14 != 0) {
                    }
                    i17 = i3 & 2048;
                    if (i17 != 0) {
                    }
                    i18 = i3 & 4096;
                    if (i18 != 0) {
                    }
                    if (b2.G((306783379 & i4) == 306783378 || (i16 & 147) != 146, i4 & 1)) {
                    }
                    H = cblVar2.H();
                    if (H != null) {
                    }
                }
                i11 = i10;
                i12 = i3 & 512;
                if (i12 == 0) {
                }
                f5 = f;
                i13 = i12;
                i14 = i3 & 1024;
                if (i14 != 0) {
                }
                i17 = i3 & 2048;
                if (i17 != 0) {
                }
                i18 = i3 & 4096;
                if (i18 != 0) {
                }
                if (b2.G((306783379 & i4) == 306783378 || (i16 & 147) != 146, i4 & 1)) {
                }
                H = cblVar2.H();
                if (H != null) {
                }
            }
            i9 = i8;
            i10 = i3 & 256;
            if (i10 != 0) {
            }
            i11 = i10;
            i12 = i3 & 512;
            if (i12 == 0) {
            }
            f5 = f;
            i13 = i12;
            i14 = i3 & 1024;
            if (i14 != 0) {
            }
            i17 = i3 & 2048;
            if (i17 != 0) {
            }
            i18 = i3 & 4096;
            if (i18 != 0) {
            }
            if (b2.G((306783379 & i4) == 306783378 || (i16 & 147) != 146, i4 & 1)) {
            }
            H = cblVar2.H();
            if (H != null) {
            }
        }
        cnvVar5 = cnvVar2;
        i5 = i3 & 4;
        if (i5 == 0) {
        }
        if ((i & 3072) == 0) {
        }
        if ((i & 24576) != 0) {
        }
        i6 = i3 & 32;
        if (i6 == 0) {
        }
        if ((i3 & 64) == 0) {
        }
        i8 = i3 & 128;
        if (i8 == 0) {
        }
        i9 = i8;
        i10 = i3 & 256;
        if (i10 != 0) {
        }
        i11 = i10;
        i12 = i3 & 512;
        if (i12 == 0) {
        }
        f5 = f;
        i13 = i12;
        i14 = i3 & 1024;
        if (i14 != 0) {
        }
        i17 = i3 & 2048;
        if (i17 != 0) {
        }
        i18 = i3 & 4096;
        if (i18 != 0) {
        }
        if (b2.G((306783379 & i4) == 306783378 || (i16 & 147) != 146, i4 & 1)) {
        }
        H = cblVar2.H();
        if (H != null) {
        }
    }

    public static cnv L(cnv cnvVar, uw uwVar, vs vsVar, vt vtVar) {
        cnv b2;
        cnvVar.getClass();
        vsVar.getClass();
        vtVar.getClass();
        return (uwVar == null || (b2 = uwVar.b(cnvVar, vsVar, vtVar)) == null) ? cnvVar : b2;
    }

    public static cnv M(cnv cnvVar, uw uwVar) {
        cnvVar.getClass();
        return L(cnvVar, uwVar, vo.a(ely.aM(500, 150, null, 4), 0.0f, 2), vo.c(ely.aM(150, 0, null, 6), 2));
    }

    public static vd N(uk ukVar) {
        vd vdVar = new vd(vo.a(new aau(500, 500, yx.b), 0.0f, 2), vo.c(ely.aM(500, 0, yx.c, 2), 2), (xi) null, 12);
        ukVar.a(vdVar, ely.bb(2));
        return vdVar;
    }

    public static vt O() {
        return vo.b(new zz(0.6f, 380.0f, null), 0.5f, 4).a(vo.c(ely.aM(180, 0, null, 6), 2));
    }

    public static pjs P(pjs pjsVar, cbl cblVar) {
        boolean a2 = hhp.a(hhp.a, cblVar);
        if (pjsVar != null) {
            cblVar.t(2088853488);
            ((cck) cblVar).U(false);
            return pjsVar;
        }
        if (a2) {
            cblVar.t(330018873);
            ((cck) cblVar).U(false);
            return null;
        }
        cblVar.t(329986634);
        cck cckVar = (cck) cblVar;
        Object P = cckVar.P();
        if (P == cbk.a) {
            P = new hgn(2);
            cckVar.Z(P);
        }
        pjs pjsVar2 = (pjs) P;
        cckVar.U(false);
        return pjsVar2;
    }

    public static void Q(pkh pkhVar, cbl cblVar, int i) {
        int i2;
        pkhVar.getClass();
        int i3 = i & 6;
        cbl b2 = cblVar.b(-321323564);
        if (i3 == 0) {
            i2 = (true != b2.C(pkhVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        int i4 = 14;
        if (b2.G((i2 & 3) != 2, i2 & 1)) {
            cnv m = aoj.m(cnv.e);
            czh b3 = alq.b(cng.a, false);
            cck cckVar = (cck) b2;
            int f = a.f(cckVar.z);
            cjx ad = cckVar.ad();
            cnv l = pr.l(b2, m);
            pjs pjsVar = dbp.a;
            b2.u();
            if (cckVar.y) {
                b2.i(pjsVar);
            } else {
                b2.w();
            }
            cft.b(b2, b3, dbp.e);
            cft.b(b2, ad, dbp.d);
            cft.b(b2, Integer.valueOf(f), dbp.f);
            cft.a(b2, dbp.g);
            cft.b(b2, l, dbp.c);
            pkhVar.a(b2, Integer.valueOf(i2 & 14));
            cckVar.U(true);
        } else {
            b2.r();
        }
        cei H = b2.H();
        if (H != null) {
            H.c = new bky(pkhVar, i, i4);
        }
    }

    public static long R(long j, long j2) {
        if (j >= j2) {
            return pkv.t(j - j2, 0L);
        }
        return 0L;
    }

    public static hgj S() {
        return new hgj(pbt.d(new kzd(kzd.c)), Float.valueOf(0.0f));
    }

    public static kyn T(cdi cdiVar) {
        return (kyn) cdiVar.a();
    }

    public static pkd U(cfp cfpVar) {
        return (pkd) cfpVar.a();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00da  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void V(boolean z, cnv cnvVar, hgh hghVar, pjs pjsVar, cbl cblVar, int i, int i2) {
        int i3;
        pjs pjsVar2;
        cnv cnvVar2;
        hgh hghVar2;
        pjs pjsVar3;
        cei H;
        cnv cnvVar3;
        int i4 = i & 6;
        cbl b2 = cblVar.b(1763300423);
        if (i4 == 0) {
            i3 = (true != b2.B(z) ? 2 : 4) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= true != b2.A(cnvVar) ? 16 : 32;
        }
        int i6 = i2 & 4;
        if (i6 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= true != b2.y(hghVar == null ? -1 : hghVar.ordinal()) ? 128 : 256;
        }
        int i7 = i2 & 8;
        if (i7 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            pjsVar2 = pjsVar;
            i3 |= true != b2.C(pjsVar2) ? 1024 : 2048;
            if (b2.G((i3 & 1171) != 1170, i3 & 1)) {
                b2.r();
                cnvVar2 = cnvVar;
                hghVar2 = hghVar;
                pjsVar3 = pjsVar2;
            } else {
                int i8 = i3 << 3;
                int i9 = i3 >> 3;
                if (i5 != 0) {
                    cnvVar = cnv.e;
                }
                hgh hghVar3 = i6 != 0 ? hgh.a : hghVar;
                int i10 = i9 & 14;
                int i11 = i8 & 112;
                pjs pjsVar4 = i7 != 0 ? null : pjsVar2;
                int i12 = i10 | i11;
                if (hghVar3 == hgh.b || hghVar3 == hgh.c || hghVar3 == hgh.d) {
                    b2.t(-1261882718);
                    cck cckVar = (cck) b2;
                    cckVar.X(-1980368362, hghVar3, 0, null);
                    cnvVar3 = cnvVar;
                    X(cnvVar3, z, hghVar3, pjsVar4, b2, i12 | (i3 & 896) | (i3 & 7168));
                    cckVar.U(false);
                    cckVar.U(false);
                } else {
                    b2.t(-1261696873);
                    W(cnvVar, z, b2, i12);
                    ((cck) b2).U(false);
                    cnvVar3 = cnvVar;
                }
                cnvVar2 = cnvVar3;
                hghVar2 = hghVar3;
                pjsVar3 = pjsVar4;
            }
            H = b2.H();
            if (H == null) {
                H.c = new hgc(z, cnvVar2, hghVar2, pjsVar3, i, i2, 0);
                return;
            }
            return;
        }
        pjsVar2 = pjsVar;
        if (b2.G((i3 & 1171) != 1170, i3 & 1)) {
        }
        H = b2.H();
        if (H == null) {
        }
    }

    public static void W(cnv cnvVar, boolean z, cbl cblVar, int i) {
        int i2;
        cnv cnvVar2;
        cbl b2 = cblVar.b(-1859932886);
        int i3 = 4;
        if ((i & 6) == 0) {
            i2 = (true != b2.A(cnvVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != b2.B(z) ? 16 : 32;
        }
        int i4 = 18;
        if (b2.G((i2 & 19) != 18, i2 & 1)) {
            long ep = ep(false, b2, 1);
            cck cckVar = (cck) b2;
            Object P = cckVar.P();
            Object obj = cbk.a;
            if (P == obj) {
                ehg ehgVar = bjn.a;
                P = pbt.am(new ehu[]{px.h(), px.h()});
                cckVar.Z(P);
            }
            List list = (List) P;
            if (z) {
                b2.t(112708055);
                cnvVar2 = cnvVar;
                kwq.aP(cnvVar2, ep, list, b2, i2 & 14);
                cckVar.U(false);
            } else {
                b2.t(112811781);
                Object P2 = cckVar.P();
                if (P2 == obj) {
                    P2 = new fmb(i4);
                    cckVar.Z(P2);
                }
                kwq.aQ((pjs) P2, cnvVar, ep, list, b2, ((i2 << 3) & 112) | 6);
                cnvVar2 = cnvVar;
                b2 = b2;
                cckVar.U(false);
            }
        } else {
            cnvVar2 = cnvVar;
            b2.r();
        }
        cei H = b2.H();
        if (H != null) {
            H.c = new bop(cnvVar2, z, i, i3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x03ac  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x03d4  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0327  */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void X(cnv cnvVar, boolean z, hgh hghVar, pjs pjsVar, cbl cblVar, int i) {
        cnv cnvVar2;
        pjs pjsVar2;
        cbl cblVar2;
        final boolean z2;
        int i2;
        double d2;
        double d3;
        double d4;
        double min;
        double max;
        double d5;
        double d6;
        boolean z3;
        odw a2;
        double d7;
        double abs;
        double d8;
        double d9;
        hgl hglVar;
        cbl cblVar3;
        char c2;
        int i3;
        pgh pghVar;
        long j;
        hgj S;
        hfy hfyVar;
        pjs pjsVar3;
        int i4 = i & 6;
        cbl b2 = cblVar.b(1043500905);
        int i5 = i4 == 0 ? (true != b2.A(cnvVar) ? 2 : 4) | i : i;
        if ((i & 48) == 0) {
            i5 |= true != b2.B(z) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i5 |= true != b2.y(hghVar.ordinal()) ? 128 : 256;
        }
        if ((i & 3072) == 0) {
            i5 |= true != b2.C(pjsVar) ? 1024 : 2048;
        }
        if (b2.G((i5 & 1171) != 1170, i5 & 1)) {
            Context context = (Context) b2.e(dfq.b);
            boolean v = zj.v(b2);
            bhy e2 = pz.e(b2);
            if (hhp.a(hhp.a, b2) || pjsVar != null) {
                z2 = true;
                i2 = 1;
            } else {
                i2 = 1;
                z2 = false;
            }
            long ep = ep(v, b2, 0);
            hgl hglVar2 = (hgl) b2.e(hgk.a);
            long a3 = hglVar2.a();
            long j2 = hglVar2.c;
            if (j2 == 0 || a3 < j2) {
                hglVar2.c = a3;
            }
            boolean booleanValue = ((Boolean) b2.e(hho.b)).booleanValue();
            long j3 = e2.a;
            long j4 = e2.f;
            long j5 = e2.j;
            long j6 = e2.p;
            int i6 = i5;
            boolean B = ((i5 & 896) == 256 ? i2 : false) | b2.B(v) | b2.A(context) | b2.z(j3) | b2.z(j4) | b2.z(j5) | b2.z(j6) | b2.z(ep) | b2.B(z2) | b2.B(booleanValue);
            cck cckVar = (cck) b2;
            Object P = cckVar.P();
            if (B || P == cbk.a) {
                int f = qc.f(ep);
                int f2 = qc.f(j3);
                int f3 = qc.f(j4);
                int f4 = qc.f(j5);
                int f5 = qc.f(j6);
                odw odwVar = new odw(f);
                odw odwVar2 = new odw(f2);
                new odw(f3);
                odw odwVar3 = new odw(f4);
                odw odwVar4 = new odw(f5);
                int i7 = (odwVar2.b < 4.0d || odwVar3.b < 4.0d) ? i2 : 0;
                double d10 = odwVar4.c;
                int i8 = i7;
                double d11 = odwVar.a;
                if (d11 <= 37.0d) {
                    d2 = 1.5d;
                } else {
                    d2 = 1.25d;
                    if (d11 > 97.0d) {
                        if (d11 <= 160.0d) {
                            d2 = 0.48d;
                        } else if (d11 <= 203.0d) {
                            d2 = 1.86d;
                        } else if (d11 <= 277.0d) {
                            d2 = 1.14d;
                        } else if (d11 <= 332.0d) {
                            d2 = 1.0d;
                        }
                    }
                }
                double d12 = 21.0d * d2;
                double signum = Math.signum(mhp.bf(odwVar3.a - odwVar2.a) <= 180.0d ? 1.0d : -1.0d);
                double d13 = d2 * 10.0d * signum;
                double d14 = d12 * signum;
                double d15 = odwVar.c;
                double bf = mhp.bf(d11 + d14);
                if (d15 <= 20.0d) {
                    max = (d15 < 13.0d ? 55.0d : 40.0d) + d15;
                    d4 = 180.0d;
                    double d16 = odwVar.b;
                    d3 = d15;
                    d5 = Math.min(Math.max(d16 * 3.0d, d16 + 20.0d), 80.0d);
                } else {
                    d3 = d15;
                    d4 = 180.0d;
                    if (d3 < 86.0d) {
                        double min2 = Math.min(97.0d, d3 + (d3 < 42.0d ? 30.0d : 40.0d));
                        double d17 = odwVar.b;
                        double min3 = Math.min(Math.max(28.0d, d17 + d17), 60.0d);
                        d5 = min3;
                        if (odw.a(bf, min3, min2).b >= d5 - 0.5d) {
                            if (i8 != 0) {
                                i8 = i2;
                            } else {
                                i8 = 0;
                                max = min2;
                            }
                        }
                        double bh = mhp.bh(bf, 60.0d, min2);
                        if (d10 <= 50.0d) {
                            d6 = d3 - 16.0d;
                            z3 = i2;
                        } else {
                            d6 = d3 + 6.0d;
                            z3 = false;
                        }
                        double max2 = Math.max(bh, d6);
                        if (d3 < 73.0d) {
                            max2 = Math.max(max2, d3 + (z3 ? 10.0d : 8.0d));
                        }
                        max = max2;
                    } else {
                        double min4 = Math.min(97.0d, d3 + 5.0d);
                        double d18 = odwVar.b;
                        min = Math.min(Math.max(28.0d, Math.max(d18 + 20.0d, d18 + d18)), 80.0d);
                        if (odw.a(bf, min, min4).b >= min - 0.5d) {
                            if (i8 != 0) {
                                i8 = i2;
                            } else {
                                i8 = 0;
                                a2 = odw.a(bf, min, min4);
                                d7 = a2.a;
                                if (d7 >= d4 && d7 <= 212.0d && a2.b > 45.0d) {
                                    a2 = odw.a(d7, 45.0d, a2.c);
                                }
                                double d19 = d11 + d13;
                                double d20 = a2.c;
                                abs = Math.abs(d20 - d3);
                                if (abs > 20.0d) {
                                    d8 = (d3 + d3) / 3.0d;
                                } else if (abs < 8.0d) {
                                    d8 = d3 / 3.0d;
                                    d20 += d20;
                                } else {
                                    d8 = d3 / 2.0d;
                                    d9 = d20 / 2.0d;
                                    odw a4 = odw.a(mhp.bf(d19), (odwVar.b + a2.b) / 2.0d, d8 + d9);
                                    ArrayList arrayList = new ArrayList();
                                    arrayList.add(a4);
                                    arrayList.add(a2);
                                    if (i8 != 0) {
                                        ArrayList arrayList2 = new ArrayList();
                                        int size = arrayList.size();
                                        for (int i9 = 0; i9 < size; i9++) {
                                            odw odwVar5 = (odw) arrayList.get(i9);
                                            arrayList2.add(odw.a(odwVar5.a, 0.0d, odwVar5.c));
                                        }
                                        arrayList = arrayList2;
                                    }
                                    int[] array = Collection.EL.stream(arrayList).mapToInt(new odu()).toArray();
                                    int i10 = array[0];
                                    int i11 = array[i2];
                                    lbg lbgVar = new lbg(i10, i11, i11);
                                    if (hghVar.a()) {
                                        hglVar = hglVar2;
                                        hglVar.d = phj.a;
                                        hglVar.b = null;
                                    } else {
                                        hglVar = hglVar2;
                                    }
                                    if (z2) {
                                        P = hghVar == hgh.c ? eo(f, lbgVar, S(), booleanValue, v) : booleanValue ? new kzr(Integer.valueOf(f), lbgVar, v) : new kzt(Integer.valueOf(f), lbgVar, null);
                                        cblVar3 = b2;
                                    } else if (hghVar == hgh.c) {
                                        long a5 = hglVar.a();
                                        long j7 = hglVar.c;
                                        List list = hglVar.d;
                                        list.getClass();
                                        if (list.isEmpty()) {
                                            cblVar3 = b2;
                                            pghVar = null;
                                            c2 = '?';
                                        } else {
                                            float R = R(a5, j7) / 1000.0f;
                                            int size2 = list.size();
                                            if (size2 <= 0) {
                                                cblVar3 = b2;
                                                i3 = 0;
                                                c2 = '?';
                                            } else {
                                                if (Math.abs(R) > Float.MAX_VALUE || R < 0.0f) {
                                                    R = 0.0f;
                                                }
                                                cblVar3 = b2;
                                                c2 = '?';
                                                int floor = ((int) Math.floor(R / 1.15f)) % size2;
                                                i3 = floor + ((((floor ^ size2) & ((-floor) | floor)) >> 31) & size2);
                                                if (R % 1.15f >= 0.1f) {
                                                    int i12 = (i3 + 1) % size2;
                                                    i3 = i12 + (size2 & (((i12 ^ size2) & ((-i12) | i12)) >> 31));
                                                }
                                            }
                                            int s = pkv.s(i3, 0, pbt.e(list));
                                            pghVar = new pgh(Integer.valueOf(s), list.get(s));
                                        }
                                        if (pghVar != null) {
                                            int intValue = ((Number) pghVar.a).intValue();
                                            String str = ((kzd) pghVar.b).e;
                                            hglVar.d = phj.a;
                                            long j8 = hglVar.c;
                                            if (plb.d(str, kzd.c)) {
                                                j = a5;
                                                hfyVar = null;
                                            } else {
                                                long R2 = R(a5, j8);
                                                List list2 = hgi.a;
                                                int i13 = hgi.b;
                                                int i14 = intValue % i13;
                                                int i15 = i14 + ((((i14 ^ i13) & ((-i14) | i14)) >> 31) & i13);
                                                int i16 = i13 + i15;
                                                float f6 = i16;
                                                long j9 = R2 % 60000;
                                                long j10 = i16;
                                                long j11 = j9 + ((((j9 ^ 60000) & ((-j9) | j9)) >> c2) & 60000) + (60000 * j10);
                                                float f7 = j11 / (f6 * 1000.0f);
                                                long max3 = Math.max(j11, Math.max((long) Math.ceil(f6 * f7 * 1000.0f), ((long) (f7 * 1000.0f)) * j10)) + 1;
                                                for (int i17 = 0; i17 < 4; i17++) {
                                                    if (((long) ((max3 / 1000.0f) / f7)) < j10) {
                                                        max3++;
                                                    }
                                                }
                                                j = a5;
                                                hfyVar = new hfy(str, i15, j, f7, a5 - max3);
                                            }
                                            hglVar.b = hfyVar;
                                            if (hfyVar != null) {
                                                hglVar.c = hfyVar.e;
                                            }
                                        } else {
                                            j = a5;
                                        }
                                        hfy hfyVar2 = hglVar.b;
                                        if (hfyVar2 != null) {
                                            long j12 = j - hfyVar2.c;
                                            if (j12 < 0 || j12 >= 501) {
                                                hfyVar2 = null;
                                            }
                                            if (hfyVar2 != null) {
                                                List list3 = hgi.a;
                                                int i18 = hgi.b;
                                                ArrayList arrayList3 = new ArrayList(i18);
                                                int i19 = 0;
                                                while (i19 < i18) {
                                                    arrayList3.add(new kzd(i19 == hfyVar2.b ? hfyVar2.a : kzd.c));
                                                    i19++;
                                                }
                                                S = new hgj(arrayList3, Float.valueOf(hfyVar2.d));
                                                P = eo(f, lbgVar, S, booleanValue, v);
                                            }
                                        }
                                        S = S();
                                        P = eo(f, lbgVar, S, booleanValue, v);
                                    } else {
                                        cblVar3 = b2;
                                        if (hghVar == hgh.d) {
                                            long a6 = hglVar.a();
                                            long t = pkv.t(R(a6, hglVar.c), 0L);
                                            pmf pmfVar = new pmf(i2, 23);
                                            ArrayList arrayList4 = new ArrayList(pbt.l(pmfVar, 10));
                                            phn it = pmfVar.iterator();
                                            while (((pme) it).a) {
                                                long j13 = t % 60000;
                                                phn phnVar = it;
                                                long a7 = j13 + ((((j13 ^ 60000) & ((-j13) | j13)) >> 63) & 60000) + (phnVar.a() * 60000);
                                                long t2 = pkv.t((long) Math.rint(a7 / 1150.0d), 4L);
                                                arrayList4.add(new pgh(Long.valueOf(t2), Long.valueOf(Math.abs(a7 - (1150 * t2)))));
                                                it = phnVar;
                                                a6 = a6;
                                            }
                                            long j14 = a6;
                                            Iterator it2 = arrayList4.iterator();
                                            if (!it2.hasNext()) {
                                                throw new NoSuchElementException();
                                            }
                                            Object next = it2.next();
                                            if (it2.hasNext()) {
                                                long longValue = ((Number) ((pgh) next).b).longValue();
                                                do {
                                                    Object next2 = it2.next();
                                                    long longValue2 = ((Number) ((pgh) next2).b).longValue();
                                                    if (longValue > longValue2) {
                                                        next = next2;
                                                        longValue = longValue2;
                                                    }
                                                } while (it2.hasNext());
                                            }
                                            long longValue3 = ((Number) ((pgh) next).a).longValue();
                                            long j15 = j14 - ((1150 * longValue3) + 1);
                                            List list4 = hgi.a;
                                            long j16 = hgi.b;
                                            long j17 = longValue3 % j16;
                                            long j18 = j17 + (j16 & (((j17 ^ j16) & ((-j17) | j17)) >> 63));
                                            List list5 = hgi.a;
                                            int size3 = list5.size();
                                            ArrayList arrayList5 = new ArrayList(size3);
                                            int i20 = 0;
                                            while (i20 < size3) {
                                                int size4 = list5.size();
                                                int i21 = (i20 - ((int) j18)) % size4;
                                                arrayList5.add(new kzd(((kzd) list5.get(i21 + (size4 & (((i21 ^ size4) & ((-i21) | i21)) >> 31)))).e));
                                                i20++;
                                                j18 = j18;
                                            }
                                            pgh pghVar2 = new pgh(Long.valueOf(j15), new hgj(arrayList5, null));
                                            long longValue4 = ((Number) pghVar2.a).longValue();
                                            hgj hgjVar = (hgj) pghVar2.b;
                                            hglVar.c = longValue4;
                                            hglVar.d = hgjVar.a;
                                            hglVar.b = null;
                                            P = eo(f, lbgVar, hgjVar, booleanValue, v);
                                        } else {
                                            P = booleanValue ? new kzr(Integer.valueOf(f), lbgVar, v) : new kzt(Integer.valueOf(f), lbgVar, null);
                                        }
                                    }
                                    cckVar.Z(P);
                                }
                                d9 = d20 / 3.0d;
                                odw a42 = odw.a(mhp.bf(d19), (odwVar.b + a2.b) / 2.0d, d8 + d9);
                                ArrayList arrayList6 = new ArrayList();
                                arrayList6.add(a42);
                                arrayList6.add(a2);
                                if (i8 != 0) {
                                }
                                int[] array2 = Collection.EL.stream(arrayList6).mapToInt(new odu()).toArray();
                                int i102 = array2[0];
                                int i112 = array2[i2];
                                lbg lbgVar2 = new lbg(i102, i112, i112);
                                if (hghVar.a()) {
                                }
                                if (z2) {
                                }
                                cckVar.Z(P);
                            }
                        }
                        max = Math.max(mhp.bh(bf, min, min4), d3 + (d10 <= 50.0d ? -14.0d : -5.0d));
                        min4 = max;
                        a2 = odw.a(bf, min, min4);
                        d7 = a2.a;
                        if (d7 >= d4) {
                            a2 = odw.a(d7, 45.0d, a2.c);
                        }
                        double d192 = d11 + d13;
                        double d202 = a2.c;
                        abs = Math.abs(d202 - d3);
                        if (abs > 20.0d) {
                        }
                        d9 = d202 / 3.0d;
                        odw a422 = odw.a(mhp.bf(d192), (odwVar.b + a2.b) / 2.0d, d8 + d9);
                        ArrayList arrayList62 = new ArrayList();
                        arrayList62.add(a422);
                        arrayList62.add(a2);
                        if (i8 != 0) {
                        }
                        int[] array22 = Collection.EL.stream(arrayList62).mapToInt(new odu()).toArray();
                        int i1022 = array22[0];
                        int i1122 = array22[i2];
                        lbg lbgVar22 = new lbg(i1022, i1122, i1122);
                        if (hghVar.a()) {
                        }
                        if (z2) {
                        }
                        cckVar.Z(P);
                    }
                }
                min = d5;
                min4 = max;
                a2 = odw.a(bf, min, min4);
                d7 = a2.a;
                if (d7 >= d4) {
                }
                double d1922 = d11 + d13;
                double d2022 = a2.c;
                abs = Math.abs(d2022 - d3);
                if (abs > 20.0d) {
                }
                d9 = d2022 / 3.0d;
                odw a4222 = odw.a(mhp.bf(d1922), (odwVar.b + a2.b) / 2.0d, d8 + d9);
                ArrayList arrayList622 = new ArrayList();
                arrayList622.add(a4222);
                arrayList622.add(a2);
                if (i8 != 0) {
                }
                int[] array222 = Collection.EL.stream(arrayList622).mapToInt(new odu()).toArray();
                int i10222 = array222[0];
                int i11222 = array222[i2];
                lbg lbgVar222 = new lbg(i10222, i11222, i11222);
                if (hghVar.a()) {
                }
                if (z2) {
                }
                cckVar.Z(P);
            } else {
                cblVar3 = b2;
                hglVar = hglVar2;
            }
            kzt kztVar = (kzt) P;
            Object P2 = cckVar.P();
            Object obj = cbk.a;
            if (P2 == obj) {
                cdt cdtVar = new cdt(z ? kyn.d : kyn.b, ces.c);
                cckVar.Z(cdtVar);
                P2 = cdtVar;
            }
            cdi cdiVar = (cdi) P2;
            Boolean valueOf = Boolean.valueOf(z);
            Boolean valueOf2 = Boolean.valueOf(z2);
            cblVar2 = cblVar3;
            boolean B2 = ((i6 & 112) == 32) | cblVar2.B(z2);
            Object P3 = cckVar.P();
            if (B2 || P3 == obj) {
                P3 = new hge(z, z2, cdiVar, null);
                cckVar.Z(P3);
            }
            ccf.e(valueOf, valueOf2, (pkh) P3, cblVar2);
            if (T(cdiVar) != kyn.b) {
                cblVar2.t(-36234067);
                czh b3 = alq.b(cng.e, false);
                int f8 = a.f(cckVar.z);
                cjx ad = cckVar.ad();
                cnvVar2 = cnvVar;
                cnv l = pr.l(cblVar2, cnvVar2);
                pjs pjsVar4 = dbp.a;
                cblVar2.u();
                if (cckVar.y) {
                    cblVar2.i(pjsVar4);
                } else {
                    cblVar2.w();
                }
                cft.b(cblVar2, b3, dbp.e);
                cft.b(cblVar2, ad, dbp.d);
                cft.b(cblVar2, Integer.valueOf(f8), dbp.f);
                cft.a(cblVar2, dbp.g);
                cft.b(cblVar2, l, dbp.c);
                cns cnsVar = cnv.e;
                float f9 = ((drs) cblVar2.e(biu.c)).a;
                cnsVar.getClass();
                cnv m = crm.m(cnsVar, new hdz(f9, 0));
                kyn T = T(cdiVar);
                Object P4 = cckVar.P();
                if (P4 == obj) {
                    P4 = new heo(cdiVar, 8);
                    cckVar.Z(P4);
                }
                final cfp g = cef.g((pkd) P4, cblVar2);
                cblVar2.t(1447089750);
                if (z2 && pjsVar == null && hghVar.a()) {
                    boolean A = cblVar2.A(hglVar);
                    Object P5 = cckVar.P();
                    if (A || P5 == obj) {
                        plj pljVar = new plj();
                        pljVar.a = true;
                        P5 = new hdt(pljVar, hglVar, 6, null);
                        cckVar.Z(P5);
                    }
                    cckVar.U(false);
                    pjsVar3 = (pjs) P5;
                } else {
                    pjsVar3 = null;
                    cckVar.U(false);
                }
                pjsVar2 = pjsVar;
                pjs P6 = P(pjsVar2, cblVar2);
                pjs pjsVar5 = P6 != null ? P6 : pjsVar3;
                boolean B3 = cblVar2.B(z2);
                Object P7 = cckVar.P();
                if (B3 || P7 == obj) {
                    P7 = new pkh() { // from class: hgd
                        @Override // defpackage.pkh
                        public final Object a(Object obj2, Object obj3) {
                            kyn kynVar = (kyn) obj2;
                            kynVar.getClass();
                            obj3.getClass();
                            if (z2) {
                                cfp cfpVar = g;
                                int ordinal = kynVar.ordinal();
                                if (ordinal == 1) {
                                    hob.U(cfpVar).a(kyn.d);
                                } else if (ordinal == 3) {
                                    hob.U(cfpVar).a(kyn.b);
                                }
                            }
                            return pgt.a;
                        }
                    };
                    cckVar.Z(P7);
                }
                pkh pkhVar = (pkh) P7;
                boolean A2 = cblVar2.A(kztVar) | cblVar2.y(T.ordinal());
                Object P8 = cckVar.P();
                if (A2 || P8 == obj) {
                    P8 = T == kyn.d ? kztVar.c() : kztVar.b();
                    cckVar.Z(P8);
                }
                kyo kyoVar = (kyo) P8;
                boolean A3 = cblVar2.A(kztVar);
                Object P9 = cckVar.P();
                if (A3 || P9 == obj) {
                    P9 = lpl.u(kztVar.e());
                    cckVar.Z(P9);
                }
                Map map = (Map) P9;
                alq.c(pjsVar5 != null ? ktx.r(m, kyoVar, T, map, pkhVar, pjsVar5, 0L, 400) : ktx.r(m, kyoVar, T, map, pkhVar, null, 0L, 432), cblVar2, 0);
                cckVar.U(true);
                cckVar.U(false);
            } else {
                cnvVar2 = cnvVar;
                pjsVar2 = pjsVar;
                cblVar2.t(-35568807);
                W(cnvVar2, false, cblVar2, (i6 & 14) | 48);
                cckVar.U(false);
            }
        } else {
            cnvVar2 = cnvVar;
            pjsVar2 = pjsVar;
            cblVar2 = b2;
            cblVar2.r();
        }
        cei H = cblVar2.H();
        if (H != null) {
            H.c = new gte(cnvVar2, z, hghVar, pjsVar2, i, 3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void Y(pjs pjsVar, boolean z, cnv cnvVar, String str, cbl cblVar, int i, int i2) {
        pjs pjsVar2;
        int i3;
        boolean z2;
        cnv cnvVar2;
        int i4;
        String str2;
        cnv cnvVar3;
        String str3;
        cei H;
        pjsVar.getClass();
        int i5 = i & 6;
        cbl b2 = cblVar.b(-512039081);
        if (i5 == 0) {
            pjsVar2 = pjsVar;
            i3 = (true != b2.C(pjsVar2) ? 2 : 4) | i;
        } else {
            pjsVar2 = pjsVar;
            i3 = i;
        }
        if ((i & 48) == 0) {
            z2 = z;
            i3 |= true != b2.B(z2) ? 16 : 32;
        } else {
            z2 = z;
        }
        int i6 = i2 & 4;
        if (i6 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            cnvVar2 = cnvVar;
            i3 |= true != b2.A(cnvVar2) ? 128 : 256;
            i4 = i2 & 8;
            if (i4 == 0) {
                i3 |= 3072;
            } else if ((i & 3072) == 0) {
                str2 = str;
                i3 |= true != b2.A(str2) ? 1024 : 2048;
                if (b2.G((i3 & 1171) != 1170, i3 & 1)) {
                    cnv cnvVar4 = i6 != 0 ? cnv.e : cnvVar2;
                    str3 = i4 != 0 ? null : str2;
                    bin i7 = pu.i(pz.e(b2).h, pz.e(b2).i, qc.g(0), pz.e(b2).s, b2, 0);
                    b2 = b2;
                    cnv cnvVar5 = cnvVar4;
                    pu.c(pjsVar2, cnvVar5, z2, i7, null, ely.J(-531205767, new hep(str3, 3), b2), b2, (i3 & 14) | 1572864 | ((i3 >> 3) & 112) | ((i3 << 3) & 896), 48);
                    cnvVar3 = cnvVar5;
                } else {
                    b2.r();
                    cnvVar3 = cnvVar2;
                    str3 = str2;
                }
                H = b2.H();
                if (H != null) {
                    H.c = new hgc(pjsVar, z, cnvVar3, str3, i, i2, 1);
                    return;
                }
                return;
            }
            str2 = str;
            if (b2.G((i3 & 1171) != 1170, i3 & 1)) {
            }
            H = b2.H();
            if (H != null) {
            }
        }
        cnvVar2 = cnvVar;
        i4 = i2 & 8;
        if (i4 == 0) {
        }
        str2 = str;
        if (b2.G((i3 & 1171) != 1170, i3 & 1)) {
        }
        H = b2.H();
        if (H != null) {
        }
    }

    public static /* synthetic */ cnv Z(cnv cnvVar, ady adyVar) {
        cnv a2;
        anz anzVar = new anz(0.0f, 0.0f, 0.0f, 0.0f);
        cnvVar.getClass();
        adyVar.getClass();
        a2 = cnvVar.a(new cnp(new bpz(adyVar, anzVar, 4)));
        return a2;
    }

    public static hnn a(int i, AppWidgetManager appWidgetManager) {
        pgh pghVar;
        Bundle appWidgetOptions = appWidgetManager.getAppWidgetOptions(i);
        ArrayList parcelableArrayList = appWidgetOptions.getParcelableArrayList("appWidgetSizes", SizeF.class);
        if (parcelableArrayList == null || parcelableArrayList.isEmpty()) {
            pghVar = new pgh(Integer.valueOf(appWidgetOptions.getInt("appWidgetMinWidth", 181)), Integer.valueOf(appWidgetOptions.getInt("appWidgetMinHeight", 206)));
        } else {
            SizeF sizeF = (SizeF) pbt.x(parcelableArrayList);
            pghVar = new pgh(Integer.valueOf((int) sizeF.getWidth()), Integer.valueOf((int) sizeF.getHeight()));
        }
        return new hnn(((Number) pghVar.a).intValue(), ((Number) pghVar.b).intValue());
    }

    public static int aA(int i, float f, int i2, boolean z) {
        int signum = i + ((int) Math.signum(f));
        if (!z) {
            return pkv.s(signum, 0, i2 - 1);
        }
        int i3 = signum % i2;
        return i3 + (i2 & (((i3 ^ i2) & ((-i3) | i3)) >> 31));
    }

    public static void aB(avh avhVar, cnv cnvVar, int i, long j, long j2, boolean z, cbl cblVar, int i2) {
        int i3;
        cbl cblVar2;
        cnv cnvVar2;
        int i4;
        long j3;
        long j4;
        boolean z2;
        int b2;
        boolean z3;
        long j5;
        long h;
        cnv cnvVar3;
        avhVar.getClass();
        int i5 = i2 & 6;
        cbl b3 = cblVar.b(1304216833);
        if (i5 == 0) {
            i3 = (true != b3.A(avhVar) ? 2 : 4) | i2;
        } else {
            i3 = i2;
        }
        int i6 = i3 | 48;
        if ((i2 & 384) == 0) {
            i6 = i3 | 176;
        }
        if ((i2 & 3072) == 0) {
            i6 |= 1024;
        }
        if ((i2 & 24576) == 0) {
            i6 |= 8192;
        }
        int i7 = i6 | 196608;
        if (b3.G((i7 & 9347) != 9346, i7 & 1)) {
            int i8 = i7 >> 3;
            ((cck) b3).X(-127, null, 0, null);
            if ((i2 & 1) == 0 || b3.D()) {
                cns cnsVar = cnv.e;
                b2 = avhVar.b();
                z3 = true;
                j5 = pz.e(b3).a;
                h = cre.h(pz.e(b3).a, 0.5f);
                cnvVar3 = cnsVar;
            } else {
                b3.r();
                cnvVar3 = cnvVar;
                b2 = i;
                j5 = j;
                h = j2;
                z3 = z;
            }
            b3.k();
            cblVar2 = b3;
            aH(aN(avhVar, b2, b3, i7 & 14), cnvVar3, j5, h, z3, cblVar2, (i7 & 112) | (i8 & 57344), 0);
            i4 = b2;
            cnvVar2 = cnvVar3;
            j3 = j5;
            j4 = h;
            z2 = z3;
        } else {
            cblVar2 = b3;
            cblVar2.r();
            cnvVar2 = cnvVar;
            i4 = i;
            j3 = j;
            j4 = j2;
            z2 = z;
        }
        cei H = cblVar2.H();
        if (H != null) {
            H.c = new hem(avhVar, cnvVar2, i4, j3, j4, z2, i2, 0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void aC(cnv cnvVar, int i, float f, cnm cnmVar, final pki pkiVar, cbl cblVar, final int i2, final int i3) {
        cnv cnvVar2;
        int i4;
        float f2;
        int i5;
        cnm cnmVar2;
        final int i6;
        cnv cnvVar3;
        cei H;
        cnv a2;
        pkiVar.getClass();
        int i7 = i3 & 1;
        cbl b2 = cblVar.b(-465506487);
        if (i7 != 0) {
            i4 = i2 | 6;
            cnvVar2 = cnvVar;
        } else if ((i2 & 6) == 0) {
            cnvVar2 = cnvVar;
            i4 = (true != b2.A(cnvVar2) ? 2 : 4) | i2;
        } else {
            cnvVar2 = cnvVar;
            i4 = i2;
        }
        int i8 = i3 & 2;
        if (i8 != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            i4 |= true != b2.y(i + (-1)) ? 16 : 32;
        }
        int i9 = i3 & 4;
        if (i9 != 0) {
            i4 |= 384;
        } else if ((i2 & 384) == 0) {
            f2 = f;
            i4 |= true != b2.x(f2) ? 128 : 256;
            i5 = i3 & 8;
            if (i5 == 0) {
                i4 |= 3072;
            } else if ((i2 & 3072) == 0) {
                cnmVar2 = cnmVar;
                i4 |= true != b2.A(cnmVar2) ? 1024 : 2048;
                if ((i2 & 24576) == 0) {
                    i4 |= true != b2.C(pkiVar) ? 8192 : 16384;
                }
                if (b2.G((i4 & 9363) != 9362, i4 & 1)) {
                    cnvVar3 = i7 != 0 ? cnv.e : cnvVar2;
                    i6 = i8 == 0 ? i : 4;
                    if (i9 != 0) {
                        f2 = 56.0f;
                    }
                    if (i5 != 0) {
                        cnmVar2 = cng.n;
                    }
                    a2 = crm.d(aoj.n(cnv.e), 0.0f, 0.0f, 0.0f, 0.0f, aF(i6), true, 1042431).a(new abv(pz.e(b2).D, null, crw.a, 2));
                    cnv a3 = aoj.c(a2, f2, Float.NaN).a(cnvVar3);
                    int i10 = (i4 >> 3) & 8064;
                    czh a4 = aoe.a(alj.a, cnmVar2, b2, (i10 >> 3) & 112);
                    cck cckVar = (cck) b2;
                    int f3 = a.f(cckVar.z);
                    cjx ad = cckVar.ad();
                    cnv l = pr.l(b2, a3);
                    pjs pjsVar = dbp.a;
                    b2.u();
                    if (cckVar.y) {
                        b2.i(pjsVar);
                    } else {
                        b2.w();
                    }
                    cft.b(b2, a4, dbp.e);
                    cft.b(b2, ad, dbp.d);
                    cft.b(b2, Integer.valueOf(f3), dbp.f);
                    cft.a(b2, dbp.g);
                    cft.b(b2, l, dbp.c);
                    pkiVar.a(aoh.a, b2, Integer.valueOf(((i10 >> 6) & 112) | 6));
                    cckVar.U(true);
                } else {
                    b2.r();
                    i6 = i;
                    cnvVar3 = cnvVar2;
                }
                final float f4 = f2;
                final cnm cnmVar3 = cnmVar2;
                H = b2.H();
                if (H != null) {
                    final cnv cnvVar4 = cnvVar3;
                    H.c = new pkh() { // from class: heg
                        @Override // defpackage.pkh
                        public final Object a(Object obj, Object obj2) {
                            cbl cblVar2 = (cbl) obj;
                            ((Integer) obj2).intValue();
                            cnv cnvVar5 = cnv.this;
                            int i11 = i2 | 1;
                            int i12 = 306783378 & i11;
                            int i13 = 613566756 & i11;
                            hob.aC(cnvVar5, i6, f4, cnmVar3, pkiVar, cblVar2, (i11 & (-920350135)) | i12 | (i13 >> 1) | ((i12 << 1) & i13), i3);
                            return pgt.a;
                        }
                    };
                    return;
                }
                return;
            }
            cnmVar2 = cnmVar;
            if ((i2 & 24576) == 0) {
            }
            if (b2.G((i4 & 9363) != 9362, i4 & 1)) {
            }
            final float f42 = f2;
            final cnm cnmVar32 = cnmVar2;
            H = b2.H();
            if (H != null) {
            }
        }
        f2 = f;
        i5 = i3 & 8;
        if (i5 == 0) {
        }
        cnmVar2 = cnmVar;
        if ((i2 & 24576) == 0) {
        }
        if (b2.G((i4 & 9363) != 9362, i4 & 1)) {
        }
        final float f422 = f2;
        final cnm cnmVar322 = cnmVar2;
        H = b2.H();
        if (H != null) {
        }
    }

    public static void aD(final String str, final pjs pjsVar, final cnv cnvVar, final String str2, final int i, final ctm ctmVar, final long j, cbl cblVar, final int i2) {
        int i3;
        cbl cblVar2;
        str.getClass();
        int i4 = i2 & 6;
        cbl b2 = cblVar.b(2145467740);
        if (i4 == 0) {
            i3 = (true != b2.A(str) ? 2 : 4) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= true != b2.C(pjsVar) ? 16 : 32;
        }
        if ((i2 & 384) == 0) {
            i3 |= true != b2.A(cnvVar) ? 128 : 256;
        }
        if ((i2 & 3072) == 0) {
            i3 |= true != b2.A(str2) ? 1024 : 2048;
        }
        if ((i2 & 24576) == 0) {
            i3 |= true != b2.y(i + (-1)) ? 8192 : 16384;
        }
        if ((196608 & i2) == 0) {
            i3 |= true != ((262144 & i2) == 0 ? b2.A(ctmVar) : b2.C(ctmVar)) ? 65536 : 131072;
        }
        int i5 = i3 | 1572864;
        if ((12582912 & i2) == 0) {
            i5 |= true != b2.z(j) ? 4194304 : 8388608;
        }
        int i6 = 0;
        if (b2.G((4269203 & i5) != 4269202, i5 & 1)) {
            ((cck) b2).X(-127, null, 0, null);
            if ((i2 & 1) != 0 && !b2.D()) {
                b2.r();
            }
            b2.k();
            cblVar2 = b2;
            aC(akt.q(zj.z(cnv.e, true, null, new djl(i6), pjsVar), 16.0f, 16.0f).a(cnvVar), i, 72.0f, null, ely.J(1632571909, new pki() { // from class: hed
                @Override // defpackage.pki
                public final Object a(Object obj, Object obj2, Object obj3) {
                    aog aogVar = (aog) obj;
                    cbl cblVar3 = (cbl) obj2;
                    int intValue = ((Integer) obj3).intValue();
                    aogVar.getClass();
                    if ((intValue & 6) == 0) {
                        intValue |= true != cblVar3.A(aogVar) ? 2 : 4;
                    }
                    if (cblVar3.G((intValue & 19) != 18, intValue & 1)) {
                        cns cnsVar = cnv.e;
                        cnv a2 = aogVar.a(cnsVar, 1.0f, true);
                        czh a3 = aly.a(alj.c, cng.j, cblVar3, 0);
                        int f = a.f(cblVar3.a());
                        cjx L = cblVar3.L();
                        cnv l = pr.l(cblVar3, a2);
                        pjs pjsVar2 = dbp.a;
                        cblVar3.K();
                        cblVar3.u();
                        if (cblVar3.E()) {
                            cblVar3.i(pjsVar2);
                        } else {
                            cblVar3.w();
                        }
                        String str3 = str2;
                        String str4 = str;
                        cft.b(cblVar3, a3, dbp.e);
                        cft.b(cblVar3, L, dbp.d);
                        cft.b(cblVar3, Integer.valueOf(f), dbp.f);
                        cft.a(cblVar3, dbp.g);
                        cft.b(cblVar3, l, dbp.c);
                        bnt.c(str4, null, pz.e(cblVar3).q, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, pz.h(cblVar3).h, cblVar3, 0, 0, 131066);
                        cbl cblVar4 = cblVar3;
                        if (str3 == null || str3.length() == 0) {
                            cblVar4.t(851621267);
                            cblVar4.n();
                        } else {
                            cblVar4.t(851404081);
                            ely.af(aoj.b(cnsVar, 4.0f), cblVar4);
                            bnt.c(str3, null, pz.e(cblVar4).s, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, pz.h(cblVar4).k, cblVar4, 0, 0, 131066);
                            cblVar4 = cblVar4;
                            cblVar4.n();
                        }
                        ctm ctmVar2 = ctm.this;
                        cblVar4.m();
                        if (ctmVar2 != null) {
                            long j2 = j;
                            cblVar4.t(-259417365);
                            ely.af(aoj.i(cnsVar, 12.0f), cblVar4);
                            bip.a(ctmVar2, null, aoj.e(cnsVar, 24.0f), j2, cblVar4, 392, 0);
                            cblVar4.n();
                        } else {
                            cblVar4.t(-259123299);
                            cblVar4.n();
                        }
                    } else {
                        cblVar3.r();
                    }
                    return pgt.a;
                }
            }, b2), cblVar2, ((i5 >> 9) & 112) | 24960, 8);
        } else {
            cblVar2 = b2;
            cblVar2.r();
        }
        cei H = cblVar2.H();
        if (H != null) {
            H.c = new pkh() { // from class: hee
                @Override // defpackage.pkh
                public final Object a(Object obj, Object obj2) {
                    cbl cblVar3 = (cbl) obj;
                    ((Integer) obj2).intValue();
                    String str3 = str;
                    pjs pjsVar2 = pjsVar;
                    cnv cnvVar2 = cnvVar;
                    int i7 = i2 | 1;
                    int i8 = 306783378 & i7;
                    int i9 = 613566756 & i7;
                    hob.aD(str3, pjsVar2, cnvVar2, str2, i, ctmVar, j, cblVar3, (i7 & (-920350135)) | i8 | (i9 >> 1) | ((i8 << 1) & i9));
                    return pgt.a;
                }
            };
        }
    }

    public static void aE(cnv cnvVar, int i, float f, cnm cnmVar, pki pkiVar, cbl cblVar, final int i2) {
        int i3;
        int i4;
        final pki pkiVar2;
        final cnv cnvVar2;
        final cnm cnmVar2;
        pkiVar.getClass();
        cbl b2 = cblVar.b(-726261949);
        if ((i2 & 6) == 0) {
            i3 = (true != b2.A(cnvVar) ? 2 : 4) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= true != b2.y(i + (-1)) ? 16 : 32;
        }
        int i5 = i3 | 3456;
        if ((i2 & 24576) == 0) {
            i5 |= true != b2.C(pkiVar) ? 8192 : 16384;
        }
        if (b2.G((i5 & 8211) != 8210, i5 & 1)) {
            cnm cnmVar3 = cng.n;
            i4 = i;
            aC(cnvVar, i4, 56.0f, cnmVar3, pkiVar, b2, i5 & 65534, 0);
            cnvVar2 = cnvVar;
            pkiVar2 = pkiVar;
            f = 56.0f;
            cnmVar2 = cnmVar3;
        } else {
            i4 = i;
            pkiVar2 = pkiVar;
            cnvVar2 = cnvVar;
            b2.r();
            cnmVar2 = cnmVar;
        }
        final float f2 = f;
        cei H = b2.H();
        if (H != null) {
            final int i6 = i4;
            H.c = new pkh() { // from class: hef
                @Override // defpackage.pkh
                public final Object a(Object obj, Object obj2) {
                    cbl cblVar2 = (cbl) obj;
                    ((Integer) obj2).intValue();
                    cnv cnvVar3 = cnv.this;
                    int i7 = i2 | 1;
                    int i8 = 306783378 & i7;
                    int i9 = 613566756 & i7;
                    hob.aE(cnvVar3, i6, f2, cnmVar2, pkiVar2, cblVar2, (i7 & (-920350135)) | i8 | (i9 >> 1) | ((i8 << 1) & i9));
                    return pgt.a;
                }
            };
        }
    }

    public static awa aF(int i) {
        float f = (i == 1 || i == 4) ? 28.0f : 8.0f;
        float f2 = (i == 2 || i == 4) ? 28.0f : 8.0f;
        return awe.b(f, f, f2, f2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void aG(dqd dqdVar, pkd pkdVar, pkh pkhVar, lv lvVar, String str, pkd pkdVar2, pjs pjsVar, Integer num, mfd mfdVar, String str2, cbl cblVar, int i, int i2) {
        int i3;
        pkh pkhVar2;
        lv lvVar2;
        mfd mfdVar2;
        int i4;
        cbl cblVar2;
        cjt cjtVar;
        cbl b2 = cblVar.b(-688363582);
        if ((i & 6) == 0) {
            i3 = (true != b2.A(dqdVar) ? 2 : 4) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= true != b2.C(pkdVar) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            pkhVar2 = pkhVar;
            i3 |= true != b2.C(pkhVar2) ? 128 : 256;
        } else {
            pkhVar2 = pkhVar;
        }
        if ((i & 3072) == 0) {
            i3 |= true != b2.B(true) ? 1024 : 2048;
        }
        if ((i & 24576) == 0) {
            lvVar2 = lvVar;
            i3 |= true != b2.A(lvVar2) ? 8192 : 16384;
        } else {
            lvVar2 = lvVar;
        }
        if ((196608 & i) == 0) {
            i3 |= true != b2.A(str) ? 65536 : 131072;
        }
        if ((1572864 & i) == 0) {
            i3 |= true != b2.C(pkdVar2) ? 524288 : 1048576;
        }
        if ((12582912 & i) == 0) {
            i3 |= true != b2.C(pjsVar) ? 4194304 : 8388608;
        }
        if ((100663296 & i) == 0) {
            i3 |= true != b2.A(num) ? 33554432 : 67108864;
        }
        if ((805306368 & i) == 0) {
            mfdVar2 = mfdVar;
            i3 |= true != b2.C(mfdVar2) ? 268435456 : 536870912;
        } else {
            mfdVar2 = mfdVar;
        }
        if ((i2 & 6) == 0) {
            i4 = i2 | (true != b2.A(str2) ? 2 : 4);
        } else {
            i4 = i2;
        }
        int i5 = i3;
        if (b2.G(((i3 & 306783379) == 306783378 && (i4 & 3) == 2) ? false : true, i5 & 1)) {
            bnn bnnVar = bnn.a;
            String a2 = dqdVar.a();
            dqj dqjVar = dqi.a;
            cjt cjtVar2 = null;
            cjt J = ely.J(279393674, new eoc(str, pkdVar2, 19, 0 == true ? 1 : 0), b2);
            if (((Boolean) b2.e(hho.a)).booleanValue() || dqdVar.a().length() <= 0) {
                cjtVar = J;
                b2.t(1430728746);
                ((cck) b2).U(false);
            } else {
                b2.t(1430243534);
                cjtVar2 = ely.J(1040542318, new hep(pkdVar, 0), b2);
                cjtVar = J;
                ((cck) b2).U(false);
            }
            cjt J2 = ely.J(447823899, new env(num, pjsVar, dqdVar, str2, mfdVar2, 8), b2);
            awa awaVar = hhq.a;
            awa awaVar2 = hhq.d;
            long j = pz.e(b2).F;
            long j2 = pz.e(b2).F;
            long j3 = pz.e(b2).F;
            long l = qc.l();
            long l2 = qc.l();
            long l3 = qc.l();
            long l4 = qc.l();
            long l5 = qc.l();
            long l6 = qc.l();
            long l7 = qc.l();
            long l8 = qc.l();
            long l9 = qc.l();
            long l10 = qc.l();
            long l11 = qc.l();
            long l12 = qc.l();
            long l13 = qc.l();
            long l14 = qc.l();
            long l15 = qc.l();
            long l16 = qc.l();
            long l17 = qc.l();
            long l18 = qc.l();
            long l19 = qc.l();
            long l20 = qc.l();
            long l21 = qc.l();
            long l22 = qc.l();
            long l23 = qc.l();
            long l24 = qc.l();
            long l25 = qc.l();
            long l26 = qc.l();
            long l27 = qc.l();
            long l28 = qc.l();
            long l29 = qc.l();
            long l30 = qc.l();
            long l31 = qc.l();
            long l32 = qc.l();
            long l33 = qc.l();
            long l34 = qc.l();
            long l35 = qc.l();
            long l36 = qc.l();
            bhy e2 = pz.e(b2);
            bfw bfwVar = (bfw) b2.e(bfy.a);
            long g = qc.g(0);
            int i6 = i5 >> 3;
            int i7 = (i6 & 112) | 100690944 | (i6 & 896) | ((i5 << 3) & 458752);
            cblVar2 = b2;
            cjt cjtVar3 = cjtVar2;
            pkh pkhVar3 = pkhVar2;
            lv lvVar3 = lvVar2;
            cjt cjtVar4 = cjtVar;
            bnnVar.c(a2, pkhVar3, dqjVar, lvVar3, cjtVar4, cjtVar3, J2, awaVar2, bnn.a(e2, bfwVar).a(l, l2, l3, l4, j, j2, j3, l5, l6, l7, null, qc.g(0), qc.g(0), g, l8, l9, l10, l11, l12, l13, l14, l15, l16, l17, l18, l19, l20, l21, l22, l23, l24, l25, l26, l27, l28, l29, l30, l31, l32, l33, l34, l35, l36), new anz(16.0f, 16.0f, 16.0f, 16.0f), null, cblVar2, i7, 102236166);
        } else {
            cblVar2 = b2;
            cblVar2.r();
        }
        cei H = cblVar2.H();
        if (H != null) {
            H.c = new eoe(dqdVar, pkdVar, pkhVar, lvVar, str, pkdVar2, pjsVar, num, mfdVar, str2, i, i2, 3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:90:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void aH(nik nikVar, cnv cnvVar, long j, long j2, boolean z, cbl cblVar, int i, int i2) {
        int i3;
        cnv cnvVar2;
        long j3;
        long j4;
        cnv cnvVar3;
        long j5;
        cei H;
        long j6;
        int i4;
        cnv cnvVar4;
        long j7;
        boolean booleanValue;
        boolean z2;
        boolean booleanValue2;
        boolean booleanValue3;
        alv alvVar;
        poy poyVar;
        Object obj;
        cck cckVar;
        cnv cnvVar5;
        float f;
        pjs pjsVar;
        nikVar.getClass();
        int i5 = i & 6;
        cbl b2 = cblVar.b(1437747080);
        if (i5 == 0) {
            i3 = (true != b2.A(nikVar) ? 2 : 4) | i;
        } else {
            i3 = i;
        }
        int i6 = i2 & 2;
        if (i6 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            cnvVar2 = cnvVar;
            i3 |= true != b2.A(cnvVar2) ? 16 : 32;
            if ((i & 384) != 0) {
                int i7 = 128;
                j3 = j;
                if ((i2 & 4) == 0 && b2.z(j3)) {
                    i7 = 256;
                }
                i3 |= i7;
            } else {
                j3 = j;
            }
            if ((i & 3072) != 0) {
                j4 = j2;
                i3 |= ((i2 & 8) == 0 && b2.z(j4)) ? 2048 : 1024;
            } else {
                j4 = j2;
            }
            if ((i & 24576) == 0) {
                i3 |= true != b2.B(z) ? 8192 : 16384;
            }
            if (b2.G((i3 & 9363) == 9362, i3 & 1)) {
                b2.r();
                cnvVar3 = cnvVar2;
                j5 = j3;
            } else {
                int i8 = i2 & 8;
                int i9 = i2 & 4;
                cck cckVar2 = (cck) b2;
                cckVar2.X(-127, null, 0, null);
                if ((i & 1) == 0 || b2.D()) {
                    cnv cnvVar6 = i6 != 0 ? cnv.e : cnvVar2;
                    if (i9 != 0) {
                        i3 &= -897;
                        j3 = pz.e(b2).a;
                    }
                    if (i8 != 0) {
                        i3 &= -7169;
                        j6 = cre.h(pz.e(b2).a, 0.5f);
                    } else {
                        j6 = j4;
                    }
                    i4 = i3;
                    cnvVar4 = cnvVar6;
                    j7 = j6;
                } else {
                    b2.r();
                    if (i9 != 0) {
                        i3 &= -897;
                    }
                    if (i8 != 0) {
                        i3 &= -7169;
                    }
                    i4 = i3;
                    cnvVar4 = cnvVar2;
                    j7 = j4;
                }
                b2.k();
                cnv e2 = dge.e(aoj.n(cnvVar4), "page_indicator");
                czh b3 = alq.b(cng.e, false);
                int f2 = a.f(cckVar2.z);
                cjx ad = cckVar2.ad();
                cnv l = pr.l(b2, e2);
                pjs pjsVar2 = dbp.a;
                b2.u();
                if (cckVar2.y) {
                    b2.i(pjsVar2);
                } else {
                    b2.w();
                }
                cft.b(b2, b3, dbp.e);
                cft.b(b2, ad, dbp.d);
                cft.b(b2, Integer.valueOf(f2), dbp.f);
                cft.a(b2, dbp.g);
                cft.b(b2, l, dbp.c);
                alv alvVar2 = alv.a;
                Object P = cckVar2.P();
                Object obj2 = cbk.a;
                if (P == obj2) {
                    P = ccf.a(pit.a, b2);
                    cckVar2.Z(P);
                }
                poy poyVar2 = (poy) P;
                Context context = (Context) b2.e(dfq.b);
                Boolean bool = Boolean.FALSE;
                boolean C = b2.C(context);
                Object P2 = cckVar2.P();
                if (C || P2 == obj2) {
                    P2 = new gpx(context, (pio) null, 2);
                    cckVar2.Z(P2);
                }
                cfp l2 = cef.l(bool, context, (pkh) P2, b2);
                booleanValue = ((Boolean) l2.a()).booleanValue();
                boolean B = ((57344 & i4) == 16384) | b2.B(booleanValue);
                Object P3 = cckVar2.P();
                if (B || P3 == obj2) {
                    if (z) {
                        booleanValue2 = ((Boolean) l2.a()).booleanValue();
                        if (booleanValue2) {
                            z2 = true;
                            cdt cdtVar = new cdt(Boolean.valueOf(z2), ces.c);
                            cckVar2.Z(cdtVar);
                            P3 = cdtVar;
                        }
                    }
                    z2 = false;
                    cdt cdtVar2 = new cdt(Boolean.valueOf(z2), ces.c);
                    cckVar2.Z(cdtVar2);
                    P3 = cdtVar2;
                }
                cdi cdiVar = (cdi) P3;
                boolean z3 = z && nikVar.a > 1;
                booleanValue3 = ((Boolean) cdiVar.a()).booleanValue();
                boolean z4 = booleanValue3 && z3;
                if (z4) {
                    b2.t(-10753967);
                    cnvVar5 = cnvVar4;
                    f = 0.38f;
                    obj = obj2;
                    cckVar = cckVar2;
                    aI(alvVar2, nikVar, poyVar2, pz.e(b2).a, cre.h(pz.e(b2).a, 0.38f), b2, ((i4 << 3) & 112) | 6);
                    alvVar = alvVar2;
                    poyVar = poyVar2;
                    cckVar.U(false);
                } else {
                    alvVar = alvVar2;
                    poyVar = poyVar2;
                    obj = obj2;
                    cckVar = cckVar2;
                    cnvVar5 = cnvVar4;
                    f = 0.38f;
                    b2.t(-10493536);
                    cckVar.U(false);
                }
                if (z3) {
                    b2.t(-10289308);
                    boolean A = b2.A(cdiVar);
                    Object P4 = cckVar.P();
                    if (A || P4 == obj) {
                        P4 = new hdw(cdiVar, 2);
                        cckVar.Z(P4);
                    }
                    cckVar.U(false);
                    pjsVar = (pjs) P4;
                } else {
                    b2.t(-10255333);
                    cckVar.U(false);
                    pjsVar = null;
                }
                int i10 = i4 >> 3;
                int i11 = (i4 & 14) | (i10 & 112) | (i10 & 896);
                long j8 = j3;
                long j9 = j7;
                boolean z5 = z4;
                aJ(nikVar, j8, j9, z5, pjsVar, b2, i11);
                if (z5) {
                    b2.t(-10209328);
                    aK(alvVar, nikVar, poyVar, pz.e(b2).a, cre.h(pz.e(b2).a, f), b2, ((i4 << 3) & 112) | 6);
                    cckVar.U(false);
                } else {
                    b2.t(-9947936);
                    cckVar.U(false);
                }
                cckVar.U(true);
                cnvVar3 = cnvVar5;
                j4 = j9;
                j5 = j8;
            }
            H = b2.H();
            if (H == null) {
                H.c = new hem(nikVar, cnvVar3, j5, j4, z, i, i2, 1);
                return;
            }
            return;
        }
        cnvVar2 = cnvVar;
        if ((i & 384) != 0) {
        }
        if ((i & 3072) != 0) {
        }
        if ((i & 24576) == 0) {
        }
        if (b2.G((i3 & 9363) == 9362, i3 & 1)) {
        }
        H = b2.H();
        if (H == null) {
        }
    }

    public static void aI(alu aluVar, nik nikVar, poy poyVar, long j, long j2, cbl cblVar, int i) {
        int i2;
        cbl cblVar2;
        int i3 = i & 6;
        cbl b2 = cblVar.b(-359718651);
        if (i3 == 0) {
            i2 = (true != b2.A(aluVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != b2.A(nikVar) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != ((i & 512) == 0 ? b2.A(poyVar) : b2.C(poyVar)) ? 128 : 256;
        }
        if ((i & 3072) == 0) {
            i2 |= true != b2.z(j) ? 1024 : 2048;
        }
        if ((i & 24576) == 0) {
            i2 |= true != b2.z(j2) ? 8192 : 16384;
        }
        if (b2.G((i2 & 9363) != 9362, i2 & 1)) {
            boolean z = nikVar.d() > 0;
            cnv e2 = dge.e(akt.r(aluVar.a(cnv.e, cng.d), 24.0f, 0.0f, 0.0f, 0.0f), "page_indicator_left_arrow");
            boolean z2 = (i2 & 896) == 256 || ((i2 & 512) != 0 && b2.C(poyVar));
            boolean z3 = (i2 & 112) == 32;
            cck cckVar = (cck) b2;
            Object P = cckVar.P();
            if ((z2 | z3) || P == cbk.a) {
                P = new hdt(poyVar, nikVar, 3, null);
                cckVar.Z(P);
            }
            cblVar2 = b2;
            pu.c((pjs) P, e2, z, null, null, ely.J(502965283, new hek(nikVar, j, j2, 2), b2), cblVar2, 1572864, 56);
        } else {
            cblVar2 = b2;
            cblVar2.r();
        }
        cei H = cblVar2.H();
        if (H != null) {
            H.c = new hel(aluVar, nikVar, poyVar, j, j2, i, 2);
        }
    }

    public static void aJ(nik nikVar, final long j, final long j2, final boolean z, final pjs pjsVar, cbl cblVar, final int i) {
        int i2;
        long j3;
        long j4;
        cnv cnvVar;
        final nik nikVar2 = nikVar;
        int i3 = i & 6;
        cbl b2 = cblVar.b(-770725189);
        if (i3 == 0) {
            i2 = (true != b2.A(nikVar2) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            j3 = j;
            i2 |= true != b2.z(j3) ? 16 : 32;
        } else {
            j3 = j;
        }
        if ((i & 384) == 0) {
            j4 = j2;
            i2 |= true != b2.z(j4) ? 128 : 256;
        } else {
            j4 = j2;
        }
        if ((i & 3072) == 0) {
            i2 |= true != b2.B(z) ? 1024 : 2048;
        }
        if ((i & 24576) == 0) {
            i2 |= true != b2.C(pjsVar) ? 8192 : 16384;
        }
        int i4 = i2;
        if (b2.G((i4 & 9363) != 9362, i4 & 1)) {
            int i5 = nikVar2.a;
            if (pjsVar != null) {
                b2.t(221401841);
                String d2 = dgg.d(z ? R.string.page_indicator_hide_arrows_action_label : R.string.page_indicator_show_arrows_action_label, b2);
                int i6 = i4 & 57344;
                cns cnsVar = cnv.e;
                cck cckVar = (cck) b2;
                Object P = cckVar.P();
                if (i6 == 16384 || P == cbk.a) {
                    P = new bow(pjsVar, 5);
                    cckVar.Z(P);
                }
                cnv a2 = cxb.a(cnsVar, pjsVar, (PointerInputEventHandler) P);
                boolean A = b2.A(d2) | (i6 == 16384);
                Object P2 = cckVar.P();
                if (A || P2 == cbk.a) {
                    P2 = new gow(d2, pjsVar, 12);
                    cckVar.Z(P2);
                }
                cnvVar = djq.b(a2, false, (pkd) P2);
                cckVar.U(false);
            } else {
                b2.t(221952525);
                ((cck) b2).U(false);
                cnvVar = cnv.e;
            }
            nikVar2 = nikVar;
            aM(nikVar2, cnvVar, ely.J(-1602932974, new hfe(pkv.r(i5, 5), nikVar, j3, j4, 1), b2), b2, (i4 & 14) | 384);
        } else {
            b2.r();
        }
        cei H = b2.H();
        if (H != null) {
            H.c = new pkh() { // from class: hen
                @Override // defpackage.pkh
                public final Object a(Object obj, Object obj2) {
                    cbl cblVar2 = (cbl) obj;
                    ((Integer) obj2).intValue();
                    nik nikVar3 = nik.this;
                    int i7 = i | 1;
                    int i8 = 306783378 & i7;
                    int i9 = 613566756 & i7;
                    hob.aJ(nikVar3, j, j2, z, pjsVar, cblVar2, (i7 & (-920350135)) | i8 | (i9 >> 1) | ((i8 << 1) & i9));
                    return pgt.a;
                }
            };
        }
    }

    public static void aK(alu aluVar, nik nikVar, poy poyVar, long j, long j2, cbl cblVar, int i) {
        int i2;
        cbl cblVar2;
        int i3 = i & 6;
        cbl b2 = cblVar.b(-1729281780);
        int i4 = 2;
        if (i3 == 0) {
            i2 = (true != b2.A(aluVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != b2.A(nikVar) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != ((i & 512) == 0 ? b2.A(poyVar) : b2.C(poyVar)) ? 128 : 256;
        }
        if ((i & 3072) == 0) {
            i2 |= true != b2.z(j) ? 1024 : 2048;
        }
        if ((i & 24576) == 0) {
            i2 |= true != b2.z(j2) ? 8192 : 16384;
        }
        if (b2.G((i2 & 9363) != 9362, i2 & 1)) {
            boolean z = nikVar.d() < ((avh) nikVar.b).b() + (-1);
            cnv e2 = dge.e(akt.r(aluVar.a(cnv.e, cng.f), 0.0f, 0.0f, 24.0f, 0.0f), "page_indicator_right_arrow");
            boolean z2 = (i2 & 896) == 256 || ((i2 & 512) != 0 && b2.C(poyVar));
            boolean z3 = (i2 & 112) == 32;
            cck cckVar = (cck) b2;
            Object P = cckVar.P();
            if ((z2 | z3) || P == cbk.a) {
                P = new hdt(poyVar, nikVar, i4, null);
                cckVar.Z(P);
            }
            cblVar2 = b2;
            pu.c((pjs) P, e2, z, null, null, ely.J(-755883602, new hek(nikVar, j, j2, 0), b2), cblVar2, 1572864, 56);
        } else {
            cblVar2 = b2;
            cblVar2.r();
        }
        cei H = cblVar2.H();
        if (H != null) {
            H.c = new hel(aluVar, nikVar, poyVar, j, j2, i, 0);
        }
    }

    public static void aL(final nik nikVar, final int i, final long j, final long j2, final cnv cnvVar, cbl cblVar, final int i2) {
        int i3;
        int i4 = i2 & 6;
        cbl b2 = cblVar.b(1231170508);
        if (i4 == 0) {
            i3 = (true != b2.A(nikVar) ? 2 : 4) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= true != b2.y(i) ? 16 : 32;
        }
        if ((i2 & 384) == 0) {
            i3 |= true != b2.z(j) ? 128 : 256;
        }
        if ((i2 & 3072) == 0) {
            i3 |= true != b2.z(j2) ? 1024 : 2048;
        }
        if ((i2 & 24576) == 0) {
            i3 |= true != b2.A(cnvVar) ? 8192 : 16384;
        }
        int i5 = 0;
        if (b2.G((i3 & 9363) != 9362, i3 & 1)) {
            cnv b3 = aoj.b(cnvVar, 6.0f);
            boolean z = (i3 & 112) == 32;
            boolean z2 = (i3 & 14) == 4;
            cck cckVar = (cck) b2;
            Object P = cckVar.P();
            boolean z3 = z | z2;
            if (z3 || P == cbk.a) {
                P = new heh(i, nikVar, i5);
                cckVar.Z(P);
            }
            cnv d2 = crm.d(crm.m(b3, (pki) P), 0.0f, 0.0f, 0.0f, 0.0f, awe.a, true, 1042431);
            boolean z4 = (i3 & 7168) == 2048;
            boolean z5 = (i3 & 896) == 256;
            Object P2 = cckVar.P();
            if ((z3 | z4 | z5) || P2 == cbk.a) {
                P2 = new pkd() { // from class: hei
                    @Override // defpackage.pkd
                    public final Object a(Object obj) {
                        ctf ctfVar = (ctf) obj;
                        ctfVar.getClass();
                        nik nikVar2 = nikVar;
                        int c2 = nikVar2.c(nikVar2.d());
                        float b4 = nikVar2.b();
                        int i6 = nikVar2.a;
                        boolean e2 = nikVar2.e();
                        float f = 0.0f;
                        if (i6 > 0) {
                            int i7 = i;
                            int s = pkv.s(c2, 0, i6 - 1);
                            int aA = hob.aA(s, b4, i6, e2);
                            int az = hob.az(s, i6);
                            int az2 = hob.az(aA, i6);
                            if (s == aA || az != az2) {
                                float p = pkv.p(Math.abs(b4), 0.0f, 1.0f);
                                if (i7 == az) {
                                    f = 1.0f - p;
                                } else if (i7 == az2) {
                                    f = p;
                                }
                            } else if (i7 == az) {
                                f = 1.0f;
                            }
                        }
                        qv.g(ctfVar, qc.k(j2, j, f), 0L, 0.0f, 126);
                        return pgt.a;
                    }
                };
                cckVar.Z(P2);
            }
            alq.c(pu.j(d2, (pkd) P2), b2, 0);
        } else {
            b2.r();
        }
        cei H = b2.H();
        if (H != null) {
            H.c = new pkh() { // from class: hej
                @Override // defpackage.pkh
                public final Object a(Object obj, Object obj2) {
                    cbl cblVar2 = (cbl) obj;
                    ((Integer) obj2).intValue();
                    nik nikVar2 = nik.this;
                    int i6 = i2 | 1;
                    int i7 = 306783378 & i6;
                    int i8 = 613566756 & i6;
                    hob.aL(nikVar2, i, j, j2, cnvVar, cblVar2, (i6 & (-920350135)) | i7 | (i8 >> 1) | ((i7 << 1) & i8));
                    return pgt.a;
                }
            };
        }
    }

    public static void aM(nik nikVar, cnv cnvVar, pkh pkhVar, cbl cblVar, int i) {
        int i2;
        int i3 = i & 6;
        cbl b2 = cblVar.b(916609358);
        if (i3 == 0) {
            i2 = (true != b2.A(nikVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != b2.A(cnvVar) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != b2.C(pkhVar) ? 128 : 256;
        }
        if (b2.G((i2 & 147) != 146, i2 & 1)) {
            String e2 = dgg.e(R.string.page_indicator_dot_content_description, new Object[]{Integer.valueOf(nikVar.c(nikVar.d()) + 1), Integer.valueOf(nikVar.a)}, b2);
            ald aldVar = alj.d;
            cnm cnmVar = cng.n;
            cnv a2 = biu.a(dge.e(cnv.e, "dots").a(cnvVar));
            boolean A = b2.A(e2);
            cck cckVar = (cck) b2;
            Object P = cckVar.P();
            if (A || P == cbk.a) {
                P = new has(e2, 19);
                cckVar.Z(P);
            }
            cnv b3 = djq.b(a2, true, (pkd) P);
            czh a3 = aoe.a(aldVar, cnmVar, b2, 54);
            int f = a.f(cckVar.z);
            cjx ad = cckVar.ad();
            cnv l = pr.l(b2, b3);
            pjs pjsVar = dbp.a;
            b2.u();
            if (cckVar.y) {
                b2.i(pjsVar);
            } else {
                b2.w();
            }
            cft.b(b2, a3, dbp.e);
            cft.b(b2, ad, dbp.d);
            cft.b(b2, Integer.valueOf(f), dbp.f);
            cft.a(b2, dbp.g);
            cft.b(b2, l, dbp.c);
            pkhVar.a(b2, Integer.valueOf((i2 >> 6) & 14));
            cckVar.U(true);
        } else {
            b2.r();
        }
        cei H = b2.H();
        if (H != null) {
            H.c = new gwf((Object) nikVar, (Object) cnvVar, (Object) pkhVar, i, 9, (byte[]) null);
        }
    }

    public static nik aN(avh avhVar, int i, cbl cblVar, int i2) {
        avhVar.getClass();
        boolean z = ((((i2 & 14) ^ 6) > 4 && cblVar.A(avhVar)) || (i2 & 6) == 4) | ((((i2 & 112) ^ 48) > 32 && cblVar.y(i)) || (i2 & 48) == 32);
        cck cckVar = (cck) cblVar;
        Object P = cckVar.P();
        if (z || P == cbk.a) {
            P = new nik(avhVar, i, null);
            cckVar.Z(P);
        }
        return (nik) P;
    }

    public static cnv aO(cnv cnvVar, float f) {
        cnvVar.getClass();
        return crm.m(cnvVar, new hdz(f, 2));
    }

    public static void aP(pjs pjsVar, cnv cnvVar, cbl cblVar, int i) {
        int i2;
        pjs pjsVar2;
        int i3 = i & 6;
        cbl b2 = cblVar.b(-1337905807);
        if (i3 == 0) {
            i2 = (true != b2.C(pjsVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != b2.A(cnvVar) ? 16 : 32;
        }
        if (b2.G((i2 & 19) != 18, i2 & 1)) {
            pjsVar2 = pjsVar;
            pu.c(pjsVar2, dge.e(zj.p(aoj.e(cnvVar, 32.0f), pz.e(b2).G, awe.a), "FirstTutorialCloseButton"), false, null, null, hdp.a, b2, (i2 & 14) | 1572864, 60);
        } else {
            pjsVar2 = pjsVar;
            b2.r();
        }
        cei H = b2.H();
        if (H != null) {
            H.c = new gxx(pjsVar2, cnvVar, i, 6);
        }
    }

    public static void aQ(ctm ctmVar, String str, String str2, cnv cnvVar, cbl cblVar, int i) {
        int i2;
        cbl cblVar2;
        cnv cnvVar2;
        int i3 = i & 6;
        cbl b2 = cblVar.b(2024370830);
        if (i3 == 0) {
            i2 = (true != ((i & 8) == 0 ? b2.A(ctmVar) : b2.C(ctmVar)) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != b2.A(str) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != b2.A(str2) ? 128 : 256;
        }
        int i4 = i2 | 3072;
        if (b2.G((i4 & 147) != 146, i4 & 1)) {
            cns cnsVar = cnv.e;
            cnv n = aoj.n(cnsVar);
            cck cckVar = (cck) b2;
            Object P = cckVar.P();
            if (P == cbk.a) {
                P = new hct(20);
                cckVar.Z(P);
            }
            cnv b3 = djq.b(n, true, (pkd) P);
            czh a2 = aoe.a(alj.f(16.0f), cng.n, b2, 54);
            int f = a.f(cckVar.z);
            cjx ad = cckVar.ad();
            cnv l = pr.l(b2, b3);
            pjs pjsVar = dbp.a;
            b2.u();
            if (cckVar.y) {
                b2.i(pjsVar);
            } else {
                b2.w();
            }
            pkh pkhVar = dbp.e;
            cft.b(b2, a2, pkhVar);
            pkh pkhVar2 = dbp.d;
            cft.b(b2, ad, pkhVar2);
            Integer valueOf = Integer.valueOf(f);
            pkh pkhVar3 = dbp.f;
            cft.b(b2, valueOf, pkhVar3);
            pkd pkdVar = dbp.g;
            cft.a(b2, pkdVar);
            pkh pkhVar4 = dbp.c;
            cft.b(b2, l, pkhVar4);
            aoh aohVar = aoh.a;
            cnv p = zj.p(aoj.e(cnsVar, 48.0f), pz.e(b2).H, awe.a(12.0f));
            czh b4 = alq.b(cng.e, false);
            int f2 = a.f(cckVar.z);
            cjx ad2 = cckVar.ad();
            cnv l2 = pr.l(b2, p);
            b2.u();
            if (cckVar.y) {
                b2.i(pjsVar);
            } else {
                b2.w();
            }
            cft.b(b2, b4, pkhVar);
            cft.b(b2, ad2, pkhVar2);
            cft.b(b2, Integer.valueOf(f2), pkhVar3);
            cft.a(b2, pkdVar);
            cft.b(b2, l2, pkhVar4);
            bip.a(ctmVar, null, aoj.e(cnsVar, 24.0f), pz.e(b2).j, b2, (i4 & 14) | 440, 0);
            cckVar.U(true);
            cnv a3 = aohVar.a(cnsVar, 1.0f, true);
            czh a4 = aly.a(alj.f(2.0f), cng.j, b2, 6);
            int f3 = a.f(cckVar.z);
            cjx ad3 = cckVar.ad();
            cnv l3 = pr.l(b2, a3);
            b2.u();
            if (cckVar.y) {
                b2.i(pjsVar);
            } else {
                b2.w();
            }
            cft.b(b2, a4, pkhVar);
            cft.b(b2, ad3, pkhVar2);
            cft.b(b2, Integer.valueOf(f3), pkhVar3);
            cft.a(b2, pkdVar);
            cft.b(b2, l3, pkhVar4);
            cblVar2 = b2;
            bnt.c(str, null, pz.e(b2).q, null, 0L, dok.c, 0L, null, 0L, 0, false, 0, 0, null, pz.h(b2).w, cblVar2, ((i4 >> 3) & 14) | 1572864, 0, 131002);
            bnt.c(str2, null, pz.e(cblVar2).q, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, pz.h(cblVar2).k, cblVar2, (i4 >> 6) & 14, 0, 131066);
            cckVar.U(true);
            cckVar.U(true);
            cnvVar2 = cnsVar;
        } else {
            cblVar2 = b2;
            cblVar2.r();
            cnvVar2 = cnvVar;
        }
        cei H = cblVar2.H();
        if (H != null) {
            H.c = new dsq(ctmVar, str, str2, cnvVar2, i, 14);
        }
    }

    public static void aR(final pjs pjsVar, cnv cnvVar, final boolean z, cbl cblVar, int i) {
        int i2;
        cbl cblVar2;
        cnv cnvVar2;
        pjsVar.getClass();
        int i3 = i & 6;
        cbl b2 = cblVar.b(1372484324);
        if (i3 == 0) {
            i2 = (true != b2.C(pjsVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        int i4 = i2 | 48;
        if ((i & 384) == 0) {
            i4 |= true != b2.B(z) ? 128 : 256;
        }
        if (b2.G((i4 & 131) != 130, i4 & 1)) {
            cns cnsVar = cnv.e;
            bmr bmrVar = bmr.a;
            bmq b3 = bmk.b(bmrVar, pbt.aP(new bmr[]{bmrVar, bmr.b}), b2, 54, 4);
            cck cckVar = (cck) b2;
            Object P = cckVar.P();
            Object obj = cbk.a;
            if (P == obj) {
                P = new cpz();
                cckVar.Z(P);
            }
            final cpz cpzVar = (cpz) P;
            final String d2 = dgg.d(R.string.first_tutorial_close_button_description, b2);
            boolean A = b2.A(b3);
            Object P2 = cckVar.P();
            if (A || P2 == obj) {
                P2 = new gxy(cpzVar, b3, (pio) null, 4);
                cckVar.Z(P2);
            }
            ccf.f(b3, (pkh) P2, b2);
            cblVar2 = b2;
            pz.c(pjsVar, dge.e(cnsVar, "FirstTutorialBottomSheet"), b3, 0.0f, false, null, pz.e(b2).I, 0L, 8.0f, cre.h(-72057594037927936L, 0.65f), null, new glg(13), null, ely.J(343030722, new pki() { // from class: hdr
                /* JADX WARN: Multi-variable type inference failed */
                @Override // defpackage.pki
                public final Object a(Object obj2, Object obj3, Object obj4) {
                    boolean z2;
                    Object obj5 = (amb) obj2;
                    cbl cblVar3 = (cbl) obj3;
                    int intValue = ((Integer) obj4).intValue();
                    obj5.getClass();
                    int i5 = 1;
                    if ((intValue & 6) == 0) {
                        intValue |= true != cblVar3.A(obj5) ? 2 : 4;
                    }
                    if (cblVar3.G((intValue & 19) != 18, intValue & 1)) {
                        bgn bgnVar = bgn.a;
                        cns cnsVar2 = cnv.e;
                        cnh cnhVar = cng.k;
                        cnv a2 = amb.a(cnsVar2, cnhVar);
                        Object f = cblVar3.f();
                        Object obj6 = cbk.a;
                        if (f == obj6) {
                            f = new hds(i5);
                            cblVar3.v(f);
                        }
                        pjs pjsVar2 = pjsVar;
                        Object obj7 = d2;
                        bgnVar.a(djq.a(a2, (pkd) f), 0.0f, 0.0f, null, 0L, cblVar3, 196608, 30);
                        cnv n = aoj.n(cnsVar2);
                        boolean A2 = cblVar3.A(obj7) | cblVar3.A(pjsVar2);
                        Object f2 = cblVar3.f();
                        if (A2 || f2 == obj6) {
                            f2 = new gow(obj7, pjsVar2, 11);
                            cblVar3.v(f2);
                        }
                        cnv r = akt.r(ely.ac(djq.b(n, false, (pkd) f2), bgn.b(cblVar3)), 24.0f, 16.0f, 24.0f, 0.0f);
                        czh b4 = alq.b(cng.a, false);
                        int f3 = a.f(cblVar3.a());
                        cjx L = cblVar3.L();
                        cnv l = pr.l(cblVar3, r);
                        pjs pjsVar3 = dbp.a;
                        cblVar3.K();
                        cblVar3.u();
                        if (cblVar3.E()) {
                            cblVar3.i(pjsVar3);
                        } else {
                            cblVar3.w();
                        }
                        pkh pkhVar = dbp.e;
                        cft.b(cblVar3, b4, pkhVar);
                        pkh pkhVar2 = dbp.d;
                        cft.b(cblVar3, L, pkhVar2);
                        Integer valueOf = Integer.valueOf(f3);
                        pkh pkhVar3 = dbp.f;
                        cft.b(cblVar3, valueOf, pkhVar3);
                        pkd pkdVar = dbp.g;
                        cft.a(cblVar3, pkdVar);
                        pkh pkhVar4 = dbp.c;
                        cft.b(cblVar3, l, pkhVar4);
                        alv alvVar = alv.a;
                        cnv n2 = aoj.n(cnsVar2);
                        czh a3 = aly.a(alj.f(16.0f), cnhVar, cblVar3, 54);
                        int f4 = a.f(cblVar3.a());
                        cjx L2 = cblVar3.L();
                        cnv l2 = pr.l(cblVar3, n2);
                        cblVar3.K();
                        cblVar3.u();
                        if (cblVar3.E()) {
                            cblVar3.i(pjsVar3);
                        } else {
                            cblVar3.w();
                        }
                        cft.b(cblVar3, a3, pkhVar);
                        cft.b(cblVar3, L2, pkhVar2);
                        cft.b(cblVar3, Integer.valueOf(f4), pkhVar3);
                        cft.a(cblVar3, pkdVar);
                        cft.b(cblVar3, l2, pkhVar4);
                        bip.a(dgg.f(R.drawable.pen_spark, cblVar3, 0), null, aoj.e(cnsVar2, 32.0f), pz.e(cblVar3).a, cblVar3, 440, 0);
                        cnv aD = ely.aD(aoj.n(cnsVar2), ely.aC(cblVar3), true, true);
                        czh a4 = aly.a(alj.c, cng.j, cblVar3, 0);
                        int f5 = a.f(cblVar3.a());
                        cjx L3 = cblVar3.L();
                        cnv l3 = pr.l(cblVar3, aD);
                        cblVar3.K();
                        cblVar3.u();
                        if (cblVar3.E()) {
                            cblVar3.i(pjsVar3);
                        } else {
                            cblVar3.w();
                        }
                        cpz cpzVar2 = cpzVar;
                        cft.b(cblVar3, a4, pkhVar);
                        cft.b(cblVar3, L3, pkhVar2);
                        cft.b(cblVar3, Integer.valueOf(f5), pkhVar3);
                        cft.a(cblVar3, pkdVar);
                        cft.b(cblVar3, l3, pkhVar4);
                        cnv C = zj.C(px.o(aoj.n(cnsVar2), cpzVar2), true, null);
                        Object f6 = cblVar3.f();
                        if (f6 == obj6) {
                            z2 = false;
                            f6 = new hds(0 == true ? 1 : 0);
                            cblVar3.v(f6);
                        } else {
                            z2 = false;
                        }
                        boolean z3 = z;
                        bnt.c(dgg.d(R.string.first_tutorial_sheet_title, cblVar3), djq.b(C, z2, (pkd) f6), pz.e(cblVar3).q, null, 0L, null, 0L, new drc(3), 0L, 0, false, 0, 0, null, pz.h(cblVar3).f, cblVar3, 0, 0, 130040);
                        ely.af(aoj.b(cnsVar2, 24.0f), cblVar3);
                        hob.aT(z3, null, cblVar3, 0);
                        ely.af(aoj.b(cnsVar2, 27.0f), cblVar3);
                        bnt.c(dgg.d(R.string.first_tutorial_more_sources, cblVar3), aoj.n(cnsVar2), pz.e(cblVar3).q, null, 0L, null, 0L, new drc(3), 0L, 0, false, 0, 0, null, pz.h(cblVar3).k, cblVar3, 48, 0, 130040);
                        ely.af(aoj.b(cnsVar2, 16.0f), cblVar3);
                        hob.aS(null, cblVar3, 0);
                        cblVar3.m();
                        cblVar3.m();
                        cnv a5 = alvVar.a(cnsVar2, cng.c);
                        Object f7 = cblVar3.f();
                        if (f7 == obj6) {
                            f7 = new hds(2);
                            cblVar3.v(f7);
                        }
                        hob.aP(pjsVar2, djq.b(a5, false, (pkd) f7), cblVar3, 0);
                        cblVar3.m();
                    } else {
                        cblVar3.r();
                    }
                    return pgt.a;
                }
            }, b2), cblVar2, (i4 & 14) | 905969664, 3078, 4280);
            cnvVar2 = cnsVar;
        } else {
            cblVar2 = b2;
            cblVar2.r();
            cnvVar2 = cnvVar;
        }
        cei H = cblVar2.H();
        if (H != null) {
            H.c = new gwb(pjsVar, cnvVar2, z, i, 3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void aS(cnv cnvVar, cbl cblVar, int i) {
        int i2 = i | 6;
        int i3 = 1;
        cbl b2 = cblVar.b(-1074464278);
        if (b2.G(i2 & 1, i2 & 1)) {
            cnvVar = cnv.e;
            Object obj = (hrw) b2.e(dgv.o);
            Object d2 = dgg.d(R.string.first_tutorial_privacy_policy_url, b2);
            Object d3 = dgg.d(R.string.first_tutorial_terms_of_service_url, b2);
            cnv n = aoj.n(cnvVar);
            czh a2 = aoe.a(alj.g(12.0f, cng.k), cng.n, b2, 54);
            cck cckVar = (cck) b2;
            int f = a.f(cckVar.z);
            cjx ad = cckVar.ad();
            cnv l = pr.l(b2, n);
            pjs pjsVar = dbp.a;
            b2.u();
            if (cckVar.y) {
                b2.i(pjsVar);
            } else {
                b2.w();
            }
            cft.b(b2, a2, dbp.e);
            cft.b(b2, ad, dbp.d);
            cft.b(b2, Integer.valueOf(f), dbp.f);
            cft.a(b2, dbp.g);
            cft.b(b2, l, dbp.c);
            String d4 = dgg.d(R.string.first_tutorial_privacy_policy, b2);
            boolean C = b2.C(obj) | b2.A(d2);
            Object P = cckVar.P();
            if (C || P == cbk.a) {
                P = new hdt(obj, d2, i3);
                cckVar.Z(P);
            }
            int i4 = 0;
            aU(d4, (pjs) P, null, b2, 0);
            alq.c(zj.p(aoj.e(cnvVar, 3.0f), pz.e(b2).s, awe.a), b2, 0);
            String d5 = dgg.d(R.string.first_tutorial_terms_of_service, b2);
            boolean C2 = b2.C(obj) | b2.A(d3);
            Object P2 = cckVar.P();
            if (C2 || P2 == cbk.a) {
                P2 = new hdt(obj, d3, i4);
                cckVar.Z(P2);
            }
            aU(d5, (pjs) P2, null, b2, 0);
            cckVar.U(true);
        } else {
            b2.r();
        }
        cei H = b2.H();
        if (H != null) {
            H.c = new bky(cnvVar, i, 12);
        }
    }

    public static void aT(boolean z, cnv cnvVar, cbl cblVar, int i) {
        int i2;
        int i3 = i & 6;
        cbl b2 = cblVar.b(145017643);
        if (i3 == 0) {
            i2 = (true != b2.B(z) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        int i4 = i2 | 48;
        int i5 = 3;
        if (b2.G((i4 & 3) != 2, i4 & 1)) {
            cns cnsVar = cnv.e;
            cnv n = aoj.n(cnsVar);
            czh a2 = aly.a(alj.f(24.0f), cng.j, b2, 54);
            cck cckVar = (cck) b2;
            int f = a.f(cckVar.z);
            cjx ad = cckVar.ad();
            cnv l = pr.l(b2, n);
            pjs pjsVar = dbp.a;
            b2.u();
            if (cckVar.y) {
                b2.i(pjsVar);
            } else {
                b2.w();
            }
            cft.b(b2, a2, dbp.e);
            cft.b(b2, ad, dbp.d);
            cft.b(b2, Integer.valueOf(f), dbp.f);
            cft.a(b2, dbp.g);
            cft.b(b2, l, dbp.c);
            cnvVar = cnsVar;
            bnt.c(dgg.d(R.string.first_tutorial_sheet_description, b2), aoj.n(cnsVar), pz.e(b2).q, null, 0L, null, 0L, new drc(i5), 0L, 0, false, 0, 0, null, pz.h(b2).k, b2, 48, 0, 130040);
            b2 = b2;
            aQ(dgg.f(R.drawable.ic_feature_search, b2, 0), dgg.d(R.string.first_tutorial_feature_search_title, b2), dgg.d(R.string.first_tutorial_feature_search, b2), null, b2, 8);
            aQ(dgg.f(R.drawable.ic_feature_weather, b2, 0), dgg.d(R.string.first_tutorial_feature_weather_title, b2), dgg.d(R.string.first_tutorial_feature_weather, b2), null, b2, 8);
            aQ(dgg.f(R.drawable.ic_feature_shortcuts, b2, 0), dgg.d(R.string.first_tutorial_feature_shortcuts_title, b2), dgg.d(R.string.first_tutorial_feature_shortcuts, b2), null, b2, 8);
            if (z) {
                b2.t(1410499263);
                aQ(dgg.f(R.drawable.ic_feature_gmail, b2, 0), dgg.d(R.string.first_tutorial_feature_gmail_title, b2), dgg.d(R.string.first_tutorial_feature_gmail_subtitle, b2), null, b2, 8);
                cckVar.U(false);
            } else {
                b2.t(1410747201);
                cckVar.U(false);
            }
            cckVar.U(true);
        } else {
            b2.r();
        }
        cnv cnvVar2 = cnvVar;
        cei H = b2.H();
        if (H != null) {
            H.c = new bop(z, cnvVar2, i, 3);
        }
    }

    public static void aU(String str, pjs pjsVar, cnv cnvVar, cbl cblVar, int i) {
        String str2;
        int i2;
        cbl cblVar2;
        cnv cnvVar2;
        int i3 = i & 6;
        cbl b2 = cblVar.b(1649144407);
        if (i3 == 0) {
            str2 = str;
            i2 = i | (true != b2.A(str2) ? 2 : 4);
        } else {
            str2 = str;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != b2.C(pjsVar) ? 16 : 32;
        }
        int i4 = i2 | 384;
        int i5 = 0;
        if (b2.G((i4 & 19) != 18, i4 & 1)) {
            cns cnsVar = cnv.e;
            cblVar2 = b2;
            String str3 = str2;
            bnt.c(str3, zj.z(biu.a(cnsVar), true, null, new djl(i5), pjsVar), pz.e(b2).s, null, 0L, null, 0L, new drc(3), 0L, 0, false, 0, 0, null, pz.h(b2).l, cblVar2, i4 & 14, 0, 130040);
            cnvVar2 = cnsVar;
        } else {
            cblVar2 = b2;
            cblVar2.r();
            cnvVar2 = cnvVar;
        }
        cei H = cblVar2.H();
        if (H != null) {
            H.c = new gwf(str, pjsVar, cnvVar2, i, 8);
        }
    }

    public static void aV(boolean z, cnv cnvVar, cbl cblVar, int i) {
        int i2;
        cbl cblVar2;
        int i3 = i & 6;
        cbl b2 = cblVar.b(149213001);
        if (i3 == 0) {
            i2 = (true != b2.B(z) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != b2.A(cnvVar) ? 16 : 32;
        }
        if (b2.G((i2 & 19) != 18, i2 & 1)) {
            int i4 = z ? R.string.first_tutorial_banner_subtitle : R.string.first_tutorial_banner_subtitle_generic;
            czh a2 = aly.a(alj.f(4.0f), cng.j, b2, 6);
            cck cckVar = (cck) b2;
            int f = a.f(cckVar.z);
            cjx ad = cckVar.ad();
            cnv l = pr.l(b2, cnvVar);
            pjs pjsVar = dbp.a;
            b2.u();
            if (cckVar.y) {
                b2.i(pjsVar);
            } else {
                b2.w();
            }
            cft.b(b2, a2, dbp.e);
            cft.b(b2, ad, dbp.d);
            cft.b(b2, Integer.valueOf(f), dbp.f);
            cft.a(b2, dbp.g);
            cft.b(b2, l, dbp.c);
            cblVar2 = b2;
            bnt.c(dgg.d(R.string.first_tutorial_sheet_title, b2), null, pz.e(b2).q, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, pz.h(b2).h, cblVar2, 0, 0, 131066);
            bnt.c(dgg.d(i4, cblVar2), null, pz.e(cblVar2).s, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, pz.h(cblVar2).k, cblVar2, 0, 0, 131066);
            cckVar.U(true);
        } else {
            cblVar2 = b2;
            cblVar2.r();
        }
        cei H = cblVar2.H();
        if (H != null) {
            H.c = new bop(z, cnvVar, i, 2);
        }
    }

    public static void aW(pjs pjsVar, cnv cnvVar, final boolean z, cbl cblVar, int i) {
        int i2;
        cbl cblVar2;
        int i3 = i & 6;
        cbl b2 = cblVar.b(-1603127422);
        if (i3 == 0) {
            i2 = (true != b2.C(pjsVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != b2.A(cnvVar) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != b2.B(z) ? 128 : 256;
        }
        int i4 = i2;
        if (b2.G((i4 & 147) != 146, i4 & 1)) {
            String d2 = dgg.d(R.string.first_tutorial_banner_click_action_label, b2);
            awa awaVar = hhq.a;
            awa awaVar2 = hhq.a;
            bhd j = ps.j(pz.e(b2).D, 0L, 0L, 0L, b2, 14);
            cnv e2 = dge.e(cnvVar, "FirstTutorialBanner");
            boolean A = b2.A(d2);
            cck cckVar = (cck) b2;
            Object P = cckVar.P();
            int i5 = 14;
            if (A || P == cbk.a) {
                P = new has(d2, i5);
                cckVar.Z(P);
            }
            ps.i(pjsVar, djq.b(e2, false, (pkd) P), false, awaVar2, j, null, ely.J(1612369783, new pki() { // from class: hdq
                @Override // defpackage.pki
                public final Object a(Object obj, Object obj2, Object obj3) {
                    cbl cblVar3 = (cbl) obj2;
                    int intValue = ((Integer) obj3).intValue();
                    ((amb) obj).getClass();
                    int i6 = intValue & 17;
                    if (cblVar3.G(i6 != 16, intValue & 1)) {
                        cns cnsVar = cnv.e;
                        cnv r = akt.r(aoj.n(cnsVar), 16.0f, 16.0f, 8.0f, 16.0f);
                        ald f = alj.f(16.0f);
                        cnm cnmVar = cng.n;
                        czh a2 = aoe.a(f, cnmVar, cblVar3, 54);
                        int f2 = a.f(cblVar3.a());
                        cjx L = cblVar3.L();
                        cnv l = pr.l(cblVar3, r);
                        pjs pjsVar2 = dbp.a;
                        cblVar3.K();
                        cblVar3.u();
                        if (cblVar3.E()) {
                            cblVar3.i(pjsVar2);
                        } else {
                            cblVar3.w();
                        }
                        boolean z2 = z;
                        cft.b(cblVar3, a2, dbp.e);
                        cft.b(cblVar3, L, dbp.d);
                        cft.b(cblVar3, Integer.valueOf(f2), dbp.f);
                        cft.a(cblVar3, dbp.g);
                        cft.b(cblVar3, l, dbp.c);
                        aoh aohVar = aoh.a;
                        ctm f3 = dgg.f(R.drawable.pen_spark, cblVar3, 0);
                        long j2 = pz.e(cblVar3).a;
                        cnv e3 = aoj.e(cnsVar, 24.0f);
                        cnm cnmVar2 = cng.m;
                        bip.a(f3, null, aohVar.b(e3, cnmVar2), j2, cblVar3, 56, 0);
                        hob.aV(z2, aohVar.b(aohVar.a(cnsVar, 1.0f, true), cnmVar2), cblVar3, 0);
                        bip.b(pv.c(), null, aohVar.b(aoj.e(cnsVar, 24.0f), cnmVar), pz.e(cblVar3).s, cblVar3, 48, 0);
                        cblVar3.m();
                    } else {
                        cblVar3.r();
                    }
                    return pgt.a;
                }
            }, b2), b2, (i4 & 14) | 100663296);
            cblVar2 = b2;
        } else {
            cblVar2 = b2;
            cblVar2.r();
        }
        cei H = cblVar2.H();
        if (H != null) {
            H.c = new gwb(pjsVar, cnvVar, z, i, 2);
        }
    }

    public static void aX(final cts ctsVar, final String str, final int i, final String str2, final int i2, final boolean z, final mfd mfdVar, final pjs pjsVar, cbl cblVar, final int i3) {
        int i4;
        int i5;
        long j;
        cnv a2;
        int i6 = i3 & 6;
        cbl b2 = cblVar.b(319175826);
        if (i6 == 0) {
            i4 = (true != b2.A(ctsVar) ? 2 : 4) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= true != b2.A(str) ? 16 : 32;
        }
        if ((i3 & 384) == 0) {
            i5 = i;
            i4 |= true != b2.y(i5) ? 128 : 256;
        } else {
            i5 = i;
        }
        if ((i3 & 3072) == 0) {
            i4 |= true != b2.A(str2) ? 1024 : 2048;
        }
        if ((i3 & 24576) == 0) {
            i4 |= true != b2.y(i2) ? 8192 : 16384;
        }
        if ((196608 & i3) == 0) {
            i4 |= true != b2.B(z) ? 65536 : 131072;
        }
        if ((1572864 & i3) == 0) {
            i4 |= true != b2.C(mfdVar) ? 524288 : 1048576;
        }
        if ((12582912 & i3) == 0) {
            i4 |= true != b2.C(pjsVar) ? 4194304 : 8388608;
        }
        int i7 = i4;
        if (b2.G((i7 & 4793491) != 4793490, i7 & 1)) {
            final String e2 = dgg.e(R.string.widget_category_header_content_description, new Object[]{str, Integer.valueOf(i5), str2}, b2);
            boolean z2 = (i7 & 458752) == 131072;
            cns cnsVar = cnv.e;
            boolean A = z2 | b2.A(e2);
            boolean z3 = (i7 & 57344) == 16384;
            cck cckVar = (cck) b2;
            Object P = cckVar.P();
            if ((A | z3) || P == cbk.a) {
                P = new pkd() { // from class: hde
                    @Override // defpackage.pkd
                    public final Object a(Object obj) {
                        djz djzVar = (djz) obj;
                        djzVar.getClass();
                        djzVar.a(djw.L, Boolean.valueOf(z));
                        dgk.l(djzVar, e2);
                        dgk.k(djzVar, new dje(i2, 0));
                        return pgt.a;
                    }
                };
                cckVar.Z(P);
            }
            cnv p = aoj.p(aoj.n(djq.b(cnsVar, true, (pkd) P)), null, 3);
            awa awaVar = hhq.a;
            cnv d2 = crm.d(p, 0.0f, 0.0f, 0.0f, 0.0f, hhq.b, true, 1042431);
            if (z) {
                b2.t(-489709654);
                j = pz.e(b2).h;
                cckVar.U(false);
            } else {
                b2.t(-489634510);
                j = pz.e(b2).E;
                cckVar.U(false);
            }
            a2 = d2.a(new abv(j, null, crw.a, 2));
            boolean C = b2.C(mfdVar) | ((i7 & 29360128) == 8388608);
            Object P2 = cckVar.P();
            if (C || P2 == cbk.a) {
                P2 = new gxw(mfdVar, pjsVar, 20);
                cckVar.Z(P2);
            }
            cnv z4 = zj.z(a2, true, null, null, (pjs) P2);
            czh b3 = alq.b(cng.a, false);
            int f = a.f(cckVar.z);
            cjx ad = cckVar.ad();
            cnv l = pr.l(b2, z4);
            pjs pjsVar2 = dbp.a;
            b2.u();
            if (cckVar.y) {
                b2.i(pjsVar2);
            } else {
                b2.w();
            }
            pkh pkhVar = dbp.e;
            cft.b(b2, b3, pkhVar);
            pkh pkhVar2 = dbp.d;
            cft.b(b2, ad, pkhVar2);
            Integer valueOf = Integer.valueOf(f);
            pkh pkhVar3 = dbp.f;
            cft.b(b2, valueOf, pkhVar3);
            pkd pkdVar = dbp.g;
            cft.a(b2, pkdVar);
            pkh pkhVar4 = dbp.c;
            cft.b(b2, l, pkhVar4);
            cnm cnmVar = cng.n;
            ald f2 = alj.f(12.0f);
            Object P3 = cckVar.P();
            if (P3 == cbk.a) {
                P3 = new hct(10);
                cckVar.Z(P3);
            }
            cnv n = aoj.n(akt.p(djq.a(cnsVar, (pkd) P3), 14.0f));
            czh a3 = aoe.a(f2, cnmVar, b2, 54);
            int f3 = a.f(cckVar.z);
            cjx ad2 = cckVar.ad();
            cnv l2 = pr.l(b2, n);
            b2.u();
            if (cckVar.y) {
                b2.i(pjsVar2);
            } else {
                b2.w();
            }
            cft.b(b2, a3, pkhVar);
            cft.b(b2, ad2, pkhVar2);
            cft.b(b2, Integer.valueOf(f3), pkhVar3);
            cft.a(b2, pkdVar);
            cft.b(b2, l2, pkhVar4);
            aoh aohVar = aoh.a;
            cnv p2 = zj.p(aoj.b(aoj.i(cnsVar, 36.0f), 36.0f), pz.e(b2).c, awe.a);
            cni cniVar = cng.e;
            czh b4 = alq.b(cniVar, false);
            int f4 = a.f(cckVar.z);
            cjx ad3 = cckVar.ad();
            cnv l3 = pr.l(b2, p2);
            b2.u();
            if (cckVar.y) {
                b2.i(pjsVar2);
            } else {
                b2.w();
            }
            cft.b(b2, b4, pkhVar);
            cft.b(b2, ad3, pkhVar2);
            cft.b(b2, Integer.valueOf(f4), pkhVar3);
            cft.a(b2, pkdVar);
            cft.b(b2, l3, pkhVar4);
            alv alvVar = alv.a;
            b2.t(799277653);
            kwq.aT(ctsVar, null, alvVar.a(cnsVar, cniVar), pz.e(b2).d, b2, (i7 & 14) | 48, 0);
            cckVar.U(false);
            cckVar.U(true);
            cnv a4 = aohVar.a(cnsVar, 1.0f, true);
            czh a5 = aly.a(alj.c, cng.j, b2, 0);
            int f5 = a.f(cckVar.z);
            cjx ad4 = cckVar.ad();
            cnv l4 = pr.l(b2, a4);
            b2.u();
            if (cckVar.y) {
                b2.i(pjsVar2);
            } else {
                b2.w();
            }
            cft.b(b2, a5, pkhVar);
            cft.b(b2, ad4, pkhVar2);
            cft.b(b2, Integer.valueOf(f5), pkhVar3);
            cft.a(b2, pkdVar);
            cft.b(b2, l4, pkhVar4);
            kwq.aL(str, null, pz.e(b2).q, null, 0L, null, 0L, null, 0L, 2, false, 1, 0, null, pz.h(b2).x, b2, (i7 >> 3) & 14, 24960, 110586);
            czh a6 = aoe.a(alj.g(4.0f, cng.k), cnmVar, b2, 54);
            int f6 = a.f(cckVar.z);
            cjx ad5 = cckVar.ad();
            cnv l5 = pr.l(b2, cnsVar);
            b2.u();
            if (cckVar.y) {
                b2.i(pjsVar2);
            } else {
                b2.w();
            }
            cft.b(b2, a6, pkhVar);
            cft.b(b2, ad5, pkhVar2);
            cft.b(b2, Integer.valueOf(f6), pkhVar3);
            cft.a(b2, pkdVar);
            cft.b(b2, l5, pkhVar4);
            kwq.aL(String.valueOf(i), null, pz.e(b2).s, null, 0L, null, 0L, null, 0L, 0, false, 1, 0, null, pz.h(b2).n, b2, 0, 24576, 114682);
            kwq.aL(str2, null, pz.e(b2).s, null, 0L, null, 0L, null, 0L, 0, false, 1, 0, null, pz.h(b2).n, b2, (i7 >> 9) & 14, 24576, 114682);
            b2 = b2;
            cckVar.U(true);
            cckVar.U(true);
            cckVar.U(true);
            cckVar.U(true);
        } else {
            b2.r();
        }
        cei H = b2.H();
        if (H != null) {
            H.c = new pkh() { // from class: hdf
                @Override // defpackage.pkh
                public final Object a(Object obj, Object obj2) {
                    cbl cblVar2 = (cbl) obj;
                    ((Integer) obj2).intValue();
                    cts ctsVar2 = cts.this;
                    String str3 = str;
                    int i8 = i;
                    String str4 = str2;
                    int i9 = i3 | 1;
                    int i10 = 306783378 & i9;
                    int i11 = 613566756 & i9;
                    hob.aX(ctsVar2, str3, i8, str4, i2, z, mfdVar, pjsVar, cblVar2, (i9 & (-920350135)) | i10 | (i11 >> 1) | ((i10 << 1) & i11));
                    return pgt.a;
                }
            };
        }
    }

    public static void aY(List list, pkd pkdVar, mfd mfdVar, float f, cnv cnvVar, cbl cblVar, int i) {
        int i2;
        cnv cnvVar2;
        int i3 = i & 6;
        cbl b2 = cblVar.b(1223184743);
        int i4 = 1;
        if (i3 == 0) {
            i2 = (true != ((i & 8) == 0 ? b2.A(list) : b2.C(list)) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != b2.C(pkdVar) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != b2.C(mfdVar) ? 128 : 256;
        }
        if ((i & 3072) == 0) {
            i2 |= true != b2.x(f) ? 1024 : 2048;
        }
        int i5 = i2 | 24576;
        if (b2.G((i5 & 1171) != 1170, i5 & 1)) {
            cns cnsVar = cnv.e;
            ely.ag(aoj.n(cnsVar), alj.g(f, cng.k), alj.f(24.0f), null, 2, 0, ely.J(-2070488222, new hco(list, mfdVar, pkdVar, i4), b2), b2, 1597824, 40);
            cnvVar2 = cnsVar;
        } else {
            b2.r();
            cnvVar2 = cnvVar;
        }
        cei H = b2.H();
        if (H != null) {
            H.c = new hcn(list, pkdVar, mfdVar, f, cnvVar2, i, 1);
        }
    }

    public static void aZ(List list, pkd pkdVar, mfd mfdVar, cnv cnvVar, cbl cblVar, int i) {
        int i2;
        cnv cnvVar2;
        int i3;
        ArrayList arrayList;
        int i4 = i & 6;
        cbl b2 = cblVar.b(1967859983);
        if (i4 == 0) {
            i2 = (true != ((i & 8) == 0 ? b2.A(list) : b2.C(list)) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != b2.C(pkdVar) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != b2.C(mfdVar) ? 128 : 256;
        }
        int i5 = i2 | 3072;
        if (b2.G((i5 & 147) != 146, i5 & 1)) {
            cns cnsVar = cnv.e;
            ald f = alj.f(24.0f);
            cnh cnhVar = cng.k;
            cnv n = aoj.n(cnsVar);
            czh a2 = aly.a(f, cnhVar, b2, 54);
            cck cckVar = (cck) b2;
            int f2 = a.f(cckVar.z);
            cjx ad = cckVar.ad();
            cnv l = pr.l(b2, n);
            pjs pjsVar = dbp.a;
            b2.u();
            if (cckVar.y) {
                b2.i(pjsVar);
            } else {
                b2.w();
            }
            pkh pkhVar = dbp.e;
            cft.b(b2, a2, pkhVar);
            pkh pkhVar2 = dbp.d;
            cft.b(b2, ad, pkhVar2);
            Integer valueOf = Integer.valueOf(f2);
            pkh pkhVar3 = dbp.f;
            cft.b(b2, valueOf, pkhVar3);
            pkd pkdVar2 = dbp.g;
            cft.a(b2, pkdVar2);
            pkh pkhVar4 = dbp.c;
            cft.b(b2, l, pkhVar4);
            b2.t(676165016);
            if (list instanceof RandomAccess) {
                int size = list.size();
                i3 = i5;
                arrayList = new ArrayList((size / 2) + (size % 2 == 0 ? 0 : 1));
                int i6 = 0;
                while (i6 >= 0 && i6 < size) {
                    int i7 = i6;
                    int r = pkv.r(2, size - i7);
                    ArrayList arrayList2 = new ArrayList(r);
                    int i8 = size;
                    int i9 = 0;
                    while (i9 < r) {
                        arrayList2.add(list.get(i9 + i7));
                        i9++;
                        r = r;
                    }
                    arrayList.add(arrayList2);
                    i6 = i7 + 2;
                    size = i8;
                }
            } else {
                i3 = i5;
                arrayList = new ArrayList();
                Iterator it = list.iterator();
                it.getClass();
                Iterator c2 = !it.hasNext() ? phi.a : pkv.c(new phs(it, null));
                while (c2.hasNext()) {
                    arrayList.add((List) c2.next());
                }
            }
            Iterator it2 = arrayList.iterator();
            int i10 = 0;
            while (it2.hasNext()) {
                Object next = it2.next();
                int i11 = i10 + 1;
                if (i10 < 0) {
                    pbt.k();
                }
                List list2 = (List) next;
                alc g = alj.g(24.0f, cnhVar);
                cnm cnmVar = cng.m;
                Iterator it3 = it2;
                cnv n2 = aoj.n(cnsVar);
                czh a3 = aoe.a(g, cnmVar, b2, 54);
                int f3 = a.f(cckVar.z);
                cjx ad2 = cckVar.ad();
                cnv l2 = pr.l(b2, n2);
                b2.u();
                if (cckVar.y) {
                    b2.i(pjsVar);
                } else {
                    b2.w();
                }
                cft.b(b2, a3, pkhVar);
                cft.b(b2, ad2, pkhVar2);
                cft.b(b2, Integer.valueOf(f3), pkhVar3);
                cft.a(b2, pkdVar2);
                cft.b(b2, l2, pkhVar4);
                aoh aohVar = aoh.a;
                b2.t(391499108);
                Iterator it4 = list2.iterator();
                int i12 = 0;
                while (it4.hasNext()) {
                    Object next2 = it4.next();
                    int i13 = i12 + 1;
                    if (i12 < 0) {
                        pbt.k();
                    }
                    hbx hbxVar = (hbx) next2;
                    Iterator it5 = it4;
                    cnv a4 = aohVar.a(cnsVar, 1.0f, true);
                    aoh aohVar2 = aohVar;
                    czh b3 = alq.b(list2.size() == 1 ? cng.a : i12 == 0 ? cng.c : cng.a, false);
                    int f4 = a.f(cckVar.z);
                    cjx ad3 = cckVar.ad();
                    cnv l3 = pr.l(b2, a4);
                    b2.u();
                    if (cckVar.y) {
                        b2.i(pjsVar);
                    } else {
                        b2.w();
                    }
                    cft.b(b2, b3, pkhVar);
                    cft.b(b2, ad3, pkhVar2);
                    cft.b(b2, Integer.valueOf(f4), pkhVar3);
                    cft.a(b2, pkdVar2);
                    cft.b(b2, l3, pkhVar4);
                    boolean C = ((i3 & 112) == 32) | b2.C(hbxVar);
                    Object P = cckVar.P();
                    if (C || P == cbk.a) {
                        P = new gxw(pkdVar, hbxVar, 17, null);
                        cckVar.Z(P);
                    }
                    bb(hbxVar, mfdVar, null, 240.0f, (pjs) P, b2, ((i3 >> 3) & 112) | 27648);
                    cckVar.U(true);
                    pkhVar = pkhVar;
                    pkhVar4 = pkhVar4;
                    pkhVar2 = pkhVar2;
                    i12 = i13;
                    it4 = it5;
                    aohVar = aohVar2;
                    cnhVar = cnhVar;
                }
                cckVar.U(false);
                cckVar.U(true);
                pkhVar4 = pkhVar4;
                i10 = i11;
                it2 = it3;
            }
            cckVar.U(false);
            cckVar.U(true);
            cnvVar2 = cnsVar;
        } else {
            b2.r();
            cnvVar2 = cnvVar;
        }
        cei H = b2.H();
        if (H != null) {
            H.c = new dsq(list, pkdVar, mfdVar, cnvVar2, i, 13);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x04c3  */
    /* JADX WARN: Removed duplicated region for block: B:108:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x04a6  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x04b8  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x03eb  */
    /* JADX WARN: Type inference failed for: r9v11, types: [drp, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void aa(String str, dkq dkqVar, cnv cnvVar, hga hgaVar, final cnv cnvVar2, cnv cnvVar3, cbl cblVar, int i, int i2) {
        int i3;
        dkq dkqVar2;
        cnv cnvVar4;
        int i4;
        cbl cblVar2;
        cnv cnvVar5;
        cei H;
        hbq hbqVar;
        cnv cnvVar6;
        boolean z;
        Object P;
        Object obj;
        Object P2;
        Object P3;
        hga hgaVar2;
        cnv cnvVar7;
        boolean z2;
        boolean z3;
        int i5;
        boolean z4;
        float f;
        cnv cnvVar8;
        Object obj2;
        cns cnsVar;
        cck cckVar;
        long j;
        cnv cnvVar9;
        final dmf dmfVar;
        dmc dmcVar;
        final float f2;
        cbl b2 = cblVar.b(-2062399894);
        if ((i & 6) == 0) {
            i3 = (true != b2.A(str) ? 2 : 4) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            dkqVar2 = dkqVar;
            i3 |= true != b2.A(dkqVar2) ? 16 : 32;
        } else {
            dkqVar2 = dkqVar;
        }
        int i6 = i2 & 4;
        if (i6 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            cnvVar4 = cnvVar;
            i3 |= true != b2.A(cnvVar4) ? 128 : 256;
            if ((i & 3072) == 0) {
                i3 |= true != b2.A(hgaVar) ? 1024 : 2048;
            }
            if ((i & 24576) == 0) {
                i3 |= true != b2.A(cnvVar2) ? 8192 : 16384;
            }
            if ((196608 & i) == 0) {
                i3 |= true != b2.A(cnvVar3) ? 65536 : 131072;
            }
            i4 = i3;
            if (b2.G((74899 & i4) == 74898, i4 & 1)) {
                cblVar2 = b2;
                cblVar2.r();
                cnvVar5 = cnvVar4;
            } else {
                cck cckVar2 = (cck) b2;
                cckVar2.X(-127, null, 0, null);
                if ((i & 1) != 0 && !b2.D()) {
                    b2.r();
                } else if (i6 != 0) {
                    cnvVar6 = cnv.e;
                    b2.k();
                    z = str == null && !plb.z(str);
                    boolean z5 = plb.z(dkqVar2);
                    if (z && z5) {
                        H = b2.H();
                        if (H != null) {
                            hbqVar = new hbq(str, dkqVar2, cnvVar6, hgaVar, cnvVar2, cnvVar3, i, i2, 4);
                            H.c = hbqVar;
                            return;
                        }
                        return;
                    }
                    cnv cnvVar10 = cnvVar6;
                    P = cckVar2.P();
                    obj = cbk.a;
                    if (P == obj) {
                        P = new cpz();
                        cckVar2.Z(P);
                    }
                    cpz cpzVar = (cpz) P;
                    pgt pgtVar = pgt.a;
                    P2 = cckVar2.P();
                    if (P2 == obj) {
                        P2 = new epw(cpzVar, (pio) null, 7);
                        cckVar2.Z(P2);
                    }
                    ccf.f(pgtVar, (pkh) P2, b2);
                    drs drsVar = hgaVar.e;
                    float f3 = drsVar == null ? drsVar.a : z ? 16.0f : 20.0f;
                    cns cnsVar2 = cnv.e;
                    cnv a2 = zj.C(px.o(akt.r(cnsVar2, 0.0f, f3, 0.0f, 0.0f), cpzVar), true, null).a(cnvVar10);
                    P3 = cckVar2.P();
                    if (P3 == obj) {
                        P3 = new hds(17);
                        cckVar2.Z(P3);
                    }
                    cnv b3 = djq.b(a2, false, (pkd) P3);
                    czh a3 = aly.a(alj.c, cng.k, b2, 48);
                    int f4 = a.f(cckVar2.z);
                    cjx ad = cckVar2.ad();
                    cnv l = pr.l(b2, b3);
                    pjs pjsVar = dbp.a;
                    b2.u();
                    if (cckVar2.y) {
                        b2.w();
                    } else {
                        b2.i(pjsVar);
                    }
                    cft.b(b2, a3, dbp.e);
                    cft.b(b2, ad, dbp.d);
                    cft.b(b2, Integer.valueOf(f4), dbp.f);
                    cft.a(b2, dbp.g);
                    cft.b(b2, l, dbp.c);
                    if (z) {
                        hgaVar2 = hgaVar;
                        cnvVar7 = cnvVar10;
                        z2 = z;
                        z3 = z5;
                        i5 = i4;
                        z4 = false;
                        f = 0.0f;
                        cnvVar8 = cnvVar3;
                        obj2 = obj;
                        cnsVar = cnsVar2;
                        cblVar2 = b2;
                        cblVar2.t(-173983826);
                        cckVar2.U(false);
                    } else {
                        b2.t(-174972695);
                        dmf dmfVar2 = pz.h(b2).r;
                        int i7 = hgaVar.a;
                        b2.t(-1044279191);
                        if (i7 <= 1) {
                            cckVar2.U(false);
                            cnvVar9 = cnvVar10;
                            z2 = z;
                            z3 = z5;
                            i5 = i4;
                            f2 = 0.0f;
                            dmfVar = dmfVar2;
                        } else {
                            ftu ftuVar = (ftu) b2.e(dgv.h);
                            dql dqlVar = (dql) b2.e(dgv.l);
                            cbt cbtVar = dgv.f;
                            drp drpVar = (drp) b2.e(cbtVar);
                            dsa dsaVar = (dsa) b2.e(dgv.k);
                            boolean A = b2.A(ftuVar) | b2.A(dqlVar) | b2.A(drpVar) | b2.y(dsaVar.ordinal()) | b2.y(8);
                            Object P4 = cckVar2.P();
                            if (A || P4 == obj) {
                                P4 = new ftu(ftuVar, dqlVar, drpVar, dsaVar);
                                cckVar2.Z(P4);
                            }
                            ftu ftuVar2 = (ftu) P4;
                            drp drpVar2 = (drp) b2.e(cbtVar);
                            boolean A2 = b2.A(dmfVar2) | b2.y(2) | b2.A(drpVar2);
                            Object P5 = cckVar2.P();
                            if (A2 || P5 == obj) {
                                String i8 = plb.i("\n", 1);
                                long d2 = dro.d(0, Integer.MAX_VALUE, 0, Integer.MAX_VALUE);
                                dmb dmbVar = new dmb(new dkq(i8), dmfVar2, phj.a, Integer.MAX_VALUE, true, 1, ftuVar2.e, (dsa) ftuVar2.a, (ftu) ftuVar2.b, (dql) ftuVar2.c, d2);
                                Object obj3 = ftuVar2.d;
                                dku dkuVar = new dku(dmbVar);
                                sr srVar = (sr) ((lv) obj3).a;
                                dmc dmcVar2 = (dmc) srVar.b(dkuVar);
                                cnvVar9 = cnvVar10;
                                if (dmcVar2 == null || dmcVar2.b.a.c()) {
                                    dmcVar2 = null;
                                }
                                if (dmcVar2 != null) {
                                    dlb dlbVar = dmcVar2.b;
                                    z2 = z;
                                    z3 = z5;
                                    dmcVar = dmcVar2.n(dmbVar, dro.e(d2, (cef.M(dlbVar.d) << 32) | (cef.M(dlbVar.e) & 4294967295L)));
                                    i5 = i4;
                                    dmfVar = dmfVar2;
                                } else {
                                    z2 = z;
                                    z3 = z5;
                                    dkq dkqVar3 = dmbVar.a;
                                    dmf dmfVar3 = dmbVar.b;
                                    dsa dsaVar2 = dmbVar.h;
                                    drp drpVar3 = dmbVar.g;
                                    ftu ftuVar3 = dmbVar.k;
                                    dql dqlVar2 = dmbVar.i;
                                    List list = dmbVar.c;
                                    boolean z6 = dmbVar.e;
                                    dld dldVar = new dld(dkqVar3, cef.H(dmfVar3, dsaVar2), list, drpVar3, ftuVar3, z6, dqlVar2);
                                    long j2 = dmbVar.j;
                                    int b4 = ((z6 || ipa.E(dmbVar.f)) && drn.h(j2)) ? drn.b(j2) : Integer.MAX_VALUE;
                                    int i9 = (z6 || !ipa.E(dmbVar.f)) ? dmbVar.d : 1;
                                    int d3 = drn.d(j2);
                                    if (d3 != b4) {
                                        b4 = pkv.s(cef.M(dldVar.a()), d3, b4);
                                    }
                                    i5 = i4;
                                    dmfVar = dmfVar2;
                                    dmc dmcVar3 = new dmc(dmbVar, new dlb(dldVar, dro.l(0, b4, 0, drn.a(j2)), i9, dmbVar.f), dro.e(j2, (((int) Math.ceil(r28.d)) << 32) | (((int) Math.ceil(r28.e)) & 4294967295L)));
                                    srVar.c(new dku(dmbVar), dmcVar3);
                                    dmcVar = dmcVar3;
                                }
                                P5 = new drs(drpVar2.bI((int) (dmcVar.c & 4294967295L)));
                                cckVar2.Z(P5);
                            } else {
                                cnvVar9 = cnvVar10;
                                z2 = z;
                                z3 = z5;
                                i5 = i4;
                                dmfVar = dmfVar2;
                            }
                            f2 = ((drs) P5).a;
                            cckVar2.U(false);
                        }
                        cni cniVar = cng.e;
                        Object P6 = cckVar2.P();
                        if (P6 == obj) {
                            P6 = new hds(18);
                            cckVar2.Z(P6);
                        }
                        cnvVar8 = cnvVar3;
                        cnsVar = cnsVar2;
                        obj2 = obj;
                        cnvVar7 = cnvVar9;
                        f = 0.0f;
                        hgaVar2 = hgaVar;
                        cblVar2 = b2;
                        ely.aY(str, null, (pkd) P6, cniVar, "ScreenHeaderTitleAnimation", null, ely.J(-1327467057, new pkj() { // from class: hfz
                            @Override // defpackage.pkj
                            public final Object a(Object obj4, Object obj5, Object obj6, Object obj7) {
                                String str2 = (String) obj5;
                                cbl cblVar3 = (cbl) obj6;
                                int intValue = ((Integer) obj7).intValue();
                                ((uj) obj4).getClass();
                                str2.getClass();
                                if ((intValue & 48) == 0) {
                                    intValue |= true != cblVar3.A(str2) ? 16 : 32;
                                }
                                if (cblVar3.G((intValue & 145) != 144, intValue & 1)) {
                                    cnv p = aoj.p(aoj.c(cnv.this, f2, Float.NaN), cng.n, 2);
                                    Object f5 = cblVar3.f();
                                    if (f5 == cbk.a) {
                                        f5 = new hds(15);
                                        cblVar3.v(f5);
                                    }
                                    kwq.aL(str2, akt.q(djq.b(p, false, (pkd) f5), 0.0f, 0.0f), pz.e(cblVar3).q, null, 0L, null, 0L, new drc(3), 0L, 2, false, 2, 0, null, dmfVar, cblVar3, (intValue >> 3) & 14, 24960, 109560);
                                } else {
                                    cblVar3.r();
                                }
                                return pgt.a;
                            }
                        }, b2), cblVar2, (i5 & 14) | 1600896, 34);
                        z4 = false;
                        cckVar2.U(false);
                    }
                    if (z3) {
                        cblVar2.t(-173938814);
                        if (z2) {
                            cblVar2.t(-173936768);
                            ely.af(aoj.b(cnsVar, hgaVar2.d), cblVar2);
                            cckVar2.U(z4);
                        } else {
                            cblVar2.t(-173861810);
                            cckVar2.U(z4);
                        }
                        dmf dmfVar4 = hgaVar2.b;
                        if (dmfVar4 == null) {
                            if (z2) {
                                cblVar2.t(-173778544);
                                dmfVar4 = pz.h(cblVar2).h;
                                cckVar2.U(z4);
                            } else {
                                cblVar2.t(-173710716);
                                dmfVar4 = pz.h(cblVar2).u;
                                cckVar2.U(z4);
                            }
                        }
                        dmf dmfVar5 = dmfVar4;
                        Object P7 = cckVar2.P();
                        if (P7 == obj2) {
                            P7 = new hds(19);
                            cckVar2.Z(P7);
                        }
                        cnv q = akt.q(djq.b(cnvVar8, false, (pkd) P7), 8.0f, f);
                        cre creVar = hgaVar2.c;
                        if (creVar == null) {
                            cblVar2.t(1656976285);
                            j = pz.e(cblVar2).q;
                            cckVar2.U(false);
                        } else {
                            cblVar2.t(1656974766);
                            cckVar2.U(false);
                            j = creVar.a;
                        }
                        cbl cblVar3 = cblVar2;
                        kwq.aK(dkqVar, q, j, 0L, 0L, new drc(3), 0L, 0, false, 0, 0, null, null, dmfVar5, cblVar3, (i5 >> 3) & 14, 0, 261112);
                        cblVar2 = cblVar3;
                        cckVar = cckVar2;
                        cckVar.U(false);
                    } else {
                        cckVar = cckVar2;
                        cblVar2.t(-173250738);
                        cckVar.U(z4);
                    }
                    cckVar.U(true);
                    cnvVar5 = cnvVar7;
                }
                cnvVar6 = cnvVar4;
                b2.k();
                if (str == null) {
                }
                boolean z52 = plb.z(dkqVar2);
                if (z) {
                }
                cnv cnvVar102 = cnvVar6;
                P = cckVar2.P();
                obj = cbk.a;
                if (P == obj) {
                }
                cpz cpzVar2 = (cpz) P;
                pgt pgtVar2 = pgt.a;
                P2 = cckVar2.P();
                if (P2 == obj) {
                }
                ccf.f(pgtVar2, (pkh) P2, b2);
                drs drsVar2 = hgaVar.e;
                if (drsVar2 == null) {
                }
                cns cnsVar22 = cnv.e;
                cnv a22 = zj.C(px.o(akt.r(cnsVar22, 0.0f, f3, 0.0f, 0.0f), cpzVar2), true, null).a(cnvVar102);
                P3 = cckVar2.P();
                if (P3 == obj) {
                }
                cnv b32 = djq.b(a22, false, (pkd) P3);
                czh a32 = aly.a(alj.c, cng.k, b2, 48);
                int f42 = a.f(cckVar2.z);
                cjx ad2 = cckVar2.ad();
                cnv l2 = pr.l(b2, b32);
                pjs pjsVar2 = dbp.a;
                b2.u();
                if (cckVar2.y) {
                }
                cft.b(b2, a32, dbp.e);
                cft.b(b2, ad2, dbp.d);
                cft.b(b2, Integer.valueOf(f42), dbp.f);
                cft.a(b2, dbp.g);
                cft.b(b2, l2, dbp.c);
                if (z) {
                }
                if (z3) {
                }
                cckVar.U(true);
                cnvVar5 = cnvVar7;
            }
            H = cblVar2.H();
            if (H == null) {
                hbqVar = new hbq(str, dkqVar, cnvVar5, hgaVar, cnvVar2, cnvVar3, i, i2, 5);
                H.c = hbqVar;
                return;
            }
            return;
        }
        cnvVar4 = cnvVar;
        if ((i & 3072) == 0) {
        }
        if ((i & 24576) == 0) {
        }
        if ((196608 & i) == 0) {
        }
        i4 = i3;
        if (b2.G((74899 & i4) == 74898, i4 & 1)) {
        }
        H = cblVar2.H();
        if (H == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void ab(String str, String str2, cnv cnvVar, hga hgaVar, cnv cnvVar2, cnv cnvVar3, cbl cblVar, int i, int i2) {
        int i3;
        cnv cnvVar4;
        hga hgaVar2;
        int i4;
        cnv cnvVar5;
        int i5;
        cnv cnvVar6;
        cnv cnvVar7;
        hga hgaVar3;
        cnv cnvVar8;
        cnv cnvVar9;
        cei H;
        hga hgaVar4;
        cnv cnvVar10;
        cnv cnvVar11;
        cnv cnvVar12;
        hga hgaVar5;
        int i6 = i & 6;
        cbl b2 = cblVar.b(-826500562);
        if (i6 == 0) {
            i3 = (true != b2.A(str) ? 2 : 4) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= true != b2.A(str2) ? 16 : 32;
        }
        int i7 = i2 & 4;
        if (i7 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            cnvVar4 = cnvVar;
            i3 |= true != b2.A(cnvVar4) ? 128 : 256;
            if ((i & 3072) != 0) {
                int i8 = 1024;
                if ((i2 & 8) == 0) {
                    hgaVar2 = hgaVar;
                    if (b2.A(hgaVar2)) {
                        i8 = 2048;
                    }
                } else {
                    hgaVar2 = hgaVar;
                }
                i3 |= i8;
            } else {
                hgaVar2 = hgaVar;
            }
            i4 = i2 & 16;
            if (i4 == 0) {
                i3 |= 24576;
            } else if ((i & 24576) == 0) {
                cnvVar5 = cnvVar2;
                i3 |= true != b2.A(cnvVar5) ? 8192 : 16384;
                i5 = i2 & 32;
                if (i5 != 0) {
                    i3 |= 196608;
                } else if ((196608 & i) == 0) {
                    cnvVar6 = cnvVar3;
                    i3 |= true != b2.A(cnvVar6) ? 65536 : 131072;
                    if (b2.G((74899 & i3) != 74898, i3 & 1)) {
                        b2.r();
                        cnvVar7 = cnvVar4;
                        hgaVar3 = hgaVar2;
                        cnvVar8 = cnvVar5;
                        cnvVar9 = cnvVar6;
                    } else {
                        int i9 = i2 & 8;
                        ((cck) b2).X(-127, null, 0, null);
                        if ((i & 1) == 0 || b2.D()) {
                            cnv cnvVar13 = i7 != 0 ? cnv.e : cnvVar4;
                            if (i9 != 0) {
                                i3 &= -7169;
                                hgaVar4 = new hga(0, null, null, 0.0f, null, 31);
                            } else {
                                hgaVar4 = hgaVar2;
                            }
                            if (i4 != 0) {
                                cnvVar5 = cnv.e;
                            }
                            if (i5 != 0) {
                                cnvVar10 = cnvVar13;
                                cnvVar12 = cnv.e;
                                cnvVar11 = cnvVar5;
                            } else {
                                cnvVar10 = cnvVar13;
                                cnvVar11 = cnvVar5;
                                cnvVar12 = cnvVar6;
                            }
                            hgaVar5 = hgaVar4;
                        } else {
                            b2.r();
                            if (i9 != 0) {
                                i3 &= -7169;
                            }
                            cnvVar10 = cnvVar4;
                            cnvVar11 = cnvVar5;
                            cnvVar12 = cnvVar6;
                            hgaVar5 = hgaVar2;
                        }
                        b2.k();
                        aa(str, new dkq(str2 == null ? "" : str2), cnvVar10, hgaVar5, cnvVar11, cnvVar12, b2, i3 & 524174, 0);
                        cnvVar7 = cnvVar10;
                        hgaVar3 = hgaVar5;
                        cnvVar8 = cnvVar11;
                        cnvVar9 = cnvVar12;
                    }
                    H = b2.H();
                    if (H == null) {
                        H.c = new hbq(str, str2, cnvVar7, hgaVar3, cnvVar8, cnvVar9, i, i2, 3);
                        return;
                    }
                    return;
                }
                cnvVar6 = cnvVar3;
                if (b2.G((74899 & i3) != 74898, i3 & 1)) {
                }
                H = b2.H();
                if (H == null) {
                }
            }
            cnvVar5 = cnvVar2;
            i5 = i2 & 32;
            if (i5 != 0) {
            }
            cnvVar6 = cnvVar3;
            if (b2.G((74899 & i3) != 74898, i3 & 1)) {
            }
            H = b2.H();
            if (H == null) {
            }
        }
        cnvVar4 = cnvVar;
        if ((i & 3072) != 0) {
        }
        i4 = i2 & 16;
        if (i4 == 0) {
        }
        cnvVar5 = cnvVar2;
        i5 = i2 & 32;
        if (i5 != 0) {
        }
        cnvVar6 = cnvVar3;
        if (b2.G((74899 & i3) != 74898, i3 & 1)) {
        }
        H = b2.H();
        if (H == null) {
        }
    }

    public static cnv ac(cnv cnvVar, String str, String str2, cbl cblVar) {
        cnvVar.getClass();
        boolean z = (str == null || plb.z(str)) ? false : true;
        boolean z2 = (str2 == null || plb.z(str2)) ? false : true;
        if (!z) {
            cblVar.t(-1752875779);
            cblVar.n();
            str = str2;
        } else if (z2) {
            cblVar.t(-1752879670);
            str = dgg.e(R.string.llm_widgets_top_app_bar_content_description, new Object[]{str, str2}, cblVar);
            cblVar.n();
        } else {
            cblVar.t(-1752876422);
            cblVar.n();
        }
        if (str == null) {
            cblVar.t(1495717008);
            Object f = cblVar.f();
            if (f == cbk.a) {
                f = new hds(16);
                cblVar.v(f);
            }
            cnv b2 = djq.b(cnvVar, false, (pkd) f);
            cblVar.n();
            return b2;
        }
        cblVar.t(1495491886);
        boolean A = cblVar.A(str);
        Object f2 = cblVar.f();
        if (A || f2 == cbk.a) {
            f2 = new heo(str, 7);
            cblVar.v(f2);
        }
        cnv a2 = djq.a(cnvVar, (pkd) f2);
        cblVar.n();
        return a2;
    }

    public static void ad(float f, List list, List list2, cnv cnvVar, pkh pkhVar, cbl cblVar, int i) {
        int i2;
        cnvVar.getClass();
        pkhVar.getClass();
        int i3 = i & 6;
        cbl b2 = cblVar.b(-1607492801);
        if (i3 == 0) {
            i2 = (true != b2.x(f) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != ((i & 64) == 0 ? b2.A(list) : b2.C(list)) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != ((i & 512) == 0 ? b2.A(list2) : b2.C(list2)) ? 128 : 256;
        }
        if ((i & 3072) == 0) {
            i2 |= true != b2.A(cnvVar) ? 1024 : 2048;
        }
        if ((i & 24576) == 0) {
            i2 |= true != b2.C(pkhVar) ? 8192 : 16384;
        }
        if (b2.G((i2 & 9363) != 9362, i2 & 1)) {
            boolean z = ((i2 & 14) == 4) | ((i2 & 112) == 32 || ((i2 & 64) != 0 && b2.C(list))) | ((i2 & 896) == 256 || ((i2 & 512) != 0 && b2.C(list2)));
            cck cckVar = (cck) b2;
            Object P = cckVar.P();
            if (z || P == cbk.a) {
                P = new hfx(f, list, list2, 0);
                cckVar.Z(P);
            }
            czh czhVar = (czh) P;
            int f2 = a.f(cckVar.z);
            cjx ad = cckVar.ad();
            cnv l = pr.l(b2, cnvVar);
            int i4 = ((((i2 >> 12) & 14) | ((i2 >> 6) & 112)) << 6) & 896;
            pjs pjsVar = dbp.a;
            b2.u();
            if (cckVar.y) {
                b2.i(pjsVar);
            } else {
                b2.w();
            }
            cft.b(b2, czhVar, dbp.e);
            cft.b(b2, ad, dbp.d);
            cft.b(b2, Integer.valueOf(f2), dbp.f);
            cft.a(b2, dbp.g);
            cft.b(b2, l, dbp.c);
            pkhVar.a(b2, Integer.valueOf(i4 >> 6));
            cckVar.U(true);
        } else {
            b2.r();
        }
        cei H = b2.H();
        if (H != null) {
            H.c = new hcn(f, list, list2, cnvVar, pkhVar, i, 2);
        }
    }

    public static void ae(View view, View.OnTouchListener onTouchListener) {
        view.setClickable(false);
        view.setLongClickable(false);
        view.setOnTouchListener(onTouchListener);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            viewGroup.setDescendantFocusability(393216);
            viewGroup.setOnHierarchyChangeListener(new hfu(onTouchListener, 0));
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                childAt.getClass();
                ae(childAt, onTouchListener);
            }
        }
    }

    public static void af(View view, boolean z, pjs pjsVar) {
        view.setImportantForAccessibility(4);
        ae(view, new hfw(ViewConfiguration.get(view.getContext()).getScaledTouchSlop(), z, pjsVar));
    }

    public static void ag(cnv cnvVar, cbl cblVar, int i) {
        int i2;
        cbl cblVar2;
        int i3 = i & 6;
        cbl b2 = cblVar.b(-739365922);
        if (i3 == 0) {
            i2 = (true != b2.A(cnvVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if (b2.G((i2 & 3) != 2, i2 & 1)) {
            cnv q = akt.q(zj.o(aoj.c(aoj.j(cnvVar, Float.NaN, 100.0f), 24.0f, Float.NaN), 1.0f, new csc(pz.e(b2).B), awe.a), 8.0f, 4.0f);
            czh b3 = alq.b(cng.e, false);
            cck cckVar = (cck) b2;
            int f = a.f(cckVar.z);
            cjx ad = cckVar.ad();
            cnv l = pr.l(b2, q);
            pjs pjsVar = dbp.a;
            b2.u();
            if (cckVar.y) {
                b2.i(pjsVar);
            } else {
                b2.w();
            }
            cft.b(b2, b3, dbp.e);
            cft.b(b2, ad, dbp.d);
            cft.b(b2, Integer.valueOf(f), dbp.f);
            cft.a(b2, dbp.g);
            cft.b(b2, l, dbp.c);
            cblVar2 = b2;
            bnt.c(dgg.d(R.string.in_preview_chip_text, b2), null, pz.e(b2).q, null, 0L, null, 0L, null, 0L, 2, false, 1, 0, null, pz.h(b2).n, cblVar2, 0, 24960, 110586);
            cckVar.U(true);
        } else {
            cblVar2 = b2;
            cblVar2.r();
        }
        cei H = cblVar2.H();
        if (H != null) {
            H.c = new bky(cnvVar, i, 13);
        }
    }

    public static void ah(View view, pkd pkdVar) {
        hft hftVar = new hft(view, pkdVar);
        view.getViewTreeObserver().addOnDrawListener(hftVar);
        view.addOnAttachStateChangeListener(hftVar);
    }

    public static hfq ai(boolean z, boolean z2) {
        return z ? z2 ? hfq.a : hfq.c : z2 ? hfq.b : hfq.d;
    }

    public static void aj(boolean z, boolean z2, ble bleVar, cbl cblVar, final int i) {
        int i2;
        final boolean z3;
        final boolean z4;
        final ble bleVar2;
        int i3 = i & 6;
        cbl b2 = cblVar.b(-2104840468);
        if (i3 == 0) {
            i2 = (true != b2.B(z) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != b2.B(z2) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != b2.A(bleVar) ? 128 : 256;
        }
        if (b2.G((i2 & 147) != 146, i2 & 1)) {
            cns cnsVar = cnv.e;
            cnv e2 = aoj.e(cnsVar, 36.0f);
            czh b3 = alq.b(cng.e, false);
            cck cckVar = (cck) b2;
            int f = a.f(cckVar.z);
            cjx ad = cckVar.ad();
            cnv l = pr.l(b2, e2);
            pjs pjsVar = dbp.a;
            b2.u();
            if (cckVar.y) {
                b2.i(pjsVar);
            } else {
                b2.w();
            }
            cft.b(b2, b3, dbp.e);
            cft.b(b2, ad, dbp.d);
            cft.b(b2, Integer.valueOf(f), dbp.f);
            cft.a(b2, dbp.g);
            cft.b(b2, l, dbp.c);
            cnv e3 = dge.e(cnsVar, "personalization_radio_button");
            int i4 = i2 & 14;
            int i5 = i2 << 6;
            int i6 = i4 | 432 | (i5 & 7168) | (i5 & 57344);
            z3 = z;
            z4 = z2;
            bleVar2 = bleVar;
            qd.f(z3, e3, z4, bleVar2, b2, i6);
            cckVar.U(true);
        } else {
            z3 = z;
            z4 = z2;
            bleVar2 = bleVar;
            b2.r();
        }
        cei H = b2.H();
        if (H != null) {
            H.c = new pkh() { // from class: hfp
                @Override // defpackage.pkh
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int i7 = i | 1;
                    int i8 = 306783378 & i7;
                    boolean z5 = z4;
                    int i9 = 613566756 & i7;
                    ble bleVar3 = bleVar2;
                    hob.aj(z3, z5, bleVar3, (cbl) obj, (i7 & (-920350135)) | i8 | (i9 >> 1) | ((i8 << 1) & i9));
                    return pgt.a;
                }
            };
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0128  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void ak(final Boolean bool, final pkd pkdVar, final boolean z, cnv cnvVar, int i, boolean z2, dmf dmfVar, ble bleVar, hfk hfkVar, hfk hfkVar2, cbl cblVar, final int i2, final int i3) {
        int i4;
        cnv cnvVar2;
        int i5;
        int i6;
        dmf dmfVar2;
        int i7;
        hfk hfkVar3;
        hfk hfkVar4;
        cbl cblVar2;
        final int i8;
        final boolean z3;
        final hfk hfkVar5;
        final cnv cnvVar3;
        final dmf dmfVar3;
        final ble bleVar2;
        final hfk hfkVar6;
        cei H;
        dmf dmfVar4;
        int i9;
        ble bleVar3;
        cnv cnvVar4;
        boolean z4;
        cck cckVar;
        hfk hfkVar7;
        dmf dmfVar5;
        int i10;
        int i11;
        boolean z5;
        ble bleVar4;
        pkdVar.getClass();
        int i12 = i2 & 6;
        cbl b2 = cblVar.b(781915130);
        if (i12 == 0) {
            i4 = (true != b2.A(bool) ? 2 : 4) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= true != b2.C(pkdVar) ? 16 : 32;
        }
        if ((i2 & 384) == 0) {
            i4 |= true != b2.B(z) ? 128 : 256;
        }
        int i13 = i3 & 8;
        if (i13 != 0) {
            i4 |= 3072;
        } else if ((i2 & 3072) == 0) {
            cnvVar2 = cnvVar;
            i4 |= true != b2.A(cnvVar2) ? 1024 : 2048;
            i5 = i3 & 16;
            if (i5 == 0) {
                i4 |= 24576;
            } else if ((i2 & 24576) == 0) {
                i4 |= true != b2.y(i + (-1)) ? 8192 : 16384;
            }
            i6 = i3 & 32;
            boolean z6 = i6 != 0;
            if (i6 == 0) {
                i4 |= 196608;
            } else if ((i2 & 196608) == 0) {
                i4 |= true != b2.B(z2) ? 65536 : 131072;
            }
            if ((1572864 & i2) != 0) {
                int i14 = 524288;
                if ((i3 & 64) == 0) {
                    dmfVar2 = dmfVar;
                    if (b2.A(dmfVar2)) {
                        i14 = 1048576;
                    }
                } else {
                    dmfVar2 = dmfVar;
                }
                i4 |= i14;
            } else {
                dmfVar2 = dmfVar;
            }
            if ((i2 & 12582912) != 0) {
                i7 = 1;
                int i15 = 4194304;
                if ((i3 & 128) == 0 && b2.A(bleVar)) {
                    i15 = 8388608;
                }
                i4 |= i15;
            } else {
                i7 = 1;
            }
            if ((i2 & 100663296) != 0) {
                int i16 = 33554432;
                if ((i3 & 256) == 0) {
                    hfkVar3 = hfkVar;
                    if (b2.A(hfkVar3)) {
                        i16 = 67108864;
                    }
                } else {
                    hfkVar3 = hfkVar;
                }
                i4 |= i16;
            } else {
                hfkVar3 = hfkVar;
            }
            if ((i2 & 805306368) != 0) {
                int i17 = 268435456;
                if ((i3 & 512) == 0) {
                    hfkVar4 = hfkVar2;
                    if (b2.A(hfkVar4)) {
                        i17 = 536870912;
                    }
                } else {
                    hfkVar4 = hfkVar2;
                }
                i4 |= i17;
            } else {
                hfkVar4 = hfkVar2;
            }
            if (b2.G((i4 & 306783379) == 306783378 ? i7 : false, i4 & 1)) {
                cblVar2 = b2;
                cblVar2.r();
                i8 = i;
                z3 = z2;
                hfkVar5 = hfkVar3;
                cnvVar3 = cnvVar2;
                dmfVar3 = dmfVar2;
                bleVar2 = bleVar;
                hfkVar6 = hfkVar2;
            } else {
                int i18 = i3 & 512;
                int i19 = i3 & 256;
                int i20 = i3 & 128;
                int i21 = i3 & 64;
                cck cckVar2 = (cck) b2;
                int i22 = i4;
                cckVar2.X(-127, null, 0, null);
                if ((i2 & 1) == 0 || b2.D()) {
                    cnv cnvVar5 = i13 != 0 ? cnv.e : cnvVar2;
                    int i23 = i5 != 0 ? i7 : i;
                    boolean z7 = (!z6) | z2;
                    if (i21 != 0) {
                        i9 = i22 & (-3670017);
                        dmfVar4 = pz.h(b2).h;
                    } else {
                        dmfVar4 = dmfVar2;
                        i9 = i22;
                    }
                    if (i20 != 0) {
                        i9 &= -29360129;
                        bleVar3 = qc.c(pz.e(b2));
                    } else {
                        bleVar3 = bleVar;
                    }
                    int i24 = i9;
                    if (i19 != 0) {
                        cnvVar4 = cnvVar5;
                        cckVar = cckVar2;
                        z4 = false;
                        hfkVar7 = new hfk(dgg.d(R.string.personalization_radio_personalized_subtitle, b2), null, null, 0, false, z, null, null, 445);
                        i24 &= -234881025;
                    } else {
                        cnvVar4 = cnvVar5;
                        z4 = false;
                        cckVar = cckVar2;
                        hfkVar7 = hfkVar3;
                    }
                    if (i18 != 0) {
                        cnvVar2 = cnvVar4;
                        dmfVar5 = dmfVar4;
                        i10 = i24 & (-1879048193);
                        z5 = z7;
                        hfkVar4 = new hfk(dgg.d(R.string.personalization_radio_generic_subtitle, b2), null, null, 0, false, false, null, null, 509);
                        bleVar4 = bleVar3;
                        i11 = i23;
                    } else {
                        cnvVar2 = cnvVar4;
                        hfkVar4 = hfkVar2;
                        dmfVar5 = dmfVar4;
                        i10 = i24;
                        i11 = i23;
                        z5 = z7;
                        bleVar4 = bleVar3;
                    }
                } else {
                    b2.r();
                    if (i21 != 0) {
                        i22 &= -3670017;
                    }
                    if (i20 != 0) {
                        i22 &= -29360129;
                    }
                    if (i19 != 0) {
                        i22 &= -234881025;
                    }
                    if (i18 != 0) {
                        i22 &= -1879048193;
                    }
                    i11 = i;
                    z5 = z2;
                    z4 = false;
                    cckVar = cckVar2;
                    hfkVar7 = hfkVar3;
                    dmfVar5 = dmfVar2;
                    i10 = i22;
                    bleVar4 = bleVar;
                }
                b2.k();
                cnv W = zj.W(cnvVar2);
                czh a2 = aly.a(alj.f(2.0f), cng.j, b2, 6);
                int f = a.f(cckVar.z);
                cjx ad = cckVar.ad();
                cnv l = pr.l(b2, W);
                pjs pjsVar = dbp.a;
                b2.u();
                if (cckVar.y) {
                    b2.i(pjsVar);
                } else {
                    b2.w();
                }
                cft.b(b2, a2, dbp.e);
                cft.b(b2, ad, dbp.d);
                cft.b(b2, Integer.valueOf(f), dbp.f);
                cft.a(b2, dbp.g);
                cft.b(b2, l, dbp.c);
                b2.t(147217009);
                String d2 = dgg.d(R.string.personalization_radio_personalized_title, b2);
                cckVar.U(z4);
                String str = hfkVar7.a;
                String str2 = hfkVar7.b;
                dmf dmfVar6 = hfkVar7.c;
                int i25 = hfkVar7.d;
                boolean d3 = plb.d(bool, Boolean.TRUE);
                boolean z8 = (z && hfkVar7.f) ? true : z4;
                boolean z9 = hfkVar7.e;
                String str3 = hfkVar7.g;
                int i26 = i10;
                pjs pjsVar2 = hfkVar7.h;
                hfk hfkVar8 = hfkVar7;
                int i27 = i26 & 112;
                Object P = cckVar.P();
                if (i27 == 32 || P == cbk.a) {
                    P = new hdw(pkdVar, 6);
                    cckVar.Z(P);
                }
                int i28 = i26 << 3;
                int i29 = (i28 & 29360128) | 196608 | (i28 & 234881024);
                int i30 = (i26 >> 3) & 64512;
                cblVar2 = b2;
                ao(d2, str, d3, z8, (pjs) P, true, null, dmfVar5, bleVar4, str2, dmfVar6, i25, z9, i11, z5, str3, pjsVar2, cblVar2, i29, i30);
                cblVar2.t(147246220);
                String d4 = dgg.d(R.string.personalization_radio_generic_title, cblVar2);
                cckVar.U(false);
                String str4 = hfkVar4.a;
                String str5 = hfkVar4.b;
                dmf dmfVar7 = hfkVar4.c;
                int i31 = hfkVar4.d;
                boolean d5 = plb.d(bool, Boolean.FALSE);
                boolean z10 = hfkVar4.f;
                boolean z11 = hfkVar4.e;
                String str6 = hfkVar4.g;
                pjs pjsVar3 = hfkVar4.h;
                Object P2 = cckVar.P();
                if (i27 == 32 || P2 == cbk.a) {
                    P2 = new hdw(pkdVar, 7);
                    cckVar.Z(P2);
                }
                ao(d4, str4, d5, z10, (pjs) P2, false, null, dmfVar5, bleVar4, str5, dmfVar7, i31, z11, i11, z5, str6, pjsVar3, cblVar2, i29, i30);
                cckVar.U(true);
                cnvVar3 = cnvVar2;
                hfkVar6 = hfkVar4;
                dmfVar3 = dmfVar5;
                bleVar2 = bleVar4;
                i8 = i11;
                z3 = z5;
                hfkVar5 = hfkVar8;
            }
            H = cblVar2.H();
            if (H == null) {
                H.c = new pkh() { // from class: hfl
                    @Override // defpackage.pkh
                    public final Object a(Object obj, Object obj2) {
                        ((Integer) obj2).intValue();
                        Boolean bool2 = bool;
                        pkd pkdVar2 = pkdVar;
                        boolean z12 = z;
                        cnv cnvVar6 = cnvVar3;
                        int i32 = i8;
                        boolean z13 = z3;
                        int i33 = i2;
                        int i34 = i33 | 1;
                        int i35 = 306783378 & i34;
                        hfk hfkVar9 = hfkVar5;
                        int i36 = 613566756 & i34;
                        hfk hfkVar10 = hfkVar6;
                        hob.ak(bool2, pkdVar2, z12, cnvVar6, i32, z13, dmfVar3, bleVar2, hfkVar9, hfkVar10, (cbl) obj, (i34 & (-920350135)) | i35 | (i36 >> 1) | ((i35 << 1) & i36), i3);
                        return pgt.a;
                    }
                };
                return;
            }
            return;
        }
        cnvVar2 = cnvVar;
        i5 = i3 & 16;
        if (i5 == 0) {
        }
        i6 = i3 & 32;
        if (i6 != 0) {
        }
        if (i6 == 0) {
        }
        if ((1572864 & i2) != 0) {
        }
        if ((i2 & 12582912) != 0) {
        }
        if ((i2 & 100663296) != 0) {
        }
        if ((i2 & 805306368) != 0) {
        }
        if (b2.G((i4 & 306783379) == 306783378 ? i7 : false, i4 & 1)) {
        }
        H = cblVar2.H();
        if (H == null) {
        }
    }

    public static void al(String str, pjs pjsVar, cnv cnvVar, cbl cblVar, int i) {
        int i2;
        cnv cnvVar2;
        int i3 = i & 6;
        cbl b2 = cblVar.b(-218111225);
        if (i3 == 0) {
            i2 = i | (true != b2.A(str) ? 2 : 4);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != b2.C(pjsVar) ? 16 : 32;
        }
        int i4 = i2 | 384;
        int i5 = 0;
        if (b2.G((i4 & 19) != 18, i4 & 1)) {
            cns cnsVar = cnv.e;
            cnv c2 = aoj.c(aoj.n(cnsVar), 40.0f, Float.NaN);
            awa awaVar = awe.a;
            acd n = zj.n(1.0f, pz.e(b2).B);
            anz anzVar = new anz(12.0f, 8.0f, 12.0f, 8.0f);
            anv anvVar = bgy.a;
            pr.d(pjsVar, c2, false, awaVar, bgy.f(pz.e(b2).s, b2), n, anzVar, ely.J(217392469, new hfm(str, i5), b2), b2, ((i4 >> 3) & 14) | 817889280, 292);
            cnvVar2 = cnsVar;
        } else {
            b2.r();
            cnvVar2 = cnvVar;
        }
        cei H = b2.H();
        if (H != null) {
            H.c = new gwf(str, pjsVar, cnvVar2, i, 12);
        }
    }

    public static void am(final String str, final String str2, final dmf dmfVar, ble bleVar, boolean z, boolean z2, final boolean z3, final int i, final float f, cnv cnvVar, cbl cblVar, final int i2) {
        int i3;
        final boolean z4;
        final boolean z5;
        cbl cblVar2;
        ble bleVar2;
        final cnv cnvVar2;
        cns cnsVar;
        cck cckVar;
        cns cnsVar2;
        int i4 = i2 & 6;
        cbl b2 = cblVar.b(1871375378);
        if (i4 == 0) {
            i3 = (true != b2.A(str) ? 2 : 4) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= true != b2.A(str2) ? 16 : 32;
        }
        if ((i2 & 384) == 0) {
            i3 |= true != b2.A(dmfVar) ? 128 : 256;
        }
        if ((i2 & 3072) == 0) {
            i3 |= true != b2.A(bleVar) ? 1024 : 2048;
        }
        if ((i2 & 24576) == 0) {
            i3 |= true != b2.B(z) ? 8192 : 16384;
        }
        if ((196608 & i2) == 0) {
            i3 |= true != b2.B(z2) ? 65536 : 131072;
        }
        if ((1572864 & i2) == 0) {
            i3 |= true != b2.B(z3) ? 524288 : 1048576;
        }
        if ((12582912 & i2) == 0) {
            i3 |= true != b2.y(i + (-1)) ? 4194304 : 8388608;
        }
        if ((100663296 & i2) == 0) {
            i3 |= true != b2.x(f) ? 33554432 : 67108864;
        }
        int i5 = i3 | 805306368;
        if (b2.G((i5 & 38347923) != 38347922, i5 & 1)) {
            cns cnsVar3 = cnv.e;
            cnv n = aoj.n(cnsVar3);
            czh a2 = aoe.a(alj.a, cng.n, b2, 48);
            cck cckVar2 = (cck) b2;
            int f2 = a.f(cckVar2.z);
            cjx ad = cckVar2.ad();
            cnv l = pr.l(b2, n);
            pjs pjsVar = dbp.a;
            b2.u();
            if (cckVar2.y) {
                b2.i(pjsVar);
            } else {
                b2.w();
            }
            pkh pkhVar = dbp.e;
            cft.b(b2, a2, pkhVar);
            pkh pkhVar2 = dbp.d;
            cft.b(b2, ad, pkhVar2);
            Integer valueOf = Integer.valueOf(f2);
            pkh pkhVar3 = dbp.f;
            cft.b(b2, valueOf, pkhVar3);
            pkd pkdVar = dbp.g;
            cft.a(b2, pkdVar);
            pkh pkhVar4 = dbp.c;
            cft.b(b2, l, pkhVar4);
            aoh aohVar = aoh.a;
            if (z3 && i == 1) {
                b2.t(993174668);
                aj(z, z2, bleVar, b2, ((i5 >> 12) & 126) | ((i5 >> 3) & 896));
                ely.af(aoj.i(cnsVar3, 16.0f), b2);
                cckVar2.U(false);
            } else {
                b2.t(993336116);
                cckVar2.U(false);
            }
            cnv m = pu.m(aohVar.a(cnsVar3, 1.0f, true), f);
            czh a3 = aly.a(alj.c, cng.j, b2, 0);
            int f3 = a.f(cckVar2.z);
            cjx ad2 = cckVar2.ad();
            cnv l2 = pr.l(b2, m);
            b2.u();
            if (cckVar2.y) {
                b2.i(pjsVar);
            } else {
                b2.w();
            }
            cft.b(b2, a3, pkhVar);
            cft.b(b2, ad2, pkhVar2);
            cft.b(b2, Integer.valueOf(f3), pkhVar3);
            cft.a(b2, pkdVar);
            cft.b(b2, l2, pkhVar4);
            boolean z6 = false;
            bnt.c(str, null, pz.e(b2).q, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, dmfVar, b2, i5 & 14, (i5 << 15) & 29360128, 131066);
            cblVar2 = b2;
            if (str2 == null || str2.length() == 0) {
                cnsVar = cnsVar3;
                cckVar = cckVar2;
                cblVar2.t(1111711434);
                cckVar.U(false);
            } else {
                cblVar2.t(1111550699);
                cnsVar = cnsVar3;
                bnt.c(str2, null, pz.e(cblVar2).s, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, pz.h(cblVar2).k, cblVar2, (i5 >> 3) & 14, 0, 131066);
                cblVar2 = cblVar2;
                cckVar = cckVar2;
                z6 = false;
                cckVar.U(false);
            }
            cckVar.U(true);
            if (z3 && i == 2) {
                cblVar2.t(993790700);
                cnsVar2 = cnsVar;
                ely.af(aoj.i(cnsVar2, 16.0f), cblVar2);
                bleVar2 = bleVar;
                z4 = z;
                z5 = z2;
                aj(z4, z5, bleVar2, cblVar2, ((i5 >> 12) & 126) | ((i5 >> 3) & 896));
                cckVar.U(z6);
            } else {
                bleVar2 = bleVar;
                z4 = z;
                z5 = z2;
                cnsVar2 = cnsVar;
                cblVar2.t(993952148);
                cckVar.U(z6);
            }
            cckVar.U(true);
            cnvVar2 = cnsVar2;
        } else {
            z4 = z;
            z5 = z2;
            cblVar2 = b2;
            bleVar2 = bleVar;
            cblVar2.r();
            cnvVar2 = cnvVar;
        }
        cei H = cblVar2.H();
        if (H != null) {
            final ble bleVar3 = bleVar2;
            H.c = new pkh() { // from class: hfn
                @Override // defpackage.pkh
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    String str3 = str;
                    String str4 = str2;
                    dmf dmfVar2 = dmfVar;
                    ble bleVar4 = bleVar3;
                    boolean z7 = z4;
                    boolean z8 = z5;
                    int i6 = i2;
                    int i7 = i6 | 1;
                    int i8 = 306783378 & i7;
                    float f4 = f;
                    int i9 = 613566756 & i7;
                    cnv cnvVar3 = cnvVar2;
                    hob.am(str3, str4, dmfVar2, bleVar4, z7, z8, z3, i, f4, cnvVar3, (cbl) obj, (i7 & (-920350135)) | i8 | (i9 >> 1) | ((i8 << 1) & i9));
                    return pgt.a;
                }
            };
        }
    }

    public static void an(String str, int i, cnv cnvVar, dmf dmfVar, cbl cblVar, int i2) {
        String str2;
        int i3;
        cnv cnvVar2;
        dmf dmfVar2;
        int i4 = i2 & 6;
        cbl b2 = cblVar.b(1450157710);
        if (i4 == 0) {
            str2 = str;
            i3 = (true != b2.A(str2) ? 2 : 4) | i2;
        } else {
            str2 = str;
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= true != b2.y(i) ? 16 : 32;
        }
        int i5 = i3 | 384;
        if ((i2 & 3072) == 0) {
            i5 |= true != b2.A(dmfVar) ? 1024 : 2048;
        }
        if (b2.G((i5 & 1043) != 1042, i5 & 1)) {
            cns cnsVar = cnv.e;
            cnv n = aoj.n(cnsVar);
            czh a2 = aoe.a(alj.a, cng.n, b2, 48);
            cck cckVar = (cck) b2;
            int f = a.f(cckVar.z);
            cjx ad = cckVar.ad();
            cnv l = pr.l(b2, n);
            pjs pjsVar = dbp.a;
            b2.u();
            if (cckVar.y) {
                b2.i(pjsVar);
            } else {
                b2.w();
            }
            cft.b(b2, a2, dbp.e);
            cft.b(b2, ad, dbp.d);
            cft.b(b2, Integer.valueOf(f), dbp.f);
            cft.a(b2, dbp.g);
            cft.b(b2, l, dbp.c);
            bip.a(dgg.f(i, b2, (i5 >> 3) & 14), null, aoj.e(cnsVar, 20.0f), pz.e(b2).s, b2, 440, 0);
            ely.af(aoj.i(cnsVar, 8.0f), b2);
            if (dmfVar == null) {
                b2.t(-2096803780);
                dmf dmfVar3 = pz.h(b2).o;
                cckVar.U(false);
                dmfVar2 = dmfVar3;
            } else {
                b2.t(-2096804958);
                cckVar.U(false);
                dmfVar2 = dmfVar;
            }
            int i6 = i5 & 14;
            cnvVar2 = cnsVar;
            bnt.c(str2, null, pz.e(b2).s, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, dmfVar2, b2, i6, 0, 131066);
            b2 = b2;
            cckVar.U(true);
        } else {
            b2.r();
            cnvVar2 = cnvVar;
        }
        cei H = b2.H();
        if (H != null) {
            H.c = new hbk(str, i, cnvVar2, dmfVar, i2, 2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void ao(final String str, final String str2, final boolean z, final boolean z2, final pjs pjsVar, final boolean z3, cnv cnvVar, final dmf dmfVar, final ble bleVar, final String str3, final dmf dmfVar2, final int i, final boolean z4, final int i2, final boolean z5, final String str4, pjs pjsVar2, cbl cblVar, final int i3, final int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        pjs pjsVar3;
        cbl cblVar2;
        final cnv cnvVar2;
        cnv cnvVar3;
        cnv a2;
        cck cckVar;
        cnv b2;
        boolean z6;
        int i9 = i3 & 6;
        cbl b3 = cblVar.b(-1411828426);
        if (i9 == 0) {
            i5 = (true != b3.A(str) ? 2 : 4) | i3;
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= true != b3.A(str2) ? 16 : 32;
        }
        if ((i3 & 384) == 0) {
            i5 |= true != b3.B(z) ? 128 : 256;
        }
        if ((i3 & 3072) == 0) {
            i5 |= true != b3.B(z2) ? 1024 : 2048;
        }
        if ((i3 & 24576) == 0) {
            i6 = 2;
            i5 |= true != b3.C(pjsVar) ? 8192 : 16384;
        } else {
            i6 = 2;
        }
        if ((i3 & 196608) == 0) {
            i7 = 196608;
            i5 |= true != b3.B(z3) ? 65536 : 131072;
        } else {
            i7 = 196608;
        }
        int i10 = i5 | 1572864;
        if ((12582912 & i3) == 0) {
            i10 |= true != b3.A(dmfVar) ? 4194304 : 8388608;
        }
        if ((100663296 & i3) == 0) {
            i10 |= true != b3.A(bleVar) ? 33554432 : 67108864;
        }
        if ((805306368 & i3) == 0) {
            i10 |= true != b3.A(str3) ? 268435456 : 536870912;
        }
        int i11 = i10;
        if ((i4 & 6) == 0) {
            i8 = (true != b3.A(dmfVar2) ? i6 : 4) | i4;
        } else {
            i8 = i4;
        }
        if ((i4 & 48) == 0) {
            i8 |= true == b3.y(i) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i8 |= true == b3.B(z4) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i8 |= true == b3.y(i2 + (-1)) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i8 |= true == b3.B(z5) ? 16384 : 8192;
        }
        if ((i4 & i7) == 0) {
            i8 |= true != b3.A(str4) ? 65536 : 131072;
        }
        if ((i4 & 1572864) == 0) {
            i8 |= true != b3.C(pjsVar2) ? 524288 : 1048576;
        }
        int i12 = i8;
        if (b3.G(((i11 & 306259091) == 306259090 && (i12 & 599187) == 599186) ? false : true, i11 & 1)) {
            cck cckVar2 = (cck) b3;
            cckVar2.X(-127, null, 0, null);
            if ((i3 & 1) == 0 || b3.D()) {
                cnvVar3 = cnv.e;
            } else {
                b3.r();
                cnvVar3 = cnvVar;
            }
            b3.k();
            awa aF = aF(i6 >>> (z3 ? 1 : 0));
            Object[] objArr = z2 && z4;
            float f = 1.0f;
            if (z5 && !z2 && !z) {
                f = 0.38f;
            }
            float f2 = f;
            a2 = crm.d(aoj.n(cnvVar3), 0.0f, 0.0f, 0.0f, 0.0f, aF, true, 1042431).a(new abv(pz.e(b3).D, null, crw.a, 2));
            cnv c2 = aoj.c(a2, 56.0f, Float.NaN);
            if (objArr == true) {
                b3.t(835312970);
                cckVar2.U(false);
                cblVar2 = b3;
                b2 = new avu(z, null, null, true, true, new djl(3), pjsVar);
                cckVar = cckVar2;
                z6 = false;
            } else {
                cblVar2 = b3;
                cblVar2.t(835488740);
                cns cnsVar = cnv.e;
                Object P = cckVar2.P();
                if (P == cbk.a) {
                    P = new hds(14);
                    cckVar = cckVar2;
                    cckVar.Z(P);
                } else {
                    cckVar = cckVar2;
                }
                b2 = djq.b(cnsVar, true, (pkd) P);
                z6 = false;
                cckVar.U(false);
            }
            cnv q = akt.q(c2.a(b2), 16.0f, 16.0f);
            czh a3 = aly.a(alj.d, cng.j, cblVar2, 6);
            int f3 = a.f(cckVar.z);
            cjx ad = cckVar.ad();
            cnv l = pr.l(cblVar2, q);
            pjs pjsVar4 = dbp.a;
            cblVar2.u();
            if (cckVar.y) {
                cblVar2.i(pjsVar4);
            } else {
                cblVar2.w();
            }
            cft.b(cblVar2, a3, dbp.e);
            cft.b(cblVar2, ad, dbp.d);
            cft.b(cblVar2, Integer.valueOf(f3), dbp.f);
            cft.a(cblVar2, dbp.g);
            cft.b(cblVar2, l, dbp.c);
            int i13 = i11 >> 15;
            int i14 = i11 << 6;
            int i15 = i12 << 12;
            pjsVar3 = pjsVar2;
            boolean z7 = z6;
            cck cckVar3 = cckVar;
            am(str, str2, dmfVar, bleVar, z, z2, z4, i2, f2, null, cblVar2, (i11 & 126) | (i13 & 896) | (i13 & 7168) | (57344 & i14) | (i14 & 458752) | (3670016 & i15) | (i15 & 29360128));
            if (str3 == null || str3.length() == 0) {
                cblVar2.t(-801100766);
                cckVar3.U(z7);
            } else {
                cblVar2.t(-801267980);
                ely.af(aoj.b(cnv.e, 16.0f), cblVar2);
                an(str3, i, null, dmfVar2, cblVar2, ((i11 >> 27) & 14) | (i12 & 112) | ((i12 << 9) & 7168));
                cckVar3.U(z7);
            }
            if (str4 == null || str4.length() == 0 || pjsVar3 == null) {
                cblVar2.t(-800853758);
                cckVar3.U(z7);
            } else {
                cblVar2.t(-801020011);
                ely.af(aoj.b(cnv.e, 12.0f), cblVar2);
                al(str4, pjsVar3, null, cblVar2, (i12 >> 15) & 126);
                cckVar3.U(z7);
            }
            cckVar3.U(true);
            cnvVar2 = cnvVar3;
        } else {
            pjsVar3 = pjsVar2;
            cblVar2 = b3;
            cblVar2.r();
            cnvVar2 = cnvVar;
        }
        cei H = cblVar2.H();
        if (H != null) {
            final pjs pjsVar5 = pjsVar3;
            H.c = new pkh() { // from class: hfo
                @Override // defpackage.pkh
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    String str5 = str;
                    String str6 = str2;
                    boolean z8 = z;
                    boolean z9 = z2;
                    pjs pjsVar6 = pjsVar;
                    boolean z10 = z3;
                    cnv cnvVar4 = cnvVar2;
                    dmf dmfVar3 = dmfVar;
                    ble bleVar2 = bleVar;
                    String str7 = str3;
                    dmf dmfVar4 = dmfVar2;
                    int i16 = i;
                    boolean z11 = z4;
                    int i17 = i3;
                    int i18 = i2;
                    int i19 = i4;
                    int i20 = i17 | 1;
                    int i21 = i19 & 306783378;
                    int i22 = i20 & 306783378;
                    int i23 = i22 << 1;
                    String str8 = str4;
                    int i24 = i19 & 613566756;
                    int i25 = i20 & 613566756;
                    pjs pjsVar7 = pjsVar5;
                    hob.ao(str5, str6, z8, z9, pjsVar6, z10, cnvVar4, dmfVar3, bleVar2, str7, dmfVar4, i16, z11, i18, z5, str8, pjsVar7, (cbl) obj, (i20 & (-920350135)) | i22 | (i25 >> 1) | (i23 & i25), (i19 & (-920350135)) | i21 | (i24 >> 1) | ((i21 << 1) & i24));
                    return pgt.a;
                }
            };
        }
    }

    public static cnv ap(cnv cnvVar, hfj hfjVar) {
        cnvVar.getClass();
        hfjVar.getClass();
        return hfjVar.a ? pu.j(a.as(cnvVar, new heo(hfjVar, 4)), new heo(hfjVar, 5)) : cnvVar;
    }

    public static hfj aq(boolean z, boolean z2, cbl cblVar, int i) {
        boolean z3;
        boolean z4;
        long j = pz.e(cblVar).p;
        float bK = ((drp) cblVar.e(dgv.f)).bK(550.0f) / 2.0f;
        boolean z5 = true;
        if (1 != ((i & 1) | (z ? 1 : 0))) {
            z3 = true;
            z5 = false;
        } else {
            z3 = true;
        }
        boolean B = cblVar.B(z5) | cblVar.x(bK) | cblVar.x(0.64f) | cblVar.z(j);
        Object f = cblVar.f();
        boolean z6 = (((i & 2) == 0 ? z3 : false) ^ z3) | z2;
        if (B || f == cbk.a) {
            z4 = z6;
            hfj hfjVar = new hfj(z5, z4, bK, j);
            cblVar.v(hfjVar);
            f = hfjVar;
        } else {
            z4 = z6;
        }
        hfj hfjVar2 = (hfj) f;
        hfjVar2.d.b(Boolean.valueOf(z4));
        return hfjVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x004e  */
    /* JADX WARN: Type inference failed for: r24v1 */
    /* JADX WARN: Type inference failed for: r24v2, types: [int] */
    /* JADX WARN: Type inference failed for: r24v3 */
    /* JADX WARN: Type inference failed for: r24v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void ar(final hin hinVar, cnv cnvVar, long j, boolean z, boolean z2, pki pkiVar, cbl cblVar, final int i, final int i2) {
        int i3;
        cnv cnvVar2;
        int i4;
        long j2;
        int i5;
        int i6;
        int i7;
        pki pkiVar2;
        ?? r24;
        final boolean z3;
        final boolean z4;
        cei H;
        cnv a2;
        int i8 = i & 6;
        cbl b2 = cblVar.b(-2015751269);
        if (i8 == 0) {
            i3 = (true != ((i & 8) == 0 ? b2.A(hinVar) : b2.C(hinVar)) ? 2 : 4) | i;
        } else {
            i3 = i;
        }
        int i9 = i2 & 2;
        if (i9 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            cnvVar2 = cnvVar;
            i3 |= true != b2.A(cnvVar2) ? 16 : 32;
            i4 = i2 & 4;
            if (i4 == 0) {
                i3 |= 384;
            } else if ((i & 384) == 0) {
                j2 = j;
                i3 |= true != b2.z(j2) ? 128 : 256;
                i5 = i2 & 8;
                boolean z5 = i5 == 0;
                if (i5 != 0) {
                    i3 |= 3072;
                } else if ((i & 3072) == 0) {
                    i3 |= true != b2.B(z) ? 1024 : 2048;
                }
                i6 = i2 & 16;
                boolean z6 = i6 == 0;
                if (i6 != 0) {
                    i3 |= 24576;
                } else if ((i & 24576) == 0) {
                    i3 |= true != b2.B(z2) ? 8192 : 16384;
                }
                i7 = i2 & 32;
                if (i7 != 0) {
                    i3 |= 196608;
                    pkiVar2 = pkiVar;
                    r24 = 0;
                } else {
                    pkiVar2 = pkiVar;
                    r24 = 0;
                    r24 = 0;
                    if ((i & 196608) == 0) {
                        i3 |= true != b2.C(pkiVar2) ? 65536 : 131072;
                    }
                }
                if (b2.G((74899 & i3) != 74898 ? true : r24, i3 & 1)) {
                    if (i9 != 0) {
                        cnvVar2 = cnv.e;
                    }
                    if (i4 != 0) {
                        j2 = qc.g(r24);
                    }
                    boolean z7 = z5 & z;
                    boolean z8 = z2 | (!z6);
                    if (i7 != 0) {
                        pkiVar2 = null;
                    }
                    a2 = aoj.n(cnvVar2).a(new abv(j2, null, crw.a, 2));
                    cnv b3 = aoj.b(aoz.b(ely.ac(a2, new anp(ely.X(b2), 15))), 64.0f);
                    pgt pgtVar = pgt.a;
                    cck cckVar = (cck) b2;
                    Object P = cckVar.P();
                    Object obj = cbk.a;
                    if (P == obj) {
                        P = hfi.a;
                        cckVar.Z(P);
                    }
                    cnv a3 = cxb.a(b3, pgtVar, (PointerInputEventHandler) P);
                    Object P2 = cckVar.P();
                    if (P2 == obj) {
                        P2 = new hds(12);
                        cckVar.Z(P2);
                    }
                    boolean z9 = r24;
                    cnv b4 = djq.b(a3, z9, (pkd) P2);
                    czh b5 = alq.b(cng.a, z9);
                    int i10 = i3;
                    int f = a.f(cckVar.z);
                    cjx ad = cckVar.ad();
                    cnv l = pr.l(b2, b4);
                    pjs pjsVar = dbp.a;
                    b2.u();
                    if (cckVar.y) {
                        b2.i(pjsVar);
                    } else {
                        b2.w();
                    }
                    cft.b(b2, b5, dbp.e);
                    cft.b(b2, ad, dbp.d);
                    cft.b(b2, Integer.valueOf(f), dbp.f);
                    cft.a(b2, dbp.g);
                    cft.b(b2, l, dbp.c);
                    alv alvVar = alv.a;
                    if (z8) {
                        b2.t(1672695142);
                        pjs pjsVar2 = hinVar.a;
                        cnv r = akt.r(alvVar.a(cnv.e, cng.d), 20.0f, 0.0f, 0.0f, 0.0f);
                        Object P3 = cckVar.P();
                        if (P3 == obj) {
                            P3 = new hds(13);
                            cckVar.Z(P3);
                        }
                        at(z7, pjsVar2, djq.b(r, false, (pkd) P3), b2, (i10 >> 9) & 14);
                        cckVar.U(false);
                    } else {
                        b2.t(1673009389);
                        cckVar.U(false);
                    }
                    as(pkiVar2, hinVar, akt.r(alvVar.a(cnv.e, cng.f), 0.0f, 0.0f, 12.0f, 0.0f), b2, ((i10 >> 15) & 14) | ((i10 << 3) & 112));
                    cckVar.U(true);
                    z4 = z8;
                    z3 = z7;
                } else {
                    b2.r();
                    z3 = z;
                    z4 = z2;
                }
                final cnv cnvVar3 = cnvVar2;
                final long j3 = j2;
                final pki pkiVar3 = pkiVar2;
                H = b2.H();
                if (H != null) {
                    H.c = new pkh() { // from class: hfh
                        @Override // defpackage.pkh
                        public final Object a(Object obj2, Object obj3) {
                            cbl cblVar2 = (cbl) obj2;
                            ((Integer) obj3).intValue();
                            hin hinVar2 = hin.this;
                            cnv cnvVar4 = cnvVar3;
                            int i11 = i | 1;
                            int i12 = 306783378 & i11;
                            int i13 = 613566756 & i11;
                            hob.ar(hinVar2, cnvVar4, j3, z3, z4, pkiVar3, cblVar2, (i11 & (-920350135)) | i12 | (i13 >> 1) | ((i12 << 1) & i13), i2);
                            return pgt.a;
                        }
                    };
                    return;
                }
                return;
            }
            j2 = j;
            i5 = i2 & 8;
            if (i5 == 0) {
            }
            if (i5 != 0) {
            }
            i6 = i2 & 16;
            if (i6 == 0) {
            }
            if (i6 != 0) {
            }
            i7 = i2 & 32;
            if (i7 != 0) {
            }
            if (b2.G((74899 & i3) != 74898 ? true : r24, i3 & 1)) {
            }
            final cnv cnvVar32 = cnvVar2;
            final long j32 = j2;
            final pki pkiVar32 = pkiVar2;
            H = b2.H();
            if (H != null) {
            }
        }
        cnvVar2 = cnvVar;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        j2 = j;
        i5 = i2 & 8;
        if (i5 == 0) {
        }
        if (i5 != 0) {
        }
        i6 = i2 & 16;
        if (i6 == 0) {
        }
        if (i6 != 0) {
        }
        i7 = i2 & 32;
        if (i7 != 0) {
        }
        if (b2.G((74899 & i3) != 74898 ? true : r24, i3 & 1)) {
        }
        final cnv cnvVar322 = cnvVar2;
        final long j322 = j2;
        final pki pkiVar322 = pkiVar2;
        H = b2.H();
        if (H != null) {
        }
    }

    public static void as(pki pkiVar, hin hinVar, cnv cnvVar, cbl cblVar, int i) {
        int i2;
        int i3 = i & 6;
        cbl b2 = cblVar.b(-604725916);
        if (i3 == 0) {
            i2 = (true != b2.C(pkiVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != ((i & 64) == 0 ? b2.A(hinVar) : b2.C(hinVar)) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != b2.A(cnvVar) ? 128 : 256;
        }
        if (b2.G((i2 & 147) != 146, i2 & 1)) {
            cnm cnmVar = cng.n;
            alc alcVar = alj.a;
            czh a2 = aoe.a(alcVar, cnmVar, b2, 48);
            cck cckVar = (cck) b2;
            int f = a.f(cckVar.z);
            cjx ad = cckVar.ad();
            cnv l = pr.l(b2, cnvVar);
            pjs pjsVar = dbp.a;
            b2.u();
            if (cckVar.y) {
                b2.i(pjsVar);
            } else {
                b2.w();
            }
            pkh pkhVar = dbp.e;
            cft.b(b2, a2, pkhVar);
            pkh pkhVar2 = dbp.d;
            cft.b(b2, ad, pkhVar2);
            Integer valueOf = Integer.valueOf(f);
            pkh pkhVar3 = dbp.f;
            cft.b(b2, valueOf, pkhVar3);
            pkd pkdVar = dbp.g;
            cft.a(b2, pkdVar);
            pkh pkhVar4 = dbp.c;
            cft.b(b2, l, pkhVar4);
            cns cnsVar = cnv.e;
            cnv e2 = dge.e(cnsVar, "top_app_bar_preview_chip");
            int i4 = i2;
            Object P = cckVar.P();
            Object obj = cbk.a;
            if (P == obj) {
                P = new hds(9);
                cckVar.Z(P);
            }
            ag(djq.b(e2, false, (pkd) P), b2, 0);
            ely.af(aoj.i(cnsVar, 8.0f), b2);
            if (pkiVar != null) {
                b2.t(-1687634716);
                Object P2 = cckVar.P();
                if (P2 == obj) {
                    P2 = new hds(10);
                    cckVar.Z(P2);
                }
                cnv b3 = djq.b(cnsVar, false, (pkd) P2);
                czh a3 = aoe.a(alcVar, cng.m, b2, 0);
                int f2 = a.f(cckVar.z);
                cjx ad2 = cckVar.ad();
                cnv l2 = pr.l(b2, b3);
                b2.u();
                if (cckVar.y) {
                    b2.i(pjsVar);
                } else {
                    b2.w();
                }
                cft.b(b2, a3, pkhVar);
                cft.b(b2, ad2, pkhVar2);
                cft.b(b2, Integer.valueOf(f2), pkhVar3);
                cft.a(b2, pkdVar);
                cft.b(b2, l2, pkhVar4);
                pkiVar.a(aoh.a, b2, Integer.valueOf(((i4 << 3) & 112) | 6));
                cckVar.U(true);
                cckVar.U(false);
            } else {
                b2.t(-1687502408);
                Object P3 = cckVar.P();
                if (P3 == obj) {
                    P3 = new hds(11);
                    cckVar.Z(P3);
                }
                hhg.c(hinVar, djq.b(cnsVar, false, (pkd) P3), b2, (i4 >> 3) & 14);
                cckVar.U(false);
            }
            cckVar.U(true);
        } else {
            b2.r();
        }
        cei H = b2.H();
        if (H != null) {
            H.c = new gwf(pkiVar, hinVar, cnvVar, i, 11, (short[]) null);
        }
    }

    public static void at(final boolean z, pjs pjsVar, cnv cnvVar, cbl cblVar, int i) {
        int i2;
        pjs pjsVar2;
        int i3 = i & 6;
        cbl b2 = cblVar.b(-1718617750);
        if (i3 == 0) {
            i2 = (true != b2.B(z) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != b2.C(pjsVar) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != b2.A(cnvVar) ? 128 : 256;
        }
        if (b2.G((i2 & 147) != 146, i2 & 1)) {
            pjsVar2 = pjsVar;
            kwq.aV(pjsVar2, aoj.e(cnvVar, 48.0f), false, null, null, ely.J(-357572084, new pkh() { // from class: hfg
                @Override // defpackage.pkh
                public final Object a(Object obj, Object obj2) {
                    cts ctsVar;
                    String d2;
                    cbl cblVar2 = (cbl) obj;
                    int intValue = ((Integer) obj2).intValue();
                    int i4 = intValue & 3;
                    if (cblVar2.G(i4 != 2, intValue & 1)) {
                        cnv p = zj.p(aoj.e(cnv.e, 40.0f), pz.e(cblVar2).G, awe.a);
                        czh b3 = alq.b(cng.e, false);
                        int f = a.f(cblVar2.a());
                        cjx L = cblVar2.L();
                        cnv l = pr.l(cblVar2, p);
                        pjs pjsVar3 = dbp.a;
                        cblVar2.K();
                        cblVar2.u();
                        if (cblVar2.E()) {
                            cblVar2.i(pjsVar3);
                        } else {
                            cblVar2.w();
                        }
                        boolean z2 = z;
                        cft.b(cblVar2, b3, dbp.e);
                        cft.b(cblVar2, L, dbp.d);
                        cft.b(cblVar2, Integer.valueOf(f), dbp.f);
                        cft.a(cblVar2, dbp.g);
                        cft.b(cblVar2, l, dbp.c);
                        if (z2) {
                            ctsVar = pi.a;
                            if (ctsVar == null) {
                                float f2 = 24.0f;
                                ctr ctrVar = new ctr("Outlined.Close", f2, f2, f2, f2, 0L, 0, false, 96);
                                csc cscVar = new csc(-72057594037927936L);
                                ArrayList arrayList = new ArrayList(32);
                                cgg.r(19.0f, 6.41f, arrayList);
                                cgg.p(17.59f, 5.0f, arrayList);
                                cgg.p(12.0f, 10.59f, arrayList);
                                cgg.p(6.41f, 5.0f, arrayList);
                                cgg.p(5.0f, 6.41f, arrayList);
                                cgg.p(10.59f, 12.0f, arrayList);
                                cgg.p(5.0f, 17.59f, arrayList);
                                cgg.p(6.41f, 19.0f, arrayList);
                                cgg.p(12.0f, 13.41f, arrayList);
                                cgg.p(17.59f, 19.0f, arrayList);
                                cgg.p(19.0f, 17.59f, arrayList);
                                cgg.p(13.41f, 12.0f, arrayList);
                                cgg.p(19.0f, 6.41f, arrayList);
                                cgg.k(arrayList);
                                ctrVar.c(arrayList, 0, "", cscVar, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 0.0f, 1.0f, 0.0f);
                                pi.a = ctrVar.a();
                                ctsVar = pi.a;
                                ctsVar.getClass();
                            }
                        } else {
                            ctsVar = pz.a;
                            if (ctsVar == null) {
                                float f3 = 24.0f;
                                ctr ctrVar2 = new ctr("AutoMirrored.Outlined.ArrowBack", f3, f3, f3, f3, 0L, 0, true, 96);
                                csc cscVar2 = new csc(-72057594037927936L);
                                ArrayList arrayList2 = new ArrayList(32);
                                cgg.r(20.0f, 11.0f, arrayList2);
                                cgg.n(7.83f, arrayList2);
                                cgg.q(5.59f, -5.59f, arrayList2);
                                cgg.p(12.0f, 4.0f, arrayList2);
                                cgg.q(-8.0f, 8.0f, arrayList2);
                                cgg.q(8.0f, 8.0f, arrayList2);
                                cgg.q(1.41f, -1.41f, arrayList2);
                                cgg.p(7.83f, 13.0f, arrayList2);
                                cgg.n(20.0f, arrayList2);
                                cgg.A(-2.0f, arrayList2);
                                cgg.k(arrayList2);
                                ctrVar2.c(arrayList2, 0, "", cscVar2, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 0.0f, 1.0f, 0.0f);
                                pz.a = ctrVar2.a();
                                ctsVar = pz.a;
                                ctsVar.getClass();
                            }
                        }
                        cts ctsVar2 = ctsVar;
                        long j = pz.e(cblVar2).s;
                        if (z2) {
                            cblVar2.t(-1589427675);
                            d2 = dgg.d(R.string.llm_widgets_close_button_description, cblVar2);
                            cblVar2.n();
                        } else {
                            cblVar2.t(-1589335450);
                            d2 = dgg.d(R.string.llm_widgets_back_button_description, cblVar2);
                            cblVar2.n();
                        }
                        kwq.aT(ctsVar2, d2, null, j, cblVar2, 0, 4);
                        cblVar2.m();
                    } else {
                        cblVar2.r();
                    }
                    return pgt.a;
                }
            }, b2), b2, ((i2 >> 3) & 14) | 1572864);
        } else {
            pjsVar2 = pjsVar;
            b2.r();
        }
        cei H = b2.H();
        if (H != null) {
            H.c = new gwb(z, pjsVar2, cnvVar, i, 4);
        }
    }

    public static void au(cnv cnvVar, float f, cbl cblVar, int i) {
        int i2;
        cnvVar.getClass();
        int i3 = i & 6;
        cbl b2 = cblVar.b(289331406);
        if (i3 == 0) {
            i2 = (true != b2.A(cnvVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != b2.x(f) ? 16 : 32;
        }
        int i4 = 0;
        if (b2.G((i2 & 19) != 18, i2 & 1)) {
            long j = pz.e(b2).a;
            long j2 = pz.e(b2).h;
            int i5 = i2 & 112;
            cck cckVar = (cck) b2;
            Object P = cckVar.P();
            if (i5 == 32 || P == cbk.a) {
                P = new hey(f, i4);
                cckVar.Z(P);
            }
            pjs pjsVar = (pjs) P;
            Object P2 = cckVar.P();
            if (P2 == cbk.a) {
                P2 = new hds(6);
                cckVar.Z(P2);
            }
            blc.b(pjsVar, cnvVar, j, j2, 0, 0.0f, (pkd) P2, b2, ((i2 << 3) & 112) | 1572864);
        } else {
            b2.r();
        }
        cei H = b2.H();
        if (H != null) {
            H.c = new hez(cnvVar, f, i, i4);
        }
    }

    public static void av(long j, cnv cnvVar, cbl cblVar, int i) {
        int i2;
        int i3 = i & 6;
        cbl b2 = cblVar.b(1949370037);
        if (i3 == 0) {
            i2 = i | (true != b2.z(j) ? 2 : 4);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != b2.A(cnvVar) ? 16 : 32;
        }
        if (b2.G((i2 & 19) != 18, i2 & 1)) {
            cts ctsVar = hzw.j;
            if (ctsVar == null) {
                float f = 24.0f;
                ctr ctrVar = new ctr("Spark.default", f, f, f, f, 0L, 0, false, 224);
                csc cscVar = new csc(-72057594037927936L);
                ArrayList arrayList = new ArrayList(32);
                cgg.r(12.0f, 22.0f, arrayList);
                cgg.u(-0.15f, 0.0f, -0.27f, -0.1f, arrayList);
                cgg.x(11.55f, 21.65f, arrayList);
                cgg.t(11.13f, 19.98f, 10.28f, 18.5f, arrayList);
                cgg.x(8.2f, 15.8f, arrayList);
                cgg.x(5.5f, 13.73f, arrayList);
                cgg.t(4.03f, 12.88f, 2.35f, 12.45f, arrayList);
                cgg.t(2.2f, 12.4f, 2.1f, 12.27f, arrayList);
                cgg.x(2.0f, 12.0f, arrayList);
                cgg.x(2.1f, 11.73f, arrayList);
                cgg.x(2.35f, 11.55f, arrayList);
                cgg.t(4.03f, 11.13f, 5.5f, 10.27f, arrayList);
                cgg.x(8.2f, 8.2f, arrayList);
                cgg.t(9.43f, 6.97f, 10.28f, 5.5f, arrayList);
                cgg.t(11.13f, 4.02f, 11.55f, 2.35f, arrayList);
                cgg.t(11.6f, 2.2f, 11.73f, 2.1f, arrayList);
                cgg.x(12.0f, 2.0f, arrayList);
                cgg.y(0.26f, 0.1f, arrayList);
                cgg.y(0.16f, 0.25f, arrayList);
                cgg.u(0.45f, 1.68f, 1.3f, 3.15f, arrayList);
                cgg.u(0.85f, 1.47f, 2.07f, 2.7f, arrayList);
                cgg.u(1.23f, 1.22f, 2.7f, 2.07f, arrayList);
                cgg.u(1.48f, 0.85f, 3.15f, 1.28f, arrayList);
                cgg.u(0.15f, 0.05f, 0.25f, 0.18f, arrayList);
                cgg.x(22.0f, 12.0f, arrayList);
                cgg.y(-0.1f, 0.27f, arrayList);
                cgg.y(-0.25f, 0.18f, arrayList);
                cgg.u(-1.68f, 0.43f, -3.15f, 1.28f, arrayList);
                cgg.u(-1.47f, 0.85f, -2.7f, 2.07f, arrayList);
                cgg.y(-2.07f, 2.7f, arrayList);
                cgg.y(-1.28f, 3.15f, arrayList);
                cgg.t(12.4f, 21.8f, 12.28f, 21.9f, arrayList);
                cgg.x(12.0f, 22.0f, arrayList);
                cgg.k(arrayList);
                ctrVar.c(arrayList, 0, "", cscVar, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 0.0f, 1.0f, 0.0f);
                hzw.j = ctrVar.a();
                ctsVar = hzw.j;
                ctsVar.getClass();
            }
            kwq.aT(ctsVar, null, cnvVar, j, b2, ((i2 << 3) & 896) | 48 | ((i2 << 9) & 7168), 0);
        } else {
            b2.r();
        }
        cei H = b2.H();
        if (H != null) {
            H.c = new hes(j, cnvVar, i, 0);
        }
    }

    public static void aw(String str, pkd pkdVar, cnv cnvVar, cbl cblVar, int i) {
        String str2;
        int i2;
        cbl cblVar2;
        cnv cnvVar2;
        int i3 = i & 6;
        cbl b2 = cblVar.b(330175636);
        int i4 = 4;
        int i5 = 1;
        if (i3 == 0) {
            str2 = str;
            i2 = i | (true != b2.A(str2) ? 2 : 4);
        } else {
            str2 = str;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != b2.C(pkdVar) ? 16 : 32;
        }
        int i6 = i2 | 384;
        if (b2.G((i6 & 19) != 18, i6 & 1)) {
            cns cnsVar = cnv.e;
            cck cckVar = (cck) b2;
            Object P = cckVar.P();
            Object obj = cbk.a;
            if (P == obj) {
                P = new hds(i4);
                cckVar.Z(P);
            }
            cnv a2 = djq.a(cnsVar, (pkd) P);
            dmf dmfVar = pz.h(b2).j;
            long j = pz.e(b2).s;
            int i7 = i6 & 112;
            Object P2 = cckVar.P();
            if (i7 == 32 || P2 == obj) {
                P2 = new heo(pkdVar, i5);
                cckVar.Z(P2);
            }
            cblVar2 = b2;
            bnt.c(str2, a2, j, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, (pkd) P2, dmfVar, cblVar2, i6 & 14, 0, 65528);
            cnvVar2 = cnsVar;
        } else {
            cblVar2 = b2;
            cblVar2.r();
            cnvVar2 = cnvVar;
        }
        cei H = cblVar2.H();
        if (H != null) {
            H.c = new gwf(str, pkdVar, cnvVar2, i, 10);
        }
    }

    public static void ax(final dqd dqdVar, final cnv cnvVar, final String str, final mfd mfdVar, final pkd pkdVar, final pjs pjsVar, boolean z, final cpz cpzVar, final Integer num, final int i, final String str2, cbl cblVar, final int i2, final int i3) {
        int i4;
        cnv cnvVar2;
        int i5;
        cbl cblVar2;
        final boolean z2;
        cnvVar.getClass();
        str.getClass();
        mfdVar.getClass();
        pjsVar.getClass();
        int i6 = i2 & 6;
        cbl b2 = cblVar.b(1341796329);
        if (i6 == 0) {
            i4 = (true != b2.A(dqdVar) ? 2 : 4) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            cnvVar2 = cnvVar;
            i4 |= true != b2.A(cnvVar2) ? 16 : 32;
        } else {
            cnvVar2 = cnvVar;
        }
        if ((i2 & 384) == 0) {
            i4 |= true != b2.A(str) ? 128 : 256;
        }
        if ((i2 & 3072) == 0) {
            i4 |= true != b2.C(mfdVar) ? 1024 : 2048;
        }
        if ((i2 & 24576) == 0) {
            i4 |= true != b2.C(pkdVar) ? 8192 : 16384;
        }
        if ((196608 & i2) == 0) {
            i4 |= true != b2.C(pjsVar) ? 65536 : 131072;
        }
        int i7 = i4 | 1572864;
        if ((12582912 & i2) == 0) {
            i7 |= true != b2.A(cpzVar) ? 4194304 : 8388608;
        }
        if ((100663296 & i2) == 0) {
            i7 |= true != b2.A(num) ? 33554432 : 67108864;
        }
        if ((805306368 & i2) == 0) {
            i7 |= true != b2.y(i) ? 268435456 : 536870912;
        }
        int i8 = i7;
        if ((i3 & 6) == 0) {
            i5 = i3 | (true != b2.A(str2) ? 2 : 4);
        } else {
            i5 = i3;
        }
        int i9 = 3;
        if (b2.G(((i8 & 306259091) == 306259090 && (i5 & 3) == 2) ? false : true, i8 & 1)) {
            cck cckVar = (cck) b2;
            Object P = cckVar.P();
            Object obj = cbk.a;
            if (P == obj) {
                P = new lv((byte[]) null, (byte[]) null);
                cckVar.Z(P);
            }
            lv lvVar = (lv) P;
            cpr cprVar = (cpr) b2.e(dgv.g);
            int i10 = i8 & 896;
            Object P2 = cckVar.P();
            if (i10 == 256 || P2 == obj) {
                P2 = new cdq(1);
                cckVar.Z(P2);
            }
            cfg cfgVar = (cfg) P2;
            cnv n = aoj.n(cnvVar2);
            if (cpzVar != null) {
                n = px.o(n, cpzVar);
            }
            int s = pkv.s(cfgVar.c(), 1, pkv.q(Math.min(2, i), 1));
            dmf x = dmf.x(pz.h(b2).j, pz.e(b2).q, 0L, null, null, null, 0L, null, 0, 0, 0L, null, null, 0, 0, 16777214);
            axq axqVar = new axq(i9, 126);
            csc cscVar = new csc(pz.e(b2).q);
            Object P3 = cckVar.P();
            if (i10 == 256 || P3 == obj) {
                P3 = new heo(str, 2);
                cckVar.Z(P3);
            }
            cnv o = ckl.o(djq.b(n, false, (pkd) P3), new dtf(cprVar, 13));
            String a2 = dqdVar.a();
            boolean C = b2.C(mfdVar) | ((i8 & 458752) == 131072);
            Object P4 = cckVar.P();
            if (C || P4 == obj) {
                P4 = new hdt(mfdVar, pjsVar, 5);
                cckVar.Z(P4);
            }
            int i11 = i8 >> 9;
            cblVar2 = b2;
            zj.V(dqdVar, pkdVar, ckl.o(o, new dfz(a2, (pjs) P4, 4, null)), true, x, axqVar, null, i, s, null, null, lvVar, cscVar, ely.J(-702978842, new heq(dqdVar, pkdVar, lvVar, str, cfgVar, pjsVar, num, mfdVar, str2, 0), b2), cblVar2, (i8 & 14) | 1572864 | (i11 & 112) | (i11 & 7168) | (i8 & 1879048192), 199680, 6544);
            z2 = true;
        } else {
            cblVar2 = b2;
            cblVar2.r();
            z2 = z;
        }
        cei H = cblVar2.H();
        if (H != null) {
            H.c = new pkh() { // from class: her
                @Override // defpackage.pkh
                public final Object a(Object obj2, Object obj3) {
                    ((Integer) obj3).intValue();
                    dqd dqdVar2 = dqd.this;
                    cnv cnvVar3 = cnvVar;
                    String str3 = str;
                    mfd mfdVar2 = mfdVar;
                    pkd pkdVar2 = pkdVar;
                    pjs pjsVar2 = pjsVar;
                    boolean z3 = z2;
                    int i12 = i2;
                    cpz cpzVar2 = cpzVar;
                    int i13 = i3;
                    int i14 = i12 | 1;
                    int i15 = i13 & 306783378;
                    int i16 = 306783378 & i14;
                    int i17 = i16 << 1;
                    int i18 = i;
                    int i19 = i13 & 613566756;
                    int i20 = i14 & 613566756;
                    String str4 = str2;
                    hob.ax(dqdVar2, cnvVar3, str3, mfdVar2, pkdVar2, pjsVar2, z3, cpzVar2, num, i18, str4, (cbl) obj2, (i14 & (-920350135)) | i16 | (i20 >> 1) | (i17 & i20), (i13 & (-920350135)) | i15 | (i19 >> 1) | ((i15 << 1) & i19));
                    return pgt.a;
                }
            };
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0028, code lost:
    
        if (r3 == 4) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001a, code lost:
    
        if (r3 != 1) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static float ay(int i, int i2, int i3) {
        int s = pkv.s(i2, 0, i3 - 1);
        int eq = eq(s, i3);
        if (i == s - eq) {
            return 12.0f;
        }
        if (eq > 0) {
            if (i != 0) {
            }
            return 2.0f;
        }
        if (eq + 5 < i3) {
            if (i != 3) {
            }
            return 4.0f;
        }
        return 6.0f;
    }

    public static int az(int i, int i2) {
        int s = pkv.s(i, 0, i2 - 1);
        return s - eq(s, i2);
    }

    public static String b(eyn eynVar, String str) {
        String c2 = eynVar.c(str);
        if (c2 != null) {
            return c2;
        }
        throw new IllegalStateException(str.concat(" is required."));
    }

    public static void bA(gzt gztVar, gzs gzsVar, hrw hrwVar, mfd mfdVar, pkd pkdVar, pjs pjsVar, cnv cnvVar, cbl cblVar, int i) {
        int i2;
        mfd mfdVar2;
        pjs pjsVar2;
        cbl cblVar2;
        int i3 = i & 6;
        cbl b2 = cblVar.b(-155756027);
        if (i3 == 0) {
            i2 = (true != b2.A(gztVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != b2.A(gzsVar) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != ((i & 512) == 0 ? b2.A(hrwVar) : b2.C(hrwVar)) ? 128 : 256;
        }
        if ((i & 3072) == 0) {
            mfdVar2 = mfdVar;
            i2 |= true != b2.C(mfdVar2) ? 1024 : 2048;
        } else {
            mfdVar2 = mfdVar;
        }
        if ((i & 24576) == 0) {
            i2 |= true != b2.C(pkdVar) ? 8192 : 16384;
        }
        if ((196608 & i) == 0) {
            pjsVar2 = pjsVar;
            i2 |= true != b2.C(pjsVar2) ? 65536 : 131072;
        } else {
            pjsVar2 = pjsVar;
        }
        if ((1572864 & i) == 0) {
            i2 |= true != b2.A(cnvVar) ? 524288 : 1048576;
        }
        if (b2.G((599187 & i2) != 599186, i2 & 1)) {
            cblVar2 = b2;
            irz.a(315857, null, ely.J(-1097364757, new hda(gzsVar, cnvVar, hrwVar, gztVar, mfdVar2, pjsVar2, pkdVar, 3), b2), cblVar2, 390, 2);
        } else {
            cblVar2 = b2;
            cblVar2.r();
        }
        cei H = cblVar2.H();
        if (H != null) {
            H.c = new hdd(gztVar, gzsVar, hrwVar, mfdVar, pkdVar, pjsVar, cnvVar, i, 0);
        }
    }

    public static void bB(gzt gztVar, hrw hrwVar, mfd mfdVar, pkd pkdVar, pjs pjsVar, gzs gzsVar, pjs pjsVar2, pkd pkdVar2, hin hinVar, pki pkiVar, hbz hbzVar, cbl cblVar, int i, int i2) {
        int i3;
        mfd mfdVar2;
        pkd pkdVar3;
        pjs pjsVar3;
        pjs pjsVar4;
        int i4;
        cbl cblVar2;
        int i5 = i & 6;
        cbl b2 = cblVar.b(-1915025477);
        if (i5 == 0) {
            i3 = (true != b2.A(gztVar) ? 2 : 4) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= true != ((i & 64) == 0 ? b2.A(hrwVar) : b2.C(hrwVar)) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            mfdVar2 = mfdVar;
            i3 |= true != b2.C(mfdVar2) ? 128 : 256;
        } else {
            mfdVar2 = mfdVar;
        }
        if ((i & 3072) == 0) {
            pkdVar3 = pkdVar;
            i3 |= true != b2.C(pkdVar3) ? 1024 : 2048;
        } else {
            pkdVar3 = pkdVar;
        }
        if ((i & 24576) == 0) {
            pjsVar3 = pjsVar;
            i3 |= true != b2.C(pjsVar3) ? 8192 : 16384;
        } else {
            pjsVar3 = pjsVar;
        }
        if ((196608 & i) == 0) {
            i3 |= true != b2.A(gzsVar) ? 65536 : 131072;
        }
        if ((1572864 & i) == 0) {
            pjsVar4 = pjsVar2;
            i3 |= true != b2.C(pjsVar4) ? 524288 : 1048576;
        } else {
            pjsVar4 = pjsVar2;
        }
        if ((12582912 & i) == 0) {
            i3 |= true != b2.C(pkdVar2) ? 4194304 : 8388608;
        }
        if ((100663296 & i) == 0) {
            i3 |= true != ((134217728 & i) == 0 ? b2.A(hinVar) : b2.C(hinVar)) ? 33554432 : 67108864;
        }
        if ((805306368 & i) == 0) {
            i3 |= true != b2.C(pkiVar) ? 268435456 : 536870912;
        }
        if ((i2 & 6) == 0) {
            i4 = i2 | (true != ((i2 & 8) == 0 ? b2.A(hbzVar) : b2.C(hbzVar)) ? 2 : 4);
        } else {
            i4 = i2;
        }
        if (b2.G(((i3 & 306783379) == 306783378 && (i4 & 3) == 2) ? false : true, i3 & 1)) {
            cnv m = aoj.m(cnv.e);
            cck cckVar = (cck) b2;
            Object P = cckVar.P();
            if (P == cbk.a) {
                P = new hct(9);
                cckVar.Z(P);
            }
            cblVar2 = b2;
            kwq.aN(djq.b(m, false, (pkd) P), ely.J(2145589111, new eoc(hinVar, pkiVar, 18, null), b2), null, null, null, 0, pz.e(b2).E, 0L, null, ely.J(-1099656436, new heq(gztVar, gzsVar, hrwVar, mfdVar2, pkdVar3, pjsVar3, pjsVar4, pkdVar2, hbzVar, 1), b2), cblVar2, 805306416, 444);
        } else {
            cblVar2 = b2;
            cblVar2.r();
        }
        cei H = cblVar2.H();
        if (H != null) {
            H.c = new gzz(gztVar, hrwVar, mfdVar, pkdVar, pjsVar, gzsVar, pjsVar2, pkdVar2, hinVar, pkiVar, hbzVar, i, i2, 3);
        }
    }

    public static void bC(final gzt gztVar, final hrw hrwVar, mfd mfdVar, pkd pkdVar, pjs pjsVar, gzs gzsVar, pjs pjsVar2, pkd pkdVar2, final hin hinVar, pki pkiVar, final hbz hbzVar, cbl cblVar, int i, int i2) {
        int i3;
        mfd mfdVar2;
        pkd pkdVar3;
        pjs pjsVar3;
        gzs gzsVar2;
        pjs pjsVar4;
        pkd pkdVar4;
        pki pkiVar2;
        int i4;
        int i5 = i & 6;
        cbl b2 = cblVar.b(-1165496771);
        if (i5 == 0) {
            i3 = (true != b2.A(gztVar) ? 2 : 4) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= true != ((i & 64) == 0 ? b2.A(hrwVar) : b2.C(hrwVar)) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            mfdVar2 = mfdVar;
            i3 |= true != b2.C(mfdVar2) ? 128 : 256;
        } else {
            mfdVar2 = mfdVar;
        }
        if ((i & 3072) == 0) {
            pkdVar3 = pkdVar;
            i3 |= true != b2.C(pkdVar3) ? 1024 : 2048;
        } else {
            pkdVar3 = pkdVar;
        }
        if ((i & 24576) == 0) {
            pjsVar3 = pjsVar;
            i3 |= true != b2.C(pjsVar3) ? 8192 : 16384;
        } else {
            pjsVar3 = pjsVar;
        }
        if ((196608 & i) == 0) {
            gzsVar2 = gzsVar;
            i3 |= true != b2.A(gzsVar2) ? 65536 : 131072;
        } else {
            gzsVar2 = gzsVar;
        }
        if ((1572864 & i) == 0) {
            pjsVar4 = pjsVar2;
            i3 |= true != b2.C(pjsVar4) ? 524288 : 1048576;
        } else {
            pjsVar4 = pjsVar2;
        }
        if ((12582912 & i) == 0) {
            pkdVar4 = pkdVar2;
            i3 |= true != b2.C(pkdVar4) ? 4194304 : 8388608;
        } else {
            pkdVar4 = pkdVar2;
        }
        if ((100663296 & i) == 0) {
            i3 |= true != ((134217728 & i) == 0 ? b2.A(hinVar) : b2.C(hinVar)) ? 33554432 : 67108864;
        }
        if ((805306368 & i) == 0) {
            i3 |= true != b2.C(null) ? 268435456 : 536870912;
        }
        if ((i2 & 6) == 0) {
            pkiVar2 = pkiVar;
            i4 = i2 | (true != b2.C(pkiVar2) ? 2 : 4);
        } else {
            pkiVar2 = pkiVar;
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= true != ((i2 & 64) == 0 ? b2.A(hbzVar) : b2.C(hbzVar)) ? 16 : 32;
        }
        if (b2.G(((306783379 & i3) == 306783378 && (i4 & 19) == 18) ? false : true, i3 & 1)) {
            final pjs pjsVar5 = pjsVar4;
            final pkd pkdVar5 = pkdVar4;
            final mfd mfdVar3 = mfdVar2;
            final pkd pkdVar6 = pkdVar3;
            final pjs pjsVar6 = pjsVar3;
            final pki pkiVar3 = pkiVar2;
            final gzs gzsVar3 = gzsVar2;
            Q(ely.J(1385004516, new pkh() { // from class: hck
                @Override // defpackage.pkh
                public final Object a(Object obj, Object obj2) {
                    cbl cblVar2 = (cbl) obj;
                    int intValue = ((Integer) obj2).intValue();
                    int i6 = intValue & 3;
                    if (cblVar2.G(i6 != 2, intValue & 1)) {
                        final hbz hbzVar2 = hbzVar;
                        final pki pkiVar4 = pkiVar3;
                        final pkd pkdVar7 = pkdVar6;
                        final gzs gzsVar4 = gzsVar3;
                        final pjs pjsVar7 = pjsVar6;
                        final hin hinVar2 = hinVar;
                        final pkd pkdVar8 = pkdVar5;
                        final pjs pjsVar8 = pjsVar5;
                        final mfd mfdVar4 = mfdVar3;
                        final hrw hrwVar2 = hrwVar;
                        ely.aY(gzt.this, null, null, null, null, null, ely.J(421564616, new pkj() { // from class: hcl
                            @Override // defpackage.pkj
                            public final Object a(Object obj3, Object obj4, Object obj5, Object obj6) {
                                gzt gztVar2 = (gzt) obj4;
                                cbl cblVar3 = (cbl) obj5;
                                int intValue2 = ((Integer) obj6).intValue();
                                ((uj) obj3).getClass();
                                if ((intValue2 & 48) == 0) {
                                    intValue2 |= true != cblVar3.A(gztVar2) ? 16 : 32;
                                }
                                if (cblVar3.G((intValue2 & 145) != 144, intValue2 & 1)) {
                                    final hin hinVar3 = hinVar2;
                                    final pkd pkdVar9 = pkdVar8;
                                    final pjs pjsVar9 = pjsVar8;
                                    final mfd mfdVar5 = mfdVar4;
                                    final hrw hrwVar3 = hrw.this;
                                    if (gztVar2 == null) {
                                        final hbz hbzVar3 = hbzVar2;
                                        final pki pkiVar5 = pkiVar4;
                                        final pkd pkdVar10 = pkdVar7;
                                        final gzs gzsVar5 = gzsVar4;
                                        cblVar3.t(1396673490);
                                        irz.a(302177, null, ely.J(-759693654, new pkh() { // from class: hcj
                                            @Override // defpackage.pkh
                                            public final Object a(Object obj7, Object obj8) {
                                                cbl cblVar4 = (cbl) obj7;
                                                int intValue3 = ((Integer) obj8).intValue();
                                                int i7 = intValue3 & 3;
                                                if (cblVar4.G(i7 != 2, intValue3 & 1)) {
                                                    hbz hbzVar4 = hbzVar3;
                                                    pki pkiVar6 = pkiVar5;
                                                    hin hinVar4 = hinVar3;
                                                    pkd pkdVar11 = pkdVar9;
                                                    pjs pjsVar10 = pjsVar9;
                                                    pkd pkdVar12 = pkdVar10;
                                                    hcy.c(gzs.this, hrwVar3, mfdVar5, pkdVar12, pjsVar10, pkdVar11, hinVar4, pkiVar6, hbzVar4, cblVar4, 0);
                                                } else {
                                                    cblVar4.r();
                                                }
                                                return pgt.a;
                                            }
                                        }, cblVar3), cblVar3, 390, 2);
                                        cblVar3.n();
                                    } else {
                                        pjs pjsVar10 = pjsVar7;
                                        cblVar3.t(1396697010);
                                        hob.bD(gztVar2, hrwVar3, mfdVar5, pjsVar9, pkdVar9, hin.a(hinVar3, pjsVar10), cblVar3, (intValue2 >> 3) & 14);
                                        cblVar3.n();
                                    }
                                } else {
                                    cblVar3.r();
                                }
                                return pgt.a;
                            }
                        }, cblVar2), cblVar2, 1572864, 62);
                    } else {
                        cblVar2.r();
                    }
                    return pgt.a;
                }
            }, b2), b2, 6);
        } else {
            b2.r();
        }
        cei H = b2.H();
        if (H != null) {
            H.c = new gzz(gztVar, hrwVar, mfdVar, pkdVar, pjsVar, gzsVar, pjsVar2, pkdVar2, hinVar, pkiVar, hbzVar, i, i2, 2);
        }
    }

    public static void bD(gzt gztVar, hrw hrwVar, mfd mfdVar, pjs pjsVar, pkd pkdVar, hin hinVar, cbl cblVar, int i) {
        int i2;
        pjs pjsVar2;
        pkd pkdVar2;
        cbl cblVar2;
        int i3 = i & 6;
        cbl b2 = cblVar.b(-729785393);
        if (i3 == 0) {
            i2 = (true != b2.A(gztVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != ((i & 64) == 0 ? b2.A(hrwVar) : b2.C(hrwVar)) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != b2.C(mfdVar) ? 128 : 256;
        }
        if ((i & 3072) == 0) {
            pjsVar2 = pjsVar;
            i2 |= true != b2.C(pjsVar2) ? 1024 : 2048;
        } else {
            pjsVar2 = pjsVar;
        }
        if ((i & 24576) == 0) {
            pkdVar2 = pkdVar;
            i2 |= true != b2.C(pkdVar2) ? 8192 : 16384;
        } else {
            pkdVar2 = pkdVar;
        }
        if ((196608 & i) == 0) {
            i2 |= true != ((i & 262144) == 0 ? b2.A(hinVar) : b2.C(hinVar)) ? 65536 : 131072;
        }
        if (b2.G((74899 & i2) != 74898, i2 & 1)) {
            boolean C = b2.C(mfdVar) | ((458752 & i2) == 131072 || ((i2 & 262144) != 0 && b2.C(hinVar)));
            cck cckVar = (cck) b2;
            Object P = cckVar.P();
            if (C || P == cbk.a) {
                P = new gxw(mfdVar, hinVar, 15, null);
                cckVar.Z(P);
            }
            pjs pjsVar3 = (pjs) P;
            itr[] itrVarArr = new itr[1];
            ofi b3 = ofi.b(gztVar.e);
            if (b3 == null) {
                b3 = ofi.UNRECOGNIZED;
            }
            itrVarArr[0] = isk.e(b3, (isj) b2.e(irz.c));
            pjs pjsVar4 = pjsVar2;
            cblVar2 = b2;
            irz.a(302181, itrVarArr, ely.J(1358475573, new hda(pjsVar3, hinVar, gztVar, hrwVar, mfdVar, pkdVar2, pjsVar4, 1), b2), cblVar2, 390, 0);
        } else {
            cblVar2 = b2;
            cblVar2.r();
        }
        cei H = cblVar2.H();
        if (H != null) {
            H.c = new gmf(gztVar, hrwVar, mfdVar, pjsVar, pkdVar, hinVar, i, 4);
        }
    }

    public static void bE(final gzt gztVar, final hrw hrwVar, final mfd mfdVar, pkd pkdVar, cbl cblVar, int i) {
        int i2;
        final pkd pkdVar2;
        cbl cblVar2;
        int i3 = i & 6;
        cbl b2 = cblVar.b(1693289894);
        if (i3 == 0) {
            i2 = (true != b2.A(gztVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != ((i & 64) == 0 ? b2.A(hrwVar) : b2.C(hrwVar)) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != b2.C(mfdVar) ? 128 : 256;
        }
        if ((i & 3072) == 0) {
            pkdVar2 = pkdVar;
            i2 |= true != b2.C(pkdVar2) ? 1024 : 2048;
        } else {
            pkdVar2 = pkdVar;
        }
        if (b2.G((i2 & 1171) != 1170, i2 & 1)) {
            int i4 = i2 & 14;
            cck cckVar = (cck) b2;
            Object P = cckVar.P();
            if (i4 == 4 || P == cbk.a) {
                P = new gvb(gztVar, 15);
                cckVar.Z(P);
            }
            final avh b3 = avj.b(0, (pjs) P, b2, 3);
            Object P2 = cckVar.P();
            Object obj = cbk.a;
            if (P2 == obj) {
                P2 = ccf.a(pit.a, b2);
                cckVar.Z(P2);
            }
            final poy poyVar = (poy) P2;
            float bI = ((drp) b2.e(dgv.f)).bI((int) (((dhx) b2.e(dgv.q)).a() >> 32));
            float f = true != hbu.e(b2) ? 62.0f : 45.0f;
            float f2 = bI - ((f + f) + 0.0f);
            cnh cnhVar = cng.k;
            cns cnsVar = cnv.e;
            czh a2 = aly.a(alj.c, cnhVar, b2, 48);
            int f3 = a.f(cckVar.z);
            cjx ad = cckVar.ad();
            cnv l = pr.l(b2, cnsVar);
            pjs pjsVar = dbp.a;
            b2.u();
            if (cckVar.y) {
                b2.i(pjsVar);
            } else {
                b2.w();
            }
            final float f4 = f2 + 0.0f;
            cft.b(b2, a2, dbp.e);
            cft.b(b2, ad, dbp.d);
            cft.b(b2, Integer.valueOf(f3), dbp.f);
            cft.a(b2, dbp.g);
            cft.b(b2, l, dbp.c);
            aum aumVar = new aum(f4);
            anv s = akt.s(f, 2);
            cnv e2 = dge.e(aoj.n(cnsVar), "carousel");
            Object P3 = cckVar.P();
            if (i4 == 4 || P3 == obj) {
                P3 = new has(gztVar, 9);
                cckVar.Z(P3);
            }
            zj.ac(b3, djq.b(e2, false, (pkd) P3), s, aumVar, 0.0f, null, null, false, null, null, null, null, null, ely.J(1048023676, new pkj() { // from class: hcd
                @Override // defpackage.pkj
                public final Object a(Object obj2, Object obj3, Object obj4, Object obj5) {
                    int intValue = ((Integer) obj3).intValue();
                    cbl cblVar3 = (cbl) obj4;
                    int intValue2 = ((Integer) obj5).intValue();
                    ((auy) obj2).getClass();
                    if ((intValue2 & 48) == 0) {
                        intValue2 |= true != cblVar3.y(intValue) ? 16 : 32;
                    }
                    if (cblVar3.G((intValue2 & 145) != 144, intValue2 & 1)) {
                        avh avhVar = b3;
                        float f5 = f4;
                        cnv b4 = aoj.b(aoj.i(cnv.e, f5), 476.0f);
                        boolean A = cblVar3.A(avhVar);
                        int i5 = intValue2 & 112;
                        boolean z = i5 == 32;
                        boolean x = A | z | cblVar3.x(f5);
                        Object f6 = cblVar3.f();
                        int i6 = 2;
                        if (x || f6 == cbk.a) {
                            f6 = new gvw(avhVar, intValue, f5, i6);
                            cblVar3.v(f6);
                        }
                        Object obj6 = poyVar;
                        cnv c2 = crm.c(b4, (pkd) f6);
                        boolean z2 = intValue != avhVar.f();
                        boolean C = cblVar3.C(obj6) | cblVar3.A(avhVar);
                        Object f7 = cblVar3.f();
                        if ((C | z) || f7 == cbk.a) {
                            f7 = new gvu(obj6, avhVar, intValue, i6);
                            cblVar3.v(f7);
                        }
                        pkd pkdVar3 = pkdVar2;
                        hob.bF(c2, intValue, z2, gztVar, hrwVar, mfdVar, (pjs) f7, pkdVar3, cblVar3, i5);
                    } else {
                        cblVar3.r();
                    }
                    return pgt.a;
                }
            }, b2), b2, 0, 196608, 32752);
            ely.af(aoj.b(cnsVar, 16.0f), b2);
            cblVar2 = b2;
            aB(b3, null, 0, 0L, 0L, false, cblVar2, 0);
            cckVar.U(true);
        } else {
            cblVar2 = b2;
            cblVar2.r();
        }
        cei H = cblVar2.H();
        if (H != null) {
            H.c = new dsq(gztVar, hrwVar, mfdVar, pkdVar, i, 11);
        }
    }

    public static void bF(final cnv cnvVar, final int i, final boolean z, final gzt gztVar, final hrw hrwVar, final mfd mfdVar, final pjs pjsVar, pkd pkdVar, cbl cblVar, int i2) {
        int i3;
        pkd pkdVar2;
        cbl cblVar2;
        int i4 = i2 & 6;
        cbl b2 = cblVar.b(407232563);
        if (i4 == 0) {
            i3 = (true != b2.A(cnvVar) ? 2 : 4) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= true != b2.y(i) ? 16 : 32;
        }
        if ((i2 & 384) == 0) {
            i3 |= true != b2.B(z) ? 128 : 256;
        }
        if ((i2 & 3072) == 0) {
            i3 |= true != b2.A(gztVar) ? 1024 : 2048;
        }
        if ((i2 & 24576) == 0) {
            i3 |= true != ((32768 & i2) == 0 ? b2.A(hrwVar) : b2.C(hrwVar)) ? 8192 : 16384;
        }
        if ((196608 & i2) == 0) {
            i3 |= true != b2.C(mfdVar) ? 65536 : 131072;
        }
        if ((1572864 & i2) == 0) {
            i3 |= true != b2.C(pjsVar) ? 524288 : 1048576;
        }
        if ((12582912 & i2) == 0) {
            pkdVar2 = pkdVar;
            i3 |= true != b2.C(pkdVar2) ? 4194304 : 8388608;
        } else {
            pkdVar2 = pkdVar;
        }
        if (b2.G((4793491 & i3) != 4793490, i3 & 1)) {
            itr[] itrVarArr = new itr[1];
            ofi b3 = ofi.b(((gzr) gztVar.c.get(i)).e);
            if (b3 == null) {
                b3 = ofi.UNRECOGNIZED;
            }
            if (b3 == ofi.CATEGORY_UNSPECIFIED) {
                b3 = null;
            }
            if (b3 == null && (b3 = ofi.b(gztVar.e)) == null) {
                b3 = ofi.UNRECOGNIZED;
            }
            itrVarArr[0] = isk.e(b3, (isj) b2.e(irz.c));
            final pkd pkdVar3 = pkdVar2;
            cblVar2 = b2;
            irz.a(315859, itrVarArr, ely.J(1476293657, new pkh() { // from class: hce
                @Override // defpackage.pkh
                public final Object a(Object obj, Object obj2) {
                    cnv D;
                    cbl cblVar3 = (cbl) obj;
                    int intValue = ((Integer) obj2).intValue();
                    int i5 = intValue & 3;
                    if (cblVar3.G(i5 != 2, intValue & 1)) {
                        final int i6 = i;
                        gzt gztVar2 = gzt.this;
                        gzr gzrVar = (gzr) gztVar2.c.get(i6);
                        String str = gzrVar.c;
                        if (str.length() == 0) {
                            str = gzrVar.d;
                        }
                        String str2 = str;
                        Object obj3 = pkdVar3;
                        str2.getClass();
                        final String e2 = dgg.e(R.string.page_indicator_dot_content_description, new Object[]{Integer.valueOf(i6 + 1), Integer.valueOf(gztVar2.c.size())}, cblVar3);
                        boolean A = cblVar3.A(obj3) | cblVar3.A(gzrVar);
                        Object f = cblVar3.f();
                        byte[] bArr = null;
                        if (A || f == cbk.a) {
                            f = new gxw(obj3, gzrVar, 12, bArr);
                            cblVar3.v(f);
                        }
                        Object obj4 = pjsVar;
                        final pjs b4 = irz.b(null, (pjs) f, cblVar3, 1);
                        boolean A2 = cblVar3.A(obj4);
                        Object f2 = cblVar3.f();
                        if (A2 || f2 == cbk.a) {
                            f2 = new gvb(obj4, 16);
                            cblVar3.v(f2);
                        }
                        final mfd mfdVar2 = mfdVar;
                        Object obj5 = f2;
                        final boolean z2 = z;
                        pjs b5 = irz.b(null, (pjs) obj5, cblVar3, 1);
                        if (z2) {
                            cblVar3.t(-200316954);
                            cns cnsVar = cnv.e;
                            boolean C = cblVar3.C(mfdVar2) | cblVar3.A(b5);
                            Object f3 = cblVar3.f();
                            if (C || f3 == cbk.a) {
                                f3 = new hcg(mfdVar2, b5, 0);
                                cblVar3.v(f3);
                            }
                            D = cxb.a(cnsVar, b5, (PointerInputEventHandler) f3);
                            cblVar3.n();
                        } else {
                            cblVar3.t(-200021214);
                            cns cnsVar2 = cnv.e;
                            Object f4 = cblVar3.f();
                            Object obj6 = cbk.a;
                            if (f4 == obj6) {
                                f4 = new lv((byte[]) null, (byte[]) null);
                                cblVar3.v(f4);
                            }
                            lv lvVar = (lv) f4;
                            boolean C2 = cblVar3.C(mfdVar2) | cblVar3.A(b4);
                            Object f5 = cblVar3.f();
                            if (C2 || f5 == obj6) {
                                f5 = new gxw(mfdVar2, b4, 13);
                                cblVar3.v(f5);
                            }
                            D = zj.D(cnsVar2, lvVar, null, true, null, null, (pjs) f5);
                            cblVar3.n();
                        }
                        cnv a2 = cnvVar.a(D);
                        boolean y = cblVar3.y(i6) | cblVar3.A(e2) | cblVar3.B(z2) | cblVar3.C(mfdVar2) | cblVar3.A(b4);
                        Object f6 = cblVar3.f();
                        if (y || f6 == cbk.a) {
                            Object obj7 = new pkd() { // from class: hcf
                                @Override // defpackage.pkd
                                public final Object a(Object obj8) {
                                    djz djzVar = (djz) obj8;
                                    djzVar.getClass();
                                    dgk.k(djzVar, new dje(0, i6));
                                    dgk.r(djzVar, e2);
                                    if (z2) {
                                        dgk.h(djzVar, null, new gxw(mfdVar2, b4, 11));
                                    }
                                    return pgt.a;
                                }
                            };
                            cblVar3.v(obj7);
                            f6 = obj7;
                        }
                        cnv b6 = djq.b(a2, true, (pkd) f6);
                        czh b7 = alq.b(cng.a, false);
                        int f7 = a.f(cblVar3.a());
                        cjx L = cblVar3.L();
                        cnv l = pr.l(cblVar3, b6);
                        pjs pjsVar2 = dbp.a;
                        cblVar3.K();
                        cblVar3.u();
                        if (cblVar3.E()) {
                            cblVar3.i(pjsVar2);
                        } else {
                            cblVar3.w();
                        }
                        hrw hrwVar2 = hrwVar;
                        cft.b(cblVar3, b7, dbp.e);
                        cft.b(cblVar3, L, dbp.d);
                        cft.b(cblVar3, Integer.valueOf(f7), dbp.f);
                        cft.a(cblVar3, dbp.g);
                        cft.b(cblVar3, l, dbp.c);
                        String str3 = gzrVar.g;
                        str3.getClass();
                        cts n = hrwVar2.n(str3, false, gztVar2.d);
                        boolean A3 = cblVar3.A(obj3) | cblVar3.A(gzrVar);
                        Object f8 = cblVar3.f();
                        if (A3 || f8 == cbk.a) {
                            f8 = new gxw(obj3, gzrVar, 14, null);
                            cblVar3.v(f8);
                        }
                        hbu.d(str2, n, i6, mfdVar2, (pjs) f8, aoj.m(cnv.e), cblVar3, 196608, 64);
                        cblVar3.m();
                    } else {
                        cblVar3.r();
                    }
                    return pgt.a;
                }
            }, b2), cblVar2, 390, 0);
        } else {
            cblVar2 = b2;
            cblVar2.r();
        }
        cei H = cblVar2.H();
        if (H != null) {
            H.c = new hev(cnvVar, i, z, gztVar, hrwVar, mfdVar, pjsVar, pkdVar, i2, 1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:154:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x02f7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void bG(final int i, final int i2, final avh avhVar, final pjs pjsVar, final hbx hbxVar, final hrw hrwVar, final mfd mfdVar, final boolean z, final boolean z2, final ham hamVar, final float f, final float f2, final float f3, final float f4, final cpz cpzVar, final cpz cpzVar2, final cpz cpzVar3, final pkd pkdVar, cbl cblVar, final int i3, final int i4) {
        int i5;
        int i6;
        mfd mfdVar2;
        int i7;
        int i8;
        boolean z3;
        boolean z4;
        int i9;
        int i10;
        boolean z5;
        cpz cpzVar4;
        cpz cpzVar5;
        cbl cblVar2;
        cbl cblVar3;
        poy poyVar;
        int i11;
        cnv e2;
        boolean z6;
        haf hafVar;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        Object P;
        boolean C;
        Object P2;
        int i12 = i3 & 6;
        cbl b2 = cblVar.b(1372982386);
        if (i12 == 0) {
            i5 = (true != b2.y(i) ? 2 : 4) | i3;
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= true != b2.y(i2) ? 16 : 32;
        }
        if ((i3 & 384) == 0) {
            i5 |= true != b2.A(avhVar) ? 128 : 256;
        }
        if ((i3 & 3072) == 0) {
            i5 |= true != b2.C(pjsVar) ? 1024 : 2048;
        }
        if ((i3 & 24576) == 0) {
            i5 |= true != ((32768 & i3) == 0 ? b2.A(hbxVar) : b2.C(hbxVar)) ? 8192 : 16384;
        }
        if ((i3 & 196608) == 0) {
            i6 = 196608;
            i5 |= true != ((262144 & i3) == 0 ? b2.A(hrwVar) : b2.C(hrwVar)) ? 65536 : 131072;
        } else {
            i6 = 196608;
        }
        if ((i3 & 1572864) == 0) {
            mfdVar2 = mfdVar;
            i7 = 1572864;
            i5 |= true != b2.C(mfdVar2) ? 524288 : 1048576;
        } else {
            mfdVar2 = mfdVar;
            i7 = 1572864;
        }
        if ((i3 & 12582912) == 0) {
            i8 = 12582912;
            z3 = true;
            i5 |= true != b2.B(z) ? 4194304 : 8388608;
        } else {
            i8 = 12582912;
            z3 = true;
        }
        if ((100663296 & i3) == 0) {
            i5 |= z3 != b2.B(z2) ? 33554432 : 67108864;
        }
        if ((805306368 & i3) == 0) {
            i5 |= true != ((1073741824 & i3) == 0 ? b2.A(hamVar) : b2.C(hamVar)) ? 268435456 : 536870912;
        }
        int i13 = i5;
        if ((i4 & 6) == 0) {
            z4 = true;
            i9 = (true != b2.x(f) ? 2 : 4) | i4;
        } else {
            z4 = true;
            i9 = i4;
        }
        if ((i4 & 48) == 0) {
            i9 |= z4 != b2.x(f2) ? 16 : 32;
        }
        if ((i4 & 384) == 0) {
            int i14 = i9;
            z5 = true;
            i10 = i14 | (true != b2.x(f3) ? 128 : 256);
        } else {
            i10 = i9;
            z5 = true;
        }
        if ((i4 & 3072) == 0) {
            i10 |= z5 != b2.x(f4) ? 1024 : 2048;
        }
        if ((i4 & 24576) == 0) {
            i10 |= z5 != b2.A(cpzVar) ? 8192 : 16384;
        }
        if ((i4 & i6) == 0) {
            cpzVar4 = cpzVar2;
            i10 |= z5 != b2.A(cpzVar4) ? 65536 : 131072;
        } else {
            cpzVar4 = cpzVar2;
        }
        if ((i4 & i7) == 0) {
            cpzVar5 = cpzVar3;
            i10 |= z5 == b2.A(cpzVar5) ? 1048576 : 524288;
        } else {
            cpzVar5 = cpzVar3;
        }
        if ((i4 & i8) == 0) {
            i10 |= z5 != b2.C(pkdVar) ? 4194304 : 8388608;
        }
        if (b2.G(((i13 & 306783379) == 306783378 && (i10 & 4793491) == 4793490) ? false : true, i13 & 1)) {
            cck cckVar = (cck) b2;
            Object P3 = cckVar.P();
            Object obj = cbk.a;
            if (P3 == obj) {
                P3 = ccf.a(pit.a, b2);
                cckVar.Z(P3);
            }
            poy poyVar2 = (poy) P3;
            String e3 = dgg.e(R.string.page_indicator_dot_content_description, new Object[]{Integer.valueOf(i2 + 1), Integer.valueOf(hamVar.c())}, b2);
            cns cnsVar = cnv.e;
            if (z2 || !hamVar.h()) {
                cnv p = px.p(px.o(cnsVar, cpzVar), new bor(hamVar, cpzVar4, cpzVar5, 16));
                cpz cpzVar6 = cpzVar4;
                cblVar3 = b2;
                mfd mfdVar3 = mfdVar2;
                poyVar = poyVar2;
                i11 = 3;
                e2 = dge.e(djq.b(ckl.n(p, new hba(hamVar, cpzVar5, mfdVar3, cpzVar6, poyVar, avhVar, cpzVar)), true, new boj(i2, e3, i11)), "hero_carousel_current_card");
            } else {
                e2 = djq.b(px.p(cnsVar, new hai(7)), false, new hai(8));
                cblVar3 = b2;
                poyVar = poyVar2;
                i11 = 3;
            }
            cnv cnvVar = e2;
            int i15 = i10;
            cblVar2 = cblVar3;
            cnv c2 = crm.c(aoj.e(cnsVar, f), new pkd() { // from class: haq
                @Override // defpackage.pkd
                public final Object a(Object obj2) {
                    crx crxVar = (crx) obj2;
                    crxVar.getClass();
                    float f5 = (r0.f() - i) + avh.this.c() + ((Number) pjsVar.a()).floatValue();
                    float o = pkv.o(Math.abs(f5), 1.5f);
                    float p2 = 1.0f - pkv.p(o, 0.0f, 1.0f);
                    boolean z11 = z;
                    float f6 = ((1.0f - p2) * (z11 ? 0.86f : 0.82f)) + p2;
                    float f7 = f3;
                    float f8 = f2;
                    float f9 = f;
                    float bf = hob.bf(f5, z11);
                    crxVar.C(Math.signum(f5) * ((((1.0f - f6) * ((f9 * crxVar.a()) / 2.0f)) + (o * (f8 * crxVar.a()))) - (pkv.n(1.0f - Math.abs((o + o) - 1.0f), 0.0f) * (f7 * crxVar.a()))));
                    crxVar.w(f6);
                    crxVar.x(f6);
                    crxVar.v(bf);
                    return pgt.a;
                }
            });
            czh b3 = alq.b(cng.e, false);
            int f5 = a.f(cckVar.z);
            cjx ad = cckVar.ad();
            cnv l = pr.l(cblVar2, c2);
            pjs pjsVar2 = dbp.a;
            cblVar2.u();
            if (cckVar.y) {
                cblVar2.i(pjsVar2);
            } else {
                cblVar2.w();
            }
            cft.b(cblVar2, b3, dbp.e);
            cft.b(cblVar2, ad, dbp.d);
            cft.b(cblVar2, Integer.valueOf(f5), dbp.f);
            cft.a(cblVar2, dbp.g);
            cft.b(cblVar2, l, dbp.c);
            int i16 = i % 3;
            if (i16 == 0) {
                z6 = true;
            } else {
                z6 = true;
                if ((((i ^ 3) >> 31) | 1) <= 0) {
                    i16 += 3;
                }
                if (i16 != 0) {
                    hafVar = i16 != 1 ? hac.a : had.a;
                    haf hafVar2 = hafVar;
                    z7 = (i13 & 896) != 256 ? z6 : false;
                    z8 = (i13 & 14) != 4 ? z6 : false;
                    z9 = (i13 & 7168) != 2048 ? z6 : false;
                    z10 = (29360128 & i13) != 8388608;
                    P = cckVar.P();
                    if (!(z7 | z8 | z9 | z10) || P == obj) {
                        P = new pjs() { // from class: hat
                            @Override // defpackage.pjs
                            public final Object a() {
                                return Float.valueOf(hob.bf((r0.f() - i) + avh.this.c() + ((Number) pjsVar.a()).floatValue(), z));
                            }
                        };
                        cckVar.Z(P);
                    }
                    pjs pjsVar3 = (pjs) P;
                    C = ((234881024 & i13) != 67108864) | ((29360128 & i15) != 8388608) | ((i13 & 112) != 32) | cblVar2.C(poyVar);
                    P2 = cckVar.P();
                    if (!(C | z10 | z7 | z8) || P2 == obj) {
                        final poy poyVar3 = poyVar;
                        P2 = new pjs() { // from class: hau
                            @Override // defpackage.pjs
                            public final Object a() {
                                if (z2) {
                                    pkdVar.a(Integer.valueOf(i2));
                                } else {
                                    int i17 = i;
                                    avh avhVar2 = avhVar;
                                    pla.j(poyVar3, null, 0, new hax(z, avhVar2, i17, null), 3);
                                }
                                return pgt.a;
                            }
                        };
                        cckVar.Z(P2);
                    }
                    hbm.c(hbxVar, hrwVar, hafVar2, f4, f, mfdVar, pjsVar3, (pjs) P2, cnvVar, cblVar2, ((i13 >> 12) & 126) | 512 | (i15 & 7168) | ((i15 << 12) & 57344) | ((i13 >> 3) & 458752));
                    cckVar.U(true);
                }
            }
            hafVar = hae.a;
            haf hafVar22 = hafVar;
            if ((i13 & 896) != 256) {
            }
            if ((i13 & 14) != 4) {
            }
            if ((i13 & 7168) != 2048) {
            }
            if ((29360128 & i13) != 8388608) {
            }
            P = cckVar.P();
            if (!(z7 | z8 | z9 | z10)) {
            }
            P = new pjs() { // from class: hat
                @Override // defpackage.pjs
                public final Object a() {
                    return Float.valueOf(hob.bf((r0.f() - i) + avh.this.c() + ((Number) pjsVar.a()).floatValue(), z));
                }
            };
            cckVar.Z(P);
            pjs pjsVar32 = (pjs) P;
            C = ((234881024 & i13) != 67108864) | ((29360128 & i15) != 8388608) | ((i13 & 112) != 32) | cblVar2.C(poyVar);
            P2 = cckVar.P();
            if (!(C | z10 | z7 | z8)) {
            }
            final poy poyVar32 = poyVar;
            P2 = new pjs() { // from class: hau
                @Override // defpackage.pjs
                public final Object a() {
                    if (z2) {
                        pkdVar.a(Integer.valueOf(i2));
                    } else {
                        int i17 = i;
                        avh avhVar2 = avhVar;
                        pla.j(poyVar32, null, 0, new hax(z, avhVar2, i17, null), 3);
                    }
                    return pgt.a;
                }
            };
            cckVar.Z(P2);
            hbm.c(hbxVar, hrwVar, hafVar22, f4, f, mfdVar, pjsVar32, (pjs) P2, cnvVar, cblVar2, ((i13 >> 12) & 126) | 512 | (i15 & 7168) | ((i15 << 12) & 57344) | ((i13 >> 3) & 458752));
            cckVar.U(true);
        } else {
            cblVar2 = b2;
            cblVar2.r();
        }
        cei H = cblVar2.H();
        if (H != null) {
            H.c = new pkh() { // from class: hav
                @Override // defpackage.pkh
                public final Object a(Object obj2, Object obj3) {
                    ((Integer) obj3).intValue();
                    int i17 = i;
                    int i18 = i2;
                    avh avhVar2 = avhVar;
                    pjs pjsVar4 = pjsVar;
                    hbx hbxVar2 = hbxVar;
                    hrw hrwVar2 = hrwVar;
                    mfd mfdVar4 = mfdVar;
                    boolean z11 = z;
                    boolean z12 = z2;
                    ham hamVar2 = hamVar;
                    float f6 = f;
                    float f7 = f2;
                    float f8 = f3;
                    float f9 = f4;
                    int i19 = i3;
                    cpz cpzVar7 = cpzVar;
                    int i20 = i4;
                    int i21 = i19 | 1;
                    int i22 = i20 & 306783378;
                    int i23 = i21 & 306783378;
                    int i24 = i23 << 1;
                    cpz cpzVar8 = cpzVar3;
                    int i25 = i20 & 613566756;
                    int i26 = i21 & 613566756;
                    pkd pkdVar2 = pkdVar;
                    hob.bG(i17, i18, avhVar2, pjsVar4, hbxVar2, hrwVar2, mfdVar4, z11, z12, hamVar2, f6, f7, f8, f9, cpzVar7, cpzVar2, cpzVar8, pkdVar2, (cbl) obj2, (i21 & (-920350135)) | i23 | (i26 >> 1) | (i24 & i26), (i20 & (-920350135)) | i22 | (i25 >> 1) | ((i22 << 1) & i25));
                    return pgt.a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:59:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00ff  */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v63 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void bH(final List list, final hrw hrwVar, final mfd mfdVar, cnv cnvVar, final pkd pkdVar, cbl cblVar, int i) {
        int i2;
        cnv cnvVar2;
        cbl cblVar2;
        ?? r1;
        boolean B;
        cck cckVar;
        Object P;
        final ham hamVar;
        boolean C;
        Object P2;
        Object P3;
        Object obj;
        Object P4;
        Object P5;
        list.getClass();
        pkdVar.getClass();
        cbl b2 = cblVar.b(852323661);
        if ((i & 6) == 0) {
            i2 = (true != ((i & 8) == 0 ? b2.A(list) : b2.C(list)) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != ((i & 64) == 0 ? b2.A(hrwVar) : b2.C(hrwVar)) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != b2.C(mfdVar) ? 128 : 256;
        }
        if ((i & 3072) == 0) {
            cnvVar2 = cnvVar;
            i2 |= true != b2.A(cnvVar2) ? 1024 : 2048;
        } else {
            cnvVar2 = cnvVar;
        }
        if ((i & 24576) == 0) {
            i2 |= true != b2.C(pkdVar) ? 8192 : 16384;
        }
        if (b2.G((i2 & 9363) != 9362, i2 & 1)) {
            if (him.c(b2)) {
                b2.t(1625712116);
                boolean d2 = him.d(b2);
                cck cckVar2 = (cck) b2;
                cckVar2.U(false);
                if (!d2) {
                    b2.t(1625713038);
                    boolean z = !him.a(b2);
                    cckVar2.U(false);
                    r1 = z;
                    B = b2.B(r1) | b2.y(list.size());
                    cckVar = (cck) b2;
                    P = cckVar.P();
                    if (!B || P == cbk.a) {
                        P = list.size() <= 1 ? new hal(list.size(), 2 >>> r1) : new hak(list.size());
                        cckVar.Z(P);
                    }
                    hamVar = (ham) P;
                    cckVar.X(-1255690642, Boolean.valueOf((boolean) r1), 0, null);
                    int d3 = hamVar.d();
                    C = b2.C(hamVar);
                    P2 = cckVar.P();
                    if (!C || P2 == cbk.a) {
                        P2 = new gvb(hamVar, 11);
                        cckVar.Z(P2);
                    }
                    final avh b3 = avj.b(d3, (pjs) P2, b2, 2);
                    cckVar.U(false);
                    float o = ((Configuration) b2.e(dfq.a)).fontScale > 1.0f ? 1.0f + ((pkv.o(r2, 2.0f) - 1.0f) * 0.2f) : 1.0f;
                    cnv e2 = dge.e(aoj.n(cnvVar2), "carousel");
                    czh a2 = aly.a(alj.c, cng.j, b2, 0);
                    int f = a.f(cckVar.z);
                    cjx ad = cckVar.ad();
                    cnv l = pr.l(b2, e2);
                    pjs pjsVar = dbp.a;
                    b2.u();
                    final boolean z2 = r1;
                    if (cckVar.y) {
                        b2.w();
                    } else {
                        b2.i(pjsVar);
                    }
                    pkh pkhVar = dbp.e;
                    cft.b(b2, a2, pkhVar);
                    pkh pkhVar2 = dbp.d;
                    cft.b(b2, ad, pkhVar2);
                    Integer valueOf = Integer.valueOf(f);
                    pkh pkhVar3 = dbp.f;
                    cft.b(b2, valueOf, pkhVar3);
                    pkd pkdVar2 = dbp.g;
                    cft.a(b2, pkdVar2);
                    pkh pkhVar4 = dbp.c;
                    cft.b(b2, l, pkhVar4);
                    cns cnsVar = cnv.e;
                    final float f2 = (280.0f * o) + 0.0f;
                    cnv b4 = aoj.b(aoj.n(cnsVar), f2);
                    final float f3 = o;
                    czh b5 = alq.b(cng.e, false);
                    int f4 = a.f(cckVar.z);
                    cjx ad2 = cckVar.ad();
                    cnv l2 = pr.l(b2, b4);
                    b2.u();
                    if (cckVar.y) {
                        b2.w();
                    } else {
                        b2.i(pjsVar);
                    }
                    cft.b(b2, b5, pkhVar);
                    cft.b(b2, ad2, pkhVar2);
                    cft.b(b2, Integer.valueOf(f4), pkhVar3);
                    cft.a(b2, pkdVar2);
                    cft.b(b2, l2, pkhVar4);
                    bk((f3 * 684.0f) + 0.0f, b2, 0);
                    P3 = cckVar.P();
                    obj = cbk.a;
                    if (P3 == obj) {
                        P3 = new cpz();
                        cckVar.Z(P3);
                    }
                    final cpz cpzVar = (cpz) P3;
                    P4 = cckVar.P();
                    if (P4 == obj) {
                        P4 = new cpz();
                        cckVar.Z(P4);
                    }
                    final cpz cpzVar2 = (cpz) P4;
                    P5 = cckVar.P();
                    if (P5 == obj) {
                        P5 = new cpz();
                        cckVar.Z(P5);
                    }
                    final float f5 = (f3 * 20.0f) + 0.0f;
                    final float f6 = (16.0f * f3) + 0.0f;
                    final cpz cpzVar3 = (cpz) P5;
                    akt.g(px.p(aoj.n(cnsVar), new gku(hamVar, cpzVar, cpzVar3, cpzVar2, 3)).a(acp.a), null, ely.J(-875730117, new pki() { // from class: han
                        @Override // defpackage.pki
                        public final Object a(Object obj2, Object obj3, Object obj4) {
                            ajk ajkVar;
                            final cpz cpzVar4;
                            avh avhVar;
                            alx alxVar = (alx) obj2;
                            cbl cblVar3 = (cbl) obj3;
                            int intValue = ((Integer) obj4).intValue();
                            alxVar.getClass();
                            if ((intValue & 6) == 0) {
                                intValue |= true != cblVar3.A(alxVar) ? 2 : 4;
                            }
                            int i3 = intValue;
                            if (cblVar3.G((i3 & 19) != 18, i3 & 1)) {
                                final float f7 = f2;
                                final ham hamVar2 = ham.this;
                                float a3 = hamVar2.a(alxVar.c());
                                final float f8 = ((drs) pfy.N(new drs(f7), new drs(a3))).a;
                                float f9 = a3 - f8;
                                float bK = ((drp) cblVar3.e(dgv.f)).bK(180.0f);
                                Object f10 = cblVar3.f();
                                Object obj5 = cbk.a;
                                if (f10 == obj5) {
                                    f10 = ccf.a(pit.a, cblVar3);
                                    cblVar3.v(f10);
                                }
                                poy poyVar = (poy) f10;
                                Object f11 = cblVar3.f();
                                if (f11 == obj5) {
                                    f11 = hob.bg();
                                    cblVar3.v(f11);
                                }
                                avh avhVar2 = b3;
                                yy yyVar = (yy) f11;
                                boolean A = cblVar3.A(avhVar2) | cblVar3.A(poyVar) | cblVar3.A(yyVar);
                                Object f12 = cblVar3.f();
                                if (A || f12 == obj5) {
                                    f12 = new hbd(avhVar2, poyVar, yyVar);
                                    cblVar3.v(f12);
                                }
                                final boolean z3 = z2;
                                final hbd hbdVar = (hbd) f12;
                                if (z3) {
                                    cblVar3.t(-1243741954);
                                    ajkVar = zj.ad(avhVar2, cblVar3, 196608);
                                    cblVar3.n();
                                } else {
                                    cblVar3.t(-1243652705);
                                    boolean A2 = cblVar3.A(avhVar2) | cblVar3.x(bK) | cblVar3.A(yyVar) | cblVar3.A(hbdVar);
                                    Object f13 = cblVar3.f();
                                    if (A2 || f13 == obj5) {
                                        f13 = new hbe(avhVar2, bK, yyVar, new gvb(hbdVar, 10));
                                        cblVar3.v(f13);
                                    }
                                    ajkVar = (hbe) f13;
                                    cblVar3.n();
                                }
                                ajk ajkVar2 = ajkVar;
                                final mfd mfdVar2 = mfdVar;
                                cpz cpzVar5 = cpzVar3;
                                final cpz cpzVar6 = cpzVar;
                                if (hamVar2.h()) {
                                    cblVar3.t(-1243186465);
                                    avhVar = avhVar2;
                                    hob.bi(alxVar, avhVar, cpzVar6, cpzVar5, mfdVar2, cblVar3, (i3 & 14) | 3456);
                                    cpzVar4 = cpzVar5;
                                    cblVar3 = cblVar3;
                                    cblVar3.n();
                                } else {
                                    cpzVar4 = cpzVar5;
                                    avhVar = avhVar2;
                                    cblVar3.t(-1242932761);
                                    cblVar3.n();
                                }
                                aum aumVar = new aum(f8);
                                anv s = akt.s(pkv.n(((f9 + 0.0f) / 2.0f) + 0.0f, 0.0f), 2);
                                cnv f14 = hamVar2.f(aoj.b(aoj.n(cnv.e), f7));
                                if (!z3) {
                                    f14 = ckl.l(f14, hbdVar.f, null);
                                }
                                boolean C2 = cblVar3.C(hamVar2);
                                Object f15 = cblVar3.f();
                                if (C2 || f15 == obj5) {
                                    f15 = new has(hamVar2, 2);
                                    cblVar3.v(f15);
                                }
                                final pkd pkdVar3 = pkdVar;
                                final float f16 = f3;
                                final float f17 = f5;
                                final float f18 = f6;
                                final hrw hrwVar2 = hrwVar;
                                final List list2 = list;
                                final cpz cpzVar7 = cpzVar2;
                                final avh avhVar3 = avhVar;
                                cbl cblVar4 = cblVar3;
                                zj.ac(avhVar, djq.b(f14, false, (pkd) f15), s, aumVar, 0.0f, null, ajkVar2, false, null, null, null, null, null, ely.J(-2138305829, new pkj() { // from class: haw
                                    @Override // defpackage.pkj
                                    public final Object a(Object obj6, Object obj7, Object obj8, Object obj9) {
                                        int intValue2 = ((Integer) obj7).intValue();
                                        cbl cblVar5 = (cbl) obj8;
                                        int intValue3 = ((Integer) obj9).intValue();
                                        ((auy) obj6).getClass();
                                        if ((intValue3 & 48) == 0) {
                                            intValue3 |= true != cblVar5.y(intValue2) ? 16 : 32;
                                        }
                                        if (cblVar5.G((intValue3 & 145) != 144, intValue3 & 1)) {
                                            float f19 = f7;
                                            float f20 = f8;
                                            int i4 = intValue3;
                                            avh avhVar4 = avhVar3;
                                            ham hamVar3 = ham.this;
                                            int b6 = hamVar3.b(intValue2);
                                            boolean z4 = intValue2 == avhVar4.f();
                                            cnv b7 = aoj.b(aoj.i(cnv.e, f20), f19);
                                            czh b8 = alq.b(cng.e, false);
                                            int f21 = a.f(cblVar5.a());
                                            cjx L = cblVar5.L();
                                            cnv l3 = pr.l(cblVar5, b7);
                                            pjs pjsVar2 = dbp.a;
                                            cblVar5.K();
                                            cblVar5.u();
                                            if (cblVar5.E()) {
                                                cblVar5.i(pjsVar2);
                                            } else {
                                                cblVar5.w();
                                            }
                                            final hbd hbdVar2 = hbdVar;
                                            final boolean z5 = z3;
                                            cft.b(cblVar5, b8, dbp.e);
                                            cft.b(cblVar5, L, dbp.d);
                                            cft.b(cblVar5, Integer.valueOf(f21), dbp.f);
                                            cft.a(cblVar5, dbp.g);
                                            cft.b(cblVar5, l3, dbp.c);
                                            boolean B2 = cblVar5.B(z5) | cblVar5.A(hbdVar2);
                                            Object f22 = cblVar5.f();
                                            if (B2 || f22 == cbk.a) {
                                                f22 = new pjs() { // from class: har
                                                    @Override // defpackage.pjs
                                                    public final Object a() {
                                                        return Float.valueOf(z5 ? 0.0f : hbdVar2.a());
                                                    }
                                                };
                                                cblVar5.v(f22);
                                            }
                                            pkd pkdVar4 = pkdVar3;
                                            cpz cpzVar8 = cpzVar7;
                                            cpz cpzVar9 = cpzVar6;
                                            cpz cpzVar10 = cpzVar4;
                                            float f23 = f16;
                                            float f24 = f17;
                                            float f25 = f18;
                                            hob.bG(intValue2, b6, avhVar4, (pjs) f22, (hbx) list2.get(b6), hrwVar2, mfdVar2, z5, z4, hamVar3, f19, f25, f24, f23, cpzVar10, cpzVar9, cpzVar8, pkdVar4, cblVar5, (i4 >> 3) & 14, 1794048);
                                            cblVar5.m();
                                        } else {
                                            cblVar5.r();
                                        }
                                        return pgt.a;
                                    }
                                }, cblVar3), cblVar4, 0, 196608, 32624);
                                if (hamVar2.h()) {
                                    cblVar4.t(-1240731172);
                                    hob.bj(alxVar, avhVar, cpzVar7, cpzVar4, mfdVar2, cblVar4, (i3 & 14) | 3456);
                                    cblVar4.n();
                                } else {
                                    cblVar4.t(-1240474585);
                                    cblVar4.n();
                                }
                            } else {
                                cblVar3.r();
                            }
                            return pgt.a;
                        }
                    }, b2), b2, 3072);
                    cckVar.U(true);
                    if (hamVar.c() <= 1) {
                        b2.t(704464129);
                        ely.af(aoj.b(cnsVar, 0.0f), b2);
                        cblVar2 = b2;
                        aH(aN(b3, hamVar.c(), b2, 0), amb.a(cnsVar, cng.k), 0L, 0L, hamVar.g(), cblVar2, 0, 12);
                        cckVar.U(false);
                    } else {
                        cblVar2 = b2;
                        cblVar2.t(704873515);
                        cckVar.U(false);
                    }
                    cckVar.U(true);
                }
            } else {
                b2.t(-1142530719);
                ((cck) b2).U(false);
            }
            b2.t(-1142502137);
            ((cck) b2).U(false);
            r1 = 0;
            B = b2.B(r1) | b2.y(list.size());
            cckVar = (cck) b2;
            P = cckVar.P();
            if (!B) {
            }
            P = list.size() <= 1 ? new hal(list.size(), 2 >>> r1) : new hak(list.size());
            cckVar.Z(P);
            hamVar = (ham) P;
            cckVar.X(-1255690642, Boolean.valueOf((boolean) r1), 0, null);
            int d32 = hamVar.d();
            C = b2.C(hamVar);
            P2 = cckVar.P();
            if (!C) {
            }
            P2 = new gvb(hamVar, 11);
            cckVar.Z(P2);
            final avh b32 = avj.b(d32, (pjs) P2, b2, 2);
            cckVar.U(false);
            if (((Configuration) b2.e(dfq.a)).fontScale > 1.0f) {
            }
            cnv e22 = dge.e(aoj.n(cnvVar2), "carousel");
            czh a22 = aly.a(alj.c, cng.j, b2, 0);
            int f7 = a.f(cckVar.z);
            cjx ad3 = cckVar.ad();
            cnv l3 = pr.l(b2, e22);
            pjs pjsVar2 = dbp.a;
            b2.u();
            final boolean z22 = r1;
            if (cckVar.y) {
            }
            pkh pkhVar5 = dbp.e;
            cft.b(b2, a22, pkhVar5);
            pkh pkhVar22 = dbp.d;
            cft.b(b2, ad3, pkhVar22);
            Integer valueOf2 = Integer.valueOf(f7);
            pkh pkhVar32 = dbp.f;
            cft.b(b2, valueOf2, pkhVar32);
            pkd pkdVar22 = dbp.g;
            cft.a(b2, pkdVar22);
            pkh pkhVar42 = dbp.c;
            cft.b(b2, l3, pkhVar42);
            cns cnsVar2 = cnv.e;
            final float f22 = (280.0f * o) + 0.0f;
            cnv b42 = aoj.b(aoj.n(cnsVar2), f22);
            final float f32 = o;
            czh b52 = alq.b(cng.e, false);
            int f42 = a.f(cckVar.z);
            cjx ad22 = cckVar.ad();
            cnv l22 = pr.l(b2, b42);
            b2.u();
            if (cckVar.y) {
            }
            cft.b(b2, b52, pkhVar5);
            cft.b(b2, ad22, pkhVar22);
            cft.b(b2, Integer.valueOf(f42), pkhVar32);
            cft.a(b2, pkdVar22);
            cft.b(b2, l22, pkhVar42);
            bk((f32 * 684.0f) + 0.0f, b2, 0);
            P3 = cckVar.P();
            obj = cbk.a;
            if (P3 == obj) {
            }
            final cpz cpzVar4 = (cpz) P3;
            P4 = cckVar.P();
            if (P4 == obj) {
            }
            final cpz cpzVar22 = (cpz) P4;
            P5 = cckVar.P();
            if (P5 == obj) {
            }
            final float f52 = (f32 * 20.0f) + 0.0f;
            final float f62 = (16.0f * f32) + 0.0f;
            final cpz cpzVar32 = (cpz) P5;
            akt.g(px.p(aoj.n(cnsVar2), new gku(hamVar, cpzVar4, cpzVar32, cpzVar22, 3)).a(acp.a), null, ely.J(-875730117, new pki() { // from class: han
                @Override // defpackage.pki
                public final Object a(Object obj2, Object obj3, Object obj4) {
                    ajk ajkVar;
                    final cpz cpzVar42;
                    avh avhVar;
                    alx alxVar = (alx) obj2;
                    cbl cblVar3 = (cbl) obj3;
                    int intValue = ((Integer) obj4).intValue();
                    alxVar.getClass();
                    if ((intValue & 6) == 0) {
                        intValue |= true != cblVar3.A(alxVar) ? 2 : 4;
                    }
                    int i3 = intValue;
                    if (cblVar3.G((i3 & 19) != 18, i3 & 1)) {
                        final float f72 = f22;
                        final ham hamVar2 = ham.this;
                        float a3 = hamVar2.a(alxVar.c());
                        final float f8 = ((drs) pfy.N(new drs(f72), new drs(a3))).a;
                        float f9 = a3 - f8;
                        float bK = ((drp) cblVar3.e(dgv.f)).bK(180.0f);
                        Object f10 = cblVar3.f();
                        Object obj5 = cbk.a;
                        if (f10 == obj5) {
                            f10 = ccf.a(pit.a, cblVar3);
                            cblVar3.v(f10);
                        }
                        poy poyVar = (poy) f10;
                        Object f11 = cblVar3.f();
                        if (f11 == obj5) {
                            f11 = hob.bg();
                            cblVar3.v(f11);
                        }
                        avh avhVar2 = b32;
                        yy yyVar = (yy) f11;
                        boolean A = cblVar3.A(avhVar2) | cblVar3.A(poyVar) | cblVar3.A(yyVar);
                        Object f12 = cblVar3.f();
                        if (A || f12 == obj5) {
                            f12 = new hbd(avhVar2, poyVar, yyVar);
                            cblVar3.v(f12);
                        }
                        final boolean z3 = z22;
                        final hbd hbdVar = (hbd) f12;
                        if (z3) {
                            cblVar3.t(-1243741954);
                            ajkVar = zj.ad(avhVar2, cblVar3, 196608);
                            cblVar3.n();
                        } else {
                            cblVar3.t(-1243652705);
                            boolean A2 = cblVar3.A(avhVar2) | cblVar3.x(bK) | cblVar3.A(yyVar) | cblVar3.A(hbdVar);
                            Object f13 = cblVar3.f();
                            if (A2 || f13 == obj5) {
                                f13 = new hbe(avhVar2, bK, yyVar, new gvb(hbdVar, 10));
                                cblVar3.v(f13);
                            }
                            ajkVar = (hbe) f13;
                            cblVar3.n();
                        }
                        ajk ajkVar2 = ajkVar;
                        final mfd mfdVar2 = mfdVar;
                        cpz cpzVar5 = cpzVar32;
                        final cpz cpzVar6 = cpzVar4;
                        if (hamVar2.h()) {
                            cblVar3.t(-1243186465);
                            avhVar = avhVar2;
                            hob.bi(alxVar, avhVar, cpzVar6, cpzVar5, mfdVar2, cblVar3, (i3 & 14) | 3456);
                            cpzVar42 = cpzVar5;
                            cblVar3 = cblVar3;
                            cblVar3.n();
                        } else {
                            cpzVar42 = cpzVar5;
                            avhVar = avhVar2;
                            cblVar3.t(-1242932761);
                            cblVar3.n();
                        }
                        aum aumVar = new aum(f8);
                        anv s = akt.s(pkv.n(((f9 + 0.0f) / 2.0f) + 0.0f, 0.0f), 2);
                        cnv f14 = hamVar2.f(aoj.b(aoj.n(cnv.e), f72));
                        if (!z3) {
                            f14 = ckl.l(f14, hbdVar.f, null);
                        }
                        boolean C2 = cblVar3.C(hamVar2);
                        Object f15 = cblVar3.f();
                        if (C2 || f15 == obj5) {
                            f15 = new has(hamVar2, 2);
                            cblVar3.v(f15);
                        }
                        final pkd pkdVar3 = pkdVar;
                        final float f16 = f32;
                        final float f17 = f52;
                        final float f18 = f62;
                        final hrw hrwVar2 = hrwVar;
                        final List list2 = list;
                        final cpz cpzVar7 = cpzVar22;
                        final avh avhVar3 = avhVar;
                        cbl cblVar4 = cblVar3;
                        zj.ac(avhVar, djq.b(f14, false, (pkd) f15), s, aumVar, 0.0f, null, ajkVar2, false, null, null, null, null, null, ely.J(-2138305829, new pkj() { // from class: haw
                            @Override // defpackage.pkj
                            public final Object a(Object obj6, Object obj7, Object obj8, Object obj9) {
                                int intValue2 = ((Integer) obj7).intValue();
                                cbl cblVar5 = (cbl) obj8;
                                int intValue3 = ((Integer) obj9).intValue();
                                ((auy) obj6).getClass();
                                if ((intValue3 & 48) == 0) {
                                    intValue3 |= true != cblVar5.y(intValue2) ? 16 : 32;
                                }
                                if (cblVar5.G((intValue3 & 145) != 144, intValue3 & 1)) {
                                    float f19 = f72;
                                    float f20 = f8;
                                    int i4 = intValue3;
                                    avh avhVar4 = avhVar3;
                                    ham hamVar3 = ham.this;
                                    int b6 = hamVar3.b(intValue2);
                                    boolean z4 = intValue2 == avhVar4.f();
                                    cnv b7 = aoj.b(aoj.i(cnv.e, f20), f19);
                                    czh b8 = alq.b(cng.e, false);
                                    int f21 = a.f(cblVar5.a());
                                    cjx L = cblVar5.L();
                                    cnv l32 = pr.l(cblVar5, b7);
                                    pjs pjsVar22 = dbp.a;
                                    cblVar5.K();
                                    cblVar5.u();
                                    if (cblVar5.E()) {
                                        cblVar5.i(pjsVar22);
                                    } else {
                                        cblVar5.w();
                                    }
                                    final hbd hbdVar2 = hbdVar;
                                    final boolean z5 = z3;
                                    cft.b(cblVar5, b8, dbp.e);
                                    cft.b(cblVar5, L, dbp.d);
                                    cft.b(cblVar5, Integer.valueOf(f21), dbp.f);
                                    cft.a(cblVar5, dbp.g);
                                    cft.b(cblVar5, l32, dbp.c);
                                    boolean B2 = cblVar5.B(z5) | cblVar5.A(hbdVar2);
                                    Object f222 = cblVar5.f();
                                    if (B2 || f222 == cbk.a) {
                                        f222 = new pjs() { // from class: har
                                            @Override // defpackage.pjs
                                            public final Object a() {
                                                return Float.valueOf(z5 ? 0.0f : hbdVar2.a());
                                            }
                                        };
                                        cblVar5.v(f222);
                                    }
                                    pkd pkdVar4 = pkdVar3;
                                    cpz cpzVar8 = cpzVar7;
                                    cpz cpzVar9 = cpzVar6;
                                    cpz cpzVar10 = cpzVar42;
                                    float f23 = f16;
                                    float f24 = f17;
                                    float f25 = f18;
                                    hob.bG(intValue2, b6, avhVar4, (pjs) f222, (hbx) list2.get(b6), hrwVar2, mfdVar2, z5, z4, hamVar3, f19, f25, f24, f23, cpzVar10, cpzVar9, cpzVar8, pkdVar4, cblVar5, (i4 >> 3) & 14, 1794048);
                                    cblVar5.m();
                                } else {
                                    cblVar5.r();
                                }
                                return pgt.a;
                            }
                        }, cblVar3), cblVar4, 0, 196608, 32624);
                        if (hamVar2.h()) {
                            cblVar4.t(-1240731172);
                            hob.bj(alxVar, avhVar, cpzVar7, cpzVar42, mfdVar2, cblVar4, (i3 & 14) | 3456);
                            cblVar4.n();
                        } else {
                            cblVar4.t(-1240474585);
                            cblVar4.n();
                        }
                    } else {
                        cblVar3.r();
                    }
                    return pgt.a;
                }
            }, b2), b2, 3072);
            cckVar.U(true);
            if (hamVar.c() <= 1) {
            }
            cckVar.U(true);
        } else {
            cblVar2 = b2;
            cblVar2.r();
        }
        cei H = cblVar2.H();
        if (H != null) {
            H.c = new biy(list, hrwVar, mfdVar, cnvVar, pkdVar, i, 12);
        }
    }

    public static void bI(gzt gztVar, hrw hrwVar, mfd mfdVar, cnv cnvVar, pjs pjsVar, cbl cblVar, int i) {
        int i2;
        cbl cblVar2;
        cnv cnvVar2;
        gztVar.getClass();
        pjsVar.getClass();
        int i3 = i & 6;
        cbl b2 = cblVar.b(1249801091);
        if (i3 == 0) {
            i2 = (true != b2.A(gztVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != ((i & 64) == 0 ? b2.A(hrwVar) : b2.C(hrwVar)) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != b2.C(mfdVar) ? 128 : 256;
        }
        int i4 = i2 | 3072;
        if ((i & 24576) == 0) {
            i4 |= true != b2.C(pjsVar) ? 8192 : 16384;
        }
        if (b2.G((i4 & 8339) != 8338, i4 & 1)) {
            cns cnsVar = cnv.e;
            itr[] itrVarArr = new itr[1];
            ofi b3 = ofi.b(gztVar.e);
            if (b3 == null) {
                b3 = ofi.UNRECOGNIZED;
            }
            itrVarArr[0] = isk.e(b3, (isj) b2.e(irz.c));
            cnvVar2 = cnsVar;
            cblVar2 = b2;
            irz.a(312004, itrVarArr, ely.J(-35617815, new env(pjsVar, cnsVar, mfdVar, gztVar, hrwVar, 6), b2), cblVar2, 390, 0);
        } else {
            cblVar2 = b2;
            cblVar2.r();
            cnvVar2 = cnvVar;
        }
        cei H = cblVar2.H();
        if (H != null) {
            H.c = new biy(gztVar, hrwVar, mfdVar, cnvVar2, pjsVar, i, 11);
        }
    }

    public static void bJ(String str, hrw hrwVar, cnv cnvVar, cbl cblVar, int i) {
        int i2;
        cnv cnvVar2;
        cnv a2;
        int i3 = i & 6;
        cbl b2 = cblVar.b(160402140);
        if (i3 == 0) {
            i2 = i | (true != b2.A(str) ? 2 : 4);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != ((i & 64) == 0 ? b2.A(hrwVar) : b2.C(hrwVar)) ? 16 : 32;
        }
        int i4 = i2 | 384;
        if (b2.G((i4 & 19) != 18, i4 & 1)) {
            cns cnsVar = cnv.e;
            a2 = crm.d(aoj.e(cnsVar, 48.0f), 0.0f, 0.0f, 0.0f, 0.0f, awe.a, true, 1042431).a(new abv(pz.e(b2).H, null, crw.a, 2));
            czh b3 = alq.b(cng.e, false);
            cck cckVar = (cck) b2;
            int f = a.f(cckVar.z);
            cjx ad = cckVar.ad();
            cnv l = pr.l(b2, a2);
            pjs pjsVar = dbp.a;
            b2.u();
            if (cckVar.y) {
                b2.i(pjsVar);
            } else {
                b2.w();
            }
            cft.b(b2, b3, dbp.e);
            cft.b(b2, ad, dbp.d);
            cft.b(b2, Integer.valueOf(f), dbp.f);
            cft.a(b2, dbp.g);
            cft.b(b2, l, dbp.c);
            cts n = hrwVar.n(str, false, null);
            b2.t(-100253564);
            kwq.aT(n, null, aoj.e(cnsVar, 24.0f), pz.e(b2).j, b2, 432, 0);
            cckVar.U(false);
            cckVar.U(true);
            cnvVar2 = cnsVar;
        } else {
            b2.r();
            cnvVar2 = cnvVar;
        }
        cei H = b2.H();
        if (H != null) {
            H.c = new gwf(str, hrwVar, cnvVar2, i, 4, (short[]) null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x01c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void bK(final gzt gztVar, final hrw hrwVar, final mfd mfdVar, pkd pkdVar, pjs pjsVar, gzs gzsVar, final pjs pjsVar2, pkd pkdVar2, cnv cnvVar, final hin hinVar, gzx gzxVar, cbl cblVar, int i, int i2) {
        int i3;
        pkd pkdVar3;
        pjs pjsVar3;
        pkd pkdVar4;
        cbl cblVar2;
        cnv cnvVar2;
        cnv cnvVar3;
        boolean z;
        cjt cjtVar;
        gzs gzsVar2;
        boolean booleanValue;
        pkdVar.getClass();
        pjsVar.getClass();
        pjsVar2.getClass();
        pkdVar2.getClass();
        int i4 = i & 6;
        cbl b2 = cblVar.b(319490334);
        if (i4 == 0) {
            i3 = (true != b2.A(gztVar) ? 2 : 4) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= true != ((i & 64) == 0 ? b2.A(hrwVar) : b2.C(hrwVar)) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i3 |= true != b2.C(mfdVar) ? 128 : 256;
        }
        if ((i & 3072) == 0) {
            pkdVar3 = pkdVar;
            i3 |= true != b2.C(pkdVar3) ? 1024 : 2048;
        } else {
            pkdVar3 = pkdVar;
        }
        if ((i & 24576) == 0) {
            pjsVar3 = pjsVar;
            i3 |= true != b2.C(pjsVar3) ? 8192 : 16384;
        } else {
            pjsVar3 = pjsVar;
        }
        if ((196608 & i) == 0) {
            i3 |= true != b2.A(gzsVar) ? 65536 : 131072;
        }
        if ((1572864 & i) == 0) {
            i3 |= true != b2.C(pjsVar2) ? 524288 : 1048576;
        }
        if ((12582912 & i) == 0) {
            pkdVar4 = pkdVar2;
            i3 |= true != b2.C(pkdVar4) ? 4194304 : 8388608;
        } else {
            pkdVar4 = pkdVar2;
        }
        int i5 = i3 | 100663296;
        if ((805306368 & i) == 0) {
            i5 |= true != ((1073741824 & i) == 0 ? b2.A(hinVar) : b2.C(hinVar)) ? 268435456 : 536870912;
        }
        int i6 = i5;
        int i7 = i2 | 6;
        if ((i2 & 48) == 0) {
            i7 |= true != b2.A(gzxVar) ? 16 : 32;
        }
        if (b2.G(((i6 & 273228947) == 273228946 && (i7 & 17) == 16) ? false : true, i6 & 1)) {
            cck cckVar = (cck) b2;
            cckVar.X(-127, null, 0, null);
            if ((i & 1) == 0 || b2.D()) {
                cnvVar3 = cnv.e;
            } else {
                b2.r();
                cnvVar3 = cnvVar;
            }
            b2.k();
            long longValue = ((Number) b2.e(hho.c)).longValue();
            Object P = cckVar.P();
            Object obj = cbk.a;
            if (P == obj) {
                cdt cdtVar = new cdt(Boolean.valueOf(longValue <= 0), ces.c);
                cckVar.Z(cdtVar);
                P = cdtVar;
            }
            cdi cdiVar = (cdi) P;
            pgt pgtVar = pgt.a;
            boolean z2 = b2.z(longValue);
            Object P2 = cckVar.P();
            if (z2 || P2 == obj) {
                P2 = new dsn(longValue, cdiVar, null, 3, null);
                cckVar.Z(P2);
            }
            ccf.f(pgtVar, (pkh) P2, b2);
            if (gzxVar instanceof gzu) {
                b2.t(289938416);
                cjtVar = ely.J(-28455072, new bhj(gzxVar, 15), b2);
                z = false;
                cckVar.U(false);
            } else {
                z = false;
                b2.t(289994898);
                cckVar.U(false);
                cjtVar = null;
            }
            gzv gzvVar = gzxVar instanceof gzv ? (gzv) gzxVar : null;
            hbz hbzVar = gzvVar != null ? gzvVar.a : null;
            if (gzsVar != null) {
                booleanValue = ((Boolean) cdiVar.a()).booleanValue();
                if (booleanValue) {
                    gzsVar2 = gzsVar;
                    if (gzsVar2 != null) {
                        z = true;
                    }
                    final cjt cjtVar2 = cjtVar;
                    final pjs pjsVar4 = pjsVar3;
                    final pkd pkdVar5 = pkdVar4;
                    final hbz hbzVar2 = hbzVar;
                    final gzs gzsVar3 = gzsVar2;
                    final pkd pkdVar6 = pkdVar3;
                    cblVar2 = b2;
                    cnv cnvVar4 = cnvVar3;
                    ely.aY(Boolean.valueOf(z), cnvVar4, null, null, "SuggestedWidgetPromptsScreen", null, ely.J(687313211, new pkj() { // from class: gzy
                        @Override // defpackage.pkj
                        public final Object a(Object obj2, Object obj3, Object obj4, Object obj5) {
                            boolean booleanValue2 = ((Boolean) obj3).booleanValue();
                            cbl cblVar3 = (cbl) obj4;
                            int intValue = ((Integer) obj5).intValue();
                            ((uj) obj2).getClass();
                            if ((intValue & 48) == 0) {
                                intValue |= true != cblVar3.B(booleanValue2) ? 16 : 32;
                            }
                            if (!cblVar3.G((intValue & 145) != 144, intValue & 1)) {
                                cblVar3.r();
                            } else if (booleanValue2) {
                                gzs gzsVar4 = gzs.this;
                                cblVar3.t(1639244814);
                                if (gzsVar4 == null) {
                                    gzsVar4 = gzs.a;
                                    gzsVar4.getClass();
                                }
                                gzs gzsVar5 = gzsVar4;
                                hbz hbzVar3 = hbzVar2;
                                pki pkiVar = cjtVar2;
                                hin hinVar2 = hinVar;
                                pkd pkdVar7 = pkdVar5;
                                pjs pjsVar5 = pjsVar2;
                                pjs pjsVar6 = pjsVar4;
                                pkd pkdVar8 = pkdVar6;
                                mfd mfdVar2 = mfdVar;
                                hrw hrwVar2 = hrwVar;
                                gzt gztVar2 = gztVar;
                                if (him.c(cblVar3)) {
                                    cblVar3.t(1639329630);
                                    hob.bB(gztVar2, hrwVar2, mfdVar2, pkdVar8, pjsVar6, gzsVar5, pjsVar5, pkdVar7, hinVar2, pkiVar, hbzVar3, cblVar3, 0, 0);
                                    cblVar3.n();
                                } else {
                                    cblVar3.t(1639917328);
                                    hob.bC(gztVar2, hrwVar2, mfdVar2, pkdVar8, pjsVar6, gzsVar5, pjsVar5, pkdVar7, hinVar2, pkiVar, hbzVar3, cblVar3, 0, 0);
                                    cblVar3.n();
                                }
                                cblVar3.n();
                            } else {
                                cblVar3.t(1638813976);
                                bnj.b(aoj.m(cnv.e), null, pz.e(cblVar3).E, 0L, 0.0f, 0.0f, ely.J(1708786417, new glg(11), cblVar3), cblVar3, 122);
                                cblVar3.n();
                            }
                            return pgt.a;
                        }
                    }, b2), cblVar2, ((i6 >> 21) & 112) | 1597440, 44);
                    cnvVar2 = cnvVar4;
                }
            }
            gzsVar2 = null;
            if (gzsVar2 != null) {
            }
            final pki cjtVar22 = cjtVar;
            final pjs pjsVar42 = pjsVar3;
            final pkd pkdVar52 = pkdVar4;
            final hbz hbzVar22 = hbzVar;
            final gzs gzsVar32 = gzsVar2;
            final pkd pkdVar62 = pkdVar3;
            cblVar2 = b2;
            cnv cnvVar42 = cnvVar3;
            ely.aY(Boolean.valueOf(z), cnvVar42, null, null, "SuggestedWidgetPromptsScreen", null, ely.J(687313211, new pkj() { // from class: gzy
                @Override // defpackage.pkj
                public final Object a(Object obj2, Object obj3, Object obj4, Object obj5) {
                    boolean booleanValue2 = ((Boolean) obj3).booleanValue();
                    cbl cblVar3 = (cbl) obj4;
                    int intValue = ((Integer) obj5).intValue();
                    ((uj) obj2).getClass();
                    if ((intValue & 48) == 0) {
                        intValue |= true != cblVar3.B(booleanValue2) ? 16 : 32;
                    }
                    if (!cblVar3.G((intValue & 145) != 144, intValue & 1)) {
                        cblVar3.r();
                    } else if (booleanValue2) {
                        gzs gzsVar4 = gzs.this;
                        cblVar3.t(1639244814);
                        if (gzsVar4 == null) {
                            gzsVar4 = gzs.a;
                            gzsVar4.getClass();
                        }
                        gzs gzsVar5 = gzsVar4;
                        hbz hbzVar3 = hbzVar22;
                        pki pkiVar = cjtVar22;
                        hin hinVar2 = hinVar;
                        pkd pkdVar7 = pkdVar52;
                        pjs pjsVar5 = pjsVar2;
                        pjs pjsVar6 = pjsVar42;
                        pkd pkdVar8 = pkdVar62;
                        mfd mfdVar2 = mfdVar;
                        hrw hrwVar2 = hrwVar;
                        gzt gztVar2 = gztVar;
                        if (him.c(cblVar3)) {
                            cblVar3.t(1639329630);
                            hob.bB(gztVar2, hrwVar2, mfdVar2, pkdVar8, pjsVar6, gzsVar5, pjsVar5, pkdVar7, hinVar2, pkiVar, hbzVar3, cblVar3, 0, 0);
                            cblVar3.n();
                        } else {
                            cblVar3.t(1639917328);
                            hob.bC(gztVar2, hrwVar2, mfdVar2, pkdVar8, pjsVar6, gzsVar5, pjsVar5, pkdVar7, hinVar2, pkiVar, hbzVar3, cblVar3, 0, 0);
                            cblVar3.n();
                        }
                        cblVar3.n();
                    } else {
                        cblVar3.t(1638813976);
                        bnj.b(aoj.m(cnv.e), null, pz.e(cblVar3).E, 0L, 0.0f, 0.0f, ely.J(1708786417, new glg(11), cblVar3), cblVar3, 122);
                        cblVar3.n();
                    }
                    return pgt.a;
                }
            }, b2), cblVar2, ((i6 >> 21) & 112) | 1597440, 44);
            cnvVar2 = cnvVar42;
        } else {
            cblVar2 = b2;
            cblVar2.r();
            cnvVar2 = cnvVar;
        }
        cei H = cblVar2.H();
        if (H != null) {
            H.c = new gzz(gztVar, hrwVar, mfdVar, pkdVar, pjsVar, gzsVar, pjsVar2, pkdVar2, cnvVar2, hinVar, gzxVar, i, i2, 0);
        }
    }

    public static /* synthetic */ gzs bL(nzb nzbVar) {
        nzh p = nzbVar.p();
        p.getClass();
        return (gzs) p;
    }

    public static /* synthetic */ void bM(nzb nzbVar) {
        List unmodifiableList = DesugarCollections.unmodifiableList(((gzs) nzbVar.b).b);
        unmodifiableList.getClass();
        new obp(unmodifiableList);
    }

    public static /* synthetic */ gzr bN(nzb nzbVar) {
        nzh p = nzbVar.p();
        p.getClass();
        return (gzr) p;
    }

    public static void bO(String str, nzb nzbVar) {
        nzbVar.s();
        gzr gzrVar = (gzr) nzbVar.b;
        gzr gzrVar2 = gzr.a;
        gzrVar.g = str;
    }

    public static void bP(String str, nzb nzbVar) {
        nzbVar.s();
        gzr gzrVar = (gzr) nzbVar.b;
        gzr gzrVar2 = gzr.a;
        gzrVar.c = str;
    }

    public static void bQ(ofi ofiVar, nzb nzbVar) {
        nzbVar.s();
        gzr gzrVar = (gzr) nzbVar.b;
        gzr gzrVar2 = gzr.a;
        gzrVar.e = ofiVar.a();
    }

    public static void bR(String str, nzb nzbVar) {
        nzbVar.s();
        gzr gzrVar = (gzr) nzbVar.b;
        gzr gzrVar2 = gzr.a;
        gzrVar.d = str;
    }

    public static void bS(gzq gzqVar, nzb nzbVar) {
        nzbVar.s();
        gzr gzrVar = (gzr) nzbVar.b;
        gzr gzrVar2 = gzr.a;
        gzrVar.f = gzqVar.a();
    }

    public static void bT(nzb nzbVar) {
        List unmodifiableList = DesugarCollections.unmodifiableList(((gzr) nzbVar.b).i);
        unmodifiableList.getClass();
        new obp(unmodifiableList);
    }

    public static lpw bU(ldi ldiVar) {
        Objects.toString(ldiVar);
        return new lpv("suggested_widget_prompts_key_".concat(ldiVar.toString()));
    }

    public static gzs bV(gzs gzsVar, gzs gzsVar2) {
        gzsVar.getClass();
        gzsVar2.getClass();
        nzb C = gzsVar.C();
        Long valueOf = Long.valueOf(gzsVar.d);
        if (valueOf.longValue() <= 0) {
            valueOf = null;
        }
        long longValue = valueOf != null ? valueOf.longValue() : gzsVar2.d;
        C.s();
        ((gzs) C.b).d = longValue;
        Long valueOf2 = Long.valueOf(gzsVar.e);
        if (valueOf2.longValue() <= 0) {
            valueOf2 = null;
        }
        long longValue2 = valueOf2 != null ? valueOf2.longValue() : gzsVar2.e;
        C.s();
        ((gzs) C.b).e = longValue2;
        Long valueOf3 = Long.valueOf(gzsVar.f);
        Long l = valueOf3.longValue() > 0 ? valueOf3 : null;
        long longValue3 = l != null ? l.longValue() : gzsVar2.f;
        C.s();
        ((gzs) C.b).f = longValue3;
        nzh p = C.p();
        p.getClass();
        return (gzs) p;
    }

    public static gzs bW(gzs gzsVar) {
        gzsVar.getClass();
        nzs<gzt> nzsVar = gzsVar.b;
        nzsVar.getClass();
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        for (gzt gztVar : nzsVar) {
            nzs nzsVar2 = gztVar.c;
            nzsVar2.getClass();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : nzsVar2) {
                gzq b2 = gzq.b(((gzr) obj).f);
                if (b2 == null) {
                    b2 = gzq.UNRECOGNIZED;
                }
                if (b2 != gzq.PERSONAL) {
                    arrayList2.add(obj);
                }
            }
            if (arrayList2.size() != gztVar.c.size()) {
                if (arrayList2.isEmpty()) {
                    gztVar = null;
                } else {
                    gztVar.getClass();
                    nzb C = gztVar.C();
                    C.getClass();
                    by(C);
                    bx(C);
                    by(C);
                    C.F(arrayList2);
                    gztVar = bs(C);
                }
                z = true;
            }
            if (gztVar != null) {
                arrayList.add(gztVar);
            }
        }
        if (!z) {
            return gzsVar;
        }
        nzb C2 = gzsVar.C();
        C2.getClass();
        bM(C2);
        C2.s();
        ((gzs) C2.b).b = oaq.a;
        bM(C2);
        C2.D(arrayList);
        return bL(C2);
    }

    public static boolean bX(gzs gzsVar, int i, long j) {
        gzsVar.getClass();
        return gzsVar.e <= j || gzsVar.c != i;
    }

    public static boolean bY(gzs gzsVar, int i, long j) {
        gzsVar.getClass();
        return gzsVar.d <= j || gzsVar.c != i;
    }

    public static String bZ(gzr gzrVar) {
        String str = gzrVar.g;
        str.getClass();
        return ca(str);
    }

    public static void ba(List list, pkd pkdVar, mfd mfdVar, cnv cnvVar, cbl cblVar, int i) {
        int i2;
        list.getClass();
        int i3 = i & 6;
        cbl b2 = cblVar.b(629637961);
        if (i3 == 0) {
            i2 = (true != ((i & 8) == 0 ? b2.A(list) : b2.C(list)) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != b2.C(pkdVar) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != b2.C(mfdVar) ? 128 : 256;
        }
        int i4 = i2 | 3072;
        int i5 = 0;
        if (b2.G((i4 & 147) != 146, i4 & 1)) {
            cnvVar = cnv.e;
            akt.g(aoj.n(cnvVar), null, ely.J(-1537160673, new hco(pbt.M(list, 4), pkdVar, mfdVar, i5), b2), b2, 3072);
        } else {
            b2.r();
        }
        cnv cnvVar2 = cnvVar;
        cei H = b2.H();
        if (H != null) {
            H.c = new dsq(list, pkdVar, mfdVar, cnvVar2, i, 12);
        }
    }

    public static void bb(final hbx hbxVar, final mfd mfdVar, cnv cnvVar, final float f, pjs pjsVar, cbl cblVar, int i) {
        int i2;
        pjs pjsVar2;
        cnv cnvVar2;
        int i3 = i & 6;
        cbl b2 = cblVar.b(15577184);
        if (i3 == 0) {
            i2 = (true != ((i & 8) == 0 ? b2.A(hbxVar) : b2.C(hbxVar)) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != b2.C(mfdVar) ? 16 : 32;
        }
        int i4 = i2 | 384;
        if ((i & 3072) == 0) {
            i4 |= true != b2.x(181.0f) ? 1024 : 2048;
        }
        if ((i & 24576) == 0) {
            i4 |= true != b2.x(f) ? 8192 : 16384;
        }
        if ((196608 & i) == 0) {
            pjsVar2 = pjsVar;
            i4 |= true != b2.C(pjsVar2) ? 65536 : 131072;
        } else {
            pjsVar2 = pjsVar;
        }
        if (b2.G((74771 & i4) != 74770, i4 & 1)) {
            final cns cnsVar = cnv.e;
            itr[] itrVarArr = new itr[1];
            ofi b3 = ofi.b(hbxVar.a.e);
            if (b3 == null) {
                b3 = ofi.UNRECOGNIZED;
            }
            itrVarArr[0] = isk.e(b3, (isj) b2.e(irz.c));
            final pjs pjsVar3 = pjsVar2;
            irz.a(350295, itrVarArr, ely.J(-282036166, new pkh() { // from class: hcm
                @Override // defpackage.pkh
                public final Object a(Object obj, Object obj2) {
                    Object e2;
                    cbl cblVar2 = (cbl) obj;
                    int intValue = ((Integer) obj2).intValue();
                    int i5 = intValue & 3;
                    if (cblVar2.G(i5 != 2, intValue & 1)) {
                        Object obj3 = pjs.this;
                        boolean A = cblVar2.A(obj3);
                        Object f2 = cblVar2.f();
                        int i6 = 17;
                        if (A || f2 == cbk.a) {
                            f2 = new gvb(obj3, i6);
                            cblVar2.v(f2);
                        }
                        Object obj4 = mfdVar;
                        Object b4 = irz.b(null, (pjs) f2, cblVar2, 1);
                        boolean C = cblVar2.C(obj4) | cblVar2.A(b4);
                        Object f3 = cblVar2.f();
                        int i7 = 18;
                        if (C || f3 == cbk.a) {
                            f3 = new gxw(obj4, b4, i7);
                            cblVar2.v(f3);
                        }
                        gzr gzrVar = hbxVar.a;
                        pjs pjsVar4 = (pjs) f3;
                        String str = gzrVar.c;
                        str.getClass();
                        Object obj5 = gzrVar.h;
                        if (obj5 == null) {
                            obj5 = gzp.a;
                        }
                        boolean A2 = cblVar2.A(obj5);
                        Object f4 = cblVar2.f();
                        if (A2 || f4 == cbk.a) {
                            Object cdtVar = new cdt(phj.a, ces.c);
                            cblVar2.v(cdtVar);
                            f4 = cdtVar;
                        }
                        cdi cdiVar = (cdi) f4;
                        List list = (List) cdiVar.a();
                        ArrayList arrayList = new ArrayList();
                        for (Object obj6 : list) {
                            if (!plb.k(plb.r((String) obj6).toString(), plb.r(str).toString(), true)) {
                                arrayList.add(obj6);
                            }
                        }
                        String format = arrayList.isEmpty() ? "" : ListFormatter.getInstance().format(arrayList);
                        format.getClass();
                        if (format.length() == 0) {
                            cblVar2.t(-1182612755);
                            cblVar2.n();
                            e2 = str;
                        } else {
                            cblVar2.t(-1182577818);
                            e2 = dgg.e(R.string.widget_preview_item_description, new Object[]{str, format}, cblVar2);
                            cblVar2.n();
                        }
                        float f5 = f;
                        cnv cnvVar3 = cnsVar;
                        cnh cnhVar = cng.k;
                        ald f6 = alj.f(16.0f);
                        cnv j = aoj.j(cnvVar3, 181.0f, f5);
                        boolean A3 = cblVar2.A(e2);
                        Object f7 = cblVar2.f();
                        if (A3 || f7 == cbk.a) {
                            f7 = new has(e2, 11);
                            cblVar2.v(f7);
                        }
                        cnv b5 = djq.b(j, true, (pkd) f7);
                        Object f8 = cblVar2.f();
                        Object obj7 = cbk.a;
                        if (f8 == obj7) {
                            f8 = new lv((byte[]) null, (byte[]) null);
                            cblVar2.v(f8);
                        }
                        cnv D = zj.D(b5, (lv) f8, null, true, null, null, pjsVar4);
                        czh a2 = aly.a(f6, cnhVar, cblVar2, 54);
                        int f9 = a.f(cblVar2.a());
                        cjx L = cblVar2.L();
                        cnv l = pr.l(cblVar2, D);
                        pjs pjsVar5 = dbp.a;
                        cblVar2.K();
                        cblVar2.u();
                        if (cblVar2.E()) {
                            cblVar2.i(pjsVar5);
                        } else {
                            cblVar2.w();
                        }
                        pkh pkhVar = dbp.e;
                        cft.b(cblVar2, a2, pkhVar);
                        pkh pkhVar2 = dbp.d;
                        cft.b(cblVar2, L, pkhVar2);
                        Integer valueOf = Integer.valueOf(f9);
                        pkh pkhVar3 = dbp.f;
                        cft.b(cblVar2, valueOf, pkhVar3);
                        pkd pkdVar = dbp.g;
                        cft.a(cblVar2, pkdVar);
                        pkh pkhVar4 = dbp.c;
                        cft.b(cblVar2, l, pkhVar4);
                        cns cnsVar2 = cnv.e;
                        cnv i8 = akt.i(aoj.n(cnsVar2), false);
                        czh b6 = alq.b(cng.a, false);
                        int f10 = a.f(cblVar2.a());
                        cjx L2 = cblVar2.L();
                        cnv l2 = pr.l(cblVar2, i8);
                        cblVar2.K();
                        cblVar2.u();
                        if (cblVar2.E()) {
                            cblVar2.i(pjsVar5);
                        } else {
                            cblVar2.w();
                        }
                        cft.b(cblVar2, b6, pkhVar);
                        cft.b(cblVar2, L2, pkhVar2);
                        cft.b(cblVar2, Integer.valueOf(f10), pkhVar3);
                        cft.a(cblVar2, pkdVar);
                        cft.b(cblVar2, l2, pkhVar4);
                        gzp gzpVar = gzrVar.h;
                        if (gzpVar == null) {
                            gzpVar = gzp.a;
                        }
                        nyi nyiVar = gzpVar.b;
                        nyiVar.getClass();
                        alm almVar = new alm(cng.e, true);
                        Object f11 = cblVar2.f();
                        if (f11 == obj7) {
                            f11 = new hai(17);
                            cblVar2.v(f11);
                        }
                        cnv b7 = djq.b(almVar, true, (pkd) f11);
                        boolean A4 = cblVar2.A(pjsVar4) | cblVar2.A(cdiVar);
                        Object f12 = cblVar2.f();
                        if (A4 || f12 == obj7) {
                            f12 = new gow(pjsVar4, cdiVar, 8, null);
                            cblVar2.v(f12);
                        }
                        hhm.a(nyiVar, b7, null, null, false, (pkd) f12, cblVar2, 0, 28);
                        cblVar2.m();
                        long j2 = pz.e(cblVar2).j;
                        dmf dmfVar = pz.h(cblVar2).n;
                        Object f13 = cblVar2.f();
                        if (f13 == obj7) {
                            f13 = new hai(18);
                            cblVar2.v(f13);
                        }
                        kwq.aL(str, aoj.n(djq.a(cnsVar2, (pkd) f13)), j2, null, 0L, null, 0L, new drc(3), 0L, 2, false, 2, 0, null, dmfVar, cblVar2, 0, 24960, 109560);
                        cblVar2.m();
                    } else {
                        cblVar2.r();
                    }
                    return pgt.a;
                }
            }, b2), b2, 390, 0);
            cnvVar2 = cnsVar;
        } else {
            b2.r();
            cnvVar2 = cnvVar;
        }
        cei H = b2.H();
        if (H != null) {
            H.c = new hcn(hbxVar, mfdVar, cnvVar2, f, pjsVar, i, 0);
        }
    }

    public static void bc(pjs pjsVar, cnv cnvVar, cbl cblVar, int i) {
        int i2;
        int i3 = i & 6;
        cbl b2 = cblVar.b(2094255742);
        if (i3 == 0) {
            i2 = (true != b2.C(pjsVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != b2.A(cnvVar) ? 16 : 32;
        }
        if (b2.G((i2 & 19) != 18, i2 & 1)) {
            cnh cnhVar = cng.k;
            cnv q = akt.q(cnvVar, 32.0f, 0.0f);
            czh a2 = aly.a(alj.c, cnhVar, b2, 48);
            cck cckVar = (cck) b2;
            int f = a.f(cckVar.z);
            cjx ad = cckVar.ad();
            cnv l = pr.l(b2, q);
            pjs pjsVar2 = dbp.a;
            b2.u();
            if (cckVar.y) {
                b2.i(pjsVar2);
            } else {
                b2.w();
            }
            cft.b(b2, a2, dbp.e);
            cft.b(b2, ad, dbp.d);
            cft.b(b2, Integer.valueOf(f), dbp.f);
            cft.a(b2, dbp.g);
            cft.b(b2, l, dbp.c);
            cnv c2 = aoj.c(aoj.n(cnv.e), 56.0f, Float.NaN);
            anv t = akt.t(16.0f, 4.0f, 0.0f, 10);
            anv anvVar = ixg.a;
            kwq.be(pjsVar, c2, false, null, ixg.c(pz.e(b2).F, 0L, b2, 14), null, null, t, hch.a, b2, (i2 & 14) | 817889328, 364);
            b2 = b2;
            cckVar.U(true);
        } else {
            b2.r();
        }
        cei H = b2.H();
        if (H != null) {
            H.c = new gxx(pjsVar, cnvVar, i, 3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0043  */
    /* JADX WARN: Type inference failed for: r2v19, types: [pkd] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void bd(hbz hbzVar, cnv cnvVar, cbl cblVar, int i, int i2) {
        int i3;
        cnv cnvVar2;
        cnv cnvVar3;
        cei H;
        boolean z;
        int i4 = i & 6;
        cbl b2 = cblVar.b(1749998103);
        if (i4 == 0) {
            i3 = i | (true != b2.A(hbzVar) ? 2 : 4);
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            cnvVar2 = cnvVar;
            i3 |= true != b2.A(cnvVar2) ? 16 : 32;
            if (b2.G((i3 & 19) == 18, i3 & 1)) {
                b2.r();
                cnvVar3 = cnvVar2;
            } else {
                cnv cnvVar4 = i5 != 0 ? cnv.e : cnvVar2;
                cnv q = akt.q(aoj.n(cnvVar4), 0.0f, 30.0f);
                czh a2 = aoe.a(alj.d, cng.n, b2, 54);
                cck cckVar = (cck) b2;
                int f = a.f(cckVar.z);
                cjx ad = cckVar.ad();
                cnv l = pr.l(b2, q);
                pjs pjsVar = dbp.a;
                b2.u();
                if (cckVar.y) {
                    b2.i(pjsVar);
                } else {
                    b2.w();
                }
                pkh pkhVar = dbp.e;
                cft.b(b2, a2, pkhVar);
                pkh pkhVar2 = dbp.d;
                cft.b(b2, ad, pkhVar2);
                Integer valueOf = Integer.valueOf(f);
                pkh pkhVar3 = dbp.f;
                cft.b(b2, valueOf, pkhVar3);
                pkd pkdVar = dbp.g;
                cft.a(b2, pkdVar);
                pkh pkhVar4 = dbp.c;
                cft.b(b2, l, pkhVar4);
                cns cnsVar = cnv.e;
                cnv e2 = aoj.e(cnsVar, 28.0f);
                cni cniVar = cng.e;
                czh b3 = alq.b(cniVar, false);
                int f2 = a.f(cckVar.z);
                cjx ad2 = cckVar.ad();
                cnv l2 = pr.l(b2, e2);
                b2.u();
                if (cckVar.y) {
                    b2.i(pjsVar);
                } else {
                    b2.w();
                }
                cft.b(b2, b3, pkhVar);
                cft.b(b2, ad2, pkhVar2);
                cft.b(b2, Integer.valueOf(f2), pkhVar3);
                cft.a(b2, pkdVar);
                cft.b(b2, l2, pkhVar4);
                ely.aF(dgg.f(R.drawable.ic_google_member_ring, b2, 0), aoj.e(cnsVar, 28.0f), null, null, 0.0f, b2, 440);
                String str = hbzVar.b;
                if (str.length() > 0) {
                    b2.t(876035859);
                    cnv d2 = crm.d(aoj.e(cnsVar, 20.0f), 0.0f, 0.0f, 0.0f, 0.0f, awe.a, true, 1042431);
                    ctm f3 = dgg.f(R.drawable.ic_default_profile, b2, 0);
                    ctm f4 = dgg.f(R.drawable.ic_default_profile, b2, 0);
                    ctm f5 = dgg.f(R.drawable.ic_default_profile, b2, 0);
                    cyb cybVar = cya.a;
                    fnm fnmVar = fgm.a;
                    jba jbaVar = (jba) b2.e(fgn.a);
                    if (jbaVar == null) {
                        b2.t(-805878595);
                        Context context = (Context) b2.e(dfq.b);
                        context.getClass();
                        jba jbaVar2 = ffu.b;
                        jbaVar = jbaVar2 == null ? ffu.a.a(context) : jbaVar2;
                        z = false;
                    } else {
                        z = false;
                        b2.t(-805879866);
                    }
                    cckVar.U(z);
                    jbaVar.getClass();
                    fgi fgiVar = new fgi(str, fnmVar, jbaVar);
                    long j = fgo.a;
                    fnm.ao(fgiVar, d2, (f3 == null && f4 == null && f5 == null) ? fgh.a : new bor(f3, f5, f4, 12, (char[]) null), cniVar, cybVar, b2, 48, 0);
                    cckVar.U(false);
                } else {
                    b2.t(876462419);
                    ely.aF(dgg.f(R.drawable.ic_default_profile, b2, 0), crm.d(aoj.e(cnsVar, 20.0f), 0.0f, 0.0f, 0.0f, 0.0f, awe.a, true, 1042431), null, null, 0.0f, b2, 56);
                    cckVar.U(false);
                }
                cckVar.U(true);
                bnt.c(hbzVar.a, akt.r(cnsVar, 8.0f, 0.0f, 0.0f, 0.0f), pz.e(b2).s, null, 0L, null, 0L, null, 0L, 2, false, 1, 0, null, pz.h(b2).n, b2, 48, 24960, 110584);
                b2 = b2;
                cckVar.U(true);
                cnvVar3 = cnvVar4;
            }
            H = b2.H();
            if (H == null) {
                H.c = new hby(hbzVar, cnvVar3, i, i2, 0);
                return;
            }
            return;
        }
        cnvVar2 = cnvVar;
        if (b2.G((i3 & 19) == 18, i3 & 1)) {
        }
        H = b2.H();
        if (H == null) {
        }
    }

    public static void be(String str, mfd mfdVar, pjs pjsVar, cnv cnvVar, cbl cblVar, int i) {
        Object obj;
        int i2;
        cnv cnvVar2;
        cbl b2 = cblVar.b(1989379945);
        if ((i & 6) == 0) {
            obj = str;
            i2 = (true != b2.A(obj) ? 2 : 4) | i;
        } else {
            obj = str;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != b2.C(mfdVar) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != b2.C(pjsVar) ? 128 : 256;
        }
        int i3 = i2 | 3072;
        if (b2.G((i3 & 147) != 146, i3 & 1)) {
            int i4 = i3 & 896;
            cns cnsVar = cnv.e;
            cck cckVar = (cck) b2;
            Object P = cckVar.P();
            if (i4 == 256 || P == cbk.a) {
                P = new gvb(pjsVar, 12);
                cckVar.Z(P);
            }
            irz.a(315858, null, ely.J(661553359, new env(cnsVar, dgg.d(R.string.select_widget_button, b2), mfdVar, irz.b(null, (pjs) P, b2, 1), dgg.e(R.string.select_widget_button_content_description, new Object[]{obj}, b2), 7), b2), b2, 390, 2);
            cnvVar2 = cnsVar;
        } else {
            b2.r();
            cnvVar2 = cnvVar;
        }
        cei H = b2.H();
        if (H != null) {
            H.c = new dsq(str, mfdVar, pjsVar, cnvVar2, i, 10);
        }
    }

    public static float bf(float f, boolean z) {
        float p;
        float f2;
        if (z) {
            p = (float) Math.sin(pkv.p(f, -1.0f, 1.0f) * 3.141592653589793d);
            f2 = 35.0f;
        } else {
            p = pkv.p(f, -1.5f, 1.5f);
            f2 = -90.0f;
        }
        return p * f2;
    }

    public static yy bg() {
        return new zz(0.8f, 380.0f, Float.valueOf(0.001f));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object bh(final aic aicVar, final avh avhVar, final int i, float f, yf yfVar, final pkd pkdVar, pio pioVar) {
        hay hayVar;
        int i2;
        aic aicVar2;
        avh avhVar2;
        int i3;
        yg ygVar;
        float f2;
        pkd pkdVar2;
        plj pljVar;
        if (pioVar instanceof hay) {
            hayVar = (hay) pioVar;
            int i4 = hayVar.f;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                hayVar.f = i4 - Integer.MIN_VALUE;
                hay hayVar2 = hayVar;
                Object obj = hayVar2.e;
                piv pivVar = piv.a;
                i2 = hayVar2.f;
                if (i2 != 0) {
                    pbt.bl(obj);
                    final float f3 = avhVar.u().b + avhVar.u().c;
                    if (f3 <= 0.0f || avhVar.b() <= 0) {
                        pkdVar.a(new Float(0.0f));
                        return new Float(0.0f);
                    }
                    float f4 = (i - avhVar.f()) - avhVar.c();
                    if (Math.abs(f4) == 0.0f && Math.abs(f) == 0.0f) {
                        pkdVar.a(new Float(0.0f));
                        return new Float(0.0f);
                    }
                    boolean z = false;
                    boolean z2 = avhVar.f() == 0 && avhVar.c() <= 0.0f && f < 0.0f;
                    if (avhVar.f() >= avhVar.b() - 1 && avhVar.c() >= 0.0f && f > 0.0f) {
                        z = true;
                    }
                    if (Math.abs(f4) == 0.0f && (z2 || z)) {
                        pkdVar.a(new Float(0.0f));
                        return new Float(f * f3);
                    }
                    yg aJ = ely.aJ(0.0f, f);
                    final plk plkVar = new plk();
                    final plj pljVar2 = new plj();
                    Float f5 = new Float(f4);
                    pkd pkdVar3 = new pkd() { // from class: hap
                        @Override // defpackage.pkd
                        public final Object a(Object obj2) {
                            ye yeVar = (ye) obj2;
                            yeVar.getClass();
                            float floatValue = ((Number) yeVar.a()).floatValue();
                            plk plkVar2 = plk.this;
                            float f6 = floatValue - plkVar2.a;
                            plkVar2.a = ((Number) yeVar.a()).floatValue();
                            aic aicVar3 = aicVar;
                            int i5 = i;
                            avh avhVar3 = avhVar;
                            float f7 = f3;
                            float f8 = f6 * f7;
                            float a2 = aicVar3.a(f8);
                            pkdVar.a(Float.valueOf(((i5 - avhVar3.f()) - avhVar3.c()) * f7));
                            if (Math.abs(f8 - a2) > 0.5f) {
                                pljVar2.a = true;
                                yeVar.b();
                            }
                            return pgt.a;
                        }
                    };
                    aicVar2 = aicVar;
                    hayVar2.a = aicVar2;
                    hayVar2.i = (auf) avhVar;
                    hayVar2.b = pkdVar;
                    hayVar2.g = aJ;
                    hayVar2.h = pljVar2;
                    hayVar2.c = i;
                    hayVar2.d = f3;
                    hayVar2.f = 1;
                    if (zj.k(aJ, f5, yfVar, false, pkdVar3, hayVar2, 4) == pivVar) {
                        return pivVar;
                    }
                    avhVar2 = avhVar;
                    i3 = i;
                    ygVar = aJ;
                    f2 = f3;
                    pkdVar2 = pkdVar;
                    pljVar = pljVar2;
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    f2 = hayVar2.d;
                    i3 = hayVar2.c;
                    pljVar = hayVar2.h;
                    ygVar = hayVar2.g;
                    Object obj2 = hayVar2.b;
                    avhVar2 = hayVar2.i;
                    Object obj3 = hayVar2.a;
                    pbt.bl(obj);
                    aicVar2 = obj3;
                    pkdVar2 = obj2;
                }
                if (!pljVar.a) {
                    float f6 = ((i3 - avhVar2.f()) - avhVar2.c()) * f2;
                    if (Math.abs(f6) > 0.0f) {
                        aicVar2.a(f6);
                    }
                }
                pkdVar2.a(new Float(0.0f));
                return new Float(((Number) ygVar.b()).floatValue() * f2);
            }
        }
        hayVar = new hay(pioVar);
        hay hayVar22 = hayVar;
        Object obj4 = hayVar22.e;
        piv pivVar2 = piv.a;
        i2 = hayVar22.f;
        if (i2 != 0) {
        }
        if (!pljVar.a) {
        }
        pkdVar2.a(new Float(0.0f));
        return new Float(((Number) ygVar.b()).floatValue() * f2);
    }

    public static void bi(alu aluVar, avh avhVar, cpz cpzVar, cpz cpzVar2, mfd mfdVar, cbl cblVar, int i) {
        int i2;
        poy poyVar;
        avh avhVar2 = avhVar;
        int i3 = i & 6;
        cbl b2 = cblVar.b(-180876520);
        if (i3 == 0) {
            i2 = (true != b2.A(aluVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != b2.A(avhVar2) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != b2.A(cpzVar) ? 128 : 256;
        }
        if ((i & 3072) == 0) {
            i2 |= true != b2.A(cpzVar2) ? 1024 : 2048;
        }
        if ((i & 24576) == 0) {
            i2 |= true != b2.C(mfdVar) ? 8192 : 16384;
        }
        int i4 = i2;
        if (b2.G((i4 & 9363) != 9362, i4 & 1)) {
            cck cckVar = (cck) b2;
            Object P = cckVar.P();
            Object obj = cbk.a;
            if (P == obj) {
                P = ccf.a(pit.a, b2);
                cckVar.Z(P);
            }
            poy poyVar2 = (poy) P;
            cni cniVar = cng.d;
            cts b3 = pu.b();
            String d2 = dgg.d(R.string.hero_carousel_previous_suggestion, b2);
            boolean C = b2.C(mfdVar) | b2.C(poyVar2);
            boolean z = (i4 & 112) == 32;
            Object P2 = cckVar.P();
            if ((C || z) || P2 == obj) {
                bgo bgoVar = new bgo((Object) mfdVar, (Object) poyVar2, (Object) avhVar, 19, (short[]) null);
                poyVar = poyVar2;
                avhVar2 = avhVar;
                cckVar.Z(bgoVar);
                P2 = bgoVar;
            } else {
                poyVar = poyVar2;
            }
            bl(aluVar, cniVar, b3, d2, (pjs) P2, ckl.n(px.p(px.o(cnv.e, cpzVar), new has(cpzVar2, 0)), new coq(mfdVar, poyVar, avhVar2, 3)), b2, (i4 & 14) | 48);
        } else {
            b2.r();
        }
        cei H = b2.H();
        if (H != null) {
            H.c = new biy(aluVar, avhVar2, cpzVar, cpzVar2, mfdVar, i, 14);
        }
    }

    public static void bj(alu aluVar, avh avhVar, cpz cpzVar, cpz cpzVar2, mfd mfdVar, cbl cblVar, int i) {
        int i2;
        poy poyVar;
        avh avhVar2 = avhVar;
        int i3 = i & 6;
        cbl b2 = cblVar.b(-225049231);
        int i4 = 1;
        if (i3 == 0) {
            i2 = (true != b2.A(aluVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != b2.A(avhVar2) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != b2.A(cpzVar) ? 128 : 256;
        }
        if ((i & 3072) == 0) {
            i2 |= true != b2.A(cpzVar2) ? 1024 : 2048;
        }
        if ((i & 24576) == 0) {
            i2 |= true != b2.C(mfdVar) ? 8192 : 16384;
        }
        int i5 = i2;
        if (b2.G((i5 & 9363) != 9362, i5 & 1)) {
            cck cckVar = (cck) b2;
            Object P = cckVar.P();
            Object obj = cbk.a;
            if (P == obj) {
                P = ccf.a(pit.a, b2);
                cckVar.Z(P);
            }
            poy poyVar2 = (poy) P;
            cni cniVar = cng.f;
            cts c2 = pv.c();
            String d2 = dgg.d(R.string.hero_carousel_next_suggestion, b2);
            boolean C = b2.C(mfdVar) | b2.C(poyVar2);
            boolean z = (i5 & 112) == 32;
            Object P2 = cckVar.P();
            if ((C || z) || P2 == obj) {
                bgo bgoVar = new bgo((Object) mfdVar, (Object) poyVar2, (Object) avhVar, 18, (short[]) null);
                poyVar = poyVar2;
                avhVar2 = avhVar;
                cckVar.Z(bgoVar);
                P2 = bgoVar;
            } else {
                poyVar = poyVar2;
            }
            bl(aluVar, cniVar, c2, d2, (pjs) P2, ckl.n(px.p(px.o(cnv.e, cpzVar), new has(cpzVar2, i4)), new coq(mfdVar, poyVar, avhVar2, 4)), b2, (i5 & 14) | 48);
        } else {
            b2.r();
        }
        cei H = b2.H();
        if (H != null) {
            H.c = new biy(aluVar, avhVar2, cpzVar, cpzVar2, mfdVar, i, 13);
        }
    }

    public static void bk(final float f, cbl cblVar, final int i) {
        int i2;
        int i3 = i & 6;
        cbl b2 = cblVar.b(301357672);
        if (i3 == 0) {
            i2 = (true != b2.x(f) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if (b2.G((i2 & 3) != 2, i2 & 1)) {
            cnv d2 = aoj.d(cnv.e, f);
            cck cckVar = (cck) b2;
            Object P = cckVar.P();
            if (P == cbk.a) {
                P = new hai(6);
                cckVar.Z(P);
            }
            alq.c(crm.c(d2, (pkd) P).a(new abv(0L, qc.o(pbt.am(new cre[]{new cre(pz.e(b2).a), new cre(qc.g(0))}), 0L, 0.0f, 14), awe.a, 1)), b2, 0);
        } else {
            b2.r();
        }
        cei H = b2.H();
        if (H != null) {
            H.c = new pkh() { // from class: hao
                @Override // defpackage.pkh
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int i4 = i | 1;
                    int i5 = 306783378 & i4;
                    int i6 = 613566756 & i4;
                    float f2 = f;
                    hob.bk(f2, (cbl) obj, (i4 & (-920350135)) | i5 | (i6 >> 1) | ((i5 << 1) & i6));
                    return pgt.a;
                }
            };
        }
    }

    public static void bl(alu aluVar, cni cniVar, cts ctsVar, String str, pjs pjsVar, cnv cnvVar, cbl cblVar, int i) {
        int i2;
        cnv cnvVar2;
        int i3 = i & 6;
        cbl b2 = cblVar.b(-1711521366);
        if (i3 == 0) {
            i2 = (true != b2.A(aluVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        int i4 = 16;
        if ((i & 48) == 0) {
            i2 |= true != b2.A(cniVar) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != b2.A(ctsVar) ? 128 : 256;
        }
        if ((i & 3072) == 0) {
            i2 |= true != b2.A(str) ? 1024 : 2048;
        }
        if ((i & 24576) == 0) {
            i2 |= true != b2.C(pjsVar) ? 8192 : 16384;
        }
        if ((196608 & i) == 0) {
            cnvVar2 = cnvVar;
            i2 |= true != b2.A(cnvVar2) ? 65536 : 131072;
        } else {
            cnvVar2 = cnvVar;
        }
        if (b2.G((74899 & i2) != 74898, i2 & 1)) {
            cnv l = aoj.l(aoj.i(aluVar.a(cnv.e, cniVar), 36.0f));
            czh b3 = alq.b(cng.e, false);
            cck cckVar = (cck) b2;
            int f = a.f(cckVar.z);
            cjx ad = cckVar.ad();
            cnv l2 = pr.l(b2, l);
            pjs pjsVar2 = dbp.a;
            b2.u();
            if (cckVar.y) {
                b2.i(pjsVar2);
            } else {
                b2.w();
            }
            cft.b(b2, b3, dbp.e);
            cft.b(b2, ad, dbp.d);
            cft.b(b2, Integer.valueOf(f), dbp.f);
            cft.a(b2, dbp.g);
            cft.b(b2, l2, dbp.c);
            int i5 = i2 >> 12;
            kwq.aV(pjsVar, cnvVar2, false, null, null, ely.J(-355403954, new eoc(ctsVar, str, i4, null), b2), b2, (i5 & 14) | 1572864 | (i5 & 112));
            cckVar.U(true);
        } else {
            b2.r();
        }
        cei H = b2.H();
        if (H != null) {
            H.c = new gmf(aluVar, cniVar, ctsVar, str, pjsVar, cnvVar, i, 3);
        }
    }

    public static int bm(ham hamVar, int i) {
        if (hamVar.c() > 0) {
            return ((i % hamVar.c()) + hamVar.c()) % hamVar.c();
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void bn(String str, mfd mfdVar, pjs pjsVar, cnv cnvVar, cbl cblVar, int i, int i2) {
        int i3;
        cnv cnvVar2;
        cnv cnvVar3;
        cei H;
        str.getClass();
        pjsVar.getClass();
        int i4 = i & 6;
        cbl b2 = cblVar.b(200142663);
        if (i4 == 0) {
            i3 = (true != b2.A(str) ? 2 : 4) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= true != b2.C(mfdVar) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i3 |= true != b2.C(pjsVar) ? 128 : 256;
        }
        int i5 = i2 & 8;
        if (i5 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            cnvVar2 = cnvVar;
            i3 |= true != b2.A(cnvVar2) ? 1024 : 2048;
            if ((i2 & 16) == 0) {
                i3 |= 24576;
            } else if ((i & 24576) == 0) {
                i3 |= true != b2.C(null) ? 8192 : 16384;
            }
            if (b2.G((i3 & 9363) == 9362, i3 & 1)) {
                b2.r();
                cnvVar3 = cnvVar2;
            } else {
                cnv cnvVar4 = i5 != 0 ? cnv.e : cnvVar2;
                irz.a(302339, new itr[]{isk.e(ofi.CATEGORY_FREE_FORM, (isj) b2.e(irz.c))}, ely.J(-235919571, new gkv(pjsVar, cnvVar4, mfdVar, str, 3, null), b2), b2, 390, 0);
                cnvVar3 = cnvVar4;
            }
            H = b2.H();
            if (H == null) {
                H.c = new hag(str, mfdVar, pjsVar, cnvVar3, i, i2, 0);
                return;
            }
            return;
        }
        cnvVar2 = cnvVar;
        if ((i2 & 16) == 0) {
        }
        if (b2.G((i3 & 9363) == 9362, i3 & 1)) {
        }
        H = b2.H();
        if (H == null) {
        }
    }

    public static void bo(cnv cnvVar, mfd mfdVar, pjs pjsVar, String str, cbl cblVar, int i) {
        int i2;
        int i3 = i & 6;
        cbl b2 = cblVar.b(-932155051);
        if (i3 == 0) {
            i2 = (true != b2.A(cnvVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != b2.C(mfdVar) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != b2.C(pjsVar) ? 128 : 256;
        }
        if ((i & 3072) == 0) {
            i2 |= true != b2.A(str) ? 1024 : 2048;
        }
        if ((i & 24576) == 0) {
            i2 |= true != b2.C(null) ? 8192 : 16384;
        }
        if (b2.G((i2 & 9363) != 9362, i2 & 1)) {
            bhy e2 = pz.e(b2);
            boolean a2 = hhp.a(hhp.a, b2);
            boolean z = !a2;
            bhy e3 = pz.e(b2);
            boolean v = zj.v(b2);
            long j = e3.H;
            long j2 = e3.a;
            int f = qc.f(j);
            lbg et = et(e3, v, qc.f(j2), 1, b2);
            lbg et2 = et(e3, v, qc.f(e3.p), 4, b2);
            lbg et3 = et(e3, v, qc.f(e3.F), 4, b2);
            boolean y = b2.y(f) | b2.A(et) | b2.A(et2) | b2.A(et3);
            cck cckVar = (cck) b2;
            Object P = cckVar.P();
            if (y || P == cbk.a) {
                P = new haj(Integer.valueOf(f), et, et2, et3);
                cckVar.Z(P);
            }
            haj hajVar = (haj) P;
            boolean A = b2.A(hajVar);
            Object P2 = cckVar.P();
            if (A || P2 == cbk.a) {
                P2 = hajVar.f();
                cckVar.Z(P2);
            }
            kyo kyoVar = (kyo) P2;
            boolean A2 = b2.A(hajVar);
            Object P3 = cckVar.P();
            if (A2 || P3 == cbk.a) {
                P3 = lpl.u(hajVar.e());
                cckVar.Z(P3);
            }
            Map map = (Map) P3;
            boolean B = b2.B(z);
            Object P4 = cckVar.P();
            if (B || P4 == cbk.a) {
                cdt cdtVar = new cdt(!a2 ? kyn.d : kyn.c, ces.c);
                cckVar.Z(cdtVar);
                P4 = cdtVar;
            }
            cdi cdiVar = (cdi) P4;
            Object P5 = cckVar.P();
            Object obj = cbk.a;
            if (P5 == obj) {
                P5 = new deo(cdiVar, 16);
                cckVar.Z(P5);
            }
            pkh pkhVar = (pkh) P5;
            pjs P6 = P(null, b2);
            cnv r = P6 != null ? ktx.r(cnvVar, kyoVar, es(cdiVar), map, pkhVar, P6, 0L, 400) : ktx.r(cnvVar, kyoVar, es(cdiVar), map, pkhVar, null, 0L, 432);
            czh b3 = alq.b(cng.e, true);
            int f2 = a.f(cckVar.z);
            cjx ad = cckVar.ad();
            cnv l = pr.l(b2, r);
            pjs pjsVar2 = dbp.a;
            b2.u();
            if (cckVar.y) {
                b2.i(pjsVar2);
            } else {
                b2.w();
            }
            cft.b(b2, b3, dbp.e);
            cft.b(b2, ad, dbp.d);
            cft.b(b2, Integer.valueOf(f2), dbp.f);
            cft.a(b2, dbp.g);
            cft.b(b2, l, dbp.c);
            boolean C = b2.C(mfdVar) | ((i2 & 896) == 256);
            Object P7 = cckVar.P();
            if (C || P7 == obj) {
                P7 = new gxw(mfdVar, pjsVar, 4);
                cckVar.Z(P7);
            }
            cnv p = aoj.p(aoj.c(cnv.e, 56.0f, Float.NaN), cng.n, 2);
            long j3 = e2.q;
            long g = qc.g(0);
            awa awaVar = awe.a;
            anv anvVar = ixg.a;
            kwq.be((pjs) P7, p, false, awaVar, ixg.c(g, j3, b2, 12), null, null, new anz(22.0f, 15.5f, 22.0f, 15.5f), ely.J(-833442657, new bpz(str, e2, 3), b2), b2, 817889328, 356);
            b2 = b2;
            cckVar.U(true);
        } else {
            b2.r();
        }
        cei H = b2.H();
        if (H != null) {
            H.c = new dsq(cnvVar, mfdVar, pjsVar, str, i, 8);
        }
    }

    /* JADX WARN: Type inference failed for: r4v14, types: [java.lang.Object, java.util.Map] */
    public static void bp(cnv cnvVar, mfd mfdVar, pjs pjsVar, String str, cbl cblVar, int i) {
        int i2;
        int i3;
        List list;
        kzm kzmVar;
        int i4 = i & 6;
        cbl b2 = cblVar.b(680113301);
        if (i4 == 0) {
            i2 = (true != b2.A(cnvVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != b2.C(mfdVar) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != b2.C(pjsVar) ? 128 : 256;
        }
        if ((i & 3072) == 0) {
            i2 |= true != b2.A(str) ? 1024 : 2048;
        }
        if ((i & 24576) == 0) {
            i2 |= true != b2.C(null) ? 8192 : 16384;
        }
        if (b2.G((i2 & 9363) != 9362, i2 & 1)) {
            bhy e2 = pz.e(b2);
            cnv p = aoj.p(aoj.c(cnvVar, 56.0f, Float.NaN), cng.n, 2);
            boolean a2 = hhp.a(hhp.a, b2);
            boolean z = !a2;
            bhy e3 = pz.e(b2);
            boolean v = zj.v(b2);
            long j = e3.a;
            int f = qc.f(j);
            boolean booleanValue = ((Boolean) b2.e(hho.b)).booleanValue();
            boolean A = b2.A(e3) | b2.B(v);
            cck cckVar = (cck) b2;
            Object P = cckVar.P();
            if (A || P == cbk.a) {
                int[] Q = otr.Q(f, qc.f(j), qc.f(e3.f), qc.f(e3.j), qc.f(e3.p), 1);
                i3 = f;
                int length = Q.length;
                if (length <= 2) {
                    list = pbt.aL(Q);
                } else {
                    ArrayList arrayList = new ArrayList(2);
                    int i5 = 0;
                    int i6 = 0;
                    while (i5 < length) {
                        int[] iArr = Q;
                        arrayList.add(Integer.valueOf(Q[i5]));
                        int i7 = i6 + 1;
                        int i8 = length;
                        if (i7 == 2) {
                            break;
                        }
                        i5++;
                        length = i8;
                        i6 = i7;
                        Q = iArr;
                    }
                    list = arrayList;
                }
                P = pbt.W(list);
                cckVar.Z(P);
            } else {
                i3 = f;
            }
            int[] iArr2 = (int[]) P;
            boolean y = b2.y(i3) | b2.A(iArr2) | b2.B(booleanValue) | b2.B(v);
            Object P2 = cckVar.P();
            if (y || P2 == cbk.a) {
                int i9 = iArr2[0];
                int i10 = iArr2[1];
                lbg lbgVar = new lbg(i9, i10, i10);
                P2 = booleanValue ? new kzy(Integer.valueOf(i3), lbgVar, v) : new kzp(Integer.valueOf(i3), lbgVar);
                cckVar.Z(P2);
            }
            kzp kzpVar = (kzp) P2;
            boolean A2 = b2.A(kzpVar);
            Object P3 = cckVar.P();
            if (A2 || P3 == cbk.a) {
                P3 = kzpVar.f();
                cckVar.Z(P3);
            }
            kyo kyoVar = (kyo) P3;
            boolean A3 = b2.A(kzpVar);
            Object P4 = cckVar.P();
            int i11 = 6;
            if (A3 || P4 == cbk.a) {
                lpl e4 = kzpVar.e();
                ?? r4 = e4.b;
                kzi kziVar = (kzi) r4.get(kyn.c);
                if (kziVar != null && (kzmVar = (kzm) pbt.A(kziVar.a(), 1)) != null) {
                    kzmVar.b = 1200L;
                }
                r4.put(kyn.d, kwq.l(new gwd(kzpVar, i11)));
                P4 = lpl.u(e4);
                cckVar.Z(P4);
            }
            Map map = (Map) P4;
            boolean B = b2.B(z);
            Object P5 = cckVar.P();
            if (B || P5 == cbk.a) {
                cdt cdtVar = new cdt(!a2 ? kyn.d : kyn.c, ces.c);
                cckVar.Z(cdtVar);
                P5 = cdtVar;
            }
            cdi cdiVar = (cdi) P5;
            Object P6 = cckVar.P();
            Object obj = cbk.a;
            if (P6 == obj) {
                P6 = new deo(cdiVar, 17);
                cckVar.Z(P6);
            }
            pkh pkhVar = (pkh) P6;
            pjs P7 = P(null, b2);
            cnv d2 = crm.d(P7 != null ? ktx.r(akt.p(p, 12.0f), kyoVar, er(cdiVar), map, pkhVar, P7, 0L, 400) : ktx.r(akt.p(p, 12.0f), kyoVar, er(cdiVar), map, pkhVar, null, 0L, 432), 0.0f, 0.0f, 0.0f, 0.0f, awe.a, true, 1042431);
            boolean C = b2.C(mfdVar) | ((i2 & 896) == 256);
            Object P8 = cckVar.P();
            if (C || P8 == obj) {
                P8 = new gxw(mfdVar, pjsVar, 5);
                cckVar.Z(P8);
            }
            cnv q = akt.q(zj.z(d2, true, null, null, (pjs) P8), 22.0f, 15.5f);
            czh b3 = alq.b(cng.e, false);
            int f2 = a.f(cckVar.z);
            cjx ad = cckVar.ad();
            cnv l = pr.l(b2, q);
            pjs pjsVar2 = dbp.a;
            b2.u();
            if (cckVar.y) {
                b2.i(pjsVar2);
            } else {
                b2.w();
            }
            cft.b(b2, b3, dbp.e);
            cft.b(b2, ad, dbp.d);
            cft.b(b2, Integer.valueOf(f2), dbp.f);
            cft.a(b2, dbp.g);
            cft.b(b2, l, dbp.c);
            bq(null, str, e2.b, b2, (i2 >> 6) & 112);
            cckVar.U(true);
        } else {
            b2.r();
        }
        cei H = b2.H();
        if (H != null) {
            H.c = new dsq(cnvVar, mfdVar, pjsVar, str, i, 9);
        }
    }

    public static void bq(cnv cnvVar, String str, long j, cbl cblVar, int i) {
        int i2;
        cnv cnvVar2;
        int i3 = i & 48;
        cbl b2 = cblVar.b(125703232);
        if (i3 == 0) {
            i2 = (true != b2.A(str) ? 16 : 32) | i;
        } else {
            i2 = i;
        }
        if ((i & 384) == 0) {
            i2 |= true != b2.z(j) ? 128 : 256;
        }
        if (b2.G((i2 & 145) != 144, i2 & 1)) {
            cns cnsVar = cnv.e;
            czh a2 = aoe.a(alj.d, cng.n, b2, 54);
            cck cckVar = (cck) b2;
            int f = a.f(cckVar.z);
            cjx ad = cckVar.ad();
            cnv l = pr.l(b2, cnsVar);
            pjs pjsVar = dbp.a;
            b2.u();
            if (cckVar.y) {
                b2.i(pjsVar);
            } else {
                b2.w();
            }
            cft.b(b2, a2, dbp.e);
            cft.b(b2, ad, dbp.d);
            cft.b(b2, Integer.valueOf(f), dbp.f);
            cft.a(b2, dbp.g);
            cft.b(b2, l, dbp.c);
            kwq.aU(dgg.f(R.drawable.pen_spark, b2, 0), akt.r(aoj.e(cnsVar, 24.0f), 0.0f, 0.0f, 8.0f, 0.0f), j, b2, ((i2 << 3) & 7168) | 440);
            b2.t(732747558);
            kwq.aL(str, null, j, null, 0L, null, 0L, null, 0L, 2, false, 1, 0, null, pz.h(b2).h, b2, ((i2 >> 3) & 14) | (i2 & 896), 24960, 110586);
            b2 = b2;
            cckVar.U(false);
            cckVar.U(true);
            cnvVar2 = cnsVar;
        } else {
            b2.r();
            cnvVar2 = cnvVar;
        }
        cei H = b2.H();
        if (H != null) {
            H.c = new bpt(cnvVar2, str, j, i, 3);
        }
    }

    public static void br(final gzu gzuVar, cnv cnvVar, cbl cblVar, int i) {
        int i2;
        int i3 = i & 6;
        cbl b2 = cblVar.b(-1943082493);
        int i4 = 2;
        if (i3 == 0) {
            i2 = (true != b2.A(gzuVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        int i5 = i2 | 48;
        if (b2.G((i5 & 3) != 2, i5 & 1)) {
            cnvVar = cnv.e;
            final int bP = ((drp) b2.e(dgv.f)).bP(40.0f);
            boolean y = b2.y(bP) | ((i5 & 14) == 4);
            cck cckVar = (cck) b2;
            Object P = cckVar.P();
            if (y || P == cbk.a) {
                P = new pkd() { // from class: haa
                    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Object, ogj] */
                    @Override // defpackage.pkd
                    public final Object a(Object obj) {
                        cd cdVar;
                        Context context = (Context) obj;
                        context.getClass();
                        Context context2 = context;
                        while (context2 != null) {
                            if (!(context2 instanceof cd)) {
                                if (!(context2 instanceof ContextWrapper)) {
                                    break;
                                }
                                context2 = ((ContextWrapper) context2).getBaseContext();
                                context2.getClass();
                            } else {
                                cdVar = (cd) context2;
                                break;
                            }
                        }
                        cdVar = null;
                        if (cdVar == null) {
                            throw new IllegalArgumentException("Context is not an activity. Make sure you are using an AppCompatActivity context.");
                        }
                        gzu gzuVar2 = gzuVar;
                        int i6 = bP;
                        SelectedAccountDisc selectedAccountDisc = (SelectedAccountDisc) LayoutInflater.from(context).inflate(R.layout.selected_account_disc_toolbar, (ViewGroup) new FrameLayout(context), false);
                        selectedAccountDisc.b(i6);
                        iqs iqsVar = gzuVar2.b;
                        jer jerVar = gzuVar2.a;
                        selectedAccountDisc.getClass();
                        jgz jgzVar = new jgz(jerVar);
                        boolean j = okh.a.b().j(selectedAccountDisc.getContext());
                        Object obj2 = iqsVar.d;
                        Object a2 = iqsVar.f.a();
                        a2.getClass();
                        jfv jfvVar = new jfv((mjc) obj2, (jgn) a2, jgzVar);
                        jfd jfdVar = new jfd(cdVar, jerVar, selectedAccountDisc, jfvVar, (mjc) iqsVar.e, j);
                        jov jovVar = jerVar.e;
                        grz grzVar = new grz(jovVar.n.e(selectedAccountDisc.getContext()), ecl.f(cdVar));
                        jgn jgnVar = jfvVar.a;
                        Object a3 = jgnVar.b().o.a();
                        a3.getClass();
                        if (((jhe) ((mjc) a3).e()) != null) {
                            throw null;
                        }
                        int i7 = 9;
                        hzt hztVar = new hzt(i7);
                        jhq a4 = jgnVar.b().a();
                        mjp aF = a4 != null ? mwd.aF(new jfb(grzVar, a4, jfvVar, selectedAccountDisc, 1)) : new hzt(10);
                        jhy b3 = jgnVar.b().b();
                        mjp aF2 = b3 != null ? mwd.aF(new jfb(grzVar, b3, jfvVar, selectedAccountDisc, 0)) : new hzt(11);
                        selectedAccountDisc.h = hztVar;
                        selectedAccountDisc.i = aF;
                        selectedAccountDisc.j = aF2;
                        selectedAccountDisc.k = j;
                        joz jozVar = jovVar.j;
                        jgnVar.b().l();
                        jes jesVar = jerVar.b;
                        if (jesVar.d()) {
                            iqsVar.c(jerVar);
                        } else {
                            jfc jfcVar = new jfc(jesVar, iqsVar, jerVar);
                            jesVar.e(jfcVar);
                            cdVar.I().b(new ls(jesVar, jfcVar, 4));
                        }
                        jfm i8 = jgnVar.b().i();
                        jbj jbjVar = jerVar.c;
                        Context context3 = selectedAccountDisc.getContext();
                        context3.getClass();
                        lpl lplVar = new lpl(context3, i8, jgnVar.b().k().ab());
                        AccountParticleDisc accountParticleDisc = selectedAccountDisc.b;
                        boolean ab = jgnVar.b().k().ab();
                        if (accountParticleDisc.o != ab) {
                            accountParticleDisc.o = ab;
                            accountParticleDisc.e = kwq.as(accountParticleDisc.getContext(), ab);
                            accountParticleDisc.a.j(ab);
                            accountParticleDisc.requestLayout();
                            accountParticleDisc.invalidate();
                        }
                        jbjVar.getClass();
                        accountParticleDisc.q.g(new jcl(lplVar, jbjVar));
                        kmn.c();
                        cd cdVar2 = jfdVar.a;
                        cdVar2.a();
                        jer jerVar2 = jfdVar.b;
                        SelectedAccountDisc selectedAccountDisc2 = jfdVar.d;
                        jfv jfvVar2 = jfdVar.c;
                        kmn.c();
                        jez jezVar = new jez(selectedAccountDisc2, new jex(cdVar2.a(), jerVar2, cdVar2, jfvVar2), jerVar2);
                        joz jozVar2 = jerVar2.e.j;
                        mjc.h(jerVar2.n);
                        jef jefVar = jfdVar.e;
                        SelectedAccountDisc selectedAccountDisc3 = jefVar.b;
                        jer jerVar3 = jefVar.a;
                        selectedAccountDisc3.e = jerVar3;
                        jtb jtbVar = jerVar3.k;
                        jtbVar.a(selectedAccountDisc3, 75245);
                        AccountParticleDisc accountParticleDisc2 = selectedAccountDisc3.b;
                        accountParticleDisc2.e();
                        accountParticleDisc2.i(selectedAccountDisc3.g);
                        accountParticleDisc2.f(jerVar3.i, jerVar3.c);
                        accountParticleDisc2.d(jtbVar);
                        selectedAccountDisc3.getResources().getDimensionPixelSize(R.dimen.og_apd_default_disc_min_touch_target_size);
                        accountParticleDisc2.a();
                        mjc mjcVar = jerVar3.e.b;
                        if (selectedAccountDisc3.k) {
                            selectedAccountDisc3.post(new u((FrameLayout) selectedAccountDisc3, (Object) jerVar3, (Object) cdVar2, 15));
                        } else {
                            selectedAccountDisc3.c(jerVar3, cdVar2);
                        }
                        em emVar = new em(jefVar, 6);
                        em emVar2 = new em(jefVar, 7);
                        selectedAccountDisc3.addOnAttachStateChangeListener(emVar);
                        selectedAccountDisc3.addOnAttachStateChangeListener(emVar2);
                        int[] iArr = eaf.a;
                        if (selectedAccountDisc3.isAttachedToWindow()) {
                            emVar.onViewAttachedToWindow(selectedAccountDisc3);
                            emVar2.onViewAttachedToWindow(selectedAccountDisc3);
                        }
                        jezVar.d = new jat(jfdVar, i7);
                        kmn.c();
                        int i9 = 3;
                        did didVar = new did(jezVar, (kwq) new jey(jezVar), 3);
                        View view = jezVar.a;
                        view.addOnAttachStateChangeListener(didVar);
                        if (view.isAttachedToWindow()) {
                            didVar.onViewAttachedToWindow(view);
                        }
                        view.setEnabled(jezVar.b.d());
                        jex jexVar = jezVar.c;
                        jfv jfvVar3 = jexVar.d;
                        view.setOnClickListener(new jec(jezVar, new jew(jexVar.b, jexVar.a, jexVar.c, jfvVar3.a, jfvVar3.b), i9));
                        return selectedAccountDisc;
                    }
                };
                cckVar.Z(P);
            }
            dss.b((pkd) P, akt.r(cnvVar, 8.0f, 0.0f, 0.0f, 0.0f), null, b2, 0);
        } else {
            b2.r();
        }
        cei H = b2.H();
        if (H != null) {
            H.c = new gxx(gzuVar, cnvVar, i, i4);
        }
    }

    public static /* synthetic */ gzt bs(nzb nzbVar) {
        nzh p = nzbVar.p();
        p.getClass();
        return (gzt) p;
    }

    public static void bt(String str, nzb nzbVar) {
        nzbVar.s();
        gzt gztVar = (gzt) nzbVar.b;
        gzt gztVar2 = gzt.a;
        gztVar.f = str;
    }

    public static void bu(String str, nzb nzbVar) {
        nzbVar.s();
        gzt gztVar = (gzt) nzbVar.b;
        gzt gztVar2 = gzt.a;
        gztVar.d = str;
    }

    public static void bv(String str, nzb nzbVar) {
        nzbVar.s();
        gzt gztVar = (gzt) nzbVar.b;
        gzt gztVar2 = gzt.a;
        gztVar.b = str;
    }

    public static void bw(ofi ofiVar, nzb nzbVar) {
        nzbVar.s();
        gzt gztVar = (gzt) nzbVar.b;
        gzt gztVar2 = gzt.a;
        gztVar.e = ofiVar.a();
    }

    public static /* synthetic */ void bx(nzb nzbVar) {
        nzbVar.s();
        gzt gztVar = (gzt) nzbVar.b;
        gzt gztVar2 = gzt.a;
        gztVar.c = oaq.a;
    }

    public static /* synthetic */ void by(nzb nzbVar) {
        List unmodifiableList = DesugarCollections.unmodifiableList(((gzt) nzbVar.b).c);
        unmodifiableList.getClass();
        new obp(unmodifiableList);
    }

    public static void bz(gzt gztVar, gzs gzsVar, hrw hrwVar, mfd mfdVar, pkd pkdVar, pjs pjsVar, pjs pjsVar2, cbl cblVar, int i) {
        int i2;
        gzs gzsVar2;
        pkd pkdVar2;
        pjs pjsVar3;
        int i3 = i & 6;
        cbl b2 = cblVar.b(-812286867);
        if (i3 == 0) {
            i2 = (true != b2.A(gztVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            gzsVar2 = gzsVar;
            i2 |= true != b2.A(gzsVar2) ? 16 : 32;
        } else {
            gzsVar2 = gzsVar;
        }
        if ((i & 384) == 0) {
            i2 |= true != ((i & 512) == 0 ? b2.A(hrwVar) : b2.C(hrwVar)) ? 128 : 256;
        }
        if ((i & 3072) == 0) {
            i2 |= true != b2.C(mfdVar) ? 1024 : 2048;
        }
        if ((i & 24576) == 0) {
            pkdVar2 = pkdVar;
            i2 |= true != b2.C(pkdVar2) ? 8192 : 16384;
        } else {
            pkdVar2 = pkdVar;
        }
        if ((196608 & i) == 0) {
            pjsVar3 = pjsVar;
            i2 |= true != b2.C(pjsVar3) ? 65536 : 131072;
        } else {
            pjsVar3 = pjsVar;
        }
        if ((1572864 & i) == 0) {
            i2 |= true != b2.C(pjsVar2) ? 524288 : 1048576;
        }
        if (b2.G((599187 & i2) != 599186, i2 & 1)) {
            boolean booleanValue = ((Boolean) b2.e(hho.a)).booleanValue();
            String d2 = dgg.d(R.string.widget_categories_pane_title, b2);
            cns cnsVar = cnv.e;
            boolean A = b2.A(d2);
            cck cckVar = (cck) b2;
            Object P = cckVar.P();
            if (A || P == cbk.a) {
                P = new has(d2, 12);
                cckVar.Z(P);
            }
            cnv m = aoj.m(djq.b(cnsVar, false, (pkd) P));
            czh a2 = aly.a(alj.c, cng.j, b2, 0);
            int i4 = i2;
            int f = a.f(cckVar.z);
            cjx ad = cckVar.ad();
            cnv l = pr.l(b2, m);
            pjs pjsVar4 = dbp.a;
            b2.u();
            if (cckVar.y) {
                b2.i(pjsVar4);
            } else {
                b2.w();
            }
            cft.b(b2, a2, dbp.e);
            cft.b(b2, ad, dbp.d);
            cft.b(b2, Integer.valueOf(f), dbp.f);
            cft.a(b2, dbp.g);
            cft.b(b2, l, dbp.c);
            bn(dgg.d(R.string.describe_widget_button, b2), mfdVar, pjsVar2, akt.r(aoj.n(cnsVar), 0.0f, true != booleanValue ? 0.0f : 8.0f, 0.0f, 12.0f), b2, ((i4 >> 6) & 112) | ((i4 >> 12) & 896), 16);
            bA(gztVar, gzsVar2, hrwVar, mfdVar, pkdVar2, pjsVar3, amb.b(cnsVar, 1.0f, true), b2, i4 & 524286);
            cckVar.U(true);
        } else {
            b2.r();
        }
        cei H = b2.H();
        if (H != null) {
            H.c = new hdd(gztVar, gzsVar, hrwVar, mfdVar, pkdVar, pjsVar, pjsVar2, i, 2);
        }
    }

    public static /* synthetic */ void c(hmv hmvVar, Context context, int i, hmq hmqVar) {
        AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(context);
        appWidgetManager.getClass();
        hmvVar.a(context, i, hmqVar, appWidgetManager);
    }

    public static cnv cA(cnv cnvVar, float f) {
        if (f <= 0.0f) {
            return cnvVar;
        }
        if (f >= 1.0f) {
            return crm.m(cnvVar, new big(9));
        }
        float p = pkv.p(1.0f - f, 0.0f, 1.0f);
        return crm.m(crm.c(crm.d(cnvVar, 0.0f, 0.0f, 0.0f, 0.0f, null, true, 1044479), new gue(p, 0)), new hdz(p, 1));
    }

    public static cnv cB(cnv cnvVar, uw uwVar) {
        return L(cnvVar, uwVar, vs.a, O());
    }

    public static void cC(final cnv cnvVar, final float f, final float f2, final boolean z, final pkd pkdVar, cbl cblVar, final int i) {
        cnv cnvVar2;
        int i2;
        float f3;
        gtv gtvVar;
        boolean z2;
        String d2;
        String d3;
        cns cnsVar;
        pjs pjsVar;
        cnv cnvVar3;
        int i3 = i & 6;
        cbl b2 = cblVar.b(-121235202);
        if (i3 == 0) {
            cnvVar2 = cnvVar;
            i2 = (true != b2.A(cnvVar2) ? 2 : 4) | i;
        } else {
            cnvVar2 = cnvVar;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != b2.x(f) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != b2.x(f2) ? 128 : 256;
        }
        if ((i & 3072) == 0) {
            i2 |= true != b2.B(z) ? 1024 : 2048;
        }
        if ((i & 24576) == 0) {
            i2 |= true != b2.C(pkdVar) ? 8192 : 16384;
        }
        if (b2.G((i2 & 9363) != 9362, i2 & 1)) {
            boolean a2 = hhp.a(hhp.a, b2);
            if (a2) {
                yp ypVar = gua.a;
                float p = pkv.p(f2, 0.0f, 1.0f);
                f3 = ((1.0f - p) * (-16.0f)) + (p * (-14.0f)) + 0.0f;
            } else {
                f3 = 0.0f;
            }
            b2.t(-157567666);
            if (a2) {
                cck cckVar = (cck) b2;
                Object P = cckVar.P();
                Object obj = cbk.a;
                if (P == obj) {
                    P = xy.a(0.0f);
                    cckVar.Z(P);
                }
                xx xxVar = (xx) P;
                pgt pgtVar = pgt.a;
                boolean C = b2.C(xxVar);
                Object P2 = cckVar.P();
                if (C || P2 == obj) {
                    P2 = new gta(xxVar, (pio) null, 3);
                    cckVar.Z(P2);
                }
                ccf.f(pgtVar, (pkh) P2, b2);
                Object P3 = cckVar.P();
                if (P3 == obj) {
                    P3 = ccf.a(pit.a, b2);
                    cckVar.Z(P3);
                }
                poy poyVar = (poy) P3;
                boolean A = b2.A(xxVar) | b2.A(poyVar);
                Object P4 = cckVar.P();
                if (A || P4 == obj) {
                    P4 = new gtv(xxVar, poyVar);
                    cckVar.Z(P4);
                }
                gtvVar = (gtv) P4;
                cckVar.U(false);
            } else {
                ((cck) b2).U(false);
                gtvVar = null;
            }
            if (gtvVar != null && gtvVar.a()) {
                b2.t(350351602);
                d2 = dgg.d(R.string.prompt_input_waiting_animation_action_pause, b2);
                z2 = false;
                ((cck) b2).U(false);
                b2.t(350564913);
                d3 = dgg.d(R.string.prompt_input_waiting_animation_state_playing, b2);
                ((cck) b2).U(false);
            } else {
                z2 = false;
                b2.t(350438898);
                d2 = dgg.d(R.string.prompt_input_waiting_animation_action_start, b2);
                ((cck) b2).U(false);
                b2.t(350653170);
                d3 = dgg.d(R.string.prompt_input_waiting_animation_state_paused, b2);
                ((cck) b2).U(false);
            }
            String d4 = dgg.d(R.string.prompt_input_waiting_animation_description, b2);
            cnv n = aoj.n(cnvVar2);
            czh b3 = alq.b(cng.e, z2);
            cck cckVar2 = (cck) b2;
            String str = d2;
            int f4 = a.f(cckVar2.z);
            cjx ad = cckVar2.ad();
            cnv l = pr.l(b2, n);
            pjs pjsVar2 = dbp.a;
            b2.u();
            if (cckVar2.y) {
                b2.i(pjsVar2);
            } else {
                b2.w();
            }
            cft.b(b2, b3, dbp.e);
            cft.b(b2, ad, dbp.d);
            cft.b(b2, Integer.valueOf(f4), dbp.f);
            cft.a(b2, dbp.g);
            cft.b(b2, l, dbp.c);
            cns cnsVar2 = cnv.e;
            cnv e2 = dge.e(aoj.e(new anq(f3), f), "PromptPreviewLoader");
            boolean A2 = b2.A(d4) | b2.C(gtvVar) | b2.A(d3);
            Object P5 = cckVar2.P();
            if (A2 || P5 == cbk.a) {
                P5 = new bor((Object) d4, (Object) gtvVar, (Object) d3, 15, (byte[]) null);
                cckVar2.Z(P5);
            }
            cnv b4 = djq.b(e2, false, (pkd) P5);
            if (gtvVar != null) {
                b2.t(322365209);
                Object P6 = cckVar2.P();
                Object obj2 = cbk.a;
                if (P6 == obj2) {
                    pjsVar = null;
                    P6 = new lv((byte[]) null, (byte[]) null);
                    cckVar2.Z(P6);
                } else {
                    pjsVar = null;
                }
                lv lvVar = (lv) P6;
                djl djlVar = new djl(0);
                boolean C2 = b2.C(gtvVar);
                Object P7 = cckVar2.P();
                if (C2 || P7 == obj2) {
                    P7 = new gkf(gtvVar, 20);
                    cckVar2.Z(P7);
                }
                cnvVar3 = zj.D(cnsVar2, lvVar, null, true, str, djlVar, (pjs) P7);
                cnsVar = cnsVar2;
                cckVar2.U(false);
            } else {
                cnsVar = cnsVar2;
                pjsVar = null;
                b2.t(322648580);
                cckVar2.U(false);
                cnvVar3 = cnsVar;
            }
            cnv a3 = b4.a(cnvVar3).a(pkdVar != null ? a.as(cnsVar, pkdVar) : cnsVar);
            hgh hghVar = hgh.c;
            if (gtvVar != null) {
                pjsVar = gtvVar.f;
            }
            hgo.b(a3, hghVar, null, pjsVar, z, b2, ((i2 << 6) & 458752) | 390, 8);
            cckVar2.U(true);
        } else {
            b2.r();
        }
        cei H = b2.H();
        if (H != null) {
            H.c = new pkh() { // from class: gub
                @Override // defpackage.pkh
                public final Object a(Object obj3, Object obj4) {
                    cbl cblVar2 = (cbl) obj3;
                    ((Integer) obj4).intValue();
                    cnv cnvVar4 = cnv.this;
                    int i4 = i | 1;
                    int i5 = 306783378 & i4;
                    int i6 = 613566756 & i4;
                    hob.cC(cnvVar4, f, f2, z, pkdVar, cblVar2, (i4 & (-920350135)) | i5 | (i6 >> 1) | ((i5 << 1) & i6));
                    return pgt.a;
                }
            };
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:78:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x00cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void cD(final gsn gsnVar, cnv cnvVar, float f, float f2, xc xcVar, uw uwVar, boolean z, pkd pkdVar, cbl cblVar, final int i, final int i2) {
        int i3;
        cnv cnvVar2;
        int i4;
        float f3;
        int i5;
        float f4;
        int i6;
        xc xcVar2;
        int i7;
        int i8;
        int i9;
        pkd pkdVar2;
        int i10;
        cbl cblVar2;
        final uw uwVar2;
        final cnv cnvVar3;
        final boolean z2;
        cei H;
        uw uwVar3;
        boolean z3;
        nyi nyiVar;
        gru gruVar;
        int i11 = i & 6;
        cbl b2 = cblVar.b(456457593);
        if (i11 == 0) {
            i3 = (true != b2.C(gsnVar) ? 2 : 4) | i;
        } else {
            i3 = i;
        }
        int i12 = i2 & 2;
        if (i12 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            cnvVar2 = cnvVar;
            i3 |= true != b2.A(cnvVar2) ? 16 : 32;
            i4 = i2 & 4;
            if (i4 == 0) {
                i3 |= 384;
            } else if ((i & 384) == 0) {
                f3 = f;
                i3 |= true != b2.x(f3) ? 128 : 256;
                i5 = i2 & 8;
                if (i5 != 0) {
                    i3 |= 3072;
                } else if ((i & 3072) == 0) {
                    f4 = f2;
                    i3 |= true != b2.x(f4) ? 1024 : 2048;
                    i6 = i2 & 16;
                    if (i6 == 0) {
                        i3 |= 24576;
                    } else if ((i & 24576) == 0) {
                        xcVar2 = xcVar;
                        i3 |= true != b2.A(xcVar2) ? 8192 : 16384;
                        i7 = i2 & 32;
                        if (i7 != 0) {
                            i3 |= 196608;
                        } else if ((i & 196608) == 0) {
                            i3 |= true != ((i & 262144) == 0 ? b2.A(uwVar) : b2.C(uwVar)) ? 65536 : 131072;
                        }
                        i8 = i2 & 64;
                        boolean z4 = i8 == 0;
                        if (i8 != 0) {
                            i3 |= 1572864;
                        } else if ((i & 1572864) == 0) {
                            i3 |= true != b2.B(z) ? 524288 : 1048576;
                        }
                        i9 = i2 & 128;
                        if (i9 != 0) {
                            i3 |= 12582912;
                        } else if ((12582912 & i) == 0) {
                            pkdVar2 = pkdVar;
                            i10 = i9;
                            i3 |= true != b2.C(pkdVar2) ? 4194304 : 8388608;
                            if (b2.G((4793491 & i3) == 4793490, i3 & 1)) {
                                cblVar2 = b2;
                                cblVar2.r();
                                uwVar2 = uwVar;
                                cnvVar3 = cnvVar2;
                                z2 = z;
                            } else {
                                if (i12 != 0) {
                                    cnvVar2 = cnv.e;
                                }
                                if (i4 != 0) {
                                    f3 = 180.0f;
                                }
                                if (i5 != 0) {
                                    f4 = 0.0f;
                                }
                                if (i6 != 0) {
                                    xcVar2 = null;
                                }
                                uw uwVar4 = i7 != 0 ? null : uwVar;
                                boolean z5 = (!z4) | z;
                                if (i10 != 0) {
                                    pkdVar2 = null;
                                }
                                gru gruVar2 = gsnVar.c;
                                gru gruVar3 = true == gsnVar.i() ? gruVar2 : null;
                                if (gruVar3 != null) {
                                    b2.t(462228400);
                                    if (gruVar2 == null || (nyiVar = cY(gsnVar, gruVar2)) == null) {
                                        nyiVar = nyi.d;
                                        nyiVar.getClass();
                                    }
                                    boolean A = b2.A(nyiVar);
                                    cck cckVar = (cck) b2;
                                    Object P = cckVar.P();
                                    if (A || P == cbk.a) {
                                        gruVar = gruVar3;
                                        cdt cdtVar = new cdt(phj.a, ces.c);
                                        cckVar.Z(cdtVar);
                                        P = cdtVar;
                                    } else {
                                        gruVar = gruVar3;
                                    }
                                    cdi cdiVar = (cdi) P;
                                    cnh cnhVar = cng.k;
                                    cnv n = aoj.n(cnvVar2);
                                    uw uwVar5 = uwVar4;
                                    czh a2 = aly.a(alj.c, cnhVar, b2, 48);
                                    int f5 = a.f(cckVar.z);
                                    cjx ad = cckVar.ad();
                                    cnv l = pr.l(b2, n);
                                    pjs pjsVar = dbp.a;
                                    b2.u();
                                    nyi nyiVar2 = nyiVar;
                                    if (cckVar.y) {
                                        b2.i(pjsVar);
                                    } else {
                                        b2.w();
                                    }
                                    cft.b(b2, a2, dbp.e);
                                    cft.b(b2, ad, dbp.d);
                                    cft.b(b2, Integer.valueOf(f5), dbp.f);
                                    cft.a(b2, dbp.g);
                                    cft.b(b2, l, dbp.c);
                                    uwVar3 = uwVar5;
                                    irz.a(316048, null, ely.J(2075439728, new guc(cdiVar, gruVar, gsnVar, xcVar2, uwVar5, nyiVar2, 0), b2), b2, 390, 2);
                                    cblVar2 = b2;
                                    cckVar.U(true);
                                    cckVar.U(false);
                                    z3 = z5;
                                } else {
                                    uwVar3 = uwVar4;
                                    cblVar2 = b2;
                                    if (him.d(cblVar2)) {
                                        z3 = z5;
                                        cblVar2.t(464090601);
                                        ((cck) cblVar2).U(false);
                                    } else {
                                        cblVar2.t(463864766);
                                        int i13 = i3 >> 3;
                                        int i14 = i3 >> 9;
                                        cC(cnvVar2, f3, f4, z5, pkdVar2, cblVar2, (i13 & 1022) | (i14 & 7168) | (i14 & 57344));
                                        z3 = z5;
                                        ((cck) cblVar2).U(false);
                                    }
                                }
                                uwVar2 = uwVar3;
                                cnvVar3 = cnvVar2;
                                z2 = z3;
                            }
                            final pkd pkdVar3 = pkdVar2;
                            final float f6 = f3;
                            final float f7 = f4;
                            final xc xcVar3 = xcVar2;
                            H = cblVar2.H();
                            if (H == null) {
                                H.c = new pkh() { // from class: gud
                                    @Override // defpackage.pkh
                                    public final Object a(Object obj, Object obj2) {
                                        cbl cblVar3 = (cbl) obj;
                                        ((Integer) obj2).intValue();
                                        gsn gsnVar2 = gsn.this;
                                        cnv cnvVar4 = cnvVar3;
                                        float f8 = f6;
                                        float f9 = f7;
                                        int i15 = i | 1;
                                        int i16 = 306783378 & i15;
                                        int i17 = 613566756 & i15;
                                        hob.cD(gsnVar2, cnvVar4, f8, f9, xcVar3, uwVar2, z2, pkdVar3, cblVar3, (i15 & (-920350135)) | i16 | (i17 >> 1) | ((i16 << 1) & i17), i2);
                                        return pgt.a;
                                    }
                                };
                                return;
                            }
                            return;
                        }
                        pkdVar2 = pkdVar;
                        i10 = i9;
                        if (b2.G((4793491 & i3) == 4793490, i3 & 1)) {
                        }
                        final pkd pkdVar32 = pkdVar2;
                        final float f62 = f3;
                        final float f72 = f4;
                        final xc xcVar32 = xcVar2;
                        H = cblVar2.H();
                        if (H == null) {
                        }
                    }
                    xcVar2 = xcVar;
                    i7 = i2 & 32;
                    if (i7 != 0) {
                    }
                    i8 = i2 & 64;
                    if (i8 == 0) {
                    }
                    if (i8 != 0) {
                    }
                    i9 = i2 & 128;
                    if (i9 != 0) {
                    }
                    pkdVar2 = pkdVar;
                    i10 = i9;
                    if (b2.G((4793491 & i3) == 4793490, i3 & 1)) {
                    }
                    final pkd pkdVar322 = pkdVar2;
                    final float f622 = f3;
                    final float f722 = f4;
                    final xc xcVar322 = xcVar2;
                    H = cblVar2.H();
                    if (H == null) {
                    }
                }
                f4 = f2;
                i6 = i2 & 16;
                if (i6 == 0) {
                }
                xcVar2 = xcVar;
                i7 = i2 & 32;
                if (i7 != 0) {
                }
                i8 = i2 & 64;
                if (i8 == 0) {
                }
                if (i8 != 0) {
                }
                i9 = i2 & 128;
                if (i9 != 0) {
                }
                pkdVar2 = pkdVar;
                i10 = i9;
                if (b2.G((4793491 & i3) == 4793490, i3 & 1)) {
                }
                final pkd pkdVar3222 = pkdVar2;
                final float f6222 = f3;
                final float f7222 = f4;
                final xc xcVar3222 = xcVar2;
                H = cblVar2.H();
                if (H == null) {
                }
            }
            f3 = f;
            i5 = i2 & 8;
            if (i5 != 0) {
            }
            f4 = f2;
            i6 = i2 & 16;
            if (i6 == 0) {
            }
            xcVar2 = xcVar;
            i7 = i2 & 32;
            if (i7 != 0) {
            }
            i8 = i2 & 64;
            if (i8 == 0) {
            }
            if (i8 != 0) {
            }
            i9 = i2 & 128;
            if (i9 != 0) {
            }
            pkdVar2 = pkdVar;
            i10 = i9;
            if (b2.G((4793491 & i3) == 4793490, i3 & 1)) {
            }
            final pkd pkdVar32222 = pkdVar2;
            final float f62222 = f3;
            final float f72222 = f4;
            final xc xcVar32222 = xcVar2;
            H = cblVar2.H();
            if (H == null) {
            }
        }
        cnvVar2 = cnvVar;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        f3 = f;
        i5 = i2 & 8;
        if (i5 != 0) {
        }
        f4 = f2;
        i6 = i2 & 16;
        if (i6 == 0) {
        }
        xcVar2 = xcVar;
        i7 = i2 & 32;
        if (i7 != 0) {
        }
        i8 = i2 & 64;
        if (i8 == 0) {
        }
        if (i8 != 0) {
        }
        i9 = i2 & 128;
        if (i9 != 0) {
        }
        pkdVar2 = pkdVar;
        i10 = i9;
        if (b2.G((4793491 & i3) == 4793490, i3 & 1)) {
        }
        final pkd pkdVar322222 = pkdVar2;
        final float f622222 = f3;
        final float f722222 = f4;
        final xc xcVar322222 = xcVar2;
        H = cblVar2.H();
        if (H == null) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v58 */
    public static void cE(final Boolean bool, final pkd pkdVar, final pjs pjsVar, final pjs pjsVar2, final pjs pjsVar3, final pjs pjsVar4, final boolean z, final boolean z2, cnv cnvVar, final boolean z3, final boolean z4, final ecb ecbVar, final pjs pjsVar5, hin hinVar, pki pkiVar, cbl cblVar, final int i, final int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        cbl cblVar2;
        final cnv cnvVar2;
        final hin hinVar2;
        final pki pkiVar2;
        int i7;
        cck cckVar;
        int i8;
        hin hinVar3;
        pki pkiVar3;
        cnv cnvVar3;
        cck cckVar2;
        Object gxfVar;
        cck cckVar3;
        boolean booleanValue;
        cck cckVar4;
        ecb ecbVar2;
        pjs pjsVar6 = pjsVar;
        int i9 = i & 6;
        cbl b2 = cblVar.b(877274979);
        if (i9 == 0) {
            i3 = (true != b2.A(bool) ? 2 : 4) | i;
        } else {
            i3 = i;
        }
        int i10 = i3;
        if ((i & 48) == 0) {
            i4 = i10 | (true != b2.C(pkdVar) ? 16 : 32);
        } else {
            i4 = i10;
        }
        int i11 = i4;
        if ((i & 384) == 0) {
            i11 |= true != b2.C(pjsVar6) ? 128 : 256;
        }
        if ((i & 3072) == 0) {
            i11 |= true != b2.C(pjsVar2) ? 1024 : 2048;
        }
        if ((i & 24576) == 0) {
            i11 |= true != b2.C(pjsVar3) ? 8192 : 16384;
        }
        if ((i & 196608) == 0) {
            i11 |= true != b2.C(pjsVar4) ? 65536 : 131072;
        }
        if ((1572864 & i) == 0) {
            i11 |= true != b2.B(z) ? 524288 : 1048576;
        }
        if ((i & 12582912) == 0) {
            i11 |= true != b2.B(z2) ? 4194304 : 8388608;
        }
        int i12 = i11 | 100663296;
        if ((805306368 & i) == 0) {
            i5 = 12582912;
            i12 |= true != b2.B(z3) ? 268435456 : 536870912;
        } else {
            i5 = 12582912;
        }
        if ((i2 & 6) == 0) {
            i6 = (true != b2.B(z4) ? 2 : 4) | i2;
        } else {
            i6 = i2;
        }
        if ((i2 & 48) == 0) {
            i6 |= true != b2.A(ecbVar) ? 16 : 32;
        }
        int i13 = i6 | 3456;
        if ((i2 & 24576) == 0) {
            i13 |= true == b2.C(pjsVar5) ? 16384 : 8192;
        }
        int i14 = i13 | 1769472;
        if ((i2 & i5) == 0) {
            i14 = i13 | 5963776;
        }
        int i15 = i14 | 100663296;
        if (b2.G(((i12 & 273228947) == 273228946 && (4202515 & i15) == 4202514) ? false : true, i12 & 1)) {
            int i16 = i15 & (-29360129);
            cck cckVar5 = (cck) b2;
            cckVar5.X(-127, null, 0, null);
            if ((i & 1) == 0 || b2.D()) {
                cns cnsVar = cnv.e;
                i7 = i12;
                cckVar = cckVar5;
                i8 = 0;
                hinVar3 = new hin(pjsVar, null, null, null, null, 30);
                pjsVar6 = pjsVar;
                pkiVar3 = gxb.a;
                cnvVar3 = cnsVar;
            } else {
                b2.r();
                cnvVar3 = cnvVar;
                hinVar3 = hinVar;
                pkiVar3 = pkiVar;
                i8 = 0;
                cckVar = cckVar5;
                i7 = i12;
            }
            b2.k();
            int i17 = i7 >> 3;
            kc.n(i8, pjsVar6, b2, i17 & 112, 1);
            final ady aC = ely.aC(b2);
            Object[] objArr = new Object[i8];
            int i18 = i15 & 896;
            Object P = cckVar.P();
            if (i18 == 256 || P == cbk.a) {
                P = new fmb(16);
                cckVar2 = cckVar;
                cckVar2.Z(P);
            } else {
                cckVar2 = cckVar;
            }
            cdi cdiVar = (cdi) ely.B(objArr, (pjs) P, b2, i8);
            boolean z5 = (z && z2) ? true : i8;
            Boolean valueOf = bool != null ? Boolean.valueOf(z5 & bool.booleanValue()) : null;
            boolean A = b2.A(cdiVar);
            Object P2 = cckVar2.P();
            if (A || P2 == cbk.a) {
                P2 = new gvb(cdiVar, 5);
                cckVar2.Z(P2);
            }
            int i19 = i7 >> 18;
            int i20 = (i16 >> 3) & 896;
            int i21 = i7 & 7168;
            int i22 = i7 & 57344;
            int i23 = i7 & 458752;
            pjs pjsVar7 = (pjs) P2;
            int i24 = i7;
            String d2 = dgg.d(R.string.personalization_button_setup_personalized_widgets, b2);
            String d3 = dgg.d(R.string.personalization_subtitle_google_must_be_default_assistant, b2);
            hin hinVar4 = hinVar3;
            String d4 = dgg.d(R.string.personalization_button_change_assistant, b2);
            String d5 = dgg.d(R.string.personalization_subtitle_select_connected_app, b2);
            pki pkiVar4 = pkiVar3;
            String d6 = dgg.d(R.string.personalization_button_connect_apps, b2);
            String d7 = dgg.d(R.string.personalization_radio_personalized_subtitle, b2);
            String d8 = dgg.d(R.string.personalization_button_view_connected_apps, b2);
            int i25 = (i19 & 126) | i20 | i21 | i22 | i23;
            cck cckVar6 = cckVar2;
            int i26 = 6;
            boolean A2 = ((((i25 & 14) ^ 6) > 4 && b2.B(z)) || (i25 & 6) == 4) | ((((i25 & 112) ^ 48) > 32 && b2.B(z2)) || (i25 & 48) == 32) | (((i25 & 896) ^ 384) > 256 && b2.A(null)) | ((((i25 & 7168) ^ 3072) > 2048 && b2.A(pjsVar2)) || (i25 & 3072) == 2048) | ((((57344 & i25) ^ 24576) > 16384 && b2.A(pjsVar3)) || (i25 & 24576) == 16384) | ((((i25 & 458752) ^ 196608) > 131072 && b2.A(pjsVar4)) || (i25 & 196608) == 131072) | b2.A(pjsVar7) | b2.A(d2) | b2.A(d3) | b2.A(d4) | b2.A(d5) | b2.A(d6) | b2.A(d7) | b2.A(d8);
            Object P3 = cckVar6.P();
            if (A2 || P3 == cbk.a) {
                gxfVar = !z ? !z2 ? new gxf(d7, d2, new gxw(pjsVar4, pjsVar7, 1)) : new gxc(d7, d3, d4, pjsVar2) : !z2 ? new gxd(d7, d5, d6, pjsVar3) : new gxe(d7, d8, pjsVar3);
                cckVar3 = cckVar6;
                cckVar3.Z(gxfVar);
            } else {
                gxfVar = P3;
                cckVar3 = cckVar6;
            }
            final gxg gxgVar = (gxg) gxfVar;
            cck cckVar7 = cckVar3;
            final Boolean bool2 = valueOf;
            cblVar2 = b2;
            final boolean z6 = z5;
            qv.b(dge.e(aoj.m(cnvVar3), "settings_screen"), ely.J(2057570087, new bju((Object) hinVar4, (Object) pjsVar, (Object) pkiVar4, 13, (byte[]) null), b2), null, ely.J(-2032443223, new deo(ecbVar, 15), b2), null, 0, pz.e(b2).E, 0L, null, ely.J(-1866430414, new pki() { // from class: gxt
                @Override // defpackage.pki
                public final Object a(Object obj, Object obj2, Object obj3) {
                    anv anvVar = (anv) obj;
                    cbl cblVar3 = (cbl) obj2;
                    int intValue = ((Integer) obj3).intValue();
                    anvVar.getClass();
                    if ((intValue & 6) == 0) {
                        intValue |= true != cblVar3.A(anvVar) ? 2 : 4;
                    }
                    if (cblVar3.G((intValue & 19) != 18, intValue & 1)) {
                        ady adyVar = aC;
                        pjs pjsVar8 = pjsVar5;
                        boolean z7 = z3;
                        gxg gxgVar2 = gxgVar;
                        boolean z8 = z4;
                        hob.cc(bool2, pkdVar, z6, z8, gxgVar2, z7, pjsVar8, akt.q(ely.aD(akt.o(ely.ac(aoj.m(cnv.e), new anp(ely.X(cblVar3), 15)), anvVar), adyVar, true, true), 24.0f, 0.0f), cblVar3, 0);
                    } else {
                        cblVar3.r();
                    }
                    return pgt.a;
                }
            }, cblVar2), cblVar2, 805309488, 436);
            booleanValue = ((Boolean) cdiVar.a()).booleanValue();
            if (booleanValue) {
                cblVar2.t(25986615);
                Object P4 = cckVar7.P();
                Object obj = cbk.a;
                if (P4 == obj) {
                    P4 = new ecb((byte[]) null, (byte[]) null, (byte[]) null);
                    cckVar4 = cckVar7;
                    cckVar4.Z(P4);
                } else {
                    cckVar4 = cckVar7;
                }
                ecb ecbVar3 = (ecb) P4;
                Object P5 = cckVar4.P();
                if (P5 == obj) {
                    P5 = ccf.a(pit.a, cblVar2);
                    cckVar4.Z(P5);
                }
                poy poyVar = (poy) P5;
                String d9 = dgg.d(R.string.setup_personalized_widgets_dialog_select_option_snackbar, cblVar2);
                boolean A3 = cblVar2.A(cdiVar);
                Object P6 = cckVar4.P();
                if (A3 || P6 == obj) {
                    P6 = new gvb(cdiVar, i26);
                    cckVar4.Z(P6);
                }
                pjs pjsVar8 = (pjs) P6;
                boolean A4 = cblVar2.A(cdiVar) | ((i24 & 112) == 32);
                Object P7 = cckVar4.P();
                if (A4 || P7 == obj) {
                    P7 = new exd(pkdVar, cdiVar, 20);
                    cckVar4.Z(P7);
                }
                pjs pjsVar9 = (pjs) P7;
                boolean C = cblVar2.C(poyVar) | cblVar2.A(d9);
                Object P8 = cckVar4.P();
                if (C || P8 == obj) {
                    P8 = new bgo((Object) poyVar, (Object) ecbVar3, (Object) d9, 17, (char[]) null);
                    ecbVar2 = ecbVar3;
                    cckVar4.Z(P8);
                } else {
                    ecbVar2 = ecbVar3;
                }
                gxn.c(pjsVar8, pjsVar3, pjsVar2, pjsVar9, z6, z2, z, null, (pjs) P8, ely.J(983356661, new bhj(ecbVar2, 14), cblVar2), cblVar2, ((i24 >> 9) & 112) | 805306368 | (i17 & 896) | ((i24 >> 6) & 458752) | (i24 & 3670016));
                cckVar4.U(false);
            } else {
                cblVar2.t(27193631);
                cckVar7.U(false);
            }
            hinVar2 = hinVar4;
            pkiVar2 = pkiVar4;
            cnvVar2 = cnvVar3;
        } else {
            cblVar2 = b2;
            cblVar2.r();
            cnvVar2 = cnvVar;
            hinVar2 = hinVar;
            pkiVar2 = pkiVar;
        }
        cei H = cblVar2.H();
        if (H != null) {
            H.c = new pkh() { // from class: gxs
                @Override // defpackage.pkh
                public final Object a(Object obj2, Object obj3) {
                    ((Integer) obj3).intValue();
                    Boolean bool3 = bool;
                    pkd pkdVar2 = pkdVar;
                    pjs pjsVar10 = pjsVar;
                    pjs pjsVar11 = pjsVar2;
                    pjs pjsVar12 = pjsVar3;
                    pjs pjsVar13 = pjsVar4;
                    boolean z7 = z;
                    boolean z8 = z2;
                    cnv cnvVar4 = cnvVar2;
                    boolean z9 = z3;
                    boolean z10 = z4;
                    int i27 = i;
                    ecb ecbVar4 = ecbVar;
                    int i28 = i2;
                    int i29 = i27 | 1;
                    int i30 = i28 & 306783378;
                    int i31 = i29 & 306783378;
                    int i32 = i31 << 1;
                    hin hinVar5 = hinVar2;
                    int i33 = i28 & 613566756;
                    int i34 = i29 & 613566756;
                    pki pkiVar5 = pkiVar2;
                    hob.cE(bool3, pkdVar2, pjsVar10, pjsVar11, pjsVar12, pjsVar13, z7, z8, cnvVar4, z9, z10, ecbVar4, pjsVar5, hinVar5, pkiVar5, (cbl) obj2, (i29 & (-920350135)) | i31 | (i34 >> 1) | (i32 & i34), (i28 & (-920350135)) | i30 | (i33 >> 1) | ((i30 << 1) & i33));
                    return pgt.a;
                }
            };
        }
    }

    public static float cF(drp drpVar, float f, float f2) {
        return f <= 0.0f ? drpVar.bK((f2 * Math.max(1.0f, drpVar.b())) + 0.0f) : f;
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0204  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void cG(final dqd dqdVar, final boolean z, final mfd mfdVar, final pkd pkdVar, final pkd pkdVar2, final int i, cnv cnvVar, boolean z2, boolean z3, boolean z4, boolean z5, cbl cblVar, final int i2, final int i3, final int i4) {
        int i5;
        boolean z6;
        mfd mfdVar2;
        int i6;
        cnv cnvVar2;
        boolean z7;
        int i7;
        cbl cblVar2;
        final boolean z8;
        final boolean z9;
        final boolean z10;
        final boolean z11;
        final cnv cnvVar3;
        boolean z12;
        boolean z13;
        boolean B;
        Object P;
        boolean z14;
        boolean z15;
        String d2;
        String str;
        aan a2;
        vf vfVar;
        int i8 = i2 & 6;
        cbl b2 = cblVar.b(-1727810283);
        if (i8 == 0) {
            i5 = (true != b2.A(dqdVar) ? 2 : 4) | i2;
        } else {
            i5 = i2;
        }
        if ((i2 & 48) == 0) {
            z6 = z;
            i5 |= true != b2.B(z6) ? 16 : 32;
        } else {
            z6 = z;
        }
        if ((i2 & 384) == 0) {
            mfdVar2 = mfdVar;
            i5 |= true != b2.C(mfdVar2) ? 128 : 256;
        } else {
            mfdVar2 = mfdVar;
        }
        if ((i2 & 3072) == 0) {
            i5 |= true != b2.C(pkdVar) ? 1024 : 2048;
        }
        if ((i2 & 24576) == 0) {
            i5 |= true != b2.C(pkdVar2) ? 8192 : 16384;
        }
        if ((196608 & i2) == 0) {
            i6 = i;
            i5 |= true != b2.y(i6) ? 65536 : 131072;
        } else {
            i6 = i;
        }
        int i9 = i4 & 64;
        if (i9 != 0) {
            i5 |= 1572864;
            cnvVar2 = cnvVar;
        } else {
            cnvVar2 = cnvVar;
            if ((i2 & 1572864) == 0) {
                i5 |= true != b2.A(cnvVar2) ? 524288 : 1048576;
            }
        }
        int i10 = i4 & 128;
        boolean z16 = i10 == 0;
        if (i10 != 0) {
            i5 |= 12582912;
        } else if ((i2 & 12582912) == 0) {
            i5 |= true != b2.B(z2) ? 4194304 : 8388608;
        }
        int i11 = i4 & 256;
        boolean z17 = i11 == 0;
        if (i11 != 0) {
            i5 |= 100663296;
        } else if ((i2 & 100663296) == 0) {
            i5 |= true != b2.B(z3) ? 33554432 : 67108864;
        }
        int i12 = i4 & 512;
        boolean z18 = i12 == 0;
        if (i12 != 0) {
            i5 |= 805306368;
        } else if ((i2 & 805306368) == 0) {
            i5 |= true != b2.B(z4) ? 268435456 : 536870912;
        }
        int i13 = i4 & 1024;
        boolean z19 = i13 == 0;
        if (i13 != 0) {
            i7 = i3 | 6;
            z7 = z19;
        } else if ((i3 & 6) == 0) {
            z7 = z19;
            i7 = i3 | (true != b2.B(z5) ? 2 : 4);
        } else {
            z7 = z19;
            i7 = i3;
        }
        if (b2.G(((306783379 & i5) == 306783378 && (i7 & 3) == 2) ? false : true, i5 & 1)) {
            if (i9 != 0) {
                cnvVar2 = cnv.e;
            }
            boolean z20 = z16 & z2;
            boolean z21 = z17 & z3;
            boolean z22 = z4 | (!z18);
            boolean z23 = z7 & z5;
            pjs z24 = z(150, null, b2, 6, 2);
            hrw hrwVar = (hrw) b2.e(dgv.m);
            cck cckVar = (cck) b2;
            Object P2 = cckVar.P();
            Object obj = cbk.a;
            if (P2 == obj) {
                P2 = new cpz();
                cckVar.Z(P2);
            }
            cpz cpzVar = (cpz) P2;
            uw uwVar = (uw) b2.e(hgo.b);
            if (uwVar == null || (a2 = uwVar.a()) == null || (vfVar = (vf) a2.h()) == null) {
                z12 = z21;
            } else {
                z12 = z21;
                if (vfVar != vf.b) {
                    z13 = false;
                    Boolean valueOf = Boolean.valueOf(z6);
                    Boolean valueOf2 = Boolean.valueOf(z22);
                    cnv cnvVar4 = cnvVar2;
                    boolean z25 = (i5 & 112) != 32;
                    boolean z26 = (i5 & 1879048192) == 536870912;
                    Boolean valueOf3 = Boolean.valueOf(z13);
                    B = z25 | z26 | b2.B(z13) | b2.A(hrwVar);
                    P = cckVar.P();
                    if (!B || P == obj) {
                        gtx gtxVar = new gtx(z6, z22, z13, cpzVar, hrwVar, null);
                        z14 = z22;
                        cckVar.Z(gtxVar);
                        P = gtxVar;
                    } else {
                        z14 = z22;
                    }
                    ccf.d(valueOf, valueOf2, valueOf3, (pkh) P, b2);
                    if (z12) {
                        z15 = false;
                        if (z20) {
                            b2.t(1726701386);
                            d2 = dgg.d(R.string.prompt_screen_hint_edit_flow, b2);
                            cckVar.U(false);
                        } else {
                            b2.t(1726703564);
                            d2 = dgg.d(R.string.prompt_screen_input_field_hint, b2);
                            cckVar.U(false);
                        }
                    } else {
                        b2.t(1726698771);
                        d2 = dgg.d(R.string.prompt_screen_hint_clarification_flow, b2);
                        z15 = false;
                        cckVar.U(false);
                    }
                    String str2 = d2;
                    if (z20 || !z23) {
                        b2.t(1988426971);
                        cckVar.U(z15);
                        str = null;
                    } else {
                        b2.t(1988349347);
                        String d3 = dgg.d(R.string.prompt_screen_send_button_edit_flow, b2);
                        cckVar.U(z15);
                        str = d3;
                    }
                    irz.a(315855, null, ely.J(-2006448529, new gvt(cnvVar4, dqdVar, str2, mfdVar2, pkdVar, z24, pkdVar2, cpzVar, i6, str, 1), b2), b2, 390, 2);
                    cblVar2 = b2;
                    z10 = z14;
                    cnvVar3 = cnvVar4;
                    z8 = z20;
                    z9 = z12;
                    z11 = z23;
                }
            }
            z13 = true;
            Boolean valueOf4 = Boolean.valueOf(z6);
            Boolean valueOf22 = Boolean.valueOf(z22);
            cnv cnvVar42 = cnvVar2;
            if ((i5 & 112) != 32) {
            }
            if ((i5 & 1879048192) == 536870912) {
            }
            Boolean valueOf32 = Boolean.valueOf(z13);
            B = z25 | z26 | b2.B(z13) | b2.A(hrwVar);
            P = cckVar.P();
            if (B) {
            }
            gtx gtxVar2 = new gtx(z6, z22, z13, cpzVar, hrwVar, null);
            z14 = z22;
            cckVar.Z(gtxVar2);
            P = gtxVar2;
            ccf.d(valueOf4, valueOf22, valueOf32, (pkh) P, b2);
            if (z12) {
            }
            String str22 = d2;
            if (z20) {
            }
            b2.t(1988426971);
            cckVar.U(z15);
            str = null;
            irz.a(315855, null, ely.J(-2006448529, new gvt(cnvVar42, dqdVar, str22, mfdVar2, pkdVar, z24, pkdVar2, cpzVar, i6, str, 1), b2), b2, 390, 2);
            cblVar2 = b2;
            z10 = z14;
            cnvVar3 = cnvVar42;
            z8 = z20;
            z9 = z12;
            z11 = z23;
        } else {
            cblVar2 = b2;
            cblVar2.r();
            z8 = z2;
            z9 = z3;
            z10 = z4;
            z11 = z5;
            cnvVar3 = cnvVar2;
        }
        cei H = cblVar2.H();
        if (H != null) {
            H.c = new pkh() { // from class: gtw
                @Override // defpackage.pkh
                public final Object a(Object obj2, Object obj3) {
                    ((Integer) obj3).intValue();
                    dqd dqdVar2 = dqd.this;
                    boolean z27 = z;
                    mfd mfdVar3 = mfdVar;
                    pkd pkdVar3 = pkdVar;
                    pkd pkdVar4 = pkdVar2;
                    int i14 = i;
                    cnv cnvVar5 = cnvVar3;
                    int i15 = i2;
                    boolean z28 = z8;
                    int i16 = i3;
                    int i17 = i15 | 1;
                    int i18 = i16 & 306783378;
                    int i19 = i18 << 1;
                    int i20 = 306783378 & i17;
                    boolean z29 = z10;
                    int i21 = i16 & 613566756;
                    int i22 = i16 & (-920350135);
                    int i23 = i17 & 613566756;
                    boolean z30 = z11;
                    hob.cG(dqdVar2, z27, mfdVar3, pkdVar3, pkdVar4, i14, cnvVar5, z28, z9, z29, z30, (cbl) obj2, (i17 & (-920350135)) | i20 | (i23 >> 1) | ((i20 << 1) & i23), i22 | i18 | (i21 >> 1) | (i19 & i21), i4);
                    return pgt.a;
                }
            };
        }
    }

    public static gty cH(float f, float f2, float f3, hhl hhlVar, drp drpVar, boolean z, boolean z2, boolean z3, float f4) {
        float max = f - Math.max(f4, f2);
        float min = Math.min(f3, f4);
        float bK = drpVar.bK(148.0f);
        Boolean valueOf = Boolean.valueOf(z2);
        valueOf.getClass();
        if (true != z3) {
            valueOf = null;
        }
        float f5 = max - hhlVar.a;
        boolean z4 = false;
        boolean z5 = min > 0.0f && f5 < bK;
        if (z5) {
            f5 += min;
        }
        if (z && (valueOf == null ? f5 >= bK : valueOf.booleanValue())) {
            z4 = true;
        }
        return new gty(z4, !z5);
    }

    public static gty cI(cfp cfpVar) {
        return (gty) cfpVar.a();
    }

    public static void cJ(final gsn gsnVar, final dqd dqdVar, final cnv cnvVar, final mfd mfdVar, final hin hinVar, final boolean z, final pkd pkdVar, final pkd pkdVar2, final boolean z2, final boolean z3, final boolean z4, final pkd pkdVar3, cbl cblVar, final int i, final int i2) {
        int i3;
        dqd dqdVar2;
        cnv cnvVar2;
        mfd mfdVar2;
        boolean z5;
        pkd pkdVar4;
        pkd pkdVar5;
        boolean z6;
        boolean z7;
        boolean z8;
        int i4;
        pkd pkdVar6;
        int i5;
        cbl cblVar2;
        dqdVar.getClass();
        cnvVar.getClass();
        pkdVar.getClass();
        int i6 = i & 6;
        cbl b2 = cblVar.b(-1503175418);
        if (i6 == 0) {
            i3 = (true != b2.C(gsnVar) ? 2 : 4) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            dqdVar2 = dqdVar;
            i3 |= true != b2.A(dqdVar2) ? 16 : 32;
        } else {
            dqdVar2 = dqdVar;
        }
        if ((i & 384) == 0) {
            cnvVar2 = cnvVar;
            i3 |= true != b2.A(cnvVar2) ? 128 : 256;
        } else {
            cnvVar2 = cnvVar;
        }
        if ((i & 3072) == 0) {
            mfdVar2 = mfdVar;
            i3 |= true != b2.C(mfdVar2) ? 1024 : 2048;
        } else {
            mfdVar2 = mfdVar;
        }
        if ((i & 24576) == 0) {
            i3 |= true != ((32768 & i) == 0 ? b2.A(hinVar) : b2.C(hinVar)) ? 8192 : 16384;
        }
        if ((196608 & i) == 0) {
            z5 = z;
            i3 |= true != b2.B(z5) ? 65536 : 131072;
        } else {
            z5 = z;
        }
        if ((1572864 & i) == 0) {
            pkdVar4 = pkdVar;
            i3 |= true != b2.C(pkdVar4) ? 524288 : 1048576;
        } else {
            pkdVar4 = pkdVar;
        }
        if ((12582912 & i) == 0) {
            pkdVar5 = pkdVar2;
            i3 |= true != b2.C(pkdVar5) ? 4194304 : 8388608;
        } else {
            pkdVar5 = pkdVar2;
        }
        if ((100663296 & i) == 0) {
            z6 = z2;
            i3 |= true != b2.B(z6) ? 33554432 : 67108864;
        } else {
            z6 = z2;
        }
        if ((805306368 & i) == 0) {
            z7 = z3;
            i3 |= true != b2.B(z7) ? 268435456 : 536870912;
        } else {
            z7 = z3;
        }
        if ((i2 & 6) == 0) {
            z8 = z4;
            i4 = i2 | (true != b2.B(z8) ? 2 : 4);
        } else {
            z8 = z4;
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            pkdVar6 = pkdVar3;
            i5 = i3;
            i4 |= true != b2.C(pkdVar6) ? 16 : 32;
        } else {
            pkdVar6 = pkdVar3;
            i5 = i3;
        }
        if (b2.G(((i5 & 306783379) == 306783378 && (i4 & 19) == 18) ? false : true, i5 & 1)) {
            int i7 = gsnVar.d != null ? 312291 : 301979;
            final mfd mfdVar3 = mfdVar2;
            final boolean z9 = z7;
            final cnv cnvVar3 = cnvVar2;
            final boolean z10 = z6;
            final dqd dqdVar3 = dqdVar2;
            final boolean z11 = z5;
            final boolean z12 = z8;
            final pkd pkdVar7 = pkdVar4;
            final pkd pkdVar8 = pkdVar6;
            final pkd pkdVar9 = pkdVar5;
            cjt J = ely.J(-1229485728, new pkh() { // from class: gts
                @Override // defpackage.pkh
                public final Object a(Object obj, Object obj2) {
                    String d2;
                    cbl cblVar3 = (cbl) obj;
                    int intValue = ((Integer) obj2).intValue();
                    if (cblVar3.G((intValue & 3) != 2, intValue & 1)) {
                        gsn gsnVar2 = gsn.this;
                        if (gsnVar2.g()) {
                            cblVar3.t(-128155971);
                            cblVar3.n();
                            d2 = null;
                        } else if (gsnVar2.f()) {
                            cblVar3.t(-419774922);
                            d2 = dgg.d(R.string.prompt_screen_title_edit_flow, cblVar3);
                            cblVar3.n();
                        } else {
                            cblVar3.t(-419772660);
                            d2 = dgg.d(R.string.prompt_screen_title, cblVar3);
                            cblVar3.n();
                        }
                        String str = gsnVar2.d;
                        if (str != null) {
                            cblVar3.t(-419766635);
                            cblVar3.n();
                        } else if (gsnVar2.f()) {
                            cblVar3.t(-419764967);
                            str = dgg.d(R.string.prompt_screen_subtitle_edit_flow, cblVar3);
                            cblVar3.n();
                        } else {
                            cblVar3.t(-419762609);
                            str = dgg.d(R.string.prompt_screen_subtitle, cblVar3);
                            cblVar3.n();
                        }
                        pkd pkdVar10 = pkdVar8;
                        boolean z13 = z12;
                        boolean z14 = z9;
                        boolean z15 = z10;
                        pkd pkdVar11 = pkdVar9;
                        pkd pkdVar12 = pkdVar7;
                        boolean z16 = z11;
                        hin hinVar2 = hinVar;
                        String str2 = d2;
                        hob.cK(str2, str, gsnVar2, dqdVar3, cnvVar3, gsnVar2.g, mfdVar3, hinVar2, z16, pkdVar12, pkdVar11, hinVar2.b, z15, z14, z13, pkdVar10, cblVar3, 0, 0);
                        gsi gsiVar = gsnVar2.k;
                        gsq gsqVar = gsnVar2.j;
                        if (gsiVar != null) {
                            cblVar3.t(-126430913);
                            hob.F(new hic(gsiVar.a), hinVar2.a, null, cblVar3, 8);
                            cblVar3.n();
                        } else if (gsqVar != null) {
                            cblVar3.t(-126131484);
                            hob.F(hid.a, hinVar2.a, null, cblVar3, 6);
                            cblVar3.n();
                        } else {
                            cblVar3.t(-125918142);
                            cblVar3.n();
                        }
                    } else {
                        cblVar3.r();
                    }
                    return pgt.a;
                }
            }, b2);
            cblVar2 = b2;
            irz.a(i7, null, J, cblVar2, 384, 2);
        } else {
            cblVar2 = b2;
            cblVar2.r();
        }
        cei H = cblVar2.H();
        if (H != null) {
            H.c = new pkh() { // from class: gtt
                @Override // defpackage.pkh
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    gsn gsnVar2 = gsn.this;
                    dqd dqdVar4 = dqdVar;
                    cnv cnvVar4 = cnvVar;
                    mfd mfdVar4 = mfdVar;
                    hin hinVar2 = hinVar;
                    boolean z13 = z;
                    pkd pkdVar10 = pkdVar;
                    pkd pkdVar11 = pkdVar2;
                    int i8 = i;
                    boolean z14 = z2;
                    int i9 = i2;
                    int i10 = i8 | 1;
                    int i11 = i9 & 306783378;
                    int i12 = 306783378 & i10;
                    int i13 = i12 << 1;
                    boolean z15 = z4;
                    int i14 = i9 & 613566756;
                    int i15 = i10 & 613566756;
                    pkd pkdVar12 = pkdVar3;
                    hob.cJ(gsnVar2, dqdVar4, cnvVar4, mfdVar4, hinVar2, z13, pkdVar10, pkdVar11, z14, z3, z15, pkdVar12, (cbl) obj, (i10 & (-920350135)) | i12 | (i15 >> 1) | (i13 & i15), (i9 & (-920350135)) | i11 | (i14 >> 1) | ((i11 << 1) & i14));
                    return pgt.a;
                }
            };
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:157:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x039f A[LOOP:0: B:178:0x039d->B:179:0x039f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:189:0x042a  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x043f  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x04b5  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x04bb  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0502  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0536  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0506  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x04b7  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0436  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x02ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void cK(final String str, final String str2, final gsn gsnVar, final dqd dqdVar, final cnv cnvVar, final boolean z, final mfd mfdVar, final hin hinVar, final boolean z2, final pkd pkdVar, final pkd pkdVar2, final pjs pjsVar, final boolean z3, final boolean z4, final boolean z5, final pkd pkdVar3, cbl cblVar, final int i, final int i2) {
        int i3;
        cbl cblVar2;
        boolean z6;
        cbt cbtVar;
        boolean z7;
        Object P;
        cfg cfgVar;
        Object P2;
        cdi cdiVar;
        int a2;
        int a3;
        boolean y;
        Object P3;
        drp drpVar;
        int c2;
        boolean B;
        cbl cblVar3;
        Object gurVar;
        int i4;
        boolean z8;
        cbt cbtVar2;
        drp drpVar2;
        boolean z9;
        boolean z10;
        int i5;
        boolean z11;
        boolean y2;
        gug gugVar;
        boolean B2;
        Object P4;
        float a4;
        Object P5;
        gug gugVar2;
        float f;
        final cfe cfeVar;
        boolean A;
        Object P6;
        cnv a5;
        Object P7;
        cck cckVar;
        int i6 = i & 6;
        cbl b2 = cblVar.b(-1173459302);
        int i7 = i6 == 0 ? (true != b2.A(str) ? 2 : 4) | i : i;
        if ((i & 48) == 0) {
            i7 |= true != b2.A(str2) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i7 |= true != b2.C(gsnVar) ? 128 : 256;
        }
        if ((i & 3072) == 0) {
            i7 |= true != b2.A(dqdVar) ? 1024 : 2048;
        }
        if ((i & 24576) == 0) {
            i7 |= true != b2.A(cnvVar) ? 8192 : 16384;
        }
        if ((i & 196608) == 0) {
            i3 = 196608;
            i7 |= true != b2.B(z) ? 65536 : 131072;
        } else {
            i3 = 196608;
        }
        if ((1572864 & i) == 0) {
            i7 |= true != b2.C(mfdVar) ? 524288 : 1048576;
        }
        if ((12582912 & i) == 0) {
            i7 |= true != ((16777216 & i) == 0 ? b2.A(hinVar) : b2.C(hinVar)) ? 4194304 : 8388608;
        }
        if ((100663296 & i) == 0) {
            i7 |= true != b2.B(z2) ? 33554432 : 67108864;
        }
        if ((805306368 & i) == 0) {
            i7 |= true != b2.C(pkdVar) ? 268435456 : 536870912;
        }
        int i8 = i7;
        int i9 = (i2 & 6) == 0 ? (true != b2.C(pkdVar2) ? 2 : 4) | i2 : i2;
        if ((i2 & 48) == 0) {
            i9 |= true != b2.C(pjsVar) ? 16 : 32;
        }
        if ((i2 & 384) == 0) {
            i9 |= true == b2.B(z3) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i9 |= true == b2.B(z4) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i9 |= true == b2.B(z5) ? 16384 : 8192;
        }
        if ((i2 & i3) == 0) {
            i9 |= true == b2.C(pkdVar3) ? 131072 : 65536;
        }
        int i10 = i9;
        if (b2.G(((i8 & 306783379) == 306783378 && (i10 & 74899) == 74898) ? false : true, i8 & 1)) {
            final xc xcVar = (xc) b2.e(hgo.a);
            final uw uwVar = (uw) b2.e(hgo.b);
            final ady aC = ely.aC(b2);
            boolean b3 = him.b(b2);
            boolean d2 = him.d(b2);
            cpr cprVar = (cpr) b2.e(dgv.g);
            hrw hrwVar = (hrw) b2.e(dgv.m);
            Integer valueOf = Integer.valueOf(((Configuration) b2.e(dfq.a)).orientation);
            boolean C = b2.C(cprVar) | b2.A(hrwVar);
            cck cckVar2 = (cck) b2;
            Object P8 = cckVar2.P();
            if (C || P8 == cbk.a) {
                P8 = new gny(cprVar, hrwVar, (pio) null, 2);
                cckVar2.Z(P8);
            }
            ccf.f(valueOf, (pkh) P8, b2);
            Object P9 = cckVar2.P();
            Object obj = cbk.a;
            if (P9 == obj) {
                P9 = new cdp(0.0f);
                cckVar2.Z(P9);
            }
            final cfe cfeVar2 = (cfe) P9;
            Object P10 = cckVar2.P();
            if (P10 == obj) {
                P10 = new cdp(0.0f);
                cckVar2.Z(P10);
            }
            final cfe cfeVar3 = (cfe) P10;
            Object P11 = cckVar2.P();
            if (P11 == obj) {
                P11 = new cdp(0.0f);
                cckVar2.Z(P11);
            }
            final cfe cfeVar4 = (cfe) P11;
            boolean C2 = b2.C(mfdVar) | ((i8 & 29360128) == 8388608 || ((i8 & 16777216) != 0 && b2.C(hinVar)));
            Object P12 = cckVar2.P();
            if (C2 || P12 == obj) {
                P12 = new exd(mfdVar, hinVar, 13);
                cckVar2.Z(P12);
            }
            pjs pjsVar2 = (pjs) P12;
            boolean a6 = him.a(b2);
            boolean i11 = gsnVar.i();
            boolean z12 = (i11 || d2) ? false : true;
            cbt cbtVar3 = dgv.f;
            drp drpVar3 = (drp) b2.e(cbtVar3);
            int i12 = i10 >> 6;
            gup gupVar = gus.a;
            drpVar3.getClass();
            Object P13 = cckVar2.P();
            if (P13 == obj) {
                z6 = a6;
                cdt cdtVar = new cdt(Boolean.valueOf(z5), ces.c);
                cckVar2.Z(cdtVar);
                P13 = cdtVar;
            } else {
                z6 = a6;
            }
            cdi cdiVar2 = (cdi) P13;
            Boolean valueOf2 = Boolean.valueOf(z5);
            int i13 = (i12 & 896) ^ 384;
            if (i13 <= 256 || !b2.B(z5)) {
                cbtVar = cbtVar3;
                if ((i12 & 384) != 256) {
                    z7 = false;
                    P = cckVar2.P();
                    if (!z7 || P == obj) {
                        P = new gyd(z5, cdiVar2, (pio) null, 1);
                        cckVar2.Z(P);
                    }
                    ccf.f(valueOf2, (pkh) P, b2);
                    cfgVar = (cfg) b2.e(hgo.c);
                    Object[] objArr = new Object[0];
                    P2 = cckVar2.P();
                    if (P2 != obj) {
                        cdiVar = cdiVar2;
                        P2 = new fmb(14);
                        cckVar2.Z(P2);
                    } else {
                        cdiVar = cdiVar2;
                    }
                    cfg cfgVar2 = (cfg) ely.B(objArr, (pjs) P2, b2, 48);
                    if (cfgVar == null) {
                        cfgVar = cfgVar2;
                    }
                    a2 = ely.V(b2).a(drpVar3);
                    a3 = ely.W(b2).a(drpVar3);
                    Integer valueOf3 = Integer.valueOf(a3);
                    y = b2.y(a3) | b2.A(cfgVar);
                    P3 = cckVar2.P();
                    if (!y || P3 == obj) {
                        drpVar = drpVar3;
                        P3 = new guq(a3, cfgVar, null);
                        cckVar2.Z(P3);
                    } else {
                        drpVar = drpVar3;
                    }
                    ccf.f(valueOf3, (pkh) P3, b2);
                    c2 = a3 <= 0 ? a3 : cfgVar.c();
                    Object[] objArr2 = {Boolean.valueOf(b3), Integer.valueOf(a2), Integer.valueOf(c2), Integer.valueOf(a3), valueOf2};
                    B = b2.B(b3) | b2.y(c2) | b2.y(a2) | ((i13 <= 256 && b2.B(z5)) || (i12 & 384) == 256) | b2.y(a3);
                    Object P14 = cckVar2.P();
                    if (!B || P14 == obj) {
                        cblVar3 = b2;
                        i4 = c2;
                        z8 = i11;
                        cbtVar2 = cbtVar;
                        drpVar2 = drpVar;
                        z9 = z12;
                        z10 = true;
                        i5 = a2;
                        gurVar = new gur(b3, i4, i5, z5, a3, cdiVar, null);
                        z11 = b3;
                        a3 = a3;
                        cckVar2.Z(gurVar);
                    } else {
                        gurVar = P14;
                        cblVar3 = b2;
                        z11 = b3;
                        i4 = c2;
                        z8 = i11;
                        cbtVar2 = cbtVar;
                        drpVar2 = drpVar;
                        z9 = z12;
                        z10 = true;
                        i5 = a2;
                    }
                    pis pisVar = cckVar2.x;
                    pkh pkhVar = (pkh) gurVar;
                    Object[] copyOf = Arrays.copyOf(objArr2, 5);
                    y2 = cblVar3.y(copyOf.length);
                    for (Object obj2 : copyOf) {
                        y2 |= cblVar3.A(obj2);
                    }
                    Object P15 = cckVar2.P();
                    if (!y2 || P15 == obj) {
                        cckVar2.Z(new ccy(pisVar, pkhVar));
                    }
                    gugVar = new gug(cdiVar, i4, i5, a3, z5);
                    B2 = cblVar3.B(gugVar.a());
                    P4 = cckVar2.P();
                    if (!B2 || P4 == obj) {
                        P4 = Boolean.valueOf((!gugVar.a() || z3) ? z10 : false);
                        cckVar2.Z(P4);
                    }
                    final boolean booleanValue = ((Boolean) P4).booleanValue();
                    final boolean h = gsnVar.h();
                    boolean g = gsnVar.g();
                    final boolean a7 = gugVar.a();
                    final int i14 = gugVar.a;
                    cfeVar3.getClass();
                    cfeVar2.getClass();
                    cfeVar4.getClass();
                    final drp drpVar4 = (drp) cblVar3.e(cbtVar2);
                    cbt cbtVar4 = dgv.q;
                    final dhx dhxVar = (dhx) cblVar3.e(cbtVar4);
                    final aow Z = ely.Z(cblVar3);
                    final aow X = ely.X(cblVar3);
                    final aow W = ely.W(cblVar3);
                    a4 = W.a(drpVar4);
                    P5 = cckVar2.P();
                    if (P5 != obj) {
                        gugVar2 = gugVar;
                        f = 0.0f;
                        P5 = new cdp(0.0f);
                        cckVar2.Z(P5);
                    } else {
                        gugVar2 = gugVar;
                        f = 0.0f;
                    }
                    cfeVar = (cfe) P5;
                    if (a4 > f) {
                        cfeVar.h(a4);
                    }
                    A = cblVar3.A(drpVar4) | cblVar3.B(z9) | cblVar3.B(h) | cblVar3.B(z8) | cblVar3.B(g) | cblVar3.B(a7) | cblVar3.y(i14) | cblVar3.B(booleanValue);
                    P6 = cckVar2.P();
                    if (!A || P6 == obj) {
                        final boolean z13 = z9;
                        pjs pjsVar3 = new pjs() { // from class: gtz
                            @Override // defpackage.pjs
                            public final Object a() {
                                int i15;
                                dhx dhxVar2 = dhx.this;
                                cfe cfeVar5 = cfeVar;
                                cfe cfeVar6 = cfeVar4;
                                cfe cfeVar7 = cfeVar2;
                                float c3 = cfeVar3.c();
                                float c4 = cfeVar7.c();
                                float c5 = cfeVar6.c();
                                float c6 = cfeVar5.c();
                                dhxVar2.getClass();
                                drp drpVar5 = drpVar4;
                                drpVar5.getClass();
                                float a8 = W.a(drpVar5);
                                if (a7 && (i15 = i14) > 0) {
                                    a8 = Math.max(a8, i15);
                                }
                                float f2 = a8;
                                boolean z14 = h;
                                aow aowVar = X;
                                aow aowVar2 = Z;
                                long a9 = dhxVar2.a() & 4294967295L;
                                float a10 = aowVar.a(drpVar5);
                                float d3 = aowVar2.d(drpVar5);
                                float cF = z14 ? hob.cF(drpVar5, c5, 86.0f) : 0.0f;
                                boolean z15 = true;
                                if (c4 > 0.0f && c3 > 0.0f && (!z14 || c5 > 0.0f)) {
                                    z15 = false;
                                }
                                float bK = drpVar5.bK(64.0f) + d3;
                                float cF2 = hob.cF(drpVar5, c3, 88.0f);
                                float bK2 = cF > 0.0f ? drpVar5.bK(14.0f) + cF : 0.0f;
                                boolean z16 = booleanValue;
                                boolean z17 = z13;
                                hhl hhlVar = new hhl(bK, cF2, bK2, hob.cF(drpVar5, c4, 76.0f));
                                float f3 = (int) a9;
                                gty cH = hob.cH(f3, a10, cF, hhlVar, drpVar5, z17, z16, z15, f2);
                                if (f2 > 0.0f) {
                                    hob.cH(f3, a10, cF, hhlVar, drpVar5, z17, z16, z15, 0.0f);
                                }
                                return new gty(cH.a, (f2 > 0.0f ? cH : hob.cH(f3, a10, cF, hhlVar, drpVar5, z17, z16, z15, hob.cF(drpVar5, c6, 330.0f))).b);
                            }
                        };
                        ckb ckbVar = cfm.a;
                        P6 = new cca(pjsVar3, null);
                        cckVar2.Z(P6);
                    }
                    final cfp cfpVar = (cfp) P6;
                    final int i15 = ((float) ((int) (((dhx) cblVar3.e(cbtVar4)).a() & 4294967295L))) <= drpVar2.bK(700.0f) ? 7 : 3;
                    if (!z6) {
                        z9 = cI(cfpVar).a;
                    }
                    long j = pz.e(cblVar3).E;
                    final hfj aq = aq(!((Boolean) cblVar3.e(hho.a)).booleanValue(), z9, cblVar3, 28);
                    a5 = aoj.m(cnvVar).a(new abv(j, null, crw.a, 2));
                    czh b4 = alq.b(cng.a, false);
                    int f2 = a.f(cckVar2.z);
                    cjx ad = cckVar2.ad();
                    cnv l = pr.l(cblVar3, a5);
                    pjs pjsVar4 = dbp.a;
                    cblVar3.u();
                    if (cckVar2.y) {
                        cblVar3.w();
                    } else {
                        cblVar3.i(pjsVar4);
                    }
                    cft.b(cblVar3, b4, dbp.e);
                    cft.b(cblVar3, ad, dbp.d);
                    cft.b(cblVar3, Integer.valueOf(f2), dbp.f);
                    cft.a(cblVar3, dbp.g);
                    cft.b(cblVar3, l, dbp.c);
                    cnv ap = ap(aoj.m(cnv.e), aq);
                    P7 = cckVar2.P();
                    if (P7 == obj) {
                        P7 = new exx(20);
                        cckVar2.Z(P7);
                    }
                    cnv b5 = djq.b(ap, false, (pkd) P7);
                    cjt J = ely.J(-1009317872, new gxj(hinVar, pjsVar2, z4, z2, 1), cblVar3);
                    cbl cblVar4 = cblVar3;
                    final boolean z14 = z6;
                    final gug gugVar3 = gugVar2;
                    cjt J2 = ely.J(-1906774171, new pki() { // from class: gtp
                        @Override // defpackage.pki
                        public final Object a(Object obj3, Object obj4, Object obj5) {
                            cnv cnvVar2;
                            boolean z15;
                            anv anvVar = (anv) obj3;
                            cbl cblVar5 = (cbl) obj4;
                            int intValue = ((Integer) obj5).intValue();
                            anvVar.getClass();
                            if ((intValue & 6) == 0) {
                                intValue |= true != cblVar5.A(anvVar) ? 2 : 4;
                            }
                            if (cblVar5.G((intValue & 19) != 18, intValue & 1)) {
                                gsn gsnVar2 = gsn.this;
                                boolean z16 = (gsnVar2.h() || (gsnVar2.f() && gsnVar2.i())) ? false : true;
                                cfe cfeVar5 = cfeVar2;
                                hfj hfjVar = aq;
                                pjs pjsVar5 = pjsVar;
                                int i16 = i15;
                                pkd pkdVar4 = pkdVar2;
                                pkd pkdVar5 = pkdVar;
                                mfd mfdVar2 = mfdVar;
                                boolean z17 = z;
                                ady adyVar = aC;
                                dqd dqdVar2 = dqdVar;
                                String str3 = str2;
                                String str4 = str;
                                if (z14) {
                                    cblVar5.t(528252296);
                                    cnv a8 = aoz.a(ely.ab(akt.o(ely.ac(cnv.e, new anp(ely.X(cblVar5), 15)), anvVar), anvVar));
                                    Object f3 = cblVar5.f();
                                    Object obj6 = cbk.a;
                                    if (f3 == obj6) {
                                        f3 = new gtu(0);
                                        cblVar5.v(f3);
                                    }
                                    cvl cvlVar = (cvl) f3;
                                    Object f4 = cblVar5.f();
                                    if (f4 == obj6) {
                                        f4 = new gtm(cfeVar5, 5);
                                        cblVar5.v(f4);
                                    }
                                    guv.e(str4, str3, gsnVar2, dqdVar2, adyVar, a8, z17, mfdVar2, cvlVar, pkdVar5, pkdVar4, i16, (pkd) f4, pjsVar5, hfjVar.h, z16, cblVar5, 100663296, 384);
                                    cblVar5.n();
                                } else {
                                    cfp cfpVar2 = cfpVar;
                                    cblVar5.t(529289835);
                                    cnv ab = ely.ab(akt.o(ely.ac(cnv.e, new anp(ely.X(cblVar5), 15)), anvVar), anvVar);
                                    boolean z18 = hob.cI(cfpVar2).a;
                                    hob.cI(cfpVar2);
                                    hob.cI(cfpVar2);
                                    boolean z19 = hob.cI(cfpVar2).b;
                                    pkd pkdVar6 = hfjVar.h;
                                    Object f5 = cblVar5.f();
                                    Object obj7 = cbk.a;
                                    if (f5 == obj7) {
                                        cnvVar2 = ab;
                                        f5 = new gtm(cfeVar5, 2);
                                        cblVar5.v(f5);
                                    } else {
                                        cnvVar2 = ab;
                                    }
                                    pkd pkdVar7 = (pkd) f5;
                                    Object f6 = cblVar5.f();
                                    if (f6 == obj7) {
                                        z15 = z18;
                                        gtm gtmVar = new gtm(cfeVar3, 3);
                                        cblVar5.v(gtmVar);
                                        f6 = gtmVar;
                                    } else {
                                        z15 = z18;
                                    }
                                    pkd pkdVar8 = (pkd) f6;
                                    Object f7 = cblVar5.f();
                                    if (f7 == obj7) {
                                        gtm gtmVar2 = new gtm(cfeVar4, 4);
                                        cblVar5.v(gtmVar2);
                                        f7 = gtmVar2;
                                    }
                                    pkd pkdVar9 = pkdVar3;
                                    cnv cnvVar3 = cnvVar2;
                                    gus.d(str4, str3, gsnVar2, dqdVar2, adyVar, cnvVar3, z17, mfdVar2, pkdVar5, pkdVar4, i16, pkdVar7, pjsVar5, xcVar, uwVar, z15, z19, pkdVar8, (pkd) f7, gugVar3, pkdVar6, z16, pkdVar9, cblVar5, 0, 805306416, 6);
                                    cblVar5.n();
                                }
                            } else {
                                cblVar5.r();
                            }
                            return pgt.a;
                        }
                    }, cblVar4);
                    cblVar2 = cblVar4;
                    kwq.aN(b5, J, null, null, null, 0, qc.g(0), 0L, null, J2, cblVar2, 806879280, 444);
                    if (d2 || !z11) {
                        cckVar = cckVar2;
                        cblVar2.t(-884087186);
                        cckVar.U(false);
                    } else {
                        cblVar2.t(-884445639);
                        int i16 = i8 >> 9;
                        int i17 = i8 >> 12;
                        cL(dqdVar, z, mfdVar, i15, gsnVar.f(), gsnVar.d != null, pkdVar, pkdVar2, null, cblVar2, (i16 & 14) | (i17 & 112) | (i17 & 896) | (i16 & 3670016) | ((i10 << 21) & 29360128));
                        cblVar2 = cblVar2;
                        cckVar = cckVar2;
                        cckVar.U(false);
                    }
                    cckVar.U(true);
                }
            } else {
                cbtVar = cbtVar3;
            }
            z7 = true;
            P = cckVar2.P();
            if (!z7) {
            }
            P = new gyd(z5, cdiVar2, (pio) null, 1);
            cckVar2.Z(P);
            ccf.f(valueOf2, (pkh) P, b2);
            cfgVar = (cfg) b2.e(hgo.c);
            Object[] objArr3 = new Object[0];
            P2 = cckVar2.P();
            if (P2 != obj) {
            }
            cfg cfgVar22 = (cfg) ely.B(objArr3, (pjs) P2, b2, 48);
            if (cfgVar == null) {
            }
            a2 = ely.V(b2).a(drpVar3);
            a3 = ely.W(b2).a(drpVar3);
            Integer valueOf32 = Integer.valueOf(a3);
            y = b2.y(a3) | b2.A(cfgVar);
            P3 = cckVar2.P();
            if (y) {
            }
            drpVar = drpVar3;
            P3 = new guq(a3, cfgVar, null);
            cckVar2.Z(P3);
            ccf.f(valueOf32, (pkh) P3, b2);
            if (a3 <= 0) {
            }
            Object[] objArr22 = {Boolean.valueOf(b3), Integer.valueOf(a2), Integer.valueOf(c2), Integer.valueOf(a3), valueOf2};
            B = b2.B(b3) | b2.y(c2) | b2.y(a2) | ((i13 <= 256 && b2.B(z5)) || (i12 & 384) == 256) | b2.y(a3);
            Object P142 = cckVar2.P();
            if (B) {
            }
            cblVar3 = b2;
            i4 = c2;
            z8 = i11;
            cbtVar2 = cbtVar;
            drpVar2 = drpVar;
            z9 = z12;
            z10 = true;
            i5 = a2;
            gurVar = new gur(b3, i4, i5, z5, a3, cdiVar, null);
            z11 = b3;
            a3 = a3;
            cckVar2.Z(gurVar);
            pis pisVar2 = cckVar2.x;
            pkh pkhVar2 = (pkh) gurVar;
            Object[] copyOf2 = Arrays.copyOf(objArr22, 5);
            y2 = cblVar3.y(copyOf2.length);
            while (r12 < r10) {
            }
            Object P152 = cckVar2.P();
            if (!y2) {
            }
            cckVar2.Z(new ccy(pisVar2, pkhVar2));
            gugVar = new gug(cdiVar, i4, i5, a3, z5);
            B2 = cblVar3.B(gugVar.a());
            P4 = cckVar2.P();
            if (!B2) {
            }
            P4 = Boolean.valueOf((!gugVar.a() || z3) ? z10 : false);
            cckVar2.Z(P4);
            final boolean booleanValue2 = ((Boolean) P4).booleanValue();
            final boolean h2 = gsnVar.h();
            boolean g2 = gsnVar.g();
            final boolean a72 = gugVar.a();
            final int i142 = gugVar.a;
            cfeVar3.getClass();
            cfeVar2.getClass();
            cfeVar4.getClass();
            final drp drpVar42 = (drp) cblVar3.e(cbtVar2);
            cbt cbtVar42 = dgv.q;
            final dhx dhxVar2 = (dhx) cblVar3.e(cbtVar42);
            final aow Z2 = ely.Z(cblVar3);
            final aow X2 = ely.X(cblVar3);
            final aow W2 = ely.W(cblVar3);
            a4 = W2.a(drpVar42);
            P5 = cckVar2.P();
            if (P5 != obj) {
            }
            cfeVar = (cfe) P5;
            if (a4 > f) {
            }
            A = cblVar3.A(drpVar42) | cblVar3.B(z9) | cblVar3.B(h2) | cblVar3.B(z8) | cblVar3.B(g2) | cblVar3.B(a72) | cblVar3.y(i142) | cblVar3.B(booleanValue2);
            P6 = cckVar2.P();
            if (!A) {
            }
            final boolean z132 = z9;
            pjs pjsVar32 = new pjs() { // from class: gtz
                @Override // defpackage.pjs
                public final Object a() {
                    int i152;
                    dhx dhxVar22 = dhx.this;
                    cfe cfeVar5 = cfeVar;
                    cfe cfeVar6 = cfeVar4;
                    cfe cfeVar7 = cfeVar2;
                    float c3 = cfeVar3.c();
                    float c4 = cfeVar7.c();
                    float c5 = cfeVar6.c();
                    float c6 = cfeVar5.c();
                    dhxVar22.getClass();
                    drp drpVar5 = drpVar42;
                    drpVar5.getClass();
                    float a8 = W2.a(drpVar5);
                    if (a72 && (i152 = i142) > 0) {
                        a8 = Math.max(a8, i152);
                    }
                    float f22 = a8;
                    boolean z142 = h2;
                    aow aowVar = X2;
                    aow aowVar2 = Z2;
                    long a9 = dhxVar22.a() & 4294967295L;
                    float a10 = aowVar.a(drpVar5);
                    float d3 = aowVar2.d(drpVar5);
                    float cF = z142 ? hob.cF(drpVar5, c5, 86.0f) : 0.0f;
                    boolean z15 = true;
                    if (c4 > 0.0f && c3 > 0.0f && (!z142 || c5 > 0.0f)) {
                        z15 = false;
                    }
                    float bK = drpVar5.bK(64.0f) + d3;
                    float cF2 = hob.cF(drpVar5, c3, 88.0f);
                    float bK2 = cF > 0.0f ? drpVar5.bK(14.0f) + cF : 0.0f;
                    boolean z16 = booleanValue2;
                    boolean z17 = z132;
                    hhl hhlVar = new hhl(bK, cF2, bK2, hob.cF(drpVar5, c4, 76.0f));
                    float f3 = (int) a9;
                    gty cH = hob.cH(f3, a10, cF, hhlVar, drpVar5, z17, z16, z15, f22);
                    if (f22 > 0.0f) {
                        hob.cH(f3, a10, cF, hhlVar, drpVar5, z17, z16, z15, 0.0f);
                    }
                    return new gty(cH.a, (f22 > 0.0f ? cH : hob.cH(f3, a10, cF, hhlVar, drpVar5, z17, z16, z15, hob.cF(drpVar5, c6, 330.0f))).b);
                }
            };
            ckb ckbVar2 = cfm.a;
            P6 = new cca(pjsVar32, null);
            cckVar2.Z(P6);
            final cfp cfpVar2 = (cfp) P6;
            final int i152 = ((float) ((int) (((dhx) cblVar3.e(cbtVar42)).a() & 4294967295L))) <= drpVar2.bK(700.0f) ? 7 : 3;
            if (!z6) {
            }
            long j2 = pz.e(cblVar3).E;
            final hfj aq2 = aq(!((Boolean) cblVar3.e(hho.a)).booleanValue(), z9, cblVar3, 28);
            a5 = aoj.m(cnvVar).a(new abv(j2, null, crw.a, 2));
            czh b42 = alq.b(cng.a, false);
            int f22 = a.f(cckVar2.z);
            cjx ad2 = cckVar2.ad();
            cnv l2 = pr.l(cblVar3, a5);
            pjs pjsVar42 = dbp.a;
            cblVar3.u();
            if (cckVar2.y) {
            }
            cft.b(cblVar3, b42, dbp.e);
            cft.b(cblVar3, ad2, dbp.d);
            cft.b(cblVar3, Integer.valueOf(f22), dbp.f);
            cft.a(cblVar3, dbp.g);
            cft.b(cblVar3, l2, dbp.c);
            cnv ap2 = ap(aoj.m(cnv.e), aq2);
            P7 = cckVar2.P();
            if (P7 == obj) {
            }
            cnv b52 = djq.b(ap2, false, (pkd) P7);
            cjt J3 = ely.J(-1009317872, new gxj(hinVar, pjsVar2, z4, z2, 1), cblVar3);
            cbl cblVar42 = cblVar3;
            final boolean z142 = z6;
            final gug gugVar32 = gugVar2;
            cjt J22 = ely.J(-1906774171, new pki() { // from class: gtp
                @Override // defpackage.pki
                public final Object a(Object obj3, Object obj4, Object obj5) {
                    cnv cnvVar2;
                    boolean z15;
                    anv anvVar = (anv) obj3;
                    cbl cblVar5 = (cbl) obj4;
                    int intValue = ((Integer) obj5).intValue();
                    anvVar.getClass();
                    if ((intValue & 6) == 0) {
                        intValue |= true != cblVar5.A(anvVar) ? 2 : 4;
                    }
                    if (cblVar5.G((intValue & 19) != 18, intValue & 1)) {
                        gsn gsnVar2 = gsn.this;
                        boolean z16 = (gsnVar2.h() || (gsnVar2.f() && gsnVar2.i())) ? false : true;
                        cfe cfeVar5 = cfeVar2;
                        hfj hfjVar = aq2;
                        pjs pjsVar5 = pjsVar;
                        int i162 = i152;
                        pkd pkdVar4 = pkdVar2;
                        pkd pkdVar5 = pkdVar;
                        mfd mfdVar2 = mfdVar;
                        boolean z17 = z;
                        ady adyVar = aC;
                        dqd dqdVar2 = dqdVar;
                        String str3 = str2;
                        String str4 = str;
                        if (z142) {
                            cblVar5.t(528252296);
                            cnv a8 = aoz.a(ely.ab(akt.o(ely.ac(cnv.e, new anp(ely.X(cblVar5), 15)), anvVar), anvVar));
                            Object f3 = cblVar5.f();
                            Object obj6 = cbk.a;
                            if (f3 == obj6) {
                                f3 = new gtu(0);
                                cblVar5.v(f3);
                            }
                            cvl cvlVar = (cvl) f3;
                            Object f4 = cblVar5.f();
                            if (f4 == obj6) {
                                f4 = new gtm(cfeVar5, 5);
                                cblVar5.v(f4);
                            }
                            guv.e(str4, str3, gsnVar2, dqdVar2, adyVar, a8, z17, mfdVar2, cvlVar, pkdVar5, pkdVar4, i162, (pkd) f4, pjsVar5, hfjVar.h, z16, cblVar5, 100663296, 384);
                            cblVar5.n();
                        } else {
                            cfp cfpVar22 = cfpVar2;
                            cblVar5.t(529289835);
                            cnv ab = ely.ab(akt.o(ely.ac(cnv.e, new anp(ely.X(cblVar5), 15)), anvVar), anvVar);
                            boolean z18 = hob.cI(cfpVar22).a;
                            hob.cI(cfpVar22);
                            hob.cI(cfpVar22);
                            boolean z19 = hob.cI(cfpVar22).b;
                            pkd pkdVar6 = hfjVar.h;
                            Object f5 = cblVar5.f();
                            Object obj7 = cbk.a;
                            if (f5 == obj7) {
                                cnvVar2 = ab;
                                f5 = new gtm(cfeVar5, 2);
                                cblVar5.v(f5);
                            } else {
                                cnvVar2 = ab;
                            }
                            pkd pkdVar7 = (pkd) f5;
                            Object f6 = cblVar5.f();
                            if (f6 == obj7) {
                                z15 = z18;
                                gtm gtmVar = new gtm(cfeVar3, 3);
                                cblVar5.v(gtmVar);
                                f6 = gtmVar;
                            } else {
                                z15 = z18;
                            }
                            pkd pkdVar8 = (pkd) f6;
                            Object f7 = cblVar5.f();
                            if (f7 == obj7) {
                                gtm gtmVar2 = new gtm(cfeVar4, 4);
                                cblVar5.v(gtmVar2);
                                f7 = gtmVar2;
                            }
                            pkd pkdVar9 = pkdVar3;
                            cnv cnvVar3 = cnvVar2;
                            gus.d(str4, str3, gsnVar2, dqdVar2, adyVar, cnvVar3, z17, mfdVar2, pkdVar5, pkdVar4, i162, pkdVar7, pjsVar5, xcVar, uwVar, z15, z19, pkdVar8, (pkd) f7, gugVar32, pkdVar6, z16, pkdVar9, cblVar5, 0, 805306416, 6);
                            cblVar5.n();
                        }
                    } else {
                        cblVar5.r();
                    }
                    return pgt.a;
                }
            }, cblVar42);
            cblVar2 = cblVar42;
            kwq.aN(b52, J3, null, null, null, 0, qc.g(0), 0L, null, J22, cblVar2, 806879280, 444);
            if (d2) {
            }
            cckVar = cckVar2;
            cblVar2.t(-884087186);
            cckVar.U(false);
            cckVar.U(true);
        } else {
            cblVar2 = b2;
            cblVar2.r();
        }
        cei H = cblVar2.H();
        if (H != null) {
            H.c = new pkh() { // from class: gtq
                @Override // defpackage.pkh
                public final Object a(Object obj3, Object obj4) {
                    ((Integer) obj4).intValue();
                    String str3 = str;
                    String str4 = str2;
                    gsn gsnVar2 = gsnVar;
                    dqd dqdVar2 = dqdVar;
                    cnv cnvVar2 = cnvVar;
                    boolean z15 = z;
                    mfd mfdVar2 = mfdVar;
                    hin hinVar2 = hinVar;
                    boolean z16 = z2;
                    pkd pkdVar4 = pkdVar;
                    pkd pkdVar5 = pkdVar2;
                    pjs pjsVar5 = pjsVar;
                    int i18 = i;
                    boolean z17 = z3;
                    int i19 = i2;
                    int i20 = i18 | 1;
                    int i21 = i19 & 306783378;
                    int i22 = i20 & 306783378;
                    int i23 = i22 << 1;
                    boolean z18 = z5;
                    int i24 = i19 & 613566756;
                    int i25 = i20 & 613566756;
                    pkd pkdVar6 = pkdVar3;
                    hob.cK(str3, str4, gsnVar2, dqdVar2, cnvVar2, z15, mfdVar2, hinVar2, z16, pkdVar4, pkdVar5, pjsVar5, z17, z4, z18, pkdVar6, (cbl) obj3, (i20 & (-920350135)) | i22 | (i25 >> 1) | (i23 & i25), (i19 & (-920350135)) | i21 | (i24 >> 1) | ((i21 << 1) & i24));
                    return pgt.a;
                }
            };
        }
    }

    public static void cL(final dqd dqdVar, final boolean z, final mfd mfdVar, final int i, final boolean z2, final boolean z3, final pkd pkdVar, final pkd pkdVar2, cnv cnvVar, cbl cblVar, final int i2) {
        int i3;
        cbl cblVar2;
        final cnv cnvVar2;
        cnv a2;
        int i4 = i2 & 6;
        cbl b2 = cblVar.b(-124085868);
        if (i4 == 0) {
            i3 = (true != b2.A(dqdVar) ? 2 : 4) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= true != b2.B(z) ? 16 : 32;
        }
        if ((i2 & 384) == 0) {
            i3 |= true != b2.C(mfdVar) ? 128 : 256;
        }
        if ((i2 & 3072) == 0) {
            i3 |= true != b2.y(i) ? 1024 : 2048;
        }
        if ((i2 & 24576) == 0) {
            i3 |= true != b2.B(z2) ? 8192 : 16384;
        }
        if ((196608 & i2) == 0) {
            i3 |= true != b2.B(z3) ? 65536 : 131072;
        }
        if ((1572864 & i2) == 0) {
            i3 |= true != b2.C(pkdVar) ? 524288 : 1048576;
        }
        if ((12582912 & i2) == 0) {
            i3 |= true != b2.C(pkdVar2) ? 4194304 : 8388608;
        }
        int i5 = i3 | 100663296;
        if (b2.G((4793491 & i5) != 4793490, i5 & 1)) {
            cns cnsVar = cnv.e;
            cpr cprVar = (cpr) b2.e(dgv.g);
            int a3 = ely.V(b2).a((drp) b2.e(dgv.f));
            cck cckVar = (cck) b2;
            Object P = cckVar.P();
            Object obj = cbk.a;
            if (P == obj) {
                P = new cdq(0);
                cckVar.Z(P);
            }
            cfg cfgVar = (cfg) P;
            if (a3 > cfgVar.c()) {
                cfgVar.h(a3);
            }
            a2 = pu.m(aoj.m(dge.e(cnsVar, "FullscreenLandscapeInputOverlay")), cfgVar.c() > 0 ? pkv.p(a3 / cfgVar.c(), 0.0f, 1.0f) : 1.0f).a(new abv(pz.e(b2).E, null, crw.a, 2));
            pgt pgtVar = pgt.a;
            boolean C = b2.C(cprVar);
            Object P2 = cckVar.P();
            if (C || P2 == obj) {
                P2 = new bow(cprVar, 3);
                cckVar.Z(P2);
            }
            cnv r = akt.r(aoz.b(aoz.a(cxb.a(a2, pgtVar, (PointerInputEventHandler) P2))), 0.0f, 0.0f, 0.0f, 16.0f);
            czh b3 = alq.b(cng.h, false);
            int f = a.f(cckVar.z);
            cjx ad = cckVar.ad();
            cnv l = pr.l(b2, r);
            pjs pjsVar = dbp.a;
            b2.u();
            if (cckVar.y) {
                b2.i(pjsVar);
            } else {
                b2.w();
            }
            cft.b(b2, b3, dbp.e);
            cft.b(b2, ad, dbp.d);
            cft.b(b2, Integer.valueOf(f), dbp.f);
            cft.a(b2, dbp.g);
            cft.b(b2, l, dbp.c);
            int i6 = (i5 & 14) | 806879232;
            int i7 = i5 & 112;
            int i8 = i5 & 896;
            int i9 = i5 >> 9;
            int i10 = i5 << 6;
            int i11 = i5 << 9;
            cblVar2 = b2;
            cG(dqdVar, z, mfdVar, pkdVar, pkdVar2, i, aoj.j(cnsVar, Float.NaN, 490.0f), z2, z3, true, false, cblVar2, i6 | i7 | i8 | (i9 & 7168) | (i9 & 57344) | (i10 & 458752) | (29360128 & i11) | (i11 & 234881024), 0, 1024);
            cckVar.U(true);
            cnvVar2 = cnsVar;
        } else {
            cblVar2 = b2;
            cblVar2.r();
            cnvVar2 = cnvVar;
        }
        cei H = cblVar2.H();
        if (H != null) {
            H.c = new pkh() { // from class: gtr
                @Override // defpackage.pkh
                public final Object a(Object obj2, Object obj3) {
                    cbl cblVar3 = (cbl) obj2;
                    ((Integer) obj3).intValue();
                    dqd dqdVar2 = dqd.this;
                    boolean z4 = z;
                    mfd mfdVar2 = mfdVar;
                    int i12 = i;
                    boolean z5 = z2;
                    int i13 = i2 | 1;
                    int i14 = 306783378 & i13;
                    int i15 = 613566756 & i13;
                    hob.cL(dqdVar2, z4, mfdVar2, i12, z5, z3, pkdVar, pkdVar2, cnvVar2, cblVar3, (i13 & (-920350135)) | i14 | (i15 >> 1) | ((i14 << 1) & i15));
                    return pgt.a;
                }
            };
        }
    }

    public static void cM(cnv cnvVar, cnv cnvVar2, pki pkiVar, cbl cblVar, int i) {
        int i2;
        cei H;
        blz blzVar;
        float c2;
        pkiVar.getClass();
        int i3 = i & 6;
        cbl b2 = cblVar.b(1170482371);
        if (i3 == 0) {
            i2 = (true != b2.A(cnvVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != b2.A(cnvVar2) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != b2.C(pkiVar) ? 128 : 256;
        }
        if (b2.G((i2 & 147) != 146, i2 & 1)) {
            int i4 = (i2 << 3) & 7168;
            if (plb.d(Build.FINGERPRINT, "robolectric")) {
                b2.t(-998931028);
                cnv a2 = cnvVar.a(cnvVar2);
                int i5 = i4 | 432;
                czh a3 = aly.a(alj.d, cng.k, b2, 54);
                cck cckVar = (cck) b2;
                int f = a.f(cckVar.z);
                cjx ad = cckVar.ad();
                cnv l = pr.l(b2, a2);
                pjs pjsVar = dbp.a;
                b2.u();
                if (cckVar.y) {
                    b2.i(pjsVar);
                } else {
                    b2.w();
                }
                cft.b(b2, a3, dbp.e);
                cft.b(b2, ad, dbp.d);
                cft.b(b2, Integer.valueOf(f), dbp.f);
                cft.a(b2, dbp.g);
                cft.b(b2, l, dbp.c);
                pkiVar.a(amb.a, b2, Integer.valueOf(((i5 >> 6) & 112) | 6));
                cckVar.U(true);
                cckVar.U(false);
                H = b2.H();
                if (H != null) {
                    blzVar = new blz(cnvVar, cnvVar2, pkiVar, i, 13, (byte[]) null);
                    H.c = blzVar;
                }
                return;
            }
            b2.t(-998636001);
            cck cckVar2 = (cck) b2;
            cckVar2.U(false);
            Object P = cckVar2.P();
            Object obj = cbk.a;
            if (P == obj) {
                cdt cdtVar = new cdt(Boolean.FALSE, ces.c);
                cckVar2.Z(cdtVar);
                P = cdtVar;
            }
            cdi cdiVar = (cdi) P;
            Object P2 = cckVar2.P();
            if (P2 == obj) {
                P2 = new cdp(0.0f);
                cckVar2.Z(P2);
            }
            cfe cfeVar = (cfe) P2;
            if (((Boolean) cdiVar.a()).booleanValue()) {
                b2.t(-998192577);
                c2 = ((Number) yb.b(cfeVar.c(), new zz(1.0f, 800.0f, null), "SmoothCenterY", b2, 3120).a()).floatValue();
                cckVar2.U(false);
            } else {
                b2.t(-997877958);
                cckVar2.U(false);
                c2 = cfeVar.c();
            }
            boolean x = b2.x(c2);
            Object P3 = cckVar2.P();
            if (x || P3 == obj) {
                P3 = new hfx(cdiVar, cfeVar, c2, 1);
                cckVar2.Z(P3);
            }
            czh czhVar = (czh) P3;
            int f2 = a.f(cckVar2.z);
            cjx ad2 = cckVar2.ad();
            cnv l2 = pr.l(b2, cnvVar);
            pjs pjsVar2 = dbp.a;
            b2.u();
            if (cckVar2.y) {
                b2.i(pjsVar2);
            } else {
                b2.w();
            }
            pkh pkhVar = dbp.e;
            cft.b(b2, czhVar, pkhVar);
            pkh pkhVar2 = dbp.d;
            cft.b(b2, ad2, pkhVar2);
            Integer valueOf = Integer.valueOf(f2);
            pkh pkhVar3 = dbp.f;
            cft.b(b2, valueOf, pkhVar3);
            pkd pkdVar = dbp.g;
            cft.a(b2, pkdVar);
            pkh pkhVar4 = dbp.c;
            cft.b(b2, l2, pkhVar4);
            int i6 = ((i2 >> 3) & 14) | 384 | i4;
            czh a4 = aly.a(alj.c, cng.k, b2, 48);
            int f3 = a.f(cckVar2.z);
            cjx ad3 = cckVar2.ad();
            cnv l3 = pr.l(b2, cnvVar2);
            b2.u();
            if (cckVar2.y) {
                b2.i(pjsVar2);
            } else {
                b2.w();
            }
            cft.b(b2, a4, pkhVar);
            cft.b(b2, ad3, pkhVar2);
            cft.b(b2, Integer.valueOf(f3), pkhVar3);
            cft.a(b2, pkdVar);
            cft.b(b2, l3, pkhVar4);
            pkiVar.a(amb.a, b2, Integer.valueOf(((i6 >> 6) & 112) | 6));
            cckVar2.U(true);
            cckVar2.U(true);
        } else {
            b2.r();
        }
        H = b2.H();
        if (H != null) {
            blzVar = new blz(cnvVar, cnvVar2, pkiVar, i, 14, (byte[]) null);
            H.c = blzVar;
        }
    }

    public static /* synthetic */ pgt cN(pkd pkdVar, cyl cylVar) {
        cylVar.getClass();
        pkdVar.a(Float.valueOf((int) (cylVar.h() & 4294967295L)));
        return pgt.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void cO(mfd mfdVar, pjs pjsVar, cnv cnvVar, cbl cblVar, int i, int i2) {
        int i3;
        pjs pjsVar2;
        cnv cnvVar2;
        cnv cnvVar3;
        cei H;
        mfdVar.getClass();
        int i4 = i & 6;
        cbl b2 = cblVar.b(291611678);
        if (i4 == 0) {
            i3 = (true != b2.C(mfdVar) ? 2 : 4) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            pjsVar2 = pjsVar;
            i3 |= true != b2.C(pjsVar2) ? 16 : 32;
        } else {
            pjsVar2 = pjsVar;
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            cnvVar2 = cnvVar;
            i3 |= true != b2.A(cnvVar2) ? 128 : 256;
            if (b2.G((i3 & 147) != 146, i3 & 1)) {
                b2.r();
                cnvVar3 = cnvVar2;
            } else {
                cnv cnvVar4 = i5 != 0 ? cnv.e : cnvVar2;
                int i6 = i3 << 6;
                hdy.a(dgg.d(R.string.loading_screen_add_button, b2), "LoadingStep:AddNowButton:Click", mfdVar, pjsVar2, cnvVar4, 0.0f, 315856, b2, (i6 & 896) | 1572912 | (i6 & 7168) | (i6 & 57344), 32);
                cnvVar3 = cnvVar4;
            }
            H = b2.H();
            if (H == null) {
                H.c = new hbk(mfdVar, pjsVar, cnvVar3, i, i2, 1);
                return;
            }
            return;
        }
        cnvVar2 = cnvVar;
        if (b2.G((i3 & 147) != 146, i3 & 1)) {
        }
        H = b2.H();
        if (H == null) {
        }
    }

    public static void cP(hgh hghVar, boolean z, uw uwVar, pkd pkdVar, cbl cblVar, int i) {
        int i2;
        hgh hghVar2;
        boolean z2;
        int i3 = i & 6;
        cbl b2 = cblVar.b(1726607198);
        if (i3 == 0) {
            i2 = (true != b2.y(hghVar.ordinal()) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != b2.B(z) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != ((i & 512) == 0 ? b2.A(uwVar) : b2.C(uwVar)) ? 128 : 256;
        }
        if ((i & 3072) == 0) {
            i2 |= true != b2.C(pkdVar) ? 1024 : 2048;
        }
        if (b2.G((i2 & 1171) != 1170, i2 & 1)) {
            cnv cnvVar = cnv.e;
            cnv e2 = aoj.e(!z ? L(cnvVar, uwVar, vo.d(new zz(0.6f, 380.0f, null), 0.5f).a(vo.a(ely.aM(180, 0, null, 6), 0.0f, 2)), O()) : cnvVar, 200.0f);
            if (pkdVar != null) {
                cnvVar = a.as(cnvVar, pkdVar);
            }
            hgo.b(e2.a(cnvVar), hghVar, null, null, z, b2, ((i2 << 6) & 896) | 6 | ((i2 << 12) & 458752), 24);
            hghVar2 = hghVar;
            z2 = z;
        } else {
            hghVar2 = hghVar;
            z2 = z;
            b2.r();
        }
        cei H = b2.H();
        if (H != null) {
            H.c = new gte(hghVar2, z2, uwVar, pkdVar, i, 0);
        }
    }

    public static void cQ(String str, dkq dkqVar, uw uwVar, cbl cblVar, int i) {
        int i2;
        dkq dkqVar2;
        int i3 = i & 6;
        cbl b2 = cblVar.b(1939676301);
        if (i3 == 0) {
            i2 = (true != b2.A(str) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        int i4 = 16;
        if ((i & 48) == 0) {
            dkqVar2 = dkqVar;
            i2 |= true != b2.A(dkqVar2) ? 16 : 32;
        } else {
            dkqVar2 = dkqVar;
        }
        if ((i & 384) == 0) {
            i2 |= true != ((i & 512) == 0 ? b2.A(uwVar) : b2.C(uwVar)) ? 128 : 256;
        }
        if (b2.G((i2 & 147) != 146, i2 & 1)) {
            cnv M = M(cnv.e, uwVar);
            hga hgaVar = new hga(2, pz.h(b2).h, new cre(pz.e(b2).s), 24.0f, null, 16);
            cnv i5 = aoj.i(M, 330.0f);
            cck cckVar = (cck) b2;
            Object P = cckVar.P();
            Object obj = cbk.a;
            if (P == obj) {
                P = new exx(15);
                cckVar.Z(P);
            }
            cnv b3 = djq.b(i5, false, (pkd) P);
            Object P2 = cckVar.P();
            if (P2 == obj) {
                P2 = new exx(i4);
                cckVar.Z(P2);
            }
            aa(str, dkqVar2, null, hgaVar, b3, djq.b(M, false, (pkd) P2), b2, i2 & 126, 4);
        } else {
            b2.r();
        }
        cei H = b2.H();
        if (H != null) {
            H.c = new blz(str, dkqVar, uwVar, i, 12);
        }
    }

    public static void cR(pkh pkhVar, pkh pkhVar2, pkh pkhVar3, cnv cnvVar, cbl cblVar, int i) {
        int i2;
        int i3 = i & 6;
        cbl b2 = cblVar.b(536534217);
        if (i3 == 0) {
            i2 = (true != b2.C(pkhVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != b2.C(pkhVar2) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != b2.C(pkhVar3) ? 128 : 256;
        }
        if ((i & 3072) == 0) {
            i2 |= true != b2.A(cnvVar) ? 1024 : 2048;
        }
        if (b2.G((i2 & 1171) != 1170, i2 & 1)) {
            float e2 = him.e(b2);
            drp drpVar = (drp) b2.e(dgv.f);
            int d2 = ely.Z(b2).d(drpVar);
            int a2 = ely.X(b2).a(drpVar);
            List am = pbt.am(new pkh[]{pkhVar, pkhVar2, pkhVar3});
            boolean x = b2.x(e2) | b2.y(d2) | b2.y(a2);
            cck cckVar = (cck) b2;
            Object P = cckVar.P();
            if (x || P == cbk.a) {
                P = new gtg(e2, d2, a2);
                cckVar.Z(P);
            }
            czp czpVar = (czp) P;
            pkh e3 = cqw.e(am);
            boolean A = b2.A(czpVar);
            Object P2 = cckVar.P();
            if (A || P2 == cbk.a) {
                P2 = new czq(czpVar);
                cckVar.Z(P2);
            }
            czh czhVar = (czh) P2;
            int f = a.f(cckVar.z);
            cjx ad = cckVar.ad();
            cnv l = pr.l(b2, cnvVar);
            pjs pjsVar = dbp.a;
            b2.u();
            if (cckVar.y) {
                b2.i(pjsVar);
            } else {
                b2.w();
            }
            cft.b(b2, czhVar, dbp.e);
            cft.b(b2, ad, dbp.d);
            cft.b(b2, Integer.valueOf(f), dbp.f);
            cft.a(b2, dbp.g);
            cft.b(b2, l, dbp.c);
            e3.a(b2, 0);
            cckVar.U(true);
        } else {
            b2.r();
        }
        cei H = b2.H();
        if (H != null) {
            H.c = new dsq(pkhVar, pkhVar2, pkhVar3, cnvVar, i, 5);
        }
    }

    public static void cS(String str, dkq dkqVar, cnv cnvVar, ady adyVar, final mfd mfdVar, final pjs pjsVar, pkd pkdVar, boolean z, boolean z2, pjs pjsVar2, cbl cblVar, int i) {
        int i2;
        cnv cnvVar2;
        cbl cblVar2;
        hgh hghVar;
        aan a2;
        aan a3;
        str.getClass();
        dkqVar.getClass();
        cnvVar.getClass();
        adyVar.getClass();
        int i3 = i & 6;
        cbl b2 = cblVar.b(844962467);
        if (i3 == 0) {
            i2 = (true != b2.A(str) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != b2.A(dkqVar) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            cnvVar2 = cnvVar;
            i2 |= true != b2.A(cnvVar2) ? 128 : 256;
        } else {
            cnvVar2 = cnvVar;
        }
        if ((i & 3072) == 0) {
            i2 |= true != b2.A(adyVar) ? 1024 : 2048;
        }
        if ((i & 24576) == 0) {
            i2 |= true != b2.C(mfdVar) ? 8192 : 16384;
        }
        if ((196608 & i) == 0) {
            i2 |= true != b2.C(pjsVar) ? 65536 : 131072;
        }
        if ((1572864 & i) == 0) {
            i2 |= true != b2.C(pkdVar) ? 524288 : 1048576;
        }
        if ((12582912 & i) == 0) {
            i2 |= true != b2.B(z) ? 4194304 : 8388608;
        }
        if ((100663296 & i) == 0) {
            i2 |= true != b2.B(z2) ? 33554432 : 67108864;
        }
        if ((805306368 & i) == 0) {
            i2 |= true != b2.C(pjsVar2) ? 268435456 : 536870912;
        }
        if (b2.G((306783379 & i2) != 306783378, i2 & 1)) {
            final uw uwVar = (uw) b2.e(hgo.b);
            boolean z3 = uwVar == null || (a3 = uwVar.a()) == null || a3.f() == a3.h();
            int i4 = i2;
            boolean B = b2.B(z3) | ((i4 & 29360128) == 8388608);
            cck cckVar = (cck) b2;
            boolean z4 = (i4 & 1879048192) == 536870912;
            Object P = cckVar.P();
            if ((B | z4) || P == cbk.a) {
                P = new gui(z3, z, pjsVar2, 1);
                cckVar.Z(P);
            }
            b2.q((pjs) P);
            boolean z5 = z && z2;
            if (z5) {
                vf vfVar = null;
                if (uwVar != null && (a2 = uwVar.a()) != null) {
                    vfVar = (vf) a2.h();
                }
                if (vfVar == vf.c) {
                    hghVar = hgh.c;
                    cblVar2 = b2;
                    cR(ely.J(-1914448772, new bju(str, dkqVar, uwVar, 11), b2), ely.J(248853437, new gtb(hghVar, z5, uwVar, pkdVar, 0), b2), ely.J(-1882811650, new pkh() { // from class: gtc
                        /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, yy] */
                        @Override // defpackage.pkh
                        public final Object a(Object obj, Object obj2) {
                            Object f;
                            cbl cblVar3 = (cbl) obj;
                            int intValue = ((Integer) obj2).intValue();
                            int i5 = intValue & 3;
                            int i6 = 1;
                            if (cblVar3.G(i5 != 2, intValue & 1)) {
                                uw uwVar2 = uw.this;
                                cnv cnvVar3 = cnv.e;
                                cfp cfpVar = null;
                                cnv L = hob.L(cnvVar3, uwVar2, vs.a, vo.c(ely.aM(150, 0, null, 6), 2));
                                czh b3 = alq.b(cng.a, false);
                                int f2 = a.f(cblVar3.a());
                                cjx L2 = cblVar3.L();
                                cnv l = pr.l(cblVar3, L);
                                pjs pjsVar3 = dbp.a;
                                cblVar3.K();
                                cblVar3.u();
                                if (cblVar3.E()) {
                                    cblVar3.i(pjsVar3);
                                } else {
                                    cblVar3.w();
                                }
                                cft.b(cblVar3, b3, dbp.e);
                                cft.b(cblVar3, L2, dbp.d);
                                cft.b(cblVar3, Integer.valueOf(f2), dbp.f);
                                cft.a(cblVar3, dbp.g);
                                cft.b(cblVar3, l, dbp.c);
                                cblVar3.t(-2010249144);
                                aan a4 = uwVar2 != null ? uwVar2.a() : null;
                                if (a4 == null) {
                                    cblVar3.t(1691904461);
                                    cblVar3.n();
                                } else {
                                    cblVar3.t(885861556);
                                    big bigVar = new big(8);
                                    bcc bccVar = aaw.a;
                                    if (a4.C()) {
                                        cblVar3.t(1666827533);
                                        cblVar3.n();
                                        f = a4.f();
                                    } else {
                                        cblVar3.t(1666573488);
                                        boolean A = cblVar3.A(a4);
                                        f = cblVar3.f();
                                        if (A || f == cbk.a) {
                                            cll s = ely.s();
                                            pkd j = s != null ? s.j() : null;
                                            cll t = ely.t(s);
                                            try {
                                                Object f3 = a4.f();
                                                ely.u(s, t, j);
                                                cblVar3.v(f3);
                                                f = f3;
                                            } catch (Throwable th) {
                                                ely.u(s, t, j);
                                                throw th;
                                            }
                                        }
                                        cblVar3.n();
                                    }
                                    vf vfVar2 = (vf) f;
                                    cblVar3.t(825844414);
                                    vf vfVar3 = vf.b;
                                    float f4 = vfVar2 == vfVar3 ? 1.0f : 0.0f;
                                    cblVar3.n();
                                    Float valueOf = Float.valueOf(f4);
                                    boolean A2 = cblVar3.A(a4);
                                    Object f5 = cblVar3.f();
                                    if (A2 || f5 == cbk.a) {
                                        gkf gkfVar = new gkf(a4, 19);
                                        ckb ckbVar = cfm.a;
                                        f5 = new cca(gkfVar, null);
                                        cblVar3.v(f5);
                                    }
                                    vf vfVar4 = (vf) ((cfp) f5).a();
                                    cblVar3.t(825844414);
                                    float f6 = vfVar4 != vfVar3 ? 0.0f : 1.0f;
                                    cblVar3.n();
                                    Float valueOf2 = Float.valueOf(f6);
                                    boolean A3 = cblVar3.A(a4);
                                    Object f7 = cblVar3.f();
                                    if (A3 || f7 == cbk.a) {
                                        bhm bhmVar = new bhm(a4, 12);
                                        ckb ckbVar2 = cfm.a;
                                        f7 = new cca(bhmVar, null);
                                        cblVar3.v(f7);
                                    }
                                    cfpVar = aas.e(a4, valueOf, valueOf2, bigVar.a(((cfp) f7).a(), cblVar3, 0), bccVar, cblVar3, 196608);
                                    cblVar3 = cblVar3;
                                    cblVar3.n();
                                }
                                if (cfpVar != null) {
                                    boolean A4 = cblVar3.A(cfpVar);
                                    Object f8 = cblVar3.f();
                                    if (A4 || f8 == cbk.a) {
                                        f8 = new gtm(cfpVar, i6);
                                        cblVar3.v(f8);
                                    }
                                    cnvVar3 = crm.c(cnvVar3, (pkd) f8);
                                }
                                cblVar3.n();
                                hob.cO(mfdVar, pjsVar, cnvVar3, cblVar3, 0, 0);
                                cblVar3.m();
                            } else {
                                cblVar3.r();
                            }
                            return pgt.a;
                        }
                    }, b2), akt.q(ely.aD(Z(aoj.m(cnvVar2), adyVar), adyVar, true, true), 16.0f, 0.0f), cblVar2, 438);
                }
            }
            hghVar = z2 ? hgh.d : hgh.b;
            cblVar2 = b2;
            cR(ely.J(-1914448772, new bju(str, dkqVar, uwVar, 11), b2), ely.J(248853437, new gtb(hghVar, z5, uwVar, pkdVar, 0), b2), ely.J(-1882811650, new pkh() { // from class: gtc
                /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, yy] */
                @Override // defpackage.pkh
                public final Object a(Object obj, Object obj2) {
                    Object f;
                    cbl cblVar3 = (cbl) obj;
                    int intValue = ((Integer) obj2).intValue();
                    int i5 = intValue & 3;
                    int i6 = 1;
                    if (cblVar3.G(i5 != 2, intValue & 1)) {
                        uw uwVar2 = uw.this;
                        cnv cnvVar3 = cnv.e;
                        cfp cfpVar = null;
                        cnv L = hob.L(cnvVar3, uwVar2, vs.a, vo.c(ely.aM(150, 0, null, 6), 2));
                        czh b3 = alq.b(cng.a, false);
                        int f2 = a.f(cblVar3.a());
                        cjx L2 = cblVar3.L();
                        cnv l = pr.l(cblVar3, L);
                        pjs pjsVar3 = dbp.a;
                        cblVar3.K();
                        cblVar3.u();
                        if (cblVar3.E()) {
                            cblVar3.i(pjsVar3);
                        } else {
                            cblVar3.w();
                        }
                        cft.b(cblVar3, b3, dbp.e);
                        cft.b(cblVar3, L2, dbp.d);
                        cft.b(cblVar3, Integer.valueOf(f2), dbp.f);
                        cft.a(cblVar3, dbp.g);
                        cft.b(cblVar3, l, dbp.c);
                        cblVar3.t(-2010249144);
                        aan a4 = uwVar2 != null ? uwVar2.a() : null;
                        if (a4 == null) {
                            cblVar3.t(1691904461);
                            cblVar3.n();
                        } else {
                            cblVar3.t(885861556);
                            big bigVar = new big(8);
                            bcc bccVar = aaw.a;
                            if (a4.C()) {
                                cblVar3.t(1666827533);
                                cblVar3.n();
                                f = a4.f();
                            } else {
                                cblVar3.t(1666573488);
                                boolean A = cblVar3.A(a4);
                                f = cblVar3.f();
                                if (A || f == cbk.a) {
                                    cll s = ely.s();
                                    pkd j = s != null ? s.j() : null;
                                    cll t = ely.t(s);
                                    try {
                                        Object f3 = a4.f();
                                        ely.u(s, t, j);
                                        cblVar3.v(f3);
                                        f = f3;
                                    } catch (Throwable th) {
                                        ely.u(s, t, j);
                                        throw th;
                                    }
                                }
                                cblVar3.n();
                            }
                            vf vfVar2 = (vf) f;
                            cblVar3.t(825844414);
                            vf vfVar3 = vf.b;
                            float f4 = vfVar2 == vfVar3 ? 1.0f : 0.0f;
                            cblVar3.n();
                            Float valueOf = Float.valueOf(f4);
                            boolean A2 = cblVar3.A(a4);
                            Object f5 = cblVar3.f();
                            if (A2 || f5 == cbk.a) {
                                gkf gkfVar = new gkf(a4, 19);
                                ckb ckbVar = cfm.a;
                                f5 = new cca(gkfVar, null);
                                cblVar3.v(f5);
                            }
                            vf vfVar4 = (vf) ((cfp) f5).a();
                            cblVar3.t(825844414);
                            float f6 = vfVar4 != vfVar3 ? 0.0f : 1.0f;
                            cblVar3.n();
                            Float valueOf2 = Float.valueOf(f6);
                            boolean A3 = cblVar3.A(a4);
                            Object f7 = cblVar3.f();
                            if (A3 || f7 == cbk.a) {
                                bhm bhmVar = new bhm(a4, 12);
                                ckb ckbVar2 = cfm.a;
                                f7 = new cca(bhmVar, null);
                                cblVar3.v(f7);
                            }
                            cfpVar = aas.e(a4, valueOf, valueOf2, bigVar.a(((cfp) f7).a(), cblVar3, 0), bccVar, cblVar3, 196608);
                            cblVar3 = cblVar3;
                            cblVar3.n();
                        }
                        if (cfpVar != null) {
                            boolean A4 = cblVar3.A(cfpVar);
                            Object f8 = cblVar3.f();
                            if (A4 || f8 == cbk.a) {
                                f8 = new gtm(cfpVar, i6);
                                cblVar3.v(f8);
                            }
                            cnvVar3 = crm.c(cnvVar3, (pkd) f8);
                        }
                        cblVar3.n();
                        hob.cO(mfdVar, pjsVar, cnvVar3, cblVar3, 0, 0);
                        cblVar3.m();
                    } else {
                        cblVar3.r();
                    }
                    return pgt.a;
                }
            }, b2), akt.q(ely.aD(Z(aoj.m(cnvVar2), adyVar), adyVar, true, true), 16.0f, 0.0f), cblVar2, 438);
        } else {
            cblVar2 = b2;
            cblVar2.r();
        }
        cei H = cblVar2.H();
        if (H != null) {
            H.c = new gtd(str, dkqVar, cnvVar, adyVar, mfdVar, pjsVar, pkdVar, z, z2, pjsVar2, i, 0);
        }
    }

    public static void cT(String str, dkq dkqVar, cnv cnvVar, ady adyVar, mfd mfdVar, pjs pjsVar, pkd pkdVar, boolean z, boolean z2, pjs pjsVar2, cbl cblVar, int i) {
        int i2;
        dkq dkqVar2;
        cnv cnvVar2;
        mfd mfdVar2;
        pjs pjsVar3;
        pkd pkdVar2;
        int i3 = i & 6;
        cbl b2 = cblVar.b(-73991825);
        if (i3 == 0) {
            i2 = (true != b2.A(str) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            dkqVar2 = dkqVar;
            i2 |= true != b2.A(dkqVar2) ? 16 : 32;
        } else {
            dkqVar2 = dkqVar;
        }
        if ((i & 384) == 0) {
            cnvVar2 = cnvVar;
            i2 |= true != b2.A(cnvVar2) ? 128 : 256;
        } else {
            cnvVar2 = cnvVar;
        }
        if ((i & 3072) == 0) {
            i2 |= true != b2.A(adyVar) ? 1024 : 2048;
        }
        if ((i & 24576) == 0) {
            mfdVar2 = mfdVar;
            i2 |= true != b2.C(mfdVar2) ? 8192 : 16384;
        } else {
            mfdVar2 = mfdVar;
        }
        if ((196608 & i) == 0) {
            pjsVar3 = pjsVar;
            i2 |= true != b2.C(pjsVar3) ? 65536 : 131072;
        } else {
            pjsVar3 = pjsVar;
        }
        if ((1572864 & i) == 0) {
            pkdVar2 = pkdVar;
            i2 |= true != b2.C(pkdVar2) ? 524288 : 1048576;
        } else {
            pkdVar2 = pkdVar;
        }
        if ((12582912 & i) == 0) {
            i2 |= true != b2.B(z) ? 4194304 : 8388608;
        }
        if ((100663296 & i) == 0) {
            i2 |= true != b2.B(z2) ? 33554432 : 67108864;
        }
        if ((805306368 & i) == 0) {
            i2 |= true != b2.C(pjsVar2) ? 268435456 : 536870912;
        }
        if (b2.G((306783379 & i2) != 306783378, i2 & 1)) {
            int i4 = i2 & 1022;
            if (him.a(b2)) {
                b2.t(-971826773);
                int i5 = i2 >> 3;
                gto.e(str, dkqVar2, cnvVar2, mfdVar2, pjsVar3, pkdVar2, b2, i4 | (i5 & 7168) | (57344 & i5) | (i5 & 458752));
                ((cck) b2).U(false);
            } else {
                b2.t(-971584570);
                cS(str, dkqVar, cnvVar, adyVar, mfdVar, pjsVar, pkdVar, z, z2, pjsVar2, b2, i2 & 2147483646);
                ((cck) b2).U(false);
            }
        } else {
            b2.r();
        }
        cei H = b2.H();
        if (H != null) {
            H.c = new gtd(str, dkqVar, cnvVar, adyVar, mfdVar, pjsVar, pkdVar, z, z2, pjsVar2, i, 1);
        }
    }

    public static void cU(final gsm gsmVar, final mfd mfdVar, final hin hinVar, final pjs pjsVar, final cnv cnvVar, float f, final boolean z, final boolean z2, final boolean z3, final pjs pjsVar2, cbl cblVar, final int i) {
        int i2;
        final mfd mfdVar2;
        final cnv cnvVar2;
        final boolean z4;
        final pjs pjsVar3;
        cbl cblVar2;
        final float f2;
        int i3 = i & 6;
        cbl b2 = cblVar.b(-431098823);
        if (i3 == 0) {
            i2 = (true != b2.C(gsmVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            mfdVar2 = mfdVar;
            i2 |= true != b2.C(mfdVar2) ? 16 : 32;
        } else {
            mfdVar2 = mfdVar;
        }
        if ((i & 384) == 0) {
            i2 |= true != ((i & 512) == 0 ? b2.A(hinVar) : b2.C(hinVar)) ? 128 : 256;
        }
        if ((i & 3072) == 0) {
            i2 |= true != b2.C(pjsVar) ? 1024 : 2048;
        }
        if ((i & 24576) == 0) {
            cnvVar2 = cnvVar;
            i2 |= true != b2.A(cnvVar2) ? 8192 : 16384;
        } else {
            cnvVar2 = cnvVar;
        }
        int i4 = i2 | 196608;
        if ((1572864 & i) == 0) {
            i4 |= true != b2.B(z) ? 524288 : 1048576;
        }
        if ((12582912 & i) == 0) {
            i4 |= true != b2.B(z2) ? 4194304 : 8388608;
        }
        if ((100663296 & i) == 0) {
            z4 = z3;
            i4 |= true != b2.B(z4) ? 33554432 : 67108864;
        } else {
            z4 = z3;
        }
        if ((805306368 & i) == 0) {
            pjsVar3 = pjsVar2;
            i4 |= true != b2.C(pjsVar3) ? 268435456 : 536870912;
        } else {
            pjsVar3 = pjsVar2;
        }
        if (b2.G((306717843 & i4) != 306717842, i4 & 1)) {
            ((cck) b2).X(-127, null, 0, null);
            final float f3 = 1.0f;
            if ((i & 1) != 0 && !b2.D()) {
                b2.r();
                f3 = f;
            }
            b2.k();
            cblVar2 = b2;
            irz.a(302178, null, ely.J(-947360993, new pkh() { // from class: gsy
                @Override // defpackage.pkh
                public final Object a(Object obj, Object obj2) {
                    String d2;
                    cnv a2;
                    cbl cblVar3 = (cbl) obj;
                    int intValue = ((Integer) obj2).intValue();
                    int i5 = 1;
                    if (cblVar3.G((intValue & 3) != 2, intValue & 1)) {
                        gsm gsmVar2 = gsm.this;
                        final ady aC = ely.aC(cblVar3);
                        int ordinal = gsmVar2.c.ordinal();
                        if (ordinal == 0 || ordinal == 1) {
                            cblVar3.t(1808496253);
                            d2 = dgg.d(R.string.loading_step_1_status, cblVar3);
                            cblVar3.n();
                        } else if (ordinal == 2) {
                            cblVar3.t(1808498877);
                            d2 = dgg.d(R.string.loading_step_2_status, cblVar3);
                            cblVar3.n();
                        } else if (ordinal == 3) {
                            cblVar3.t(1808501501);
                            d2 = dgg.d(R.string.loading_step_3_status, cblVar3);
                            cblVar3.n();
                        } else {
                            if (ordinal != 4) {
                                cblVar3.t(1808494027);
                                cblVar3.n();
                                throw new pgf();
                            }
                            cblVar3.t(1808504253);
                            d2 = dgg.d(R.string.loading_step_4_status, cblVar3);
                            cblVar3.n();
                        }
                        final String str = d2;
                        float f4 = f3;
                        Object[] objArr = new Object[0];
                        boolean x = cblVar3.x(f4);
                        Object f5 = cblVar3.f();
                        if (x || f5 == cbk.a) {
                            f5 = new hey(f4, i5);
                            cblVar3.v(f5);
                        }
                        cfe cfeVar = (cfe) ely.B(objArr, (pjs) f5, cblVar3, 0);
                        pgt pgtVar = pgt.a;
                        boolean A = cblVar3.A(cfeVar);
                        Object f6 = cblVar3.f();
                        if (A || f6 == cbk.a) {
                            f6 = new gta(cfeVar, (pio) null, 0);
                            cblVar3.v(f6);
                        }
                        ccf.f(pgtVar, (pkh) f6, cblVar3);
                        int c2 = (int) cfeVar.c();
                        Integer valueOf = Integer.valueOf(c2);
                        String e2 = dgg.e(R.string.loading_screen_percentage_complete, new Object[]{valueOf}, cblVar3);
                        Locale locale = ((dqk) cblVar3.e(dgv.a)).a;
                        boolean y = cblVar3.y(c2) | cblVar3.A(e2) | cblVar3.A(locale);
                        Object f7 = cblVar3.f();
                        if (y || f7 == cbk.a) {
                            String format = String.format(locale, "%d", Arrays.copyOf(new Object[]{valueOf}, 1));
                            format.getClass();
                            int q = plb.q(e2, format, 0, false);
                            dko dkoVar = new dko();
                            dkoVar.e(e2);
                            if (q >= 0) {
                                dkoVar.c(new dlv(0L, 0L, null, null, null, null, "tnum", 0L, null, null, null, 0L, null, null, 65471), q, format.length() + q);
                            }
                            f7 = dkoVar.a();
                            cblVar3.v(f7);
                        }
                        hin hinVar2 = hinVar;
                        final mfd mfdVar3 = mfdVar2;
                        final dkq dkqVar = (dkq) f7;
                        boolean C = cblVar3.C(mfdVar3) | cblVar3.C(hinVar2);
                        Object f8 = cblVar3.f();
                        if (C || f8 == cbk.a) {
                            f8 = new exd(mfdVar3, hinVar2, 12);
                            cblVar3.v(f8);
                        }
                        cnv cnvVar3 = cnvVar2;
                        pjs pjsVar4 = (pjs) f8;
                        final hfj aq = hob.aq(!((Boolean) cblVar3.e(hho.a)).booleanValue(), false, cblVar3, 30);
                        a2 = aoj.m(cnvVar3).a(new abv(pz.e(cblVar3).E, null, crw.a, 2));
                        czh b3 = alq.b(cng.a, false);
                        int f9 = a.f(cblVar3.a());
                        cjx L = cblVar3.L();
                        cnv l = pr.l(cblVar3, a2);
                        pjs pjsVar5 = dbp.a;
                        cblVar3.K();
                        cblVar3.u();
                        if (cblVar3.E()) {
                            cblVar3.i(pjsVar5);
                        } else {
                            cblVar3.w();
                        }
                        cft.b(cblVar3, b3, dbp.e);
                        cft.b(cblVar3, L, dbp.d);
                        cft.b(cblVar3, Integer.valueOf(f9), dbp.f);
                        cft.a(cblVar3, dbp.g);
                        cft.b(cblVar3, l, dbp.c);
                        cnv ap = hob.ap(aoj.m(cnv.e), aq);
                        Object f10 = cblVar3.f();
                        if (f10 == cbk.a) {
                            f10 = new exx(14);
                            cblVar3.v(f10);
                        }
                        final pjs pjsVar6 = pjsVar3;
                        final boolean z5 = z2;
                        final boolean z6 = z;
                        final pjs pjsVar7 = pjsVar;
                        kwq.aN(djq.b(ap, false, (pkd) f10), ely.J(2108347497, new guy(hinVar2, pjsVar4, z4, i5), cblVar3), null, null, null, 0, qc.g(0), 0L, null, ely.J(951307700, new pki() { // from class: gsx
                            @Override // defpackage.pki
                            public final Object a(Object obj3, Object obj4, Object obj5) {
                                anv anvVar = (anv) obj3;
                                cbl cblVar4 = (cbl) obj4;
                                int intValue2 = ((Integer) obj5).intValue();
                                anvVar.getClass();
                                if ((intValue2 & 6) == 0) {
                                    intValue2 |= true != cblVar4.A(anvVar) ? 2 : 4;
                                }
                                if (cblVar4.G((intValue2 & 19) != 18, intValue2 & 1)) {
                                    pjs pjsVar8 = pjsVar6;
                                    boolean z7 = z5;
                                    boolean z8 = z6;
                                    hfj hfjVar = aq;
                                    pjs pjsVar9 = pjsVar7;
                                    mfd mfdVar4 = mfdVar3;
                                    hob.cT(str, dkqVar, ely.ab(akt.o(ely.ac(cnv.e, new anp(ely.X(cblVar4), 15)), anvVar), anvVar), aC, mfdVar4, pjsVar9, hfjVar.h, z8, z7, pjsVar8, cblVar4, 0);
                                } else {
                                    cblVar4.r();
                                }
                                return pgt.a;
                            }
                        }, cblVar3), cblVar3, 806879280, 444);
                        cblVar3.m();
                    } else {
                        cblVar3.r();
                    }
                    return pgt.a;
                }
            }, b2), cblVar2, 390, 2);
            f2 = f3;
        } else {
            cblVar2 = b2;
            cblVar2.r();
            f2 = f;
        }
        cei H = cblVar2.H();
        if (H != null) {
            H.c = new pkh() { // from class: gsz
                @Override // defpackage.pkh
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    gsm gsmVar2 = gsm.this;
                    mfd mfdVar3 = mfdVar;
                    hin hinVar2 = hinVar;
                    pjs pjsVar4 = pjsVar;
                    cnv cnvVar3 = cnvVar;
                    float f4 = f2;
                    int i5 = i;
                    int i6 = i5 | 1;
                    int i7 = 306783378 & i6;
                    boolean z5 = z3;
                    int i8 = 613566756 & i6;
                    pjs pjsVar5 = pjsVar2;
                    hob.cU(gsmVar2, mfdVar3, hinVar2, pjsVar4, cnvVar3, f4, z, z2, z5, pjsVar5, (cbl) obj, (i6 & (-920350135)) | i7 | (i8 >> 1) | ((i7 << 1) & i8));
                    return pgt.a;
                }
            };
        }
    }

    public static /* synthetic */ gru cV(gpa gpaVar, hlu hluVar, boolean z, Long l, String str, String str2, boolean z2, int i) {
        String str3;
        String str4;
        if ((i & 8) != 0) {
            String str5 = gpaVar.r;
            str3 = str5.length() == 0 ? null : str5;
        } else {
            str3 = str;
        }
        if ((i & 16) != 0) {
            String str6 = gpaVar.t;
            str4 = str6.length() == 0 ? null : str6;
        } else {
            str4 = str2;
        }
        boolean z3 = ((i & 32) == 0) & z2;
        hluVar.getClass();
        if (gpaVar.f.s()) {
            return null;
        }
        if (((i & 2) == 0) & z) {
            String str7 = gpaVar.e;
            str7.getClass();
            if (str7.length() == 0) {
                return null;
            }
        }
        String str8 = gpaVar.e;
        str8.getClass();
        nyi nyiVar = gpaVar.f;
        nyiVar.getClass();
        int i2 = hluVar.e;
        int i3 = hluVar.f;
        Map unmodifiableMap = DesugarCollections.unmodifiableMap(gpaVar.h);
        unmodifiableMap.getClass();
        gnt gntVar = gpaVar.i;
        if (gntVar == null) {
            gntVar = gnt.a;
        }
        gnt gntVar2 = gntVar;
        gntVar2.getClass();
        nzq nzqVar = new nzq(gpaVar.u, gpa.a);
        off offVar = gpaVar.v;
        if (offVar == null) {
            offVar = off.a;
        }
        off offVar2 = offVar;
        Long l2 = (i & 4) != 0 ? null : l;
        offVar2.getClass();
        return new gru(str8, nyiVar, i2, i3, l2, str3, str4, unmodifiableMap, gntVar2, (List) null, z3, (List) null, nzqVar, offVar2, 6656);
    }

    public static gru cW(gmx gmxVar, nyi nyiVar, hlu hluVar, List list) {
        obc obcVar = gmxVar.c;
        Long valueOf = obcVar != null ? Long.valueOf(obcVar.b) : null;
        int i = hluVar.f;
        int i2 = hluVar.e;
        String str = gmxVar.a;
        Map map = gmxVar.d;
        gnt gntVar = gmxVar.e;
        return new gru(str, nyiVar, i2, i, valueOf, gmxVar.h, gmxVar.i, map, gntVar, list, !r12.isEmpty(), gmxVar.g, gmxVar.k, gmxVar.l, 4096);
    }

    public static gsr cX(gsr gsrVar, Map map) {
        gsj gsjVar;
        gsn gsnVar;
        grv grvVar;
        gsm gsmVar;
        map.getClass();
        if (gsrVar instanceof gso) {
            return gso.i((gso) gsrVar, 0, false, null, null, null, null, null, null, map, 16383);
        }
        gsn gsnVar2 = null;
        if (gsrVar instanceof gsn) {
            gsn gsnVar3 = (gsn) gsrVar;
            gso gsoVar = gsnVar3.l;
            return gsn.j(gsnVar3, null, null, null, null, null, null, null, false, false, false, null, null, gsoVar != null ? gso.i(gsoVar, 0, false, null, null, null, null, null, null, map, 16383) : null, null, false, map, 122879);
        }
        if (gsrVar instanceof gsm) {
            gsm gsmVar2 = (gsm) gsrVar;
            gsn gsnVar4 = gsmVar2.e;
            if (gsnVar4 != null) {
                gso gsoVar2 = gsnVar4.l;
                gso i = gsoVar2 != null ? gso.i(gsoVar2, 0, false, null, null, null, null, null, null, map, 16383) : null;
                grvVar = null;
                gsmVar = gsmVar2;
                gsnVar2 = gsn.j(gsnVar4, null, null, null, null, null, null, null, false, false, false, null, null, i, null, false, map, 122879);
            } else {
                grvVar = null;
                gsmVar = gsmVar2;
            }
            return gsm.g(gsmVar, grvVar, false, gsnVar2, 15);
        }
        if (!(gsrVar instanceof gsj)) {
            return gsrVar;
        }
        gsj gsjVar2 = (gsj) gsrVar;
        gsn gsnVar5 = gsjVar2.g;
        if (gsnVar5 != null) {
            gso gsoVar3 = gsnVar5.l;
            gso i2 = gsoVar3 != null ? gso.i(gsoVar3, 0, false, null, null, null, null, null, null, map, 16383) : null;
            gsjVar = gsjVar2;
            gsnVar = gsn.j(gsnVar5, null, null, null, null, null, null, null, false, false, false, null, null, i2, null, false, map, 122879);
        } else {
            gsjVar = gsjVar2;
            gsnVar = null;
        }
        return gsj.g(gsjVar, gsnVar);
    }

    public static nyi cY(gsr gsrVar, gru gruVar) {
        gruVar.getClass();
        if (!gruVar.a()) {
            nyi nyiVar = gruVar.b;
            if (!nyiVar.s()) {
                return nyiVar;
            }
        }
        nyi nyiVar2 = (nyi) gsrVar.e().get(gruVar.a);
        if (nyiVar2 == null) {
            nyiVar2 = nyi.d;
        }
        nyi nyiVar3 = nyiVar2;
        nyiVar3.getClass();
        return nyiVar3;
    }

    public static boolean cZ(gsr gsrVar) {
        return gsrVar.a() == grw.c;
    }

    public static String ca(String str) {
        return (plb.m(str, "ic_", false) || str.length() == 0) ? str : "ic_".concat(str);
    }

    public static void cc(final Boolean bool, final pkd pkdVar, final boolean z, final boolean z2, final gxg gxgVar, final boolean z3, final pjs pjsVar, final cnv cnvVar, cbl cblVar, final int i) {
        int i2;
        boolean z4;
        cns cnsVar;
        int i3 = i & 6;
        cbl b2 = cblVar.b(969998151);
        if (i3 == 0) {
            i2 = (true != b2.A(bool) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != b2.C(pkdVar) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != b2.B(z) ? 128 : 256;
        }
        if ((i & 3072) == 0) {
            i2 |= true != b2.B(z2) ? 1024 : 2048;
        }
        if ((i & 24576) == 0) {
            i2 |= true != ((32768 & i) == 0 ? b2.A(gxgVar) : b2.C(gxgVar)) ? 8192 : 16384;
        }
        if ((196608 & i) == 0) {
            i2 |= true != b2.B(z3) ? 65536 : 131072;
        }
        if ((1572864 & i) == 0) {
            i2 |= true != b2.C(pjsVar) ? 524288 : 1048576;
        }
        if ((12582912 & i) == 0) {
            i2 |= true != b2.C(null) ? 4194304 : 8388608;
        }
        if ((100663296 & i) == 0) {
            i2 |= true != b2.C(null) ? 33554432 : 67108864;
        }
        if ((805306368 & i) == 0) {
            i2 |= true != b2.A(cnvVar) ? 268435456 : 536870912;
        }
        int i4 = i2;
        if (b2.G((i4 & 306783379) != 306783378, i4 & 1)) {
            czh b3 = alq.b(cng.b, false);
            cck cckVar = (cck) b2;
            int f = a.f(cckVar.z);
            cjx ad = cckVar.ad();
            cnv l = pr.l(b2, cnvVar);
            pjs pjsVar2 = dbp.a;
            b2.u();
            if (cckVar.y) {
                b2.i(pjsVar2);
            } else {
                b2.w();
            }
            pkh pkhVar = dbp.e;
            cft.b(b2, b3, pkhVar);
            pkh pkhVar2 = dbp.d;
            cft.b(b2, ad, pkhVar2);
            Integer valueOf = Integer.valueOf(f);
            pkh pkhVar3 = dbp.f;
            cft.b(b2, valueOf, pkhVar3);
            pkd pkdVar2 = dbp.g;
            cft.a(b2, pkdVar2);
            pkh pkhVar4 = dbp.c;
            cft.b(b2, l, pkhVar4);
            cns cnsVar2 = cnv.e;
            cnv n = aoj.n(cnsVar2);
            cnh cnhVar = cng.k;
            ali aliVar = alj.c;
            czh a2 = aly.a(aliVar, cnhVar, b2, 48);
            int f2 = a.f(cckVar.z);
            cjx ad2 = cckVar.ad();
            cnv l2 = pr.l(b2, n);
            b2.u();
            if (cckVar.y) {
                b2.i(pjsVar2);
            } else {
                b2.w();
            }
            cft.b(b2, a2, pkhVar);
            cft.b(b2, ad2, pkhVar2);
            cft.b(b2, Integer.valueOf(f2), pkhVar3);
            cft.a(b2, pkdVar2);
            cft.b(b2, l2, pkhVar4);
            ab(dgg.d(R.string.settings_screen_title, b2), null, aoj.n(cnsVar2), null, null, null, b2, 432, 56);
            ely.af(aoj.b(cnsVar2, 36.0f), b2);
            cnv n2 = aoj.n(cnsVar2);
            czh a3 = aly.a(aliVar, cng.j, b2, 0);
            int f3 = a.f(cckVar.z);
            cjx ad3 = cckVar.ad();
            cnv l3 = pr.l(b2, n2);
            b2.u();
            if (cckVar.y) {
                b2.i(pjsVar2);
            } else {
                b2.w();
            }
            cft.b(b2, a3, pkhVar);
            cft.b(b2, ad3, pkhVar2);
            cft.b(b2, Integer.valueOf(f3), pkhVar3);
            cft.a(b2, pkdVar2);
            cft.b(b2, l3, pkhVar4);
            if (z3) {
                b2.t(-1386632565);
                b2 = b2;
                z4 = true;
                cnsVar = cnsVar2;
                cf(bool, pkdVar, z, z2, gxgVar, null, b2, i4 & 65534);
                ely.af(aoj.b(cnsVar, 24.0f), b2);
                cckVar.U(false);
            } else {
                b2 = b2;
                z4 = true;
                cnsVar = cnsVar2;
                b2.t(-1386261619);
                cckVar.U(false);
            }
            ce(pjsVar, null, b2, (i4 >> 18) & 1022);
            ely.af(aoj.b(cnsVar, 24.0f), b2);
            cckVar.U(z4);
            cckVar.U(z4);
            cckVar.U(z4);
        } else {
            b2.r();
        }
        cei H = b2.H();
        if (H != null) {
            H.c = new pkh() { // from class: gxv
                @Override // defpackage.pkh
                public final Object a(Object obj, Object obj2) {
                    cbl cblVar2 = (cbl) obj;
                    ((Integer) obj2).intValue();
                    Boolean bool2 = bool;
                    pkd pkdVar3 = pkdVar;
                    boolean z5 = z;
                    boolean z6 = z2;
                    int i5 = i | 1;
                    int i6 = 306783378 & i5;
                    int i7 = 613566756 & i5;
                    hob.cc(bool2, pkdVar3, z5, z6, gxgVar, z3, pjsVar, cnvVar, cblVar2, (i5 & (-920350135)) | i6 | (i7 >> 1) | ((i6 << 1) & i7));
                    return pgt.a;
                }
            };
        }
    }

    public static void cd(final String str, final int i, int i2, final pjs pjsVar, final cnv cnvVar, cbl cblVar, final int i3) {
        int i4;
        int i5;
        int i6 = i3 & 6;
        cbl b2 = cblVar.b(-2083096144);
        int i7 = 1;
        if (i6 == 0) {
            i4 = (true != b2.A(str) ? 2 : 4) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= true != b2.y(i) ? 16 : 32;
        }
        if ((i3 & 384) == 0) {
            i4 |= true != b2.y(i2 + (-1)) ? 128 : 256;
        }
        if ((i3 & 3072) == 0) {
            i4 |= true != b2.C(pjsVar) ? 1024 : 2048;
        }
        if ((i3 & 24576) == 0) {
            i4 |= true != b2.A(cnvVar) ? 8192 : 16384;
        }
        int i8 = 0;
        if (b2.G((i4 & 9363) != 9362, i4 & 1)) {
            i5 = i2;
            aE(akt.q(zj.z(cnvVar, true, null, new djl(i8), pjsVar), 0.0f, 18.0f), i5, 0.0f, null, ely.J(946649515, new heh(i, str, i7), b2), b2, ((i4 >> 3) & 112) | 24576);
        } else {
            i5 = i2;
            b2.r();
        }
        cei H = b2.H();
        if (H != null) {
            final int i9 = i5;
            H.c = new pkh() { // from class: gxu
                @Override // defpackage.pkh
                public final Object a(Object obj, Object obj2) {
                    cbl cblVar2 = (cbl) obj;
                    ((Integer) obj2).intValue();
                    String str2 = str;
                    int i10 = i3 | 1;
                    int i11 = 306783378 & i10;
                    int i12 = 613566756 & i10;
                    hob.cd(str2, i, i9, pjsVar, cnvVar, cblVar2, (i10 & (-920350135)) | i11 | (i12 >> 1) | ((i11 << 1) & i12));
                    return pgt.a;
                }
            };
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x01e9, code lost:
    
        if (r4 == r2) goto L51;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void ce(pjs pjsVar, cnv cnvVar, cbl cblVar, int i) {
        int i2;
        cnv cnvVar2;
        Object obj;
        cck cckVar;
        pjs pjsVar2 = pjsVar;
        int i3 = i & 6;
        cbl b2 = cblVar.b(-651105295);
        if (i3 == 0) {
            i2 = (true != b2.C(pjsVar2) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != b2.C(null) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != b2.C(null) ? 128 : 256;
        }
        int i4 = i2 | 3072;
        if (b2.G((i4 & 147) != 146, i4 & 1)) {
            cns cnsVar = cnv.e;
            hrw hrwVar = (hrw) b2.e(dgv.o);
            String d2 = dgg.d(R.string.privacy_policy_url, b2);
            String d3 = dgg.d(R.string.terms_of_service_url, b2);
            cnv n = aoj.n(cnsVar);
            ali aliVar = alj.c;
            cnh cnhVar = cng.j;
            czh a2 = aly.a(aliVar, cnhVar, b2, 0);
            cck cckVar2 = (cck) b2;
            int f = a.f(cckVar2.z);
            cjx ad = cckVar2.ad();
            cnv l = pr.l(b2, n);
            pjs pjsVar3 = dbp.a;
            b2.u();
            if (cckVar2.y) {
                b2.i(pjsVar3);
            } else {
                b2.w();
            }
            pkh pkhVar = dbp.e;
            cft.b(b2, a2, pkhVar);
            pkh pkhVar2 = dbp.d;
            cft.b(b2, ad, pkhVar2);
            Integer valueOf = Integer.valueOf(f);
            pkh pkhVar3 = dbp.f;
            cft.b(b2, valueOf, pkhVar3);
            pkd pkdVar = dbp.g;
            cft.a(b2, pkdVar);
            pkh pkhVar4 = dbp.c;
            cft.b(b2, l, pkhVar4);
            String d4 = dgg.d(R.string.settings_more_links_title, b2);
            dmf dmfVar = pz.h(b2).i;
            long j = pz.e(b2).q;
            cnv e2 = dge.e(aoj.n(cnsVar), "more_links_title");
            Object P = cckVar2.P();
            Object obj2 = cbk.a;
            if (P == obj2) {
                P = new guf(16);
                cckVar2.Z(P);
            }
            int i5 = 0;
            bnt.c(d4, djq.b(e2, false, (pkd) P), j, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, dmfVar, b2, 0, 0, 131064);
            ely.af(aoj.b(cnsVar, 14.0f), b2);
            cnv n2 = aoj.n(cnsVar);
            czh a3 = aly.a(aliVar, cnhVar, b2, 0);
            int f2 = a.f(cckVar2.z);
            cjx ad2 = cckVar2.ad();
            cnv l2 = pr.l(b2, n2);
            b2.u();
            if (cckVar2.y) {
                b2.i(pjsVar3);
            } else {
                b2.w();
            }
            cft.b(b2, a3, pkhVar);
            cft.b(b2, ad2, pkhVar2);
            cft.b(b2, Integer.valueOf(f2), pkhVar3);
            cft.a(b2, pkdVar);
            cft.b(b2, l2, pkhVar4);
            int i6 = 2;
            pjsVar2 = pjsVar;
            cd(dgg.d(R.string.settings_learn_more_create_my_widget_title, b2), R.drawable.gs_info_fill1_vd_theme_24, 1, pjsVar2, dge.e(cnsVar, "settings_learn_more_card"), b2, ((i4 << 9) & 7168) | 24960);
            ely.af(aoj.b(cnsVar, 2.0f), b2);
            String d5 = dgg.d(R.string.settings_google_privacy_policy_title, b2);
            boolean C = ((i4 & 112) == 32) | b2.C(hrwVar) | b2.A(d2);
            Object P2 = cckVar2.P();
            if (C) {
                obj = obj2;
            } else {
                obj = obj2;
            }
            P2 = new gxw(hrwVar, d2, i5);
            cckVar2.Z(P2);
            pjs pjsVar4 = (pjs) P2;
            cnv e3 = dge.e(cnsVar, "settings_privacy_policy_card");
            b2 = b2;
            cnvVar2 = cnsVar;
            cd(d5, R.drawable.gs_contract_vd_theme_24, 3, pjsVar4, e3, b2, 24960);
            ely.af(aoj.b(cnvVar2, 2.0f), b2);
            String d6 = dgg.d(R.string.settings_terms_of_service_title, b2);
            boolean C2 = ((i4 & 896) == 256) | b2.C(hrwVar) | b2.A(d3);
            Object P3 = cckVar2.P();
            if (C2 || P3 == obj) {
                P3 = new gxw(hrwVar, d3, i6);
                cckVar = cckVar2;
                cckVar.Z(P3);
            } else {
                cckVar = cckVar2;
            }
            cd(d6, R.drawable.gs_contract_vd_theme_24, 2, (pjs) P3, dge.e(cnvVar2, "settings_terms_of_service_card"), b2, 24960);
            cckVar.U(true);
            cckVar.U(true);
        } else {
            b2.r();
            cnvVar2 = cnvVar;
        }
        cei H = b2.H();
        if (H != null) {
            H.c = new gxx(pjsVar2, cnvVar2, i, 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void cf(final Boolean bool, final pkd pkdVar, final boolean z, final boolean z2, final gxg gxgVar, cnv cnvVar, cbl cblVar, final int i) {
        int i2;
        pkd pkdVar2;
        cbl cblVar2;
        final cnv cnvVar2;
        int i3 = i & 6;
        cbl b2 = cblVar.b(1358992180);
        if (i3 == 0) {
            i2 = (true != b2.A(bool) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            pkdVar2 = pkdVar;
            i2 |= true != b2.C(pkdVar2) ? 16 : 32;
        } else {
            pkdVar2 = pkdVar;
        }
        if ((i & 384) == 0) {
            i2 |= true != b2.B(z) ? 128 : 256;
        }
        if ((i & 3072) == 0) {
            i2 |= true != b2.B(z2) ? 1024 : 2048;
        }
        if ((i & 24576) == 0) {
            i2 |= true != ((32768 & i) == 0 ? b2.A(gxgVar) : b2.C(gxgVar)) ? 8192 : 16384;
        }
        int i4 = i2 | 196608;
        if (b2.G((i4 & 9363) != 9362, i4 & 1)) {
            cns cnsVar = cnv.e;
            cnv n = aoj.n(cnsVar);
            czh a2 = aly.a(alj.c, cng.j, b2, 0);
            cck cckVar = (cck) b2;
            int f = a.f(cckVar.z);
            cjx ad = cckVar.ad();
            cnv l = pr.l(b2, n);
            pjs pjsVar = dbp.a;
            b2.u();
            if (cckVar.y) {
                b2.i(pjsVar);
            } else {
                b2.w();
            }
            cft.b(b2, a2, dbp.e);
            cft.b(b2, ad, dbp.d);
            cft.b(b2, Integer.valueOf(f), dbp.f);
            cft.a(b2, dbp.g);
            cft.b(b2, l, dbp.c);
            String d2 = dgg.d(R.string.personalization_settings_title, b2);
            dmf dmfVar = pz.h(b2).i;
            long j = pz.e(b2).q;
            cnv e2 = dge.e(aoj.n(cnsVar), "personalization_settings_title");
            Object P = cckVar.P();
            if (P == cbk.a) {
                P = new guf(17);
                cckVar.Z(P);
            }
            bnt.c(d2, djq.b(e2, false, (pkd) P), j, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, dmfVar, b2, 0, 0, 131064);
            ely.af(aoj.b(cnsVar, 14.0f), b2);
            cnv n2 = aoj.n(cnsVar);
            ak(bool, pkdVar2, z, n2, 2, false, null, null, new hfk(gxgVar.c(), gxgVar.b(), null, 0, true, gxgVar.e() && !z2, gxgVar.a(), gxgVar.d(), 25), new hfk(dgg.d(R.string.personalization_radio_generic_subtitle, b2), 0 == true ? 1 : 0, null, 0, false, !z2, null, null, 445), b2, (i4 & 14) | 27648 | (i4 & 112) | (i4 & 896), 224);
            cblVar2 = b2;
            cckVar.U(true);
            cnvVar2 = cnsVar;
        } else {
            cblVar2 = b2;
            cblVar2.r();
            cnvVar2 = cnvVar;
        }
        cei H = cblVar2.H();
        if (H != null) {
            H.c = new pkh() { // from class: gxr
                @Override // defpackage.pkh
                public final Object a(Object obj, Object obj2) {
                    cbl cblVar3 = (cbl) obj;
                    ((Integer) obj2).intValue();
                    Boolean bool2 = bool;
                    pkd pkdVar3 = pkdVar;
                    int i5 = i | 1;
                    int i6 = 306783378 & i5;
                    int i7 = 613566756 & i5;
                    hob.cf(bool2, pkdVar3, z, z2, gxgVar, cnvVar2, cblVar3, (i5 & (-920350135)) | i6 | (i7 >> 1) | ((i6 << 1) & i7));
                    return pgt.a;
                }
            };
        }
    }

    public static void cg(pjs pjsVar, cnv cnvVar, cbl cblVar, int i) {
        int i2;
        cnv cnvVar2;
        int i3 = i & 6;
        cbl b2 = cblVar.b(51061977);
        int i4 = 1;
        if (i3 == 0) {
            i2 = (true != b2.C(pjsVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        int i5 = i2 | 48;
        if (b2.G((i5 & 3) != 2, i5 & 1)) {
            cnvVar2 = cnv.e;
            kc.n(false, pjsVar, b2, (i5 << 3) & 112, 1);
            bnj.b(dge.e(aoj.m(cnvVar2), "settings_loader"), null, pz.e(b2).E, 0L, 0.0f, 0.0f, gxa.a, b2, 122);
        } else {
            b2.r();
            cnvVar2 = cnvVar;
        }
        cei H = b2.H();
        if (H != null) {
            H.c = new gxx(pjsVar, cnvVar2, i, i4);
        }
    }

    public static void ch(gwo gwoVar, ptg ptgVar, final pkd pkdVar, final pjs pjsVar, final pjs pjsVar2, final pjs pjsVar3, final pjs pjsVar4, cnv cnvVar, final pjs pjsVar5, cbl cblVar, int i) {
        int i2;
        ptg ptgVar2;
        cbl cblVar2;
        cnv cnvVar2;
        int i3;
        Object obj;
        cck cckVar;
        boolean booleanValue;
        gwoVar.getClass();
        pkdVar.getClass();
        pjsVar.getClass();
        pjsVar2.getClass();
        pjsVar3.getClass();
        pjsVar4.getClass();
        int i4 = i & 6;
        cbl b2 = cblVar.b(-1914087732);
        if (i4 == 0) {
            i2 = (true != ((i & 8) == 0 ? b2.A(gwoVar) : b2.C(gwoVar)) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != ((i & 64) == 0 ? b2.A(ptgVar) : b2.C(ptgVar)) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != b2.C(pkdVar) ? 128 : 256;
        }
        if ((i & 3072) == 0) {
            i2 |= true != b2.C(pjsVar) ? 1024 : 2048;
        }
        if ((i & 24576) == 0) {
            i2 |= true != b2.C(pjsVar2) ? 8192 : 16384;
        }
        if ((196608 & i) == 0) {
            i2 |= true != b2.C(pjsVar3) ? 65536 : 131072;
        }
        if ((1572864 & i) == 0) {
            i2 |= true != b2.C(pjsVar4) ? 524288 : 1048576;
        }
        int i5 = i2 | 12582912;
        if ((100663296 & i) == 0) {
            i5 |= true != b2.C(pjsVar5) ? 33554432 : 67108864;
        }
        if (b2.G((34153619 & i5) != 34153618, i5 & 1)) {
            cns cnsVar = cnv.e;
            long longValue = ((Number) b2.e(hho.c)).longValue();
            cck cckVar2 = (cck) b2;
            Object P = cckVar2.P();
            Object obj2 = cbk.a;
            if (P == obj2) {
                i3 = i5;
                cdt cdtVar = new cdt(Boolean.valueOf(longValue <= 0), ces.c);
                cckVar2.Z(cdtVar);
                P = cdtVar;
            } else {
                i3 = i5;
            }
            cdi cdiVar = (cdi) P;
            pgt pgtVar = pgt.a;
            boolean z = b2.z(longValue);
            Object P2 = cckVar2.P();
            if (z || P2 == obj2) {
                P2 = new dsn(longValue, cdiVar, (pio) null, 2);
                cckVar2.Z(P2);
            }
            ccf.f(pgtVar, (pkh) P2, b2);
            Object P3 = cckVar2.P();
            if (P3 == obj2) {
                P3 = new ecb((byte[]) null, (byte[]) null, (byte[]) null);
                cckVar2.Z(P3);
            }
            final ecb ecbVar = (ecb) P3;
            String d2 = dgg.d(R.string.settings_personalization_load_failed, b2);
            String d3 = dgg.d(R.string.settings_personalization_update_failed, b2);
            boolean A = ((i3 & 112) == 32 || ((i3 & 64) != 0 && b2.C(ptgVar))) | b2.A(d2) | b2.A(d3);
            Object P4 = cckVar2.P();
            if (A || P4 == obj2) {
                obj = obj2;
                cckVar = cckVar2;
                ptgVar2 = ptgVar;
                eel eelVar = new eel(ptgVar2, d2, d3, ecbVar, (pio) null, 7);
                cckVar.Z(eelVar);
                P4 = eelVar;
            } else {
                ptgVar2 = ptgVar;
                obj = obj2;
                cckVar = cckVar2;
            }
            ccf.f(ptgVar2, (pkh) P4, b2);
            booleanValue = ((Boolean) cdiVar.a()).booleanValue();
            gwo gwoVar2 = booleanValue ? gwoVar : gwn.a;
            Object P5 = cckVar.P();
            if (P5 == obj) {
                P5 = new guf(15);
                cckVar.Z(P5);
            }
            cblVar2 = b2;
            ely.aY(gwoVar2, cnsVar, null, null, "SettingsScreenHost", (pkd) P5, ely.J(559905431, new pkj() { // from class: gxo
                @Override // defpackage.pkj
                public final Object a(Object obj3, Object obj4, Object obj5, Object obj6) {
                    gwo gwoVar3 = (gwo) obj4;
                    cbl cblVar3 = (cbl) obj5;
                    int intValue = ((Integer) obj6).intValue();
                    ((uj) obj3).getClass();
                    gwoVar3.getClass();
                    if ((intValue & 48) == 0) {
                        intValue |= true != ((intValue & 64) == 0 ? cblVar3.A(gwoVar3) : cblVar3.C(gwoVar3)) ? 16 : 32;
                    }
                    if (cblVar3.G((intValue & 145) != 144, intValue & 1)) {
                        pjs pjsVar6 = pjs.this;
                        Boolean bool = null;
                        if (plb.d(gwoVar3, gwn.a)) {
                            cblVar3.t(1198209267);
                            hob.cg(pjsVar6, null, cblVar3, 0);
                            cblVar3.n();
                        } else {
                            if (!(gwoVar3 instanceof gwm)) {
                                cblVar3.t(1198208521);
                                cblVar3.n();
                                throw new pgf();
                            }
                            cblVar3.t(1198213258);
                            gwm gwmVar = (gwm) gwoVar3;
                            boolean z2 = gwmVar.a;
                            if (z2 && (bool = gwmVar.c) == null) {
                                bool = gwmVar.a();
                            }
                            pjs pjsVar7 = pjsVar5;
                            ecb ecbVar2 = ecbVar;
                            Boolean bool2 = bool;
                            hob.cE(bool2, pkdVar, pjsVar6, pjsVar2, pjsVar3, pjsVar4, gwmVar.d, gwmVar.e, null, z2, gwmVar.c(), ecbVar2, pjsVar7, null, null, cblVar3, 0, 48);
                            cblVar3.n();
                        }
                    } else {
                        cblVar3.r();
                    }
                    return pgt.a;
                }
            }, b2), cblVar2, ((i3 >> 18) & 112) | 1794048, 12);
            cnvVar2 = cnsVar;
        } else {
            ptgVar2 = ptgVar;
            cblVar2 = b2;
            cblVar2.r();
            cnvVar2 = cnvVar;
        }
        cei H = cblVar2.H();
        if (H != null) {
            H.c = new gvt(gwoVar, ptgVar2, pkdVar, pjsVar, pjsVar2, pjsVar3, pjsVar4, cnvVar2, pjsVar5, i, 2);
        }
    }

    public static Bitmap ci(View view) {
        if (view == null || view.getWidth() <= 0 || view.getHeight() <= 0) {
            Bitmap bitmap = gvp.a;
            return gvp.a;
        }
        Bitmap createBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
        createBitmap.getClass();
        view.draw(new Canvas(createBitmap));
        return createBitmap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x012a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void cj(final gru gruVar, final pkd pkdVar, final pkd pkdVar2, cnv cnvVar, xc xcVar, uw uwVar, boolean z, nyi nyiVar, boolean z2, Integer num, cbl cblVar, final int i, final int i2) {
        int i3;
        cnv cnvVar2;
        int i4;
        xc xcVar2;
        int i5;
        int i6;
        final nyi nyiVar2;
        int i7;
        int i8;
        Integer num2;
        int i9;
        cbl cblVar2;
        final uw uwVar2;
        final boolean z3;
        final Integer num3;
        final xc xcVar3;
        final cnv cnvVar3;
        final boolean z4;
        cei H;
        int i10;
        uw uwVar3;
        xc xcVar4;
        cnv cnvVar4;
        boolean z5;
        int i11;
        boolean z6;
        int i12 = i & 6;
        cbl b2 = cblVar.b(-1803051524);
        if (i12 == 0) {
            i3 = (true != b2.C(gruVar) ? 2 : 4) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= true != b2.C(pkdVar) ? 16 : 32;
        }
        int i13 = i2 & 8;
        if (i13 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            cnvVar2 = cnvVar;
            i3 |= true != b2.A(cnvVar2) ? 1024 : 2048;
            i4 = i2 & 16;
            if (i4 == 0) {
                i3 |= 24576;
            } else if ((i & 24576) == 0) {
                xcVar2 = xcVar;
                i3 |= true != b2.A(xcVar2) ? 8192 : 16384;
                i5 = i2 & 32;
                if (i5 != 0) {
                    i3 |= 196608;
                } else if ((i & 196608) == 0) {
                    i3 |= true != ((i & 262144) == 0 ? b2.A(uwVar) : b2.C(uwVar)) ? 65536 : 131072;
                }
                i6 = i2 & 64;
                boolean z7 = i6 == 0;
                if (i6 != 0) {
                    i3 |= 1572864;
                } else if ((i & 1572864) == 0) {
                    i3 |= true != b2.B(z) ? 524288 : 1048576;
                }
                if ((12582912 & i) == 0) {
                    int i14 = 4194304;
                    if ((i2 & 128) == 0) {
                        nyiVar2 = nyiVar;
                        if (b2.C(nyiVar2)) {
                            i14 = 8388608;
                        }
                    } else {
                        nyiVar2 = nyiVar;
                    }
                    i3 |= i14;
                } else {
                    nyiVar2 = nyiVar;
                }
                i7 = i2 & 256;
                boolean z8 = i7 == 0;
                if (i7 != 0) {
                    i3 |= 100663296;
                } else if ((i & 100663296) == 0) {
                    i3 |= true != b2.B(z2) ? 33554432 : 67108864;
                }
                i8 = i2 & 512;
                if (i8 != 0) {
                    i3 |= 805306368;
                    num2 = num;
                    i9 = i8;
                } else {
                    num2 = num;
                    i9 = i8;
                    if ((i & 805306368) == 0) {
                        i3 |= true != b2.A(num2) ? 268435456 : 536870912;
                    }
                }
                if (b2.G((306783251 & i3) != 306783250, i3 & 1)) {
                    int i15 = i2 & 128;
                    cck cckVar = (cck) b2;
                    int i16 = i3;
                    cckVar.X(-127, null, 0, null);
                    if ((i & 1) == 0 || b2.D()) {
                        if (i13 != 0) {
                            cnvVar2 = cnv.e;
                        }
                        if (i4 != 0) {
                            xcVar2 = null;
                        }
                        uw uwVar4 = i5 != 0 ? null : uwVar;
                        z3 = z7 & z;
                        if (i15 != 0) {
                            i10 = i16 & (-29360129);
                            nyiVar2 = gruVar.b;
                        } else {
                            i10 = i16;
                        }
                        boolean z9 = z8 & z2;
                        uwVar3 = uwVar4;
                        if (i9 != 0) {
                            num2 = null;
                        }
                        xcVar4 = xcVar2;
                        cnvVar4 = cnvVar2;
                        z5 = z9;
                    } else {
                        b2.r();
                        if (i15 != 0) {
                            i10 = i16 & (-29360129);
                            uwVar3 = uwVar;
                            z3 = z;
                            z5 = z2;
                            xcVar4 = xcVar2;
                            cnvVar4 = cnvVar2;
                        } else {
                            uwVar3 = uwVar;
                            z3 = z;
                            z5 = z2;
                            xcVar4 = xcVar2;
                            cnvVar4 = cnvVar2;
                            i10 = i16;
                        }
                    }
                    nyi nyiVar3 = nyiVar2;
                    b2.k();
                    Resources resources = (Resources) b2.e(dfq.c);
                    boolean A = b2.A(nyiVar3);
                    Object P = cckVar.P();
                    if (A || P == cbk.a) {
                        cdt cdtVar = new cdt(phj.a, ces.c);
                        cckVar.Z(cdtVar);
                        P = cdtVar;
                    }
                    cdi cdiVar = (cdi) P;
                    boolean A2 = b2.A(ev(cdiVar)) | ((1879048192 & i10) == 536870912) | b2.A(resources);
                    Object P2 = cckVar.P();
                    if (A2 || P2 == cbk.a) {
                        List ev = ev(cdiVar);
                        ev.getClass();
                        resources.getClass();
                        if (!ev.isEmpty()) {
                            i11 = i10;
                            P2 = ListFormatter.getInstance(Locale.getDefault(), ListFormatter.Type.UNITS, ListFormatter.Width.WIDE).format(ev);
                            P2.getClass();
                            if (num2 != null) {
                                P2 = resources.getString(R.string.suggested_widget_content_description, num2, P2);
                            }
                        } else if (num2 != null) {
                            P2 = resources.getString(R.string.suggested_widget_fallback_content_description, Integer.valueOf(num2.intValue()));
                            i11 = i10;
                        } else {
                            i11 = i10;
                            P2 = null;
                        }
                        cckVar.Z(P2);
                    } else {
                        i11 = i10;
                    }
                    Object obj = (String) P2;
                    boolean A3 = b2.A(obj);
                    Object P3 = cckVar.P();
                    if (A3 || P3 == cbk.a) {
                        P3 = new gtm(obj, 18);
                        cckVar.Z(P3);
                    }
                    cnv b3 = djq.b(cnvVar4, false, (pkd) P3);
                    czh b4 = alq.b(cng.a, false);
                    Integer num4 = num2;
                    int f = a.f(cckVar.z);
                    cjx ad = cckVar.ad();
                    cnv l = pr.l(b2, b3);
                    pjs pjsVar = dbp.a;
                    b2.u();
                    if (cckVar.y) {
                        b2.i(pjsVar);
                    } else {
                        b2.w();
                    }
                    cft.b(b2, b4, dbp.e);
                    cft.b(b2, ad, dbp.d);
                    cft.b(b2, Integer.valueOf(f), dbp.f);
                    cft.a(b2, dbp.g);
                    cft.b(b2, l, dbp.c);
                    float f2 = gruVar.c;
                    float f3 = gruVar.d;
                    cnv cnvVar5 = cnv.e;
                    if (z3) {
                        cnvVar5 = dge.e(cnvVar5, "ActiveSharedWidgetPreview");
                    }
                    cnv cnvVar6 = cnvVar5;
                    if (!z3 || xcVar4 == null || uwVar3 == null) {
                        b2.t(-936578800);
                        cckVar.U(false);
                    } else {
                        b2.t(-937511683);
                        fri k = xc.k("widget_preview_persistent_layer", b2);
                        vs a2 = vo.a(null, 0.0f, 3);
                        vt c2 = vo.c(ely.aM(1, 500, null, 4), 2);
                        Object P4 = cckVar.P();
                        if (P4 == cbk.a) {
                            z6 = false;
                            P4 = new gvy(0 == true ? 1 : 0);
                            cckVar.Z(P4);
                        } else {
                            z6 = false;
                        }
                        cnvVar6 = ely.bk(xcVar4, cnvVar6, k, uwVar3, a2, c2, (va) P4, wz.a, 0.0f);
                        cckVar.U(z6);
                    }
                    cnv cnvVar7 = cnvVar6;
                    Object P5 = cckVar.P();
                    Object obj2 = cbk.a;
                    if (P5 == obj2) {
                        P5 = new guf(9);
                        cckVar.Z(P5);
                    }
                    cnv b5 = djq.b(cnvVar7, true, (pkd) P5);
                    drs drsVar = new drs(f2);
                    drs drsVar2 = new drs(f3);
                    cnv cnvVar8 = cnvVar4;
                    boolean A4 = b2.A(cdiVar) | ((i11 & 112) == 32);
                    Object P6 = cckVar.P();
                    if (A4 || P6 == obj2) {
                        P6 = new gow(pkdVar, cdiVar, 3, null);
                        cckVar.Z(P6);
                    }
                    cblVar2 = b2;
                    hhm.a(nyiVar3, b5, drsVar, drsVar2, z5, (pkd) P6, cblVar2, ((i11 >> 21) & 14) | ((i11 >> 12) & 57344), 0);
                    cckVar.U(true);
                    num3 = num4;
                    nyiVar2 = nyiVar3;
                    z4 = z5;
                    xcVar3 = xcVar4;
                    cnvVar3 = cnvVar8;
                    uwVar2 = uwVar3;
                } else {
                    cblVar2 = b2;
                    cblVar2.r();
                    uwVar2 = uwVar;
                    z3 = z;
                    num3 = num2;
                    xcVar3 = xcVar2;
                    cnvVar3 = cnvVar2;
                    z4 = z2;
                }
                H = cblVar2.H();
                if (H != null) {
                    H.c = new pkh() { // from class: gvv
                        @Override // defpackage.pkh
                        public final Object a(Object obj3, Object obj4) {
                            ((Integer) obj4).intValue();
                            gru gruVar2 = gru.this;
                            pkd pkdVar3 = pkdVar;
                            pkd pkdVar4 = pkdVar2;
                            cnv cnvVar9 = cnvVar3;
                            xc xcVar5 = xcVar3;
                            uw uwVar5 = uwVar2;
                            int i17 = i;
                            int i18 = i17 | 1;
                            int i19 = 306783378 & i18;
                            boolean z10 = z4;
                            int i20 = 613566756 & i18;
                            Integer num5 = num3;
                            hob.cj(gruVar2, pkdVar3, pkdVar4, cnvVar9, xcVar5, uwVar5, z3, nyiVar2, z10, num5, (cbl) obj3, (i18 & (-920350135)) | i19 | (i20 >> 1) | ((i19 << 1) & i20), i2);
                            return pgt.a;
                        }
                    };
                    return;
                }
                return;
            }
            xcVar2 = xcVar;
            i5 = i2 & 32;
            if (i5 != 0) {
            }
            i6 = i2 & 64;
            if (i6 == 0) {
            }
            if (i6 != 0) {
            }
            if ((12582912 & i) == 0) {
            }
            i7 = i2 & 256;
            if (i7 == 0) {
            }
            if (i7 != 0) {
            }
            i8 = i2 & 512;
            if (i8 != 0) {
            }
            if (b2.G((306783251 & i3) != 306783250, i3 & 1)) {
            }
            H = cblVar2.H();
            if (H != null) {
            }
        }
        cnvVar2 = cnvVar;
        i4 = i2 & 16;
        if (i4 == 0) {
        }
        xcVar2 = xcVar;
        i5 = i2 & 32;
        if (i5 != 0) {
        }
        i6 = i2 & 64;
        if (i6 == 0) {
        }
        if (i6 != 0) {
        }
        if ((12582912 & i) == 0) {
        }
        i7 = i2 & 256;
        if (i7 == 0) {
        }
        if (i7 != 0) {
        }
        i8 = i2 & 512;
        if (i8 != 0) {
        }
        if (b2.G((306783251 & i3) != 306783250, i3 & 1)) {
        }
        H = cblVar2.H();
        if (H != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:71:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void ck(final gso gsoVar, final pkd pkdVar, final pkd pkdVar2, cnv cnvVar, pkd pkdVar3, pkd pkdVar4, xc xcVar, uw uwVar, cbl cblVar, final int i, final int i2) {
        int i3;
        cnv cnvVar2;
        int i4;
        pkd pkdVar5;
        int i5;
        pkd pkdVar6;
        int i6;
        int i7;
        int i8;
        cbl cblVar2;
        final cnv cnvVar3;
        final pkd pkdVar7;
        final pkd pkdVar8;
        final xc xcVar2;
        final uw uwVar2;
        cei H;
        int i9;
        cnv cnvVar4;
        pkd pkdVar9;
        pkd pkdVar10;
        uw uwVar3;
        cnv cnvVar5;
        xc xcVar3;
        int i10 = i & 6;
        cbl b2 = cblVar.b(2144308692);
        if (i10 == 0) {
            i3 = (true != b2.C(gsoVar) ? 2 : 4) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= true != b2.C(pkdVar) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i3 |= true != b2.C(pkdVar2) ? 128 : 256;
        }
        int i11 = i2 & 8;
        if (i11 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            cnvVar2 = cnvVar;
            i3 |= true != b2.A(cnvVar2) ? 1024 : 2048;
            i4 = i2 & 16;
            if (i4 == 0) {
                i3 |= 24576;
            } else if ((i & 24576) == 0) {
                pkdVar5 = pkdVar3;
                i3 |= true != b2.C(pkdVar5) ? 8192 : 16384;
                i5 = i2 & 32;
                if (i5 != 0) {
                    i3 |= 196608;
                } else if ((196608 & i) == 0) {
                    pkdVar6 = pkdVar4;
                    i3 |= true != b2.C(pkdVar6) ? 65536 : 131072;
                    i6 = i2 & 64;
                    if (i6 == 0) {
                        i7 = i3 | 1572864;
                    } else {
                        int i12 = i3;
                        if ((i & 1572864) == 0) {
                            i7 = i12 | (true != b2.A(xcVar) ? 524288 : 1048576);
                        } else {
                            i7 = i12;
                        }
                    }
                    i8 = i2 & 128;
                    if (i8 == 0) {
                        i7 |= 12582912;
                    } else if ((i & 12582912) == 0) {
                        i7 |= true != ((i & 16777216) == 0 ? b2.A(uwVar) : b2.C(uwVar)) ? 4194304 : 8388608;
                    }
                    if (b2.G((4793491 & i7) == 4793490, i7 & 1)) {
                        b2.r();
                        cblVar2 = b2;
                        cnvVar3 = cnvVar2;
                        pkdVar7 = pkdVar5;
                        pkdVar8 = pkdVar6;
                        xcVar2 = xcVar;
                        uwVar2 = uwVar;
                    } else {
                        int i13 = i7 & 14;
                        if (i11 != 0) {
                            int i14 = i7;
                            cnvVar4 = cnv.e;
                            i9 = i14;
                        } else {
                            i9 = i7;
                            cnvVar4 = cnvVar2;
                        }
                        if (i4 != 0) {
                            cck cckVar = (cck) b2;
                            Object P = cckVar.P();
                            if (P == cbk.a) {
                                P = new guf(10);
                                cckVar.Z(P);
                            }
                            pkdVar7 = (pkd) P;
                        } else {
                            pkdVar7 = pkdVar5;
                        }
                        if (i5 != 0) {
                            cck cckVar2 = (cck) b2;
                            Object P2 = cckVar2.P();
                            if (P2 == cbk.a) {
                                P2 = new guf(11);
                                cckVar2.Z(P2);
                            }
                            pkdVar9 = (pkd) P2;
                        } else {
                            pkdVar9 = pkdVar6;
                        }
                        xc xcVar4 = i6 != 0 ? null : xcVar;
                        uw uwVar4 = i8 == 0 ? uwVar : null;
                        List list = gsoVar.c.j;
                        if (list.size() > 1) {
                            b2.t(2052153623);
                            int i15 = i9 << 3;
                            int i16 = i13 | (i15 & 896) | (i15 & 7168) | (i15 & 57344) | (458752 & i15) | (3670016 & i15) | (29360128 & i15) | (i15 & 234881024);
                            xc xcVar5 = xcVar4;
                            cm(gsoVar, list, pkdVar, pkdVar2, cnvVar4, pkdVar7, pkdVar9, xcVar5, uwVar4, b2, i16);
                            pkdVar10 = pkdVar9;
                            uwVar3 = uwVar4;
                            xcVar3 = xcVar5;
                            b2 = b2;
                            cnvVar5 = cnvVar4;
                            ((cck) b2).U(false);
                        } else {
                            xc xcVar6 = xcVar4;
                            pkdVar10 = pkdVar9;
                            uwVar3 = uwVar4;
                            cnvVar5 = cnvVar4;
                            b2.t(2052622901);
                            int i17 = i9 >> 3;
                            int i18 = (65534 & i9) | (458752 & i17) | (i17 & 3670016);
                            pkd pkdVar11 = pkdVar7;
                            cn(gsoVar, pkdVar, pkdVar2, cnvVar5, pkdVar11, xcVar6, uwVar3, b2, i18);
                            xcVar3 = xcVar6;
                            pkdVar7 = pkdVar11;
                            ((cck) b2).U(false);
                        }
                        xc xcVar7 = xcVar3;
                        uwVar2 = uwVar3;
                        pkdVar8 = pkdVar10;
                        cblVar2 = b2;
                        xcVar2 = xcVar7;
                        cnvVar3 = cnvVar5;
                    }
                    H = cblVar2.H();
                    if (H == null) {
                        H.c = new pkh() { // from class: gvx
                            @Override // defpackage.pkh
                            public final Object a(Object obj, Object obj2) {
                                cbl cblVar3 = (cbl) obj;
                                ((Integer) obj2).intValue();
                                gso gsoVar2 = gso.this;
                                pkd pkdVar12 = pkdVar;
                                pkd pkdVar13 = pkdVar2;
                                cnv cnvVar6 = cnvVar3;
                                int i19 = i | 1;
                                int i20 = 306783378 & i19;
                                int i21 = 613566756 & i19;
                                hob.ck(gsoVar2, pkdVar12, pkdVar13, cnvVar6, pkdVar7, pkdVar8, xcVar2, uwVar2, cblVar3, (i19 & (-920350135)) | i20 | (i21 >> 1) | ((i20 << 1) & i21), i2);
                                return pgt.a;
                            }
                        };
                        return;
                    }
                    return;
                }
                pkdVar6 = pkdVar4;
                i6 = i2 & 64;
                if (i6 == 0) {
                }
                i8 = i2 & 128;
                if (i8 == 0) {
                }
                if (b2.G((4793491 & i7) == 4793490, i7 & 1)) {
                }
                H = cblVar2.H();
                if (H == null) {
                }
            }
            pkdVar5 = pkdVar3;
            i5 = i2 & 32;
            if (i5 != 0) {
            }
            pkdVar6 = pkdVar4;
            i6 = i2 & 64;
            if (i6 == 0) {
            }
            i8 = i2 & 128;
            if (i8 == 0) {
            }
            if (b2.G((4793491 & i7) == 4793490, i7 & 1)) {
            }
            H = cblVar2.H();
            if (H == null) {
            }
        }
        cnvVar2 = cnvVar;
        i4 = i2 & 16;
        if (i4 == 0) {
        }
        pkdVar5 = pkdVar3;
        i5 = i2 & 32;
        if (i5 != 0) {
        }
        pkdVar6 = pkdVar4;
        i6 = i2 & 64;
        if (i6 == 0) {
        }
        i8 = i2 & 128;
        if (i8 == 0) {
        }
        if (b2.G((4793491 & i7) == 4793490, i7 & 1)) {
        }
        H = cblVar2.H();
        if (H == null) {
        }
    }

    public static void cl(final avh avhVar, final List list, final float f, final float f2, final gso gsoVar, final pkh pkhVar, final cnv cnvVar, final pkd pkdVar, final xc xcVar, final uw uwVar, cbl cblVar, final int i) {
        int i2;
        float f3;
        float f4;
        final gso gsoVar2;
        final pkh pkhVar2;
        final pkd pkdVar2;
        final xc xcVar2;
        poy poyVar;
        int i3 = i & 6;
        cbl b2 = cblVar.b(669274775);
        if (i3 == 0) {
            i2 = (true != b2.A(avhVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != ((i & 64) == 0 ? b2.A(list) : b2.C(list)) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            f3 = f;
            i2 |= true != b2.x(f3) ? 128 : 256;
        } else {
            f3 = f;
        }
        if ((i & 3072) == 0) {
            f4 = f2;
            i2 |= true != b2.x(f4) ? 1024 : 2048;
        } else {
            f4 = f2;
        }
        if ((i & 24576) == 0) {
            gsoVar2 = gsoVar;
            i2 |= true != b2.C(gsoVar2) ? 8192 : 16384;
        } else {
            gsoVar2 = gsoVar;
        }
        if ((196608 & i) == 0) {
            pkhVar2 = pkhVar;
            i2 |= true != b2.C(pkhVar2) ? 65536 : 131072;
        } else {
            pkhVar2 = pkhVar;
        }
        if ((1572864 & i) == 0) {
            i2 |= true != b2.A(cnvVar) ? 524288 : 1048576;
        }
        if ((12582912 & i) == 0) {
            pkdVar2 = pkdVar;
            i2 |= true != b2.C(pkdVar2) ? 4194304 : 8388608;
        } else {
            pkdVar2 = pkdVar;
        }
        if ((100663296 & i) == 0) {
            xcVar2 = xcVar;
            i2 |= true != b2.A(xcVar2) ? 33554432 : 67108864;
        } else {
            xcVar2 = xcVar;
        }
        if ((805306368 & i) == 0) {
            i2 |= true != ((1073741824 & i) == 0 ? b2.A(uwVar) : b2.C(uwVar)) ? 268435456 : 536870912;
        }
        if (b2.G((306783379 & i2) != 306783378, i2 & 1)) {
            cck cckVar = (cck) b2;
            Object P = cckVar.P();
            Object obj = cbk.a;
            if (P == obj) {
                P = ccf.a(pit.a, b2);
                cckVar.Z(P);
            }
            poy poyVar2 = (poy) P;
            Object P2 = cckVar.P();
            if (P2 == obj) {
                poyVar = poyVar2;
                cdt cdtVar = new cdt(Boolean.TRUE, ces.c);
                cckVar.Z(cdtVar);
                P2 = cdtVar;
            } else {
                poyVar = poyVar2;
            }
            final cdi cdiVar = (cdi) P2;
            pgt pgtVar = pgt.a;
            Object P3 = cckVar.P();
            if (P3 == obj) {
                P3 = new gta(cdiVar, (pio) null, 4);
                cckVar.Z(P3);
            }
            ccf.f(pgtVar, (pkh) P3, b2);
            final float f5 = f4;
            final float f6 = f3;
            final poy poyVar3 = poyVar;
            akt.g(aoj.n(cnvVar), null, ely.J(-1877325971, new pki() { // from class: gvr
                @Override // defpackage.pki
                public final Object a(Object obj2, Object obj3, Object obj4) {
                    alx alxVar = (alx) obj2;
                    cbl cblVar2 = (cbl) obj3;
                    int intValue = ((Integer) obj4).intValue();
                    alxVar.getClass();
                    int i4 = 1;
                    if ((intValue & 6) == 0) {
                        intValue |= true != cblVar2.A(alxVar) ? 2 : 4;
                    }
                    if (cblVar2.G((intValue & 19) != 18, intValue & 1)) {
                        float f7 = f5;
                        final List list2 = list;
                        final float f8 = f6;
                        float c2 = alxVar.c();
                        float size = list2.size();
                        Bitmap bitmap = gvp.a;
                        float f9 = 0.0f;
                        boolean z = drs.a((((size * f8) + 0.0f) + ((((float) (list2.size() + (-1))) * 40.0f) + 0.0f)) + 0.0f, c2) > 0;
                        float f10 = ((drs) pkv.w(new drs((((c2 - f8) + 0.0f) / 2.0f) + 0.0f), new drs(f9))).a;
                        aum aumVar = new aum(f8);
                        anv s = akt.s(f10, 2);
                        cnv e2 = dge.e(aoj.b(aoj.n(cnv.e), f7), "CandidateCarouselPager");
                        boolean C = cblVar2.C(list2);
                        Object f11 = cblVar2.f();
                        if (C || f11 == cbk.a) {
                            f11 = new gtm(list2, 20);
                            cblVar2.v(f11);
                        }
                        cnv b3 = djq.b(e2, false, (pkd) f11);
                        boolean C2 = cblVar2.C(list2);
                        Object f12 = cblVar2.f();
                        if (C2 || f12 == cbk.a) {
                            f12 = new gwd(list2, i4);
                            cblVar2.v(f12);
                        }
                        final xc xcVar3 = xcVar2;
                        final pkd pkdVar3 = pkdVar2;
                        final pkh pkhVar3 = pkhVar2;
                        final gso gsoVar3 = gsoVar2;
                        final cdi cdiVar2 = cdiVar;
                        final poy poyVar4 = poyVar3;
                        final uw uwVar2 = uwVar;
                        final avh avhVar2 = avhVar;
                        zj.ac(avhVar2, b3, s, aumVar, 40.0f, null, null, z, (pkd) f12, null, null, null, null, ely.J(998265805, new pkj() { // from class: gvq
                            @Override // defpackage.pkj
                            public final Object a(Object obj5, Object obj6, Object obj7, Object obj8) {
                                boolean booleanValue;
                                int intValue2 = ((Integer) obj6).intValue();
                                cbl cblVar3 = (cbl) obj7;
                                int intValue3 = ((Integer) obj8).intValue();
                                ((auy) obj5).getClass();
                                if ((intValue3 & 48) == 0) {
                                    intValue3 |= true != cblVar3.y(intValue2) ? 16 : 32;
                                }
                                int i5 = 0;
                                if (cblVar3.G((intValue3 & 145) != 144, intValue3 & 1)) {
                                    cdi cdiVar3 = cdiVar2;
                                    uw uwVar3 = uwVar2;
                                    float f13 = f8;
                                    avh avhVar3 = avhVar2;
                                    gru gruVar = (gru) list2.get(intValue2);
                                    int i6 = intValue2 == avhVar3.f() ? 140 : 240;
                                    cnv c3 = crm.c(aoj.b(aoj.i(cnv.e, f13), gruVar.d), new gvw(avhVar3, intValue2, f13, i5));
                                    booleanValue = ((Boolean) cdiVar3.a()).booleanValue();
                                    cnv co = hob.co(c3, uwVar3, i6, booleanValue, cblVar3, 0);
                                    int i7 = intValue3 & 112;
                                    Object f14 = cblVar3.f();
                                    if (i7 == 32 || f14 == cbk.a) {
                                        f14 = new cpp(intValue2, 5);
                                        cblVar3.v(f14);
                                    }
                                    cnv b4 = djq.b(co, true, (pkd) f14);
                                    Object f15 = cblVar3.f();
                                    Object obj9 = cbk.a;
                                    if (f15 == obj9) {
                                        f15 = new lv((byte[]) null, (byte[]) null);
                                        cblVar3.v(f15);
                                    }
                                    poy poyVar5 = poyVar4;
                                    lv lvVar = (lv) f15;
                                    boolean A = cblVar3.A(avhVar3);
                                    boolean z2 = i7 == 32;
                                    boolean C3 = A | z2 | cblVar3.C(poyVar5);
                                    Object f16 = cblVar3.f();
                                    if (C3 || f16 == obj9) {
                                        f16 = new gvu(avhVar3, intValue2, poyVar5, i5);
                                        cblVar3.v(f16);
                                    }
                                    cnv D = zj.D(b4, lvVar, null, true, null, null, (pjs) f16);
                                    czh b5 = alq.b(cng.e, false);
                                    int f17 = a.f(cblVar3.a());
                                    cjx L = cblVar3.L();
                                    cnv l = pr.l(cblVar3, D);
                                    pjs pjsVar = dbp.a;
                                    cblVar3.K();
                                    cblVar3.u();
                                    if (cblVar3.E()) {
                                        cblVar3.i(pjsVar);
                                    } else {
                                        cblVar3.w();
                                    }
                                    pkh pkhVar4 = pkhVar3;
                                    gso gsoVar4 = gsoVar3;
                                    cft.b(cblVar3, b5, dbp.e);
                                    cft.b(cblVar3, L, dbp.d);
                                    cft.b(cblVar3, Integer.valueOf(f17), dbp.f);
                                    cft.a(cblVar3, dbp.g);
                                    cft.b(cblVar3, l, dbp.c);
                                    nyi cY = hob.cY(gsoVar4, gruVar);
                                    int i8 = intValue2 + 1;
                                    boolean b6 = gruVar.b(gsoVar4.n);
                                    boolean z3 = intValue2 == avhVar3.f();
                                    boolean A2 = cblVar3.A(avhVar3) | z2 | cblVar3.C(poyVar5) | cblVar3.A(pkhVar4);
                                    Object f18 = cblVar3.f();
                                    if (A2 || f18 == obj9) {
                                        f18 = new ltk(pkhVar4, intValue2, avhVar3, poyVar5, 1);
                                        cblVar3.v(f18);
                                    }
                                    hob.cj(gruVar, (pkd) f18, pkdVar3, null, xcVar3, uwVar3, z3, cY, b6, Integer.valueOf(i8), cblVar3, 0, 8);
                                    cblVar3.m();
                                } else {
                                    cblVar3.r();
                                }
                                return pgt.a;
                            }
                        }, cblVar2), cblVar2, 196608, 196608, 31440);
                    } else {
                        cblVar2.r();
                    }
                    return pgt.a;
                }
            }, b2), b2, 3072);
        } else {
            b2.r();
        }
        cei H = b2.H();
        if (H != null) {
            H.c = new pkh() { // from class: gvs
                @Override // defpackage.pkh
                public final Object a(Object obj2, Object obj3) {
                    ((Integer) obj3).intValue();
                    avh avhVar2 = avh.this;
                    List list2 = list;
                    float f7 = f;
                    float f8 = f2;
                    gso gsoVar3 = gsoVar;
                    pkh pkhVar3 = pkhVar;
                    int i4 = i;
                    int i5 = i4 | 1;
                    int i6 = 306783378 & i5;
                    xc xcVar3 = xcVar;
                    int i7 = 613566756 & i5;
                    uw uwVar2 = uwVar;
                    hob.cl(avhVar2, list2, f7, f8, gsoVar3, pkhVar3, cnvVar, pkdVar, xcVar3, uwVar2, (cbl) obj2, (i5 & (-920350135)) | i6 | (i7 >> 1) | ((i6 << 1) & i7));
                    return pgt.a;
                }
            };
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:108:0x027a, code lost:
    
        if (r5 == r2) goto L124;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void cm(gso gsoVar, List list, pkd pkdVar, pkd pkdVar2, cnv cnvVar, pkd pkdVar3, pkd pkdVar4, xc xcVar, uw uwVar, cbl cblVar, int i) {
        int i2;
        xc xcVar2;
        gso gsoVar2;
        Object obj;
        cbl b2 = cblVar.b(-713301567);
        if ((i & 6) == 0) {
            i2 = (true != b2.C(gsoVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != ((i & 64) == 0 ? b2.A(list) : b2.C(list)) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != b2.C(pkdVar) ? 128 : 256;
        }
        if ((i & 3072) == 0) {
            i2 |= true != b2.C(pkdVar2) ? 1024 : 2048;
        }
        if ((i & 24576) == 0) {
            i2 |= true != b2.A(cnvVar) ? 8192 : 16384;
        }
        if ((i & 196608) == 0) {
            i2 |= true != b2.C(pkdVar3) ? 65536 : 131072;
        }
        if ((1572864 & i) == 0) {
            i2 |= true != b2.C(pkdVar4) ? 524288 : 1048576;
        }
        if ((12582912 & i) == 0) {
            xcVar2 = xcVar;
            i2 |= true != b2.A(xcVar2) ? 4194304 : 8388608;
        } else {
            xcVar2 = xcVar;
        }
        if ((100663296 & i) == 0) {
            i2 |= true != ((134217728 & i) == 0 ? b2.A(uwVar) : b2.C(uwVar)) ? 33554432 : 67108864;
        }
        if (b2.G((38347923 & i2) != 38347922, i2 & 1)) {
            int s = pkv.s(gsoVar.d, 0, pbt.e(list));
            int i3 = i2 & 112;
            boolean z = i3 == 32 || ((i2 & 64) != 0 && b2.C(list));
            cck cckVar = (cck) b2;
            Object P = cckVar.P();
            int i4 = i2;
            int i5 = 3;
            if (z || P == cbk.a) {
                P = new gvb(list, i5);
                cckVar.Z(P);
            }
            avh b3 = avj.b(s, (pjs) P, b2, 2);
            Object P2 = cckVar.P();
            Object obj2 = cbk.a;
            if (P2 == obj2) {
                P2 = new cme();
                cckVar.Z(P2);
            }
            cme cmeVar = (cme) P2;
            Integer valueOf = Integer.valueOf(b3.f());
            boolean A = ((i4 & 3670016) == 1048576) | b2.A(b3);
            Object P3 = cckVar.P();
            if (A || P3 == obj2) {
                P3 = new gny(pkdVar4, b3, (pio) null, 3);
                cckVar.Z(P3);
            }
            ccf.f(valueOf, (pkh) P3, b2);
            cnh cnhVar = cng.k;
            Bitmap bitmap = gvp.a;
            czh a2 = aly.a(alj.f(24.0f), cnhVar, b2, 54);
            int f = a.f(cckVar.z);
            cjx ad = cckVar.ad();
            cnv l = pr.l(b2, cnvVar);
            pjs pjsVar = dbp.a;
            b2.u();
            if (cckVar.y) {
                b2.i(pjsVar);
            } else {
                b2.w();
            }
            pkh pkhVar = dbp.e;
            cft.b(b2, a2, pkhVar);
            pkh pkhVar2 = dbp.d;
            cft.b(b2, ad, pkhVar2);
            Integer valueOf2 = Integer.valueOf(f);
            pkh pkhVar3 = dbp.f;
            cft.b(b2, valueOf2, pkhVar3);
            pkd pkdVar5 = dbp.g;
            cft.a(b2, pkdVar5);
            pkh pkhVar4 = dbp.c;
            cft.b(b2, l, pkhVar4);
            gru gruVar = gsoVar.c;
            cns cnsVar = cnv.e;
            cnv aO = aO(cnsVar, 16.0f);
            Object P4 = cckVar.P();
            if (P4 == obj2) {
                P4 = new deo(cmeVar, 14);
                cckVar.Z(P4);
            }
            int i6 = i4 << 3;
            cl(b3, list, gruVar.c, gruVar.d, gsoVar, (pkh) P4, aO, pkdVar3, xcVar2, uwVar, b2, i3 | 196608 | ((i4 << 12) & 57344) | ((i4 << 6) & 29360128) | (i6 & 234881024) | (i6 & 1879048192));
            gsoVar2 = gsoVar;
            cp(b3, uwVar, null, b2, (i4 >> 21) & 112);
            cnv eu = eu(cnsVar, uwVar);
            czh b4 = alq.b(cng.a, false);
            int f2 = a.f(cckVar.z);
            cjx ad2 = cckVar.ad();
            cnv l2 = pr.l(b2, eu);
            b2.u();
            if (cckVar.y) {
                b2.i(pjsVar);
            } else {
                b2.w();
            }
            cft.b(b2, b4, pkhVar);
            cft.b(b2, ad2, pkhVar2);
            cft.b(b2, Integer.valueOf(f2), pkhVar3);
            cft.a(b2, pkdVar5);
            cft.b(b2, l2, pkhVar4);
            grt grtVar = gsoVar2.h;
            boolean A2 = b2.A(b3) | ((i4 & 896) == 256);
            Object P5 = cckVar.P();
            if (A2) {
                obj = obj2;
            } else {
                obj = obj2;
            }
            P5 = new bgo(cmeVar, b3, pkdVar, 15, (int[]) null);
            cckVar.Z(P5);
            pjs pjsVar2 = (pjs) P5;
            boolean A3 = b2.A(b3) | ((i4 & 7168) == 2048);
            Object P6 = cckVar.P();
            if (A3 || P6 == obj) {
                P6 = new bgo(cmeVar, b3, pkdVar2, 16, (int[]) null);
                cckVar.Z(P6);
            }
            cq(grtVar, pjsVar2, (pjs) P6, null, b2, 0);
            cckVar.U(true);
            cckVar.U(true);
        } else {
            gsoVar2 = gsoVar;
            b2.r();
        }
        cei H = b2.H();
        if (H != null) {
            H.c = new gvt(gsoVar2, list, pkdVar, pkdVar2, cnvVar, pkdVar3, pkdVar4, xcVar, uwVar, i, 0);
        }
    }

    public static void cn(gso gsoVar, pkd pkdVar, pkd pkdVar2, cnv cnvVar, pkd pkdVar3, xc xcVar, uw uwVar, cbl cblVar, int i) {
        int i2;
        pkd pkdVar4;
        pkd pkdVar5;
        uw uwVar2;
        gso gsoVar2;
        Object obj;
        cdi cdiVar;
        int i3;
        Object P;
        int i4 = i & 6;
        cbl b2 = cblVar.b(-383722752);
        if (i4 == 0) {
            i2 = (true != b2.C(gsoVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != b2.C(pkdVar) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != b2.C(pkdVar2) ? 128 : 256;
        }
        if ((i & 3072) == 0) {
            i2 |= true != b2.A(cnvVar) ? 1024 : 2048;
        }
        if ((i & 24576) == 0) {
            i2 |= true != b2.C(pkdVar3) ? 8192 : 16384;
        }
        if ((196608 & i) == 0) {
            i2 |= true != b2.A(xcVar) ? 65536 : 131072;
        }
        if ((1572864 & i) == 0) {
            i2 |= true != ((2097152 & i) == 0 ? b2.A(uwVar) : b2.C(uwVar)) ? 524288 : 1048576;
        }
        if (b2.G((599187 & i2) != 599186, i2 & 1)) {
            cck cckVar = (cck) b2;
            Object P2 = cckVar.P();
            Object obj2 = cbk.a;
            if (P2 == obj2) {
                cdt cdtVar = new cdt(null, ces.c);
                cckVar.Z(cdtVar);
                P2 = cdtVar;
            }
            cdi cdiVar2 = (cdi) P2;
            cnh cnhVar = cng.k;
            Bitmap bitmap = gvp.a;
            czh a2 = aly.a(alj.f(24.0f), cnhVar, b2, 54);
            int i5 = i2;
            int f = a.f(cckVar.z);
            cjx ad = cckVar.ad();
            cnv l = pr.l(b2, cnvVar);
            pjs pjsVar = dbp.a;
            b2.u();
            if (cckVar.y) {
                b2.i(pjsVar);
            } else {
                b2.w();
            }
            pkh pkhVar = dbp.e;
            cft.b(b2, a2, pkhVar);
            pkh pkhVar2 = dbp.d;
            cft.b(b2, ad, pkhVar2);
            Integer valueOf = Integer.valueOf(f);
            pkh pkhVar3 = dbp.f;
            cft.b(b2, valueOf, pkhVar3);
            pkd pkdVar6 = dbp.g;
            cft.a(b2, pkdVar6);
            pkh pkhVar4 = dbp.c;
            cft.b(b2, l, pkhVar4);
            cns cnsVar = cnv.e;
            cnv co = co(cnsVar, uwVar, 0, false, b2, 6);
            cni cniVar = cng.a;
            czh b3 = alq.b(cniVar, false);
            int f2 = a.f(cckVar.z);
            cjx ad2 = cckVar.ad();
            cnv l2 = pr.l(b2, co);
            b2.u();
            if (cckVar.y) {
                b2.i(pjsVar);
            } else {
                b2.w();
            }
            cft.b(b2, b3, pkhVar);
            cft.b(b2, ad2, pkhVar2);
            cft.b(b2, Integer.valueOf(f2), pkhVar3);
            cft.a(b2, pkdVar6);
            cft.b(b2, l2, pkhVar4);
            gru gruVar = gsoVar.c;
            nyi h = gsoVar.h();
            boolean b4 = gsoVar.g().b(gsoVar.n);
            Object P3 = cckVar.P();
            if (P3 == obj2) {
                P3 = new gtm(cdiVar2, 19);
                cckVar.Z(P3);
            }
            int i6 = i5 >> 3;
            cj(gruVar, (pkd) P3, pkdVar3, null, xcVar, uwVar, true, h, b4, null, b2, ((i5 >> 6) & 896) | 1572912 | (i6 & 57344) | (i6 & 458752), 520);
            uwVar2 = uwVar;
            cckVar.U(true);
            cnv eu = eu(cnsVar, uwVar2);
            czh b5 = alq.b(cniVar, false);
            int f3 = a.f(cckVar.z);
            cjx ad3 = cckVar.ad();
            cnv l3 = pr.l(b2, eu);
            b2.u();
            if (cckVar.y) {
                b2.i(pjsVar);
            } else {
                b2.w();
            }
            cft.b(b2, b5, pkhVar);
            cft.b(b2, ad3, pkhVar2);
            cft.b(b2, Integer.valueOf(f3), pkhVar3);
            cft.a(b2, pkdVar6);
            cft.b(b2, l3, pkhVar4);
            gsoVar2 = gsoVar;
            grt grtVar = gsoVar2.h;
            int i7 = i5 & 112;
            Object P4 = cckVar.P();
            if (i7 != 32) {
                obj = obj2;
                if (P4 != obj) {
                    pkdVar4 = pkdVar;
                    cdiVar = cdiVar2;
                    i3 = i5 & 896;
                    pjs pjsVar2 = (pjs) P4;
                    P = cckVar.P();
                    if (i3 != 256 || P == obj) {
                        pkdVar5 = pkdVar2;
                        P = new exd(pkdVar5, cdiVar, 17);
                        cckVar.Z(P);
                    } else {
                        pkdVar5 = pkdVar2;
                    }
                    cq(grtVar, pjsVar2, (pjs) P, null, b2, 0);
                    b2 = b2;
                    cckVar.U(true);
                    cckVar.U(true);
                }
            } else {
                obj = obj2;
            }
            pkdVar4 = pkdVar;
            cdiVar = cdiVar2;
            P4 = new exd(pkdVar4, cdiVar, 16);
            cckVar.Z(P4);
            i3 = i5 & 896;
            pjs pjsVar22 = (pjs) P4;
            P = cckVar.P();
            if (i3 != 256) {
            }
            pkdVar5 = pkdVar2;
            P = new exd(pkdVar5, cdiVar, 17);
            cckVar.Z(P);
            cq(grtVar, pjsVar22, (pjs) P, null, b2, 0);
            b2 = b2;
            cckVar.U(true);
            cckVar.U(true);
        } else {
            pkdVar4 = pkdVar;
            pkdVar5 = pkdVar2;
            uwVar2 = uwVar;
            gsoVar2 = gsoVar;
            b2.r();
        }
        cei H = b2.H();
        if (H != null) {
            H.c = new hdd(gsoVar2, pkdVar4, pkdVar5, cnvVar, pkdVar3, xcVar, uwVar2, i, 1);
        }
    }

    public static cnv co(cnv cnvVar, uw uwVar, int i, boolean z, cbl cblVar, int i2) {
        cblVar.t(1318843318);
        if (uwVar == null) {
            cblVar.t(-699326758);
            cblVar.n();
        } else {
            cblVar.t(393084158);
            boolean a2 = hhp.a(hhp.a, cblVar);
            cblVar.n();
            if (a2) {
                Object f = cblVar.f();
                Object obj = cbk.a;
                if (f == obj) {
                    f = Boolean.valueOf((!((i2 & 4) == 0)) | z);
                    cblVar.v(f);
                }
                if (((Boolean) f).booleanValue()) {
                    Object f2 = cblVar.f();
                    if (f2 == obj) {
                        f2 = xy.a(0.5f);
                        cblVar.v(f2);
                    }
                    xx xxVar = (xx) f2;
                    Object f3 = cblVar.f();
                    if (f3 == obj) {
                        f3 = xy.a(0.0f);
                        cblVar.v(f3);
                    }
                    if ((i2 & 2) != 0) {
                        i = 140;
                    }
                    int i3 = i;
                    xx xxVar2 = (xx) f3;
                    pgt pgtVar = pgt.a;
                    boolean y = cblVar.y(i3) | cblVar.C(xxVar) | cblVar.C(xxVar2);
                    Object f4 = cblVar.f();
                    if (y || f4 == obj) {
                        Object hazVar = new haz(i3, xxVar, xxVar2, (pio) null, 1);
                        cblVar.v(hazVar);
                        f4 = hazVar;
                    }
                    ccf.f(pgtVar, (pkh) f4, cblVar);
                    boolean C = cblVar.C(xxVar) | cblVar.C(xxVar2);
                    Object f5 = cblVar.f();
                    if (C || f5 == obj) {
                        f5 = new gow(xxVar, xxVar2, 4);
                        cblVar.v(f5);
                    }
                    cnvVar = crm.c(cnvVar, (pkd) f5);
                }
            }
        }
        cblVar.n();
        return cnvVar;
    }

    public static void cp(avh avhVar, uw uwVar, cnv cnvVar, cbl cblVar, int i) {
        int i2;
        cnv cnvVar2;
        int i3 = i & 6;
        cbl b2 = cblVar.b(1923269883);
        if (i3 == 0) {
            i2 = i | (true != b2.A(avhVar) ? 2 : 4);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != ((i & 64) == 0 ? b2.A(uwVar) : b2.C(uwVar)) ? 16 : 32;
        }
        int i4 = i2 | 384;
        if (b2.G((i4 & 19) != 18, i4 & 1)) {
            cns cnsVar = cnv.e;
            cnv eu = eu(cnsVar, uwVar);
            czh b3 = alq.b(cng.a, false);
            cck cckVar = (cck) b2;
            int f = a.f(cckVar.z);
            cjx ad = cckVar.ad();
            cnv l = pr.l(b2, eu);
            pjs pjsVar = dbp.a;
            b2.u();
            if (cckVar.y) {
                b2.i(pjsVar);
            } else {
                b2.w();
            }
            cft.b(b2, b3, dbp.e);
            cft.b(b2, ad, dbp.d);
            cft.b(b2, Integer.valueOf(f), dbp.f);
            cft.a(b2, dbp.g);
            cft.b(b2, l, dbp.c);
            aB(avhVar, null, 0, 0L, 0L, false, b2, i4 & 14);
            cckVar.U(true);
            cnvVar2 = cnsVar;
        } else {
            b2.r();
            cnvVar2 = cnvVar;
        }
        cei H = b2.H();
        if (H != null) {
            H.c = new gwf((Object) avhVar, (Object) uwVar, (Object) cnvVar2, i, 1, (byte[]) null);
        }
    }

    public static void cq(grt grtVar, pjs pjsVar, pjs pjsVar2, cnv cnvVar, cbl cblVar, int i) {
        int i2;
        pjs pjsVar3;
        cnv cnvVar2;
        int i3 = i & 6;
        cbl b2 = cblVar.b(-467722845);
        if (i3 == 0) {
            i2 = (true != b2.y(grtVar == null ? -1 : grtVar.ordinal()) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != b2.C(pjsVar) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            pjsVar3 = pjsVar2;
            i2 |= true != b2.C(pjsVar3) ? 128 : 256;
        } else {
            pjsVar3 = pjsVar2;
        }
        int i4 = i2 | 3072;
        if (b2.G((i4 & 147) != 146, i4 & 1)) {
            cnvVar2 = cnv.e;
            Bitmap bitmap = gvp.a;
            czh a2 = aoe.a(alj.f(8.0f), cng.n, b2, 54);
            cck cckVar = (cck) b2;
            int f = a.f(cckVar.z);
            cjx ad = cckVar.ad();
            cnv l = pr.l(b2, cnvVar2);
            pjs pjsVar4 = dbp.a;
            b2.u();
            if (cckVar.y) {
                b2.i(pjsVar4);
            } else {
                b2.w();
            }
            cft.b(b2, a2, dbp.e);
            cft.b(b2, ad, dbp.d);
            cft.b(b2, Integer.valueOf(f), dbp.f);
            cft.a(b2, dbp.g);
            cft.b(b2, l, dbp.c);
            fnm.W(null, 1, grtVar == grt.a, pjsVar, b2, ((i4 << 6) & 7168) | 48);
            fnm.W(null, 2, grtVar == grt.b, pjsVar3, b2, ((i4 << 3) & 7168) | 48);
            cckVar.U(true);
        } else {
            b2.r();
            cnvVar2 = cnvVar;
        }
        cei H = b2.H();
        if (H != null) {
            H.c = new dsq(grtVar, pjsVar, pjsVar2, cnvVar2, i, 7);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void cr(cnv cnvVar, cbl cblVar, int i) {
        cbl cblVar2;
        cnv cnvVar2;
        int i2 = i | 6;
        cbl b2 = cblVar.b(1653641705);
        if (b2.G(i2 & 1, i2 & 1)) {
            cnvVar2 = cnv.e;
            cblVar2 = b2;
            bnt.c(dgg.d(R.string.prompt_screen_footer_text, b2), cnvVar2, pz.e(b2).q, null, 0L, null, 0L, new drc(3), 0L, 0, false, 2, 0, null, pz.h(b2).n, cblVar2, (i2 << 3) & 112, 24576, 113656);
        } else {
            cblVar2 = b2;
            cblVar2.r();
            cnvVar2 = cnvVar;
        }
        cei H = cblVar2.H();
        if (H != null) {
            H.c = new bky(cnvVar2, i, 9);
        }
    }

    public static void cs(mfd mfdVar, pjs pjsVar, cnv cnvVar, cbl cblVar, int i) {
        int i2;
        mfd mfdVar2;
        pjs pjsVar2;
        cnv cnvVar2;
        mfdVar.getClass();
        pjsVar.getClass();
        int i3 = i & 6;
        cbl b2 = cblVar.b(1136495971);
        if (i3 == 0) {
            i2 = (true != b2.C(mfdVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != b2.C(pjsVar) ? 16 : 32;
        }
        int i4 = i2 | 384;
        if (b2.G((i4 & 19) != 18, i4 & 1)) {
            cns cnsVar = cnv.e;
            int i5 = i4 << 6;
            hdy.a(dgg.d(R.string.result_screen_change_style_button, b2), "ResultStep:ChangeStyleButton:Click", mfdVar, pjsVar, cnsVar, 0.0f, null, b2, (i5 & 896) | 48 | (i5 & 7168) | (i5 & 57344), 96);
            mfdVar2 = mfdVar;
            pjsVar2 = pjsVar;
            cnvVar2 = cnsVar;
        } else {
            mfdVar2 = mfdVar;
            pjsVar2 = pjsVar;
            b2.r();
            cnvVar2 = cnvVar;
        }
        cei H = b2.H();
        if (H != null) {
            H.c = new blz(mfdVar2, pjsVar2, cnvVar2, i, 20);
        }
    }

    public static void ct(mfd mfdVar, pjs pjsVar, cnv cnvVar, cbl cblVar, int i) {
        int i2;
        mfd mfdVar2;
        pjs pjsVar2;
        cnv cnvVar2;
        mfdVar.getClass();
        pjsVar.getClass();
        int i3 = i & 6;
        cbl b2 = cblVar.b(-486159684);
        if (i3 == 0) {
            i2 = (true != b2.C(mfdVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != b2.C(pjsVar) ? 16 : 32;
        }
        int i4 = i2 | 384;
        if (b2.G((i4 & 19) != 18, i4 & 1)) {
            cns cnsVar = cnv.e;
            int i5 = i4 << 6;
            hdy.a(dgg.d(R.string.result_screen_create_new_widget_button, b2), "ResultStep:CreateNewWidgetButton:Click", mfdVar, pjsVar, cnsVar, 0.0f, null, b2, (i5 & 896) | 48 | (i5 & 7168) | (i5 & 57344), 96);
            mfdVar2 = mfdVar;
            pjsVar2 = pjsVar;
            cnvVar2 = cnsVar;
        } else {
            mfdVar2 = mfdVar;
            pjsVar2 = pjsVar;
            b2.r();
            cnvVar2 = cnvVar;
        }
        cei H = b2.H();
        if (H != null) {
            H.c = new blz(mfdVar2, pjsVar2, cnvVar2, i, 18);
        }
    }

    public static void cu(mfd mfdVar, pjs pjsVar, cnv cnvVar, cbl cblVar, int i) {
        int i2;
        mfd mfdVar2;
        pjs pjsVar2;
        cnv cnvVar2;
        mfdVar.getClass();
        pjsVar.getClass();
        int i3 = i & 6;
        cbl b2 = cblVar.b(144722622);
        if (i3 == 0) {
            i2 = (true != b2.C(mfdVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != b2.C(pjsVar) ? 16 : 32;
        }
        int i4 = i2 | 384;
        if (b2.G((i4 & 19) != 18, i4 & 1)) {
            cns cnsVar = cnv.e;
            int i5 = i4 << 6;
            hdy.a(dgg.d(R.string.result_screen_edit_button, b2), "ResultStep:EditButton:Click", mfdVar, pjsVar, cnsVar, 0.0f, null, b2, (i5 & 896) | 48 | (i5 & 7168) | (i5 & 57344), 96);
            mfdVar2 = mfdVar;
            pjsVar2 = pjsVar;
            cnvVar2 = cnsVar;
        } else {
            mfdVar2 = mfdVar;
            pjsVar2 = pjsVar;
            b2.r();
            cnvVar2 = cnvVar;
        }
        cei H = b2.H();
        if (H != null) {
            H.c = new blz(mfdVar2, pjsVar2, cnvVar2, i, 19);
        }
    }

    public static /* synthetic */ pgt cv(mfd mfdVar, pjs pjsVar, cbl cblVar, int i) {
        if (cblVar.G((i & 3) != 2, i & 1)) {
            gvm.a(mfdVar, pjsVar, null, cblVar, 0);
        } else {
            cblVar.r();
        }
        return pgt.a;
    }

    public static /* synthetic */ pgt cw(mfd mfdVar, pjs pjsVar, cbl cblVar, int i) {
        if (cblVar.G((i & 3) != 2, i & 1)) {
            cu(mfdVar, pjsVar, null, cblVar, 0);
        } else {
            cblVar.r();
        }
        return pgt.a;
    }

    public static /* synthetic */ pgt cx(mfd mfdVar, pjs pjsVar, cbl cblVar, int i) {
        if (cblVar.G((i & 3) != 2, i & 1)) {
            ct(mfdVar, pjsVar, null, cblVar, 0);
        } else {
            cblVar.r();
        }
        return pgt.a;
    }

    public static void cy(final gso gsoVar, final gms gmsVar, final mfd mfdVar, final hin hinVar, final pjs pjsVar, final pkd pkdVar, final pkd pkdVar2, final pjs pjsVar2, final cnv cnvVar, final pkd pkdVar3, final pjs pjsVar3, final pjs pjsVar4, final pjs pjsVar5, final pjs pjsVar6, final pkd pkdVar4, final pkd pkdVar5, final pjs pjsVar7, final boolean z, final boolean z2, cbl cblVar, final int i, final int i2) {
        gso gsoVar2;
        int i3;
        mfd mfdVar2;
        int i4;
        pkd pkdVar6;
        int i5;
        pkd pkdVar7;
        int i6;
        pjs pjsVar8;
        int i7;
        cnv cnvVar2;
        pkd pkdVar8;
        pjs pjsVar9;
        int i8;
        int i9;
        pjs pjsVar10;
        int i10;
        boolean z3;
        int i11;
        int i12;
        boolean z4;
        cbl cblVar2;
        int i13 = i & 6;
        cbl b2 = cblVar.b(-1202293138);
        if (i13 == 0) {
            gsoVar2 = gsoVar;
            i3 = (true != b2.C(gsoVar2) ? 2 : 4) | i;
        } else {
            gsoVar2 = gsoVar;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= true != ((i & 64) == 0 ? b2.A(gmsVar) : b2.C(gmsVar)) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            mfdVar2 = mfdVar;
            i3 |= true != b2.C(mfdVar2) ? 128 : 256;
        } else {
            mfdVar2 = mfdVar;
        }
        if ((i & 3072) == 0) {
            i3 |= true != ((i & 4096) == 0 ? b2.A(hinVar) : b2.C(hinVar)) ? 1024 : 2048;
        }
        if ((i & 24576) == 0) {
            i3 |= true != b2.C(pjsVar) ? 8192 : 16384;
        }
        if ((i & 196608) == 0) {
            i4 = 196608;
            pkdVar6 = pkdVar;
            i3 |= true != b2.C(pkdVar6) ? 65536 : 131072;
        } else {
            i4 = 196608;
            pkdVar6 = pkdVar;
        }
        if ((i & 1572864) == 0) {
            i5 = 1572864;
            pkdVar7 = pkdVar2;
            i3 |= true != b2.C(pkdVar7) ? 524288 : 1048576;
        } else {
            i5 = 1572864;
            pkdVar7 = pkdVar2;
        }
        if ((i & 12582912) == 0) {
            i6 = 12582912;
            pjsVar8 = pjsVar2;
            i3 |= true != b2.C(pjsVar8) ? 4194304 : 8388608;
        } else {
            i6 = 12582912;
            pjsVar8 = pjsVar2;
        }
        if ((i & 100663296) == 0) {
            i7 = 100663296;
            cnvVar2 = cnvVar;
            i3 |= true != b2.A(cnvVar2) ? 33554432 : 67108864;
        } else {
            i7 = 100663296;
            cnvVar2 = cnvVar;
        }
        if ((805306368 & i) == 0) {
            pkdVar8 = pkdVar3;
            i3 |= true != b2.C(pkdVar8) ? 268435456 : 536870912;
        } else {
            pkdVar8 = pkdVar3;
        }
        if ((i2 & 6) == 0) {
            pjsVar9 = pjsVar3;
            i8 = i2 | (true != b2.C(pjsVar9) ? 2 : 4);
        } else {
            pjsVar9 = pjsVar3;
            i8 = i2;
        }
        int i14 = i8;
        if ((i2 & 48) == 0) {
            i9 = i14 | (true != b2.C(pjsVar4) ? 16 : 32);
        } else {
            i9 = i14;
        }
        if ((i2 & 384) == 0) {
            pjsVar10 = pjsVar5;
            i10 = i9 | (true != b2.C(pjsVar10) ? 128 : 256);
        } else {
            pjsVar10 = pjsVar5;
            i10 = i9;
        }
        if ((i2 & 3072) == 0) {
            i10 |= true == b2.C(pjsVar6) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            z3 = true;
            i10 |= true == b2.C(pkdVar4) ? 16384 : 8192;
        } else {
            z3 = true;
        }
        int i15 = i10;
        if ((i2 & i4) == 0) {
            i11 = i15 | (z3 == b2.C(pkdVar5) ? 131072 : 65536);
        } else {
            i11 = i15;
        }
        if ((i2 & i5) == 0) {
            i11 |= z3 != b2.C(pjsVar7) ? 524288 : 1048576;
        }
        if ((i2 & i6) == 0) {
            i11 |= z3 != b2.B(z) ? 4194304 : 8388608;
        }
        if ((i2 & i7) == 0) {
            i11 |= z3 != b2.B(z2) ? 33554432 : 67108864;
        }
        if ((306783379 & i3) == 306783378 && (i11 & 38347923) == 38347922) {
            z4 = false;
            i12 = 1;
        } else {
            i12 = 1;
            z4 = true;
        }
        if (b2.G(z4, i3 & i12)) {
            ((cck) b2).X(-127, null, 0, null);
            if ((i & 1) != 0 && !b2.D()) {
                b2.r();
            }
            b2.k();
            final xc xcVar = (xc) b2.e(hgo.a);
            final uw uwVar = (uw) b2.e(hgo.b);
            final gso gsoVar3 = gsoVar2;
            final pkd pkdVar9 = pkdVar7;
            final mfd mfdVar3 = mfdVar2;
            final pjs pjsVar11 = pjsVar8;
            final cnv cnvVar3 = cnvVar2;
            final pkd pkdVar10 = pkdVar8;
            final pjs pjsVar12 = pjsVar9;
            final pjs pjsVar13 = pjsVar10;
            final pkd pkdVar11 = pkdVar6;
            pkh pkhVar = new pkh() { // from class: gva
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r3v12, types: [java.lang.Object, yy] */
                @Override // defpackage.pkh
                public final Object a(Object obj, Object obj2) {
                    Object f;
                    int i16;
                    pjs pjsVar14;
                    cfp e2;
                    gva gvaVar;
                    cbl cblVar3 = (cbl) obj;
                    int intValue = ((Integer) obj2).intValue();
                    int i17 = 1;
                    if (cblVar3.G((intValue & 3) != 2, intValue & 1)) {
                        final ady aC = ely.aC(cblVar3);
                        Object f2 = cblVar3.f();
                        Object obj3 = cbk.a;
                        byte[] bArr = null;
                        if (f2 == obj3) {
                            f2 = new ecb((byte[]) null, (byte[]) null, (byte[]) null);
                            cblVar3.v(f2);
                        }
                        ecb ecbVar = (ecb) f2;
                        Object f3 = cblVar3.f();
                        if (f3 == obj3) {
                            f3 = ccf.a(pit.a, cblVar3);
                            cblVar3.v(f3);
                        }
                        final hin hinVar2 = hin.this;
                        poy poyVar = (poy) f3;
                        String d2 = dgg.d(R.string.widget_feedback_thanks_snackbar, cblVar3);
                        boolean C = cblVar3.C(hinVar2);
                        Object f4 = cblVar3.f();
                        if (C || f4 == obj3) {
                            f4 = new gvb(hinVar2, i17);
                            cblVar3.v(f4);
                        }
                        final mfd mfdVar4 = mfdVar3;
                        pjs b3 = irz.b(null, (pjs) f4, cblVar3, 1);
                        boolean C2 = cblVar3.C(mfdVar4) | cblVar3.A(b3);
                        Object f5 = cblVar3.f();
                        if (C2 || f5 == obj3) {
                            f5 = new exd(mfdVar4, b3, 14, bArr);
                            cblVar3.v(f5);
                        }
                        final uw uwVar2 = uwVar;
                        final gso gsoVar4 = gsoVar3;
                        gru gruVar = gsoVar4.c;
                        pjs pjsVar15 = (pjs) f5;
                        pgh cz = hob.cz(gruVar.f, gruVar.g, cblVar3);
                        final String str = (String) cz.a;
                        final String str2 = (String) cz.b;
                        final boolean a2 = him.a(cblVar3);
                        aan a3 = uwVar2 != null ? uwVar2.a() : null;
                        if (a3 == null) {
                            cblVar3.t(-603970965);
                            cblVar3.n();
                            pjsVar14 = pjsVar15;
                            i16 = 0;
                            e2 = null;
                        } else {
                            cblVar3.t(396159062);
                            big bigVar = new big(10);
                            bcc bccVar = aaw.a;
                            if (a3.C()) {
                                cblVar3.t(1666827533);
                                cblVar3.n();
                                f = a3.f();
                            } else {
                                cblVar3.t(1666573488);
                                boolean A = cblVar3.A(a3);
                                f = cblVar3.f();
                                if (A || f == obj3) {
                                    cll s = ely.s();
                                    pkd j = s != null ? s.j() : null;
                                    cll t = ely.t(s);
                                    try {
                                        Object f6 = a3.f();
                                        ely.u(s, t, j);
                                        cblVar3.v(f6);
                                        f = f6;
                                    } catch (Throwable th) {
                                        ely.u(s, t, j);
                                        throw th;
                                    }
                                }
                                cblVar3.n();
                            }
                            vf vfVar = (vf) f;
                            cblVar3.t(1667447088);
                            vf vfVar2 = vf.a;
                            float f7 = vfVar == vfVar2 ? 0.0f : 1.0f;
                            cblVar3.n();
                            Float valueOf = Float.valueOf(f7);
                            boolean A2 = cblVar3.A(a3);
                            Object f8 = cblVar3.f();
                            if (A2 || f8 == cbk.a) {
                                gvb gvbVar = new gvb(a3, 0);
                                ckb ckbVar = cfm.a;
                                i16 = 0;
                                f8 = new cca(gvbVar, null);
                                cblVar3.v(f8);
                            } else {
                                i16 = 0;
                            }
                            vf vfVar3 = (vf) ((cfp) f8).a();
                            cblVar3.t(1667447088);
                            float f9 = vfVar3 == vfVar2 ? 0.0f : 1.0f;
                            cblVar3.n();
                            Float valueOf2 = Float.valueOf(f9);
                            boolean A3 = cblVar3.A(a3);
                            Object f10 = cblVar3.f();
                            if (A3 || f10 == cbk.a) {
                                bhm bhmVar = new bhm(a3, 13);
                                ckb ckbVar2 = cfm.a;
                                f10 = new cca(bhmVar, null);
                                cblVar3.v(f10);
                            }
                            pjsVar14 = pjsVar15;
                            e2 = aas.e(a3, valueOf, valueOf2, bigVar.a(((cfp) f10).a(), cblVar3, Integer.valueOf(i16)), bccVar, cblVar3, 196608);
                            cblVar3.n();
                        }
                        float floatValue = e2 != null ? ((Number) e2.a()).floatValue() : 1.0f;
                        cnv m = aoj.m(cnvVar3);
                        Object f11 = cblVar3.f();
                        Object obj4 = cbk.a;
                        if (f11 == obj4) {
                            f11 = new guf(5);
                            cblVar3.v(f11);
                        }
                        final xc xcVar2 = xcVar;
                        final boolean z5 = z;
                        final pkd pkdVar12 = pkdVar4;
                        final pjs pjsVar16 = pjsVar13;
                        Object obj5 = f11;
                        final pjs pjsVar17 = pjsVar4;
                        final pjs pjsVar18 = pjsVar12;
                        final pkd pkdVar13 = pkdVar9;
                        final pkd pkdVar14 = pkdVar11;
                        final pjs pjsVar19 = pjsVar;
                        kwq.aN(djq.b(m, i16, (pkd) obj5), ely.J(615348760, new guy(hinVar2, pjsVar14, z2, 0), cblVar3), null, ely.J(-681017446, new deo(ecbVar, 12), cblVar3), null, 0, cre.h(pz.e(cblVar3).E, floatValue), 0L, null, ely.J(1817619747, new pki() { // from class: guz
                            @Override // defpackage.pki
                            public final Object a(Object obj6, Object obj7, Object obj8) {
                                anv anvVar = (anv) obj6;
                                cbl cblVar4 = (cbl) obj7;
                                int intValue2 = ((Integer) obj8).intValue();
                                anvVar.getClass();
                                if ((intValue2 & 6) == 0) {
                                    intValue2 |= true != cblVar4.A(anvVar) ? 2 : 4;
                                }
                                if (cblVar4.G((intValue2 & 19) != 18, intValue2 & 1)) {
                                    boolean z6 = z5;
                                    pkd pkdVar15 = pkdVar12;
                                    pjs pjsVar20 = pjsVar16;
                                    pjs pjsVar21 = pjsVar17;
                                    pjs pjsVar22 = pjsVar18;
                                    pkd pkdVar16 = pkdVar13;
                                    pkd pkdVar17 = pkdVar14;
                                    pjs pjsVar23 = pjsVar19;
                                    hin hinVar3 = hinVar2;
                                    mfd mfdVar5 = mfdVar4;
                                    gso gsoVar5 = gsoVar4;
                                    if (a2) {
                                        cblVar4.t(2057242533);
                                        pjs pjsVar24 = hinVar3.a;
                                        cnv o = akt.o(ely.ac(cnv.e, new anp(ely.X(cblVar4), 15)), anvVar);
                                        Object f12 = cblVar4.f();
                                        if (f12 == cbk.a) {
                                            f12 = new guf(4);
                                            cblVar4.v(f12);
                                        }
                                        gvl.a(gsoVar5, mfdVar5, pjsVar24, pjsVar23, pkdVar17, pkdVar16, djq.b(o, false, (pkd) f12), pjsVar22, pjsVar21, pjsVar20, pkdVar15, z6, cblVar4, 0, 0);
                                        cblVar4.n();
                                    } else {
                                        cblVar4.t(2058074883);
                                        pjs pjsVar25 = hinVar3.a;
                                        cnv o2 = akt.o(ely.ac(cnv.e, new anp(ely.X(cblVar4), 15)), anvVar);
                                        Object f13 = cblVar4.f();
                                        if (f13 == cbk.a) {
                                            f13 = new guf(6);
                                            cblVar4.v(f13);
                                        }
                                        uw uwVar3 = uwVar2;
                                        xc xcVar3 = xcVar2;
                                        gvh.a(gsoVar5, str, str2, mfdVar5, aC, pjsVar25, pjsVar23, pkdVar17, pkdVar16, djq.b(o2, false, (pkd) f13), pjsVar22, pjsVar21, pjsVar20, pkdVar15, z6, xcVar3, uwVar3, cblVar4, 0, 0);
                                        cblVar4.n();
                                    }
                                } else {
                                    cblVar4.r();
                                }
                                return pgt.a;
                            }
                        }, cblVar3), cblVar3, 805309488, 436);
                        gsi gsiVar = gsoVar4.i;
                        if (gsiVar == null) {
                            cblVar3.t(-601228705);
                            cblVar3.n();
                            gvaVar = this;
                        } else {
                            gvaVar = this;
                            pjs pjsVar20 = pjsVar6;
                            cblVar3.t(-601228704);
                            hob.F(new hic(gsiVar.a), pjsVar20, null, cblVar3, 8);
                            cblVar3.n();
                        }
                        gsp gspVar = gsoVar4.j;
                        if (gspVar == null) {
                            cblVar3.t(-600914210);
                            cblVar3.n();
                        } else {
                            cblVar3.t(-600914209);
                            gru g = gsoVar4.g();
                            gsw gswVar = gspVar.a;
                            if (gswVar == null) {
                                gswVar = gsoVar4.k;
                            }
                            gwh.h(gswVar, g.l, pkdVar5, pjsVar7, null, cblVar3, 0);
                            cblVar3.n();
                        }
                        grt grtVar = gsoVar4.f;
                        if (grtVar == null) {
                            cblVar3.t(-600478660);
                            cblVar3.n();
                        } else {
                            cblVar3.t(-600478659);
                            boolean z6 = grtVar == grt.a;
                            String str3 = gsoVar4.a;
                            String str4 = gsoVar4.g().a;
                            Bitmap bitmap = gsoVar4.o;
                            if (bitmap == null) {
                                Bitmap bitmap2 = guw.a;
                                bitmap = guw.a;
                            }
                            pkd pkdVar15 = pkdVar10;
                            gmn gmnVar = gsoVar4.g;
                            boolean A4 = cblVar3.A(pkdVar15) | cblVar3.y(grtVar.ordinal()) | cblVar3.C(poyVar) | cblVar3.A(d2);
                            Object f12 = cblVar3.f();
                            if (A4 || f12 == obj4) {
                                dtc dtcVar = new dtc(pkdVar15, grtVar, poyVar, ecbVar, d2, 3);
                                cblVar3.v(dtcVar);
                                f12 = dtcVar;
                            }
                            gmsVar.b(z6, str3, str4, bitmap, gmnVar, pjsVar11, (pjs) f12, cblVar3, 16777216);
                            cblVar3.n();
                        }
                    } else {
                        cblVar3.r();
                    }
                    return pgt.a;
                }
            };
            cblVar2 = b2;
            irz.a(302183, null, ely.J(1770242644, pkhVar, cblVar2), cblVar2, 390, 2);
        } else {
            cblVar2 = b2;
            cblVar2.r();
        }
        cei H = cblVar2.H();
        if (H != null) {
            H.c = new pkh() { // from class: gux
                @Override // defpackage.pkh
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    gso gsoVar4 = gso.this;
                    gms gmsVar2 = gmsVar;
                    mfd mfdVar4 = mfdVar;
                    hin hinVar2 = hinVar;
                    pjs pjsVar14 = pjsVar;
                    pkd pkdVar12 = pkdVar;
                    pkd pkdVar13 = pkdVar2;
                    pjs pjsVar15 = pjsVar2;
                    cnv cnvVar4 = cnvVar;
                    pkd pkdVar14 = pkdVar3;
                    pjs pjsVar16 = pjsVar3;
                    pjs pjsVar17 = pjsVar4;
                    pjs pjsVar18 = pjsVar5;
                    pjs pjsVar19 = pjsVar6;
                    pkd pkdVar15 = pkdVar4;
                    int i16 = i;
                    pkd pkdVar16 = pkdVar5;
                    int i17 = i2;
                    int i18 = i16 | 1;
                    int i19 = i17 & 306783378;
                    int i20 = i18 & 306783378;
                    int i21 = i20 << 1;
                    boolean z5 = z;
                    int i22 = i17 & 613566756;
                    int i23 = i18 & 613566756;
                    boolean z6 = z2;
                    hob.cy(gsoVar4, gmsVar2, mfdVar4, hinVar2, pjsVar14, pkdVar12, pkdVar13, pjsVar15, cnvVar4, pkdVar14, pjsVar16, pjsVar17, pjsVar18, pjsVar19, pkdVar15, pkdVar16, pjsVar7, z5, z6, (cbl) obj, (i18 & (-920350135)) | i20 | (i23 >> 1) | (i21 & i23), (i17 & (-920350135)) | i19 | (i22 >> 1) | ((i19 << 1) & i22));
                    return pgt.a;
                }
            };
        }
    }

    public static pgh cz(String str, String str2, cbl cblVar) {
        if (str2 == null) {
            if (str != null) {
                cblVar.t(-2126477313);
                str2 = dgg.d(R.string.partial_positive_explanation_title, cblVar);
                cblVar.n();
            } else {
                cblVar.t(-2126395442);
                str2 = dgg.d(R.string.result_screen_title, cblVar);
                cblVar.n();
            }
        }
        if (str == null) {
            cblVar.t(1455430277);
            str = dgg.d(R.string.result_screen_subtitle, cblVar);
        } else {
            cblVar.t(1455429812);
        }
        cblVar.n();
        return new pgh(str2, str);
    }

    public static /* synthetic */ Object d(hmv hmvVar, Context context, int i, nyi nyiVar, obc obcVar, Map map, pio pioVar) {
        AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(context);
        appWidgetManager.getClass();
        return hmvVar.b(context, i, nyiVar, obcVar, map, appWidgetManager, pioVar);
    }

    public static boolean dA() {
        return SdkExtensions.getExtensionVersion(30) >= 17;
    }

    public static boolean dB(Uri uri) {
        return uri != null && "content".equals(uri.getScheme()) && "media".equals(uri.getAuthority());
    }

    public static boolean dC(int i, int i2) {
        return i != Integer.MIN_VALUE && i2 != Integer.MIN_VALUE && i <= 512 && i2 <= 384;
    }

    public static boolean dD(Uri uri) {
        return uri.getPathSegments().contains("video");
    }

    public static int dE(List list, fxo fxoVar) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            int a2 = fxoVar.a((fxk) list.get(i));
            if (a2 != -1) {
                return a2;
            }
        }
        return -1;
    }

    public static ImageHeaderParser$ImageType dF(List list, ByteBuffer byteBuffer) {
        return byteBuffer == null ? ImageHeaderParser$ImageType.UNKNOWN : dG(list, new fxl(byteBuffer, 0));
    }

    public static ImageHeaderParser$ImageType dG(List list, fxp fxpVar) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ImageHeaderParser$ImageType a2 = fxpVar.a((fxk) list.get(i));
            if (a2 != ImageHeaderParser$ImageType.UNKNOWN) {
                return a2;
            }
        }
        return ImageHeaderParser$ImageType.UNKNOWN;
    }

    public static int dH(List list, InputStream inputStream, gas gasVar) {
        if (inputStream == null) {
            return -1;
        }
        if (!inputStream.markSupported()) {
            inputStream = new get(inputStream, gasVar);
        }
        inputStream.mark(5242880);
        return dE(list, new fxn(inputStream, gasVar, 0));
    }

    public static int dI(List list, ByteBuffer byteBuffer, gas gasVar) {
        if (byteBuffer == null) {
            return -1;
        }
        return dE(list, new fxn(byteBuffer, gasVar, 1));
    }

    public static ImageHeaderParser$ImageType dJ(List list, InputStream inputStream, gas gasVar) {
        if (inputStream == null) {
            return ImageHeaderParser$ImageType.UNKNOWN;
        }
        if (!inputStream.markSupported()) {
            inputStream = new get(inputStream, gasVar);
        }
        inputStream.mark(5242880);
        return dG(list, new fxl(inputStream, 1));
    }

    public static /* synthetic */ String dK(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? "null" : "MEMORY_CACHE" : "RESOURCE_DISK_CACHE" : "DATA_DISK_CACHE" : "REMOTE" : "LOCAL";
    }

    public static boolean dL(flg flgVar) {
        return flgVar.c > 0;
    }

    public static boolean dM(flg flgVar) {
        int i = flgVar.c;
        return i == 90 || i == 270;
    }

    public static double dN(int i, int i2, int i3, int i4, int i5, fpd fpdVar) {
        fpdVar.getClass();
        double d2 = i2;
        double d3 = i;
        double d4 = i3 / d3;
        double d5 = i4 / d2;
        double min = i5 + (-1) != 0 ? Math.min(d4, d5) : Math.max(d4, d5);
        fpb fpbVar = fpdVar.b;
        if (fpbVar instanceof foz) {
            min = pkv.l(min, 4096.0d / d3);
        }
        fpb fpbVar2 = fpdVar.c;
        if (!(fpbVar2 instanceof foz)) {
            return min;
        }
        return pkv.l(min, 4096.0d / d2);
    }

    public static long dO(int i, int i2, fpd fpdVar, int i3, fpd fpdVar2) {
        fpdVar2.getClass();
        if (!fnm.g(fpdVar)) {
            i = ex(fpdVar.b, i3);
            i2 = ex(fpdVar.c, i3);
        }
        fpb fpbVar = fpdVar2.b;
        if ((fpbVar instanceof foz) && !fpt.c(i)) {
            i = pkv.r(i, 4096);
        }
        fpb fpbVar2 = fpdVar2.c;
        if ((fpbVar2 instanceof foz) && !fpt.c(i2)) {
            i2 = pkv.r(i2, 4096);
        }
        return (i << 32) | (i2 & 4294967295L);
    }

    public static String dP(fkv fkvVar) {
        List dQ = dQ(fkvVar);
        if (dQ.isEmpty()) {
            return null;
        }
        String str = fkvVar.e;
        str.getClass();
        String str2 = fkvVar.b;
        return pbt.ae(dQ, str2, true != plb.m(str, str2, false) ? "" : str2, null, null, 60);
    }

    public static List dQ(fkv fkvVar) {
        String str = fkvVar.e;
        if (str == null) {
            return phj.a;
        }
        ArrayList arrayList = new ArrayList();
        int i = -1;
        while (i < str.length()) {
            int i2 = i + 1;
            int indexOf = str.indexOf(47, i2);
            if (indexOf == -1) {
                indexOf = str.length();
            }
            String substring = str.substring(i2, indexOf);
            substring.getClass();
            if (substring.length() > 0) {
                arrayList.add(substring);
            }
            i = indexOf;
        }
        return arrayList;
    }

    public static /* synthetic */ fkv dR(String str) {
        String str2 = qje.a;
        StringBuilder sb = new StringBuilder("file:");
        if (str != null) {
            sb.append(str);
        }
        return new fkv(sb.toString(), str2, "file", null, str);
    }

    public static /* synthetic */ fkv dS(String str) {
        int i;
        int i2;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7 = qje.a;
        String K = !plb.d(str7, "/") ? plb.K(str, str7, "/") : str;
        boolean z = true;
        int i3 = 0;
        int i4 = -1;
        int i5 = -1;
        int i6 = -1;
        int i7 = -1;
        int i8 = -1;
        while (i3 < K.length()) {
            char charAt = K.charAt(i3);
            if (charAt != '#') {
                if (charAt != '/') {
                    if (charAt != ':') {
                        if (charAt == '?' && i6 == -1) {
                            if (i4 == -1) {
                                i6 = i3 + 1;
                                i4 = -1;
                            }
                            i6 = -1;
                        }
                    } else if (z && i6 == -1) {
                        if (i4 == -1) {
                            int i9 = i3 + 2;
                            if (i9 < str.length() && str.charAt(i3 + 1) == '/' && str.charAt(i9) == '/' && i5 == -1) {
                                i7 = i3 + 3;
                                z = false;
                                i5 = -1;
                                i6 = -1;
                                i8 = i3;
                                i3 = i9;
                                i4 = -1;
                            } else {
                                if (plb.d(K, str)) {
                                    i5 = i3 + 1;
                                    i4 = -1;
                                    i6 = -1;
                                    i8 = i3;
                                    i3 = i5;
                                    i7 = i3;
                                }
                                i4 = -1;
                                i6 = -1;
                            }
                        }
                        i6 = -1;
                    }
                } else if (i5 == -1) {
                    if (i6 != -1) {
                        i5 = -1;
                    } else if (i4 == -1) {
                        i5 = i7 == -1 ? 0 : i3;
                        z = false;
                        i4 = -1;
                        i6 = -1;
                    } else {
                        i5 = -1;
                        i6 = -1;
                    }
                }
            } else if (i4 == -1) {
                i4 = i3 + 1;
            }
            i3++;
        }
        if (i4 == -1) {
            i = Integer.MAX_VALUE;
            i4 = -1;
        } else {
            i = i4 - 1;
        }
        int min = Math.min(i, K.length());
        if (i6 == -1) {
            i2 = Integer.MAX_VALUE;
            i6 = -1;
        } else {
            i2 = i6 - 1;
        }
        int min2 = Math.min(i2, min);
        if (i7 != -1) {
            str3 = K.substring(0, i8);
            str3.getClass();
            str2 = K.substring(i7, Math.min(i5 != -1 ? i5 : Integer.MAX_VALUE, min2));
            str2.getClass();
        } else {
            str2 = null;
            str3 = null;
        }
        if (i5 != -1) {
            str4 = K.substring(i5, min2);
            str4.getClass();
        } else {
            str4 = null;
        }
        if (i6 != -1) {
            str5 = K.substring(i6, min);
            str5.getClass();
        } else {
            str5 = null;
        }
        if (i4 != -1) {
            str6 = K.substring(i4, K.length());
            str6.getClass();
        } else {
            str6 = null;
        }
        byte[] bArr = new byte[Math.max(0, Math.max(ey(str3), Math.max(ey(str2), Math.max(ey(str4), Math.max(ey(str5), ey(str6))))) - 2)];
        String str8 = str5;
        String ez = str3 != null ? ez(str3, bArr) : null;
        String ez2 = str2 != null ? ez(str2, bArr) : null;
        String ez3 = str4 != null ? ez(str4, bArr) : null;
        if (str8 != null) {
            ez(str8, bArr);
        }
        if (str6 != null) {
            ez(str6, bArr);
        }
        return new fkv(K, str7, ez, ez2, ez3);
    }

    public static fkk dT(Drawable drawable) {
        if (!(drawable instanceof BitmapDrawable)) {
            return new fkf(drawable);
        }
        Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
        bitmap.getClass();
        return dU(bitmap);
    }

    public static fkc dU(Bitmap bitmap) {
        bitmap.getClass();
        return new fkc(bitmap);
    }

    public static fkd dV(List list, List list2, List list3, List list4, List list5) {
        return new fkd(mhp.av(list), mhp.av(list2), mhp.av(list3), mhp.av(list4), mhp.av(list5));
    }

    public static void dW(fle fleVar, List list) {
        list.add(new fbm(fleVar, 17));
    }

    public static void dX(fmj fmjVar, pmj pmjVar, List list) {
        list.add(new exd(fmjVar, pmjVar, 8, null));
    }

    public static void dY(fmw fmwVar, pmj pmjVar, List list) {
        list.add(new pgh(fmwVar, pmjVar));
    }

    public static void dZ(fmy fmyVar, pmj pmjVar, List list) {
        list.add(new pgh(fmyVar, pmjVar));
    }

    public static dqd da(cdi cdiVar) {
        return (dqd) cdiVar.a();
    }

    public static boolean db(gsr gsrVar) {
        return (gsrVar instanceof gsn) || (gsrVar instanceof gsm) || (gsrVar instanceof gso);
    }

    public static boolean dc(gsr gsrVar) {
        return (gsrVar instanceof gsn) || (gsrVar instanceof gsm);
    }

    public static void dd(final gsr gsrVar, final gms gmsVar, cnv cnvVar, mfd mfdVar, pkd pkdVar, pjs pjsVar, pjs pjsVar2, final hin hinVar, boolean z, pkd pkdVar2, pkd pkdVar3, final pjs pjsVar3, final pkd pkdVar4, final pjs pjsVar4, final pjs pjsVar5, final pjs pjsVar6, final pjs pjsVar7, final pkd pkdVar5, final pkd pkdVar6, final pjs pjsVar8, final boolean z2, cbl cblVar, int i, int i2, int i3) {
        int i4;
        mfd mfdVar2;
        pkd pkdVar7;
        int i5;
        pjs pjsVar9;
        int i6;
        pjs pjsVar10;
        int i7;
        boolean z3;
        pkd pkdVar8;
        pkd pkdVar9;
        int i8;
        int i9;
        cnv cnvVar2;
        cbl cblVar2;
        cnvVar.getClass();
        hinVar.getClass();
        int i10 = i & 6;
        cbl b2 = cblVar.b(1763966517);
        if (i10 == 0) {
            i4 = (true != ((i & 8) == 0 ? b2.A(gsrVar) : b2.C(gsrVar)) ? 2 : 4) | i;
        } else {
            i4 = i;
        }
        if ((i & 48) == 0) {
            i4 |= true != ((i & 64) == 0 ? b2.A(gmsVar) : b2.C(gmsVar)) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i4 |= true != b2.A(cnvVar) ? 128 : 256;
        }
        if ((i & 3072) == 0) {
            mfdVar2 = mfdVar;
            i4 |= true != b2.C(mfdVar2) ? 1024 : 2048;
        } else {
            mfdVar2 = mfdVar;
        }
        if ((i & 24576) == 0) {
            pkdVar7 = pkdVar;
            i4 |= true != b2.C(pkdVar7) ? 8192 : 16384;
        } else {
            pkdVar7 = pkdVar;
        }
        if ((i & 196608) == 0) {
            i5 = 196608;
            pjsVar9 = pjsVar;
            i4 |= true != b2.C(pjsVar9) ? 65536 : 131072;
        } else {
            i5 = 196608;
            pjsVar9 = pjsVar;
        }
        if ((i & 1572864) == 0) {
            i6 = 1572864;
            pjsVar10 = pjsVar2;
            i4 |= true != b2.C(pjsVar10) ? 524288 : 1048576;
        } else {
            i6 = 1572864;
            pjsVar10 = pjsVar2;
        }
        if ((i & 12582912) == 0) {
            i7 = 12582912;
            i4 |= true != ((i & 16777216) == 0 ? b2.A(hinVar) : b2.C(hinVar)) ? 4194304 : 8388608;
        } else {
            i7 = 12582912;
        }
        if ((100663296 & i) == 0) {
            z3 = z;
            i4 |= true != b2.B(z3) ? 33554432 : 67108864;
        } else {
            z3 = z;
        }
        if ((805306368 & i) == 0) {
            pkdVar8 = pkdVar2;
            i4 |= true != b2.C(pkdVar8) ? 268435456 : 536870912;
        } else {
            pkdVar8 = pkdVar2;
        }
        int i11 = i4;
        if ((i2 & 6) == 0) {
            pkdVar9 = pkdVar3;
            i8 = (true != b2.C(pkdVar9) ? 2 : 4) | i2;
        } else {
            pkdVar9 = pkdVar3;
            i8 = i2;
        }
        if ((i2 & 48) == 0) {
            i8 |= true != b2.C(pjsVar3) ? 16 : 32;
        }
        if ((i2 & 384) == 0) {
            i8 |= true != b2.C(pkdVar4) ? 128 : 256;
        }
        if ((i2 & 3072) == 0) {
            i8 |= true == b2.C(pjsVar4) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i8 |= true == b2.C(pjsVar5) ? 16384 : 8192;
        }
        if ((i2 & i5) == 0) {
            i8 |= true == b2.C(pjsVar6) ? 131072 : 65536;
        }
        if ((i2 & i6) == 0) {
            i8 |= true != b2.C(pjsVar7) ? 524288 : 1048576;
        }
        if ((i2 & i7) == 0) {
            i8 |= true != b2.C(pkdVar5) ? 4194304 : 8388608;
        }
        if ((100663296 & i2) == 0) {
            i8 |= true != b2.C(pkdVar6) ? 33554432 : 67108864;
        }
        if ((805306368 & i2) == 0) {
            i8 |= true != b2.C(pjsVar8) ? 268435456 : 536870912;
        }
        if ((i3 & 6) == 0) {
            i9 = i3 | (true != b2.B(z2) ? 2 : 4);
        } else {
            i9 = i3;
        }
        if (b2.G(((i11 & 306783379) == 306783378 && (i8 & 306783379) == 306783378 && (i9 & 3) == 2) ? false : true, i11 & 1)) {
            cck cckVar = (cck) b2;
            cckVar.X(-127, null, 0, null);
            if ((i & 1) != 0 && !b2.D()) {
                b2.r();
            }
            b2.k();
            Object[] objArr = new Object[0];
            Object P = cckVar.P();
            Object obj = cbk.a;
            if (P == obj) {
                P = new fmb(12);
                cckVar.Z(P);
            }
            final cfg cfgVar = (cfg) ely.B(objArr, (pjs) P, b2, 48);
            Object[] objArr2 = new Object[0];
            Object P2 = cckVar.P();
            if (P2 == obj) {
                P2 = new fmb(13);
                cckVar.Z(P2);
            }
            final cdi cdiVar = (cdi) ely.B(objArr2, (pjs) P2, b2, 48);
            final boolean a2 = him.a(b2);
            final pjs pjsVar11 = pjsVar10;
            final pkd pkdVar10 = pkdVar9;
            final pkd pkdVar11 = pkdVar7;
            final mfd mfdVar3 = mfdVar2;
            final pjs pjsVar12 = pjsVar9;
            final boolean z4 = z3;
            final pkd pkdVar12 = pkdVar8;
            pki pkiVar = new pki() { // from class: gsd
                @Override // defpackage.pki
                public final Object a(Object obj2, Object obj3, Object obj4) {
                    xc xcVar = (xc) obj2;
                    cbl cblVar3 = (cbl) obj3;
                    int intValue = ((Integer) obj4).intValue();
                    xcVar.getClass();
                    if ((intValue & 6) == 0) {
                        intValue |= true != cblVar3.A(xcVar) ? 2 : 4;
                    }
                    if (cblVar3.G((intValue & 19) != 18, intValue & 1)) {
                        final boolean z5 = z2;
                        final pjs pjsVar13 = pjsVar8;
                        final pkd pkdVar13 = pkdVar6;
                        final pkd pkdVar14 = pkdVar5;
                        final pjs pjsVar14 = pjsVar7;
                        final pjs pjsVar15 = pjsVar6;
                        final pjs pjsVar16 = pjsVar5;
                        final pjs pjsVar17 = pjsVar4;
                        final pkd pkdVar15 = pkdVar4;
                        final pjs pjsVar18 = pjsVar3;
                        final pkd pkdVar16 = pkdVar10;
                        final pkd pkdVar17 = pkdVar12;
                        final pjs pjsVar19 = pjsVar12;
                        xc xcVar2 = xcVar;
                        final gms gmsVar2 = gmsVar;
                        final pjs pjsVar20 = pjsVar11;
                        final cdi cdiVar2 = cdiVar;
                        final pkd pkdVar18 = pkdVar11;
                        final boolean z6 = z4;
                        final hin hinVar2 = hinVar;
                        final mfd mfdVar4 = mfdVar3;
                        final gsr gsrVar2 = gsrVar;
                        cfg cfgVar2 = cfgVar;
                        final boolean z7 = a2;
                        ceh[] cehVarArr = new ceh[2];
                        if (true == z7) {
                            xcVar2 = null;
                        }
                        cehVarArr[0] = hgo.a.b(xcVar2);
                        cehVarArr[1] = hgo.c.b(cfgVar2);
                        cef.r(cehVarArr, ely.J(421104503, new pkh() { // from class: gse
                            @Override // defpackage.pkh
                            public final Object a(Object obj5, Object obj6) {
                                cnv a3;
                                cbl cblVar4 = (cbl) obj5;
                                int intValue2 = ((Integer) obj6).intValue();
                                int i12 = intValue2 & 3;
                                if (cblVar4.G(i12 != 2, intValue2 & 1)) {
                                    final boolean z8 = z7;
                                    final aan d2 = aas.d(gsr.this, cblVar4, 48);
                                    final boolean z9 = !z8 && hob.dc((gsr) d2.f()) && hob.dc((gsr) d2.h());
                                    final boolean z10 = !z8 && hob.db((gsr) d2.f()) && hob.db((gsr) d2.h());
                                    a3 = aoj.m(cnv.e).a(new abv(pz.e(cblVar4).E, null, crw.a, 2));
                                    boolean B = cblVar4.B(z8);
                                    Object f = cblVar4.f();
                                    if (B || f == cbk.a) {
                                        f = new pkd() { // from class: gsf
                                            @Override // defpackage.pkd
                                            public final Object a(Object obj7) {
                                                uk ukVar = (uk) obj7;
                                                ukVar.getClass();
                                                int i13 = 12;
                                                xi xiVar = null;
                                                if ((ukVar.b() instanceof gsn) && (ukVar.c() instanceof gsm)) {
                                                    yv yvVar = yx.a;
                                                    return new vd(vo.a(new aau(500, 150, yvVar), 0.0f, 2), vo.c(ely.aM(150, 0, yvVar, 2), 2), xiVar, i13);
                                                }
                                                if (!z8) {
                                                    if ((ukVar.b() instanceof gsm) && (ukVar.c() instanceof gso)) {
                                                        return new vd(vo.a(ely.aM(0, 0, null, 6), 0.0f, 2), vo.c(ely.aM(800, 0, new lbe(1), 2), 2), xiVar, i13);
                                                    }
                                                    if ((!(ukVar.b() instanceof gsm) || !(ukVar.c() instanceof gsn)) && (!(ukVar.b() instanceof gso) || !(ukVar.c() instanceof gsn))) {
                                                        return new vd(vo.a(null, 0.0f, 3), vo.c(null, 3), xiVar, i13);
                                                    }
                                                }
                                                yv yvVar2 = yx.a;
                                                return new vd(vo.a(new aau(300, 150, yvVar2), 0.0f, 2), vo.c(ely.aM(150, 0, yvVar2, 2), 2), xiVar, i13);
                                            }
                                        };
                                        cblVar4.v(f);
                                    }
                                    pkd pkdVar19 = (pkd) f;
                                    cni cniVar = cng.e;
                                    Object f2 = cblVar4.f();
                                    if (f2 == cbk.a) {
                                        f2 = new exx(13);
                                        cblVar4.v(f2);
                                    }
                                    final boolean z11 = z5;
                                    final pjs pjsVar21 = pjsVar13;
                                    final pkd pkdVar20 = pkdVar13;
                                    final pkd pkdVar21 = pkdVar14;
                                    final pjs pjsVar22 = pjsVar14;
                                    final pjs pjsVar23 = pjsVar15;
                                    final pjs pjsVar24 = pjsVar16;
                                    final pjs pjsVar25 = pjsVar17;
                                    final pkd pkdVar22 = pkdVar15;
                                    final pjs pjsVar26 = pjsVar18;
                                    final pkd pkdVar23 = pkdVar16;
                                    final pkd pkdVar24 = pkdVar17;
                                    final pjs pjsVar27 = pjsVar19;
                                    final gms gmsVar3 = gmsVar2;
                                    final pjs pjsVar28 = pjsVar20;
                                    final cdi cdiVar3 = cdiVar2;
                                    final pkd pkdVar25 = pkdVar18;
                                    final boolean z12 = z6;
                                    final hin hinVar3 = hinVar2;
                                    final mfd mfdVar5 = mfdVar4;
                                    ely.aZ(d2, a3, pkdVar19, cniVar, (pkd) f2, ely.J(-290587827, new pkj() { // from class: gsg
                                        /* JADX WARN: Removed duplicated region for block: B:39:0x00d1  */
                                        /* JADX WARN: Removed duplicated region for block: B:44:0x00d4  */
                                        @Override // defpackage.pkj
                                        /*
                                            Code decompiled incorrectly, please refer to instructions dump.
                                        */
                                        public final Object a(Object obj7, Object obj8, Object obj9, Object obj10) {
                                            int i13;
                                            final boolean z13;
                                            uj ujVar = (uj) obj7;
                                            final gsr gsrVar3 = (gsr) obj8;
                                            cbl cblVar5 = (cbl) obj9;
                                            int intValue3 = ((Integer) obj10).intValue();
                                            ujVar.getClass();
                                            gsrVar3.getClass();
                                            if ((intValue3 & 6) == 0) {
                                                i13 = (true != ((intValue3 & 8) == 0 ? cblVar5.A(ujVar) : cblVar5.C(ujVar)) ? 2 : 4) | intValue3;
                                            } else {
                                                i13 = intValue3;
                                            }
                                            if ((intValue3 & 48) == 0) {
                                                i13 |= true != ((intValue3 & 64) == 0 ? cblVar5.A(gsrVar3) : cblVar5.C(gsrVar3)) ? 16 : 32;
                                            }
                                            if (cblVar5.G((i13 & 147) != 146, i13 & 1)) {
                                                boolean z14 = z8;
                                                if (!z14 && (gsrVar3 instanceof gsn)) {
                                                    gsr gsrVar4 = (gsr) d2.f();
                                                    gsn gsnVar = (gsn) gsrVar3;
                                                    if (!gsnVar.i() && !gsnVar.h() && ((gsrVar4 instanceof gsm) || (gsrVar4 instanceof gso))) {
                                                        z13 = true;
                                                        final boolean z15 = z11;
                                                        final pjs pjsVar29 = pjsVar21;
                                                        final pkd pkdVar26 = pkdVar20;
                                                        final pkd pkdVar27 = pkdVar21;
                                                        final pjs pjsVar30 = pjsVar22;
                                                        final pjs pjsVar31 = pjsVar23;
                                                        final pjs pjsVar32 = pjsVar24;
                                                        final pjs pjsVar33 = pjsVar25;
                                                        final pkd pkdVar28 = pkdVar22;
                                                        final pjs pjsVar34 = pjsVar26;
                                                        final pkd pkdVar29 = pkdVar23;
                                                        final pkd pkdVar30 = pkdVar24;
                                                        final pjs pjsVar35 = pjsVar27;
                                                        final gms gmsVar4 = gmsVar3;
                                                        final boolean z16 = z9;
                                                        final pjs pjsVar36 = pjsVar28;
                                                        final boolean z17 = z10;
                                                        final cdi cdiVar4 = cdiVar3;
                                                        final pkd pkdVar31 = pkdVar25;
                                                        final boolean z18 = z12;
                                                        final hin hinVar4 = hinVar3;
                                                        final mfd mfdVar6 = mfdVar5;
                                                        cef.q(hgo.b.b(true == z14 ? ujVar : null), ely.J(-1246334963, new pkh() { // from class: gsc
                                                            @Override // defpackage.pkh
                                                            public final Object a(Object obj11, Object obj12) {
                                                                cbl cblVar6 = (cbl) obj11;
                                                                int intValue4 = ((Integer) obj12).intValue();
                                                                if (cblVar6.G((intValue4 & 3) != 2, intValue4 & 1)) {
                                                                    boolean z19 = z17;
                                                                    cdi cdiVar5 = cdiVar4;
                                                                    hin hinVar5 = hinVar4;
                                                                    mfd mfdVar7 = mfdVar6;
                                                                    gsr gsrVar5 = gsr.this;
                                                                    int i14 = 18;
                                                                    if (gsrVar5 instanceof gsn) {
                                                                        cblVar6.t(427513918);
                                                                        gsn gsnVar2 = (gsn) gsrVar5;
                                                                        String str = gsnVar2.m;
                                                                        String str2 = str == null ? gsnVar2.f() ? "" : gsnVar2.a : str;
                                                                        Object[] objArr3 = {gsnVar2.a, Boolean.valueOf(gsnVar2.f()), str};
                                                                        cky ckyVar = dqd.a;
                                                                        boolean A = cblVar6.A(str2);
                                                                        Object f3 = cblVar6.f();
                                                                        if (A || f3 == cbk.a) {
                                                                            f3 = new gkf(str2, 17);
                                                                            cblVar6.v(f3);
                                                                        }
                                                                        cdi A2 = ely.A(objArr3, ckyVar, (pjs) f3, cblVar6, 0);
                                                                        boolean A3 = cblVar6.A(A2);
                                                                        Object f4 = cblVar6.f();
                                                                        if (A3 || f4 == cbk.a) {
                                                                            f4 = new epw(A2, (pio) null, 6);
                                                                            cblVar6.v(f4);
                                                                        }
                                                                        ccf.f(str, (pkh) f4, cblVar6);
                                                                        dqd da = hob.da(A2);
                                                                        cnv m = aoj.m(cnv.e);
                                                                        boolean A4 = cblVar6.A(A2);
                                                                        Object f5 = cblVar6.f();
                                                                        if (A4 || f5 == cbk.a) {
                                                                            f5 = new feb(A2, i14);
                                                                            cblVar6.v(f5);
                                                                        }
                                                                        pkd pkdVar32 = (pkd) f5;
                                                                        boolean booleanValue = ((Boolean) cdiVar5.a()).booleanValue();
                                                                        boolean A5 = cblVar6.A(cdiVar5);
                                                                        Object f6 = cblVar6.f();
                                                                        if (A5 || f6 == cbk.a) {
                                                                            f6 = new feb(cdiVar5, 19);
                                                                            cblVar6.v(f6);
                                                                        }
                                                                        hob.cJ(gsnVar2, da, m, mfdVar7, hinVar5, z18, pkdVar32, pkdVar31, booleanValue, z19, z13, (pkd) f6, cblVar6, 384, 0);
                                                                        cblVar6.n();
                                                                    } else if (gsrVar5 instanceof gsm) {
                                                                        cblVar6.t(429174402);
                                                                        gsm gsmVar = (gsm) gsrVar5;
                                                                        cnv m2 = aoj.m(cnv.e);
                                                                        boolean booleanValue2 = ((Boolean) cdiVar5.a()).booleanValue();
                                                                        boolean A6 = cblVar6.A(cdiVar5);
                                                                        Object f7 = cblVar6.f();
                                                                        if (A6 || f7 == cbk.a) {
                                                                            f7 = new gkf(cdiVar5, i14);
                                                                            cblVar6.v(f7);
                                                                        }
                                                                        hob.cU(gsmVar, mfdVar7, hinVar5, pjsVar36, m2, 0.0f, booleanValue2, z16, z19, (pjs) f7, cblVar6, 24576);
                                                                        cblVar6.n();
                                                                    } else if (gsrVar5 instanceof gso) {
                                                                        boolean z20 = z15;
                                                                        pjs pjsVar37 = pjsVar29;
                                                                        pkd pkdVar33 = pkdVar26;
                                                                        pkd pkdVar34 = pkdVar27;
                                                                        pjs pjsVar38 = pjsVar30;
                                                                        pjs pjsVar39 = pjsVar31;
                                                                        pjs pjsVar40 = pjsVar32;
                                                                        pjs pjsVar41 = pjsVar33;
                                                                        pkd pkdVar35 = pkdVar28;
                                                                        pjs pjsVar42 = pjsVar34;
                                                                        pkd pkdVar36 = pkdVar29;
                                                                        pkd pkdVar37 = pkdVar30;
                                                                        pjs pjsVar43 = pjsVar35;
                                                                        gms gmsVar5 = gmsVar4;
                                                                        cblVar6.t(429844994);
                                                                        hob.cy((gso) gsrVar5, gmsVar5, mfdVar7, hinVar5, pjsVar43, pkdVar37, pkdVar36, pjsVar42, aoj.m(cnv.e), pkdVar35, pjsVar41, pjsVar40, pjsVar39, pjsVar38, pkdVar34, pkdVar33, pjsVar37, z20, z19, cblVar6, 100663360, 0);
                                                                        cblVar6.n();
                                                                    } else {
                                                                        if (!(gsrVar5 instanceof gsl) && !(gsrVar5 instanceof gsj)) {
                                                                            cblVar6.t(567980185);
                                                                            cblVar6.n();
                                                                            throw new pgf();
                                                                        }
                                                                        cblVar6.t(430973859);
                                                                        cblVar6.n();
                                                                    }
                                                                } else {
                                                                    cblVar6.r();
                                                                }
                                                                return pgt.a;
                                                            }
                                                        }, cblVar5), cblVar5, 48);
                                                    }
                                                }
                                                z13 = false;
                                                final boolean z152 = z11;
                                                final pjs pjsVar292 = pjsVar21;
                                                final pkd pkdVar262 = pkdVar20;
                                                final pkd pkdVar272 = pkdVar21;
                                                final pjs pjsVar302 = pjsVar22;
                                                final pjs pjsVar312 = pjsVar23;
                                                final pjs pjsVar322 = pjsVar24;
                                                final pjs pjsVar332 = pjsVar25;
                                                final pkd pkdVar282 = pkdVar22;
                                                final pjs pjsVar342 = pjsVar26;
                                                final pkd pkdVar292 = pkdVar23;
                                                final pkd pkdVar302 = pkdVar24;
                                                final pjs pjsVar352 = pjsVar27;
                                                final gms gmsVar42 = gmsVar3;
                                                final boolean z162 = z9;
                                                final pjs pjsVar362 = pjsVar28;
                                                final boolean z172 = z10;
                                                final cdi cdiVar42 = cdiVar3;
                                                final pkd pkdVar312 = pkdVar25;
                                                final boolean z182 = z12;
                                                final hin hinVar42 = hinVar3;
                                                final mfd mfdVar62 = mfdVar5;
                                                cef.q(hgo.b.b(true == z14 ? ujVar : null), ely.J(-1246334963, new pkh() { // from class: gsc
                                                    @Override // defpackage.pkh
                                                    public final Object a(Object obj11, Object obj12) {
                                                        cbl cblVar6 = (cbl) obj11;
                                                        int intValue4 = ((Integer) obj12).intValue();
                                                        if (cblVar6.G((intValue4 & 3) != 2, intValue4 & 1)) {
                                                            boolean z19 = z172;
                                                            cdi cdiVar5 = cdiVar42;
                                                            hin hinVar5 = hinVar42;
                                                            mfd mfdVar7 = mfdVar62;
                                                            gsr gsrVar5 = gsr.this;
                                                            int i14 = 18;
                                                            if (gsrVar5 instanceof gsn) {
                                                                cblVar6.t(427513918);
                                                                gsn gsnVar2 = (gsn) gsrVar5;
                                                                String str = gsnVar2.m;
                                                                String str2 = str == null ? gsnVar2.f() ? "" : gsnVar2.a : str;
                                                                Object[] objArr3 = {gsnVar2.a, Boolean.valueOf(gsnVar2.f()), str};
                                                                cky ckyVar = dqd.a;
                                                                boolean A = cblVar6.A(str2);
                                                                Object f3 = cblVar6.f();
                                                                if (A || f3 == cbk.a) {
                                                                    f3 = new gkf(str2, 17);
                                                                    cblVar6.v(f3);
                                                                }
                                                                cdi A2 = ely.A(objArr3, ckyVar, (pjs) f3, cblVar6, 0);
                                                                boolean A3 = cblVar6.A(A2);
                                                                Object f4 = cblVar6.f();
                                                                if (A3 || f4 == cbk.a) {
                                                                    f4 = new epw(A2, (pio) null, 6);
                                                                    cblVar6.v(f4);
                                                                }
                                                                ccf.f(str, (pkh) f4, cblVar6);
                                                                dqd da = hob.da(A2);
                                                                cnv m = aoj.m(cnv.e);
                                                                boolean A4 = cblVar6.A(A2);
                                                                Object f5 = cblVar6.f();
                                                                if (A4 || f5 == cbk.a) {
                                                                    f5 = new feb(A2, i14);
                                                                    cblVar6.v(f5);
                                                                }
                                                                pkd pkdVar32 = (pkd) f5;
                                                                boolean booleanValue = ((Boolean) cdiVar5.a()).booleanValue();
                                                                boolean A5 = cblVar6.A(cdiVar5);
                                                                Object f6 = cblVar6.f();
                                                                if (A5 || f6 == cbk.a) {
                                                                    f6 = new feb(cdiVar5, 19);
                                                                    cblVar6.v(f6);
                                                                }
                                                                hob.cJ(gsnVar2, da, m, mfdVar7, hinVar5, z182, pkdVar32, pkdVar312, booleanValue, z19, z13, (pkd) f6, cblVar6, 384, 0);
                                                                cblVar6.n();
                                                            } else if (gsrVar5 instanceof gsm) {
                                                                cblVar6.t(429174402);
                                                                gsm gsmVar = (gsm) gsrVar5;
                                                                cnv m2 = aoj.m(cnv.e);
                                                                boolean booleanValue2 = ((Boolean) cdiVar5.a()).booleanValue();
                                                                boolean A6 = cblVar6.A(cdiVar5);
                                                                Object f7 = cblVar6.f();
                                                                if (A6 || f7 == cbk.a) {
                                                                    f7 = new gkf(cdiVar5, i14);
                                                                    cblVar6.v(f7);
                                                                }
                                                                hob.cU(gsmVar, mfdVar7, hinVar5, pjsVar362, m2, 0.0f, booleanValue2, z162, z19, (pjs) f7, cblVar6, 24576);
                                                                cblVar6.n();
                                                            } else if (gsrVar5 instanceof gso) {
                                                                boolean z20 = z152;
                                                                pjs pjsVar37 = pjsVar292;
                                                                pkd pkdVar33 = pkdVar262;
                                                                pkd pkdVar34 = pkdVar272;
                                                                pjs pjsVar38 = pjsVar302;
                                                                pjs pjsVar39 = pjsVar312;
                                                                pjs pjsVar40 = pjsVar322;
                                                                pjs pjsVar41 = pjsVar332;
                                                                pkd pkdVar35 = pkdVar282;
                                                                pjs pjsVar42 = pjsVar342;
                                                                pkd pkdVar36 = pkdVar292;
                                                                pkd pkdVar37 = pkdVar302;
                                                                pjs pjsVar43 = pjsVar352;
                                                                gms gmsVar5 = gmsVar42;
                                                                cblVar6.t(429844994);
                                                                hob.cy((gso) gsrVar5, gmsVar5, mfdVar7, hinVar5, pjsVar43, pkdVar37, pkdVar36, pjsVar42, aoj.m(cnv.e), pkdVar35, pjsVar41, pjsVar40, pjsVar39, pjsVar38, pkdVar34, pkdVar33, pjsVar37, z20, z19, cblVar6, 100663360, 0);
                                                                cblVar6.n();
                                                            } else {
                                                                if (!(gsrVar5 instanceof gsl) && !(gsrVar5 instanceof gsj)) {
                                                                    cblVar6.t(567980185);
                                                                    cblVar6.n();
                                                                    throw new pgf();
                                                                }
                                                                cblVar6.t(430973859);
                                                                cblVar6.n();
                                                            }
                                                        } else {
                                                            cblVar6.r();
                                                        }
                                                        return pgt.a;
                                                    }
                                                }, cblVar5), cblVar5, 48);
                                            } else {
                                                cblVar5.r();
                                            }
                                            return pgt.a;
                                        }
                                    }, cblVar4), cblVar4, 224256);
                                } else {
                                    cblVar4.r();
                                }
                                return pgt.a;
                            }
                        }, cblVar3), cblVar3, 48);
                    } else {
                        cblVar3.r();
                    }
                    return pgt.a;
                }
            };
            cblVar2 = b2;
            cnvVar2 = cnvVar;
            xd.b(cnvVar2, ely.J(1109215287, pkiVar, cblVar2), cblVar2, ((i11 >> 6) & 14) | 48);
        } else {
            cnvVar2 = cnvVar;
            cblVar2 = b2;
            cblVar2.r();
        }
        cei H = cblVar2.H();
        if (H != null) {
            H.c = new gsh(gsrVar, gmsVar, cnvVar2, mfdVar, pkdVar, pjsVar, pjsVar2, hinVar, z, pkdVar2, pkdVar3, pjsVar3, pkdVar4, pjsVar4, pjsVar5, pjsVar6, pjsVar7, pkdVar5, pkdVar6, pjsVar8, z2, i, i2, i3, 0);
        }
    }

    public static void de(pjs pjsVar, pjs pjsVar2, cbl cblVar, int i) {
        int i2;
        cbl cblVar2;
        pjsVar.getClass();
        pjsVar2.getClass();
        int i3 = i & 6;
        cbl b2 = cblVar.b(57796479);
        if (i3 == 0) {
            i2 = i | (true != b2.C(pjsVar) ? 2 : 4);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != b2.C(pjsVar2) ? 16 : 32;
        }
        if (b2.G((i2 & 19) != 18, i2 & 1)) {
            cblVar2 = b2;
            pq.e(pjsVar2, ely.J(125403591, new deo(pjsVar, 8), b2), null, ely.J(1883030729, new deo(pjsVar2, 9), b2), grs.c, grs.d, null, 0L, 0L, 0L, 0L, new dtp(true, true, 1, true, true), cblVar2, ((i2 >> 3) & 14) | 1772592, 3072);
        } else {
            cblVar2 = b2;
            cblVar2.r();
        }
        cei H = cblVar2.H();
        if (H != null) {
            H.c = new bns(pjsVar, pjsVar2, i, 14);
        }
    }

    public static gnt df(nlr nlrVar) {
        nzb k = gnt.a.k();
        k.getClass();
        fnm.R(k);
        nzs nzsVar = nlrVar.b;
        nzsVar.getClass();
        ArrayList<nlq> arrayList = new ArrayList();
        for (Object obj : nzsVar) {
            if ((((nlq) obj).b & 1) != 0) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(pbt.l(arrayList, 10));
        for (nlq nlqVar : arrayList) {
            nlqVar.getClass();
            nzb k2 = gns.a.k();
            k2.getClass();
            if ((nlqVar.b & 2) != 0) {
                String str = nlqVar.f;
                str.getClass();
                k2.s();
                gns gnsVar = (gns) k2.b;
                gnsVar.b |= 32;
                gnsVar.h = str;
            }
            if ((nlqVar.b & 1) != 0) {
                nlk nlkVar = nlqVar.e;
                if (nlkVar == null) {
                    nlkVar = nlk.a;
                }
                nlkVar.getClass();
                if ((nlkVar.b & 1) != 0) {
                    String str2 = nlkVar.c;
                    str2.getClass();
                    k2.s();
                    gns gnsVar2 = (gns) k2.b;
                    gnsVar2.b |= 1;
                    gnsVar2.c = str2;
                }
                if ((nlkVar.b & 2) != 0) {
                    String str3 = nlkVar.d;
                    str3.getClass();
                    k2.s();
                    gns gnsVar3 = (gns) k2.b;
                    gnsVar3.b |= 2;
                    gnsVar3.d = str3;
                }
                if ((nlkVar.b & 4) != 0) {
                    String str4 = nlkVar.e;
                    str4.getClass();
                    k2.s();
                    gns gnsVar4 = (gns) k2.b;
                    gnsVar4.b |= 4;
                    gnsVar4.e = str4;
                }
            }
            int i = nlqVar.c;
            if (i == 11) {
                String str5 = (i == 11 ? (nle) nlqVar.d : nle.a).b;
                str5.getClass();
                k2.s();
                gns gnsVar5 = (gns) k2.b;
                gnsVar5.b |= 8;
                gnsVar5.f = str5;
                boolean z = (nlqVar.c == 11 ? (nle) nlqVar.d : nle.a).c;
                k2.s();
                gns gnsVar6 = (gns) k2.b;
                gnsVar6.b |= 16;
                gnsVar6.g = z;
            }
            nzh p = k2.p();
            p.getClass();
            arrayList2.add((gns) p);
        }
        fnm.Q(arrayList2, k);
        return fnm.P(k);
    }

    public static /* synthetic */ Object dg(grq grqVar, int i, ldi ldiVar, String str, nyi nyiVar, String str2, Map map, gnt gntVar, obc obcVar, long j, List list, off offVar, pio pioVar, int i2) {
        if ((i2 & 32) != 0) {
            map = phk.a;
        }
        if ((i2 & 64) != 0) {
            gntVar = gnt.a;
            gntVar.getClass();
        }
        if ((i2 & 256) != 0) {
            j = 0;
        }
        if ((i2 & 512) != 0) {
            list = phj.a;
        }
        if ((i2 & 1024) != 0) {
            offVar = null;
        }
        nyi nyiVar2 = nyi.d;
        nyiVar2.getClass();
        return grqVar.w(i, ldiVar, str, nyiVar, str2, map, gntVar, obcVar, j, list, offVar, nyiVar2, pioVar);
    }

    public static /* synthetic */ gpb dh(nzb nzbVar) {
        nzh p = nzbVar.p();
        p.getClass();
        return (gpb) p;
    }

    public static void dj(gnt gntVar, pkd pkdVar, pkd pkdVar2, cnv cnvVar, cbl cblVar, int i) {
        int i2;
        Object obj;
        cbl cblVar2;
        int i3 = i & 6;
        cbl b2 = cblVar.b(-1757401267);
        if (i3 == 0) {
            i2 = (true != b2.A(gntVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != b2.C(pkdVar) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            obj = pkdVar2;
            i2 |= true != b2.C(obj) ? 128 : 256;
        } else {
            obj = pkdVar2;
        }
        if ((i & 3072) == 0) {
            i2 |= true != b2.A(cnvVar) ? 1024 : 2048;
        }
        if (b2.G((i2 & 1171) != 1170, i2 & 1)) {
            cnv n = aoj.n(cnvVar);
            anz anzVar = new anz(24.0f, 24.0f, 24.0f, 24.0f);
            boolean z = (i2 & 14) == 4;
            boolean z2 = (i2 & 896) == 256;
            boolean z3 = (i2 & 112) == 32;
            ald f = alj.f(8.0f);
            cck cckVar = (cck) b2;
            Object P = cckVar.P();
            if ((z | z2 | z3) || P == cbk.a) {
                P = new bor(gntVar, obj, pkdVar, 13, (char[]) null);
                cckVar.Z(P);
            }
            cblVar2 = b2;
            ape.g(n, null, anzVar, f, null, null, false, null, null, (pkd) P, cblVar2, 24960, 0, 1002);
        } else {
            cblVar2 = b2;
            cblVar2.r();
        }
        cei H = cblVar2.H();
        if (H != null) {
            H.c = new dsq(gntVar, pkdVar, pkdVar2, cnvVar, i, 4);
        }
    }

    public static void dk(String str, cnv cnvVar, cbl cblVar, int i) {
        String str2;
        int i2;
        cbl cblVar2;
        str.getClass();
        int i3 = i & 6;
        cbl b2 = cblVar.b(-240700589);
        if (i3 == 0) {
            str2 = str;
            i2 = i | (true != b2.A(str2) ? 2 : 4);
        } else {
            str2 = str;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != b2.A(cnvVar) ? 16 : 32;
        }
        if (b2.G((i2 & 19) != 18, i2 & 1)) {
            dmf dmfVar = pz.h(b2).f;
            long j = gld.a;
            cblVar2 = b2;
            String str3 = str2;
            bnt.c(str3, akt.q(cnvVar, gld.b, 0.0f), pz.e(b2).q, null, 0L, dok.g, 0L, null, 0L, 2, false, 1, 0, null, dmf.x(dmfVar, 0L, 0L, null, null, null, 0L, null, 0, 0, gld.a, null, null, 0, 0, 16646143), cblVar2, (i2 & 14) | 1572864, 24960, 110520);
        } else {
            cblVar2 = b2;
            cblVar2.r();
        }
        cei H = cblVar2.H();
        if (H != null) {
            H.c = new bns(str, cnvVar, i, 8, null);
        }
    }

    public static String dl(String str, String str2) {
        return "gmail:" + str + ':' + str2;
    }

    public static void dm(hoe hoeVar, cbl cblVar, int i) {
        int i2;
        cbl cblVar2;
        String d2;
        int i3 = i & 6;
        cbl b2 = cblVar.b(634617277);
        if (i3 == 0) {
            i2 = (true != b2.y(hoeVar.a()) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if (b2.G((i2 & 3) != 2, i2 & 1)) {
            int ordinal = hoeVar.ordinal();
            int i4 = 3;
            if (ordinal == 3) {
                b2.t(-18144271);
                d2 = dgg.d(R.string.assistant_prompt_error_dialog_body_onboarding_not_completed, b2);
                ((cck) b2).U(false);
            } else if (ordinal == 6) {
                b2.t(-18148536);
                d2 = dgg.d(R.string.assistant_prompt_error_dialog_body_no_capabilities, b2);
                ((cck) b2).U(false);
            } else if (ordinal != 12) {
                b2.t(-18137320);
                d2 = dgg.d(R.string.assistant_prompt_error_dialog_body, b2);
                ((cck) b2).U(false);
            } else {
                b2.t(-18139688);
                d2 = dgg.d(R.string.assistant_prompt_error_dialog_body, b2);
                ((cck) b2).U(false);
            }
            dmf dmfVar = pz.h(b2).k;
            cblVar2 = b2;
            bnt.c(d2, aoj.n(cnv.e), pz.e(b2).s, null, 0L, null, 0L, new drc(i4), 0L, 0, false, 0, 0, null, dmfVar, cblVar2, 48, 0, 130040);
        } else {
            cblVar2 = b2;
            cblVar2.r();
        }
        cei H = cblVar2.H();
        if (H != null) {
            H.c = new bky(hoeVar, i, 7);
        }
    }

    public static void dn(pjs pjsVar, cbl cblVar, int i) {
        int i2;
        cbl cblVar2;
        int i3 = i & 6;
        cbl b2 = cblVar.b(755958311);
        if (i3 == 0) {
            i2 = (true != b2.C(pjsVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if (b2.G((i2 & 3) != 2, i2 & 1)) {
            cnv n = aoj.n(cnv.e);
            czh a2 = aoe.a(alj.b, cng.m, b2, 6);
            cck cckVar = (cck) b2;
            int f = a.f(cckVar.z);
            cjx ad = cckVar.ad();
            cnv l = pr.l(b2, n);
            pjs pjsVar2 = dbp.a;
            b2.u();
            if (cckVar.y) {
                b2.i(pjsVar2);
            } else {
                b2.w();
            }
            cft.b(b2, a2, dbp.e);
            cft.b(b2, ad, dbp.d);
            cft.b(b2, Integer.valueOf(f), dbp.f);
            cft.a(b2, dbp.g);
            cft.b(b2, l, dbp.c);
            anv anvVar = bgy.a;
            pr.c(pjsVar, null, false, null, bgy.d(pz.e(b2).a, pz.e(b2).b, 0L, 0L, b2, 12), null, null, null, gkg.c, b2, (i2 & 14) | 805306368, 494);
            cblVar2 = b2;
            cckVar.U(true);
        } else {
            cblVar2 = b2;
            cblVar2.r();
        }
        cei H = cblVar2.H();
        if (H != null) {
            H.c = new bky(pjsVar, i, 8);
        }
    }

    /* renamed from: do, reason: not valid java name */
    public static void m2do(cbl cblVar, int i) {
        cbl b2 = cblVar.b(-565175992);
        int i2 = 1;
        if (b2.G(i != 0, i & 1)) {
            bip.a(dgg.f(R.drawable.ic_spark, b2, 0), null, null, pz.e(b2).q, b2, 56, 4);
        } else {
            b2.r();
        }
        cei H = b2.H();
        if (H != null) {
            H.c = new gkl(i, i2);
        }
    }

    public static void dp(cbl cblVar, int i) {
        cbl cblVar2;
        cbl b2 = cblVar.b(-26157899);
        if (b2.G(i != 0, i & 1)) {
            cblVar2 = b2;
            bnt.c(dgg.d(R.string.assistant_prompt_error_dialog_title, b2), aoj.n(cnv.e), pz.e(b2).q, null, 0L, null, 0L, new drc(3), 0L, 0, false, 2, 0, null, pz.h(b2).f, cblVar2, 48, 24576, 113656);
        } else {
            cblVar2 = b2;
            cblVar2.r();
        }
        cei H = cblVar2.H();
        if (H != null) {
            H.c = new gkl(i, 0);
        }
    }

    public static void dq(pjs pjsVar, cnv cnvVar, hoe hoeVar, cbl cblVar, int i) {
        int i2;
        pjs pjsVar2;
        cnv cnvVar2;
        pjsVar.getClass();
        int i3 = i & 6;
        cbl b2 = cblVar.b(1739182434);
        int i4 = 4;
        if (i3 == 0) {
            i2 = (true != b2.C(pjsVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        int i5 = i2 | 48;
        if ((i & 384) == 0) {
            i5 |= true != b2.y(hoeVar.a()) ? 128 : 256;
        }
        if (b2.G((i5 & 131) != 130, i5 & 1)) {
            cnvVar2 = cnv.e;
            pjsVar2 = pjsVar;
            hex.c(pjsVar2, cnvVar2, true, gkg.a, gkg.b, ely.J(1337602693, new deo(hoeVar, 3), b2), ely.J(-1807532316, new deo(pjsVar, i4), b2), b2, (i5 & 14) | 14377344 | (i5 & 112), 8);
        } else {
            pjsVar2 = pjsVar;
            b2.r();
            cnvVar2 = cnvVar;
        }
        cei H = b2.H();
        if (H != null) {
            H.c = new blz(pjsVar2, cnvVar2, hoeVar, i, 10);
        }
    }

    public static void dr(boolean z, String str) {
        if (!z) {
            throw new IllegalArgumentException(str);
        }
    }

    public static void ds(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Must not be null or empty");
        }
    }

    public static void dt(java.util.Collection collection) {
        if (collection.isEmpty()) {
            throw new IllegalArgumentException("Must not be empty.");
        }
    }

    public static void du(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static int dw(int i, ByteBuffer byteBuffer) {
        if (ew(i, 4, byteBuffer)) {
            return byteBuffer.getInt(i);
        }
        return -1;
    }

    public static short dx(int i, ByteBuffer byteBuffer) {
        if (ew(i, 2, byteBuffer)) {
            return byteBuffer.getShort(i);
        }
        return (short) -1;
    }

    public static /* synthetic */ String dy(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? "FINISHED" : "ENCODE" : "SOURCE" : "DATA_CACHE" : "RESOURCE_CACHE" : "INITIALIZE";
    }

    public static AssetFileDescriptor dz(Uri uri, ContentResolver contentResolver) {
        return MediaStore.openAssetFileDescriptor(contentResolver, uri, "r", null);
    }

    public static cts e() {
        cts ctsVar = a;
        if (ctsVar != null) {
            return ctsVar;
        }
        float f = 24.0f;
        ctr ctrVar = new ctr("AirplaneTicket.fill1", f, f, f, f, 0L, 0, true, 96);
        csc cscVar = new csc(-72057594037927936L);
        ArrayList arrayList = new ArrayList(32);
        cgg.r(8.85f, 15.65f, arrayList);
        cgg.q(8.9f, -2.35f, arrayList);
        cgg.u(0.38f, -0.1f, 0.56f, -0.46f, arrayList);
        cgg.t(18.5f, 12.48f, 18.4f, 12.1f, arrayList);
        cgg.x(17.96f, 11.54f, arrayList);
        cgg.x(17.25f, 11.45f, arrayList);
        cgg.p(14.8f, 12.1f, arrayList);
        cgg.q(-4.0f, -3.75f, arrayList);
        cgg.p(9.4f, 8.7f, arrayList);
        cgg.q(2.4f, 4.2f, arrayList);
        cgg.p(9.4f, 13.5f, arrayList);
        cgg.p(8.15f, 12.55f, arrayList);
        cgg.p(7.2f, 12.8f, arrayList);
        cgg.q(1.65f, 2.85f, arrayList);
        cgg.k(arrayList);
        cgg.r(20.0f, 20.0f, arrayList);
        cgg.n(4.0f, arrayList);
        cgg.t(3.18f, 20.0f, 2.59f, 19.41f, arrayList);
        cgg.x(2.0f, 18.0f, arrayList);
        cgg.z(14.0f, arrayList);
        cgg.u(0.83f, 0.0f, 1.41f, -0.59f, arrayList);
        cgg.x(4.0f, 12.0f, arrayList);
        cgg.x(3.41f, 10.59f, arrayList);
        cgg.x(2.0f, 10.0f, arrayList);
        cgg.z(6.0f, arrayList);
        cgg.t(2.0f, 5.18f, 2.59f, 4.59f, arrayList);
        cgg.x(4.0f, 4.0f, arrayList);
        cgg.n(20.0f, arrayList);
        cgg.u(0.83f, 0.0f, 1.41f, 0.59f, arrayList);
        cgg.t(22.0f, 5.18f, 22.0f, 6.0f, arrayList);
        cgg.z(18.0f, arrayList);
        cgg.u(0.0f, 0.82f, -0.59f, 1.41f, arrayList);
        cgg.x(20.0f, 20.0f, arrayList);
        cgg.k(arrayList);
        ctrVar.c(arrayList, 0, "", cscVar, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 0.0f, 1.0f, 0.0f);
        cts a2 = ctrVar.a();
        a = a2;
        a2.getClass();
        return a2;
    }

    public static Bitmap ea(Drawable drawable, Bitmap.Config config, fjo fjoVar, int i, boolean z) {
        if (drawable instanceof BitmapDrawable) {
            Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
            bitmap.getClass();
            if (bitmap.getConfig() == eh(config)) {
                if (z) {
                    return bitmap;
                }
                if (fnm.al(bitmap.getWidth(), bitmap.getHeight(), ej(fjoVar) ? bitmap.getWidth() : fjw.g(fjoVar.b, i), ej(fjoVar) ? bitmap.getHeight() : fjw.g(fjoVar.c, i), i) == 1.0d) {
                    return bitmap;
                }
            }
        }
        Drawable mutate = drawable.mutate();
        mutate.getClass();
        Bitmap.Config config2 = fjw.a;
        int v = ipa.v(mutate);
        if (v <= 0) {
            v = 512;
        }
        int u = ipa.u(mutate);
        int i2 = u > 0 ? u : 512;
        double al = fnm.al(v, i2, ej(fjoVar) ? v : fjw.g(fjoVar.b, i), ej(fjoVar) ? i2 : fjw.g(fjoVar.c, i), i);
        int h = plu.h(v * al);
        int h2 = plu.h(al * i2);
        Bitmap createBitmap = Bitmap.createBitmap(h, h2, eh(config));
        createBitmap.getClass();
        Rect bounds = mutate.getBounds();
        bounds.getClass();
        int i3 = bounds.left;
        int i4 = bounds.top;
        int i5 = bounds.right;
        int i6 = bounds.bottom;
        mutate.setBounds(0, 0, h, h2);
        mutate.draw(new Canvas(createBitmap));
        mutate.setBounds(i3, i4, i5, i6);
        return createBitmap;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object eb(eil eilVar, pio pioVar) {
        fjt fjtVar;
        int i;
        Object obj;
        pln plnVar;
        Throwable th;
        eip eipVar;
        eip eipVar2;
        if (pioVar instanceof fjt) {
            fjtVar = (fjt) pioVar;
            int i2 = fjtVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                fjtVar.c = i2 - Integer.MIN_VALUE;
                Object obj2 = fjtVar.b;
                piv pivVar = piv.a;
                i = fjtVar.c;
                if (i != 0) {
                    pbt.bl(obj2);
                    if (!eilVar.a().a(eik.d)) {
                        pln plnVar2 = new pln();
                        try {
                            fjtVar.a = eilVar;
                            fjtVar.d = plnVar2;
                            fjtVar.c = 1;
                            poi poiVar = new poi(pfy.F(fjtVar), 1);
                            poiVar.y();
                            plnVar2.a = new fpo(poiVar, 1);
                            Object obj3 = plnVar2.a;
                            obj3.getClass();
                            eilVar.b((eip) obj3);
                            if (poiVar.j() == pivVar) {
                                return pivVar;
                            }
                            obj = eilVar;
                            plnVar = plnVar2;
                        } catch (Throwable th2) {
                            obj = eilVar;
                            plnVar = plnVar2;
                            th = th2;
                            eipVar = (eip) plnVar.a;
                            if (eipVar != null) {
                                ((eil) obj).c(eipVar);
                            }
                            throw th;
                        }
                    }
                    return pgt.a;
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                plnVar = fjtVar.d;
                obj = fjtVar.a;
                try {
                    pbt.bl(obj2);
                } catch (Throwable th3) {
                    th = th3;
                    eipVar = (eip) plnVar.a;
                    if (eipVar != null) {
                    }
                    throw th;
                }
                eipVar2 = (eip) plnVar.a;
                if (eipVar2 != null) {
                    ((eil) obj).c(eipVar2);
                }
                return pgt.a;
            }
        }
        fjtVar = new fjt(pioVar);
        Object obj22 = fjtVar.b;
        piv pivVar2 = piv.a;
        i = fjtVar.c;
        if (i != 0) {
        }
        eipVar2 = (eip) plnVar.a;
        if (eipVar2 != null) {
        }
        return pgt.a;
    }

    public static void ec(qir qirVar, qje qjeVar) {
        qjeVar.getClass();
        if (qirVar.i(qjeVar)) {
            return;
        }
        qjn a2 = qirVar.a(qjeVar);
        Bitmap.Config config = fjw.a;
        a.j(a2);
    }

    public static void ed(qir qirVar, qje qjeVar) {
        qjeVar.getClass();
        try {
            IOException iOException = null;
            for (qje qjeVar2 : qirVar.b(qjeVar)) {
                try {
                    if (qirVar.d(qjeVar2).b) {
                        ed(qirVar, qjeVar2);
                    }
                    qirVar.h(qjeVar2);
                } catch (IOException e2) {
                    if (iOException == null) {
                        iOException = e2;
                    }
                }
            }
            if (iOException != null) {
                throw iOException;
            }
        } catch (FileNotFoundException unused) {
        }
    }

    public static Map ee(Map map) {
        int size = map.size();
        if (size == 0) {
            return phk.a;
        }
        if (size != 1) {
            Map unmodifiableMap = DesugarCollections.unmodifiableMap(new LinkedHashMap(map));
            unmodifiableMap.getClass();
            return unmodifiableMap;
        }
        Map.Entry entry = (Map.Entry) pbt.w(map.entrySet());
        Map singletonMap = Collections.singletonMap(entry.getKey(), entry.getValue());
        singletonMap.getClass();
        return singletonMap;
    }

    public static int ef(Bitmap bitmap) {
        if (!bitmap.isRecycled()) {
            try {
                return bitmap.getAllocationByteCount();
            } catch (Exception unused) {
                return ipa.y(bitmap.getConfig()) * bitmap.getWidth() * bitmap.getHeight();
            }
        }
        throw new IllegalStateException("Cannot obtain size for recycled bitmap: " + bitmap + " [" + bitmap.getWidth() + " x " + bitmap.getHeight() + "] + " + bitmap.getConfig());
    }

    public static Bitmap.Config eg(Bitmap bitmap) {
        Bitmap.Config config = bitmap.getConfig();
        return config == null ? Bitmap.Config.ARGB_8888 : config;
    }

    public static Bitmap.Config eh(Bitmap.Config config) {
        return ei(config) ? Bitmap.Config.ARGB_8888 : config;
    }

    public static boolean ei(Bitmap.Config config) {
        return config == Bitmap.Config.HARDWARE;
    }

    public static boolean ej(fjo fjoVar) {
        return plb.d(fjoVar, fjo.a);
    }

    public static Object ek(fop fopVar, hrw hrwVar) {
        hrwVar.getClass();
        Object a2 = fopVar.q.a(hrwVar);
        if (a2 != null) {
            return a2;
        }
        Object a3 = fopVar.s.m.a(hrwVar);
        return a3 == null ? hrwVar.a : a3;
    }

    public static Object el(fow fowVar, hrw hrwVar) {
        hrwVar.getClass();
        Object a2 = fowVar.f.a(hrwVar);
        return a2 == null ? hrwVar.a : a2;
    }

    public static Object em(fkj fkjVar, hrw hrwVar) {
        hrwVar.getClass();
        Object a2 = fkjVar.a(hrwVar);
        return a2 == null ? hrwVar.a : a2;
    }

    public static flm en(qim qimVar, qir qirVar, hob hobVar) {
        qimVar.getClass();
        return new flo(qimVar, qirVar, hobVar);
    }

    private static kzt eo(int i, lbg lbgVar, hgj hgjVar, boolean z, boolean z2) {
        return z ? new hgf(i, lbgVar, z2, hgjVar) : new hgg(i, lbgVar, hgjVar);
    }

    private static long ep(boolean z, cbl cblVar, int i) {
        if (i != 0) {
            z = zj.v(cblVar);
        }
        return dgf.e(true != z ? android.R.color.system_accent1_300 : android.R.color.system_accent1_400, cblVar);
    }

    private static int eq(int i, int i2) {
        return pkv.s(i - 2, 0, pkv.q(i2 - 5, 0));
    }

    private static kyn er(cdi cdiVar) {
        return (kyn) cdiVar.a();
    }

    private static kyn es(cdi cdiVar) {
        return (kyn) cdiVar.a();
    }

    private static lbg et(bhy bhyVar, boolean z, int i, int i2, cbl cblVar) {
        boolean A = cblVar.A(bhyVar) | cblVar.B(z) | cblVar.y(i);
        cck cckVar = (cck) cblVar;
        Object P = cckVar.P();
        if (A || P == cbk.a) {
            int[] Q = otr.Q(i, qc.f(bhyVar.a), qc.f(bhyVar.f), qc.f(bhyVar.j), qc.f(bhyVar.p), i2);
            int i3 = Q[0];
            int i4 = Q[1];
            P = new lbg(i3, i4, i4);
            cckVar.Z(P);
        }
        return (lbg) P;
    }

    private static cnv eu(cnv cnvVar, uw uwVar) {
        cnv b2;
        return (uwVar == null || (b2 = uwVar.b(cnvVar, vo.a(ely.aM(500, 300, null, 4), 0.0f, 2), vo.c(ely.aM(150, 0, null, 6), 2))) == null) ? cnvVar : b2;
    }

    private static List ev(cdi cdiVar) {
        return (List) cdiVar.a();
    }

    private static boolean ew(int i, int i2, ByteBuffer byteBuffer) {
        return byteBuffer.remaining() - i >= i2;
    }

    private static int ex(fpb fpbVar, int i) {
        if (!(fpbVar instanceof foz)) {
            return i + (-1) != 0 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
        }
        return 4096;
    }

    private static int ey(String str) {
        if (str != null) {
            return str.length();
        }
        return 0;
    }

    private static String ez(String str, byte[] bArr) {
        int i;
        int length = str.length();
        int max = Math.max(0, length - 2);
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i2 < max) {
                i = i3 + 1;
                if (str.charAt(i2) == '%') {
                    int i4 = i2 + 3;
                    try {
                        String substring = str.substring(i2 + 1, i4);
                        substring.getClass();
                        bArr[i3] = (byte) Integer.parseInt(substring, 16);
                        i2 = i4;
                    } catch (NumberFormatException unused) {
                    }
                    i3 = i;
                }
            } else {
                if (i2 == i3) {
                    return str;
                }
                if (i2 >= length) {
                    pbt.bi(0, i3, bArr.length);
                    return new String(bArr, 0, i3, pnd.a);
                }
                i = i3 + 1;
            }
            bArr[i3] = (byte) str.charAt(i2);
            i2++;
            i3 = i;
        }
    }

    public static cts f() {
        cts ctsVar = b;
        if (ctsVar != null) {
            return ctsVar;
        }
        float f = 24.0f;
        ctr ctrVar = new ctr("AirplaneTicket.default", f, f, f, f, 0L, 0, true, 96);
        csc cscVar = new csc(-72057594037927936L);
        ArrayList arrayList = new ArrayList(32);
        cgg.r(8.85f, 15.65f, arrayList);
        cgg.q(8.9f, -2.35f, arrayList);
        cgg.u(0.38f, -0.1f, 0.56f, -0.46f, arrayList);
        cgg.t(18.5f, 12.48f, 18.4f, 12.1f, arrayList);
        cgg.x(17.96f, 11.54f, arrayList);
        cgg.x(17.25f, 11.45f, arrayList);
        cgg.p(14.8f, 12.1f, arrayList);
        cgg.q(-4.0f, -3.75f, arrayList);
        cgg.p(9.4f, 8.7f, arrayList);
        cgg.q(2.4f, 4.2f, arrayList);
        cgg.p(9.4f, 13.5f, arrayList);
        cgg.p(8.15f, 12.55f, arrayList);
        cgg.p(7.2f, 12.8f, arrayList);
        cgg.q(1.65f, 2.85f, arrayList);
        cgg.k(arrayList);
        cgg.r(20.0f, 20.0f, arrayList);
        cgg.n(4.0f, arrayList);
        cgg.t(3.18f, 20.0f, 2.59f, 19.41f, arrayList);
        cgg.x(2.0f, 18.0f, arrayList);
        cgg.z(14.0f, arrayList);
        cgg.u(0.83f, 0.0f, 1.41f, -0.59f, arrayList);
        cgg.x(4.0f, 12.0f, arrayList);
        cgg.x(3.41f, 10.59f, arrayList);
        cgg.x(2.0f, 10.0f, arrayList);
        cgg.z(6.0f, arrayList);
        cgg.t(2.0f, 5.18f, 2.59f, 4.59f, arrayList);
        cgg.x(4.0f, 4.0f, arrayList);
        cgg.n(20.0f, arrayList);
        cgg.u(0.83f, 0.0f, 1.41f, 0.59f, arrayList);
        cgg.t(22.0f, 5.18f, 22.0f, 6.0f, arrayList);
        cgg.z(18.0f, arrayList);
        cgg.u(0.0f, 0.82f, -0.59f, 1.41f, arrayList);
        cgg.x(20.0f, 20.0f, arrayList);
        cgg.k(arrayList);
        cgg.s(0.0f, -2.0f, arrayList);
        cgg.z(6.0f, arrayList);
        cgg.n(4.0f, arrayList);
        cgg.z(8.55f, arrayList);
        cgg.t(4.93f, 9.1f, 5.46f, 10.01f, arrayList);
        cgg.x(6.0f, 12.0f, arrayList);
        cgg.x(5.46f, 13.99f, arrayList);
        cgg.x(4.0f, 15.45f, arrayList);
        cgg.z(18.0f, arrayList);
        cgg.n(20.0f, arrayList);
        cgg.k(arrayList);
        cgg.r(12.0f, 12.0f, arrayList);
        cgg.k(arrayList);
        ctrVar.c(arrayList, 0, "", cscVar, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 0.0f, 1.0f, 0.0f);
        cts a2 = ctrVar.a();
        b = a2;
        a2.getClass();
        return a2;
    }

    public static cts g() {
        cts ctsVar = d;
        if (ctsVar != null) {
            return ctsVar;
        }
        float f = 24.0f;
        ctr ctrVar = new ctr("Air.fill1", f, f, f, f, 0L, 0, false, 224);
        csc cscVar = new csc(-72057594037927936L);
        ArrayList arrayList = new ArrayList(32);
        cgg.r(11.5f, 20.0f, arrayList);
        cgg.t(10.25f, 20.0f, 9.38f, 19.13f, arrayList);
        cgg.x(8.5f, 17.0f, arrayList);
        cgg.o(2.0f, arrayList);
        cgg.u(0.0f, 0.43f, 0.29f, 0.71f, arrayList);
        cgg.x(11.5f, 18.0f, arrayList);
        cgg.y(0.71f, -0.29f, arrayList);
        cgg.t(12.5f, 17.43f, 12.5f, 17.0f, arrayList);
        cgg.x(12.21f, 16.29f, arrayList);
        cgg.x(11.5f, 16.0f, arrayList);
        cgg.n(2.0f, arrayList);
        cgg.z(14.0f, arrayList);
        cgg.o(9.5f, arrayList);
        cgg.u(1.25f, 0.0f, 2.13f, 0.88f, arrayList);
        cgg.x(14.5f, 17.0f, arrayList);
        cgg.y(-0.88f, 2.13f, arrayList);
        cgg.x(11.5f, 20.0f, arrayList);
        cgg.k(arrayList);
        cgg.r(2.0f, 10.0f, arrayList);
        cgg.z(8.0f, arrayList);
        cgg.n(15.5f, arrayList);
        cgg.u(0.65f, 0.0f, 1.07f, -0.43f, arrayList);
        cgg.x(17.0f, 6.5f, arrayList);
        cgg.x(16.58f, 5.43f, arrayList);
        cgg.x(15.5f, 5.0f, arrayList);
        cgg.x(14.43f, 5.43f, arrayList);
        cgg.x(14.0f, 6.5f, arrayList);
        cgg.n(12.0f, arrayList);
        cgg.t(12.0f, 5.02f, 13.01f, 4.01f, arrayList);
        cgg.x(15.5f, 3.0f, arrayList);
        cgg.y(2.49f, 1.01f, arrayList);
        cgg.x(19.0f, 6.5f, arrayList);
        cgg.u(0.0f, 1.47f, -1.01f, 2.49f, arrayList);
        cgg.x(15.5f, 10.0f, arrayList);
        cgg.n(2.0f, arrayList);
        cgg.k(arrayList);
        cgg.s(16.5f, 8.0f, arrayList);
        cgg.z(16.0f, arrayList);
        cgg.u(0.65f, 0.0f, 1.08f, -0.43f, arrayList);
        cgg.x(20.0f, 14.5f, arrayList);
        cgg.x(19.58f, 13.43f, arrayList);
        cgg.x(18.5f, 13.0f, arrayList);
        cgg.n(2.0f, arrayList);
        cgg.z(11.0f, arrayList);
        cgg.n(18.5f, arrayList);
        cgg.u(1.48f, 0.0f, 2.49f, 1.01f, arrayList);
        cgg.x(22.0f, 14.5f, arrayList);
        cgg.y(-1.01f, 2.49f, arrayList);
        cgg.x(18.5f, 18.0f, arrayList);
        cgg.k(arrayList);
        ctrVar.c(arrayList, 0, "", cscVar, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 0.0f, 1.0f, 0.0f);
        cts a2 = ctrVar.a();
        d = a2;
        a2.getClass();
        return a2;
    }

    public static cts h() {
        cts ctsVar = e;
        if (ctsVar != null) {
            return ctsVar;
        }
        float f = 24.0f;
        ctr ctrVar = new ctr("Air.default", f, f, f, f, 0L, 0, false, 224);
        csc cscVar = new csc(-72057594037927936L);
        ArrayList arrayList = new ArrayList(32);
        cgg.r(11.5f, 20.0f, arrayList);
        cgg.t(10.25f, 20.0f, 9.38f, 19.13f, arrayList);
        cgg.x(8.5f, 17.0f, arrayList);
        cgg.o(2.0f, arrayList);
        cgg.u(0.0f, 0.43f, 0.29f, 0.71f, arrayList);
        cgg.x(11.5f, 18.0f, arrayList);
        cgg.y(0.71f, -0.29f, arrayList);
        cgg.t(12.5f, 17.43f, 12.5f, 17.0f, arrayList);
        cgg.x(12.21f, 16.29f, arrayList);
        cgg.x(11.5f, 16.0f, arrayList);
        cgg.n(2.0f, arrayList);
        cgg.z(14.0f, arrayList);
        cgg.o(9.5f, arrayList);
        cgg.u(1.25f, 0.0f, 2.13f, 0.88f, arrayList);
        cgg.x(14.5f, 17.0f, arrayList);
        cgg.y(-0.88f, 2.13f, arrayList);
        cgg.x(11.5f, 20.0f, arrayList);
        cgg.k(arrayList);
        cgg.r(2.0f, 10.0f, arrayList);
        cgg.z(8.0f, arrayList);
        cgg.n(15.5f, arrayList);
        cgg.u(0.65f, 0.0f, 1.07f, -0.43f, arrayList);
        cgg.x(17.0f, 6.5f, arrayList);
        cgg.x(16.58f, 5.43f, arrayList);
        cgg.x(15.5f, 5.0f, arrayList);
        cgg.x(14.43f, 5.43f, arrayList);
        cgg.x(14.0f, 6.5f, arrayList);
        cgg.n(12.0f, arrayList);
        cgg.t(12.0f, 5.02f, 13.01f, 4.01f, arrayList);
        cgg.x(15.5f, 3.0f, arrayList);
        cgg.y(2.49f, 1.01f, arrayList);
        cgg.x(19.0f, 6.5f, arrayList);
        cgg.u(0.0f, 1.47f, -1.01f, 2.49f, arrayList);
        cgg.x(15.5f, 10.0f, arrayList);
        cgg.n(2.0f, arrayList);
        cgg.k(arrayList);
        cgg.s(16.5f, 8.0f, arrayList);
        cgg.z(16.0f, arrayList);
        cgg.u(0.65f, 0.0f, 1.08f, -0.43f, arrayList);
        cgg.x(20.0f, 14.5f, arrayList);
        cgg.x(19.58f, 13.43f, arrayList);
        cgg.x(18.5f, 13.0f, arrayList);
        cgg.n(2.0f, arrayList);
        cgg.z(11.0f, arrayList);
        cgg.n(18.5f, arrayList);
        cgg.u(1.48f, 0.0f, 2.49f, 1.01f, arrayList);
        cgg.x(22.0f, 14.5f, arrayList);
        cgg.y(-1.01f, 2.49f, arrayList);
        cgg.x(18.5f, 18.0f, arrayList);
        cgg.k(arrayList);
        ctrVar.c(arrayList, 0, "", cscVar, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 0.0f, 1.0f, 0.0f);
        cts a2 = ctrVar.a();
        e = a2;
        a2.getClass();
        return a2;
    }

    public static Locale i(Context context) {
        Set l;
        LocaleList supportedLocales = new LocaleConfig(context).getSupportedLocales();
        if (supportedLocales == null || supportedLocales.isEmpty()) {
            l = pfy.l(Locale.US.toLanguageTag());
        } else {
            pih pihVar = new pih();
            int size = supportedLocales.size();
            for (int i = 0; i < size; i++) {
                String languageTag = supportedLocales.get(i).toLanguageTag();
                languageTag.getClass();
                if (true == plb.d(languageTag, "en")) {
                    languageTag = "en-US";
                }
                pihVar.add(languageTag);
            }
            l = pfy.k(pihVar);
        }
        LocaleList locales = context.getResources().getConfiguration().getLocales();
        locales.getClass();
        int size2 = locales.size();
        for (int i2 = 0; i2 < size2; i2++) {
            Locale locale = locales.get(i2);
            String languageTag2 = locale.toLanguageTag();
            languageTag2.getClass();
            if (l.contains(languageTag2)) {
                locale.getClass();
                return locale;
            }
            if (plb.d(locale.getLanguage(), "en")) {
                String country = locale.getCountry();
                country.getClass();
                if (country.length() == 0) {
                    Locale locale2 = Locale.US;
                    locale2.getClass();
                    return locale2;
                }
            }
        }
        Locale locale3 = Locale.US;
        locale3.getClass();
        return locale3;
    }

    public static hlu j(Context context) {
        context.getClass();
        float f = context.getResources().getDisplayMetrics().density;
        String languageTag = i(context).toLanguageTag();
        languageTag.getClass();
        String id = TimeZone.getDefault().getID();
        id.getClass();
        String str = Build.BRAND;
        str.getClass();
        return new hlu(f, languageTag, id, 181, 206, 0.0f, 0L, str, hzr.k(context), 96);
    }

    public static int k(Activity activity) {
        Intent intent = activity.getIntent();
        if (intent != null) {
            return intent.getIntExtra("appWidgetId", 0);
        }
        return 0;
    }

    public static void l(final pjs pjsVar, cbl cblVar, final int i) {
        int i2;
        pjsVar.getClass();
        int i3 = i & 6;
        cbl b2 = cblVar.b(270316372);
        if (i3 == 0) {
            i2 = (true != b2.C(pjsVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if (b2.G((i2 & 3) != 2, i2 & 1)) {
            cnv m = aoj.m(cnv.e);
            cck cckVar = (cck) b2;
            Object P = cckVar.P();
            if (P == cbk.a) {
                P = new hgs(15);
                cckVar.Z(P);
            }
            qv.b(djq.b(m, false, (pkd) P), ely.J(-163776752, new hep(pjsVar, 14), b2), null, null, null, 0, pz.e(b2).E, 0L, null, hlm.a, b2, 805306416, 444);
        } else {
            b2.r();
        }
        cei H = b2.H();
        if (H != null) {
            H.c = new pkh() { // from class: hll
                @Override // defpackage.pkh
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int i4 = i | 1;
                    int i5 = 306783378 & i4;
                    int i6 = 613566756 & i4;
                    pjs pjsVar2 = pjs.this;
                    hob.l(pjsVar2, (cbl) obj, (i4 & (-920350135)) | i5 | (i6 >> 1) | ((i5 << 1) & i6));
                    return pgt.a;
                }
            };
        }
    }

    public static String m(String str) {
        String encode = Uri.encode(str);
        encode.getClass();
        return encode;
    }

    public static void n(llm llmVar, ad adVar, emc emcVar, cbl cblVar, int i) {
        int i2;
        boolean booleanValue;
        int i3 = i & 6;
        cbl b2 = cblVar.b(1592751533);
        if (i3 == 0) {
            i2 = (true != ((i & 8) == 0 ? b2.A(llmVar) : b2.C(llmVar)) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != b2.C(adVar) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != b2.C(emcVar) ? 128 : 256;
        }
        if (b2.G((i2 & 147) != 146, i2 & 1)) {
            boolean A = b2.A(adVar);
            cck cckVar = (cck) b2;
            Object P = cckVar.P();
            if (A || P == cbk.a) {
                P = new cdt(Boolean.valueOf((!((lwi) adVar).c.d.a(eik.d) || adVar.al() || adVar.D().Z()) ? false : true), ces.c);
                cckVar.Z(P);
            }
            cdi cdiVar = (cdi) P;
            boolean A2 = b2.A(cdiVar) | b2.C(adVar);
            Object P2 = cckVar.P();
            if (A2 || P2 == cbk.a) {
                P2 = new gow(adVar, cdiVar, 17);
                cckVar.Z(P2);
            }
            ccf.c(adVar, (pkd) P2, b2);
            booleanValue = ((Boolean) cdiVar.a()).booleanValue();
            if (booleanValue) {
                b2.t(-1136999570);
                llmVar.a(emcVar, b2, ((i2 >> 6) & 14) | ((i2 << 3) & 112));
                cckVar.U(false);
            } else {
                b2.t(-1136962091);
                cckVar.U(false);
            }
        } else {
            b2.r();
        }
        cei H = b2.H();
        if (H != null) {
            H.c = new gwf(llmVar, adVar, emcVar, i, 18, (char[]) null);
        }
    }

    public static /* synthetic */ hjq o(nzb nzbVar) {
        nzh p = nzbVar.p();
        p.getClass();
        return (hjq) p;
    }

    public static /* synthetic */ obs p(nzb nzbVar) {
        Map unmodifiableMap = DesugarCollections.unmodifiableMap(DesugarCollections.unmodifiableMap(((hjq) nzbVar.b).c));
        unmodifiableMap.getClass();
        return new obs(unmodifiableMap);
    }

    public static void q(nzb nzbVar) {
        nzbVar.s();
        hjq hjqVar = (hjq) nzbVar.b;
        hjq hjqVar2 = hjq.a;
        hjqVar.b &= -3;
        hjqVar.f = 0;
    }

    public static void r(nzb nzbVar) {
        nzbVar.s();
        hjq hjqVar = (hjq) nzbVar.b;
        hjq hjqVar2 = hjq.a;
        hjqVar.b &= -5;
        hjqVar.g = 0;
    }

    public static void s(int i, String str, nzb nzbVar) {
        str.getClass();
        nzbVar.s();
        hjq hjqVar = (hjq) nzbVar.b;
        hjq hjqVar2 = hjq.a;
        hjqVar.b().put(Integer.valueOf(i), str);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static gmc u(Throwable th, Context context) {
        NetworkCapabilities networkCapabilities;
        odc odcVar;
        odd oddVar;
        Object obj;
        if (th != null) {
            orr d2 = orr.d(th);
            if (d2.o == oro.PERMISSION_DENIED) {
                oqk oqkVar = ist.a;
                oqn a2 = orr.a(th);
                if (a2 != null && (oddVar = (odd) a2.c(ist.a)) != null) {
                    nzs nzsVar = oddVar.b;
                    nzsVar.getClass();
                    Iterator<E> it = nzsVar.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            obj = null;
                            break;
                        }
                        obj = it.next();
                        String str = ((nxv) obj).b;
                        str.getClass();
                        if (plb.j(str, "google.rpc.ErrorInfo", false)) {
                            break;
                        }
                    }
                    nxv nxvVar = (nxv) obj;
                    if (nxvVar != null) {
                        nzh s = nzh.s(odc.a, nxvVar.c, nyv.a);
                        nzh.M(s);
                        odcVar = (odc) s;
                        String str2 = odcVar != null ? odcVar.b : null;
                        String str3 = d2.p;
                        return (!plb.d(str2, "ERROR_REASON_AGE_RESTRICTED") || (str3 != null && plb.y(str3, "ERROR_REASON_AGE_RESTRICTED", false))) ? gmc.AGE_RESTRICTED : (plb.d(str2, "ERROR_REASON_ENTERPRISE_RESTRICTED") || (str3 != null && plb.y(str3, "ERROR_REASON_ENTERPRISE_RESTRICTED", false))) ? gmc.ENTERPRISE_RESTRICTED : (plb.d(str2, "ERROR_REASON_GEO_RESTRICTED") || (str3 != null && plb.y(str3, "ERROR_REASON_GEO_RESTRICTED", false))) ? gmc.GEO_RESTRICTED : gmc.UNKNOWN;
                    }
                }
                odcVar = null;
                if (odcVar != null) {
                }
                String str32 = d2.p;
                if (plb.d(str2, "ERROR_REASON_AGE_RESTRICTED")) {
                }
            }
            while (th != null) {
                if ((th instanceof IOException) || orr.d(th).o == oro.UNAVAILABLE) {
                    Object systemService = context.getSystemService("connectivity");
                    systemService.getClass();
                    ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
                    Network activeNetwork = connectivityManager.getActiveNetwork();
                    if (activeNetwork == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null || !networkCapabilities.hasCapability(12) || !networkCapabilities.hasCapability(16) || !networkCapabilities.hasCapability(21)) {
                        return gmc.UNAVAILABLE;
                    }
                } else {
                    th = th.getCause();
                }
            }
        }
        return gmc.UNKNOWN;
    }

    public static boolean v(Throwable th) {
        return th != null && orr.d(th).o == oro.NOT_FOUND;
    }

    public static int w(Throwable th) {
        if (th == null) {
            return 6;
        }
        int ordinal = orr.d(th).o.ordinal();
        if (ordinal != 2) {
            if (ordinal == 4) {
                return 4;
            }
            if (ordinal != 13) {
                return ordinal == 14 ? 3 : 6;
            }
        }
        return 5;
    }

    public static boolean x(Context context) {
        NetworkCapabilities networkCapabilities;
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService(ConnectivityManager.class);
        if (connectivityManager == null) {
            return true;
        }
        Network activeNetwork = connectivityManager.getActiveNetwork();
        if (activeNetwork == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null) {
            return false;
        }
        return networkCapabilities.hasCapability(12);
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object y(final WindowInsetsAnimationController windowInsetsAnimationController, int i, pio pioVar) {
        hil hilVar;
        int i2;
        try {
            if (pioVar instanceof hil) {
                hilVar = (hil) pioVar;
                int i3 = hilVar.c;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    hilVar.c = i3 - Integer.MIN_VALUE;
                    hil hilVar2 = hilVar;
                    Object obj = hilVar2.b;
                    piv pivVar = piv.a;
                    i2 = hilVar2.c;
                    if (i2 != 0) {
                        pbt.bl(obj);
                        aau aM = ely.aM(i, 0, yx.a, 2);
                        pkh pkhVar = new pkh() { // from class: hik
                            @Override // defpackage.pkh
                            public final Object a(Object obj2, Object obj3) {
                                float floatValue = ((Float) obj2).floatValue();
                                ((Float) obj3).floatValue();
                                WindowInsetsAnimationController windowInsetsAnimationController2 = windowInsetsAnimationController;
                                if (windowInsetsAnimationController2.isReady()) {
                                    Insets shownStateInsets = windowInsetsAnimationController2.getShownStateInsets();
                                    shownStateInsets.getClass();
                                    Insets hiddenStateInsets = windowInsetsAnimationController2.getHiddenStateInsets();
                                    hiddenStateInsets.getClass();
                                    Insets of = Insets.of(ely.k(shownStateInsets.left, hiddenStateInsets.left, floatValue), ely.k(shownStateInsets.top, hiddenStateInsets.top, floatValue), ely.k(shownStateInsets.right, hiddenStateInsets.right, floatValue), ely.k(shownStateInsets.bottom, hiddenStateInsets.bottom, floatValue));
                                    of.getClass();
                                    windowInsetsAnimationController2.setInsetsAndAlpha(of, 1.0f - pkv.p(floatValue, 0.0f, 1.0f), floatValue);
                                }
                                return pgt.a;
                            }
                        };
                        hilVar2.a = windowInsetsAnimationController;
                        hilVar2.c = 1;
                        windowInsetsAnimationController = windowInsetsAnimationController;
                        if (zj.j(0.0f, 1.0f, aM, pkhVar, hilVar2, 4) == pivVar) {
                            return pivVar;
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        Object obj2 = hilVar2.a;
                        pbt.bl(obj);
                        windowInsetsAnimationController = obj2;
                    }
                    if (windowInsetsAnimationController.isReady()) {
                        windowInsetsAnimationController.finish(false);
                    }
                    return pgt.a;
                }
            }
            if (i2 != 0) {
            }
            if (windowInsetsAnimationController.isReady()) {
            }
            return pgt.a;
        } catch (Throwable th) {
            if (!windowInsetsAnimationController.isReady()) {
                throw th;
            }
            windowInsetsAnimationController.finish(false);
            throw th;
        }
        hilVar = new hil(pioVar);
        hil hilVar22 = hilVar;
        Object obj3 = hilVar22.b;
        piv pivVar2 = piv.a;
        i2 = hilVar22.c;
    }

    public static pjs z(Integer num, pjs pjsVar, cbl cblVar, int i, int i2) {
        if ((i2 & 2) != 0) {
            Object f = cblVar.f();
            if (f == cbk.a) {
                f = new hgn(7);
                cblVar.v(f);
            }
            pjsVar = (pjs) f;
        }
        final cpr cprVar = (cpr) cblVar.e(dgv.g);
        final hrw hrwVar = (hrw) cblVar.e(dgv.m);
        final WindowInsetsController windowInsetsController = ((View) cblVar.e(dfq.f)).getWindowInsetsController();
        Object f2 = cblVar.f();
        Object obj = cbk.a;
        if (f2 == obj) {
            f2 = ccf.a(pit.a, cblVar);
            cblVar.v(f2);
        }
        boolean z = true;
        if (1 == (i2 & 1)) {
            num = null;
        }
        final poy poyVar = (poy) f2;
        final cfp g = cef.g(Boolean.valueOf(him.b(cblVar)), cblVar);
        final cfp g2 = cef.g(pjsVar, cblVar);
        boolean A = cblVar.A(cprVar) | cblVar.A(hrwVar) | cblVar.A(windowInsetsController) | cblVar.A(poyVar);
        if ((((i & 14) ^ 6) <= 4 || !cblVar.A(num)) && (i & 6) != 4) {
            z = false;
        }
        boolean z2 = A | z;
        Object f3 = cblVar.f();
        if (z2 || f3 == obj) {
            final Integer num2 = num;
            Object obj2 = new pjs() { // from class: hii
                @Override // defpackage.pjs
                public final Object a() {
                    cfp cfpVar = g;
                    byte[] bArr = null;
                    WindowInsetsController windowInsetsController2 = true != ((Boolean) cfpVar.a()).booleanValue() ? null : windowInsetsController;
                    Integer num3 = num2;
                    hrw hrwVar2 = hrwVar;
                    poy poyVar2 = poy.this;
                    if (num3 != null && windowInsetsController2 != null) {
                        num3.intValue();
                        hdw hdwVar = new hdw(hrwVar2, 13);
                        poyVar2.getClass();
                        windowInsetsController2.controlWindowInsetsAnimation(WindowInsets.Type.ime(), 150L, null, null, new hih(poyVar2, hdwVar));
                    } else if (hrwVar2 != null) {
                        hrwVar2.Y();
                    }
                    hdt hdtVar = new hdt(cprVar, g2, 11, bArr);
                    if (((Boolean) cfpVar.a()).booleanValue()) {
                        pla.j(poyVar2, null, 0, new gxy(hdtVar, cfpVar, (pio) null, 6), 3);
                    } else {
                        hdtVar.a();
                    }
                    return pgt.a;
                }
            };
            cblVar.v(obj2);
            f3 = obj2;
        }
        return (pjs) f3;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object cb(ns nsVar, ot otVar, pio pioVar) {
        gyn gynVar;
        int i;
        if (pioVar instanceof gyn) {
            gynVar = (gyn) pioVar;
            int i2 = gynVar.b;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                gynVar.b = i2 - Integer.MIN_VALUE;
                Object obj = gynVar.a;
                piv pivVar = piv.a;
                i = gynVar.b;
                if (i != 0) {
                    pbt.bl(obj);
                    ndx d2 = nsVar.d(otVar);
                    gynVar.b = 1;
                    if (plb.ad(d2, gynVar) == pivVar) {
                        return pivVar;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    pbt.bl(obj);
                }
                return pgt.a;
            }
        }
        gynVar = new gyn(this, pioVar);
        Object obj2 = gynVar.a;
        piv pivVar2 = piv.a;
        i = gynVar.b;
        if (i != 0) {
        }
        return pgt.a;
    }

    public hob(short[] sArr) {
    }
}
