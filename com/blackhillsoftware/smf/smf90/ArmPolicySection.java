/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf90;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class ArmPolicySection
extends SmfData {
    private ArmPolicySection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public String smf90pn7() {
        return Util.ConvertEbcdic(this.data, 0, 8);
    }

    public String smf90ps7() {
        return Util.ConvertEbcdic(this.data, 8, 8);
    }

    public static ArmPolicySection create(byte[] Data2, int offset, int length) {
        return new ArmPolicySection(Data2, offset, length);
    }

    static enum Field {
        smf90pn7(0, 8),
        smf90ps7(8, 8);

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

