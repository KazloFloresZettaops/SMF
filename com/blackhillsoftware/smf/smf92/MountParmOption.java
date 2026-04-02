/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf92;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class MountParmOption
extends SmfData {
    private MountParmOption(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int smf92mol() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    static int smf92mol(byte[] data, int offset) {
        return Util.ConvertUnsignedBinary2(data, offset + Field.smf92mol.offset);
    }

    public String smf92mon() {
        if (this.data.length >= 2 + this.smf92mol()) {
            return Util.ConvertEbcdic(this.data, 2, this.smf92mol());
        }
        return null;
    }

    public static MountParmOption create(byte[] Data2, int offset, int length) {
        return new MountParmOption(Data2, offset, length);
    }

    static enum Field {
        smf92mol(0, 2),
        smf92mon(2, 0);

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

