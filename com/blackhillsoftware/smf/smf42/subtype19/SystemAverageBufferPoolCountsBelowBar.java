/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42.subtype19;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class SystemAverageBufferPoolCountsBelowBar
extends SmfData {
    private SystemAverageBufferPoolCountsBelowBar(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public long smf42jpz() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public long smf42jqa() {
        return Util.ConvertUnsignedBinary4(this.data, 4);
    }

    public long smf42jqb() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public long smf42jqc() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public long smf42jqd() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public long smf42jqf() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public static SystemAverageBufferPoolCountsBelowBar create(byte[] Data2, int offset, int length) {
        return new SystemAverageBufferPoolCountsBelowBar(Data2, offset, length);
    }

    static enum Field {
        smf42jpz(0, 4),
        smf42jqa(4, 4),
        smf42jqb(8, 4),
        smf42jqc(16, 4),
        smf42jqd(20, 4),
        smf42jqf(24, 4);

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

