/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42.subtype19;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class SystemAverageBufferPoolCountsAboveBar
extends SmfData {
    private SystemAverageBufferPoolCountsAboveBar(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public long smf2ajpz() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public long smf2ajqa() {
        return Util.ConvertUnsignedBinary4(this.data, 4);
    }

    public long smf2ajqb() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public long smf2ajqc() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public long smf2ajqd() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public long smf2ajqf() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public static SystemAverageBufferPoolCountsAboveBar create(byte[] Data2, int offset, int length) {
        return new SystemAverageBufferPoolCountsAboveBar(Data2, offset, length);
    }

    static enum Field {
        smf2ajpz(0, 4),
        smf2ajqa(4, 4),
        smf2ajqb(8, 4),
        smf2ajqc(16, 4),
        smf2ajqd(20, 4),
        smf2ajqf(24, 4);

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

