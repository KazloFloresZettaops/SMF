/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.db2.section;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.db2.SmfDb2Record;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;

public final class Qbst
extends SmfData {
    public static final int QBSTCON = 128;
    public static final int QBSTEND = 520;

    private Qbst(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        super(Data2, offset, length);
    }

    public long qbstpid() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public int qbstflg() {
        return Util.ConvertUnsignedBinary1(this.data, 4);
    }

    public boolean qbstcon() {
        return Util.ConvertFlag(this.data, this.qbstflg(), 128);
    }

    public long qbstget() {
        return Util.ConvertUnsignedBinary8(this.data, 8);
    }

    public BigInteger qbstgetAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 8);
    }

    public long qbstrio() {
        return Util.ConvertUnsignedBinary8(this.data, 16);
    }

    public BigInteger qbstrioAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 16);
    }

    public long qbstdwv() {
        return Util.ConvertUnsignedBinary8(this.data, 24);
    }

    public BigInteger qbstdwvAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 24);
    }

    public long qbstxfl() {
        return Util.ConvertUnsignedBinary8(this.data, 32);
    }

    public BigInteger qbstxflAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 32);
    }

    public long qbstxfv() {
        return Util.ConvertUnsignedBinary8(this.data, 40);
    }

    public BigInteger qbstxfvAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 40);
    }

    public long qbstsws() {
        return Util.ConvertUnsignedBinary8(this.data, 48);
    }

    public BigInteger qbstswsAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 48);
    }

    public long qbstpws() {
        return Util.ConvertUnsignedBinary8(this.data, 56);
    }

    public BigInteger qbstpwsAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 56);
    }

    public long qbstwio() {
        return Util.ConvertUnsignedBinary8(this.data, 64);
    }

    public BigInteger qbstwioAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 64);
    }

    public long qbstcba() {
        return Util.ConvertUnsignedBinary8(this.data, 72);
    }

    public BigInteger qbstcbaAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 72);
    }

    public long qbstrpi() {
        return Util.ConvertUnsignedBinary8(this.data, 80);
    }

    public BigInteger qbstrpiAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 80);
    }

    public long qbstwpi() {
        return Util.ConvertUnsignedBinary8(this.data, 88);
    }

    public BigInteger qbstwpiAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 88);
    }

    public long qbstdso() {
        return Util.ConvertUnsignedBinary8(this.data, 96);
    }

    public BigInteger qbstdsoAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 96);
    }

    public long qbstimw() {
        return Util.ConvertUnsignedBinary8(this.data, 104);
    }

    public BigInteger qbstimwAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 104);
    }

    public long qbstseq() {
        return Util.ConvertUnsignedBinary8(this.data, 112);
    }

    public BigInteger qbstseqAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 112);
    }

    public long qbstspp() {
        return Util.ConvertUnsignedBinary8(this.data, 120);
    }

    public BigInteger qbstsppAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 120);
    }

    public long qbstspd() {
        return Util.ConvertUnsignedBinary8(this.data, 128);
    }

    public BigInteger qbstspdAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 128);
    }

    public long qbstree() {
        return Util.ConvertUnsignedBinary8(this.data, 136);
    }

    public BigInteger qbstreeAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 136);
    }

    public long qbstdwt() {
        return Util.ConvertUnsignedBinary8(this.data, 144);
    }

    public BigInteger qbstdwtAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 144);
    }

    public long qbstdmc() {
        return Util.ConvertUnsignedBinary8(this.data, 152);
    }

    public BigInteger qbstdmcAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 152);
    }

    public long qbstmig() {
        return Util.ConvertUnsignedBinary8(this.data, 160);
    }

    public BigInteger qbstmigAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 160);
    }

    public long qbstrto() {
        return Util.ConvertUnsignedBinary8(this.data, 168);
    }

    public BigInteger qbstrtoAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 168);
    }

    public long qbstpio() {
        return Util.ConvertUnsignedBinary8(this.data, 176);
    }

    public BigInteger qbstpioAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 176);
    }

    public long qbstwkpd() {
        return Util.ConvertUnsignedBinary8(this.data, 184);
    }

    public BigInteger qbstwkpdAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 184);
    }

    public long qbstmax() {
        return Util.ConvertUnsignedBinary8(this.data, 192);
    }

    public BigInteger qbstmaxAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 192);
    }

    public long qbstwfm() {
        return Util.ConvertUnsignedBinary8(this.data, 200);
    }

    public BigInteger qbstwfmAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 200);
    }

    public long qbstwdrp() {
        return Util.ConvertUnsignedBinary8(this.data, 208);
    }

    public BigInteger qbstwdrpAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 208);
    }

    public long qbstwbvq() {
        return Util.ConvertUnsignedBinary8(this.data, 216);
    }

    public BigInteger qbstwbvqAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 216);
    }

    public long qbstwfr() {
        return Util.ConvertUnsignedBinary8(this.data, 224);
    }

    public BigInteger qbstwfrAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 224);
    }

    public long qbstwft() {
        return Util.ConvertUnsignedBinary8(this.data, 232);
    }

    public BigInteger qbstwftAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 232);
    }

    public long qbstwfd() {
        return Util.ConvertUnsignedBinary8(this.data, 240);
    }

    public BigInteger qbstwfdAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 240);
    }

    public long qbstwff() {
        return Util.ConvertUnsignedBinary8(this.data, 248);
    }

    public BigInteger qbstwffAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 248);
    }

    public long qbstlpf() {
        return Util.ConvertUnsignedBinary8(this.data, 256);
    }

    public BigInteger qbstlpfAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 256);
    }

    public long qbstdpf() {
        return Util.ConvertUnsignedBinary8(this.data, 264);
    }

    public BigInteger qbstdpfAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 264);
    }

    public long qbstvpa() {
        return Util.ConvertUnsignedBinary8(this.data, 272);
    }

    public BigInteger qbstvpaAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 272);
    }

    public long qbstpco() {
        return Util.ConvertUnsignedBinary8(this.data, 280);
    }

    public BigInteger qbstpcoAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 280);
    }

    public long qbstcio() {
        return Util.ConvertUnsignedBinary8(this.data, 288);
    }

    public BigInteger qbstcioAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 288);
    }

    public long qbstvpl() {
        return Util.ConvertUnsignedBinary8(this.data, 296);
    }

    public BigInteger qbstvplAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 296);
    }

    public long qbstdpp() {
        return Util.ConvertUnsignedBinary8(this.data, 304);
    }

    public BigInteger qbstdppAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 304);
    }

    public long qbstlpp() {
        return Util.ConvertUnsignedBinary8(this.data, 312);
    }

    public BigInteger qbstlppAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 312);
    }

    public long qbstdio() {
        return Util.ConvertUnsignedBinary8(this.data, 320);
    }

    public BigInteger qbstdioAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 320);
    }

    public long qbstlio() {
        return Util.ConvertUnsignedBinary8(this.data, 328);
    }

    public BigInteger qbstlioAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 328);
    }

    public long qbstsgt() {
        return Util.ConvertUnsignedBinary8(this.data, 336);
    }

    public BigInteger qbstsgtAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 336);
    }

    public long qbstsio() {
        return Util.ConvertUnsignedBinary8(this.data, 344);
    }

    public BigInteger qbstsioAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 344);
    }

    public long qbstngt() {
        return Util.ConvertUnsignedBinary8(this.data, 352);
    }

    public BigInteger qbstngtAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 352);
    }

    public long qbstxis() {
        return Util.ConvertUnsignedBinary8(this.data, 360);
    }

    public BigInteger qbstxisAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 360);
    }

    public long qbstjis() {
        return Util.ConvertUnsignedBinary8(this.data, 368);
    }

    public BigInteger qbstjisAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 368);
    }

    public long qbstpqo() {
        return Util.ConvertUnsignedBinary8(this.data, 376);
    }

    public BigInteger qbstpqoAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 376);
    }

    public long qbstpqf() {
        return Util.ConvertUnsignedBinary8(this.data, 384);
    }

    public BigInteger qbstpqfAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 384);
    }

    public long qbstpl1() {
        return Util.ConvertUnsignedBinary8(this.data, 392);
    }

    public BigInteger qbstpl1AsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 392);
    }

    public long qbstpl2() {
        return Util.ConvertUnsignedBinary8(this.data, 400);
    }

    public BigInteger qbstpl2AsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 400);
    }

    public long qbstnsg() {
        return Util.ConvertUnsignedBinary8(this.data, 408);
    }

    public BigInteger qbstnsgAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 408);
    }

    public long qbstsyio() {
        return Util.ConvertUnsignedBinary8(this.data, 416);
    }

    public BigInteger qbstsyioAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 416);
    }

    public long qbstsioc() {
        return Util.ConvertUnsignedBinary8(this.data, 424);
    }

    public BigInteger qbstsiocAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 424);
    }

    public long qbstlpl() {
        return Util.ConvertUnsignedBinary8(this.data, 448);
    }

    public BigInteger qbstlplAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 448);
    }

    public long qbstsmin() {
        return Util.ConvertUnsignedBinary8(this.data, 456);
    }

    public BigInteger qbstsminAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 456);
    }

    public long qbstsmax() {
        return Util.ConvertUnsignedBinary8(this.data, 464);
    }

    public BigInteger qbstsmaxAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 464);
    }

    public long qbsthst() {
        return Util.ConvertUnsignedBinary8(this.data, 472);
    }

    public BigInteger qbsthstAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 472);
    }

    public long qbstrhs() {
        return Util.ConvertUnsignedBinary8(this.data, 480);
    }

    public BigInteger qbstrhsAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 480);
    }

    public long qbstaget() {
        return Util.ConvertUnsignedBinary8(this.data, 488);
    }

    public BigInteger qbstagetAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 488);
    }

    public long qbstasge() {
        return Util.ConvertUnsignedBinary8(this.data, 496);
    }

    public BigInteger qbstasgeAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 496);
    }

    public long qbstasyn() {
        return Util.ConvertUnsignedBinary8(this.data, 504);
    }

    public BigInteger qbstasynAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 504);
    }

    public long qbstasse() {
        return Util.ConvertUnsignedBinary8(this.data, 512);
    }

    public BigInteger qbstasseAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 512);
    }

    public static Qbst create(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        return new Qbst(Data2, offset, length, parent);
    }

    static enum Field {
        qbstpid(0, 4),
        qbstflg(4, 1),
        qbstget(8, 8),
        qbstrio(16, 8),
        qbstdwv(24, 8),
        qbstxfl(32, 8),
        qbstxfv(40, 8),
        qbstsws(48, 8),
        qbstpws(56, 8),
        qbstwio(64, 8),
        qbstcba(72, 8),
        qbstrpi(80, 8),
        qbstwpi(88, 8),
        qbstdso(96, 8),
        qbstimw(104, 8),
        qbstseq(112, 8),
        qbstspp(120, 8),
        qbstspd(128, 8),
        qbstree(136, 8),
        qbstdwt(144, 8),
        qbstdmc(152, 8),
        qbstmig(160, 8),
        qbstrto(168, 8),
        qbstpio(176, 8),
        qbstwkpd(184, 8),
        qbstmax(192, 8),
        qbstwfm(200, 8),
        qbstwdrp(208, 8),
        qbstwbvq(216, 8),
        qbstwfr(224, 8),
        qbstwft(232, 8),
        qbstwfd(240, 8),
        qbstwff(248, 8),
        qbstlpf(256, 8),
        qbstdpf(264, 8),
        qbstvpa(272, 8),
        qbstpco(280, 8),
        qbstcio(288, 8),
        qbstvpl(296, 8),
        qbstdpp(304, 8),
        qbstlpp(312, 8),
        qbstdio(320, 8),
        qbstlio(328, 8),
        qbstsgt(336, 8),
        qbstsio(344, 8),
        qbstngt(352, 8),
        qbstxis(360, 8),
        qbstjis(368, 8),
        qbstpqo(376, 8),
        qbstpqf(384, 8),
        qbstpl1(392, 8),
        qbstpl2(400, 8),
        qbstnsg(408, 8),
        qbstsyio(416, 8),
        qbstsioc(424, 8),
        qbstlpl(448, 8),
        qbstsmin(456, 8),
        qbstsmax(464, 8),
        qbsthst(472, 8),
        qbstrhs(480, 8),
        qbstaget(488, 8),
        qbstasge(496, 8),
        qbstasyn(504, 8),
        qbstasse(512, 8);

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

