/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf72.subtype5;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;
import java.time.Duration;

public final class LocalLockDataSection
extends SmfData {
    private LocalLockDataSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public BigInteger r725loky() {
        return Util.ConvertBigInteger(this.data, 0, 16);
    }

    public String r725lojn() {
        return Util.ConvertEbcdic(this.data, 0, 8);
    }

    public int r725losp() {
        return Util.ConvertUnsignedBinary1(this.data, 11);
    }

    public int r725loas() {
        return Util.ConvertUnsignedBinary2(this.data, 12);
    }

    public long r725lost() {
        return Util.ConvertSignedBinary8(this.data, 16);
    }

    public String r725losn() {
        return Util.ConvertEbcdic(this.data, 24, 8);
    }

    public long r725losu() {
        return Util.ConvertUnsignedBinary8(this.data, 40);
    }

    public BigInteger r725losuAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 40);
    }

    public long r725loal() {
        return Util.ConvertUnsignedBinary8(this.data, 48);
    }

    public BigInteger r725loalAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 48);
    }

    public Duration r725loti() {
        return Util.Binary8MSSeconds(this.data, 56);
    }

    public double r725lotiSeconds() {
        return Util.ToSeconds(this.r725loti());
    }

    public BigInteger r725lotiRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 56);
    }

    public long r725lcsu() {
        return Util.ConvertUnsignedBinary8(this.data, 64);
    }

    public BigInteger r725lcsuAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 64);
    }

    public long r725lcal() {
        return Util.ConvertUnsignedBinary8(this.data, 72);
    }

    public BigInteger r725lcalAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 72);
    }

    public Duration r725lcti() {
        return Util.Binary8MSSeconds(this.data, 80);
    }

    public double r725lctiSeconds() {
        return Util.ToSeconds(this.r725lcti());
    }

    public BigInteger r725lctiRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 80);
    }

    public static LocalLockDataSection create(byte[] Data2, int offset, int length) {
        return new LocalLockDataSection(Data2, offset, length);
    }

    static enum Field {
        r725loky(0, 16),
        r725lojn(0, 8),
        r725losp(11, 1),
        r725loas(12, 2),
        r725lost(16, 8),
        r725losn(24, 8),
        r725losu(40, 8),
        r725loal(48, 8),
        r725loti(56, 8),
        r725lcsu(64, 8),
        r725lcal(72, 8),
        r725lcti(80, 8);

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

