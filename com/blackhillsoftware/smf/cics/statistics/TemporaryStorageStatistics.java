/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics;

import com.blackhillsoftware.smf.cics.statistics.StatisticsDataSection;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;

public final class TemporaryStorageStatistics
extends StatisticsDataSection {
    public static final int TSGIDE = 48;
    public static final int TSGVERS = 1;
    public static final int TSGCLEN = 216;

    private TemporaryStorageStatistics(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int tsglen() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public int tsgid() {
        return Util.ConvertUnsignedBinary2(this.data, 2);
    }

    public int tsgdvers() {
        return Util.ConvertUnsignedBinary1(this.data, 4);
    }

    public long tsgsta5f() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public long tsgnmg() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public long tsgsta7f() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public long tsgnag() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public long tsgqnumh() {
        return Util.ConvertUnsignedBinary4(this.data, 28);
    }

    public long tsgqinh() {
        return Util.ConvertUnsignedBinary4(this.data, 32);
    }

    public long tsgsta3f() {
        return Util.ConvertUnsignedBinary4(this.data, 40);
    }

    public long tsgcsz() {
        return Util.ConvertUnsignedBinary4(this.data, 48);
    }

    public long tsgstabf() {
        return Util.ConvertUnsignedBinary4(this.data, 52);
    }

    public long tsgnci() {
        return Util.ConvertUnsignedBinary4(this.data, 56);
    }

    public long tsgnciah() {
        return Util.ConvertUnsignedBinary4(this.data, 60);
    }

    public long tsgsta8f() {
        return Util.ConvertUnsignedBinary4(this.data, 64);
    }

    public int tsgnbca() {
        return Util.ConvertUnsignedBinary2(this.data, 68);
    }

    public long tsgbwtn() {
        return Util.ConvertUnsignedBinary4(this.data, 72);
    }

    public long tsgbuwth() {
        return Util.ConvertUnsignedBinary4(this.data, 76);
    }

    public long tsgtwtn() {
        return Util.ConvertUnsignedBinary4(this.data, 80);
    }

    public long tsgtwtnr() {
        return Util.ConvertUnsignedBinary4(this.data, 84);
    }

    public long tsgtrdn() {
        return Util.ConvertUnsignedBinary4(this.data, 88);
    }

    public long tsgtwtnf() {
        return Util.ConvertUnsignedBinary4(this.data, 92);
    }

    public int tsgnvca() {
        return Util.ConvertUnsignedBinary2(this.data, 96);
    }

    public long tsgnvcah() {
        return Util.ConvertUnsignedBinary4(this.data, 100);
    }

    public long tsgvwtn() {
        return Util.ConvertUnsignedBinary4(this.data, 104);
    }

    public long tsgvuwth() {
        return Util.ConvertUnsignedBinary4(this.data, 108);
    }

    public long tsgstaaf() {
        return Util.ConvertUnsignedBinary4(this.data, 112);
    }

    public long tsgsta9f() {
        return Util.ConvertUnsignedBinary4(this.data, 120);
    }

    public long tsgncia() {
        return Util.ConvertUnsignedBinary4(this.data, 124);
    }

    public long tsgvuwt() {
        return Util.ConvertUnsignedBinary4(this.data, 128);
    }

    public long tsgbuwt() {
        return Util.ConvertUnsignedBinary4(this.data, 132);
    }

    public long tsgqnum() {
        return Util.ConvertUnsignedBinary4(this.data, 136);
    }

    public long tsglar() {
        return Util.ConvertUnsignedBinary4(this.data, 140);
    }

    public long tsgnavb() {
        return Util.ConvertUnsignedBinary4(this.data, 144);
    }

    public long tsgspci() {
        return Util.ConvertUnsignedBinary4(this.data, 148);
    }

    public long tsgbpseg() {
        return Util.ConvertUnsignedBinary4(this.data, 152);
    }

    public long tsgshpdf() {
        return Util.ConvertUnsignedBinary4(this.data, 156);
    }

    public long tsgshpcn() {
        return Util.ConvertUnsignedBinary4(this.data, 160);
    }

    public long tsgshrds() {
        return Util.ConvertUnsignedBinary4(this.data, 164);
    }

    public long tsgshwts() {
        return Util.ConvertUnsignedBinary4(this.data, 168);
    }

    public long tsgtslht() {
        return Util.ConvertUnsignedBinary4(this.data, 172);
    }

    public long tsgtsmlm() {
        return Util.ConvertUnsignedBinary8(this.data, 176);
    }

    public BigInteger tsgtsmlmAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 176);
    }

    public long tsgtsmus() {
        return Util.ConvertUnsignedBinary8(this.data, 184);
    }

    public BigInteger tsgtsmusAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 184);
    }

    public long tsgtsmax() {
        return Util.ConvertUnsignedBinary8(this.data, 192);
    }

    public BigInteger tsgtsmaxAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 192);
    }

    public long tsgtsqdl() {
        return Util.ConvertUnsignedBinary4(this.data, 200);
    }

    public long tsgtsctr() {
        return Util.ConvertUnsignedBinary4(this.data, 204);
    }

    public long tsgasu() {
        return Util.ConvertUnsignedBinary4(this.data, 208);
    }

    public long tsgasupk() {
        return Util.ConvertUnsignedBinary4(this.data, 212);
    }

    public static TemporaryStorageStatistics create(byte[] Data2, int offset, int length) {
        return new TemporaryStorageStatistics(Data2, offset, length);
    }

    static enum Field {
        tsglen(0, 2),
        tsgid(2, 2),
        tsgdvers(4, 1),
        tsgsta5f(8, 4),
        tsgnmg(12, 4),
        tsgsta7f(20, 4),
        tsgnag(24, 4),
        tsgqnumh(28, 4),
        tsgqinh(32, 4),
        tsgsta3f(40, 4),
        tsgcsz(48, 4),
        tsgstabf(52, 4),
        tsgnci(56, 4),
        tsgnciah(60, 4),
        tsgsta8f(64, 4),
        tsgnbca(68, 2),
        tsgbwtn(72, 4),
        tsgbuwth(76, 4),
        tsgtwtn(80, 4),
        tsgtwtnr(84, 4),
        tsgtrdn(88, 4),
        tsgtwtnf(92, 4),
        tsgnvca(96, 2),
        tsgnvcah(100, 4),
        tsgvwtn(104, 4),
        tsgvuwth(108, 4),
        tsgstaaf(112, 4),
        tsgsta9f(120, 4),
        tsgncia(124, 4),
        tsgvuwt(128, 4),
        tsgbuwt(132, 4),
        tsgqnum(136, 4),
        tsglar(140, 4),
        tsgnavb(144, 4),
        tsgspci(148, 4),
        tsgbpseg(152, 4),
        tsgshpdf(156, 4),
        tsgshpcn(160, 4),
        tsgshrds(164, 4),
        tsgshwts(168, 4),
        tsgtslht(172, 4),
        tsgtsmlm(176, 8),
        tsgtsmus(184, 8),
        tsgtsmax(192, 8),
        tsgtsqdl(200, 4),
        tsgtsctr(204, 4),
        tsgasu(208, 4),
        tsgasupk(212, 4);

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

