/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.db2.section;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class Qws0
extends SmfData {
    private Qws0(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int qws00pso() {
        return Util.ConvertSignedBinary4(this.data, 0);
    }

    public int qws00psl() {
        return Util.ConvertUnsignedBinary2(this.data, 4);
    }

    public int qws00psn() {
        return Util.ConvertUnsignedBinary2(this.data, 6);
    }

    public int qws00r1o() {
        return Util.ConvertSignedBinary4(this.data, 8);
    }

    public int qws00r1l() {
        return Util.ConvertUnsignedBinary2(this.data, 12);
    }

    public int qws00r1n() {
        return Util.ConvertUnsignedBinary2(this.data, 14);
    }

    public int qws00r2o() {
        return Util.ConvertSignedBinary4(this.data, 16);
    }

    public int qws00r2l() {
        return Util.ConvertUnsignedBinary2(this.data, 20);
    }

    public int qws00r2n() {
        return Util.ConvertUnsignedBinary2(this.data, 22);
    }

    public int qws00r3o() {
        return Util.ConvertSignedBinary4(this.data, 24);
    }

    public int qws00r3l() {
        return Util.ConvertUnsignedBinary2(this.data, 28);
    }

    public int qws00r3n() {
        return Util.ConvertUnsignedBinary2(this.data, 30);
    }

    public int qws00r4o() {
        return Util.ConvertSignedBinary4(this.data, 32);
    }

    public int qws00r4l() {
        return Util.ConvertUnsignedBinary2(this.data, 36);
    }

    public int qws00r4n() {
        return Util.ConvertUnsignedBinary2(this.data, 38);
    }

    public int qws00r5o() {
        return Util.ConvertSignedBinary4(this.data, 40);
    }

    public int qws00r5l() {
        return Util.ConvertUnsignedBinary2(this.data, 44);
    }

    public int qws00r5n() {
        return Util.ConvertUnsignedBinary2(this.data, 46);
    }

    public int qws00r6o() {
        return Util.ConvertSignedBinary4(this.data, 48);
    }

    public int qws00r6l() {
        return Util.ConvertUnsignedBinary2(this.data, 52);
    }

    public int qws00r6n() {
        return Util.ConvertUnsignedBinary2(this.data, 54);
    }

    public int qws00r7o() {
        return Util.ConvertSignedBinary4(this.data, 56);
    }

    public int qws00r7l() {
        return Util.ConvertUnsignedBinary2(this.data, 60);
    }

    public int qws00r7n() {
        return Util.ConvertUnsignedBinary2(this.data, 62);
    }

    public int qws00r8o() {
        return Util.ConvertSignedBinary4(this.data, 64);
    }

    public int qws00r8l() {
        return Util.ConvertUnsignedBinary2(this.data, 68);
    }

    public int qws00r8n() {
        return Util.ConvertUnsignedBinary2(this.data, 70);
    }

    public int qws00r9o() {
        return Util.ConvertSignedBinary4(this.data, 72);
    }

    public int qws00r9l() {
        return Util.ConvertUnsignedBinary2(this.data, 76);
    }

    public int qws00r9n() {
        return Util.ConvertUnsignedBinary2(this.data, 78);
    }

    public int qws00rao() {
        return Util.ConvertSignedBinary4(this.data, 80);
    }

    public int qws00ral() {
        return Util.ConvertUnsignedBinary2(this.data, 84);
    }

    public int qws00ran() {
        return Util.ConvertUnsignedBinary2(this.data, 86);
    }

    public int qws00rbo() {
        return Util.ConvertSignedBinary4(this.data, 88);
    }

    public int qws00rbl() {
        return Util.ConvertUnsignedBinary2(this.data, 92);
    }

    public int qws00rbn() {
        return Util.ConvertUnsignedBinary2(this.data, 94);
    }

    public int qws00rco() {
        return Util.ConvertSignedBinary4(this.data, 96);
    }

    public int qws00rcl() {
        return Util.ConvertUnsignedBinary2(this.data, 100);
    }

    public int qws00rcn() {
        return Util.ConvertUnsignedBinary2(this.data, 102);
    }

    public int qws00rdo() {
        return Util.ConvertSignedBinary4(this.data, 104);
    }

    public int qws00rdl() {
        return Util.ConvertUnsignedBinary2(this.data, 108);
    }

    public int qws00rdn() {
        return Util.ConvertUnsignedBinary2(this.data, 110);
    }

    public static Qws0 create(byte[] Data2, int offset, int length) {
        return new Qws0(Data2, offset, length);
    }

    public static enum Field {
        qws00pso(0, 4),
        qws00psl(4, 2),
        qws00psn(6, 2),
        qws00r1o(8, 4),
        qws00r1l(12, 2),
        qws00r1n(14, 2),
        qws00r2o(16, 4),
        qws00r2l(20, 2),
        qws00r2n(22, 2),
        qws00r3o(24, 4),
        qws00r3l(28, 2),
        qws00r3n(30, 2),
        qws00r4o(32, 4),
        qws00r4l(36, 2),
        qws00r4n(38, 2),
        qws00r5o(40, 4),
        qws00r5l(44, 2),
        qws00r5n(46, 2),
        qws00r6o(48, 4),
        qws00r6l(52, 2),
        qws00r6n(54, 2),
        qws00r7o(56, 4),
        qws00r7l(60, 2),
        qws00r7n(62, 2),
        qws00r8o(64, 4),
        qws00r8l(68, 2),
        qws00r8n(70, 2),
        qws00r9o(72, 4),
        qws00r9l(76, 2),
        qws00r9n(78, 2),
        qws00rao(80, 4),
        qws00ral(84, 2),
        qws00ran(86, 2),
        qws00rbo(88, 4),
        qws00rbl(92, 2),
        qws00rbn(94, 2),
        qws00rco(96, 4),
        qws00rcl(100, 2),
        qws00rcn(102, 2),
        qws00rdo(104, 4),
        qws00rdl(108, 2),
        qws00rdn(110, 2);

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

