/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42.subtype19;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class SysplexTotalBufferPoolCountsAboveBar
extends SmfData {
    private SysplexTotalBufferPoolCountsAboveBar(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public long smf2ajrj() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public long smf2ajrk() {
        return Util.ConvertUnsignedBinary4(this.data, 4);
    }

    public long smf2ajrl() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public long smf2ajrn() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public long smf2ajro() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public long smf2ajrp() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public static SysplexTotalBufferPoolCountsAboveBar create(byte[] Data2, int offset, int length) {
        return new SysplexTotalBufferPoolCountsAboveBar(Data2, offset, length);
    }

    static enum Field {
        smf2ajrj(0, 4),
        smf2ajrk(4, 4),
        smf2ajrl(8, 4),
        smf2ajrn(16, 4),
        smf2ajro(20, 4),
        smf2ajrp(24, 4);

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

