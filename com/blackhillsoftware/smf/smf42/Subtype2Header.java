/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class Subtype2Header
extends SmfData {
    public static final int SMF42L2 = 16;
    public static final int SMF42S2_LEN = 16;

    private Subtype2Header(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int smf42cuo() {
        return Util.ConvertSignedBinary4(this.data, 0);
    }

    public int smf42cul() {
        return Util.ConvertUnsignedBinary2(this.data, 4);
    }

    public int smf42cun() {
        return Util.ConvertUnsignedBinary2(this.data, 6);
    }

    public int smf42vlo() {
        return Util.ConvertSignedBinary4(this.data, 8);
    }

    public int smf42vll() {
        return Util.ConvertUnsignedBinary2(this.data, 12);
    }

    public int smf42vln() {
        return Util.ConvertUnsignedBinary2(this.data, 14);
    }

    public static Subtype2Header create(byte[] Data2, int offset, int length) {
        return new Subtype2Header(Data2, offset, length);
    }

    static enum Field {
        smf42cuo(0, 4),
        smf42cul(4, 2),
        smf42cun(6, 2),
        smf42vlo(8, 4),
        smf42vll(12, 2),
        smf42vln(14, 2);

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

