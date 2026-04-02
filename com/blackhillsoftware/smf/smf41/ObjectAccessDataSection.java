/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf41;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.time.LocalTime;

public final class ObjectAccessDataSection
extends SmfData {
    private ObjectAccessDataSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public String smf41dda() {
        return Util.ConvertEbcdic(this.data, 0, 8);
    }

    public long smf41aza() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public LocalTime smf41ata() {
        return Util.Binary4SecondsTime(this.data, 12);
    }

    public long smf41ataRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public int smf41tya() {
        return Util.ConvertUnsignedBinary1(this.data, 16);
    }

    public int smf41ama() {
        return Util.ConvertUnsignedBinary1(this.data, 17);
    }

    public String smf41jbn() {
        return Util.ConvertEbcdic(this.data, 18, 8);
    }

    public static ObjectAccessDataSection create(byte[] Data2, int offset, int length) {
        return new ObjectAccessDataSection(Data2, offset, length);
    }

    static enum Field {
        smf41dda(0, 8),
        smf41aza(8, 4),
        smf41ata(12, 4),
        smf41tya(16, 1),
        smf41ama(17, 1),
        smf41jbn(18, 8);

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

