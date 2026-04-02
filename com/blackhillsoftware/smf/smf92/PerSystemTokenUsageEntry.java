/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf92;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;

public final class PerSystemTokenUsageEntry
extends SmfData {
    private PerSystemTokenUsageEntry(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public String smf92suname() {
        return Util.ConvertEbcdic(this.data, 0, 8);
    }

    public long smf92utk() {
        return Util.ConvertUnsignedBinary8(this.data, 8);
    }

    public BigInteger smf92utkAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 8);
    }

    public long smf92uob() {
        return Util.ConvertUnsignedBinary8(this.data, 16);
    }

    public BigInteger smf92uobAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 16);
    }

    public long smf92urt() {
        return Util.ConvertUnsignedBinary8(this.data, 24);
    }

    public BigInteger smf92urtAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 24);
    }

    public long smf92urv() {
        return Util.ConvertUnsignedBinary8(this.data, 32);
    }

    public BigInteger smf92urvAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 32);
    }

    public long smf92uag() {
        return Util.ConvertUnsignedBinary8(this.data, 40);
    }

    public BigInteger smf92uagAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 40);
    }

    public static PerSystemTokenUsageEntry create(byte[] Data2, int offset, int length) {
        return new PerSystemTokenUsageEntry(Data2, offset, length);
    }

    static enum Field {
        smf92suname(0, 8),
        smf92utk(8, 8),
        smf92uob(16, 8),
        smf92urt(24, 8),
        smf92urv(32, 8),
        smf92uag(40, 8);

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

