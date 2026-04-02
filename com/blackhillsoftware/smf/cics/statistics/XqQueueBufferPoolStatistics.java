/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics;

import com.blackhillsoftware.smf.cics.statistics.StatisticsDataSection;
import com.blackhillsoftware.smf.internal.Util;

public final class XqQueueBufferPoolStatistics
extends StatisticsDataSection {
    public static final int S2IDE = 122;
    public static final int S2VERS = 1;
    public static final int S2CLEN = 88;

    private XqQueueBufferPoolStatistics(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int s2len() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public int s2id() {
        return Util.ConvertUnsignedBinary2(this.data, 2);
    }

    public int s2dvers() {
        return Util.ConvertUnsignedBinary1(this.data, 4);
    }

    public long s2bfqty() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public long s2bfenth() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public long s2bfacts() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public long s2bflrus() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public long s2bfemps() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public long s2bfpwts() {
        return Util.ConvertUnsignedBinary4(this.data, 28);
    }

    public long s2bfgets() {
        return Util.ConvertUnsignedBinary4(this.data, 32);
    }

    public long s2bfhits() {
        return Util.ConvertUnsignedBinary4(this.data, 36);
    }

    public long s2bfgfrs() {
        return Util.ConvertUnsignedBinary4(this.data, 40);
    }

    public long s2bfgnws() {
        return Util.ConvertUnsignedBinary4(this.data, 44);
    }

    public long s2bfglrs() {
        return Util.ConvertUnsignedBinary4(this.data, 48);
    }

    public long s2bflwts() {
        return Util.ConvertUnsignedBinary4(this.data, 52);
    }

    public long s2bfgnbs() {
        return Util.ConvertUnsignedBinary4(this.data, 56);
    }

    public long s2bfputs() {
        return Util.ConvertUnsignedBinary4(this.data, 60);
    }

    public long s2bfkeps() {
        return Util.ConvertUnsignedBinary4(this.data, 64);
    }

    public long s2bffres() {
        return Util.ConvertUnsignedBinary4(this.data, 68);
    }

    public long s2bffnos() {
        return Util.ConvertUnsignedBinary4(this.data, 72);
    }

    public long s2bfpurs() {
        return Util.ConvertUnsignedBinary4(this.data, 76);
    }

    public long s2bfpnfs() {
        return Util.ConvertUnsignedBinary4(this.data, 80);
    }

    public long s2bfpnos() {
        return Util.ConvertUnsignedBinary4(this.data, 84);
    }

    public static XqQueueBufferPoolStatistics create(byte[] Data2, int offset, int length) {
        return new XqQueueBufferPoolStatistics(Data2, offset, length);
    }

    static enum Field {
        s2len(0, 2),
        s2id(2, 2),
        s2dvers(4, 1),
        s2bfqty(8, 4),
        s2bfenth(12, 4),
        s2bfacts(16, 4),
        s2bflrus(20, 4),
        s2bfemps(24, 4),
        s2bfpwts(28, 4),
        s2bfgets(32, 4),
        s2bfhits(36, 4),
        s2bfgfrs(40, 4),
        s2bfgnws(44, 4),
        s2bfglrs(48, 4),
        s2bflwts(52, 4),
        s2bfgnbs(56, 4),
        s2bfputs(60, 4),
        s2bfkeps(64, 4),
        s2bffres(68, 4),
        s2bffnos(72, 4),
        s2bfpurs(76, 4),
        s2bfpnfs(80, 4),
        s2bfpnos(84, 4);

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

