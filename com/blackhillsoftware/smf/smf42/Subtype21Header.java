/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class Subtype21Header
extends SmfData {
    public static final int SMF42LL = 24;

    private Subtype21Header(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int smf42ln1() {
        return Util.ConvertSignedBinary4(this.data, 0);
    }

    public int smf42ln2() {
        return Util.ConvertUnsignedBinary2(this.data, 4);
    }

    public int smf42ln3() {
        return Util.ConvertUnsignedBinary2(this.data, 6);
    }

    public int smf42ln4() {
        return Util.ConvertSignedBinary4(this.data, 8);
    }

    public int smf42ln5() {
        return Util.ConvertUnsignedBinary2(this.data, 12);
    }

    public int smf42ln6() {
        return Util.ConvertUnsignedBinary2(this.data, 14);
    }

    public int smf42ln7() {
        return Util.ConvertSignedBinary4(this.data, 16);
    }

    public int smf42ln8() {
        return Util.ConvertUnsignedBinary2(this.data, 20);
    }

    public int smf42ln9() {
        return Util.ConvertUnsignedBinary2(this.data, 22);
    }

    public static Subtype21Header create(byte[] Data2, int offset, int length) {
        return new Subtype21Header(Data2, offset, length);
    }

    static enum Field {
        smf42ln1(0, 4),
        smf42ln2(4, 2),
        smf42ln3(6, 2),
        smf42ln4(8, 4),
        smf42ln5(12, 2),
        smf42ln6(14, 2),
        smf42ln7(16, 4),
        smf42ln8(20, 2),
        smf42ln9(22, 2);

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

