/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf16;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class RecordLengthDistributionSection
extends SmfData {
    private RecordLengthDistributionSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public long icectr01() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public long icectr02() {
        return Util.ConvertUnsignedBinary4(this.data, 4);
    }

    public long icectr03() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public long icectr04() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public long icectr05() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public long icectr06() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public long icectr07() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public long icectr08() {
        return Util.ConvertUnsignedBinary4(this.data, 28);
    }

    public long icectr09() {
        return Util.ConvertUnsignedBinary4(this.data, 32);
    }

    public long icectr10() {
        return Util.ConvertUnsignedBinary4(this.data, 36);
    }

    public long icectr11() {
        return Util.ConvertUnsignedBinary4(this.data, 40);
    }

    public long icectr12() {
        return Util.ConvertUnsignedBinary4(this.data, 44);
    }

    public long icectr13() {
        return Util.ConvertUnsignedBinary4(this.data, 48);
    }

    public long icectr14() {
        return Util.ConvertUnsignedBinary4(this.data, 52);
    }

    public long icectr15() {
        return Util.ConvertUnsignedBinary4(this.data, 56);
    }

    public long icectr16() {
        return Util.ConvertUnsignedBinary4(this.data, 60);
    }

    public static RecordLengthDistributionSection create(byte[] Data2, int offset, int length) {
        return new RecordLengthDistributionSection(Data2, offset, length);
    }

    static enum Field {
        icectr01(0, 4),
        icectr02(4, 4),
        icectr03(8, 4),
        icectr04(12, 4),
        icectr05(16, 4),
        icectr06(20, 4),
        icectr07(24, 4),
        icectr08(28, 4),
        icectr09(32, 4),
        icectr10(36, 4),
        icectr11(40, 4),
        icectr12(44, 4),
        icectr13(48, 4),
        icectr14(52, 4),
        icectr15(56, 4),
        icectr16(60, 4);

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

