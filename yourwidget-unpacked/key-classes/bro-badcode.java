package defpackage;

import java.util.ArrayList;
import java.util.List;
import org.chromium.net.UrlRequest;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final /* synthetic */ class bro implements bri {
    private final /* synthetic */ int $cid;

    /* JADX WARN: Removed duplicated region for block: B:32:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00e1  */
    @Override // defpackage.bri
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(bsf bsfVar, List list) {
        int[] iArr;
        float[] fArr;
        char c = 16;
        int i = 5;
        switch (this.$cid) {
            case 0:
                int i2 = bsfVar.i();
                int i3 = bsfVar.i();
                int i4 = bsfVar.i();
                if (i4 < 0) {
                    throw new RuntimeException("you cannot skp backwards");
                }
                bvu bvuVar = new bvu((short) i2, i3, i4);
                switch (bvuVar.a) {
                    case 1:
                        if (bvuVar.b <= 8) {
                            return;
                        }
                        break;
                    case 2:
                        if (bvuVar.b >= 8) {
                            return;
                        }
                        break;
                    case 3:
                        if (bvuVar.b != 8) {
                            return;
                        }
                        break;
                    case 4:
                        if (bvuVar.b == 8) {
                            return;
                        }
                        break;
                    case 5:
                        if ((bvuVar.b & 512) == 0) {
                            return;
                        }
                        break;
                    case 6:
                        if ((bvuVar.b & 512) != 0) {
                            return;
                        }
                        break;
                    default:
                        return;
                }
                bsfVar.o(bsfVar.d() + bvuVar.c);
                return;
            case 1:
                int i5 = bsfVar.i();
                int i6 = i5 & 2;
                int i7 = bsfVar.i();
                if (i6 != 0 && (bsfVar instanceof bzh)) {
                    i7 = ((bzh) bsfVar).g.c(i7);
                }
                int i8 = bsfVar.i();
                bsfVar.i();
                list.add(new bxy(i5, i7, i8, bsfVar.b(), bsfVar.b(), bsfVar.b(), bsfVar.b(), bsfVar.b(), bsfVar.b(), bsfVar.i()));
                return;
            case 2:
                byv.e(bsfVar, list, new bts(i));
                return;
            case 3:
                list.add(new bwg(bsfVar.i()));
                return;
            case 4:
                list.add(new bxz());
                return;
            case 5:
                list.add(new bwo());
                return;
            case 6:
                list.add(new bxc(0));
                return;
            case 7:
                list.add(new bxc(2, (char[]) null));
                return;
            case 8:
                list.add(new bxc(1, (byte[]) null));
                return;
            case 9:
                list.add(new byc(bsfVar.h()));
                return;
            case 10:
                list.add(new bys(bsfVar.b(), bsfVar.b()));
                return;
            case 11:
                list.add(new bzf(bsfVar.b()));
                return;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                int h = bsfVar.h();
                int j = bsfVar.j();
                int[] iArr2 = {-1, -1, -16777216, -1, 0, -1, 1, 1, Integer.MAX_VALUE, 0, 0, 0, 0, 0, 0, 0, -1};
                float[] fArr2 = {36.0f, -1.0f, -1.0f, 400.0f, 0.0f, 0.0f, 1.0f};
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                int i9 = 0;
                while (true) {
                    char c2 = c;
                    if (i9 >= j) {
                        if (arrayList.isEmpty() || arrayList2.size() != arrayList.size()) {
                            iArr = null;
                            fArr = null;
                        } else {
                            int[] iArr3 = new int[arrayList.size()];
                            float[] fArr3 = new float[arrayList.size()];
                            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                                iArr3[i10] = ((Integer) arrayList.get(i10)).intValue();
                                fArr3[i10] = ((Float) arrayList2.get(i10)).floatValue();
                            }
                            fArr = fArr3;
                            iArr = iArr3;
                        }
                        list.add(new bxl(iArr2[0], iArr2[1], h, iArr2[2], iArr2[3], fArr2[0], fArr2[1], fArr2[2], iArr2[4], fArr2[3], iArr2[5], iArr2[6], iArr2[7], iArr2[8], fArr2[4], fArr2[5], fArr2[6], iArr2[9], iArr2[10], iArr2[11], iArr2[12] == 1, iArr2[13] == 1, iArr, fArr, iArr2[14] == 1, iArr2[15], iArr2[c2]));
                        return;
                    }
                    bxv.y.j(bsfVar, new bxk(bsfVar, iArr2, fArr2, arrayList, arrayList2));
                    i9++;
                    c = c2;
                    j = j;
                }
                break;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                int i11 = bsfVar.i();
                byj byjVar = new byj();
                if (i11 < 0 || i11 > 22 || i11 > (bsfVar.e() - bsfVar.d()) / 8) {
                    throw new RuntimeException(a.aN(i11, "attempt to allocate an invalid number of attributes: "));
                }
                for (int i12 = 0; i12 < i11; i12++) {
                    int i13 = bsfVar.i();
                    int i14 = i13 >> 10;
                    int i15 = i13 & 63;
                    byi[] byiVarArr = byjVar.a;
                    if (i15 >= 22) {
                        throw new RuntimeException(a.aN(i15, "attempt to read an invalid attribute index: "));
                    }
                    if (i15 != 17) {
                        if (i15 == 18) {
                            i15 = 18;
                        }
                        if (i14 != 1) {
                            byiVarArr[i15].b = new bwl(bsfVar.b());
                        } else if (i14 == 0) {
                            int i16 = bsfVar.i();
                            if (i15 != 14) {
                                if (i15 == 15) {
                                    i15 = 15;
                                }
                                byiVarArr[i15].d = i16;
                            }
                            if (bsfVar instanceof bzh) {
                                i16 = ((bzh) bsfVar).g.c(i16);
                            }
                            byiVarArr[i15].d = i16;
                        }
                    }
                    byiVarArr[16].d = 1;
                    if (i14 != 1) {
                    }
                }
                list.add(byjVar);
                return;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                list.add(new byx(bsfVar.i(), bsfVar.b(), bsfVar.b(), bsfVar.b()));
                return;
            case 15:
                list.add(new bsm(bsfVar.c(), bsfVar.h(), bsfVar.b(), bsfVar.b(), bsfVar.b(), bsfVar.b(), bsfVar.h()));
                return;
            case 16:
                list.add(new byq(bsfVar.i(), bsfVar.i(), bsfVar.a(), bsfVar.a(), bsfVar.a(), bsfVar.a()));
                return;
            case 17:
                list.add(new byu());
                return;
            case 18:
                list.add(new byh());
                return;
            case 19:
                list.add(new bws());
                return;
            default:
                list.add(new byw());
                return;
        }
    }
}
