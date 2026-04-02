/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.db2.section;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.db2.SmfDb2Record;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;

public final class Qbgl
extends SmfData {
    public static final int QBGLCON = 128;

    private Qbgl(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        super(Data2, offset, length);
    }

    public long qbglgn() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public int qbglflg() {
        return Util.ConvertUnsignedBinary1(this.data, 4);
    }

    public boolean qbglcon() {
        return Util.ConvertFlag(this.data, this.qbglflg(), 128);
    }

    public long qbglgg() {
        return Util.ConvertUnsignedBinary8(this.data, 8);
    }

    public BigInteger qbglggAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 8);
    }

    public long qbglxd() {
        return Util.ConvertUnsignedBinary8(this.data, 16);
    }

    public BigInteger qbglxdAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 16);
    }

    public long qbglxr() {
        return Util.ConvertUnsignedBinary8(this.data, 24);
    }

    public BigInteger qbglxrAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 24);
    }

    public long qbglmd() {
        return Util.ConvertUnsignedBinary8(this.data, 32);
    }

    public BigInteger qbglmdAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 32);
    }

    public long qbglmr() {
        return Util.ConvertUnsignedBinary8(this.data, 40);
    }

    public BigInteger qbglmrAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 40);
    }

    public long qbglsw() {
        return Util.ConvertUnsignedBinary8(this.data, 48);
    }

    public BigInteger qbglswAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 48);
    }

    public long qbglwc() {
        return Util.ConvertUnsignedBinary8(this.data, 56);
    }

    public BigInteger qbglwcAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 56);
    }

    public long qbglct() {
        return Util.ConvertUnsignedBinary8(this.data, 64);
    }

    public BigInteger qbglctAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 64);
    }

    public long qbglgt() {
        return Util.ConvertUnsignedBinary8(this.data, 72);
    }

    public BigInteger qbglgtAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 72);
    }

    public long qbglwm() {
        return Util.ConvertUnsignedBinary8(this.data, 80);
    }

    public BigInteger qbglwmAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 80);
    }

    public long qbglws() {
        return Util.ConvertUnsignedBinary8(this.data, 88);
    }

    public BigInteger qbglwsAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 88);
    }

    public long qbglex() {
        return Util.ConvertUnsignedBinary8(this.data, 96);
    }

    public BigInteger qbglexAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 96);
    }

    public long qbglaw() {
        return Util.ConvertUnsignedBinary8(this.data, 104);
    }

    public BigInteger qbglawAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 104);
    }

    public long qbglrc() {
        return Util.ConvertUnsignedBinary8(this.data, 112);
    }

    public BigInteger qbglrcAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 112);
    }

    public long qbglcm() {
        return Util.ConvertUnsignedBinary8(this.data, 120);
    }

    public BigInteger qbglcmAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 120);
    }

    public long qbglcr() {
        return Util.ConvertUnsignedBinary8(this.data, 128);
    }

    public BigInteger qbglcrAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 128);
    }

    public long qbglwp() {
        return Util.ConvertUnsignedBinary8(this.data, 136);
    }

    public BigInteger qbglwpAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 136);
    }

    public long qbglwf() {
        return Util.ConvertUnsignedBinary8(this.data, 144);
    }

    public BigInteger qbglwfAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 144);
    }

    public long qbglos() {
        return Util.ConvertUnsignedBinary8(this.data, 152);
    }

    public BigInteger qbglosAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 152);
    }

    public long qbglac() {
        return Util.ConvertUnsignedBinary8(this.data, 160);
    }

    public BigInteger qbglacAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 160);
    }

    public long qbglax() {
        return Util.ConvertUnsignedBinary8(this.data, 168);
    }

    public BigInteger qbglaxAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 168);
    }

    public long qbglay() {
        return Util.ConvertUnsignedBinary8(this.data, 176);
    }

    public BigInteger qbglayAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 176);
    }

    public long qbglck() {
        return Util.ConvertUnsignedBinary8(this.data, 184);
    }

    public BigInteger qbglckAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 184);
    }

    public long qbglun() {
        return Util.ConvertUnsignedBinary8(this.data, 192);
    }

    public BigInteger qbglunAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 192);
    }

    public long qbglcc() {
        return Util.ConvertUnsignedBinary8(this.data, 200);
    }

    public BigInteger qbglccAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 200);
    }

    public long qbglcs() {
        return Util.ConvertUnsignedBinary8(this.data, 208);
    }

    public BigInteger qbglcsAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 208);
    }

    public long qbgldn() {
        return Util.ConvertUnsignedBinary8(this.data, 216);
    }

    public BigInteger qbgldnAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 216);
    }

    public long qbglrd() {
        return Util.ConvertUnsignedBinary8(this.data, 224);
    }

    public BigInteger qbglrdAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 224);
    }

    public long qbglrg() {
        return Util.ConvertUnsignedBinary8(this.data, 232);
    }

    public BigInteger qbglrgAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 232);
    }

    public long qbgldg() {
        return Util.ConvertUnsignedBinary8(this.data, 240);
    }

    public BigInteger qbgldgAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 240);
    }

    public long qbgl2f() {
        return Util.ConvertUnsignedBinary8(this.data, 248);
    }

    public BigInteger qbgl2fAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 248);
    }

    public long qbgl2s() {
        return Util.ConvertUnsignedBinary8(this.data, 256);
    }

    public BigInteger qbgl2sAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 256);
    }

    public long qbgl2d() {
        return Util.ConvertUnsignedBinary8(this.data, 264);
    }

    public BigInteger qbgl2dAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 264);
    }

    public long qbgl2r() {
        return Util.ConvertUnsignedBinary8(this.data, 272);
    }

    public BigInteger qbgl2rAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 272);
    }

    public long qbgl2n() {
        return Util.ConvertUnsignedBinary8(this.data, 280);
    }

    public BigInteger qbgl2nAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 280);
    }

    public long qbglhs() {
        return Util.ConvertUnsignedBinary8(this.data, 288);
    }

    public BigInteger qbglhsAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 288);
    }

    public long qbgl2h() {
        return Util.ConvertUnsignedBinary8(this.data, 296);
    }

    public BigInteger qbgl2hAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 296);
    }

    public long qbglp1() {
        return Util.ConvertUnsignedBinary8(this.data, 304);
    }

    public BigInteger qbglp1AsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 304);
    }

    public long qbglp2() {
        return Util.ConvertUnsignedBinary8(this.data, 312);
    }

    public BigInteger qbglp2AsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 312);
    }

    public long qbglp3() {
        return Util.ConvertUnsignedBinary8(this.data, 320);
    }

    public BigInteger qbglp3AsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 320);
    }

    public long qbglu1() {
        return Util.ConvertUnsignedBinary8(this.data, 328);
    }

    public BigInteger qbglu1AsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 328);
    }

    public long qbgls1() {
        return Util.ConvertUnsignedBinary8(this.data, 336);
    }

    public BigInteger qbgls1AsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 336);
    }

    public long qbgls2() {
        return Util.ConvertUnsignedBinary8(this.data, 344);
    }

    public BigInteger qbgls2AsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 344);
    }

    public long qbgls3() {
        return Util.ConvertUnsignedBinary8(this.data, 352);
    }

    public BigInteger qbgls3AsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 352);
    }

    public long qbgln1() {
        return Util.ConvertUnsignedBinary8(this.data, 360);
    }

    public BigInteger qbgln1AsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 360);
    }

    public long qbgln2() {
        return Util.ConvertUnsignedBinary8(this.data, 368);
    }

    public BigInteger qbgln2AsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 368);
    }

    public long qbgln3() {
        return Util.ConvertUnsignedBinary8(this.data, 376);
    }

    public BigInteger qbgln3AsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 376);
    }

    public long qbglwa() {
        return Util.ConvertUnsignedBinary8(this.data, 384);
    }

    public BigInteger qbglwaAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 384);
    }

    public long qbglwx() {
        return Util.ConvertUnsignedBinary8(this.data, 392);
    }

    public BigInteger qbglwxAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 392);
    }

    public long qbglsu() {
        return Util.ConvertUnsignedBinary8(this.data, 400);
    }

    public BigInteger qbglsuAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 400);
    }

    public long qbglas() {
        return Util.ConvertUnsignedBinary8(this.data, 408);
    }

    public BigInteger qbglasAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 408);
    }

    public static Qbgl create(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        return new Qbgl(Data2, offset, length, parent);
    }

    static enum Field {
        qbglgn(0, 4),
        qbglflg(4, 1),
        qbglgg(8, 8),
        qbglxd(16, 8),
        qbglxr(24, 8),
        qbglmd(32, 8),
        qbglmr(40, 8),
        qbglsw(48, 8),
        qbglwc(56, 8),
        qbglct(64, 8),
        qbglgt(72, 8),
        qbglwm(80, 8),
        qbglws(88, 8),
        qbglex(96, 8),
        qbglaw(104, 8),
        qbglrc(112, 8),
        qbglcm(120, 8),
        qbglcr(128, 8),
        qbglwp(136, 8),
        qbglwf(144, 8),
        qbglos(152, 8),
        qbglac(160, 8),
        qbglax(168, 8),
        qbglay(176, 8),
        qbglck(184, 8),
        qbglun(192, 8),
        qbglcc(200, 8),
        qbglcs(208, 8),
        qbgldn(216, 8),
        qbglrd(224, 8),
        qbglrg(232, 8),
        qbgldg(240, 8),
        qbgl2f(248, 8),
        qbgl2s(256, 8),
        qbgl2d(264, 8),
        qbgl2r(272, 8),
        qbgl2n(280, 8),
        qbglhs(288, 8),
        qbgl2h(296, 8),
        qbglp1(304, 8),
        qbglp2(312, 8),
        qbglp3(320, 8),
        qbglu1(328, 8),
        qbgls1(336, 8),
        qbgls2(344, 8),
        qbgls3(352, 8),
        qbgln1(360, 8),
        qbgln2(368, 8),
        qbgln3(376, 8),
        qbglwa(384, 8),
        qbglwx(392, 8),
        qbglsu(400, 8),
        qbglas(408, 8);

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

