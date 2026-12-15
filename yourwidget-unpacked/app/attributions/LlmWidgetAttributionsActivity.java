package com.google.android.apps.ai.llmwidgets.attributions;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import defpackage.cc;
import defpackage.cjt;
import defpackage.eil;
import defpackage.eir;
import defpackage.ejm;
import defpackage.ejq;
import defpackage.ekp;
import defpackage.ekr;
import defpackage.ely;
import defpackage.eoc;
import defpackage.gki;
import defpackage.gko;
import defpackage.gkq;
import defpackage.gks;
import defpackage.gkt;
import defpackage.gkx;
import defpackage.gky;
import defpackage.hob;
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
import defpackage.oha;
import defpackage.pio;
import defpackage.pla;
import defpackage.plb;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class LlmWidgetAttributionsActivity extends gkt implements lue, lub, lwj {
    private gkx o;
    private boolean q;
    private Context r;
    private eir t;
    private boolean u;
    private final mch p = new mch(this, this);
    private final long s = SystemClock.elapsedRealtime();

    public LlmWidgetAttributionsActivity() {
        r(new cc(this, 6, null));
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

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    protected final void attachBaseContext(Context context) {
        this.r = context;
        mhp.d(context);
        super.attachBaseContext(context);
        this.r = null;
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

    @Override // android.app.Activity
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

    @Override // defpackage.gkt
    public final /* synthetic */ oha j() {
        return new lwu(this);
    }

    @Override // defpackage.lub
    public final long l() {
        return this.s;
    }

    @Override // defpackage.lue
    public final /* bridge */ /* synthetic */ Object m() {
        gkx gkxVar = this.o;
        if (gkxVar == null) {
            throw new IllegalStateException("peer() called before initialized.");
        }
        if (this.u) {
            throw new IllegalStateException("peer() called after destroyed.");
        }
        return gkxVar;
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

    @Override // defpackage.le, android.app.Activity, android.content.ComponentCallbacks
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

    /* JADX WARN: Type inference failed for: r10v6, types: [android.app.Activity, eiq] */
    @Override // defpackage.gkt, defpackage.ag, defpackage.le, defpackage.bs, android.app.Activity
    protected final void onCreate(Bundle bundle) {
        String queryParameter;
        mch mchVar = this.p;
        mey u = mchVar.u();
        try {
            this.q = true;
            ((lwk) I()).g(mchVar);
            super.onCreate(bundle);
            w();
            gkx gkxVar = this.o;
            int i = gkxVar.b;
            LlmWidgetAttributionsActivity llmWidgetAttributionsActivity = gkxVar.a;
            lg.a(llmWidgetAttributionsActivity, ely.bj(), ely.bj());
            llmWidgetAttributionsActivity.getWindow().setNavigationBarContrastEnforced(false);
            llmWidgetAttributionsActivity.setResult(0);
            Intent intent = llmWidgetAttributionsActivity.getIntent();
            String stringExtra = intent != null ? intent.getStringExtra("extra_url") : null;
            if (stringExtra == null || stringExtra.length() == 0) {
                ly.a(llmWidgetAttributionsActivity, new cjt(-56651063, true, new eoc(gkxVar, bundle, 4)));
            } else {
                if (bundle == null) {
                    pla.j(gkxVar.d, null, 0, new gki(gkxVar, (pio) null, 2), 3);
                }
                String stringExtra2 = llmWidgetAttributionsActivity.getIntent().getStringExtra("extra_account_email");
                gks gksVar = gkxVar.e;
                Uri parse = Uri.parse(stringExtra);
                parse.getClass();
                if (stringExtra2 != null && stringExtra2.length() != 0 && gks.e(parse) && (queryParameter = parse.getQueryParameter("plid")) != null) {
                    String dl = hob.dl(stringExtra2, queryParameter);
                    ejm ejmVar = gksVar.b;
                    if (!ejmVar.B(dl)) {
                        gksVar.a.finish();
                    } else if (gksVar.d(queryParameter, stringExtra2)) {
                        ?? r10 = gksVar.a;
                        View decorView = r10.getWindow().getDecorView();
                        decorView.getClass();
                        gko gkoVar = new gko();
                        if (!plb.d(Build.FINGERPRINT, "robolectric")) {
                            decorView.getViewTreeObserver().addOnPreDrawListener(gkoVar);
                        }
                        r10.I().b(new gkq(gksVar, decorView, gkoVar));
                    } else {
                        ejmVar.A(dl);
                    }
                }
                gksVar.c(parse);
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

    @Override // defpackage.gkt, defpackage.ag, android.app.Activity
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

    @Override // defpackage.ag, defpackage.le, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        mey w = this.p.w();
        try {
            boolean onMenuItemSelected = super.onMenuItemSelected(i, menuItem);
            w.close();
            return onMenuItemSelected;
        } catch (Throwable th) {
            try {
                w.close();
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

    @Override // android.app.Activity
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

    @Override // defpackage.ag, android.app.Activity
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

    @Override // defpackage.ag, android.app.Activity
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

    @Override // defpackage.ag, android.app.Activity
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

    public final void w() {
        if (this.o == null) {
            if (!this.q) {
                throw new IllegalStateException("createPeer() called outside of onCreate");
            }
            if (this.u && !isFinishing()) {
                throw new IllegalStateException("createPeer() called after destroyed.");
            }
            mea G = mhp.G(6, "CreateComponent");
            try {
                ch();
                G.close();
                G = mhp.G(7, "CreatePeer");
                try {
                    this.o = ((gky) mhp.S(this, gky.class)).b();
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
