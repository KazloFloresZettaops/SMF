/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.db2.section;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.db2.SmfDb2Record;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;

public final class Qsst
extends SmfData {
    public static final int QSSTEND = 248;
    public static final int QSSTIDEN = 60;
    public static final int QSSTEYEC = -656219421;

    private Qsst(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        super(Data2, offset, length);
    }

    public String qsstid() {
        return Util.ConvertEbcdic(this.data, 0, 2);
    }

    public int qsstlen() {
        return Util.ConvertUnsignedBinary2(this.data, 2);
    }

    public String qsstdesc() {
        return Util.ConvertEbcdic(this.data, 4, 4);
    }

    public long qsstgplf() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public long qsstfplf() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public long qsstfref() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public long qsstexpf() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public long qsstconf() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public long qsstgplv() {
        return Util.ConvertUnsignedBinary4(this.data, 28);
    }

    public long qsstfplv() {
        return Util.ConvertUnsignedBinary4(this.data, 32);
    }

    public long qsstfrev() {
        return Util.ConvertUnsignedBinary4(this.data, 36);
    }

    public long qsstexpv() {
        return Util.ConvertUnsignedBinary4(this.data, 40);
    }

    public long qsstconv() {
        return Util.ConvertUnsignedBinary4(this.data, 44);
    }

    public long qsstgetm() {
        return Util.ConvertUnsignedBinary4(this.data, 48);
    }

    public long qsstfrem() {
        return Util.ConvertUnsignedBinary4(this.data, 52);
    }

    public long qsstrcnz() {
        return Util.ConvertUnsignedBinary4(this.data, 56);
    }

    public long qsstcont() {
        return Util.ConvertUnsignedBinary4(this.data, 60);
    }

    public long qsstcrit() {
        return Util.ConvertUnsignedBinary4(this.data, 64);
    }

    public long qsstabnd() {
        return Util.ConvertUnsignedBinary4(this.data, 68);
    }

    public long qsstSgetm() {
        return Util.ConvertUnsignedBinary8(this.data, 72);
    }

    public BigInteger qsstSgetmAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 72);
    }

    public long qsstSgetr() {
        return Util.ConvertUnsignedBinary8(this.data, 80);
    }

    public BigInteger qsstSgetrAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 80);
    }

    public long qsstSgetext() {
        return Util.ConvertUnsignedBinary8(this.data, 88);
    }

    public BigInteger qsstSgetextAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 88);
    }

    public long qsstSfreem() {
        return Util.ConvertUnsignedBinary8(this.data, 96);
    }

    public BigInteger qsstSfreemAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 96);
    }

    public long qsstSfreer() {
        return Util.ConvertUnsignedBinary8(this.data, 104);
    }

    public BigInteger qsstSfreerAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 104);
    }

    public long qsstD64post() {
        return Util.ConvertUnsignedBinary8(this.data, 112);
    }

    public BigInteger qsstD64postAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 112);
    }

    public long qsstA64post() {
        return Util.ConvertUnsignedBinary8(this.data, 120);
    }

    public BigInteger qsstA64postAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 120);
    }

    public long qsstA64wait() {
        return Util.ConvertUnsignedBinary8(this.data, 128);
    }

    public BigInteger qsstA64waitAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 128);
    }

    public long qsstM64disnum() {
        return Util.ConvertUnsignedBinary8(this.data, 136);
    }

    public BigInteger qsstM64disnumAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 136);
    }

    public long qsstM64dispgs() {
        return Util.ConvertUnsignedBinary8(this.data, 144);
    }

    public BigInteger qsstM64dispgsAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 144);
    }

    public long qsstSgetr64() {
        return Util.ConvertUnsignedBinary8(this.data, 152);
    }

    public BigInteger qsstSgetr64AsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 152);
    }

    public long qsstSgetext64() {
        return Util.ConvertUnsignedBinary8(this.data, 160);
    }

    public BigInteger qsstSgetext64AsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 160);
    }

    public long qsstSgetdext64() {
        return Util.ConvertUnsignedBinary8(this.data, 168);
    }

    public BigInteger qsstSgetdext64AsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 168);
    }

    public long qsstSfreer64() {
        return Util.ConvertUnsignedBinary8(this.data, 176);
    }

    public BigInteger qsstSfreer64AsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 176);
    }

    public long qsstSfreedext64() {
        return Util.ConvertUnsignedBinary8(this.data, 184);
    }

    public BigInteger qsstSfreedext64AsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 184);
    }

    public long qsstDiscardmode64() {
        return Util.ConvertUnsignedBinary8(this.data, 192);
    }

    public BigInteger qsstDiscardmode64AsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 192);
    }

    public long qsstRsmaxWarn() {
        return Util.ConvertUnsignedBinary8(this.data, 200);
    }

    public BigInteger qsstRsmaxWarnAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 200);
    }

    public long qsstP64pctrct() {
        return Util.ConvertUnsignedBinary8(this.data, 208);
    }

    public BigInteger qsstP64pctrctAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 208);
    }

    public long qsstP64disno() {
        return Util.ConvertUnsignedBinary8(this.data, 216);
    }

    public BigInteger qsstP64disnoAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 216);
    }

    public long qsstP64dispgs() {
        return Util.ConvertUnsignedBinary8(this.data, 224);
    }

    public BigInteger qsstP64dispgsAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 224);
    }

    public long qsstCntrctNum() {
        return Util.ConvertUnsignedBinary8(this.data, 232);
    }

    public BigInteger qsstCntrctNumAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 232);
    }

    public long qsstP64disyes() {
        return Util.ConvertUnsignedBinary8(this.data, 240);
    }

    public BigInteger qsstP64disyesAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 240);
    }

    public static Qsst create(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        return new Qsst(Data2, offset, length, parent);
    }

    static enum Field {
        qsstid(0, 2),
        qsstlen(2, 2),
        qsstdesc(4, 4),
        qsstgplf(8, 4),
        qsstfplf(12, 4),
        qsstfref(16, 4),
        qsstexpf(20, 4),
        qsstconf(24, 4),
        qsstgplv(28, 4),
        qsstfplv(32, 4),
        qsstfrev(36, 4),
        qsstexpv(40, 4),
        qsstconv(44, 4),
        qsstgetm(48, 4),
        qsstfrem(52, 4),
        qsstrcnz(56, 4),
        qsstcont(60, 4),
        qsstcrit(64, 4),
        qsstabnd(68, 4),
        qsstSgetm(72, 8),
        qsstSgetr(80, 8),
        qsstSgetext(88, 8),
        qsstSfreem(96, 8),
        qsstSfreer(104, 8),
        qsstD64post(112, 8),
        qsstA64post(120, 8),
        qsstA64wait(128, 8),
        qsstM64disnum(136, 8),
        qsstM64dispgs(144, 8),
        qsstSgetr64(152, 8),
        qsstSgetext64(160, 8),
        qsstSgetdext64(168, 8),
        qsstSfreer64(176, 8),
        qsstSfreedext64(184, 8),
        qsstDiscardmode64(192, 8),
        qsstRsmaxWarn(200, 8),
        qsstP64pctrct(208, 8),
        qsstP64disno(216, 8),
        qsstP64dispgs(224, 8),
        qsstCntrctNum(232, 8),
        qsstP64disyes(240, 8);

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

