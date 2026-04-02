/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42.subtype19;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class SysplexTotalBufferPoolCountsBelowBar
extends SmfData {
    private SysplexTotalBufferPoolCountsBelowBar(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public long smf42jrj() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public long smf42jrk() {
        return Util.ConvertUnsignedBinary4(this.data, 4);
    }

    public long smf42jrl() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public long smf42jrn() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public long smf42jro() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public long smf42jrp() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public static SysplexTotalBufferPoolCountsBelowBar create(byte[] Data2, int offset, int length) {
        return new SysplexTotalBufferPoolCountsBelowBar(Data2, offset, length);
    }

    static enum Field {
        smf42jrj(0, 4),
        smf42jrk(4, 4),
        smf42jrl(8, 4),
        smf42jrn(16, 4),
        smf42jro(20, 4),
        smf42jrp(24, 4);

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

