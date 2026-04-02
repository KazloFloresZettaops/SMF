/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf92;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;
import java.time.ZonedDateTime;

public final class MetadataCacheStatistics
extends SmfData {
    private MetadataCacheStatistics(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public ZonedDateTime smf92mct() {
        return Util.Binary16StckeTime(this.data, 0);
    }

    public BigInteger smf92mctRawValue() {
        return Util.ConvertBigInteger(this.data, 0, 16);
    }

    public long smf92mcb() {
        return Util.ConvertUnsignedBinary8(this.data, 16);
    }

    public BigInteger smf92mcbAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 16);
    }

    public long smf92mclk() {
        return Util.ConvertUnsignedBinary8(this.data, 24);
    }

    public BigInteger smf92mclkAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 24);
    }

    public long smf92mcht() {
        return Util.ConvertUnsignedBinary8(this.data, 32);
    }

    public BigInteger smf92mchtAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 32);
    }

    public long smf92mcwp() {
        return Util.ConvertUnsignedBinary8(this.data, 40);
    }

    public BigInteger smf92mcwpAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 40);
    }

    public long smf92mcpw() {
        return Util.ConvertUnsignedBinary8(this.data, 48);
    }

    public BigInteger smf92mcpwAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 48);
    }

    public long smf92mcbs() {
        return Util.ConvertUnsignedBinary4(this.data, 56);
    }

    public static MetadataCacheStatistics create(byte[] Data2, int offset, int length) {
        return new MetadataCacheStatistics(Data2, offset, length);
    }

    static enum Field {
        smf92mct(0, 16),
        smf92mcb(16, 8),
        smf92mclk(24, 8),
        smf92mcht(32, 8),
        smf92mcwp(40, 8),
        smf92mcpw(48, 8),
        smf92mcbs(56, 4);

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

