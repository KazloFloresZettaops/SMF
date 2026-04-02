/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf74.subtype2;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class XcfControlDataSection
extends SmfData {
    private XcfControlDataSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int r742tsr() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public long r742stot() {
        return Util.ConvertUnsignedBinary4(this.data, 4);
    }

    public long r742snxt() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public long r742ptot() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public long r742pnxt() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public long r742mtot() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public long r742mnxt() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public static XcfControlDataSection create(byte[] Data2, int offset, int length) {
        return new XcfControlDataSection(Data2, offset, length);
    }

    static enum Field {
        r742tsr(0, 2),
        r742stot(4, 4),
        r742snxt(8, 4),
        r742ptot(12, 4),
        r742pnxt(16, 4),
        r742mtot(20, 4),
        r742mnxt(24, 4);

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

