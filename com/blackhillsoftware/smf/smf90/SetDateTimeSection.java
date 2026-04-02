/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf90;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.time.LocalDate;
import java.time.LocalTime;

public final class SetDateTimeSection
extends SmfData {
    private SetDateTimeSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public LocalTime smf90otm() {
        return Util.Binary4hhmmssth(this.data, 0);
    }

    public long smf90otmRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public LocalDate smf90odt() {
        return Util.SMFDate(this.data, 4);
    }

    public int smf90odtRawValue() {
        return Util.ConvertPacked4(this.data, 4);
    }

    public LocalTime smf90ntm() {
        return Util.Binary4hhmmssth(this.data, 8);
    }

    public long smf90ntmRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public LocalDate smf90ndt() {
        return Util.SMFDate(this.data, 12);
    }

    public int smf90ndtRawValue() {
        return Util.ConvertPacked4(this.data, 12);
    }

    public static SetDateTimeSection create(byte[] Data2, int offset, int length) {
        return new SetDateTimeSection(Data2, offset, length);
    }

    static enum Field {
        smf90otm(0, 4),
        smf90odt(4, 4),
        smf90ntm(8, 4),
        smf90ndt(12, 4);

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

