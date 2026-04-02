/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf92;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class SubsystemSection
extends SmfData {
    private SubsystemSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int smf92typ() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public String smf92rvn() {
        return Util.ConvertEbcdic(this.data, 2, 2);
    }

    public String smf92pnm() {
        return Util.ConvertEbcdic(this.data, 4, 8);
    }

    public String smf92osl() {
        return Util.ConvertEbcdic(this.data, 12, 8);
    }

    public static SubsystemSection create(byte[] Data2, int offset, int length) {
        return new SubsystemSection(Data2, offset, length);
    }

    static enum Field {
        smf92typ(0, 2),
        smf92rvn(2, 2),
        smf92pnm(4, 8),
        smf92osl(12, 8);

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

