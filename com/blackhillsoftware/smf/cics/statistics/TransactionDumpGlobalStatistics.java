/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics;

import com.blackhillsoftware.smf.cics.statistics.StatisticsDataSection;
import com.blackhillsoftware.smf.internal.Util;

public final class TransactionDumpGlobalStatistics
extends StatisticsDataSection {
    public static final int TDGIDE = 87;
    public static final int TDGVERS = 1;
    public static final int TDGCLEN = 16;

    private TransactionDumpGlobalStatistics(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int tdglen() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public int tdgid() {
        return Util.ConvertUnsignedBinary2(this.data, 2);
    }

    public int tdgdvers() {
        return Util.ConvertUnsignedBinary1(this.data, 4);
    }

    public long transDumpTaken() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public long transDumpSupp() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public static TransactionDumpGlobalStatistics create(byte[] Data2, int offset, int length) {
        return new TransactionDumpGlobalStatistics(Data2, offset, length);
    }

    static enum Field {
        tdglen(0, 2),
        tdgid(2, 2),
        tdgdvers(4, 1),
        transDumpTaken(8, 4),
        transDumpSupp(12, 4);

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

