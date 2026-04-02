/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf78.subtype2;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;
import java.time.ZonedDateTime;

public final class Mixed3
extends SmfData {
    public static final int VSDCSING = 0;
    public static final int VSDCLEN = 40;

    private Mixed3(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public double vsdcmin() {
        return Util.ConvertLongFPHex(this.data, 0);
    }

    public ZonedDateTime vsdcntme() {
        return Util.Binary4HiStckTime(this.data, 8);
    }

    public BigInteger vsdcntmeRawValue() {
        return Util.ConvertBigInteger(this.data, 8, 4);
    }

    public double vsdcmax() {
        return Util.ConvertLongFPHex(this.data, 16);
    }

    public ZonedDateTime vsdcxtme() {
        return Util.Binary4HiStckTime(this.data, 24);
    }

    public BigInteger vsdcxtmeRawValue() {
        return Util.ConvertBigInteger(this.data, 24, 4);
    }

    public double vsdctotl() {
        return Util.ConvertLongFPHex(this.data, 32);
    }

    public static Mixed3 create(byte[] Data2, int offset, int length) {
        return new Mixed3(Data2, offset, length);
    }

    static enum Field {
        vsdcmin(0, 8),
        vsdcntme(8, 4),
        vsdcmax(16, 8),
        vsdcxtme(24, 4),
        vsdctotl(32, 8);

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

