/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.db2.section;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.db2.SmfDb2Record;
import com.blackhillsoftware.smf.internal.Util;

public final class Qbga
extends SmfData {
    private Qbga(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        super(Data2, offset, length);
    }

    public long qbgagn() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public String qbgagg() {
        return Util.ConvertEbcdic(this.data, 4, 4);
    }

    public long qbgaxd() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public long qbgaxr() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public long qbgaex() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public long qbgamd() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public long qbgamr() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public long qbgamn() {
        return Util.ConvertUnsignedBinary4(this.data, 28);
    }

    public long qbgasw() {
        return Util.ConvertUnsignedBinary4(this.data, 32);
    }

    public long qbgawc() {
        return Util.ConvertUnsignedBinary4(this.data, 36);
    }

    public long qbgadg() {
        return Util.ConvertUnsignedBinary4(this.data, 40);
    }

    public long qbgawm() {
        return Util.ConvertUnsignedBinary4(this.data, 44);
    }

    public long qbga2s() {
        return Util.ConvertUnsignedBinary4(this.data, 48);
    }

    public long qbgahs() {
        return Util.ConvertUnsignedBinary4(this.data, 52);
    }

    public long qbga2h() {
        return Util.ConvertUnsignedBinary4(this.data, 56);
    }

    public long qbgap1() {
        return Util.ConvertUnsignedBinary4(this.data, 60);
    }

    public long qbgap2() {
        return Util.ConvertUnsignedBinary4(this.data, 64);
    }

    public long qbgap3() {
        return Util.ConvertUnsignedBinary4(this.data, 68);
    }

    public long qbgau1() {
        return Util.ConvertUnsignedBinary4(this.data, 72);
    }

    public long qbgas1() {
        return Util.ConvertUnsignedBinary4(this.data, 76);
    }

    public long qbgas2() {
        return Util.ConvertUnsignedBinary4(this.data, 80);
    }

    public long qbgas3() {
        return Util.ConvertUnsignedBinary4(this.data, 84);
    }

    public long qbgaws() {
        return Util.ConvertUnsignedBinary4(this.data, 88);
    }

    public long qbgaas() {
        return Util.ConvertUnsignedBinary4(this.data, 92);
    }

    public static Qbga create(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        return new Qbga(Data2, offset, length, parent);
    }

    static enum Field {
        qbgagn(0, 4),
        qbgagg(4, 4),
        qbgaxd(8, 4),
        qbgaxr(12, 4),
        qbgaex(16, 4),
        qbgamd(20, 4),
        qbgamr(24, 4),
        qbgamn(28, 4),
        qbgasw(32, 4),
        qbgawc(36, 4),
        qbgadg(40, 4),
        qbgawm(44, 4),
        qbga2s(48, 4),
        qbgahs(52, 4),
        qbga2h(56, 4),
        qbgap1(60, 4),
        qbgap2(64, 4),
        qbgap3(68, 4),
        qbgau1(72, 4),
        qbgas1(76, 4),
        qbgas2(80, 4),
        qbgas3(84, 4),
        qbgaws(88, 4),
        qbgaas(92, 4);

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

