/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics;

import com.blackhillsoftware.smf.cics.statistics.StatisticsDataSection;
import com.blackhillsoftware.smf.internal.Util;

public final class CfServerStorageStatistics
extends StatisticsDataSection {
    public static final int S9IDE = 129;
    public static final int S9VERS = 1;
    public static final int S9CLEN = 104;

    private CfServerStorageStatistics(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int s9len() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public int s9id() {
        return Util.ConvertUnsignedBinary2(this.data, 2);
    }

    public int s9dvers() {
        return Util.ConvertUnsignedBinary1(this.data, 4);
    }

    public String s9anynam() {
        return Util.ConvertEbcdic(this.data, 8, 8);
    }

    public long s9anysiz() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public long s9anyptr() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public long s9anymx() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public long s9anyus() {
        return Util.ConvertUnsignedBinary4(this.data, 28);
    }

    public long s9anyfr() {
        return Util.ConvertUnsignedBinary4(this.data, 32);
    }

    public long s9anylo() {
        return Util.ConvertUnsignedBinary4(this.data, 36);
    }

    public long s9anyrqg() {
        return Util.ConvertUnsignedBinary4(this.data, 40);
    }

    public long s9anyrqf() {
        return Util.ConvertUnsignedBinary4(this.data, 44);
    }

    public long s9anyrqs() {
        return Util.ConvertUnsignedBinary4(this.data, 48);
    }

    public long s9anyrqc() {
        return Util.ConvertUnsignedBinary4(this.data, 52);
    }

    public String s9lownam() {
        return Util.ConvertEbcdic(this.data, 56, 8);
    }

    public long s9lowsiz() {
        return Util.ConvertUnsignedBinary4(this.data, 64);
    }

    public long s9lowptr() {
        return Util.ConvertUnsignedBinary4(this.data, 68);
    }

    public long s9lowmx() {
        return Util.ConvertUnsignedBinary4(this.data, 72);
    }

    public long s9lowus() {
        return Util.ConvertUnsignedBinary4(this.data, 76);
    }

    public long s9lowfr() {
        return Util.ConvertUnsignedBinary4(this.data, 80);
    }

    public long s9lowlo() {
        return Util.ConvertUnsignedBinary4(this.data, 84);
    }

    public long s9lowrqg() {
        return Util.ConvertUnsignedBinary4(this.data, 88);
    }

    public long s9lowrqf() {
        return Util.ConvertUnsignedBinary4(this.data, 92);
    }

    public long s9lowrqs() {
        return Util.ConvertUnsignedBinary4(this.data, 96);
    }

    public long s9lowrqc() {
        return Util.ConvertUnsignedBinary4(this.data, 100);
    }

    public static CfServerStorageStatistics create(byte[] Data2, int offset, int length) {
        return new CfServerStorageStatistics(Data2, offset, length);
    }

    static enum Field {
        s9len(0, 2),
        s9id(2, 2),
        s9dvers(4, 1),
        s9anynam(8, 8),
        s9anysiz(16, 4),
        s9anyptr(20, 4),
        s9anymx(24, 4),
        s9anyus(28, 4),
        s9anyfr(32, 4),
        s9anylo(36, 4),
        s9anyrqg(40, 4),
        s9anyrqf(44, 4),
        s9anyrqs(48, 4),
        s9anyrqc(52, 4),
        s9lownam(56, 8),
        s9lowsiz(64, 4),
        s9lowptr(68, 4),
        s9lowmx(72, 4),
        s9lowus(76, 4),
        s9lowfr(80, 4),
        s9lowlo(84, 4),
        s9lowrqg(88, 4),
        s9lowrqf(92, 4),
        s9lowrqs(96, 4),
        s9lowrqc(100, 4);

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

