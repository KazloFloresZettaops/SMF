/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf92;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class ThrashingFileEntry
extends SmfData {
    private ThrashingFileEntry(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public long smf92thin() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public long smf92thun() {
        return Util.ConvertUnsignedBinary4(this.data, 4);
    }

    public String smf92thm() {
        return Util.ConvertEbcdic(this.data, 8, 45);
    }

    public static ThrashingFileEntry create(byte[] Data2, int offset, int length) {
        return new ThrashingFileEntry(Data2, offset, length);
    }

    static enum Field {
        smf92thin(0, 4),
        smf92thun(4, 4),
        smf92thm(8, 45);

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

