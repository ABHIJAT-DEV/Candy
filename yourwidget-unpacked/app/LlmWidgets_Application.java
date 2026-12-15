package com.google.android.apps.ai.llmwidgets;

import defpackage.gjo;
import defpackage.lwh;
import defpackage.mde;
import defpackage.mdx;
import defpackage.mea;
import defpackage.mey;
import defpackage.mgb;
import defpackage.mhp;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class LlmWidgets_Application extends gjo {
    @Override // defpackage.gjo, defpackage.lwg, android.app.Application
    public final void onCreate() {
        mea G;
        if (!d()) {
            super.onCreate();
            return;
        }
        mgb c = mgb.c();
        if (c.e()) {
            long W = mhp.W();
            mdx a = ((lwh) mhp.aa(this, lwh.class)).d().a(187, mhp.V(W), 1000000 * W);
            try {
                mde.p();
                G = mhp.G(3, "Application.onCreate");
                try {
                    super.onCreate();
                    G.close();
                    a.close();
                } finally {
                }
            } finally {
            }
        } else {
            mey a2 = c.a();
            try {
                G = mhp.G(1, "Application creation");
                try {
                    mea G2 = mhp.G(2, "Application.onCreate");
                    try {
                        super.onCreate();
                        G2.close();
                        G.close();
                        a2.close();
                    } finally {
                    }
                } finally {
                    try {
                        G.close();
                        throw th;
                    } catch (Throwable th) {
                        th.addSuppressed(th);
                    }
                }
            } finally {
            }
        }
    }
}
