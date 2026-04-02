/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.db2.section;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.db2.SmfDb2Record;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;
import java.time.ZonedDateTime;

public final class Qwar
extends SmfData {
    private Qwar(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        super(Data2, offset, length);
    }

    public BigInteger qwarace() {
        return Util.ConvertBigInteger(this.data, 0, 8);
    }

    public ZonedDateTime qwarbsc() {
        return Util.Binary8xStckTime(this.data, 8);
    }

    public BigInteger qwarbscRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 8);
    }

    public ZonedDateTime qwaresc() {
        return Util.Binary8xStckTime(this.data, 16);
    }

    public BigInteger qwarescRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 16);
    }

    public static Qwar create(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        return new Qwar(Data2, offset, length, parent);
    }

    static enum Field {
        qwarace(0, 8),
        qwarbsc(8, 8),
        qwaresc(16, 8);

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

