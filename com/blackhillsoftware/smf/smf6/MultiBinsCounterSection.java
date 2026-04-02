/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf6;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class MultiBinsCounterSection
extends SmfData {
    private MultiBinsCounterSection(byte[] Data2, int offset, int length) {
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

    public int smf6bnno() {
        return Util.ConvertUnsignedBinary1(this.data, 0);
    }

    public int smf6bnct() {
        return Util.ConvertUnsignedBinary3(this.data, 1);
    }

    public int smf6bnle() {
        return Util.ConvertUnsignedBinary2(this.data, 4);
    }

    public int smf6bnwi() {
        return Util.ConvertUnsignedBinary2(this.data, 6);
    }

    public static MultiBinsCounterSection create(byte[] Data2, int offset, int length) {
        return new MultiBinsCounterSection(Data2, offset, length);
    }

    static enum Field {
        smf6bnno(0, 1),
        smf6bnct(1, 3),
        smf6bnle(4, 2),
        smf6bnwi(6, 2);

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

