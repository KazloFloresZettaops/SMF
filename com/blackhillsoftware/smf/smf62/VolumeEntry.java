/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf62;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class VolumeEntry
extends SmfData {
    static final int VOLUMEENTRYLENGTH = 10;

    private VolumeEntry(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public String smf62vsr() {
        return Util.ConvertEbcdic(this.data, 0, 6);
    }

    public long smf62dty() {
        return Util.ConvertUnsignedBinary4(this.data, 6);
    }

    public static VolumeEntry create(byte[] Data2, int offset, int length) {
        return new VolumeEntry(Data2, offset, length);
    }

    static enum Field {
        smf62vsr(0, 6),
        smf62dty(6, 4);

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

