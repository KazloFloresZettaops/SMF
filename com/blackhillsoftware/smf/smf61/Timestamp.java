/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf61;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;
import java.time.ZonedDateTime;

public final class Timestamp
extends SmfData {
    private Timestamp(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public ZonedDateTime smf61ets() {
        return Util.Binary16StckeTime(this.data, 0);
    }

    public BigInteger smf61etsRawValue() {
        return Util.ConvertBigInteger(this.data, 0, 16);
    }

    public static Timestamp create(byte[] Data2, int offset, int length) {
        return new Timestamp(Data2, offset, length);
    }

    static enum Field {
        smf61ets(0, 16);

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

