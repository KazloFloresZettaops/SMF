/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class Subtype1Header
extends SmfData {
    public static final int SMF42L1 = 16;
    public static final int SMF42S1_LEN = 16;

    private Subtype1Header(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int smf42bmo() {
        return Util.ConvertSignedBinary4(this.data, 0);
    }

    public int smf42bml() {
        return Util.ConvertUnsignedBinary2(this.data, 4);
    }

    public int smf42bmn() {
        return Util.ConvertUnsignedBinary2(this.data, 6);
    }

    public int smf42sco() {
        return Util.ConvertSignedBinary4(this.data, 8);
    }

    public int smf42scl() {
        return Util.ConvertUnsignedBinary2(this.data, 12);
    }

    public int smf42scn() {
        return Util.ConvertUnsignedBinary2(this.data, 14);
    }

    public static Subtype1Header create(byte[] Data2, int offset, int length) {
        return new Subtype1Header(Data2, offset, length);
    }

    static enum Field {
        smf42bmo(0, 4),
        smf42bml(4, 2),
        smf42bmn(6, 2),
        smf42sco(8, 4),
        smf42scl(12, 2),
        smf42scn(14, 2);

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

