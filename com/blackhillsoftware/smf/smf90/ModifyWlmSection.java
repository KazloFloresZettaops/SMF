/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf90;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;
import java.time.ZonedDateTime;

public final class ModifyWlmSection
extends SmfData {
    private ModifyWlmSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public ZonedDateTime smf90mtd() {
        return Util.Binary8xStckTime(this.data, 4);
    }

    public BigInteger smf90mtdRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 4);
    }

    public String smf90nsp() {
        return Util.ConvertEbcdic(this.data, 12, 8);
    }

    public ZonedDateTime smf90tpa() {
        return Util.Binary8xStckTime(this.data, 20);
    }

    public BigInteger smf90tpaRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 20);
    }

    public String smf90ipu() {
        return Util.ConvertEbcdic(this.data, 28, 8);
    }

    public String smf90sna() {
        return Util.ConvertEbcdic(this.data, 36, 8);
    }

    public String smf9025n() {
        return Util.ConvertEbcdic(this.data, 44, 8);
    }

    public ZonedDateTime smf9025t() {
        return Util.Binary8xStckTime(this.data, 52);
    }

    public BigInteger smf9025tRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 52);
    }

    public String smf9025u() {
        return Util.ConvertEbcdic(this.data, 60, 8);
    }

    public String smf9025s() {
        return Util.ConvertEbcdic(this.data, 68, 8);
    }

    public String smf90mou() {
        return Util.ConvertEbcdic(this.data, 76, 8);
    }

    public static ModifyWlmSection create(byte[] Data2, int offset, int length) {
        return new ModifyWlmSection(Data2, offset, length);
    }

    static enum Field {
        smf90mtd(4, 8),
        smf90nsp(12, 8),
        smf90tpa(20, 8),
        smf90ipu(28, 8),
        smf90sna(36, 8),
        smf9025n(44, 8),
        smf9025t(52, 8),
        smf9025u(60, 8),
        smf9025s(68, 8),
        smf90mou(76, 8);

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

