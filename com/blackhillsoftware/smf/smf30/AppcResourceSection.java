/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf30;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class AppcResourceSection
extends SmfData {
    private AppcResourceSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public long smf30dc() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public long smf30dca() {
        return Util.ConvertUnsignedBinary4(this.data, 4);
    }

    public long smf30dsc() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public double smf30dds() {
        return Util.ConvertLongFPHex(this.data, 12);
    }

    public long smf30drc() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public double smf30ddr() {
        return Util.ConvertLongFPHex(this.data, 24);
    }

    public long smf30dac() {
        return Util.ConvertUnsignedBinary4(this.data, 32);
    }

    public long smf30dtr() {
        return Util.ConvertUnsignedBinary4(this.data, 36);
    }

    public static AppcResourceSection create(byte[] Data2, int offset, int length) {
        return new AppcResourceSection(Data2, offset, length);
    }

    static enum Field {
        smf30dc(0, 4),
        smf30dca(4, 4),
        smf30dsc(8, 4),
        smf30dds(12, 8),
        smf30drc(20, 4),
        smf30ddr(24, 8),
        smf30dac(32, 4),
        smf30dtr(36, 4);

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

