/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf72.subtype5;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;
import java.time.Duration;

public final class CmsLockTypeData
extends SmfData {
    private CmsLockTypeData(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public BigInteger r725cmky() {
        return Util.ConvertBigInteger(this.data, 0, 16);
    }

    public String r725cmjn() {
        return Util.ConvertEbcdic(this.data, 0, 8);
    }

    public int r725cmsp() {
        return Util.ConvertUnsignedBinary1(this.data, 11);
    }

    public int r725cmas() {
        return Util.ConvertUnsignedBinary2(this.data, 12);
    }

    public long r725cmst() {
        return Util.ConvertSignedBinary8(this.data, 16);
    }

    public String r725cmsn() {
        return Util.ConvertEbcdic(this.data, 24, 8);
    }

    public int r725cmty() {
        return Util.ConvertUnsignedBinary1(this.data, 32);
    }

    public long r725cmsu() {
        return Util.ConvertUnsignedBinary8(this.data, 40);
    }

    public BigInteger r725cmsuAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 40);
    }

    public long r725cmal() {
        return Util.ConvertUnsignedBinary8(this.data, 48);
    }

    public BigInteger r725cmalAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 48);
    }

    public Duration r725cmti() {
        return Util.Binary8MSSeconds(this.data, 56);
    }

    public double r725cmtiSeconds() {
        return Util.ToSeconds(this.r725cmti());
    }

    public BigInteger r725cmtiRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 56);
    }

    public static CmsLockTypeData create(byte[] Data2, int offset, int length) {
        return new CmsLockTypeData(Data2, offset, length);
    }

    static enum Field {
        r725cmky(0, 16),
        r725cmjn(0, 8),
        r725cmsp(11, 1),
        r725cmas(12, 2),
        r725cmst(16, 8),
        r725cmsn(24, 8),
        r725cmty(32, 1),
        r725cmsu(40, 8),
        r725cmal(48, 8),
        r725cmti(56, 8);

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

