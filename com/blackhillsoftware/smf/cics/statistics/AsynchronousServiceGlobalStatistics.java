/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics;

import com.blackhillsoftware.smf.cics.statistics.StatisticsDataSection;
import com.blackhillsoftware.smf.internal.Util;

public final class AsynchronousServiceGlobalStatistics
extends StatisticsDataSection {
    public static final int ASGIDE = 149;

    private AsynchronousServiceGlobalStatistics(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int asgdsLen() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public int asgdsId() {
        return Util.ConvertUnsignedBinary2(this.data, 2);
    }

    public int asgdsVers() {
        return Util.ConvertUnsignedBinary1(this.data, 4);
    }

    public long asgRunCount() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public long asgFetchCount() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public long asgFreeCount() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public long asgRunDelayCount() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public long asgParentsDelayedCur() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public long asgParentsDelayedPeak() {
        return Util.ConvertUnsignedBinary4(this.data, 28);
    }

    public long asgChildrenCur() {
        return Util.ConvertUnsignedBinary4(this.data, 32);
    }

    public long asgChildrenPeak() {
        return Util.ConvertUnsignedBinary4(this.data, 36);
    }

    public static AsynchronousServiceGlobalStatistics create(byte[] Data2, int offset, int length) {
        return new AsynchronousServiceGlobalStatistics(Data2, offset, length);
    }

    static enum Field {
        asgdsLen(0, 2),
        asgdsId(2, 2),
        asgdsVers(4, 1),
        asgRunCount(8, 4),
        asgFetchCount(12, 4),
        asgFreeCount(16, 4),
        asgRunDelayCount(20, 4),
        asgParentsDelayedCur(24, 4),
        asgParentsDelayedPeak(28, 4),
        asgChildrenCur(32, 4),
        asgChildrenPeak(36, 4);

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

