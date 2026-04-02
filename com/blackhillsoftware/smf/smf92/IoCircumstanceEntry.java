/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf92;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;

public final class IoCircumstanceEntry
extends SmfData {
    private IoCircumstanceEntry(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public long smf92icct() {
        return Util.ConvertUnsignedBinary8(this.data, 0);
    }

    public BigInteger smf92icctAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 0);
    }

    public long smf92icwt() {
        return Util.ConvertUnsignedBinary8(this.data, 8);
    }

    public BigInteger smf92icwtAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 8);
    }

    public long smf92icc() {
        return Util.ConvertUnsignedBinary8(this.data, 16);
    }

    public BigInteger smf92iccAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 16);
    }

    public long smf92icm() {
        return Util.ConvertUnsignedBinary8(this.data, 24);
    }

    public BigInteger smf92icmAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 24);
    }

    public String smf92icd() {
        return Util.ConvertEbcdic(this.data, 32, 54);
    }

    public static IoCircumstanceEntry create(byte[] Data2, int offset, int length) {
        return new IoCircumstanceEntry(Data2, offset, length);
    }

    static enum Field {
        smf92icct(0, 8),
        smf92icwt(8, 8),
        smf92icc(16, 8),
        smf92icm(24, 8),
        smf92icd(32, 54);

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

