/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf72.subtype5;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;
import java.time.Duration;

public final class CmlLockOwnerDataSection
extends SmfData {
    private CmlLockOwnerDataSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public BigInteger r725coky() {
        return Util.ConvertBigInteger(this.data, 0, 16);
    }

    public String r725cojn() {
        return Util.ConvertEbcdic(this.data, 0, 8);
    }

    public int r725cosp() {
        return Util.ConvertUnsignedBinary1(this.data, 11);
    }

    public int r725coas() {
        return Util.ConvertUnsignedBinary2(this.data, 12);
    }

    public long r725cost() {
        return Util.ConvertSignedBinary8(this.data, 16);
    }

    public String r725cosn() {
        return Util.ConvertEbcdic(this.data, 24, 8);
    }

    public long r725cosu() {
        return Util.ConvertUnsignedBinary8(this.data, 40);
    }

    public BigInteger r725cosuAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 40);
    }

    public long r725coal() {
        return Util.ConvertUnsignedBinary8(this.data, 48);
    }

    public BigInteger r725coalAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 48);
    }

    public Duration r725coti() {
        return Util.Binary8MSSeconds(this.data, 56);
    }

    public double r725cotiSeconds() {
        return Util.ToSeconds(this.r725coti());
    }

    public BigInteger r725cotiRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 56);
    }

    public long r725clsu() {
        return Util.ConvertUnsignedBinary8(this.data, 64);
    }

    public BigInteger r725clsuAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 64);
    }

    public long r725clal() {
        return Util.ConvertUnsignedBinary8(this.data, 72);
    }

    public BigInteger r725clalAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 72);
    }

    public Duration r725clti() {
        return Util.Binary8MSSeconds(this.data, 80);
    }

    public double r725cltiSeconds() {
        return Util.ToSeconds(this.r725clti());
    }

    public BigInteger r725cltiRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 80);
    }

    public static CmlLockOwnerDataSection create(byte[] Data2, int offset, int length) {
        return new CmlLockOwnerDataSection(Data2, offset, length);
    }

    static enum Field {
        r725coky(0, 16),
        r725cojn(0, 8),
        r725cosp(11, 1),
        r725coas(12, 2),
        r725cost(16, 8),
        r725cosn(24, 8),
        r725cosu(40, 8),
        r725coal(48, 8),
        r725coti(56, 8),
        r725clsu(64, 8),
        r725clal(72, 8),
        r725clti(80, 8);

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

