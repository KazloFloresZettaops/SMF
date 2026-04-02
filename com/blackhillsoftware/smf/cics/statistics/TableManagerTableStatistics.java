/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class TableManagerTableStatistics
extends SmfData {
    public static final int A16SCLEN = 8;

    private TableManagerTableStatistics(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public String a16tnam() {
        return Util.ConvertEbcdic(this.data, 0, 4);
    }

    public long a16tsize() {
        return Util.ConvertUnsignedBinary4(this.data, 4);
    }

    public static TableManagerTableStatistics create(byte[] Data2, int offset, int length) {
        return new TableManagerTableStatistics(Data2, offset, length);
    }

    static enum Field {
        a16tnam(0, 4),
        a16tsize(4, 4);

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

