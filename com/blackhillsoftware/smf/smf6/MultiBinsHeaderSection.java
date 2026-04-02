/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf6;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class MultiBinsHeaderSection
extends SmfData {
    private MultiBinsHeaderSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    static int findLength() {
        int result = 0;
        for (Field f : Field.values()) {
            int fieldend = f.offset + f.length;
            if (fieldend <= result) continue;
            result = fieldend;
        }
        return result;
    }

    public int smf6bnln() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public int smf6bnum() {
        return Util.ConvertUnsignedBinary2(this.data, 2);
    }

    public static MultiBinsHeaderSection create(byte[] Data2, int offset, int length) {
        return new MultiBinsHeaderSection(Data2, offset, length);
    }

    static enum Field {
        smf6bnln(0, 2),
        smf6bnum(2, 2);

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

