/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf90;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;
import java.time.ZonedDateTime;

public final class SetPfkSection
extends SmfData {
    private SetPfkSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public ZonedDateTime smf90tpf() {
        return Util.Binary8xStckTime(this.data, 0);
    }

    public BigInteger smf90tpfRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 0);
    }

    public String smf90pfo() {
        return Util.ConvertEbcdic(this.data, 8, 8);
    }

    public String smf90pfn() {
        return Util.ConvertEbcdic(this.data, 16, 8);
    }

    public static SetPfkSection create(byte[] Data2, int offset, int length) {
        return new SetPfkSection(Data2, offset, length);
    }

    static enum Field {
        smf90tpf(0, 8),
        smf90pfo(8, 8),
        smf90pfn(16, 8);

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

