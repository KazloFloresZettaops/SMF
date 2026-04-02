/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42.subtype19;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class SysplexTotalBuffersBelowBar
extends SmfData {
    private SysplexTotalBuffersBelowBar(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public long smf42jrh() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public static SysplexTotalBuffersBelowBar create(byte[] Data2, int offset, int length) {
        return new SysplexTotalBuffersBelowBar(Data2, offset, length);
    }

    static enum Field {
        smf42jrh(0, 4);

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

