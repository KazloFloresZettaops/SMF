/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf72.subtype5;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;
import java.time.Duration;

public final class GrsLatchTypeData
extends SmfData {
    private GrsLatchTypeData(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public String r725lajn() {
        return Util.ConvertEbcdic(this.data, 0, 8);
    }

    public int r725lasp() {
        return Util.ConvertUnsignedBinary1(this.data, 11);
    }

    public int r725laas() {
        return Util.ConvertUnsignedBinary2(this.data, 12);
    }

    public long r725last() {
        return Util.ConvertSignedBinary8(this.data, 16);
    }

    public String r725lasn() {
        return Util.ConvertEbcdic(this.data, 24, 8);
    }

    public int r725laty() {
        return Util.ConvertUnsignedBinary1(this.data, 32);
    }

    public long r725lasu() {
        return Util.ConvertUnsignedBinary8(this.data, 40);
    }

    public BigInteger r725lasuAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 40);
    }

    public Duration r725lati() {
        return Util.Binary8MSSeconds(this.data, 48);
    }

    public double r725latiSeconds() {
        return Util.ToSeconds(this.r725lati());
    }

    public BigInteger r725latiRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 48);
    }

    public double r725lasqSecondsSq() {
        return Util.Binary16MSSquared(this.data, 56);
    }

    public BigInteger r725lasqRawValue() {
        return Util.ConvertBigInteger(this.data, 56, 16);
    }

    public static GrsLatchTypeData create(byte[] Data2, int offset, int length) {
        return new GrsLatchTypeData(Data2, offset, length);
    }

    static enum Field {
        r725lajn(0, 8),
        r725lasp(11, 1),
        r725laas(12, 2),
        r725last(16, 8),
        r725lasn(24, 8),
        r725laty(32, 1),
        r725lasu(40, 8),
        r725lati(48, 8),
        r725lasq(56, 16);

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

