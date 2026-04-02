/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf72.subtype5;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;
import java.time.Duration;

public final class GrsEnqueueData
extends SmfData {
    private GrsEnqueueData(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public BigInteger r725enky() {
        return Util.ConvertBigInteger(this.data, 0, 16);
    }

    public String r725enjn() {
        return Util.ConvertEbcdic(this.data, 0, 8);
    }

    public int r725ensp() {
        return Util.ConvertUnsignedBinary1(this.data, 11);
    }

    public int r725enas() {
        return Util.ConvertUnsignedBinary2(this.data, 12);
    }

    public long r725enst() {
        return Util.ConvertSignedBinary8(this.data, 16);
    }

    public String r725ensn() {
        return Util.ConvertEbcdic(this.data, 24, 8);
    }

    public int r725ensc() {
        return Util.ConvertUnsignedBinary1(this.data, 32);
    }

    public long r725enrc() {
        return Util.ConvertUnsignedBinary8(this.data, 40);
    }

    public BigInteger r725enrcAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 40);
    }

    public long r725ensu() {
        return Util.ConvertUnsignedBinary8(this.data, 48);
    }

    public BigInteger r725ensuAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 48);
    }

    public Duration r725enti() {
        return Util.Binary8MSSeconds(this.data, 56);
    }

    public double r725entiSeconds() {
        return Util.ToSeconds(this.r725enti());
    }

    public BigInteger r725entiRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 56);
    }

    public double r725ensqSecondsSq() {
        return Util.Binary16MSSquared(this.data, 64);
    }

    public BigInteger r725ensqRawValue() {
        return Util.ConvertBigInteger(this.data, 64, 16);
    }

    public static GrsEnqueueData create(byte[] Data2, int offset, int length) {
        return new GrsEnqueueData(Data2, offset, length);
    }

    static enum Field {
        r725enky(0, 16),
        r725enjn(0, 8),
        r725ensp(11, 1),
        r725enas(12, 2),
        r725enst(16, 8),
        r725ensn(24, 8),
        r725ensc(32, 1),
        r725enrc(40, 8),
        r725ensu(48, 8),
        r725enti(56, 8),
        r725ensq(64, 16);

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

