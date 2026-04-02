/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class Subtype25Header
extends SmfData {
    public static final int SMF42QL = 24;

    private Subtype25Header(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int smf42qn1() {
        return Util.ConvertSignedBinary4(this.data, 0);
    }

    public int smf42qn2() {
        return Util.ConvertUnsignedBinary2(this.data, 4);
    }

    public int smf42qn3() {
        return Util.ConvertUnsignedBinary2(this.data, 6);
    }

    public int smf42qn4() {
        return Util.ConvertSignedBinary4(this.data, 8);
    }

    public int smf42qn5() {
        return Util.ConvertUnsignedBinary2(this.data, 12);
    }

    public int smf42qn6() {
        return Util.ConvertUnsignedBinary2(this.data, 14);
    }

    public int smf42qn7() {
        return Util.ConvertSignedBinary4(this.data, 16);
    }

    public int smf42qn8() {
        return Util.ConvertUnsignedBinary2(this.data, 20);
    }

    public int smf42qn9() {
        return Util.ConvertUnsignedBinary2(this.data, 22);
    }

    public static Subtype25Header create(byte[] Data2, int offset, int length) {
        return new Subtype25Header(Data2, offset, length);
    }

    static enum Field {
        smf42qn1(0, 4),
        smf42qn2(4, 2),
        smf42qn3(6, 2),
        smf42qn4(8, 4),
        smf42qn5(12, 2),
        smf42qn6(14, 2),
        smf42qn7(16, 4),
        smf42qn8(20, 2),
        smf42qn9(22, 2);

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

