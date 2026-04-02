/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf74.subtype5;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.time.Duration;

public final class CacheRaidRankExtentPoolDataSection
extends SmfData {
    public static final int R7452DXA = 128;
    public static final int R7452DSH = 64;
    public static final int R7452MIS = 32;

    private CacheRaidRankExtentPoolDataSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int r7451dvn() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public int r7451inc() {
        return Util.ConvertUnsignedBinary1(this.data, 2);
    }

    public int r7451scs() {
        return Util.ConvertUnsignedBinary1(this.data, 3);
    }

    public String r7451e1() {
        return Util.ConvertEbcdic(this.data, 4, 84);
    }

    public Duration r7451rsv() {
        return Util.ShortFpHex_MS(this.data, 4);
    }

    public double r7451rsvSeconds() {
        return Util.ToSeconds(this.r7451rsv());
    }

    public double r7451rsvRawValue() {
        return Util.ConvertShortFPHex(this.data, 4);
    }

    public int r7451flg() {
        return Util.ConvertUnsignedBinary1(this.data, 8);
    }

    public int r7451aid() {
        return Util.ConvertUnsignedBinary1(this.data, 9);
    }

    public int r7451rid() {
        return Util.ConvertUnsignedBinary2(this.data, 10);
    }

    public int r7452xid() {
        return Util.ConvertUnsignedBinary2(this.data, 10);
    }

    public int r7451hdd() {
        return Util.ConvertUnsignedBinary1(this.data, 12);
    }

    public int r7452xty() {
        return Util.ConvertUnsignedBinary1(this.data, 12);
    }

    public int r7451rty() {
        return Util.ConvertUnsignedBinary1(this.data, 13);
    }

    public int r7452xfl() {
        return Util.ConvertUnsignedBinary1(this.data, 13);
    }

    public boolean r7452dxa() {
        return Util.ConvertFlag(this.data, this.r7452xfl(), 128);
    }

    public boolean r7452dsh() {
        return Util.ConvertFlag(this.data, this.r7452xfl(), 64);
    }

    public boolean r7452mis() {
        return Util.ConvertFlag(this.data, this.r7452xfl(), 32);
    }

    public int r7451hss() {
        return Util.ConvertUnsignedBinary2(this.data, 14);
    }

    public double r7451rrq() {
        return Util.ConvertShortFPHex(this.data, 16);
    }

    public double r7452pro() {
        return Util.ConvertShortFPHex(this.data, 16);
    }

    public double r7451wrq() {
        return Util.ConvertShortFPHex(this.data, 20);
    }

    public double r7452pwo() {
        return Util.ConvertShortFPHex(this.data, 20);
    }

    public double r7451sr() {
        return Util.ConvertShortFPHex(this.data, 24);
    }

    public double r7452pbr() {
        return Util.ConvertShortFPHex(this.data, 24);
    }

    public double r7451sw() {
        return Util.ConvertShortFPHex(this.data, 28);
    }

    public double r7452pbw() {
        return Util.ConvertShortFPHex(this.data, 28);
    }

    public double r7451rmr() {
        return Util.ConvertShortFPHex(this.data, 32);
    }

    public double r7451xsf() {
        return Util.ConvertShortFPHex(this.data, 36);
    }

    public double r7451xcw() {
        return Util.ConvertShortFPHex(this.data, 40);
    }

    public double r7451tsp() {
        return Util.ConvertShortFPHex(this.data, 44);
    }

    public double r7451nvs() {
        return Util.ConvertShortFPHex(this.data, 48);
    }

    public Duration r7451rrt() {
        return Util.ShortFpHex_MS(this.data, 52);
    }

    public double r7451rrtSeconds() {
        return Util.ToSeconds(this.r7451rrt());
    }

    public double r7451rrtRawValue() {
        return Util.ConvertShortFPHex(this.data, 52);
    }

    public Duration r7452prt() {
        return Util.ShortFpHex_16_MS(this.data, 52);
    }

    public double r7452prtSeconds() {
        return Util.ToSeconds(this.r7452prt());
    }

    public double r7452prtRawValue() {
        return Util.ConvertShortFPHex(this.data, 52);
    }

    public Duration r7451wrt() {
        return Util.ShortFpHex_16_MS(this.data, 56);
    }

    public double r7451wrtSeconds() {
        return Util.ToSeconds(this.r7451wrt());
    }

    public double r7451wrtRawValue() {
        return Util.ConvertShortFPHex(this.data, 56);
    }

    public Duration r7452pwt() {
        return Util.ShortFpHex_16_MS(this.data, 56);
    }

    public double r7452pwtSeconds() {
        return Util.ToSeconds(this.r7452pwt());
    }

    public double r7452pwtRawValue() {
        return Util.ConvertShortFPHex(this.data, 56);
    }

    public double r7451ct1() {
        return Util.ConvertShortFPHex(this.data, 60);
    }

    public double r7451ct2() {
        return Util.ConvertShortFPHex(this.data, 64);
    }

    public Duration r7451ct3() {
        return Util.ShortFpHex_16_MS(this.data, 68);
    }

    public double r7451ct3Seconds() {
        return Util.ToSeconds(this.r7451ct3());
    }

    public double r7451ct3RawValue() {
        return Util.ConvertShortFPHex(this.data, 68);
    }

    public Duration r7451ct4() {
        return Util.ShortFpHex_16_MS(this.data, 72);
    }

    public double r7451ct4Seconds() {
        return Util.ToSeconds(this.r7451ct4());
    }

    public double r7451ct4RawValue() {
        return Util.ConvertShortFPHex(this.data, 72);
    }

    public double r7451ct5() {
        return Util.ConvertShortFPHex(this.data, 76);
    }

    public double r7451ct6() {
        return Util.ConvertShortFPHex(this.data, 80);
    }

    public long r7451ct7() {
        return Util.ConvertUnsignedBinary4(this.data, 84);
    }

    public double r7451zhl() {
        return Util.ConvertShortFPHex(this.data, 88);
    }

    public double r7451zhh() {
        return Util.ConvertShortFPHex(this.data, 92);
    }

    public double r7451gsf() {
        return Util.ConvertShortFPHex(this.data, 96);
    }

    public double r7451gss() {
        return Util.ConvertShortFPHex(this.data, 100);
    }

    public double r7451srr() {
        return Util.ConvertShortFPHex(this.data, 104);
    }

    public double r7451srh() {
        return Util.ConvertShortFPHex(this.data, 108);
    }

    public double r7451swr() {
        return Util.ConvertShortFPHex(this.data, 112);
    }

    public double r7451swh() {
        return Util.ConvertShortFPHex(this.data, 116);
    }

    public static CacheRaidRankExtentPoolDataSection create(byte[] Data2, int offset, int length) {
        return new CacheRaidRankExtentPoolDataSection(Data2, offset, length);
    }

    static enum Field {
        r7451dvn(0, 2),
        r7451inc(2, 1),
        r7451scs(3, 1),
        r7451e1(4, 84),
        r7451rsv(4, 4),
        r7451flg(8, 1),
        r7451aid(9, 1),
        r7451rid(10, 2),
        r7452xid(10, 2),
        r7451hdd(12, 1),
        r7452xty(12, 1),
        r7451rty(13, 1),
        r7452xfl(13, 1),
        r7451hss(14, 2),
        r7451rrq(16, 4),
        r7452pro(16, 4),
        r7451wrq(20, 4),
        r7452pwo(20, 4),
        r7451sr(24, 4),
        r7452pbr(24, 4),
        r7451sw(28, 4),
        r7452pbw(28, 4),
        r7451rmr(32, 4),
        r7451xsf(36, 4),
        r7451xcw(40, 4),
        r7451tsp(44, 4),
        r7451nvs(48, 4),
        r7451rrt(52, 4),
        r7452prt(52, 4),
        r7451wrt(56, 4),
        r7452pwt(56, 4),
        r7451ct1(60, 4),
        r7451ct2(64, 4),
        r7451ct3(68, 4),
        r7451ct4(72, 4),
        r7451ct5(76, 4),
        r7451ct6(80, 4),
        r7451ct7(84, 4),
        r7451zhl(88, 4),
        r7451zhh(92, 4),
        r7451gsf(96, 4),
        r7451gss(100, 4),
        r7451srr(104, 4),
        r7451srh(108, 4),
        r7451swr(112, 4),
        r7451swh(116, 4);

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

