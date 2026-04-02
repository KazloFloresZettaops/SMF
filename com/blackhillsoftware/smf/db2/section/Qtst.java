/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.db2.section;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.db2.SmfDb2Record;
import com.blackhillsoftware.smf.internal.Util;

public final class Qtst
extends SmfData {
    public static final int QTSTEND = 256;

    private Qtst(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        super(Data2, offset, length);
    }

    public int qtid() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public int qtlen() {
        return Util.ConvertUnsignedBinary2(this.data, 2);
    }

    public String qteye() {
        return Util.ConvertEbcdic(this.data, 4, 4);
    }

    public long qtalloca() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public long qtalloc() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public long qtabinda() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public long qtabind() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public long qtinvrid() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public long qtbinda() {
        return Util.ConvertUnsignedBinary4(this.data, 28);
    }

    public long qtbindr() {
        return Util.ConvertUnsignedBinary4(this.data, 32);
    }

    public long qttestb() {
        return Util.ConvertUnsignedBinary4(this.data, 36);
    }

    public long qtplnbd() {
        return Util.ConvertUnsignedBinary4(this.data, 40);
    }

    public long qtrebind() {
        return Util.ConvertUnsignedBinary4(this.data, 44);
    }

    public long qtrbinda() {
        return Util.ConvertUnsignedBinary4(this.data, 48);
    }

    public long qtplnrbd() {
        return Util.ConvertUnsignedBinary4(this.data, 52);
    }

    public long qtfree() {
        return Util.ConvertUnsignedBinary4(this.data, 56);
    }

    public long qtfreea() {
        return Util.ConvertUnsignedBinary4(this.data, 60);
    }

    public long qtplnfrd() {
        return Util.ConvertUnsignedBinary4(this.data, 64);
    }

    public long qtauchk() {
        return Util.ConvertUnsignedBinary4(this.data, 68);
    }

    public long qtausuc() {
        return Util.ConvertUnsignedBinary4(this.data, 72);
    }

    public long qtdsopn() {
        return Util.ConvertUnsignedBinary4(this.data, 76);
    }

    public long qtmaxds() {
        return Util.ConvertUnsignedBinary4(this.data, 80);
    }

    public long qtaucch() {
        return Util.ConvertUnsignedBinary4(this.data, 84);
    }

    public long qtaupub() {
        return Util.ConvertUnsignedBinary4(this.data, 88);
    }

    public long qtmaxpb() {
        return Util.ConvertUnsignedBinary4(this.data, 92);
    }

    public long qtpacaut() {
        return Util.ConvertUnsignedBinary4(this.data, 96);
    }

    public long qtpacpub() {
        return Util.ConvertUnsignedBinary4(this.data, 100);
    }

    public long qtpacnot() {
        return Util.ConvertUnsignedBinary4(this.data, 104);
    }

    public long qtreopn() {
        return Util.ConvertUnsignedBinary4(this.data, 108);
    }

    public long qtpacow1() {
        return Util.ConvertUnsignedBinary4(this.data, 112);
    }

    public long qtpacow2() {
        return Util.ConvertUnsignedBinary4(this.data, 116);
    }

    public long qtdsdrn() {
        return Util.ConvertUnsignedBinary4(this.data, 124);
    }

    public long qtpcct() {
        return Util.ConvertUnsignedBinary4(this.data, 128);
    }

    public long qtslwdd() {
        return Util.ConvertUnsignedBinary4(this.data, 132);
    }

    public long qtbindpa() {
        return Util.ConvertUnsignedBinary4(this.data, 136);
    }

    public long qtbindpr() {
        return Util.ConvertUnsignedBinary4(this.data, 140);
    }

    public long qtpkgbd() {
        return Util.ConvertUnsignedBinary4(this.data, 144);
    }

    public long qtrbindp() {
        return Util.ConvertUnsignedBinary4(this.data, 148);
    }

    public long qtrbndpa() {
        return Util.ConvertUnsignedBinary4(this.data, 152);
    }

    public long qtpkgrbd() {
        return Util.ConvertUnsignedBinary4(this.data, 156);
    }

    public long qtfreep() {
        return Util.ConvertUnsignedBinary4(this.data, 160);
    }

    public long qtfreeap() {
        return Util.ConvertUnsignedBinary4(this.data, 164);
    }

    public long qtpkgfrd() {
        return Util.ConvertUnsignedBinary4(this.data, 168);
    }

    public long qtautoba() {
        return Util.ConvertUnsignedBinary4(this.data, 172);
    }

    public long qtpkabnd() {
        return Util.ConvertUnsignedBinary4(this.data, 176);
    }

    public long qtpkalla() {
        return Util.ConvertUnsignedBinary4(this.data, 180);
    }

    public long qtpkall() {
        return Util.ConvertUnsignedBinary4(this.data, 184);
    }

    public long qtapattm() {
        return Util.ConvertUnsignedBinary4(this.data, 188);
    }

    public long qtapqued() {
        return Util.ConvertUnsignedBinary4(this.data, 192);
    }

    public long qtapsucc() {
        return Util.ConvertUnsignedBinary4(this.data, 196);
    }

    public long qtracaut() {
        return Util.ConvertUnsignedBinary4(this.data, 200);
    }

    public long qtracpub() {
        return Util.ConvertUnsignedBinary4(this.data, 204);
    }

    public long qtracnot() {
        return Util.ConvertUnsignedBinary4(this.data, 208);
    }

    public long qtracow1() {
        return Util.ConvertUnsignedBinary4(this.data, 212);
    }

    public long qtracow2() {
        return Util.ConvertUnsignedBinary4(this.data, 216);
    }

    public long qtracnac() {
        return Util.ConvertUnsignedBinary4(this.data, 220);
    }

    public long qtpcgbp() {
        return Util.ConvertUnsignedBinary4(this.data, 224);
    }

    public long qtpcut() {
        return Util.ConvertUnsignedBinary4(this.data, 228);
    }

    public long qtaucnot() {
        return Util.ConvertUnsignedBinary4(this.data, 232);
    }

    public long qtaucow1() {
        return Util.ConvertUnsignedBinary4(this.data, 236);
    }

    public static Qtst create(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        return new Qtst(Data2, offset, length, parent);
    }

    static enum Field {
        qtid(0, 2),
        qtlen(2, 2),
        qteye(4, 4),
        qtalloca(8, 4),
        qtalloc(12, 4),
        qtabinda(16, 4),
        qtabind(20, 4),
        qtinvrid(24, 4),
        qtbinda(28, 4),
        qtbindr(32, 4),
        qttestb(36, 4),
        qtplnbd(40, 4),
        qtrebind(44, 4),
        qtrbinda(48, 4),
        qtplnrbd(52, 4),
        qtfree(56, 4),
        qtfreea(60, 4),
        qtplnfrd(64, 4),
        qtauchk(68, 4),
        qtausuc(72, 4),
        qtdsopn(76, 4),
        qtmaxds(80, 4),
        qtaucch(84, 4),
        qtaupub(88, 4),
        qtmaxpb(92, 4),
        qtpacaut(96, 4),
        qtpacpub(100, 4),
        qtpacnot(104, 4),
        qtreopn(108, 4),
        qtpacow1(112, 4),
        qtpacow2(116, 4),
        qtdsdrn(124, 4),
        qtpcct(128, 4),
        qtslwdd(132, 4),
        qtbindpa(136, 4),
        qtbindpr(140, 4),
        qtpkgbd(144, 4),
        qtrbindp(148, 4),
        qtrbndpa(152, 4),
        qtpkgrbd(156, 4),
        qtfreep(160, 4),
        qtfreeap(164, 4),
        qtpkgfrd(168, 4),
        qtautoba(172, 4),
        qtpkabnd(176, 4),
        qtpkalla(180, 4),
        qtpkall(184, 4),
        qtapattm(188, 4),
        qtapqued(192, 4),
        qtapsucc(196, 4),
        qtracaut(200, 4),
        qtracpub(204, 4),
        qtracnot(208, 4),
        qtracow1(212, 4),
        qtracow2(216, 4),
        qtracnac(220, 4),
        qtpcgbp(224, 4),
        qtpcut(228, 4),
        qtaucnot(232, 4),
        qtaucow1(236, 4);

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

