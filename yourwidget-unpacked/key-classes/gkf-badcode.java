package defpackage;

import android.app.backup.BackupManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import org.chromium.net.UrlRequest;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final /* synthetic */ class gkf implements pjs {
    private final /* synthetic */ int $cid;
    public final /* synthetic */ Object a;

    public gkf(aan aanVar, int i) {
        this.$cid = i;
        this.a = aanVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:80:0x0160, code lost:
    
        if (defpackage.plb.y(r10, "dogfood", true) != false) goto L73;
     */
    /* JADX WARN: Type inference failed for: r10v19, types: [cdi, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v20, types: [cdi, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v21, types: [cdi, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v38, types: [java.lang.Object, pjs] */
    /* JADX WARN: Type inference failed for: r10v69, types: [cdi, java.lang.Object] */
    @Override // defpackage.pjs
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a() {
        boolean z = false;
        switch (this.$cid) {
            case 0:
                ((hno) this.a).c();
                return pgt.a;
            case 1:
                ((ilb) this.a).i();
                return pgt.a;
            case 2:
                ((gkk) this.a).c.finish();
                return pgt.a;
            case 3:
                ((gkx) this.a).a.finish();
                return pgt.a;
            case 4:
                Object obj = this.a;
                try {
                    return new BackupManager(((gli) obj).a).getDelayedRestoreLogger();
                } catch (Exception e) {
                    ((msx) ((msx) ((gli) obj).b.c()).h(e).i("com/google/android/apps/ai/llmwidgets/backup/BackupRestoreMetricsLogger", "delayedRestoreLogger$<anonymous>", 36, "BackupRestoreMetricsLogger.kt")).r("Failed to get delayed restore logger");
                    return null;
                }
            case 5:
                ?? r10 = this.a;
                int i = glz.c;
                r10.b(Boolean.valueOf(true));
                return pgt.a;
            case 6:
                ?? r102 = this.a;
                int i2 = glz.c;
                r102.b(Boolean.valueOf(false));
                return pgt.a;
            case 7:
                ?? r103 = this.a;
                int i3 = glz.c;
                r103.b(Boolean.valueOf(false));
                return pgt.a;
            case 8:
                nzb k = nlv.a.k();
                k.getClass();
                Object obj2 = this.a;
                int i4 = true != ((gni) obj2).c.k() ? 5 : 9;
                k.s();
                nlv nlvVar = (nlv) k.b;
                nlvVar.c = i4 - 2;
                nlvVar.b |= 1;
                try {
                    Context context = ((gni) obj2).b;
                    PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
                    nzb k2 = nlu.a.k();
                    k2.getClass();
                    String str = packageInfo.versionName;
                    if (str == null) {
                        str = "unknown";
                    }
                    k2.s();
                    nlu nluVar = (nlu) k2.b;
                    nluVar.b |= 1;
                    nluVar.c = str;
                    long longVersionCode = packageInfo.getLongVersionCode();
                    k2.s();
                    nlu nluVar2 = (nlu) k2.b;
                    nluVar2.b |= 2;
                    nluVar2.d = longVersionCode;
                    nzh p = k2.p();
                    p.getClass();
                    k.s();
                    nlv nlvVar2 = (nlv) k.b;
                    nlvVar2.d = (nlu) p;
                    nlvVar2.b |= 2;
                } catch (PackageManager.NameNotFoundException e2) {
                    ((msx) ((msx) gni.a.b()).h(e2).i("com/google/android/apps/ai/llmwidgets/grpc/LlmWidgetGrpcService", "clientIdentity$<anonymous>$<anonymous>", 225, "LlmWidgetGrpcService.kt")).t("%sFailed to read package info", "[LlmWidgetGrpcService] ");
                }
                nzh p2 = k.p();
                p2.getClass();
                return (nlv) p2;
            case 9:
                return a.H(this.a);
            case 10:
                return (gmo) new ekb(((gol) this.a).b).a(gmo.class);
            case 11:
                gol golVar = (gol) this.a;
                if (!((lud) golVar.m).b().booleanValue()) {
                    Context x = golVar.b.x();
                    if (x != null) {
                        String j = ipa.j(x);
                        if (!plb.j(j, "release", true)) {
                            if (!plb.y(j, "dev", true)) {
                                if (!plb.y(j, "fishfood", true)) {
                                    break;
                                }
                            }
                        }
                    }
                    return Boolean.valueOf(z);
                }
                z = true;
                return Boolean.valueOf(z);
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                gol golVar2 = (gol) this.a;
                gsr c = golVar2.c();
                gsm gsmVar = c instanceof gsm ? (gsm) c : null;
                if (gsmVar == null || gsmVar.d) {
                    return pgt.a;
                }
                golVar2.u.q(312445, isk.f(golVar2.v.aj()));
                String str2 = gsmVar.a;
                golVar2.i(str2, str2, null, null, gsmVar.b);
                return pgt.a;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                gol golVar3 = (gol) this.a;
                gsr c2 = golVar3.c();
                gsn gsnVar = c2 instanceof gsn ? (gsn) c2 : null;
                if (gsnVar == null) {
                    return pgt.a;
                }
                golVar3.k(gsnVar.a);
                return pgt.a;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                gol golVar4 = (gol) this.a;
                gsr c3 = golVar4.c();
                gsm gsmVar2 = c3 instanceof gsm ? (gsm) c3 : null;
                if (gsmVar2 != null) {
                    grv grvVar = gsmVar2.c;
                    grv[] values = grv.values();
                    if (grvVar.ordinal() < values.length - 1) {
                        grvVar = values[grvVar.ordinal() + 1];
                    }
                    golVar4.m(gsm.g(gsmVar2, grvVar, false, null, 27));
                }
                return pgt.a;
            case 15:
                Object obj3 = this.a;
                mdx e3 = ((mfd) ((grz) obj3).c).e("PromptLoggingConfirmationDialogFragment Ok button clicked", 13);
                try {
                    ((grz) obj3).a(new gsb(), true);
                    pfy.A(e3, null);
                    return pgt.a;
                } finally {
                }
            case 16:
                Object obj4 = this.a;
                mdx e4 = ((mfd) ((grz) obj4).c).e("PromptLoggingConfirmationDialogFragment Cancel button clicked", 14);
                try {
                    ((grz) obj4).a(new grx(), true);
                    pfy.A(e4, null);
                    return pgt.a;
                } finally {
                }
            case 17:
                String str3 = (String) this.a;
                int length = str3.length();
                long I = cef.I(length, length);
                long j2 = dme.a;
                return new cdt(new dqd(str3, I, 4), ces.c);
            case 18:
                this.a.b(Boolean.TRUE);
                return pgt.a;
            case 19:
                return ((aan) this.a).h();
            default:
                gtv gtvVar = (gtv) this.a;
                pla.j(gtvVar.b, null, 0, new gta(gtvVar, (pio) null, 2), 3);
                return pgt.a;
        }
    }

    public /* synthetic */ gkf(Object obj, int i) {
        this.$cid = i;
        this.a = obj;
    }
}
