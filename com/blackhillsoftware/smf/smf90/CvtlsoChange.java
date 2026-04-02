/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf90;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.time.ZoneOffset;

public final class CvtlsoChange
extends SmfData {
    private CvtlsoChange(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public ZoneOffset smf90t41OldCvtlso() {
        return Util.Binary8_STCK_GMT_Offset(this.data, 0);
    }

    public long smf90t41OldCvtlsoRawValue() {
        return Util.ConvertSignedBinary8(this.data, 0);
    }

    public ZoneOffset smf90t41NewCvtlso() {
        return Util.Binary8_STCK_GMT_Offset(this.data, 8);
    }

    public long smf90t41NewCvtlsoRawValue() {
        return Util.ConvertSignedBinary8(this.data, 8);
    }

    public static CvtlsoChange create(byte[] Data2, int offset, int length) {
        return new CvtlsoChange(Data2, offset, length);
    }

    static enum Field {
        smf90t41OldCvtlso(0, 8),
        smf90t41NewCvtlso(8, 8);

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

