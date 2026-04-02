/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf92;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class CacheSpaceEntry
extends SmfData {
    private CacheSpaceEntry(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public String smf92dsnam() {
        return Util.ConvertEbcdic(this.data, 0, 8);
    }

    public long smf92dsas() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public long smf92dsfr() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public static CacheSpaceEntry create(byte[] Data2, int offset, int length) {
        return new CacheSpaceEntry(Data2, offset, length);
    }

    static enum Field {
        smf92dsnam(0, 8),
        smf92dsas(8, 4),
        smf92dsfr(12, 4);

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

