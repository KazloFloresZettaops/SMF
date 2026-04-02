/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf90;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;
import java.time.ZonedDateTime;

public final class InstallServiceDefinitionSection
extends SmfData {
    private InstallServiceDefinitionSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public String smf90idn() {
        return Util.ConvertEbcdic(this.data, 0, 8);
    }

    public ZonedDateTime smf90tdi() {
        return Util.Binary8xStckTime(this.data, 8);
    }

    public BigInteger smf90tdiRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 8);
    }

    public String smf90idu() {
        return Util.ConvertEbcdic(this.data, 16, 8);
    }

    public String smf90ids() {
        return Util.ConvertEbcdic(this.data, 24, 8);
    }

    public static InstallServiceDefinitionSection create(byte[] Data2, int offset, int length) {
        return new InstallServiceDefinitionSection(Data2, offset, length);
    }

    static enum Field {
        smf90idn(0, 8),
        smf90tdi(8, 8),
        smf90idu(16, 8),
        smf90ids(24, 8);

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

