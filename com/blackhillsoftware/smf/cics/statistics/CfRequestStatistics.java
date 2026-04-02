/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics;

import com.blackhillsoftware.smf.cics.statistics.StatisticsDataSection;
import com.blackhillsoftware.smf.internal.Util;

public final class CfRequestStatistics
extends StatisticsDataSection {
    public static final int S8IDE = 128;
    public static final int S8VERS = 1;
    public static final int S8CLEN = 96;

    private CfRequestStatistics(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int s8len() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public int s8id() {
        return Util.ConvertUnsignedBinary2(this.data, 2);
    }

    public int s8dvers() {
        return Util.ConvertUnsignedBinary1(this.data, 4);
    }

    public long s8ocopen() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public long s8occlos() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public long s8ocset() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public long s8ocdele() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public long s8ocstat() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public long s8rqpoin() {
        return Util.ConvertUnsignedBinary4(this.data, 28);
    }

    public long s8rqhigh() {
        return Util.ConvertUnsignedBinary4(this.data, 32);
    }

    public long s8rqread() {
        return Util.ConvertUnsignedBinary4(this.data, 36);
    }

    public long s8rqrddl() {
        return Util.ConvertUnsignedBinary4(this.data, 40);
    }

    public long s8rqunlk() {
        return Util.ConvertUnsignedBinary4(this.data, 44);
    }

    public long s8rqload() {
        return Util.ConvertUnsignedBinary4(this.data, 48);
    }

    public long s8rqwrit() {
        return Util.ConvertUnsignedBinary4(this.data, 52);
    }

    public long s8rqrewr() {
        return Util.ConvertUnsignedBinary4(this.data, 56);
    }

    public long s8rqdele() {
        return Util.ConvertUnsignedBinary4(this.data, 60);
    }

    public long s8rqdelm() {
        return Util.ConvertUnsignedBinary4(this.data, 64);
    }

    public long s8iqinqu() {
        return Util.ConvertUnsignedBinary4(this.data, 68);
    }

    public long s8spprep() {
        return Util.ConvertUnsignedBinary4(this.data, 72);
    }

    public long s8spreta() {
        return Util.ConvertUnsignedBinary4(this.data, 76);
    }

    public long s8spcomm() {
        return Util.ConvertUnsignedBinary4(this.data, 80);
    }

    public long s8spback() {
        return Util.ConvertUnsignedBinary4(this.data, 84);
    }

    public long s8spinqu() {
        return Util.ConvertUnsignedBinary4(this.data, 88);
    }

    public long s8sprest() {
        return Util.ConvertUnsignedBinary4(this.data, 92);
    }

    public static CfRequestStatistics create(byte[] Data2, int offset, int length) {
        return new CfRequestStatistics(Data2, offset, length);
    }

    static enum Field {
        s8len(0, 2),
        s8id(2, 2),
        s8dvers(4, 1),
        s8ocopen(8, 4),
        s8occlos(12, 4),
        s8ocset(16, 4),
        s8ocdele(20, 4),
        s8ocstat(24, 4),
        s8rqpoin(28, 4),
        s8rqhigh(32, 4),
        s8rqread(36, 4),
        s8rqrddl(40, 4),
        s8rqunlk(44, 4),
        s8rqload(48, 4),
        s8rqwrit(52, 4),
        s8rqrewr(56, 4),
        s8rqdele(60, 4),
        s8rqdelm(64, 4),
        s8iqinqu(68, 4),
        s8spprep(72, 4),
        s8spreta(76, 4),
        s8spcomm(80, 4),
        s8spback(84, 4),
        s8spinqu(88, 4),
        s8sprest(92, 4);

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

