/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42.subtype19;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class SysplexAverageBufferPoolCountsBelowBar
extends SmfData {
    public static final int SMF420JB_LEN = 32;

    private SysplexAverageBufferPoolCountsBelowBar(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public long smf42jof() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public long smf42jog() {
        return Util.ConvertUnsignedBinary4(this.data, 4);
    }

    public long smf42joh() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public long smf42joj() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public long smf42jok() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public long smf42jol() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public static SysplexAverageBufferPoolCountsBelowBar create(byte[] Data2, int offset, int length) {
        return new SysplexAverageBufferPoolCountsBelowBar(Data2, offset, length);
    }

    static enum Field {
        smf42jof(0, 4),
        smf42jog(4, 4),
        smf42joh(8, 4),
        smf42joj(16, 4),
        smf42jok(20, 4),
        smf42jol(24, 4);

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

