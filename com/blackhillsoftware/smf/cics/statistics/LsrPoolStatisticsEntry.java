/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class LsrPoolStatisticsEntry
extends SmfData {
    public static final int A08BLEN = 40;

    private LsrPoolStatisticsEntry(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int a08bkbsz() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public int a08bkbfn() {
        return Util.ConvertUnsignedBinary2(this.data, 2);
    }

    public long a08bkhbn() {
        return Util.ConvertUnsignedBinary4(this.data, 4);
    }

    public long a08bkbff() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public long a08bkfrd() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public long a08bkuiw() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public long a08bknuw() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public long a08bkcrs() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public long a08bkcws() {
        return Util.ConvertUnsignedBinary4(this.data, 28);
    }

    public long a08bkcrf() {
        return Util.ConvertUnsignedBinary4(this.data, 32);
    }

    public long a08bkcwf() {
        return Util.ConvertUnsignedBinary4(this.data, 36);
    }

    public static LsrPoolStatisticsEntry create(byte[] Data2, int offset, int length) {
        return new LsrPoolStatisticsEntry(Data2, offset, length);
    }

    static enum Field {
        a08bkbsz(0, 2),
        a08bkbfn(2, 2),
        a08bkhbn(4, 4),
        a08bkbff(8, 4),
        a08bkfrd(12, 4),
        a08bkuiw(16, 4),
        a08bknuw(20, 4),
        a08bkcrs(24, 4),
        a08bkcws(28, 4),
        a08bkcrf(32, 4),
        a08bkcwf(36, 4);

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

