/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf78.subtype2;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;
import java.time.ZonedDateTime;

public final class Mixed2
extends SmfData {
    public static final int VSDGSING = 0;
    public static final int VSDGLEN = 48;

    private Mixed2(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public double vsdgmin() {
        return Util.ConvertLongFPHex(this.data, 0);
    }

    public ZonedDateTime vsdgntme() {
        return Util.Binary4HiStckTime(this.data, 8);
    }

    public BigInteger vsdgntmeRawValue() {
        return Util.ConvertBigInteger(this.data, 8, 4);
    }

    public double vsdgmax() {
        return Util.ConvertLongFPHex(this.data, 16);
    }

    public ZonedDateTime vsdgxtme() {
        return Util.Binary4HiStckTime(this.data, 24);
    }

    public BigInteger vsdgxtmeRawValue() {
        return Util.ConvertBigInteger(this.data, 24, 4);
    }

    public double vsdgtotl() {
        return Util.ConvertLongFPHex(this.data, 32);
    }

    public double vsdghwm() {
        return Util.ConvertLongFPHex(this.data, 40);
    }

    public static Mixed2 create(byte[] Data2, int offset, int length) {
        return new Mixed2(Data2, offset, length);
    }

    static enum Field {
        vsdgmin(0, 8),
        vsdgntme(8, 4),
        vsdgmax(16, 8),
        vsdgxtme(24, 4),
        vsdgtotl(32, 8),
        vsdghwm(40, 8);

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

