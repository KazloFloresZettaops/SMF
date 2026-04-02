/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf92;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;
import java.time.Duration;

public final class PerSystemTransmitReceiveEntry
extends SmfData {
    private PerSystemTransmitReceiveEntry(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public long smf92trtc() {
        return Util.ConvertUnsignedBinary8(this.data, 0);
    }

    public BigInteger smf92trtcAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 0);
    }

    public long smf92trrc() {
        return Util.ConvertUnsignedBinary8(this.data, 8);
    }

    public BigInteger smf92trrcAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 8);
    }

    public long smf92trtq() {
        return Util.ConvertUnsignedBinary8(this.data, 16);
    }

    public BigInteger smf92trtqAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 16);
    }

    public Duration smf92trtw() {
        return Util.Binary8USSeconds(this.data, 24);
    }

    public double smf92trtwSeconds() {
        return Util.ToSeconds(this.smf92trtw());
    }

    public BigInteger smf92trtwRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 24);
    }

    public Duration smf92trrw() {
        return Util.Binary8USSeconds(this.data, 32);
    }

    public double smf92trrwSeconds() {
        return Util.ToSeconds(this.smf92trrw());
    }

    public BigInteger smf92trrwRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 32);
    }

    public String smf92trsn() {
        return Util.ConvertEbcdic(this.data, 40, 52);
    }

    public static PerSystemTransmitReceiveEntry create(byte[] Data2, int offset, int length) {
        return new PerSystemTransmitReceiveEntry(Data2, offset, length);
    }

    static enum Field {
        smf92trtc(0, 8),
        smf92trrc(8, 8),
        smf92trtq(16, 8),
        smf92trtw(24, 8),
        smf92trrw(32, 8),
        smf92trsn(40, 52);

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

