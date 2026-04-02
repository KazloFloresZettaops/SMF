/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf14;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class PdseStatistics
extends SmfData {
    private PdseStatistics(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public long smf14drd() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public long smf14drdh() {
        return Util.ConvertUnsignedBinary4(this.data, 4);
    }

    public long smf14mrd() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public long smf14mrdh() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public long smf14mce() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public long smf14mst() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public long smf14mnc() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public long smf14mcf() {
        return Util.ConvertUnsignedBinary4(this.data, 28);
    }

    public static PdseStatistics create(byte[] Data2, int offset, int length) {
        return new PdseStatistics(Data2, offset, length);
    }

    static enum Field {
        smf14drd(0, 4),
        smf14drdh(4, 4),
        smf14mrd(8, 4),
        smf14mrdh(12, 4),
        smf14mce(16, 4),
        smf14mst(20, 4),
        smf14mnc(24, 4),
        smf14mcf(28, 4);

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

