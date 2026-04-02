/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.db2.section;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class Qwt0
extends SmfData {
    public static final int QWT02END = 152;

    private Qwt0(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int qwt02pso() {
        return Util.ConvertSignedBinary4(this.data, 0);
    }

    public int qwt02psl() {
        return Util.ConvertUnsignedBinary2(this.data, 4);
    }

    public int qwt02psn() {
        return Util.ConvertUnsignedBinary2(this.data, 6);
    }

    public int qwt02r1o() {
        return Util.ConvertSignedBinary4(this.data, 8);
    }

    public int qwt02r1l() {
        return Util.ConvertUnsignedBinary2(this.data, 12);
    }

    public int qwt02r1n() {
        return Util.ConvertUnsignedBinary2(this.data, 14);
    }

    public int qwt02r2o() {
        return Util.ConvertSignedBinary4(this.data, 16);
    }

    public int qwt02r2l() {
        return Util.ConvertUnsignedBinary2(this.data, 20);
    }

    public int qwt02r2n() {
        return Util.ConvertUnsignedBinary2(this.data, 22);
    }

    public int qwt02r3o() {
        return Util.ConvertSignedBinary4(this.data, 24);
    }

    public int qwt02r3l() {
        return Util.ConvertUnsignedBinary2(this.data, 28);
    }

    public int qwt02r3n() {
        return Util.ConvertUnsignedBinary2(this.data, 30);
    }

    public int qwt02r4o() {
        return Util.ConvertSignedBinary4(this.data, 32);
    }

    public int qwt02r4l() {
        return Util.ConvertUnsignedBinary2(this.data, 36);
    }

    public int qwt02r4n() {
        return Util.ConvertUnsignedBinary2(this.data, 38);
    }

    public int qwt02r5o() {
        return Util.ConvertSignedBinary4(this.data, 40);
    }

    public int qwt02r5l() {
        return Util.ConvertUnsignedBinary2(this.data, 44);
    }

    public int qwt02r5n() {
        return Util.ConvertUnsignedBinary2(this.data, 46);
    }

    public int qwt02r6o() {
        return Util.ConvertSignedBinary4(this.data, 48);
    }

    public int qwt02r6l() {
        return Util.ConvertUnsignedBinary2(this.data, 52);
    }

    public int qwt02r6n() {
        return Util.ConvertUnsignedBinary2(this.data, 54);
    }

    public int qwt02r7o() {
        return Util.ConvertSignedBinary4(this.data, 56);
    }

    public int qwt02r7l() {
        return Util.ConvertUnsignedBinary2(this.data, 60);
    }

    public int qwt02r7n() {
        return Util.ConvertUnsignedBinary2(this.data, 62);
    }

    public int qwt02r8o() {
        return Util.ConvertSignedBinary4(this.data, 64);
    }

    public int qwt02r8l() {
        return Util.ConvertUnsignedBinary2(this.data, 68);
    }

    public int qwt02r8n() {
        return Util.ConvertUnsignedBinary2(this.data, 70);
    }

    public int qwt02r9o() {
        return Util.ConvertSignedBinary4(this.data, 72);
    }

    public int qwt02r9l() {
        return Util.ConvertUnsignedBinary2(this.data, 76);
    }

    public int qwt02r9n() {
        return Util.ConvertUnsignedBinary2(this.data, 78);
    }

    public int qwt02rao() {
        return Util.ConvertSignedBinary4(this.data, 80);
    }

    public int qwt02ral() {
        return Util.ConvertUnsignedBinary2(this.data, 84);
    }

    public int qwt02ran() {
        return Util.ConvertUnsignedBinary2(this.data, 86);
    }

    public int qwt02rbo() {
        return Util.ConvertSignedBinary4(this.data, 88);
    }

    public int qwt02rbl() {
        return Util.ConvertUnsignedBinary2(this.data, 92);
    }

    public int qwt02rbn() {
        return Util.ConvertUnsignedBinary2(this.data, 94);
    }

    public int qwt02rco() {
        return Util.ConvertSignedBinary4(this.data, 96);
    }

    public int qwt02rcl() {
        return Util.ConvertUnsignedBinary2(this.data, 100);
    }

    public int qwt02rcn() {
        return Util.ConvertUnsignedBinary2(this.data, 102);
    }

    public int qwt02rdo() {
        return Util.ConvertSignedBinary4(this.data, 104);
    }

    public int qwt02rdl() {
        return Util.ConvertUnsignedBinary2(this.data, 108);
    }

    public int qwt02rdn() {
        return Util.ConvertUnsignedBinary2(this.data, 110);
    }

    public int qwt02reo() {
        return Util.ConvertSignedBinary4(this.data, 112);
    }

    public int qwt02rel() {
        return Util.ConvertUnsignedBinary2(this.data, 116);
    }

    public int qwt02ren() {
        return Util.ConvertUnsignedBinary2(this.data, 118);
    }

    public int qwt02rfo() {
        return Util.ConvertSignedBinary4(this.data, 120);
    }

    public int qwt02rfl() {
        return Util.ConvertUnsignedBinary2(this.data, 124);
    }

    public int qwt02rfn() {
        return Util.ConvertUnsignedBinary2(this.data, 126);
    }

    public int qwt02rgo() {
        return Util.ConvertSignedBinary4(this.data, 128);
    }

    public int qwt02rgl() {
        return Util.ConvertUnsignedBinary2(this.data, 132);
    }

    public int qwt02rgn() {
        return Util.ConvertUnsignedBinary2(this.data, 134);
    }

    public int qwt02rho() {
        return Util.ConvertSignedBinary4(this.data, 136);
    }

    public int qwt02rhl() {
        return Util.ConvertUnsignedBinary2(this.data, 140);
    }

    public int qwt02rhn() {
        return Util.ConvertUnsignedBinary2(this.data, 142);
    }

    public int qwt02rio() {
        return Util.ConvertSignedBinary4(this.data, 144);
    }

    public int qwt02ril() {
        return Util.ConvertUnsignedBinary2(this.data, 148);
    }

    public int qwt02rin() {
        return Util.ConvertUnsignedBinary2(this.data, 150);
    }

    public static Qwt0 create(byte[] Data2, int offset, int length) {
        return new Qwt0(Data2, offset, length);
    }

    public static enum Field {
        qwt02pso(0, 4),
        qwt02psl(4, 2),
        qwt02psn(6, 2),
        qwt02r1o(8, 4),
        qwt02r1l(12, 2),
        qwt02r1n(14, 2),
        qwt02r2o(16, 4),
        qwt02r2l(20, 2),
        qwt02r2n(22, 2),
        qwt02r3o(24, 4),
        qwt02r3l(28, 2),
        qwt02r3n(30, 2),
        qwt02r4o(32, 4),
        qwt02r4l(36, 2),
        qwt02r4n(38, 2),
        qwt02r5o(40, 4),
        qwt02r5l(44, 2),
        qwt02r5n(46, 2),
        qwt02r6o(48, 4),
        qwt02r6l(52, 2),
        qwt02r6n(54, 2),
        qwt02r7o(56, 4),
        qwt02r7l(60, 2),
        qwt02r7n(62, 2),
        qwt02r8o(64, 4),
        qwt02r8l(68, 2),
        qwt02r8n(70, 2),
        qwt02r9o(72, 4),
        qwt02r9l(76, 2),
        qwt02r9n(78, 2),
        qwt02rao(80, 4),
        qwt02ral(84, 2),
        qwt02ran(86, 2),
        qwt02rbo(88, 4),
        qwt02rbl(92, 2),
        qwt02rbn(94, 2),
        qwt02rco(96, 4),
        qwt02rcl(100, 2),
        qwt02rcn(102, 2),
        qwt02rdo(104, 4),
        qwt02rdl(108, 2),
        qwt02rdn(110, 2),
        qwt02reo(112, 4),
        qwt02rel(116, 2),
        qwt02ren(118, 2),
        qwt02rfo(120, 4),
        qwt02rfl(124, 2),
        qwt02rfn(126, 2),
        qwt02rgo(128, 4),
        qwt02rgl(132, 2),
        qwt02rgn(134, 2),
        qwt02rho(136, 4),
        qwt02rhl(140, 2),
        qwt02rhn(142, 2),
        qwt02rio(144, 4),
        qwt02ril(148, 2),
        qwt02rin(150, 2);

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

