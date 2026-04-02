/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics;

import com.blackhillsoftware.smf.cics.statistics.StatisticsDataSection;
import com.blackhillsoftware.smf.internal.Util;

public final class ProgramManagerGlobalStatistics
extends StatisticsDataSection {
    public static final int PGGIDE = 23;
    public static final int PGGVERS = 1;

    private ProgramManagerGlobalStatistics(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int pgglen() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public int pggid() {
        return Util.ConvertUnsignedBinary2(this.data, 2);
    }

    public int pggdvers() {
        return Util.ConvertUnsignedBinary1(this.data, 4);
    }

    public long pggatt() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public long pggrej() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public long pggfail() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public static ProgramManagerGlobalStatistics create(byte[] Data2, int offset, int length) {
        return new ProgramManagerGlobalStatistics(Data2, offset, length);
    }

    static enum Field {
        pgglen(0, 2),
        pggid(2, 2),
        pggdvers(4, 1),
        pggatt(8, 4),
        pggrej(12, 4),
        pggfail(16, 4);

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

