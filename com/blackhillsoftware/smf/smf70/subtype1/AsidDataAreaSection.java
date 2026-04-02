/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf70.subtype1;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class AsidDataAreaSection
extends SmfData {
    private AsidDataAreaSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int smf70rmn() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public int smf70rmm() {
        return Util.ConvertUnsignedBinary2(this.data, 2);
    }

    public long smf70rtt() {
        return Util.ConvertUnsignedBinary4(this.data, 4);
    }

    public long smf70r00() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public long smf70r01() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public long smf70r02() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public long smf70r03() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public long smf70r04() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public long smf70r05() {
        return Util.ConvertUnsignedBinary4(this.data, 28);
    }

    public long smf70r06() {
        return Util.ConvertUnsignedBinary4(this.data, 32);
    }

    public long smf70r07() {
        return Util.ConvertUnsignedBinary4(this.data, 36);
    }

    public long smf70r08() {
        return Util.ConvertUnsignedBinary4(this.data, 40);
    }

    public long smf70r09() {
        return Util.ConvertUnsignedBinary4(this.data, 44);
    }

    public long smf70r10() {
        return Util.ConvertUnsignedBinary4(this.data, 48);
    }

    public long smf70r11() {
        return Util.ConvertUnsignedBinary4(this.data, 52);
    }

    public long smf70r12() {
        return Util.ConvertUnsignedBinary4(this.data, 56);
    }

    public long smf70r13() {
        return Util.ConvertUnsignedBinary4(this.data, 60);
    }

    public long smf70r14() {
        return Util.ConvertUnsignedBinary4(this.data, 64);
    }

    public long smf70r15() {
        return Util.ConvertUnsignedBinary4(this.data, 68);
    }

    public int smf70imn() {
        return Util.ConvertUnsignedBinary2(this.data, 72);
    }

    public int smf70imm() {
        return Util.ConvertUnsignedBinary2(this.data, 74);
    }

    public long smf70itt() {
        return Util.ConvertUnsignedBinary4(this.data, 76);
    }

    public long smf70i00() {
        return Util.ConvertUnsignedBinary4(this.data, 80);
    }

    public long smf70i01() {
        return Util.ConvertUnsignedBinary4(this.data, 84);
    }

    public long smf70i02() {
        return Util.ConvertUnsignedBinary4(this.data, 88);
    }

    public long smf70i03() {
        return Util.ConvertUnsignedBinary4(this.data, 92);
    }

    public long smf70i04() {
        return Util.ConvertUnsignedBinary4(this.data, 96);
    }

    public long smf70i05() {
        return Util.ConvertUnsignedBinary4(this.data, 100);
    }

    public long smf70i06() {
        return Util.ConvertUnsignedBinary4(this.data, 104);
    }

    public long smf70i07() {
        return Util.ConvertUnsignedBinary4(this.data, 108);
    }

    public long smf70i08() {
        return Util.ConvertUnsignedBinary4(this.data, 112);
    }

    public long smf70i09() {
        return Util.ConvertUnsignedBinary4(this.data, 116);
    }

    public long smf70i10() {
        return Util.ConvertUnsignedBinary4(this.data, 120);
    }

    public long smf70i11() {
        return Util.ConvertUnsignedBinary4(this.data, 124);
    }

    public int smf70omn() {
        return Util.ConvertUnsignedBinary2(this.data, 128);
    }

    public int smf70omm() {
        return Util.ConvertUnsignedBinary2(this.data, 130);
    }

    public long smf70ott() {
        return Util.ConvertUnsignedBinary4(this.data, 132);
    }

    public long smf70o00() {
        return Util.ConvertUnsignedBinary4(this.data, 136);
    }

    public long smf70o01() {
        return Util.ConvertUnsignedBinary4(this.data, 140);
    }

    public long smf70o02() {
        return Util.ConvertUnsignedBinary4(this.data, 144);
    }

    public long smf70o03() {
        return Util.ConvertUnsignedBinary4(this.data, 148);
    }

    public long smf70o04() {
        return Util.ConvertUnsignedBinary4(this.data, 152);
    }

    public long smf70o05() {
        return Util.ConvertUnsignedBinary4(this.data, 156);
    }

    public long smf70o06() {
        return Util.ConvertUnsignedBinary4(this.data, 160);
    }

    public long smf70o07() {
        return Util.ConvertUnsignedBinary4(this.data, 164);
    }

    public long smf70o08() {
        return Util.ConvertUnsignedBinary4(this.data, 168);
    }

    public long smf70o09() {
        return Util.ConvertUnsignedBinary4(this.data, 172);
    }

    public long smf70o10() {
        return Util.ConvertUnsignedBinary4(this.data, 176);
    }

    public long smf70o11() {
        return Util.ConvertUnsignedBinary4(this.data, 180);
    }

    public int smf70wmn() {
        return Util.ConvertUnsignedBinary2(this.data, 184);
    }

    public int smf70wmm() {
        return Util.ConvertUnsignedBinary2(this.data, 186);
    }

    public long smf70wtt() {
        return Util.ConvertUnsignedBinary4(this.data, 188);
    }

    public long smf70w00() {
        return Util.ConvertUnsignedBinary4(this.data, 192);
    }

    public long smf70w01() {
        return Util.ConvertUnsignedBinary4(this.data, 196);
    }

    public long smf70w02() {
        return Util.ConvertUnsignedBinary4(this.data, 200);
    }

    public long smf70w03() {
        return Util.ConvertUnsignedBinary4(this.data, 204);
    }

    public long smf70w04() {
        return Util.ConvertUnsignedBinary4(this.data, 208);
    }

    public long smf70w05() {
        return Util.ConvertUnsignedBinary4(this.data, 212);
    }

    public long smf70w06() {
        return Util.ConvertUnsignedBinary4(this.data, 216);
    }

    public long smf70w07() {
        return Util.ConvertUnsignedBinary4(this.data, 220);
    }

    public long smf70w08() {
        return Util.ConvertUnsignedBinary4(this.data, 224);
    }

    public long smf70w09() {
        return Util.ConvertUnsignedBinary4(this.data, 228);
    }

    public long smf70w10() {
        return Util.ConvertUnsignedBinary4(this.data, 232);
    }

    public long smf70w11() {
        return Util.ConvertUnsignedBinary4(this.data, 236);
    }

    public int smf70bmn() {
        return Util.ConvertUnsignedBinary2(this.data, 240);
    }

    public int smf70bmm() {
        return Util.ConvertUnsignedBinary2(this.data, 242);
    }

    public long smf70btt() {
        return Util.ConvertUnsignedBinary4(this.data, 244);
    }

    public long smf70b00() {
        return Util.ConvertUnsignedBinary4(this.data, 248);
    }

    public long smf70b01() {
        return Util.ConvertUnsignedBinary4(this.data, 252);
    }

    public long smf70b02() {
        return Util.ConvertUnsignedBinary4(this.data, 256);
    }

    public long smf70b03() {
        return Util.ConvertUnsignedBinary4(this.data, 260);
    }

    public long smf70b04() {
        return Util.ConvertUnsignedBinary4(this.data, 264);
    }

    public long smf70b05() {
        return Util.ConvertUnsignedBinary4(this.data, 268);
    }

    public long smf70b06() {
        return Util.ConvertUnsignedBinary4(this.data, 272);
    }

    public long smf70b07() {
        return Util.ConvertUnsignedBinary4(this.data, 276);
    }

    public long smf70b08() {
        return Util.ConvertUnsignedBinary4(this.data, 280);
    }

    public long smf70b09() {
        return Util.ConvertUnsignedBinary4(this.data, 284);
    }

    public long smf70b10() {
        return Util.ConvertUnsignedBinary4(this.data, 288);
    }

    public long smf70b11() {
        return Util.ConvertUnsignedBinary4(this.data, 292);
    }

    public int smf70smn() {
        return Util.ConvertUnsignedBinary2(this.data, 296);
    }

    public int smf70smm() {
        return Util.ConvertUnsignedBinary2(this.data, 298);
    }

    public long smf70stt() {
        return Util.ConvertUnsignedBinary4(this.data, 300);
    }

    public long smf70s00() {
        return Util.ConvertUnsignedBinary4(this.data, 304);
    }

    public long smf70s01() {
        return Util.ConvertUnsignedBinary4(this.data, 308);
    }

    public long smf70s02() {
        return Util.ConvertUnsignedBinary4(this.data, 312);
    }

    public long smf70s03() {
        return Util.ConvertUnsignedBinary4(this.data, 316);
    }

    public long smf70s04() {
        return Util.ConvertUnsignedBinary4(this.data, 320);
    }

    public long smf70s05() {
        return Util.ConvertUnsignedBinary4(this.data, 324);
    }

    public long smf70s06() {
        return Util.ConvertUnsignedBinary4(this.data, 328);
    }

    public long smf70s07() {
        return Util.ConvertUnsignedBinary4(this.data, 332);
    }

    public long smf70s08() {
        return Util.ConvertUnsignedBinary4(this.data, 336);
    }

    public long smf70s09() {
        return Util.ConvertUnsignedBinary4(this.data, 340);
    }

    public long smf70s10() {
        return Util.ConvertUnsignedBinary4(this.data, 344);
    }

    public long smf70s11() {
        return Util.ConvertUnsignedBinary4(this.data, 348);
    }

    public int smf70tmn() {
        return Util.ConvertUnsignedBinary2(this.data, 352);
    }

    public int smf70tmm() {
        return Util.ConvertUnsignedBinary2(this.data, 354);
    }

    public long smf70ttt() {
        return Util.ConvertUnsignedBinary4(this.data, 356);
    }

    public long smf70t00() {
        return Util.ConvertUnsignedBinary4(this.data, 360);
    }

    public long smf70t01() {
        return Util.ConvertUnsignedBinary4(this.data, 364);
    }

    public long smf70t02() {
        return Util.ConvertUnsignedBinary4(this.data, 368);
    }

    public long smf70t03() {
        return Util.ConvertUnsignedBinary4(this.data, 372);
    }

    public long smf70t04() {
        return Util.ConvertUnsignedBinary4(this.data, 376);
    }

    public long smf70t05() {
        return Util.ConvertUnsignedBinary4(this.data, 380);
    }

    public long smf70t06() {
        return Util.ConvertUnsignedBinary4(this.data, 384);
    }

    public long smf70t07() {
        return Util.ConvertUnsignedBinary4(this.data, 388);
    }

    public long smf70t08() {
        return Util.ConvertUnsignedBinary4(this.data, 392);
    }

    public long smf70t09() {
        return Util.ConvertUnsignedBinary4(this.data, 396);
    }

    public long smf70t10() {
        return Util.ConvertUnsignedBinary4(this.data, 400);
    }

    public long smf70t11() {
        return Util.ConvertUnsignedBinary4(this.data, 404);
    }

    public int smf70lmn() {
        return Util.ConvertUnsignedBinary2(this.data, 408);
    }

    public int smf70lmm() {
        return Util.ConvertUnsignedBinary2(this.data, 410);
    }

    public long smf70ltt() {
        return Util.ConvertUnsignedBinary4(this.data, 412);
    }

    public long smf70l00() {
        return Util.ConvertUnsignedBinary4(this.data, 416);
    }

    public long smf70l01() {
        return Util.ConvertUnsignedBinary4(this.data, 420);
    }

    public long smf70l02() {
        return Util.ConvertUnsignedBinary4(this.data, 424);
    }

    public long smf70l03() {
        return Util.ConvertUnsignedBinary4(this.data, 428);
    }

    public long smf70l04() {
        return Util.ConvertUnsignedBinary4(this.data, 432);
    }

    public long smf70l05() {
        return Util.ConvertUnsignedBinary4(this.data, 436);
    }

    public long smf70l06() {
        return Util.ConvertUnsignedBinary4(this.data, 440);
    }

    public long smf70l07() {
        return Util.ConvertUnsignedBinary4(this.data, 444);
    }

    public long smf70l08() {
        return Util.ConvertUnsignedBinary4(this.data, 448);
    }

    public long smf70l09() {
        return Util.ConvertUnsignedBinary4(this.data, 452);
    }

    public long smf70l10() {
        return Util.ConvertUnsignedBinary4(this.data, 456);
    }

    public long smf70l11() {
        return Util.ConvertUnsignedBinary4(this.data, 460);
    }

    public int smf70amn() {
        return Util.ConvertUnsignedBinary2(this.data, 464);
    }

    public int smf70amm() {
        return Util.ConvertUnsignedBinary2(this.data, 466);
    }

    public long smf70att() {
        return Util.ConvertUnsignedBinary4(this.data, 468);
    }

    public long smf70a00() {
        return Util.ConvertUnsignedBinary4(this.data, 472);
    }

    public long smf70a01() {
        return Util.ConvertUnsignedBinary4(this.data, 476);
    }

    public long smf70a02() {
        return Util.ConvertUnsignedBinary4(this.data, 480);
    }

    public long smf70a03() {
        return Util.ConvertUnsignedBinary4(this.data, 484);
    }

    public long smf70a04() {
        return Util.ConvertUnsignedBinary4(this.data, 488);
    }

    public long smf70a05() {
        return Util.ConvertUnsignedBinary4(this.data, 492);
    }

    public long smf70a06() {
        return Util.ConvertUnsignedBinary4(this.data, 496);
    }

    public long smf70a07() {
        return Util.ConvertUnsignedBinary4(this.data, 500);
    }

    public long smf70a08() {
        return Util.ConvertUnsignedBinary4(this.data, 504);
    }

    public long smf70a09() {
        return Util.ConvertUnsignedBinary4(this.data, 508);
    }

    public long smf70a10() {
        return Util.ConvertUnsignedBinary4(this.data, 512);
    }

    public long smf70a11() {
        return Util.ConvertUnsignedBinary4(this.data, 516);
    }

    public int smf70pmn() {
        return Util.ConvertUnsignedBinary2(this.data, 520);
    }

    public int smf70pmm() {
        return Util.ConvertUnsignedBinary2(this.data, 522);
    }

    public long smf70ptt() {
        return Util.ConvertUnsignedBinary4(this.data, 524);
    }

    public long smf70p00() {
        return Util.ConvertUnsignedBinary4(this.data, 528);
    }

    public long smf70p01() {
        return Util.ConvertUnsignedBinary4(this.data, 532);
    }

    public long smf70p02() {
        return Util.ConvertUnsignedBinary4(this.data, 536);
    }

    public long smf70p03() {
        return Util.ConvertUnsignedBinary4(this.data, 540);
    }

    public long smf70p04() {
        return Util.ConvertUnsignedBinary4(this.data, 544);
    }

    public long smf70p05() {
        return Util.ConvertUnsignedBinary4(this.data, 548);
    }

    public long smf70p06() {
        return Util.ConvertUnsignedBinary4(this.data, 552);
    }

    public long smf70p07() {
        return Util.ConvertUnsignedBinary4(this.data, 556);
    }

    public long smf70p08() {
        return Util.ConvertUnsignedBinary4(this.data, 560);
    }

    public long smf70p09() {
        return Util.ConvertUnsignedBinary4(this.data, 564);
    }

    public long smf70p10() {
        return Util.ConvertUnsignedBinary4(this.data, 568);
    }

    public long smf70p11() {
        return Util.ConvertUnsignedBinary4(this.data, 572);
    }

    public int smf70xmn() {
        return Util.ConvertUnsignedBinary2(this.data, 576);
    }

    public int smf70xmm() {
        return Util.ConvertUnsignedBinary2(this.data, 578);
    }

    public long smf70xtt() {
        return Util.ConvertUnsignedBinary4(this.data, 580);
    }

    public long smf70x00() {
        return Util.ConvertUnsignedBinary4(this.data, 584);
    }

    public long smf70x01() {
        return Util.ConvertUnsignedBinary4(this.data, 588);
    }

    public long smf70x02() {
        return Util.ConvertUnsignedBinary4(this.data, 592);
    }

    public long smf70x03() {
        return Util.ConvertUnsignedBinary4(this.data, 596);
    }

    public long smf70x04() {
        return Util.ConvertUnsignedBinary4(this.data, 600);
    }

    public long smf70x05() {
        return Util.ConvertUnsignedBinary4(this.data, 604);
    }

    public long smf70x06() {
        return Util.ConvertUnsignedBinary4(this.data, 608);
    }

    public long smf70x07() {
        return Util.ConvertUnsignedBinary4(this.data, 612);
    }

    public long smf70x08() {
        return Util.ConvertUnsignedBinary4(this.data, 616);
    }

    public long smf70x09() {
        return Util.ConvertUnsignedBinary4(this.data, 620);
    }

    public long smf70x10() {
        return Util.ConvertUnsignedBinary4(this.data, 624);
    }

    public long smf70x11() {
        return Util.ConvertUnsignedBinary4(this.data, 628);
    }

    public long smf70q00() {
        return Util.ConvertUnsignedBinary4(this.data, 632);
    }

    public long smf70q01() {
        return Util.ConvertUnsignedBinary4(this.data, 636);
    }

    public long smf70q02() {
        return Util.ConvertUnsignedBinary4(this.data, 640);
    }

    public long smf70q03() {
        return Util.ConvertUnsignedBinary4(this.data, 644);
    }

    public long smf70q04() {
        return Util.ConvertUnsignedBinary4(this.data, 648);
    }

    public long smf70q05() {
        return Util.ConvertUnsignedBinary4(this.data, 652);
    }

    public long smf70q06() {
        return Util.ConvertUnsignedBinary4(this.data, 656);
    }

    public long smf70q07() {
        return Util.ConvertUnsignedBinary4(this.data, 660);
    }

    public long smf70q08() {
        return Util.ConvertUnsignedBinary4(this.data, 664);
    }

    public long smf70q09() {
        return Util.ConvertUnsignedBinary4(this.data, 668);
    }

    public long smf70q10() {
        return Util.ConvertUnsignedBinary4(this.data, 672);
    }

    public long smf70q11() {
        return Util.ConvertUnsignedBinary4(this.data, 676);
    }

    public long smf70q12() {
        return Util.ConvertUnsignedBinary4(this.data, 680);
    }

    public long smf70srm() {
        return Util.ConvertUnsignedBinary4(this.data, 684);
    }

    public long smf70cmn() {
        return Util.ConvertUnsignedBinary4(this.data, 688);
    }

    public long smf70cmm() {
        return Util.ConvertUnsignedBinary4(this.data, 692);
    }

    public long smf70ctt() {
        return Util.ConvertUnsignedBinary4(this.data, 696);
    }

    public long smf70dmn() {
        return Util.ConvertUnsignedBinary4(this.data, 700);
    }

    public long smf70dmm() {
        return Util.ConvertUnsignedBinary4(this.data, 704);
    }

    public long smf70dtt() {
        return Util.ConvertUnsignedBinary4(this.data, 708);
    }

    public long smf70emn() {
        return Util.ConvertUnsignedBinary4(this.data, 712);
    }

    public long smf70emm() {
        return Util.ConvertUnsignedBinary4(this.data, 716);
    }

    public long smf70ett() {
        return Util.ConvertUnsignedBinary4(this.data, 720);
    }

    public long smf70u00() {
        return Util.ConvertUnsignedBinary4(this.data, 724);
    }

    public long smf70u01() {
        return Util.ConvertUnsignedBinary4(this.data, 728);
    }

    public long smf70u02() {
        return Util.ConvertUnsignedBinary4(this.data, 732);
    }

    public long smf70u03() {
        return Util.ConvertUnsignedBinary4(this.data, 736);
    }

    public long smf70u04() {
        return Util.ConvertUnsignedBinary4(this.data, 740);
    }

    public long smf70u05() {
        return Util.ConvertUnsignedBinary4(this.data, 744);
    }

    public long smf70u06() {
        return Util.ConvertUnsignedBinary4(this.data, 748);
    }

    public long smf70u07() {
        return Util.ConvertUnsignedBinary4(this.data, 752);
    }

    public long smf70u08() {
        return Util.ConvertUnsignedBinary4(this.data, 756);
    }

    public long smf70u09() {
        return Util.ConvertUnsignedBinary4(this.data, 760);
    }

    public long smf70u10() {
        return Util.ConvertUnsignedBinary4(this.data, 764);
    }

    public long smf70u11() {
        return Util.ConvertUnsignedBinary4(this.data, 768);
    }

    public long smf70u12() {
        return Util.ConvertUnsignedBinary4(this.data, 772);
    }

    public long smf70u13() {
        return Util.ConvertUnsignedBinary4(this.data, 776);
    }

    public long smf70u14() {
        return Util.ConvertUnsignedBinary4(this.data, 780);
    }

    public long smf70u15() {
        return Util.ConvertUnsignedBinary4(this.data, 784);
    }

    public static AsidDataAreaSection create(byte[] Data2, int offset, int length) {
        return new AsidDataAreaSection(Data2, offset, length);
    }

    static enum Field {
        smf70rmn(0, 2),
        smf70rmm(2, 2),
        smf70rtt(4, 4),
        smf70r00(8, 4),
        smf70r01(12, 4),
        smf70r02(16, 4),
        smf70r03(20, 4),
        smf70r04(24, 4),
        smf70r05(28, 4),
        smf70r06(32, 4),
        smf70r07(36, 4),
        smf70r08(40, 4),
        smf70r09(44, 4),
        smf70r10(48, 4),
        smf70r11(52, 4),
        smf70r12(56, 4),
        smf70r13(60, 4),
        smf70r14(64, 4),
        smf70r15(68, 4),
        smf70imn(72, 2),
        smf70imm(74, 2),
        smf70itt(76, 4),
        smf70i00(80, 4),
        smf70i01(84, 4),
        smf70i02(88, 4),
        smf70i03(92, 4),
        smf70i04(96, 4),
        smf70i05(100, 4),
        smf70i06(104, 4),
        smf70i07(108, 4),
        smf70i08(112, 4),
        smf70i09(116, 4),
        smf70i10(120, 4),
        smf70i11(124, 4),
        smf70omn(128, 2),
        smf70omm(130, 2),
        smf70ott(132, 4),
        smf70o00(136, 4),
        smf70o01(140, 4),
        smf70o02(144, 4),
        smf70o03(148, 4),
        smf70o04(152, 4),
        smf70o05(156, 4),
        smf70o06(160, 4),
        smf70o07(164, 4),
        smf70o08(168, 4),
        smf70o09(172, 4),
        smf70o10(176, 4),
        smf70o11(180, 4),
        smf70wmn(184, 2),
        smf70wmm(186, 2),
        smf70wtt(188, 4),
        smf70w00(192, 4),
        smf70w01(196, 4),
        smf70w02(200, 4),
        smf70w03(204, 4),
        smf70w04(208, 4),
        smf70w05(212, 4),
        smf70w06(216, 4),
        smf70w07(220, 4),
        smf70w08(224, 4),
        smf70w09(228, 4),
        smf70w10(232, 4),
        smf70w11(236, 4),
        smf70bmn(240, 2),
        smf70bmm(242, 2),
        smf70btt(244, 4),
        smf70b00(248, 4),
        smf70b01(252, 4),
        smf70b02(256, 4),
        smf70b03(260, 4),
        smf70b04(264, 4),
        smf70b05(268, 4),
        smf70b06(272, 4),
        smf70b07(276, 4),
        smf70b08(280, 4),
        smf70b09(284, 4),
        smf70b10(288, 4),
        smf70b11(292, 4),
        smf70smn(296, 2),
        smf70smm(298, 2),
        smf70stt(300, 4),
        smf70s00(304, 4),
        smf70s01(308, 4),
        smf70s02(312, 4),
        smf70s03(316, 4),
        smf70s04(320, 4),
        smf70s05(324, 4),
        smf70s06(328, 4),
        smf70s07(332, 4),
        smf70s08(336, 4),
        smf70s09(340, 4),
        smf70s10(344, 4),
        smf70s11(348, 4),
        smf70tmn(352, 2),
        smf70tmm(354, 2),
        smf70ttt(356, 4),
        smf70t00(360, 4),
        smf70t01(364, 4),
        smf70t02(368, 4),
        smf70t03(372, 4),
        smf70t04(376, 4),
        smf70t05(380, 4),
        smf70t06(384, 4),
        smf70t07(388, 4),
        smf70t08(392, 4),
        smf70t09(396, 4),
        smf70t10(400, 4),
        smf70t11(404, 4),
        smf70lmn(408, 2),
        smf70lmm(410, 2),
        smf70ltt(412, 4),
        smf70l00(416, 4),
        smf70l01(420, 4),
        smf70l02(424, 4),
        smf70l03(428, 4),
        smf70l04(432, 4),
        smf70l05(436, 4),
        smf70l06(440, 4),
        smf70l07(444, 4),
        smf70l08(448, 4),
        smf70l09(452, 4),
        smf70l10(456, 4),
        smf70l11(460, 4),
        smf70amn(464, 2),
        smf70amm(466, 2),
        smf70att(468, 4),
        smf70a00(472, 4),
        smf70a01(476, 4),
        smf70a02(480, 4),
        smf70a03(484, 4),
        smf70a04(488, 4),
        smf70a05(492, 4),
        smf70a06(496, 4),
        smf70a07(500, 4),
        smf70a08(504, 4),
        smf70a09(508, 4),
        smf70a10(512, 4),
        smf70a11(516, 4),
        smf70pmn(520, 2),
        smf70pmm(522, 2),
        smf70ptt(524, 4),
        smf70p00(528, 4),
        smf70p01(532, 4),
        smf70p02(536, 4),
        smf70p03(540, 4),
        smf70p04(544, 4),
        smf70p05(548, 4),
        smf70p06(552, 4),
        smf70p07(556, 4),
        smf70p08(560, 4),
        smf70p09(564, 4),
        smf70p10(568, 4),
        smf70p11(572, 4),
        smf70xmn(576, 2),
        smf70xmm(578, 2),
        smf70xtt(580, 4),
        smf70x00(584, 4),
        smf70x01(588, 4),
        smf70x02(592, 4),
        smf70x03(596, 4),
        smf70x04(600, 4),
        smf70x05(604, 4),
        smf70x06(608, 4),
        smf70x07(612, 4),
        smf70x08(616, 4),
        smf70x09(620, 4),
        smf70x10(624, 4),
        smf70x11(628, 4),
        smf70q00(632, 4),
        smf70q01(636, 4),
        smf70q02(640, 4),
        smf70q03(644, 4),
        smf70q04(648, 4),
        smf70q05(652, 4),
        smf70q06(656, 4),
        smf70q07(660, 4),
        smf70q08(664, 4),
        smf70q09(668, 4),
        smf70q10(672, 4),
        smf70q11(676, 4),
        smf70q12(680, 4),
        smf70srm(684, 4),
        smf70cmn(688, 4),
        smf70cmm(692, 4),
        smf70ctt(696, 4),
        smf70dmn(700, 4),
        smf70dmm(704, 4),
        smf70dtt(708, 4),
        smf70emn(712, 4),
        smf70emm(716, 4),
        smf70ett(720, 4),
        smf70u00(724, 4),
        smf70u01(728, 4),
        smf70u02(732, 4),
        smf70u03(736, 4),
        smf70u04(740, 4),
        smf70u05(744, 4),
        smf70u06(748, 4),
        smf70u07(752, 4),
        smf70u08(756, 4),
        smf70u09(760, 4),
        smf70u10(764, 4),
        smf70u11(768, 4),
        smf70u12(772, 4),
        smf70u13(776, 4),
        smf70u14(780, 4),
        smf70u15(784, 4);

        private final int offset;
        private final int length;

        private Field(int offset, int length) {
            this.offset = offset;
            this.length = length;
        }

        private Field() {
            this.offset = 0;
            this.length = 0;
        }

        int offset() {
            return this.offset;
        }

        int length() {
            return this.length;
        }
    }
}

