/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class Subtype27Header
extends SmfData {
    public static final int SMF4227LEN = 24;

    private Subtype27Header(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int smf4227r1() {
        return Util.ConvertSignedBinary4(this.data, 0);
    }

    public int smf4227r2() {
        return Util.ConvertUnsignedBinary2(this.data, 4);
    }

    public int smf4227r3() {
        return Util.ConvertUnsignedBinary2(this.data, 6);
    }

    public int smf4227r4() {
        return Util.ConvertSignedBinary4(this.data, 8);
    }

    public int smf4227r5() {
        return Util.ConvertUnsignedBinary2(this.data, 12);
    }

    public int smf4227r6() {
        return Util.ConvertUnsignedBinary2(this.data, 14);
    }

    public int smf4227r7() {
        return Util.ConvertSignedBinary4(this.data, 16);
    }

    public int smf4227r8() {
        return Util.ConvertUnsignedBinary2(this.data, 20);
    }

    public int smf4227r9() {
        return Util.ConvertUnsignedBinary2(this.data, 22);
    }

    public static Subtype27Header create(byte[] Data2, int offset, int length) {
        return new Subtype27Header(Data2, offset, length);
    }

    static enum Field {
        smf4227r1(0, 4),
        smf4227r2(4, 2),
        smf4227r3(6, 2),
        smf4227r4(8, 4),
        smf4227r5(12, 2),
        smf4227r6(14, 2),
        smf4227r7(16, 4),
        smf4227r8(20, 2),
        smf4227r9(22, 2);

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

