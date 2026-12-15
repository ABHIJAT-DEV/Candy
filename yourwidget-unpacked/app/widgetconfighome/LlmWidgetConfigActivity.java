package com.google.android.apps.ai.llmwidgets.widgetconfighome;

import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.Menu;
import android.view.MenuItem;
import defpackage.cc;
import defpackage.cjt;
import defpackage.eil;
import defpackage.eir;
import defpackage.ejq;
import defpackage.ekp;
import defpackage.ekr;
import defpackage.ely;
import defpackage.hep;
import defpackage.hjj;
import defpackage.hkq;
import defpackage.hkr;
import defpackage.hks;
import defpackage.hmp;
import defpackage.hmv;
import defpackage.isv;
import defpackage.kym;
import defpackage.lg;
import defpackage.lub;
import defpackage.lue;
import defpackage.lwj;
import defpackage.lwk;
import defpackage.lwu;
import defpackage.ly;
import defpackage.mch;
import defpackage.mde;
import defpackage.mea;
import defpackage.mey;
import defpackage.mhp;
import defpackage.msx;
import defpackage.oha;
import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class LlmWidgetConfigActivity extends hkq implements lue, lub, lwj {
    private hkr o;
    private boolean q;
    private Context r;
    private eir t;
    private boolean u;
    private final mch p = new mch(this, this);
    private final long s = SystemClock.elapsedRealtime();

    public LlmWidgetConfigActivity() {
        r(new cc(this, 8, null));
    }

    @Override // defpackage.bs, defpackage.eiq
    public final eil I() {
        if (this.t == null) {
            this.t = new lwk(this);
        }
        return this.t;
    }

    @Override // defpackage.le, defpackage.eih
    public final ekp M() {
        ekr ekrVar = new ekr(super.M());
        ekrVar.b(ejq.c, new Bundle());
        return ekrVar;
    }

    @Override // android.view.ContextThemeWrapper
    public final void applyOverrideConfiguration(Configuration configuration) {
        Context baseContext = getBaseContext();
        if (baseContext == null) {
            baseContext = this.r;
        }
        mhp.e(baseContext);
        super.applyOverrideConfiguration(configuration);
    }

    @Override // defpackage.cd, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    protected final void attachBaseContext(Context context) {
        this.r = context;
        mhp.d(context);
        super.attachBaseContext(context);
        this.r = null;
    }

    @Override // defpackage.cd
    protected final void ck() {
    }

    @Override // android.app.Activity
    public final void finish() {
        mey a = this.p.a();
        try {
            super.finish();
            a.close();
        } catch (Throwable th) {
            try {
                a.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // defpackage.cd, android.app.Activity
    public final void invalidateOptionsMenu() {
        mey j = mde.j();
        try {
            super.invalidateOptionsMenu();
            j.close();
        } catch (Throwable th) {
            try {
                j.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // defpackage.cd
    public final boolean j() {
        mey l = this.p.l();
        try {
            boolean j = super.j();
            l.close();
            return j;
        } catch (Throwable th) {
            try {
                l.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // defpackage.cd
    protected final void k() {
    }

    @Override // defpackage.lub
    public final long l() {
        return this.s;
    }

    @Override // defpackage.lue
    public final /* bridge */ /* synthetic */ Object m() {
        hkr hkrVar = this.o;
        if (hkrVar == null) {
            throw new IllegalStateException("peer() called before initialized.");
        }
        if (this.u) {
            throw new IllegalStateException("peer() called after destroyed.");
        }
        return hkrVar;
    }

    @Override // defpackage.ag, defpackage.le, android.app.Activity
    protected final void onActivityResult(int i, int i2, Intent intent) {
        mey t = this.p.t();
        try {
            super.onActivityResult(i, i2, intent);
            t.close();
        } catch (Throwable th) {
            try {
                t.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onAttachedToWindow() {
        mey b = this.p.b();
        try {
            super.onAttachedToWindow();
            b.close();
        } catch (Throwable th) {
            try {
                b.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // defpackage.le, android.app.Activity
    public final void onBackPressed() {
        mey c = this.p.c();
        try {
            super.onBackPressed();
            c.close();
        } catch (Throwable th) {
            try {
                c.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // defpackage.cd, defpackage.le, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        mey n = this.p.n("onConfigurationChanged", null);
        try {
            super.onConfigurationChanged(configuration);
            n.close();
        } catch (Throwable th) {
            try {
                n.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // defpackage.hkq, defpackage.ag, defpackage.le, defpackage.bs, android.app.Activity
    protected final void onCreate(Bundle bundle) {
        mch mchVar = this.p;
        mey u = mchVar.u();
        try {
            this.q = true;
            ((lwk) I()).g(mchVar);
            super.onCreate(bundle);
            y();
            hkr hkrVar = this.o;
            hjj hjjVar = hjj.a;
            LlmWidgetConfigActivity llmWidgetConfigActivity = hkrVar.c;
            hjjVar.a(llmWidgetConfigActivity);
            int i = hkrVar.d;
            int i2 = kym.o;
            kym.o = true != hkrVar.j.k() ? 1 : 2;
            lg.a(llmWidgetConfigActivity, ely.bj(), ely.bj());
            llmWidgetConfigActivity.getWindow().setNavigationBarContrastEnforced(false);
            hkrVar.c();
            Optional optional = hkrVar.g;
            optional.isPresent();
            if (((isv) optional.get()).a()) {
                if (i == 0) {
                    ((msx) hkr.a.c().i("com/google/android/apps/ai/llmwidgets/widgetconfighome/LlmWidgetConfigActivityPeer", "onCreate", 135, "LlmWidgetConfigActivityPeer.kt")).t("%sInvalid appWidgetId", "[LlmWidgetConfigActivityPeer] ");
                    i = 0;
                }
                if (!hkrVar.d() && i != 0) {
                    AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(llmWidgetConfigActivity);
                    if (appWidgetManager.getAppWidgetInfo(i) != null) {
                        hmv hmvVar = hkrVar.e;
                        hmp hmpVar = hmp.a;
                        appWidgetManager.getClass();
                        hmvVar.a(llmWidgetConfigActivity, i, hmpVar, appWidgetManager);
                    }
                }
                ly.a(llmWidgetConfigActivity, new cjt(1462873790, true, new hep(hkrVar, 11)));
            } else {
                ((msx) hkr.a.c().i("com/google/android/apps/ai/llmwidgets/widgetconfighome/LlmWidgetConfigActivityPeer", "onCreate", 129, "LlmWidgetConfigActivityPeer.kt")).t("%sUnsupported device. Finishing activity.", "[LlmWidgetConfigActivityPeer] ");
                llmWidgetConfigActivity.finish();
            }
            this.q = false;
            mchVar.o();
            u.close();
        } catch (Throwable th) {
            try {
                u.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // defpackage.le, android.app.Activity, android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i, Menu menu) {
        mey v = this.p.v();
        try {
            super.onCreatePanelMenu(i, menu);
            v.close();
            return true;
        } catch (Throwable th) {
            try {
                v.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // defpackage.hkq, defpackage.cd, defpackage.ag, android.app.Activity
    protected final void onDestroy() {
        mey d = this.p.d();
        try {
            super.onDestroy();
            this.u = true;
            d.close();
        } catch (Throwable th) {
            try {
                d.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // defpackage.le, android.app.Activity
    protected final void onNewIntent(Intent intent) {
        mey e = this.p.e(intent);
        try {
            super.onNewIntent(intent);
            e.close();
        } catch (Throwable th) {
            try {
                e.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        mey x = this.p.x();
        try {
            boolean onOptionsItemSelected = super.onOptionsItemSelected(menuItem);
            x.close();
            return onOptionsItemSelected;
        } catch (Throwable th) {
            try {
                x.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // defpackage.ag, android.app.Activity
    protected final void onPause() {
        mey f = this.p.f();
        try {
            super.onPause();
            f.close();
        } catch (Throwable th) {
            try {
                f.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // defpackage.le, android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z, Configuration configuration) {
        mey y = this.p.y();
        try {
            super.onPictureInPictureModeChanged(z, configuration);
            y.close();
        } catch (Throwable th) {
            try {
                y.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // defpackage.cd, android.app.Activity
    protected final void onPostCreate(Bundle bundle) {
        mey z = this.p.z();
        try {
            super.onPostCreate(bundle);
            z.close();
        } catch (Throwable th) {
            try {
                z.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // defpackage.cd, defpackage.ag, android.app.Activity
    protected final void onPostResume() {
        mey g = this.p.g();
        try {
            super.onPostResume();
            g.close();
        } catch (Throwable th) {
            try {
                g.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // android.app.Activity
    public final boolean onPrepareOptionsMenu(Menu menu) {
        mey j = mde.j();
        try {
            boolean onPrepareOptionsMenu = super.onPrepareOptionsMenu(menu);
            j.close();
            return onPrepareOptionsMenu;
        } catch (Throwable th) {
            try {
                j.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // defpackage.ag, defpackage.le, android.app.Activity
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        mey n = this.p.n("onRequestPermissionsResult", null);
        try {
            super.onRequestPermissionsResult(i, strArr, iArr);
            n.close();
        } catch (Throwable th) {
            try {
                n.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // android.app.Activity
    protected final void onRestart() {
        mey h = this.p.h();
        try {
            super.onRestart();
            h.close();
        } catch (Throwable th) {
            try {
                h.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // defpackage.ag, android.app.Activity
    protected final void onResume() {
        mey i = this.p.i();
        try {
            super.onResume();
            i.close();
        } catch (Throwable th) {
            try {
                i.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // defpackage.le, defpackage.bs, android.app.Activity
    protected final void onSaveInstanceState(Bundle bundle) {
        mey A = this.p.A();
        try {
            super.onSaveInstanceState(bundle);
            A.close();
        } catch (Throwable th) {
            try {
                A.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // defpackage.cd, defpackage.ag, android.app.Activity
    protected final void onStart() {
        mey j = this.p.j();
        try {
            super.onStart();
            j.close();
        } catch (Throwable th) {
            try {
                j.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // defpackage.cd, defpackage.ag, android.app.Activity
    protected final void onStop() {
        mey k = this.p.k();
        try {
            super.onStop();
            k.close();
        } catch (Throwable th) {
            try {
                k.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // android.app.Activity
    public final void onUserInteraction() {
        mey m = this.p.m();
        try {
            super.onUserInteraction();
            m.close();
        } catch (Throwable th) {
            try {
                m.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // android.app.Activity, android.content.ContextWrapper, android.content.Context
    public final void startActivity(Intent intent) {
        mhp.T(intent, getApplicationContext());
        super.startActivity(intent);
    }

    @Override // defpackage.hkq
    public final /* synthetic */ oha x() {
        return new lwu(this);
    }

    public final void y() {
        if (this.o == null) {
            if (!this.q) {
                throw new IllegalStateException("createPeer() called outside of onCreate");
            }
            if (this.u && !isFinishing()) {
                throw new IllegalStateException("createPeer() called after destroyed.");
            }
            mea G = mhp.G(46, "CreateComponent");
            try {
                ch();
                G.close();
                G = mhp.G(47, "CreatePeer");
                try {
                    this.o = ((hks) mhp.S(this, hks.class)).c();
                    G.close();
                } finally {
                }
            } finally {
            }
        }
    }

    @Override // android.app.Activity, android.content.ContextWrapper, android.content.Context
    public final void startActivity(Intent intent, Bundle bundle) {
        mhp.T(intent, getApplicationContext());
        super.startActivity(intent, bundle);
    }
}
