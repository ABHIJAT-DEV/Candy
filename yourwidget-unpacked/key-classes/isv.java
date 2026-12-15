package defpackage;

import android.content.Context;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class isv {
    private static final mta a = mta.h("com/google/android/libraries/llmwidgets/sideload/GeminiFeatureCheckerImpl");
    private final Context b;

    public isv(Context context) {
        this.b = context;
    }

    public final boolean a() {
        boolean hasSystemFeature = this.b.getPackageManager().hasSystemFeature("com.google.android.feature.GEMINI_INTELLIGENCE_EXPERIENCE");
        if (!hasSystemFeature) {
            ((msx) a.c().i("com/google/android/libraries/llmwidgets/sideload/GeminiFeatureCheckerImpl", "isSupportedDevice", 17, "GeminiFeatureCheckerImpl.kt")).r("Gemini Intelligence feature not detected");
        }
        return hasSystemFeature;
    }
}
