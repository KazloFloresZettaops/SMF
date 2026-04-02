/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf74.subtype6;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class HfsGlobalBufferSection
extends SmfData {
    private HfsGlobalBufferSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int r746gsb() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public int r746gnds() {
        return Util.ConvertUnsignedBinary2(this.data, 2);
    }

    public long r746gsbp() {
        return Util.ConvertUnsignedBinary4(this.data, 4);
    }

    public long r746gsbf() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public double r746gbf() {
        return Util.ConvertLongFPHex(this.data, 16);
    }

    public double r746gbnf() {
        return Util.ConvertLongFPHex(this.data, 24);
    }

    public static HfsGlobalBufferSection create(byte[] Data2, int offset, int length) {
        return new HfsGlobalBufferSection(Data2, offset, length);
    }

    static enum Field {
        r746gsb(0, 2),
        r746gnds(2, 2),
        r746gsbp(4, 4),
        r746gsbf(8, 4),
        r746gbf(16, 8),
        r746gbnf(24, 8);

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

