/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42.subtype2;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class VolumeStatus
extends SmfData {
    public static final int SMF4202B_LEN = 16;

    private VolumeStatus(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public String smf42vol() {
        return Util.ConvertEbcdic(this.data, 0, 6);
    }

    public long smf42dev() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public int smf42db1() {
        return Util.ConvertUnsignedBinary1(this.data, 12);
    }

    public int smf42db2() {
        return Util.ConvertUnsignedBinary1(this.data, 13);
    }

    public static VolumeStatus create(byte[] Data2, int offset, int length) {
        return new VolumeStatus(Data2, offset, length);
    }

    static enum Field {
        smf42vol(0, 6),
        smf42dev(8, 4),
        smf42db1(12, 1),
        smf42db2(13, 1);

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

