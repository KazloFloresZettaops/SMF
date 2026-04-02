/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.db2.section;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class Qwa1
extends SmfData {
    private Qwa1(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int qwa11pso() {
        return Util.ConvertSignedBinary4(this.data, 0);
    }

    public int qwa11psl() {
        return Util.ConvertUnsignedBinary2(this.data, 4);
    }

    public int qwa11psn() {
        return Util.ConvertUnsignedBinary2(this.data, 6);
    }

    public int qwa11r1o() {
        return Util.ConvertSignedBinary4(this.data, 8);
    }

    public int qwa11r1l() {
        return Util.ConvertUnsignedBinary2(this.data, 12);
    }

    public int qwa11r1n() {
        return Util.ConvertUnsignedBinary2(this.data, 14);
    }

    public int qwa11r2o() {
        return Util.ConvertSignedBinary4(this.data, 16);
    }

    public int qwa11r2l() {
        return Util.ConvertUnsignedBinary2(this.data, 20);
    }

    public int qwa11r2n() {
        return Util.ConvertUnsignedBinary2(this.data, 22);
    }

    public int qwa11r3o() {
        return Util.ConvertSignedBinary4(this.data, 24);
    }

    public int qwa11r3l() {
        return Util.ConvertUnsignedBinary2(this.data, 28);
    }

    public int qwa11r3n() {
        return Util.ConvertUnsignedBinary2(this.data, 30);
    }

    public int qwa11r4o() {
        return Util.ConvertSignedBinary4(this.data, 32);
    }

    public int qwa11r4l() {
        return Util.ConvertUnsignedBinary2(this.data, 36);
    }

    public int qwa11r4n() {
        return Util.ConvertUnsignedBinary2(this.data, 38);
    }

    public int qwa11r5o() {
        return Util.ConvertSignedBinary4(this.data, 40);
    }

    public int qwa11r5l() {
        return Util.ConvertUnsignedBinary2(this.data, 44);
    }

    public int qwa11r5n() {
        return Util.ConvertUnsignedBinary2(this.data, 46);
    }

    public static Qwa1 create(byte[] Data2, int offset, int length) {
        return new Qwa1(Data2, offset, length);
    }

    public static enum Field {
        qwa11pso(0, 4),
        qwa11psl(4, 2),
        qwa11psn(6, 2),
        qwa11r1o(8, 4),
        qwa11r1l(12, 2),
        qwa11r1n(14, 2),
        qwa11r2o(16, 4),
        qwa11r2l(20, 2),
        qwa11r2n(22, 2),
        qwa11r3o(24, 4),
        qwa11r3l(28, 2),
        qwa11r3n(30, 2),
        qwa11r4o(32, 4),
        qwa11r4l(36, 2),
        qwa11r4n(38, 2),
        qwa11r5o(40, 4),
        qwa11r5l(44, 2),
        qwa11r5n(46, 2);

        private final transient int offset;
        private final transient int length;

        private Field(int offset, int length) {
            this.offset = offset;
            this.length = length;
        }

        private Field() {
            this.offset = 0;
            this.length = 0;
        }

        public int offset() {
            return this.offset;
        }

        public int length() {
            return this.length;
        }
    }
}

