/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf72.subtype5;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;
import java.time.Duration;

public final class CmlLockRequestorDataSection
extends SmfData {
    private CmlLockRequestorDataSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public BigInteger r725crky() {
        return Util.ConvertBigInteger(this.data, 0, 16);
    }

    public String r725crjn() {
        return Util.ConvertEbcdic(this.data, 0, 8);
    }

    public int r725crsp() {
        return Util.ConvertUnsignedBinary1(this.data, 11);
    }

    public int r725cras() {
        return Util.ConvertUnsignedBinary2(this.data, 12);
    }

    public long r725crst() {
        return Util.ConvertSignedBinary8(this.data, 16);
    }

    public String r725crsn() {
        return Util.ConvertEbcdic(this.data, 24, 8);
    }

    public long r725crsu() {
        return Util.ConvertUnsignedBinary8(this.data, 40);
    }

    public BigInteger r725crsuAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 40);
    }

    public long r725cral() {
        return Util.ConvertUnsignedBinary8(this.data, 48);
    }

    public BigInteger r725cralAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 48);
    }

    public Duration r725crti() {
        return Util.Binary8MSSeconds(this.data, 56);
    }

    public double r725crtiSeconds() {
        return Util.ToSeconds(this.r725crti());
    }

    public BigInteger r725crtiRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 56);
    }

    public static CmlLockRequestorDataSection create(byte[] Data2, int offset, int length) {
        return new CmlLockRequestorDataSection(Data2, offset, length);
    }

    static enum Field {
        r725crky(0, 16),
        r725crjn(0, 8),
        r725crsp(11, 1),
        r725cras(12, 2),
        r725crst(16, 8),
        r725crsn(24, 8),
        r725crsu(40, 8),
        r725cral(48, 8),
        r725crti(56, 8);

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

