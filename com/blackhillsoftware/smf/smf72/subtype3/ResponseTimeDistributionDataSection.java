/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf72.subtype3;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class ResponseTimeDistributionDataSection
extends SmfData {
    public static final int R723TENT = 14;

    private ResponseTimeDistributionDataSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public long get(int index) {
        long result = Util.ConvertUnsignedBinary4(this.data, index * Field.r723trdb.length);
        if (result == 0xFFFFFFFFL) {
            result = -1L;
        }
        return result;
    }

    public long[] r723trdb() {
        long[] result = new long[14];
        for (int i = 0; i < 14; ++i) {
            result[i] = this.get(i);
        }
        return result;
    }

    public static ResponseTimeDistributionDataSection create(byte[] Data2, int offset, int length) {
        return new ResponseTimeDistributionDataSection(Data2, offset, length);
    }

    static enum Field {
        r723trdb(0, 4);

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

