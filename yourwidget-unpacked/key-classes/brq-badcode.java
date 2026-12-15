package defpackage;

import java.util.List;
import org.chromium.net.UrlRequest;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final /* synthetic */ class brq implements bri {
    private final /* synthetic */ int $cid;

    @Override // defpackage.bri
    public final void a(bsf bsfVar, List list) {
        switch (this.$cid) {
            case 0:
                list.add(new bxt(bsfVar.c(), bsfVar.c(), bsfVar.h(), bsfVar.i(), bsfVar.b(), bsfVar.i(), bsfVar.b(), bsfVar.h(), bsfVar.i(), bsfVar.i(), bsfVar.i()));
                return;
            case 1:
                list.add(new bwm(bsfVar.h()));
                return;
            case 2:
                list.add(new bxq(bsfVar.c(), bsfVar.c(), bsfVar.h(), bsfVar.i(), bsfVar.b()));
                return;
            case 3:
                list.add(new bwf(bsfVar.c(), bsfVar.h(), bsfVar.b(), bsfVar.b(), bsfVar.i()));
                return;
            case 4:
                int c = bsfVar.c();
                int c2 = bsfVar.c();
                bsfVar.i();
                bsfVar.i();
                list.add(new bxs(c, c2, bsfVar.h()));
                return;
            case 5:
                list.add(new btr());
                return;
            case 6:
                list.add(new bst(bsfVar.i(), bsfVar.h(), bsfVar.h()));
                return;
            case 7:
                btb.f(bsfVar, list, new bty(1));
                return;
            case 8:
                list.add(new bsz(bsfVar.h(), bsfVar.h(), bsfVar.h()));
                return;
            case 9:
                list.add(new btk(bsfVar.h(), bsfVar.b(), bsfVar.b(), bsfVar.b(), bsfVar.b(), bsfVar.h()));
                return;
            case 10:
                list.add(new bsr(bsfVar.h(), bsfVar.h(), (short) bsfVar.j(), (short) bsfVar.j(), bsfVar.i(), bsfVar.i()));
                return;
            case 11:
                int i = bxw.a;
                list.add(new bxw(bsfVar.b(), bsfVar.i()));
                return;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                list.add(new byp(bsfVar.i(), bsfVar.h(), bsfVar.B()));
                return;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                list.add(new bxp(bsfVar.c(), bsfVar.c(), bsfVar.i(), bsfVar.i(), bsfVar.a(), bsfVar.i(), bsfVar.i()));
                return;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                list.add(new bvr(bsfVar.i(), bsfVar.i(), bsfVar.i(), bsfVar.i()));
                return;
            case 15:
                list.add(new bwz(bsfVar.i()));
                return;
            case 16:
                list.add(new bye(bsfVar.g(), bsfVar.b(), bsfVar.b()));
                return;
            case 17:
                list.add(new bvp(bsfVar.c()));
                return;
            case 18:
                list.add(new bur(bsfVar.h()));
                return;
            case 19:
                int h = bsfVar.h();
                int i2 = bsfVar.i();
                int i3 = bsfVar.i();
                if (i3 > 32 || i3 < 0) {
                    throw new IllegalArgumentException(a.aJ(i3, "Invalid Length ", " corrupt buffer"));
                }
                float[] fArr = new float[i3];
                for (int i4 = 0; i4 < i3; i4++) {
                    float a = bsfVar.a();
                    if (!Float.isNaN(a) || bzx.a(a)) {
                        fArr[i4] = a;
                    } else if (bsfVar instanceof bzh) {
                        fArr[i4] = ((bzh) bsfVar).g.a(a);
                    } else {
                        fArr[i4] = a;
                    }
                }
                list.add(new bzq(h, i2, fArr));
                return;
            default:
                int h2 = bsfVar.h();
                int i5 = bsfVar.i();
                if (i5 < 0 || i5 > (bsfVar.e() - bsfVar.d()) / 4) {
                    throw new RuntimeException(a.aN(i5, "attempt to allocate an array of invalid size: "));
                }
                int[] iArr = new int[i5];
                for (int i6 = 0; i6 < i5; i6++) {
                    iArr[i6] = bsfVar.h();
                }
                int i7 = bsfVar.i();
                if (i7 < 0 || i7 > bsfVar.e() - bsfVar.d()) {
                    throw new RuntimeException(a.aN(i7, "attempt to allocate a byte array of invalid size: "));
                }
                bzk bzkVar = new bzk(h2, iArr);
                list.add(bzkVar);
                if (i7 > 0) {
                    byte[] bArr = new byte[i7];
                    System.arraycopy(bsfVar.D(), bsfVar.d(), bArr, 0, i7);
                    bzkVar.d = bArr;
                    bsfVar.o(bsfVar.d() + i7);
                    return;
                }
                return;
        }
    }
}
