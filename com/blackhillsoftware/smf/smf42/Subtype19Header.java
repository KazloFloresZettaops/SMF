/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class Subtype19Header
extends SmfData {
    public static final int SMF42LJ = 32;

    private Subtype19Header(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int smf42jn1() {
        return Util.ConvertSignedBinary4(this.data, 0);
    }

    public int smf42jn2() {
        return Util.ConvertUnsignedBinary2(this.data, 4);
    }

    public int smf42jn3() {
        return Util.ConvertUnsignedBinary2(this.data, 6);
    }

    public int smf42jn4() {
        return Util.ConvertSignedBinary4(this.data, 8);
    }

    public int smf42jn5() {
        return Util.ConvertUnsignedBinary2(this.data, 12);
    }

    public int smf42jn6() {
        return Util.ConvertUnsignedBinary2(this.data, 14);
    }

    public int smf2ajn1() {
        return Util.ConvertSignedBinary4(this.data, 16);
    }

    public int smf2ajn2() {
        return Util.ConvertUnsignedBinary2(this.data, 20);
    }

    public int smf2ajn3() {
        return Util.ConvertUnsignedBinary2(this.data, 22);
    }

    public int smf2ajn4() {
        return Util.ConvertSignedBinary4(this.data, 24);
    }

    public int smf2ajn5() {
        return Util.ConvertUnsignedBinary2(this.data, 28);
    }

    public int smf2ajn6() {
        return Util.ConvertUnsignedBinary2(this.data, 30);
    }

    public static Subtype19Header create(byte[] Data2, int offset, int length) {
        return new Subtype19Header(Data2, offset, length);
    }

    static enum Field {
        smf42jn1(0, 4),
        smf42jn2(4, 2),
        smf42jn3(6, 2),
        smf42jn4(8, 4),
        smf42jn5(12, 2),
        smf42jn6(14, 2),
        smf2ajn1(16, 4),
        smf2ajn2(20, 2),
        smf2ajn3(22, 2),
        smf2ajn4(24, 4),
        smf2ajn5(28, 2),
        smf2ajn6(30, 2);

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

