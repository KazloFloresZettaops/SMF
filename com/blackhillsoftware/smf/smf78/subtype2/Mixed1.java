/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf78.subtype2;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;
import java.time.ZonedDateTime;

public final class Mixed1
extends SmfData {
    public static final int VSDSINGL = 0;
    public static final int VSDSLEN = 20;
    public static final int VSDATLEN = 40;

    private Mixed1(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public long vsdbmin() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public ZonedDateTime vsdbntme() {
        return Util.Binary4HiStckTime(this.data, 4);
    }

    public BigInteger vsdbntmeRawValue() {
        return Util.ConvertBigInteger(this.data, 4, 4);
    }

    public long vsdbmax() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public ZonedDateTime vsdbxtme() {
        return Util.Binary4HiStckTime(this.data, 12);
    }

    public BigInteger vsdbxtmeRawValue() {
        return Util.ConvertBigInteger(this.data, 12, 4);
    }

    public double vsdbtotl() {
        return Util.ConvertShortFPHex(this.data, 16);
    }

    public long vsdamin() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public ZonedDateTime vsdantme() {
        return Util.Binary4HiStckTime(this.data, 24);
    }

    public BigInteger vsdantmeRawValue() {
        return Util.ConvertBigInteger(this.data, 24, 4);
    }

    public long vsdamax() {
        return Util.ConvertUnsignedBinary4(this.data, 28);
    }

    public ZonedDateTime vsdaxtme() {
        return Util.Binary4HiStckTime(this.data, 32);
    }

    public BigInteger vsdaxtmeRawValue() {
        return Util.ConvertBigInteger(this.data, 32, 4);
    }

    public double vsdatotl() {
        return Util.ConvertShortFPHex(this.data, 36);
    }

    public static Mixed1 create(byte[] Data2, int offset, int length) {
        return new Mixed1(Data2, offset, length);
    }

    static enum Field {
        vsdbmin(0, 4),
        vsdbntme(4, 4),
        vsdbmax(8, 4),
        vsdbxtme(12, 4),
        vsdbtotl(16, 4),
        vsdamin(20, 4),
        vsdantme(24, 4),
        vsdamax(28, 4),
        vsdaxtme(32, 4),
        vsdatotl(36, 4);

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

