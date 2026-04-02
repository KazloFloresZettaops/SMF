/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf79;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class ReassemblyBlock
extends SmfData {
    private ReassemblyBlock(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int smf79rnn() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public int smf79rpp() {
        return Util.ConvertUnsignedBinary2(this.data, 2);
    }

    public static ReassemblyBlock create(byte[] Data2, int offset, int length) {
        return new ReassemblyBlock(Data2, offset, length);
    }

    static enum Field {
        smf79rnn(0, 2),
        smf79rpp(2, 2);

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

