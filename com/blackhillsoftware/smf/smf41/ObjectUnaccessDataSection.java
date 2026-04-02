/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf41;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.time.LocalTime;

public final class ObjectUnaccessDataSection
extends SmfData {
    private ObjectUnaccessDataSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public long smf41uzu() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public LocalTime smf41utu() {
        return Util.Binary4SecondsTime(this.data, 4);
    }

    public long smf41utuRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 4);
    }

    public static ObjectUnaccessDataSection create(byte[] Data2, int offset, int length) {
        return new ObjectUnaccessDataSection(Data2, offset, length);
    }

    static enum Field {
        smf41uzu(0, 4),
        smf41utu(4, 4);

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

