/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf92;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;
import java.time.ZonedDateTime;

public final class MUnMap
extends SmfData {
    private MUnMap(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public ZonedDateTime smf92muto() {
        return Util.Binary8xStckTime(this.data, 0);
    }

    public BigInteger smf92mutoRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 0);
    }

    public ZonedDateTime smf92mutc() {
        return Util.Binary8xStckTime(this.data, 8);
    }

    public BigInteger smf92mutcRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 8);
    }

    public long smf92musz() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public long smf92mutk() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public long smf92muin() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public long smf92mudn() {
        return Util.ConvertUnsignedBinary4(this.data, 28);
    }

    public long smf92muir() {
        return Util.ConvertUnsignedBinary4(this.data, 32);
    }

    public long smf92muiw() {
        return Util.ConvertUnsignedBinary4(this.data, 36);
    }

    public long smf92mulsz() {
        return Util.ConvertUnsignedBinary8(this.data, 40);
    }

    public BigInteger smf92mulszAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 40);
    }

    public static MUnMap create(byte[] Data2, int offset, int length) {
        return new MUnMap(Data2, offset, length);
    }

    static enum Field {
        smf92muto(0, 8),
        smf92mutc(8, 8),
        smf92musz(16, 4),
        smf92mutk(20, 4),
        smf92muin(24, 4),
        smf92mudn(28, 4),
        smf92muir(32, 4),
        smf92muiw(36, 4),
        smf92mulsz(40, 8);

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

