/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.db2.section;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.db2.SmfDb2Record;
import com.blackhillsoftware.smf.internal.Util;

public final class Qvls
extends SmfData {
    public static final int QVLSEND = 260;

    private Qvls(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        super(Data2, offset, length);
    }

    public long qvlslc01() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public long qvlslc02() {
        return Util.ConvertUnsignedBinary4(this.data, 4);
    }

    public long qvlslc03() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public long qvlslc04() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public long qvlslc05() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public long qvlslc06() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public long qvlslc07() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public long qvlslc08() {
        return Util.ConvertUnsignedBinary4(this.data, 28);
    }

    public long qvlslc09() {
        return Util.ConvertUnsignedBinary4(this.data, 32);
    }

    public long qvlslc10() {
        return Util.ConvertUnsignedBinary4(this.data, 36);
    }

    public long qvlslc11() {
        return Util.ConvertUnsignedBinary4(this.data, 40);
    }

    public long qvlslc12() {
        return Util.ConvertUnsignedBinary4(this.data, 44);
    }

    public long qvlslc13() {
        return Util.ConvertUnsignedBinary4(this.data, 48);
    }

    public long qvlslc14() {
        return Util.ConvertUnsignedBinary4(this.data, 52);
    }

    public long qvlslc15() {
        return Util.ConvertUnsignedBinary4(this.data, 56);
    }

    public long qvlslc16() {
        return Util.ConvertUnsignedBinary4(this.data, 60);
    }

    public long qvlslc17() {
        return Util.ConvertUnsignedBinary4(this.data, 64);
    }

    public long qvlslc18() {
        return Util.ConvertUnsignedBinary4(this.data, 68);
    }

    public long qvlslc19() {
        return Util.ConvertUnsignedBinary4(this.data, 72);
    }

    public long qvlslc20() {
        return Util.ConvertUnsignedBinary4(this.data, 76);
    }

    public long qvlslc21() {
        return Util.ConvertUnsignedBinary4(this.data, 80);
    }

    public long qvlslc22() {
        return Util.ConvertUnsignedBinary4(this.data, 84);
    }

    public long qvlslc23() {
        return Util.ConvertUnsignedBinary4(this.data, 88);
    }

    public long qvlslc24() {
        return Util.ConvertUnsignedBinary4(this.data, 92);
    }

    public long qvlslc25() {
        return Util.ConvertUnsignedBinary4(this.data, 96);
    }

    public long qvlslc26() {
        return Util.ConvertUnsignedBinary4(this.data, 100);
    }

    public long qvlslc27() {
        return Util.ConvertUnsignedBinary4(this.data, 104);
    }

    public long qvlslc28() {
        return Util.ConvertUnsignedBinary4(this.data, 108);
    }

    public long qvlslc29() {
        return Util.ConvertUnsignedBinary4(this.data, 112);
    }

    public long qvlslc30() {
        return Util.ConvertUnsignedBinary4(this.data, 116);
    }

    public long qvlslc31() {
        return Util.ConvertUnsignedBinary4(this.data, 120);
    }

    public long qvlslc32() {
        return Util.ConvertUnsignedBinary4(this.data, 124);
    }

    public long qvlslc254() {
        return Util.ConvertUnsignedBinary4(this.data, 128);
    }

    public long qvlslc33() {
        return Util.ConvertUnsignedBinary4(this.data, 132);
    }

    public long qvlslc34() {
        return Util.ConvertUnsignedBinary4(this.data, 136);
    }

    public long qvlslc35() {
        return Util.ConvertUnsignedBinary4(this.data, 140);
    }

    public long qvlslc36() {
        return Util.ConvertUnsignedBinary4(this.data, 144);
    }

    public long qvlslc37() {
        return Util.ConvertUnsignedBinary4(this.data, 148);
    }

    public long qvlslc38() {
        return Util.ConvertUnsignedBinary4(this.data, 152);
    }

    public long qvlslc39() {
        return Util.ConvertUnsignedBinary4(this.data, 156);
    }

    public long qvlslc40() {
        return Util.ConvertUnsignedBinary4(this.data, 160);
    }

    public long qvlslc41() {
        return Util.ConvertUnsignedBinary4(this.data, 164);
    }

    public long qvlslc42() {
        return Util.ConvertUnsignedBinary4(this.data, 168);
    }

    public long qvlslc43() {
        return Util.ConvertUnsignedBinary4(this.data, 172);
    }

    public long qvlslc44() {
        return Util.ConvertUnsignedBinary4(this.data, 176);
    }

    public long qvlslc45() {
        return Util.ConvertUnsignedBinary4(this.data, 180);
    }

    public long qvlslc46() {
        return Util.ConvertUnsignedBinary4(this.data, 184);
    }

    public long qvlslc47() {
        return Util.ConvertUnsignedBinary4(this.data, 188);
    }

    public long qvlslc48() {
        return Util.ConvertUnsignedBinary4(this.data, 192);
    }

    public long qvlslc49() {
        return Util.ConvertUnsignedBinary4(this.data, 196);
    }

    public long qvlslc50() {
        return Util.ConvertUnsignedBinary4(this.data, 200);
    }

    public long qvlslc51() {
        return Util.ConvertUnsignedBinary4(this.data, 204);
    }

    public long qvlslc52() {
        return Util.ConvertUnsignedBinary4(this.data, 208);
    }

    public long qvlslc53() {
        return Util.ConvertUnsignedBinary4(this.data, 212);
    }

    public long qvlslc54() {
        return Util.ConvertUnsignedBinary4(this.data, 216);
    }

    public long qvlslc55() {
        return Util.ConvertUnsignedBinary4(this.data, 220);
    }

    public long qvlslc56() {
        return Util.ConvertUnsignedBinary4(this.data, 224);
    }

    public long qvlslc57() {
        return Util.ConvertUnsignedBinary4(this.data, 228);
    }

    public long qvlslc58() {
        return Util.ConvertUnsignedBinary4(this.data, 232);
    }

    public long qvlslc59() {
        return Util.ConvertUnsignedBinary4(this.data, 236);
    }

    public long qvlslc60() {
        return Util.ConvertUnsignedBinary4(this.data, 240);
    }

    public long qvlslc61() {
        return Util.ConvertUnsignedBinary4(this.data, 244);
    }

    public long qvlslc62() {
        return Util.ConvertUnsignedBinary4(this.data, 248);
    }

    public long qvlslc63() {
        return Util.ConvertUnsignedBinary4(this.data, 252);
    }

    public long qvlslc64() {
        return Util.ConvertUnsignedBinary4(this.data, 256);
    }

    public static Qvls create(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        return new Qvls(Data2, offset, length, parent);
    }

    static enum Field {
        qvlslc01(0, 4),
        qvlslc02(4, 4),
        qvlslc03(8, 4),
        qvlslc04(12, 4),
        qvlslc05(16, 4),
        qvlslc06(20, 4),
        qvlslc07(24, 4),
        qvlslc08(28, 4),
        qvlslc09(32, 4),
        qvlslc10(36, 4),
        qvlslc11(40, 4),
        qvlslc12(44, 4),
        qvlslc13(48, 4),
        qvlslc14(52, 4),
        qvlslc15(56, 4),
        qvlslc16(60, 4),
        qvlslc17(64, 4),
        qvlslc18(68, 4),
        qvlslc19(72, 4),
        qvlslc20(76, 4),
        qvlslc21(80, 4),
        qvlslc22(84, 4),
        qvlslc23(88, 4),
        qvlslc24(92, 4),
        qvlslc25(96, 4),
        qvlslc26(100, 4),
        qvlslc27(104, 4),
        qvlslc28(108, 4),
        qvlslc29(112, 4),
        qvlslc30(116, 4),
        qvlslc31(120, 4),
        qvlslc32(124, 4),
        qvlslc254(128, 4),
        qvlslc33(132, 4),
        qvlslc34(136, 4),
        qvlslc35(140, 4),
        qvlslc36(144, 4),
        qvlslc37(148, 4),
        qvlslc38(152, 4),
        qvlslc39(156, 4),
        qvlslc40(160, 4),
        qvlslc41(164, 4),
        qvlslc42(168, 4),
        qvlslc43(172, 4),
        qvlslc44(176, 4),
        qvlslc45(180, 4),
        qvlslc46(184, 4),
        qvlslc47(188, 4),
        qvlslc48(192, 4),
        qvlslc49(196, 4),
        qvlslc50(200, 4),
        qvlslc51(204, 4),
        qvlslc52(208, 4),
        qvlslc53(212, 4),
        qvlslc54(216, 4),
        qvlslc55(220, 4),
        qvlslc56(224, 4),
        qvlslc57(228, 4),
        qvlslc58(232, 4),
        qvlslc59(236, 4),
        qvlslc60(240, 4),
        qvlslc61(244, 4),
        qvlslc62(248, 4),
        qvlslc63(252, 4),
        qvlslc64(256, 4);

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

