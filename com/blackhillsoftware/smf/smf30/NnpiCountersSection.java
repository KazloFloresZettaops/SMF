/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf30;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.counterid.NnpiCounters;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;

public final class NnpiCountersSection
extends SmfData {
    private NnpiCountersSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public NnpiCounters smf30NnpiCtrsEntryId() {
        return NnpiCounters.from(this.smf30NnpiCtrsEntryIdRawValue());
    }

    public int smf30NnpiCtrsEntryIdRawValue() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public long smf30NnpiCtrsCount() {
        return Util.ConvertUnsignedBinary8(this.data, 2);
    }

    public BigInteger smf30NnpiCtrsCountAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 2);
    }

    public static NnpiCountersSection create(byte[] Data2, int offset, int length) {
        return new NnpiCountersSection(Data2, offset, length);
    }

    static enum Field {
        smf30NnpiCtrsEntryId(0, 2),
        smf30NnpiCtrsCount(2, 8);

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

