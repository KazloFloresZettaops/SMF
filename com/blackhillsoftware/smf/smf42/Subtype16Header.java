/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class Subtype16Header
extends SmfData {
    public static final int SMF42LG = 32;

    private Subtype16Header(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int smf42gd1() {
        return Util.ConvertSignedBinary4(this.data, 0);
    }

    public int smf42gd2() {
        return Util.ConvertUnsignedBinary2(this.data, 4);
    }

    public int smf42gd3() {
        return Util.ConvertUnsignedBinary2(this.data, 6);
    }

    public int smf42gd4() {
        return Util.ConvertSignedBinary4(this.data, 8);
    }

    public int smf42gd5() {
        return Util.ConvertUnsignedBinary2(this.data, 12);
    }

    public int smf42gd6() {
        return Util.ConvertUnsignedBinary2(this.data, 14);
    }

    public int smf2agd1() {
        return Util.ConvertSignedBinary4(this.data, 16);
    }

    public int smf2agd2() {
        return Util.ConvertUnsignedBinary2(this.data, 20);
    }

    public int smf2agd3() {
        return Util.ConvertUnsignedBinary2(this.data, 22);
    }

    public int smf2agd4() {
        return Util.ConvertSignedBinary4(this.data, 24);
    }

    public int smf2agd5() {
        return Util.ConvertUnsignedBinary2(this.data, 28);
    }

    public int smf2agd6() {
        return Util.ConvertUnsignedBinary2(this.data, 30);
    }

    public static Subtype16Header create(byte[] Data2, int offset, int length) {
        return new Subtype16Header(Data2, offset, length);
    }

    static enum Field {
        smf42gd1(0, 4),
        smf42gd2(4, 2),
        smf42gd3(6, 2),
        smf42gd4(8, 4),
        smf42gd5(12, 2),
        smf42gd6(14, 2),
        smf2agd1(16, 4),
        smf2agd2(20, 2),
        smf2agd3(22, 2),
        smf2agd4(24, 4),
        smf2agd5(28, 2),
        smf2agd6(30, 2);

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

