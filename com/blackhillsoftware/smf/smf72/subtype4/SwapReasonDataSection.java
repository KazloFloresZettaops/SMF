/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf72.subtype4;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class SwapReasonDataSection
extends SmfData {
    private SwapReasonDataSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public long r724or1() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public long r724or2() {
        return Util.ConvertUnsignedBinary4(this.data, 4);
    }

    public long r724or3() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public long r724or4() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public long r724or5() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public long r724or6() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public long r724or7() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public long r724or8() {
        return Util.ConvertUnsignedBinary4(this.data, 28);
    }

    public long r724or9() {
        return Util.ConvertUnsignedBinary4(this.data, 32);
    }

    public long r724or10() {
        return Util.ConvertUnsignedBinary4(this.data, 36);
    }

    public long r724or11() {
        return Util.ConvertUnsignedBinary4(this.data, 40);
    }

    public long r724or12() {
        return Util.ConvertUnsignedBinary4(this.data, 44);
    }

    public long r724or13() {
        return Util.ConvertUnsignedBinary4(this.data, 48);
    }

    public long r724or14() {
        return Util.ConvertUnsignedBinary4(this.data, 52);
    }

    public long r724or15() {
        return Util.ConvertUnsignedBinary4(this.data, 56);
    }

    public long r724or16() {
        return Util.ConvertUnsignedBinary4(this.data, 60);
    }

    public long r724or17() {
        return Util.ConvertUnsignedBinary4(this.data, 64);
    }

    public long r724or18() {
        return Util.ConvertUnsignedBinary4(this.data, 68);
    }

    public long r724or7a() {
        return Util.ConvertUnsignedBinary4(this.data, 72);
    }

    public static SwapReasonDataSection create(byte[] Data2, int offset, int length) {
        return new SwapReasonDataSection(Data2, offset, length);
    }

    static enum Field {
        r724or1(0, 4),
        r724or2(4, 4),
        r724or3(8, 4),
        r724or4(12, 4),
        r724or5(16, 4),
        r724or6(20, 4),
        r724or7(24, 4),
        r724or8(28, 4),
        r724or9(32, 4),
        r724or10(36, 4),
        r724or11(40, 4),
        r724or12(44, 4),
        r724or13(48, 4),
        r724or14(52, 4),
        r724or15(56, 4),
        r724or16(60, 4),
        r724or17(64, 4),
        r724or18(68, 4),
        r724or7a(72, 4);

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

