/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class Subtype17Header
extends SmfData {
    public static final int SMF42LH = 16;

    private Subtype17Header(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int smf42hl1() {
        return Util.ConvertSignedBinary4(this.data, 0);
    }

    public int smf42hl2() {
        return Util.ConvertUnsignedBinary2(this.data, 4);
    }

    public int smf42hl3() {
        return Util.ConvertUnsignedBinary2(this.data, 6);
    }

    public int smf42hl4() {
        return Util.ConvertSignedBinary4(this.data, 8);
    }

    public int smf42hl5() {
        return Util.ConvertUnsignedBinary2(this.data, 12);
    }

    public int smf42hl6() {
        return Util.ConvertUnsignedBinary2(this.data, 14);
    }

    public static Subtype17Header create(byte[] Data2, int offset, int length) {
        return new Subtype17Header(Data2, offset, length);
    }

    static enum Field {
        smf42hl1(0, 4),
        smf42hl2(4, 2),
        smf42hl3(6, 2),
        smf42hl4(8, 4),
        smf42hl5(12, 2),
        smf42hl6(14, 2);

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

