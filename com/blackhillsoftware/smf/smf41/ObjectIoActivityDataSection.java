/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf41;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class ObjectIoActivityDataSection
extends SmfData {
    private ObjectIoActivityDataSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public long smf41brd() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public long smf41bwr() {
        return Util.ConvertUnsignedBinary4(this.data, 4);
    }

    public long smf41brr() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public long smf41inc() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public long smf41ouc() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public static ObjectIoActivityDataSection create(byte[] Data2, int offset, int length) {
        return new ObjectIoActivityDataSection(Data2, offset, length);
    }

    static enum Field {
        smf41brd(0, 4),
        smf41bwr(4, 4),
        smf41brr(8, 4),
        smf41inc(12, 4),
        smf41ouc(16, 4);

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

