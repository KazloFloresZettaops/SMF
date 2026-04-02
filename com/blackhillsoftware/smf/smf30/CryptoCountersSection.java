/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf30;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.counterid.CryptoCounters;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;

public final class CryptoCountersSection
extends SmfData {
    private CryptoCountersSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public CryptoCounters smf30CrypCtrsEntryId() {
        return CryptoCounters.from(this.smf30CrypCtrsEntryIdRawValue());
    }

    public int smf30CrypCtrsEntryIdRawValue() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public long smf30CrypCtrsCount() {
        return Util.ConvertUnsignedBinary8(this.data, 2);
    }

    public BigInteger smf30CrypCtrsCountAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 2);
    }

    public static CryptoCountersSection create(byte[] Data2, int offset, int length) {
        return new CryptoCountersSection(Data2, offset, length);
    }

    static enum Field {
        smf30CrypCtrsEntryId(0, 2),
        smf30CrypCtrsCount(2, 8);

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

