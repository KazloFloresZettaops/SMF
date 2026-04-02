/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics;

import com.blackhillsoftware.smf.cics.statistics.StatisticsDataSection;
import com.blackhillsoftware.smf.internal.Util;

public final class SystemDumpGlobalStatistics
extends StatisticsDataSection {
    public static final int SDGIDE = 90;
    public static final int SDGVERS = 1;
    public static final int SDGCLEN = 16;

    private SystemDumpGlobalStatistics(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int sdglen() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public int sdgid() {
        return Util.ConvertUnsignedBinary2(this.data, 2);
    }

    public int sdgdvers() {
        return Util.ConvertUnsignedBinary1(this.data, 4);
    }

    public long sysDumpsTaken() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public long sysDumpsSuppr() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public static SystemDumpGlobalStatistics create(byte[] Data2, int offset, int length) {
        return new SystemDumpGlobalStatistics(Data2, offset, length);
    }

    static enum Field {
        sdglen(0, 2),
        sdgid(2, 2),
        sdgdvers(4, 1),
        sysDumpsTaken(8, 4),
        sysDumpsSuppr(12, 4);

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

