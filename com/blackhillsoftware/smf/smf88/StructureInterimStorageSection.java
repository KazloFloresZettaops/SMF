/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf88;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class StructureInterimStorageSection
extends SmfData {
    private StructureInterimStorageSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public String smf88stn() {
        return Util.ConvertEbcdic(this.data, 0, 16);
    }

    public double smf88swb() {
        return Util.ConvertLongFPHex(this.data, 16);
    }

    public double smf88sib() {
        return Util.ConvertLongFPHex(this.data, 24);
    }

    public double smf88sab() {
        return Util.ConvertLongFPHex(this.data, 32);
    }

    public long smf88sii() {
        return Util.ConvertUnsignedBinary4(this.data, 44);
    }

    public long smf88sai() {
        return Util.ConvertUnsignedBinary4(this.data, 48);
    }

    public long smf88sc1() {
        return Util.ConvertUnsignedBinary4(this.data, 52);
    }

    public long smf88sc2() {
        return Util.ConvertUnsignedBinary4(this.data, 56);
    }

    public long smf88sc3() {
        return Util.ConvertUnsignedBinary4(this.data, 60);
    }

    public static StructureInterimStorageSection create(byte[] Data2, int offset, int length) {
        return new StructureInterimStorageSection(Data2, offset, length);
    }

    static enum Field {
        smf88stn(0, 16),
        smf88swb(16, 8),
        smf88sib(24, 8),
        smf88sab(32, 8),
        smf88sii(44, 4),
        smf88sai(48, 4),
        smf88sc1(52, 4),
        smf88sc2(56, 4),
        smf88sc3(60, 4);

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

