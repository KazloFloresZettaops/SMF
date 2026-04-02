/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.db2.section;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class Qwa0
extends SmfData {
    private Qwa0(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int qwa01pso() {
        return Util.ConvertSignedBinary4(this.data, 0);
    }

    public int qwa01psl() {
        return Util.ConvertUnsignedBinary2(this.data, 4);
    }

    public int qwa01psn() {
        return Util.ConvertUnsignedBinary2(this.data, 6);
    }

    public int qwa01r1o() {
        return Util.ConvertSignedBinary4(this.data, 8);
    }

    public int qwa01r1l() {
        return Util.ConvertUnsignedBinary2(this.data, 12);
    }

    public int qwa01r1n() {
        return Util.ConvertUnsignedBinary2(this.data, 14);
    }

    public int qwa01r2o() {
        return Util.ConvertSignedBinary4(this.data, 16);
    }

    public int qwa01r2l() {
        return Util.ConvertUnsignedBinary2(this.data, 20);
    }

    public int qwa01r2n() {
        return Util.ConvertUnsignedBinary2(this.data, 22);
    }

    public int qwa01r3o() {
        return Util.ConvertSignedBinary4(this.data, 24);
    }

    public int qwa01r3l() {
        return Util.ConvertUnsignedBinary2(this.data, 28);
    }

    public int qwa01r3n() {
        return Util.ConvertUnsignedBinary2(this.data, 30);
    }

    public int qwa01r4o() {
        return Util.ConvertSignedBinary4(this.data, 32);
    }

    public int qwa01r4l() {
        return Util.ConvertUnsignedBinary2(this.data, 36);
    }

    public int qwa01r4n() {
        return Util.ConvertUnsignedBinary2(this.data, 38);
    }

    public int qwa01r5o() {
        return Util.ConvertSignedBinary4(this.data, 40);
    }

    public int qwa01r5l() {
        return Util.ConvertUnsignedBinary2(this.data, 44);
    }

    public int qwa01r5n() {
        return Util.ConvertUnsignedBinary2(this.data, 46);
    }

    public int qwa01r6o() {
        return Util.ConvertSignedBinary4(this.data, 48);
    }

    public int qwa01r6l() {
        return Util.ConvertUnsignedBinary2(this.data, 52);
    }

    public int qwa01r6n() {
        return Util.ConvertUnsignedBinary2(this.data, 54);
    }

    public int qwa01r7o() {
        return Util.ConvertSignedBinary4(this.data, 56);
    }

    public int qwa01r7l() {
        return Util.ConvertUnsignedBinary2(this.data, 60);
    }

    public int qwa01r7n() {
        return Util.ConvertUnsignedBinary2(this.data, 62);
    }

    public int qwa01r8o() {
        return Util.ConvertSignedBinary4(this.data, 64);
    }

    public int qwa01r8l() {
        return Util.ConvertUnsignedBinary2(this.data, 68);
    }

    public int qwa01r8n() {
        return Util.ConvertUnsignedBinary2(this.data, 70);
    }

    public int qwa01r9o() {
        return Util.ConvertSignedBinary4(this.data, 72);
    }

    public int qwa01r9l() {
        return Util.ConvertUnsignedBinary2(this.data, 76);
    }

    public int qwa01r9n() {
        return Util.ConvertUnsignedBinary2(this.data, 78);
    }

    public int qwa01rao() {
        return Util.ConvertSignedBinary4(this.data, 80);
    }

    public int qwa01ral() {
        return Util.ConvertUnsignedBinary2(this.data, 84);
    }

    public int qwa01ran() {
        return Util.ConvertUnsignedBinary2(this.data, 86);
    }

    public int qwa01rbo() {
        return Util.ConvertSignedBinary4(this.data, 88);
    }

    public int qwa01rbl() {
        return Util.ConvertUnsignedBinary2(this.data, 92);
    }

    public int qwa01rbn() {
        return Util.ConvertUnsignedBinary2(this.data, 94);
    }

    public int qwa01rco() {
        return Util.ConvertSignedBinary4(this.data, 96);
    }

    public int qwa01rcl() {
        return Util.ConvertUnsignedBinary2(this.data, 100);
    }

    public int qwa01rcn() {
        return Util.ConvertUnsignedBinary2(this.data, 102);
    }

    public int qwa01rdo() {
        return Util.ConvertSignedBinary4(this.data, 104);
    }

    public int qwa01rdl() {
        return Util.ConvertUnsignedBinary2(this.data, 108);
    }

    public int qwa01rdn() {
        return Util.ConvertUnsignedBinary2(this.data, 110);
    }

    public int qwa01reo() {
        return Util.ConvertSignedBinary4(this.data, 112);
    }

    public int qwa01rel() {
        return Util.ConvertUnsignedBinary2(this.data, 116);
    }

    public int qwa01ren() {
        return Util.ConvertUnsignedBinary2(this.data, 118);
    }

    public static Qwa0 create(byte[] Data2, int offset, int length) {
        return new Qwa0(Data2, offset, length);
    }

    public static enum Field {
        qwa01pso(0, 4),
        qwa01psl(4, 2),
        qwa01psn(6, 2),
        qwa01r1o(8, 4),
        qwa01r1l(12, 2),
        qwa01r1n(14, 2),
        qwa01r2o(16, 4),
        qwa01r2l(20, 2),
        qwa01r2n(22, 2),
        qwa01r3o(24, 4),
        qwa01r3l(28, 2),
        qwa01r3n(30, 2),
        qwa01r4o(32, 4),
        qwa01r4l(36, 2),
        qwa01r4n(38, 2),
        qwa01r5o(40, 4),
        qwa01r5l(44, 2),
        qwa01r5n(46, 2),
        qwa01r6o(48, 4),
        qwa01r6l(52, 2),
        qwa01r6n(54, 2),
        qwa01r7o(56, 4),
        qwa01r7l(60, 2),
        qwa01r7n(62, 2),
        qwa01r8o(64, 4),
        qwa01r8l(68, 2),
        qwa01r8n(70, 2),
        qwa01r9o(72, 4),
        qwa01r9l(76, 2),
        qwa01r9n(78, 2),
        qwa01rao(80, 4),
        qwa01ral(84, 2),
        qwa01ran(86, 2),
        qwa01rbo(88, 4),
        qwa01rbl(92, 2),
        qwa01rbn(94, 2),
        qwa01rco(96, 4),
        qwa01rcl(100, 2),
        qwa01rcn(102, 2),
        qwa01rdo(104, 4),
        qwa01rdl(108, 2),
        qwa01rdn(110, 2),
        qwa01reo(112, 4),
        qwa01rel(116, 2),
        qwa01ren(118, 2);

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

