/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.db2.section;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.db2.SmfDb2Record;
import com.blackhillsoftware.smf.internal.Util;
import java.time.Duration;

public final class Qtxa
extends SmfData {
    public static final int QTXAILMT = 128;
    public static final int QTXANRUN = 64;
    public static final int QTXAPRC1 = 1;
    public static final int QTXAPRC2 = 2;
    public static final int QTXAPRC3 = 3;
    public static final int QTXAPRC4 = 4;
    public static final int QTXAPRC5 = 5;
    public static final int QTXAPRC6 = 6;
    public static final int QTXAPRC7 = 7;
    public static final int QTXAPRC8 = 8;
    public static final int QTXAPRC9 = 9;
    public static final int QTXAPR10 = 10;
    public static final int QTXAPR11 = 11;
    public static final int QTXAPR12 = 12;
    public static final int QTXAPR13 = 13;
    public static final int QTXAPR14 = 14;
    public static final int QTXAPR15 = 15;
    public static final int QTXAPR16 = 16;
    public static final int QTXAPR17 = 17;
    public static final int QTXAPR18 = 18;
    public static final int QTXAPR19 = 19;
    public static final int QTXAPR20 = 20;
    public static final int QTXAPR21 = 21;
    public static final int QTXAPR22 = 22;
    public static final int QTXAPR23 = 23;
    public static final int QTXAPR24 = 24;
    public static final int QTXAPR25 = 25;
    public static final int QTXAPR26 = 26;
    public static final int QTXAPR27 = 27;
    public static final int QTXAPR28 = 28;
    public static final int QTXAPR29 = 29;
    public static final int QTXAPR30 = 30;
    public static final int QTXAPR31 = 31;
    public static final int QTXAPR32 = 32;
    public static final int QTXAPR33 = 33;
    public static final int QTXAPR34 = 34;
    public static final int QTXAPR35 = 35;
    public static final int QTXAPR36 = 36;
    public static final int QTXAPR37 = 37;
    public static final int QTXAPR38 = 38;
    public static final int QTXAPR39 = 39;
    public static final int QTXAPR40 = 40;
    public static final int QTXAPR41 = 41;
    public static final int QTXAPR42 = 42;
    public static final int QTXAEND = 212;

    private Qtxa(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        super(Data2, offset, length);
    }

    public long qtxadea() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public long qtxasloc() {
        return Util.ConvertUnsignedBinary4(this.data, 4);
    }

    public long qtxatim() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public long qtxales() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public long qtxalex() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public long qtxanpl() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public int qtxaflg1() {
        return Util.ConvertUnsignedBinary1(this.data, 24);
    }

    public boolean qtxailmt() {
        return Util.ConvertFlag(this.data, this.qtxaflg1(), 128);
    }

    public boolean qtxanrun() {
        return Util.ConvertFlag(this.data, this.qtxaflg1(), 64);
    }

    public String qtxarlid() {
        return Util.ConvertEbcdic(this.data, 26, 2);
    }

    public long qtxaprec() {
        return Util.ConvertUnsignedBinary4(this.data, 28);
    }

    public long qtxaslmt() {
        return Util.ConvertUnsignedBinary4(this.data, 32);
    }

    public Duration qtxaclmt() {
        return Util.Binary4_16_US(this.data, 36);
    }

    public double qtxaclmtSeconds() {
        return Util.ToSeconds(this.qtxaclmt());
    }

    public double qtxaclmtRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 36);
    }

    public Duration qtxachus() {
        return Util.Binary4_16_US(this.data, 40);
    }

    public double qtxachusSeconds() {
        return Util.ToSeconds(this.qtxachus());
    }

    public double qtxachusRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 40);
    }

    public long qtxaslat() {
        return Util.ConvertUnsignedBinary4(this.data, 44);
    }

    public long qtxasoth() {
        return Util.ConvertUnsignedBinary4(this.data, 48);
    }

    public long qtxalock() {
        return Util.ConvertUnsignedBinary4(this.data, 52);
    }

    public long qtxaunlk() {
        return Util.ConvertUnsignedBinary4(this.data, 56);
    }

    public long qtxaqry() {
        return Util.ConvertUnsignedBinary4(this.data, 60);
    }

    public long qtxachg() {
        return Util.ConvertUnsignedBinary4(this.data, 64);
    }

    public long qtxairlm() {
        return Util.ConvertUnsignedBinary4(this.data, 68);
    }

    public long qtxaclno() {
        return Util.ConvertUnsignedBinary4(this.data, 72);
    }

    public long qtxaclun() {
        return Util.ConvertUnsignedBinary4(this.data, 76);
    }

    public long qtxadrno() {
        return Util.ConvertUnsignedBinary4(this.data, 80);
    }

    public long qtxadrun() {
        return Util.ConvertUnsignedBinary4(this.data, 84);
    }

    public long qtxalcmm() {
        return Util.ConvertUnsignedBinary4(this.data, 88);
    }

    public long qtxalcmu() {
        return Util.ConvertUnsignedBinary4(this.data, 92);
    }

    public long qtxalcsm() {
        return Util.ConvertUnsignedBinary4(this.data, 96);
    }

    public long qtxacrlk() {
        return Util.ConvertUnsignedBinary4(this.data, 100);
    }

    public long qtxacwlk() {
        return Util.ConvertUnsignedBinary4(this.data, 104);
    }

    public long qtxacruk() {
        return Util.ConvertUnsignedBinary4(this.data, 108);
    }

    public long qtxacwuk() {
        return Util.ConvertUnsignedBinary4(this.data, 112);
    }

    public long qtxacrch() {
        return Util.ConvertUnsignedBinary4(this.data, 116);
    }

    public long qtxacwch() {
        return Util.ConvertUnsignedBinary4(this.data, 120);
    }

    public long qtxacrnt() {
        return Util.ConvertUnsignedBinary4(this.data, 124);
    }

    public long qtxacnnt() {
        return Util.ConvertUnsignedBinary4(this.data, 128);
    }

    public long qtxacrcp() {
        return Util.ConvertUnsignedBinary4(this.data, 132);
    }

    public long qtxacwcp() {
        return Util.ConvertUnsignedBinary4(this.data, 136);
    }

    public long qtxacral() {
        return Util.ConvertUnsignedBinary4(this.data, 140);
    }

    public long qtxacwal() {
        return Util.ConvertUnsignedBinary4(this.data, 144);
    }

    public long qtxacwsy() {
        return Util.ConvertUnsignedBinary4(this.data, 148);
    }

    public long qtxasrcl() {
        return Util.ConvertUnsignedBinary4(this.data, 152);
    }

    public long qtxaucnt() {
        return Util.ConvertUnsignedBinary4(this.data, 156);
    }

    public long qtxalccp() {
        return Util.ConvertUnsignedBinary4(this.data, 160);
    }

    public long qtxacgen() {
        return Util.ConvertUnsignedBinary4(this.data, 164);
    }

    public long qtxacrqf() {
        return Util.ConvertUnsignedBinary4(this.data, 168);
    }

    public long qtxacwqf() {
        return Util.ConvertUnsignedBinary4(this.data, 172);
    }

    public long qtxadlcl() {
        return Util.ConvertUnsignedBinary4(this.data, 176);
    }

    public long qtxatout() {
        return Util.ConvertUnsignedBinary4(this.data, 180);
    }

    public long qtxartry() {
        return Util.ConvertUnsignedBinary4(this.data, 184);
    }

    public long qtxanrty() {
        return Util.ConvertUnsignedBinary4(this.data, 188);
    }

    public long qtxasusp() {
        return Util.ConvertUnsignedBinary4(this.data, 192);
    }

    public long qtxarsum() {
        return Util.ConvertUnsignedBinary4(this.data, 196);
    }

    public long qtxastat() {
        return Util.ConvertUnsignedBinary4(this.data, 200);
    }

    public long qtxadead() {
        return Util.ConvertUnsignedBinary4(this.data, 204);
    }

    public long qtxatime() {
        return Util.ConvertUnsignedBinary4(this.data, 208);
    }

    public static Qtxa create(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        return new Qtxa(Data2, offset, length, parent);
    }

    static enum Field {
        qtxadea(0, 4),
        qtxasloc(4, 4),
        qtxatim(8, 4),
        qtxales(12, 4),
        qtxalex(16, 4),
        qtxanpl(20, 4),
        qtxaflg1(24, 1),
        qtxarlid(26, 2),
        qtxaprec(28, 4),
        qtxaslmt(32, 4),
        qtxaclmt(36, 4),
        qtxachus(40, 4),
        qtxaslat(44, 4),
        qtxasoth(48, 4),
        qtxalock(52, 4),
        qtxaunlk(56, 4),
        qtxaqry(60, 4),
        qtxachg(64, 4),
        qtxairlm(68, 4),
        qtxaclno(72, 4),
        qtxaclun(76, 4),
        qtxadrno(80, 4),
        qtxadrun(84, 4),
        qtxalcmm(88, 4),
        qtxalcmu(92, 4),
        qtxalcsm(96, 4),
        qtxacrlk(100, 4),
        qtxacwlk(104, 4),
        qtxacruk(108, 4),
        qtxacwuk(112, 4),
        qtxacrch(116, 4),
        qtxacwch(120, 4),
        qtxacrnt(124, 4),
        qtxacnnt(128, 4),
        qtxacrcp(132, 4),
        qtxacwcp(136, 4),
        qtxacral(140, 4),
        qtxacwal(144, 4),
        qtxacwsy(148, 4),
        qtxasrcl(152, 4),
        qtxaucnt(156, 4),
        qtxalccp(160, 4),
        qtxacgen(164, 4),
        qtxacrqf(168, 4),
        qtxacwqf(172, 4),
        qtxadlcl(176, 4),
        qtxatout(180, 4),
        qtxartry(184, 4),
        qtxanrty(188, 4),
        qtxasusp(192, 4),
        qtxarsum(196, 4),
        qtxastat(200, 4),
        qtxadead(204, 4),
        qtxatime(208, 4);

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

