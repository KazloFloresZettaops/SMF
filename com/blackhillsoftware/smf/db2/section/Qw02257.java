/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.db2.section;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.db2.SmfDb2Record;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;
import java.time.ZonedDateTime;

public final class Qw02257
extends SmfData {
    private Qw02257(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        super(Data2, offset, length);
    }

    public long qw02257Sgsz() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public long qw02257Blksz() {
        return Util.ConvertUnsignedBinary4(this.data, 4);
    }

    public long qw02257Tstg() {
        return Util.ConvertUnsignedBinary8(this.data, 8);
    }

    public BigInteger qw02257TstgAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 8);
    }

    public ZonedDateTime qw02257Time() {
        return Util.Binary16StckeTime(this.data, 16);
    }

    public BigInteger qw02257TimeRawValue() {
        return Util.ConvertBigInteger(this.data, 16, 16);
    }

    public long qw02257Frch() {
        return Util.ConvertUnsignedBinary8(this.data, 32);
    }

    public BigInteger qw02257FrchAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 32);
    }

    public long qw02257Disfch() {
        return Util.ConvertUnsignedBinary8(this.data, 40);
    }

    public BigInteger qw02257DisfchAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 40);
    }

    public long qw02257Disuse() {
        return Util.ConvertUnsignedBinary8(this.data, 48);
    }

    public BigInteger qw02257DisuseAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 48);
    }

    public static Qw02257 create(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        return new Qw02257(Data2, offset, length, parent);
    }

    static enum Field {
        qw02257Sgsz(0, 4),
        qw02257Blksz(4, 4),
        qw02257Tstg(8, 8),
        qw02257Time(16, 16),
        qw02257Frch(32, 8),
        qw02257Disfch(40, 8),
        qw02257Disuse(48, 8);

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

