package com.google.android.apps.ai.llmwidgets.assistantprompt;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.SystemClock;
import android.view.Menu;
import android.view.MenuItem;
import com.google.protobuf.contrib.android.ProtoParsers$InternalDontUse;
import defpackage.cc;
import defpackage.cdt;
import defpackage.ces;
import defpackage.cjt;
import defpackage.eil;
import defpackage.eir;
import defpackage.ejq;
import defpackage.ekp;
import defpackage.ekr;
import defpackage.eoc;
import defpackage.gkh;
import defpackage.gki;
import defpackage.gkj;
import defpackage.gkk;
import defpackage.gkm;
import defpackage.gnr;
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
import defpackage.nyv;
import defpackage.nzy;
import defpackage.oha;
import defpackage.pio;
import defpackage.pla;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class LlmWidgetAssistantPromptActivity extends gkh implements lue, lub, lwj {
    private gkk o;
    private boolean q;
    private Context r;
    private eir t;
    private boolean u;
    private final mch p = new mch(this, this);
    private final long s = SystemClock.elapsedRealtime();

    public LlmWidgetAssistantPromptActivity() {
        r(new cc(this, 4, null));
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

    @Override // defpackage.gkh
    public final /* synthetic */ oha j() {
        return new lwu(this);
    }

    @Override // defpackage.lub
    public final long l() {
        return this.s;
    }

    @Override // defpackage.lue
    public final /* bridge */ /* synthetic */ Object m() {
        gkk gkkVar = this.o;
        if (gkkVar == null) {
            throw new IllegalStateException("peer() called before initialized.");
        }
        if (this.u) {
            throw new IllegalStateException("peer() called after destroyed.");
        }
        return gkkVar;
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

    @Override // defpackage.gkh, defpackage.ag, defpackage.le, defpackage.bs, android.app.Activity
    protected final void onCreate(Bundle bundle) {
        gnr gnrVar;
        ProtoParsers$InternalDontUse protoParsers$InternalDontUse;
        mch mchVar = this.p;
        mey u = mchVar.u();
        try {
            this.q = true;
            ((lwk) I()).g(mchVar);
            super.onCreate(bundle);
            w();
            gkk gkkVar = this.o;
            if (bundle != null) {
                gkkVar.c.finish();
            } else {
                Intent intent = gkkVar.c.getIntent();
                if (intent == null || !intent.hasExtra("extra_prompt_action")) {
                    gnrVar = gnr.a;
                } else {
                    gnr gnrVar2 = gnr.a;
                    nyv a = nyv.a();
                    try {
                        Parcelable parcelableExtra = intent.getParcelableExtra("extra_prompt_action");
                        if (parcelableExtra instanceof Bundle) {
                            Bundle bundle2 = (Bundle) parcelableExtra;
                            bundle2.setClassLoader(ProtoParsers$InternalDontUse.class.getClassLoader());
                            protoParsers$InternalDontUse = (ProtoParsers$InternalDontUse) bundle2.getParcelable("protoparsers");
                        } else {
                            protoParsers$InternalDontUse = (ProtoParsers$InternalDontUse) parcelableExtra;
                        }
                        gnrVar = (gnr) mhp.bn(protoParsers$InternalDontUse, gnrVar2, a);
                    } catch (nzy e) {
                        throw new RuntimeException(e);
                    }
                }
                gnr gnrVar3 = gnrVar;
                LlmWidgetAssistantPromptActivity llmWidgetAssistantPromptActivity = gkkVar.c;
                Intent intent2 = llmWidgetAssistantPromptActivity.getIntent();
                byte[] bArr = null;
                String stringExtra = intent2 != null ? intent2.getStringExtra("remotecompose_metadata") : null;
                if (stringExtra == null || stringExtra.length() == 0) {
                    stringExtra = gnrVar3.b;
                }
                String str = stringExtra;
                str.getClass();
                if (str.length() == 0) {
                    ((msx) gkk.a.c().i("com/google/android/apps/ai/llmwidgets/assistantprompt/LlmWidgetAssistantPromptActivityPeer", "onCreate", 113, "LlmWidgetAssistantPromptActivityPeer.kt")).r("Prompt is empty");
                    llmWidgetAssistantPromptActivity.finish();
                } else {
                    if (gkkVar.d != 0) {
                        pla.j(gkkVar.f, null, 0, new gki(gkkVar, (pio) null, 0), 3);
                    }
                    cdt cdtVar = new cdt(null, ces.c);
                    ly.a(llmWidgetAssistantPromptActivity, new cjt(-2108420163, true, new eoc(cdtVar, gkkVar, 2, bArr)));
                    pla.j(gkkVar.e, null, 0, new gkj(gkkVar, gnrVar3, str, cdtVar, null), 3);
                }
            }
            this.q = false;
            this.p.o();
            u.close();
        } finally {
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

    @Override // defpackage.gkh, defpackage.ag, android.app.Activity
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
            mea G = mhp.G(4, "CreateComponent");
            try {
                ch();
                G.close();
                G = mhp.G(5, "CreatePeer");
                try {
                    this.o = ((gkm) mhp.S(this, gkm.class)).a();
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
