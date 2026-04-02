/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf90;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class SmfDatasetSection
extends SmfData {
    private SmfDatasetSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public String smf90dsn() {
        return Util.ConvertEbcdic(this.data, 0, 44);
    }

    public static SmfDatasetSection create(byte[] Data2, int offset, int length) {
        return new SmfDatasetSection(Data2, offset, length);
    }

    static enum Field {
        smf90dsn(0, 44);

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

