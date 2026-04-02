/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class Subtype4Header
extends SmfData {
    public static final int SMF42L4 = 24;
    public static final int SMF42S4_LEN = 24;

    private Subtype4Header(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int smf42cco() {
        return Util.ConvertSignedBinary4(this.data, 0);
    }

    public int smf42ccl() {
        return Util.ConvertUnsignedBinary2(this.data, 4);
    }

    public int smf42ccn() {
        return Util.ConvertUnsignedBinary2(this.data, 6);
    }

    public int smf42exo() {
        return Util.ConvertSignedBinary4(this.data, 8);
    }

    public int smf42exl() {
        return Util.ConvertUnsignedBinary2(this.data, 12);
    }

    public int smf42exn() {
        return Util.ConvertUnsignedBinary2(this.data, 14);
    }

    public int smf42vco() {
        return Util.ConvertSignedBinary4(this.data, 16);
    }

    public int smf42vcl() {
        return Util.ConvertUnsignedBinary2(this.data, 20);
    }

    public int smf42vcn() {
        return Util.ConvertUnsignedBinary2(this.data, 22);
    }

    public static Subtype4Header create(byte[] Data2, int offset, int length) {
        return new Subtype4Header(Data2, offset, length);
    }

    static enum Field {
        smf42cco(0, 4),
        smf42ccl(4, 2),
        smf42ccn(6, 2),
        smf42exo(8, 4),
        smf42exl(12, 2),
        smf42exn(14, 2),
        smf42vco(16, 4),
        smf42vcl(20, 2),
        smf42vcn(22, 2);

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

