/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42.subtype19;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class SysplexAverageBufferPoolCountsAboveBar
extends SmfData {
    public static final int SMF2A0JB_LEN = 32;

    private SysplexAverageBufferPoolCountsAboveBar(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public long smf2ajof() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public long smf2ajog() {
        return Util.ConvertUnsignedBinary4(this.data, 4);
    }

    public long smf2ajoh() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public long smf2ajoj() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public long smf2ajok() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public long smf2ajol() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public static SysplexAverageBufferPoolCountsAboveBar create(byte[] Data2, int offset, int length) {
        return new SysplexAverageBufferPoolCountsAboveBar(Data2, offset, length);
    }

    static enum Field {
        smf2ajof(0, 4),
        smf2ajog(4, 4),
        smf2ajoh(8, 4),
        smf2ajoj(16, 4),
        smf2ajok(20, 4),
        smf2ajol(24, 4);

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

