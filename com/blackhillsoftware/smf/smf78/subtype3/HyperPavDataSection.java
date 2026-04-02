/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf78.subtype3;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class HyperPavDataSection
extends SmfData {
    private HyperPavDataSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int r783hlcu() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public int r783hcu() {
        return Util.ConvertUnsignedBinary2(this.data, 2);
    }

    public double r783hnai() {
        return Util.ConvertShortFPHex(this.data, 8);
    }

    public double r783htio() {
        return Util.ConvertShortFPHex(this.data, 12);
    }

    public long r783haiu() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public long r783hcad() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public long r783hioq() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public double r783xanc() {
        return Util.ConvertShortFPHex(this.data, 40);
    }

    public double r783xauc() {
        return Util.ConvertShortFPHex(this.data, 44);
    }

    public double r783xnhc() {
        return Util.ConvertShortFPHex(this.data, 48);
    }

    public double r783xabc() {
        return Util.ConvertShortFPHex(this.data, 52);
    }

    public long r783xcbc() {
        return Util.ConvertUnsignedBinary4(this.data, 56);
    }

    public long r783xhbc() {
        return Util.ConvertUnsignedBinary4(this.data, 60);
    }

    public double r783xalc() {
        return Util.ConvertShortFPHex(this.data, 64);
    }

    public long r783xclc() {
        return Util.ConvertUnsignedBinary4(this.data, 68);
    }

    public long r783xhlc() {
        return Util.ConvertUnsignedBinary4(this.data, 72);
    }

    public double r783xnag() {
        return Util.ConvertShortFPHex(this.data, 76);
    }

    public double r783xcqd() {
        return Util.ConvertShortFPHex(this.data, 80);
    }

    public double r783xciu() {
        return Util.ConvertShortFPHex(this.data, 84);
    }

    public static HyperPavDataSection create(byte[] Data2, int offset, int length) {
        return new HyperPavDataSection(Data2, offset, length);
    }

    static enum Field {
        r783hlcu(0, 2),
        r783hcu(2, 2),
        r783hnai(8, 4),
        r783htio(12, 4),
        r783haiu(16, 4),
        r783hcad(20, 4),
        r783hioq(24, 4),
        r783xanc(40, 4),
        r783xauc(44, 4),
        r783xnhc(48, 4),
        r783xabc(52, 4),
        r783xcbc(56, 4),
        r783xhbc(60, 4),
        r783xalc(64, 4),
        r783xclc(68, 4),
        r783xhlc(72, 4),
        r783xnag(76, 4),
        r783xcqd(80, 4),
        r783xciu(84, 4);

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

