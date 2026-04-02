/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf30;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class AppcCumulativeResourceSection
extends SmfData {
    private AppcCumulativeResourceSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public long smf30cn() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public long smf30cna() {
        return Util.ConvertUnsignedBinary4(this.data, 4);
    }

    public long smf30sen() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public double smf30dat() {
        return Util.ConvertLongFPHex(this.data, 12);
    }

    public long smf30rec() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public double smf30dar() {
        return Util.ConvertLongFPHex(this.data, 24);
    }

    public long smf30tac() {
        return Util.ConvertUnsignedBinary4(this.data, 32);
    }

    public long smf30atr() {
        return Util.ConvertUnsignedBinary4(this.data, 36);
    }

    public static AppcCumulativeResourceSection create(byte[] Data2, int offset, int length) {
        return new AppcCumulativeResourceSection(Data2, offset, length);
    }

    static enum Field {
        smf30cn(0, 4),
        smf30cna(4, 4),
        smf30sen(8, 4),
        smf30dat(12, 8),
        smf30rec(20, 4),
        smf30dar(24, 8),
        smf30tac(32, 4),
        smf30atr(36, 4);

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

