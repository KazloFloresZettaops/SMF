/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.db2.section;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.db2.SmfDb2Record;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;
import java.time.ZonedDateTime;

public final class Qw02254
extends SmfData {
    private int qwhsrn;

    private Qw02254(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        super(Data2, offset, length);
        this.qwhsrn = parent.qwhs().qwhsrn();
    }

    public long qw0225sc() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public long qw0225ls() {
        return Util.ConvertUnsignedBinary4(this.data, 4);
    }

    public long qw0225sx() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public long qw0225hs() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public long qw0225lc() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public long qw0225hc() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public long qw0225l2() {
        return Util.ConvertUnsignedBinary8(this.data, 24);
    }

    public BigInteger qw0225l2AsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 24);
    }

    public long qw0225h2() {
        return Util.ConvertUnsignedBinary8(this.data, 32);
    }

    public BigInteger qw0225h2AsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 32);
    }

    public ZonedDateTime qw0225ht() {
        return Util.Binary8xStckTime(this.data, 40);
    }

    public BigInteger qw0225htRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 40);
    }

    public long qw0225s2() {
        return Util.ConvertUnsignedBinary8(this.data, 48);
    }

    public BigInteger qw0225s2AsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 48);
    }

    public long qw0225f1() {
        return Util.ConvertUnsignedBinary8(this.data, 56);
    }

    public BigInteger qw0225f1AsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 56);
    }

    public long qw0225f2() {
        return Util.ConvertUnsignedBinary8(this.data, 64);
    }

    public BigInteger qw0225f2AsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 64);
    }

    public long qw0225sc8() {
        return Util.ConvertUnsignedBinary8(this.data, 72);
    }

    public BigInteger qw0225sc8AsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 72);
    }

    public long qw0225ls8() {
        return Util.ConvertUnsignedBinary8(this.data, 80);
    }

    public BigInteger qw0225ls8AsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 80);
    }

    public long qw0225sx8() {
        return Util.ConvertUnsignedBinary8(this.data, 88);
    }

    public BigInteger qw0225sx8AsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 88);
    }

    public long qw0225hs8() {
        return Util.ConvertUnsignedBinary8(this.data, 96);
    }

    public BigInteger qw0225hs8AsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 96);
    }

    public long qw0225dmh() {
        return this.qwhsrn > 161 ? Util.ConvertUnsignedBinary8(this.data, 104) : Util.ConvertUnsignedBinary8(this.data, 72);
    }

    public BigInteger qw0225dmhAsBigInteger() {
        return this.qwhsrn > 161 ? Util.ConvertUnsignedBinary8BigInteger(this.data, 104) : Util.ConvertUnsignedBinary8BigInteger(this.data, 72);
    }

    public static Qw02254 create(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        return new Qw02254(Data2, offset, length, parent);
    }

    static enum Field {
        qw0225sc(0, 4),
        qw0225ls(4, 4),
        qw0225sx(8, 4),
        qw0225hs(12, 4),
        qw0225lc(16, 4),
        qw0225hc(20, 4),
        qw0225l2(24, 8),
        qw0225h2(32, 8),
        qw0225ht(40, 8),
        qw0225s2(48, 8),
        qw0225f1(56, 8),
        qw0225f2(64, 8),
        qw0225sc8(72, 8),
        qw0225ls8(80, 8),
        qw0225sx8(88, 8),
        qw0225hs8(96, 8),
        qw0225dmh(104, 8);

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

