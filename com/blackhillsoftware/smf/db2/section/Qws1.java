/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.db2.section;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class Qws1
extends SmfData {
    private Qws1(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int qws10pso() {
        return Util.ConvertSignedBinary4(this.data, 0);
    }

    public int qws10psl() {
        return Util.ConvertUnsignedBinary2(this.data, 4);
    }

    public int qws10psn() {
        return Util.ConvertUnsignedBinary2(this.data, 6);
    }

    public int qws10r1o() {
        return Util.ConvertSignedBinary4(this.data, 8);
    }

    public int qws10r1l() {
        return Util.ConvertUnsignedBinary2(this.data, 12);
    }

    public int qws10r1n() {
        return Util.ConvertUnsignedBinary2(this.data, 14);
    }

    public int qws10r2o() {
        return Util.ConvertSignedBinary4(this.data, 16);
    }

    public int qws10r2l() {
        return Util.ConvertUnsignedBinary2(this.data, 20);
    }

    public int qws10r2n() {
        return Util.ConvertUnsignedBinary2(this.data, 22);
    }

    public int qws10r3o() {
        return Util.ConvertSignedBinary4(this.data, 24);
    }

    public int qws10r3l() {
        return Util.ConvertUnsignedBinary2(this.data, 28);
    }

    public int qws10r3n() {
        return Util.ConvertUnsignedBinary2(this.data, 30);
    }

    public int qws10r4o() {
        return Util.ConvertSignedBinary4(this.data, 32);
    }

    public int qws10r4l() {
        return Util.ConvertUnsignedBinary2(this.data, 36);
    }

    public int qws10r4n() {
        return Util.ConvertUnsignedBinary2(this.data, 38);
    }

    public int qws10r5o() {
        return Util.ConvertSignedBinary4(this.data, 40);
    }

    public int qws10r5l() {
        return Util.ConvertUnsignedBinary2(this.data, 44);
    }

    public int qws10r5n() {
        return Util.ConvertUnsignedBinary2(this.data, 46);
    }

    public int qws10r6o() {
        return Util.ConvertSignedBinary4(this.data, 48);
    }

    public int qws10r6l() {
        return Util.ConvertUnsignedBinary2(this.data, 52);
    }

    public int qws10r6n() {
        return Util.ConvertUnsignedBinary2(this.data, 54);
    }

    public int qws10r7o() {
        return Util.ConvertSignedBinary4(this.data, 56);
    }

    public int qws10r7l() {
        return Util.ConvertUnsignedBinary2(this.data, 60);
    }

    public int qws10r7n() {
        return Util.ConvertUnsignedBinary2(this.data, 62);
    }

    public int qws10r8o() {
        return Util.ConvertSignedBinary4(this.data, 64);
    }

    public int qws10r8l() {
        return Util.ConvertUnsignedBinary2(this.data, 68);
    }

    public int qws10r8n() {
        return Util.ConvertUnsignedBinary2(this.data, 70);
    }

    public int qws10r9o() {
        return Util.ConvertSignedBinary4(this.data, 72);
    }

    public int qws10r9l() {
        return Util.ConvertUnsignedBinary2(this.data, 76);
    }

    public int qws10r9n() {
        return Util.ConvertUnsignedBinary2(this.data, 78);
    }

    public int qws10rao() {
        return Util.ConvertSignedBinary4(this.data, 80);
    }

    public int qws10ral() {
        return Util.ConvertUnsignedBinary2(this.data, 84);
    }

    public int qws10ran() {
        return Util.ConvertUnsignedBinary2(this.data, 86);
    }

    public int qws10rbo() {
        return Util.ConvertSignedBinary4(this.data, 88);
    }

    public int qws10rbl() {
        return Util.ConvertUnsignedBinary2(this.data, 92);
    }

    public int qws10rbn() {
        return Util.ConvertUnsignedBinary2(this.data, 94);
    }

    public int qws10rco() {
        return Util.ConvertSignedBinary4(this.data, 96);
    }

    public int qws10rcl() {
        return Util.ConvertUnsignedBinary2(this.data, 100);
    }

    public int qws10rcn() {
        return Util.ConvertUnsignedBinary2(this.data, 102);
    }

    public static Qws1 create(byte[] Data2, int offset, int length) {
        return new Qws1(Data2, offset, length);
    }

    public static enum Field {
        qws10pso(0, 4),
        qws10psl(4, 2),
        qws10psn(6, 2),
        qws10r1o(8, 4),
        qws10r1l(12, 2),
        qws10r1n(14, 2),
        qws10r2o(16, 4),
        qws10r2l(20, 2),
        qws10r2n(22, 2),
        qws10r3o(24, 4),
        qws10r3l(28, 2),
        qws10r3n(30, 2),
        qws10r4o(32, 4),
        qws10r4l(36, 2),
        qws10r4n(38, 2),
        qws10r5o(40, 4),
        qws10r5l(44, 2),
        qws10r5n(46, 2),
        qws10r6o(48, 4),
        qws10r6l(52, 2),
        qws10r6n(54, 2),
        qws10r7o(56, 4),
        qws10r7l(60, 2),
        qws10r7n(62, 2),
        qws10r8o(64, 4),
        qws10r8l(68, 2),
        qws10r8n(70, 2),
        qws10r9o(72, 4),
        qws10r9l(76, 2),
        qws10r9n(78, 2),
        qws10rao(80, 4),
        qws10ral(84, 2),
        qws10ran(86, 2),
        qws10rbo(88, 4),
        qws10rbl(92, 2),
        qws10rbn(94, 2),
        qws10rco(96, 4),
        qws10rcl(100, 2),
        qws10rcn(102, 2);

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

