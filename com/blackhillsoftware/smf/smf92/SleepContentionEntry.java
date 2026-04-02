/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf92;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;

public final class SleepContentionEntry
extends SmfData {
    private SleepContentionEntry(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public long smf92slct() {
        return Util.ConvertUnsignedBinary8(this.data, 0);
    }

    public BigInteger smf92slctAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 0);
    }

    public long smf92slpct() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public String smf92slds() {
        return Util.ConvertEbcdic(this.data, 12, 84);
    }

    public static SleepContentionEntry create(byte[] Data2, int offset, int length) {
        return new SleepContentionEntry(Data2, offset, length);
    }

    static enum Field {
        smf92slct(0, 8),
        smf92slpct(8, 4),
        smf92slds(12, 84);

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

