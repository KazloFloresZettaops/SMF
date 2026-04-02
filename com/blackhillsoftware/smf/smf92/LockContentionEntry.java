/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf92;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;

public final class LockContentionEntry
extends SmfData {
    private LockContentionEntry(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public long smf92llwt() {
        return Util.ConvertUnsignedBinary8(this.data, 0);
    }

    public BigInteger smf92llwtAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 0);
    }

    public long smf92llasy() {
        return Util.ConvertUnsignedBinary8(this.data, 8);
    }

    public BigInteger smf92llasyAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 8);
    }

    public long smf92llspn() {
        return Util.ConvertUnsignedBinary8(this.data, 16);
    }

    public BigInteger smf92llspnAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 16);
    }

    public double smf92llpct() {
        return (double)Util.ConvertUnsignedBinary4(this.data, 24) / 1000.0;
    }

    public String smf92llds() {
        return Util.ConvertEbcdic(this.data, 28, 84);
    }

    public static LockContentionEntry create(byte[] Data2, int offset, int length) {
        return new LockContentionEntry(Data2, offset, length);
    }

    static enum Field {
        smf92llwt(0, 8),
        smf92llasy(8, 8),
        smf92llspn(16, 8),
        smf92llpct(24, 4),
        smf92llds(28, 84);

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

