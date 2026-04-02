/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf90;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.time.LocalDate;
import java.time.LocalTime;

public final class IplPromptSection
extends SmfData {
    private IplPromptSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public LocalTime smf90dtm() {
        return Util.EBCDIC8hh_mm_ss(this.data, 0);
    }

    public String smf90dtmRawValue() {
        return Util.ConvertEbcdic(this.data, 0, 8);
    }

    public String smf90rsn() {
        return Util.ConvertEbcdic(this.data, 8, 65);
    }

    public String smf90opr() {
        return Util.ConvertEbcdic(this.data, 73, 20);
    }

    public LocalTime smf90itm() {
        return Util.Binary4x100STime(this.data, 93);
    }

    public long smf90itmRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 93);
    }

    public LocalDate smf90dtt() {
        return Util.SMFDate(this.data, 97);
    }

    public int smf90dttRawValue() {
        return Util.ConvertPacked4(this.data, 97);
    }

    public static IplPromptSection create(byte[] Data2, int offset, int length) {
        return new IplPromptSection(Data2, offset, length);
    }

    static enum Field {
        smf90dtm(0, 8),
        smf90rsn(8, 65),
        smf90opr(73, 20),
        smf90itm(93, 4),
        smf90dtt(97, 4);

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

