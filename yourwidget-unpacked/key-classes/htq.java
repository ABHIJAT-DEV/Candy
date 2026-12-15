package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageInstaller;
import android.content.pm.PackageManager;
import android.os.Build;
import android.util.Log;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class htq {
    public static boolean a = false;
    public static boolean b = false;

    @Deprecated
    static final AtomicBoolean c = new AtomicBoolean();
    private static final AtomicBoolean e = new AtomicBoolean();
    public static volatile boolean d = false;

    @Deprecated
    public static int a(Context context) {
        try {
            return context.getPackageManager().getPackageInfo("com.google.android.gms", 0).versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
            Log.w("GooglePlayServicesUtil", "Google Play services is missing.");
            return 0;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(16:0|(2:1|2)|3|(4:7|29|14|(2:16|(2:18|19))(2:21|22))|37|(4:39|(1:41)|42|(10:44|45|(2:80|81)(1:47)|48|49|50|(1:52)(5:(2:57|(1:59)(1:(1:63)))|64|(1:66)(4:67|(2:73|74)|69|(1:71)(1:72))|54|55)|53|54|55))|84|45|(0)(0)|48|49|50|(0)(0)|53|54|55) */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0176, code lost:
    
        android.util.Log.w("GooglePlayServicesUtil", java.lang.String.valueOf(r3).concat(" requires Google Play services, but they are missing."));
     */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00a8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @java.lang.Deprecated
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int b(android.content.Context r9, int r10) {
        /*
            Method dump skipped, instructions count: 391
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.htq.b(android.content.Context, int):int");
    }

    @Deprecated
    public static void c(Context context, int i) {
        hsz hszVar = hsz.c;
        int k = hszVar.k(context, i);
        if (k != 0) {
            Intent l = hszVar.l(context, k, "e");
            Log.e("GooglePlayServicesUtil", a.aN(k, "GooglePlayServices not available due to error "));
            if (l != null) {
                throw new htp(k, "Google Play Services not available", l);
            }
            throw new hto(k);
        }
    }

    public static boolean d(Context context) {
        try {
            if (!b) {
                PackageInfo c2 = hzy.b(context).c("com.google.android.gms", 134217792);
                htr.a(context);
                if (c2 == null || htr.c(c2, false) || !htr.c(c2, true)) {
                    a = false;
                } else {
                    a = true;
                }
            }
        } catch (PackageManager.NameNotFoundException e2) {
            Log.w("GooglePlayServicesUtil", "Cannot find Google Play services package name.", e2);
        } finally {
            b = true;
        }
        return a || !"user".equals(Build.TYPE);
    }

    @Deprecated
    public static boolean e(int i) {
        return i == 1 || i == 2 || i == 3 || i == 9;
    }

    public static boolean f(Context context) {
        try {
            Iterator<PackageInstaller.SessionInfo> it = context.getPackageManager().getPackageInstaller().getAllSessions().iterator();
            while (it.hasNext()) {
                if ("com.google.android.gms".equals(it.next().getAppPackageName())) {
                    return true;
                }
            }
            return context.getPackageManager().getApplicationInfo("com.google.android.gms", 8192).enabled;
        } catch (PackageManager.NameNotFoundException | Exception unused) {
            return false;
        }
    }
}
