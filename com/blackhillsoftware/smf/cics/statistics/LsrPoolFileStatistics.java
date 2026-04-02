/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics;

import com.blackhillsoftware.smf.cics.statistics.StatisticsDataSection;
import com.blackhillsoftware.smf.internal.Util;

public final class LsrPoolFileStatistics
extends StatisticsDataSection {
    public static final int A09IDR = 40;
    public static final int A09IDT = 41;
    public static final int A09VERS = 1;
    public static final int A09CLEN = 30;

    private LsrPoolFileStatistics(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int a09len() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public int a09id() {
        return Util.ConvertUnsignedBinary2(this.data, 2);
    }

    public int a09dvers() {
        return Util.ConvertUnsignedBinary1(this.data, 4);
    }

    public int a09srpid() {
        return Util.ConvertUnsignedBinary2(this.data, 8);
    }

    public String a09dsid() {
        return Util.ConvertEbcdic(this.data, 10, 8);
    }

    public int a09dbn() {
        return Util.ConvertUnsignedBinary2(this.data, 18);
    }

    public int a09ibn() {
        return Util.ConvertUnsignedBinary2(this.data, 20);
    }

    public long a09tbw() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public int a09hbw() {
        return Util.ConvertUnsignedBinary2(this.data, 28);
    }

    public static LsrPoolFileStatistics create(byte[] Data2, int offset, int length) {
        return new LsrPoolFileStatistics(Data2, offset, length);
    }

    static enum Field {
        a09len(0, 2),
        a09id(2, 2),
        a09dvers(4, 1),
        a09srpid(8, 2),
        a09dsid(10, 8),
        a09dbn(18, 2),
        a09ibn(20, 2),
        a09tbw(24, 4),
        a09hbw(28, 2);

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

