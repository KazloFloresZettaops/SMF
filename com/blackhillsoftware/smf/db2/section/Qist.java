/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.db2.section;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.db2.SmfDb2Record;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;
import java.time.Duration;

public final class Qist
extends SmfData {
    private Qist(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        super(Data2, offset, length);
    }

    public int qiid() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public int qilen() {
        return Util.ConvertUnsignedBinary2(this.data, 2);
    }

    public String qieye() {
        return Util.ConvertEbcdic(this.data, 4, 4);
    }

    public long qistrllm() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public long qistrplm() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public long qistrhig() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public long qistrcur() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public long qistrstg() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public long qistrmax() {
        return Util.ConvertUnsignedBinary4(this.data, 28);
    }

    public long qistcols() {
        return Util.ConvertUnsignedBinary4(this.data, 32);
    }

    public long qistwfne() {
        return Util.ConvertUnsignedBinary4(this.data, 52);
    }

    public long qistwfp1() {
        return Util.ConvertUnsignedBinary4(this.data, 72);
    }

    public long qistwfp2() {
        return Util.ConvertUnsignedBinary4(this.data, 76);
    }

    public long qistrcci() {
        return Util.ConvertUnsignedBinary4(this.data, 80);
    }

    public long qistrccd() {
        return Util.ConvertUnsignedBinary4(this.data, 84);
    }

    public long qistrccu() {
        return Util.ConvertUnsignedBinary4(this.data, 88);
    }

    public long qistwmxa() {
        return Util.ConvertUnsignedBinary8(this.data, 96);
    }

    public BigInteger qistwmxaAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 96);
    }

    public long qistwmxu() {
        return Util.ConvertUnsignedBinary8(this.data, 104);
    }

    public BigInteger qistwmxuAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 104);
    }

    public long qistwcto() {
        return Util.ConvertUnsignedBinary8(this.data, 112);
    }

    public BigInteger qistwctoAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 112);
    }

    public long qistw4k() {
        return Util.ConvertUnsignedBinary8(this.data, 120);
    }

    public BigInteger qistw4kAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 120);
    }

    public long qistw32k() {
        return Util.ConvertUnsignedBinary8(this.data, 128);
    }

    public BigInteger qistw32kAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 128);
    }

    public long qistimac() {
        return Util.ConvertUnsignedBinary8(this.data, 136);
    }

    public BigInteger qistimacAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 136);
    }

    public long qistimsc() {
        return Util.ConvertUnsignedBinary8(this.data, 144);
    }

    public BigInteger qistimscAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 144);
    }

    public long qistimah() {
        return Util.ConvertUnsignedBinary8(this.data, 152);
    }

    public BigInteger qistimahAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 152);
    }

    public long qistimsh() {
        return Util.ConvertUnsignedBinary8(this.data, 160);
    }

    public BigInteger qistimshAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 160);
    }

    public long qistsiac() {
        return Util.ConvertUnsignedBinary8(this.data, 168);
    }

    public BigInteger qistsiacAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 168);
    }

    public long qistsisc() {
        return Util.ConvertUnsignedBinary8(this.data, 176);
    }

    public BigInteger qistsiscAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 176);
    }

    public long qistsiah() {
        return Util.ConvertUnsignedBinary8(this.data, 184);
    }

    public BigInteger qistsiahAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 184);
    }

    public long qistsish() {
        return Util.ConvertUnsignedBinary8(this.data, 192);
    }

    public BigInteger qistsishAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 192);
    }

    public long qistwfrhig() {
        return Util.ConvertUnsignedBinary8(this.data, 200);
    }

    public BigInteger qistwfrhigAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 200);
    }

    public long qistwfrcur() {
        return Util.ConvertUnsignedBinary8(this.data, 208);
    }

    public BigInteger qistwfrcurAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 208);
    }

    public long qisti2ac() {
        return Util.ConvertUnsignedBinary8(this.data, 216);
    }

    public BigInteger qisti2acAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 216);
    }

    public long qisti2ah() {
        return Util.ConvertUnsignedBinary8(this.data, 224);
    }

    public BigInteger qisti2ahAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 224);
    }

    public long qisti2of() {
        return Util.ConvertUnsignedBinary8(this.data, 232);
    }

    public BigInteger qisti2ofAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 232);
    }

    public long qistimnc() {
        return Util.ConvertUnsignedBinary8(this.data, 240);
    }

    public BigInteger qistimncAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 240);
    }

    public long qistasth() {
        return Util.ConvertUnsignedBinary4(this.data, 248);
    }

    public long qistssth() {
        return Util.ConvertUnsignedBinary4(this.data, 252);
    }

    public long qistamxu() {
        return Util.ConvertUnsignedBinary8(this.data, 256);
    }

    public BigInteger qistamxuAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 256);
    }

    public long qistwstg() {
        return Util.ConvertUnsignedBinary8(this.data, 264);
    }

    public BigInteger qistwstgAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 264);
    }

    public long qistdgttstg() {
        return Util.ConvertUnsignedBinary8(this.data, 272);
    }

    public BigInteger qistdgttstgAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 272);
    }

    public long qistdgttcto() {
        return Util.ConvertUnsignedBinary8(this.data, 280);
    }

    public BigInteger qistdgttctoAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 280);
    }

    public long qistdgttmxu() {
        return Util.ConvertUnsignedBinary8(this.data, 288);
    }

    public BigInteger qistdgttmxuAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 288);
    }

    public long qistwfstg() {
        return Util.ConvertUnsignedBinary8(this.data, 296);
    }

    public BigInteger qistwfstgAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 296);
    }

    public long qistwfcto() {
        return Util.ConvertUnsignedBinary8(this.data, 304);
    }

    public BigInteger qistwfctoAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 304);
    }

    public long qistwfmxu() {
        return Util.ConvertUnsignedBinary8(this.data, 312);
    }

    public BigInteger qistwfmxuAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 312);
    }

    public long qistinpa() {
        return Util.ConvertUnsignedBinary8(this.data, 320);
    }

    public BigInteger qistinpaAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 320);
    }

    public long qistinpd() {
        return Util.ConvertUnsignedBinary8(this.data, 328);
    }

    public BigInteger qistinpdAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 328);
    }

    public long qisttravmin() {
        return Util.ConvertUnsignedBinary4(this.data, 336);
    }

    public long qistftbcant() {
        return Util.ConvertUnsignedBinary4(this.data, 340);
    }

    public long qistftbcan() {
        return Util.ConvertUnsignedBinary4(this.data, 344);
    }

    public long qistftbsize() {
        return Util.ConvertUnsignedBinary4(this.data, 348);
    }

    public long qistftbnump() {
        return Util.ConvertUnsignedBinary4(this.data, 352);
    }

    public long qistftbnumc() {
        return Util.ConvertUnsignedBinary4(this.data, 356);
    }

    public long qistinpr() {
        return Util.ConvertUnsignedBinary4(this.data, 360);
    }

    public long qistinpe() {
        return Util.ConvertUnsignedBinary4(this.data, 364);
    }

    public Duration qistlrcp() {
        return Util.Binary8StckInterval(this.data, 368);
    }

    public double qistlrcpSeconds() {
        return Util.ToSeconds(this.qistlrcp());
    }

    public long qistlrcpRawValue() {
        return Util.ConvertSignedBinary8(this.data, 368);
    }

    public Duration qistlrzi() {
        return Util.Binary8StckInterval(this.data, 376);
    }

    public double qistlrziSeconds() {
        return Util.ToSeconds(this.qistlrzi());
    }

    public long qistlrziRawValue() {
        return Util.ConvertSignedBinary8(this.data, 376);
    }

    public Duration qistlrze() {
        return Util.Binary8StckInterval(this.data, 384);
    }

    public double qistlrzeSeconds() {
        return Util.ToSeconds(this.qistlrze());
    }

    public long qistlrzeRawValue() {
        return Util.ConvertSignedBinary8(this.data, 384);
    }

    public long qistcondlkf() {
        return Util.ConvertUnsignedBinary8(this.data, 392);
    }

    public BigInteger qistcondlkfAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 392);
    }

    public long qistretrylk() {
        return Util.ConvertUnsignedBinary8(this.data, 400);
    }

    public BigInteger qistretrylkAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 400);
    }

    public static Qist create(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        return new Qist(Data2, offset, length, parent);
    }

    static enum Field {
        qiid(0, 2),
        qilen(2, 2),
        qieye(4, 4),
        qistrllm(8, 4),
        qistrplm(12, 4),
        qistrhig(16, 4),
        qistrcur(20, 4),
        qistrstg(24, 4),
        qistrmax(28, 4),
        qistcols(32, 4),
        qistwfne(52, 4),
        qistwfp1(72, 4),
        qistwfp2(76, 4),
        qistrcci(80, 4),
        qistrccd(84, 4),
        qistrccu(88, 4),
        qistwmxa(96, 8),
        qistwmxu(104, 8),
        qistwcto(112, 8),
        qistw4k(120, 8),
        qistw32k(128, 8),
        qistimac(136, 8),
        qistimsc(144, 8),
        qistimah(152, 8),
        qistimsh(160, 8),
        qistsiac(168, 8),
        qistsisc(176, 8),
        qistsiah(184, 8),
        qistsish(192, 8),
        qistwfrhig(200, 8),
        qistwfrcur(208, 8),
        qisti2ac(216, 8),
        qisti2ah(224, 8),
        qisti2of(232, 8),
        qistimnc(240, 8),
        qistasth(248, 4),
        qistssth(252, 4),
        qistamxu(256, 8),
        qistwstg(264, 8),
        qistdgttstg(272, 8),
        qistdgttcto(280, 8),
        qistdgttmxu(288, 8),
        qistwfstg(296, 8),
        qistwfcto(304, 8),
        qistwfmxu(312, 8),
        qistinpa(320, 8),
        qistinpd(328, 8),
        qisttravmin(336, 4),
        qistftbcant(340, 4),
        qistftbcan(344, 4),
        qistftbsize(348, 4),
        qistftbnump(352, 4),
        qistftbnumc(356, 4),
        qistinpr(360, 4),
        qistinpe(364, 4),
        qistlrcp(368, 8),
        qistlrzi(376, 8),
        qistlrze(384, 8),
        qistcondlkf(392, 8),
        qistretrylk(400, 8);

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

