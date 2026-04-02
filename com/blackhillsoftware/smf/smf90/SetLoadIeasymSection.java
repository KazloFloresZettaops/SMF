/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf90;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;
import java.time.ZonedDateTime;

public final class SetLoadIeasymSection
extends SmfData {
    private SetLoadIeasymSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public ZonedDateTime smf90t35Timestamp() {
        return Util.Binary8xStckTime(this.data, 0);
    }

    public BigInteger smf90t35TimestampRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 0);
    }

    public long smf90t35ConsId() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public String smf90t35LoadxxName() {
        return Util.ConvertEbcdic(this.data, 12, 8);
    }

    public String smf90t35IeasymStatement() {
        return Util.ConvertEbcdic(this.data, 20, 72);
    }

    public static SetLoadIeasymSection create(byte[] Data2, int offset, int length) {
        return new SetLoadIeasymSection(Data2, offset, length);
    }

    static enum Field {
        smf90t35Timestamp(0, 8),
        smf90t35ConsId(8, 4),
        smf90t35LoadxxName(12, 8),
        smf90t35IeasymStatement(20, 72);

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

