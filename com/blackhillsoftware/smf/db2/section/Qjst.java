/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.db2.section;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.db2.SmfDb2Record;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;
import java.time.Duration;

public final class Qjst
extends SmfData {
    private Qjst(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        super(Data2, offset, length);
    }

    public String qjstid() {
        return Util.ConvertEbcdic(this.data, 0, 2);
    }

    public int qjstll() {
        return Util.ConvertUnsignedBinary2(this.data, 2);
    }

    public String qjsteid() {
        return Util.ConvertEbcdic(this.data, 4, 4);
    }

    public long qjstwrw() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public long qjstwrnw() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public long qjstwrf() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public long qjstwtb() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public long qjstrbuf() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public long qjstract() {
        return Util.ConvertUnsignedBinary4(this.data, 28);
    }

    public long qjstrarh() {
        return Util.ConvertUnsignedBinary4(this.data, 32);
    }

    public long qjsttvc() {
        return Util.ConvertUnsignedBinary4(this.data, 36);
    }

    public long qjstbsds() {
        return Util.ConvertUnsignedBinary4(this.data, 40);
    }

    public long qjstbffl() {
        return Util.ConvertUnsignedBinary4(this.data, 44);
    }

    public long qjstbfwr() {
        return Util.ConvertUnsignedBinary4(this.data, 48);
    }

    public long qjstalr() {
        return Util.ConvertUnsignedBinary4(this.data, 52);
    }

    public long qjstalw() {
        return Util.ConvertUnsignedBinary4(this.data, 56);
    }

    public long qjstciof() {
        return Util.ConvertUnsignedBinary4(this.data, 60);
    }

    public long qjstwur() {
        return Util.ConvertUnsignedBinary4(this.data, 64);
    }

    public long qjstlama() {
        return Util.ConvertUnsignedBinary4(this.data, 68);
    }

    public long qjstlams() {
        return Util.ConvertUnsignedBinary4(this.data, 72);
    }

    public long qjstlsus() {
        return Util.ConvertUnsignedBinary4(this.data, 76);
    }

    public long qjstlogw() {
        return Util.ConvertUnsignedBinary4(this.data, 80);
    }

    public long qjstciwr() {
        return Util.ConvertUnsignedBinary4(this.data, 84);
    }

    public long qjstserw() {
        return Util.ConvertUnsignedBinary4(this.data, 88);
    }

    public long qjstthrw() {
        return Util.ConvertUnsignedBinary4(this.data, 92);
    }

    public long qjstbpag() {
        return Util.ConvertUnsignedBinary4(this.data, 96);
    }

    public long qjstspnn() {
        return Util.ConvertUnsignedBinary4(this.data, 100);
    }

    public long qjstspni() {
        return Util.ConvertUnsignedBinary8(this.data, 104);
    }

    public BigInteger qjstspniAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 104);
    }

    public String qjstcl16() {
        return Util.ConvertEbcdic(this.data, 112, 16);
    }

    public long qjstclid() {
        return Util.ConvertUnsignedBinary4(this.data, 112);
    }

    public String qjstcl2() {
        return Util.ConvertEbcdic(this.data, 116, 2);
    }

    public String qjstclsn() {
        return Util.ConvertEbcdic(this.data, 118, 10);
    }

    public Duration qjstdpxt() {
        return Util.Binary8USSeconds(this.data, 128);
    }

    public double qjstdpxtSeconds() {
        return Util.ToSeconds(this.qjstdpxt());
    }

    public BigInteger qjstdpxtRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 128);
    }

    public long qjstdpxn() {
        return Util.ConvertUnsignedBinary4(this.data, 136);
    }

    public long qjstcdds() {
        return Util.ConvertUnsignedBinary4(this.data, 140);
    }

    public long qjstsycw() {
        return Util.ConvertUnsignedBinary4(this.data, 144);
    }

    public long qjstsycf() {
        return Util.ConvertUnsignedBinary4(this.data, 148);
    }

    public String qjstaval() {
        return Util.ConvertEbcdic(this.data, 152, 104);
    }

    public static Qjst create(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        return new Qjst(Data2, offset, length, parent);
    }

    static enum Field {
        qjstid(0, 2),
        qjstll(2, 2),
        qjsteid(4, 4),
        qjstwrw(8, 4),
        qjstwrnw(12, 4),
        qjstwrf(16, 4),
        qjstwtb(20, 4),
        qjstrbuf(24, 4),
        qjstract(28, 4),
        qjstrarh(32, 4),
        qjsttvc(36, 4),
        qjstbsds(40, 4),
        qjstbffl(44, 4),
        qjstbfwr(48, 4),
        qjstalr(52, 4),
        qjstalw(56, 4),
        qjstciof(60, 4),
        qjstwur(64, 4),
        qjstlama(68, 4),
        qjstlams(72, 4),
        qjstlsus(76, 4),
        qjstlogw(80, 4),
        qjstciwr(84, 4),
        qjstserw(88, 4),
        qjstthrw(92, 4),
        qjstbpag(96, 4),
        qjstspnn(100, 4),
        qjstspni(104, 8),
        qjstcl16(112, 16),
        qjstclid(112, 4),
        qjstcl2(116, 2),
        qjstclsn(118, 10),
        qjstdpxt(128, 8),
        qjstdpxn(136, 4),
        qjstcdds(140, 4),
        qjstsycw(144, 4),
        qjstsycf(148, 4),
        qjstaval(152, 104);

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

