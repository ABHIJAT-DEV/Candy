package defpackage;

import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class brx {
    static HashMap a;
    static dkd b;
    static dkd c;
    static dkd d;
    static dkd e;
    static dkd f;
    static dkd g;
    static dkd h;
    static dkd i;
    private static final Object j = new Object();

    public static dkd a(int i2) {
        synchronized (j) {
            if (i2 <= 6) {
                dkd dkdVar = b;
                if (dkdVar == null) {
                    dkdVar = c();
                    b = dkdVar;
                }
                return dkdVar;
            }
            if (i == null) {
                dkd dkdVar2 = new dkd(null);
                i = dkdVar2;
                d(dkdVar2);
                int i3 = 4;
                i.f(185, new brr(i3));
                int i4 = 2;
                i.f(186, new brp(i4));
                i.f(187, new brq(19));
                int i5 = 10;
                i.f(188, new brr(i5));
                int i6 = 13;
                i.f(181, new brr(i6));
                int i7 = 15;
                i.f(182, new brr(i7));
                int i8 = 16;
                i.f(183, new brr(i8));
                int i9 = 17;
                i.f(49, new brr(i9));
                int i10 = 18;
                i.f(184, new brr(i10));
                int i11 = 1;
                i.f(45, new brn(i11));
                i.f(189, new brr(14));
                i.f(190, new brt(i3));
                i.f(191, new brt(i7));
                int i12 = 5;
                i.f(192, new bru(i12));
                i.f(193, new bru(i7));
                i.f(194, new brw(i12));
                i.f(197, new brw(i8));
                int i13 = 11;
                i.f(198, new brn(i13));
                int i14 = 0;
                i.f(241, new bro(i14));
                int i15 = 12;
                i.f(239, new bro(i15));
                i.f(242, new brp(i6));
                int i16 = 3;
                i.f(199, new brq(i16));
                i.f(196, new brq(i5));
                i.f(237, new brq(i13));
                i.f(238, new brq(i15));
                i.f(240, new brq(i6));
                i.f(83, new brq(i7));
                i.f(243, new brq(i8));
                i.f(142, new brq(i9));
                i.f(245, new brq(i10));
                i.f(246, new brq(20));
                i.f(247, new brr(i11));
                i.f(248, new brr(i14));
                i.f(249, new brr(i4));
                i.f(244, new brr(i16));
                i.f(93, new brr(5));
                i.f(169, new brr(6));
                i.f(206, new brr(7));
                i.f(141, new brr(8));
                i.f(100, new brr(9));
                i.f(104, new brs());
                i.f(105, new brr(i13));
                i.f(106, new brr(i15));
                i.f(65, new brq(14));
            }
            return i;
        }
    }

    public static dkd b(int i2, int i3) {
        int i4;
        synchronized (j) {
            if (i2 <= 6) {
                dkd dkdVar = b;
                if (dkdVar == null) {
                    dkdVar = c();
                    b = dkdVar;
                }
                return dkdVar;
            }
            HashMap hashMap = a;
            if (hashMap == null || !hashMap.containsKey(Integer.valueOf(i3))) {
                HashMap hashMap2 = a;
                dkd dkdVar2 = new dkd(null);
                d(dkdVar2);
                int i5 = 19;
                if (i3 != 0) {
                    ArrayList arrayList = new ArrayList();
                    if ((i3 & 512) != 0) {
                        dkd dkdVar3 = new dkd(null);
                        if (c == null) {
                            dkd dkdVar4 = new dkd(null);
                            c = dkdVar4;
                            e(dkdVar4, 181, 182, 183, 49, 184, 45, 189, 190, 191, 192, 193, 194, 197, 198, 241, 239, 242, 199, 196, 237);
                        }
                        dkdVar3.g(c);
                        if ((i3 & 1) != 0) {
                            if (d == null) {
                                dkd dkdVar5 = new dkd(null);
                                d = dkdVar5;
                                e(dkdVar5, 238, 240, 83, 243, 142, 245, 246, 247, 248, 249, 244, 93, 169, 206, 141, 100, 104, 105, 106);
                            }
                            dkdVar3.g(d);
                        }
                        if ((i3 & 2) != 0) {
                            if (e == null) {
                                dkd dkdVar6 = new dkd(null);
                                e = dkdVar6;
                                dkdVar6.f(65, new brq(14));
                            }
                            dkdVar3.g(e);
                        }
                        arrayList.add(dkdVar3);
                    }
                    if ((i3 & 256) != 0) {
                        dkd dkdVar7 = new dkd(null);
                        if (f == null) {
                            dkd dkdVar8 = new dkd(null);
                            f = dkdVar8;
                            e(dkdVar8, 181, 182, 183, 49, 184, 190, 191, 192, 193, 194, 197, 198, 241, 239, 242, 199, 196, 237);
                        }
                        dkdVar7.g(f);
                        if ((i3 & 1) != 0) {
                            if (g == null) {
                                dkd dkdVar9 = new dkd(null);
                                g = dkdVar9;
                                e(dkdVar9, 238, 240, 83, 243, 142, 245, 246, 247, 248, 249, 244, 169, 206, 141, 104, 105, 106);
                            }
                            dkdVar7.g(g);
                        }
                        if ((i3 & 2) != 0) {
                            if (h == null) {
                                dkd dkdVar10 = new dkd(null);
                                h = dkdVar10;
                                dkdVar10.f(65, new brq(14));
                            }
                            dkdVar7.g(h);
                        }
                        arrayList.add(dkdVar7);
                    }
                    if (arrayList.size() == 1) {
                        dkdVar2.g((dkd) arrayList.get(0));
                    } else {
                        HashMap hashMap3 = new HashMap();
                        int size = arrayList.size();
                        int i6 = 0;
                        while (i6 < size) {
                            dkd dkdVar11 = (dkd) arrayList.get(i6);
                            int i7 = 0;
                            while (true) {
                                i4 = i6 + 1;
                                if (i7 < 255) {
                                    if (((bri) dkdVar11.d(i7)) != null) {
                                        Integer valueOf = Integer.valueOf(i7);
                                        hashMap3.put(valueOf, Integer.valueOf((hashMap3.containsKey(valueOf) ? ((Integer) hashMap3.get(valueOf)).intValue() : 0) + 1));
                                    }
                                    i7++;
                                }
                            }
                            i6 = i4;
                        }
                        if (!hashMap3.isEmpty()) {
                            int size2 = arrayList.size();
                            dkd dkdVar12 = (dkd) arrayList.get(0);
                            for (Integer num : hashMap3.keySet()) {
                                if (((Integer) hashMap3.get(num)).intValue() == size2) {
                                    dkdVar2.f(num.intValue(), (bri) dkdVar12.d(num.intValue()));
                                }
                            }
                        }
                    }
                }
                dkdVar2.f(185, new brr(4));
                dkdVar2.f(186, new brp(2));
                dkdVar2.f(187, new brq(i5));
                dkdVar2.f(188, new brr(10));
                if (hashMap2 != null) {
                    hashMap2.put(Integer.valueOf(i3), dkdVar2);
                } else {
                    hashMap2 = new HashMap();
                    hashMap2.put(Integer.valueOf(i3), dkdVar2);
                }
                a = hashMap2;
            }
            return (dkd) a.get(Integer.valueOf(i3));
        }
    }

    private static dkd c() {
        dkd dkdVar = new dkd(null);
        d(dkdVar);
        dkdVar.f(45, new brn(1));
        dkdVar.f(65, new brq(14));
        return dkdVar;
    }

    private static void d(dkd dkdVar) {
        int i2 = 19;
        int i3 = 0;
        dkdVar.f(0, new brr(i2));
        int i4 = 13;
        dkdVar.f(66, new bru(i4));
        int i5 = 3;
        dkdVar.f(101, new brw(i5));
        int i6 = 15;
        dkdVar.f(167, new brw(i6));
        int i7 = 12;
        dkdVar.f(102, new brn(i7));
        dkdVar.f(63, new bro(i5));
        dkdVar.f(64, new bro(i6));
        int i8 = 6;
        dkdVar.f(103, new brp(i8));
        int i9 = 18;
        dkdVar.f(52, new brp(i9));
        int i10 = 9;
        dkdVar.f(44, new brq(i10));
        int i11 = 10;
        dkdVar.f(46, new brt(i11));
        dkdVar.f(47, new bru(i3));
        int i12 = 4;
        dkdVar.f(56, new bru(i12));
        dkdVar.f(124, new bru(i8));
        int i13 = 7;
        dkdVar.f(42, new bru(i13));
        int i14 = 8;
        dkdVar.f(51, new bru(i14));
        dkdVar.f(53, new bru(i10));
        dkdVar.f(43, new bru(i11));
        int i15 = 11;
        dkdVar.f(48, new bru(i15));
        dkdVar.f(125, new bru(i7));
        int i16 = 14;
        dkdVar.f(123, new bru(i16));
        dkdVar.f(40, new brv());
        dkdVar.f(131, new bru(16));
        dkdVar.f(129, new bru(17));
        dkdVar.f(130, new bru(i9));
        dkdVar.f(126, new bru(i2));
        dkdVar.f(128, new bru(20));
        dkdVar.f(127, new brw(1));
        dkdVar.f(38, new brw(i3));
        int i17 = 2;
        dkdVar.f(39, new brw(i17));
        dkdVar.f(80, new brw(i12));
        dkdVar.f(81, new brw(i8));
        dkdVar.f(133, new brw(i13));
        dkdVar.f(134, new brw(i14));
        dkdVar.f(135, new brw(i10));
        dkdVar.f(136, new brw(i11));
        dkdVar.f(137, new brw(i15));
        dkdVar.f(138, new brw(i7));
        dkdVar.f(140, new brw(i4));
        dkdVar.f(144, new brw(i16));
        dkdVar.f(143, new brn(i3));
        dkdVar.f(145, new brn(i17));
        dkdVar.f(146, new brn(3));
        dkdVar.f(147, new brn(i12));
        int i18 = 5;
        dkdVar.f(148, new brn(i18));
        dkdVar.f(149, new brn(i8));
        dkdVar.f(151, new brn(i13));
        dkdVar.f(153, new brn(i14));
        dkdVar.f(215, new brn(i10));
        dkdVar.f(2, new brn(i11));
        dkdVar.f(14, new brn(i4));
        dkdVar.f(16, new brn(i16));
        dkdVar.f(67, new brn(15));
        dkdVar.f(231, new brn(16));
        dkdVar.f(232, new brn(17));
        dkdVar.f(235, new brn(i9));
        dkdVar.f(58, new brn(19));
        dkdVar.f(55, new brn(20));
        dkdVar.f(107, new bro(1));
        dkdVar.f(54, new bro(i17));
        dkdVar.f(108, new bro(i12));
        dkdVar.f(59, new bro(i18));
        dkdVar.f(219, new bro(i8));
        dkdVar.f(220, new bro(i13));
        dkdVar.f(225, new bro(i14));
        dkdVar.f(211, new bro(i10));
        dkdVar.f(221, new bro(i11));
        dkdVar.f(223, new bro(i15));
        dkdVar.f(224, new bro(i4));
        dkdVar.f(226, new bro(i16));
        dkdVar.f(228, new bro(16));
        dkdVar.f(229, new bro(17));
        dkdVar.f(174, new bro(i9));
        dkdVar.f(214, new bro(19));
        dkdVar.f(236, new bro(20));
        dkdVar.f(209, new brp(1));
        dkdVar.f(216, new brp(0));
        dkdVar.f(210, new brp(3));
        dkdVar.f(212, new brp(i12));
        dkdVar.f(218, new brp(i18));
        dkdVar.f(213, new brp(i13));
        dkdVar.f(222, new brp(i14));
        dkdVar.f(227, new brp(i10));
        dkdVar.f(200, new brp(i11));
        dkdVar.f(201, new brp(i15));
        dkdVar.f(202, new brp(12));
        dkdVar.f(176, new brp(i16));
        dkdVar.f(204, new brp(15));
        dkdVar.f(233, new brp(16));
        dkdVar.f(203, new brp(17));
        dkdVar.f(230, new brp(19));
        dkdVar.f(205, new brp(20));
        dkdVar.f(207, new brq(1));
        dkdVar.f(208, new brq(0));
        dkdVar.f(234, new brq(i17));
        dkdVar.f(217, new brq(i12));
        dkdVar.f(139, new brq(i18));
        dkdVar.f(150, new brq(i8));
        dkdVar.f(152, new brq(i13));
        dkdVar.f(154, new brq(i14));
        dkdVar.f(155, new brr(20));
        dkdVar.f(156, new brt(1));
        dkdVar.f(157, new brt(0));
        dkdVar.f(158, new brt(i17));
        dkdVar.f(159, new brt(3));
        dkdVar.f(160, new brt(i18));
        dkdVar.f(164, new brt(i8));
        dkdVar.f(165, new brt(i13));
        dkdVar.f(161, new brt(i14));
        dkdVar.f(163, new brt(i10));
        dkdVar.f(166, new brt(i15));
        dkdVar.f(168, new brt(12));
        dkdVar.f(173, new brt(i4));
        dkdVar.f(250, new brt(i16));
        dkdVar.f(171, new brt(16));
        dkdVar.f(170, new brt(17));
        dkdVar.f(172, new brt(i9));
        dkdVar.f(175, new brt(19));
        dkdVar.f(177, new brt(20));
        dkdVar.f(178, new bru(1));
        dkdVar.f(179, new bru(i17));
        dkdVar.f(180, new bru(3));
    }

    private static void e(dkd dkdVar, int... iArr) {
        dkd a2 = a(7);
        if (a2 != null) {
            for (int i2 : iArr) {
                bri briVar = (bri) a2.d(i2);
                if (briVar != null) {
                    dkdVar.f(i2, briVar);
                }
            }
        }
    }
}
