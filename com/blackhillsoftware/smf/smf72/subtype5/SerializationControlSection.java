/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf72.subtype5;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;
import java.time.Duration;

public final class SerializationControlSection
extends SmfData {
    private SerializationControlSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int r725sgmo() {
        return Util.ConvertUnsignedBinary1(this.data, 0);
    }

    public long r725scms() {
        return Util.ConvertUnsignedBinary8(this.data, 16);
    }

    public BigInteger r725scmsAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 16);
    }

    public long r725scma() {
        return Util.ConvertUnsignedBinary8(this.data, 24);
    }

    public BigInteger r725scmaAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 24);
    }

    public Duration r725scmt() {
        return Util.Binary8MSSeconds(this.data, 32);
    }

    public double r725scmtSeconds() {
        return Util.ToSeconds(this.r725scmt());
    }

    public BigInteger r725scmtRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 32);
    }

    public long r725seds() {
        return Util.ConvertUnsignedBinary8(this.data, 48);
    }

    public BigInteger r725sedsAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 48);
    }

    public long r725seda() {
        return Util.ConvertUnsignedBinary8(this.data, 56);
    }

    public BigInteger r725sedaAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 56);
    }

    public Duration r725sedt() {
        return Util.Binary8MSSeconds(this.data, 64);
    }

    public double r725sedtSeconds() {
        return Util.ToSeconds(this.r725sedt());
    }

    public BigInteger r725sedtRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 64);
    }

    public long r725slas() {
        return Util.ConvertUnsignedBinary8(this.data, 80);
    }

    public BigInteger r725slasAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 80);
    }

    public long r725slaa() {
        return Util.ConvertUnsignedBinary8(this.data, 88);
    }

    public BigInteger r725slaaAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 88);
    }

    public Duration r725slat() {
        return Util.Binary8MSSeconds(this.data, 96);
    }

    public double r725slatSeconds() {
        return Util.ToSeconds(this.r725slat());
    }

    public BigInteger r725slatRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 96);
    }

    public long r725ssms() {
        return Util.ConvertUnsignedBinary8(this.data, 112);
    }

    public BigInteger r725ssmsAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 112);
    }

    public long r725ssma() {
        return Util.ConvertUnsignedBinary8(this.data, 120);
    }

    public BigInteger r725ssmaAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 120);
    }

    public Duration r725ssmt() {
        return Util.Binary8MSSeconds(this.data, 128);
    }

    public double r725ssmtSeconds() {
        return Util.ToSeconds(this.r725ssmt());
    }

    public BigInteger r725ssmtRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 128);
    }

    public long r725slos() {
        return Util.ConvertUnsignedBinary8(this.data, 144);
    }

    public BigInteger r725slosAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 144);
    }

    public long r725sloa() {
        return Util.ConvertUnsignedBinary8(this.data, 152);
    }

    public BigInteger r725sloaAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 152);
    }

    public Duration r725slot() {
        return Util.Binary8MSSeconds(this.data, 160);
    }

    public double r725slotSeconds() {
        return Util.ToSeconds(this.r725slot());
    }

    public BigInteger r725slotRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 160);
    }

    public long r725scls() {
        return Util.ConvertUnsignedBinary8(this.data, 176);
    }

    public BigInteger r725sclsAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 176);
    }

    public long r725scla() {
        return Util.ConvertUnsignedBinary8(this.data, 184);
    }

    public BigInteger r725sclaAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 184);
    }

    public Duration r725sclt() {
        return Util.Binary8MSSeconds(this.data, 192);
    }

    public double r725scltSeconds() {
        return Util.ToSeconds(this.r725sclt());
    }

    public BigInteger r725scltRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 192);
    }

    public long r725slrc() {
        return Util.ConvertUnsignedBinary8(this.data, 208);
    }

    public BigInteger r725slrcAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 208);
    }

    public Duration r725slrt() {
        return Util.Binary8MSSeconds(this.data, 216);
    }

    public double r725slrtSeconds() {
        return Util.ToSeconds(this.r725slrt());
    }

    public BigInteger r725slrtRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 216);
    }

    public double r725slrqSecondsSq() {
        return Util.Binary16MSSquared(this.data, 224);
    }

    public BigInteger r725slrqRawValue() {
        return Util.ConvertBigInteger(this.data, 224, 16);
    }

    public long r725sstr() {
        return Util.ConvertUnsignedBinary8(this.data, 240);
    }

    public BigInteger r725sstrAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 240);
    }

    public long r725ssts() {
        return Util.ConvertUnsignedBinary8(this.data, 248);
    }

    public BigInteger r725sstsAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 248);
    }

    public Duration r725sstt() {
        return Util.Binary8MSSeconds(this.data, 256);
    }

    public double r725ssttSeconds() {
        return Util.ToSeconds(this.r725sstt());
    }

    public BigInteger r725ssttRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 256);
    }

    public double r725sstqSecondsSq() {
        return Util.Binary16MSSquared(this.data, 272);
    }

    public BigInteger r725sstqRawValue() {
        return Util.ConvertBigInteger(this.data, 272, 16);
    }

    public long r725ssyr() {
        return Util.ConvertUnsignedBinary8(this.data, 288);
    }

    public BigInteger r725ssyrAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 288);
    }

    public long r725ssys() {
        return Util.ConvertUnsignedBinary8(this.data, 296);
    }

    public BigInteger r725ssysAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 296);
    }

    public Duration r725ssyt() {
        return Util.Binary8MSSeconds(this.data, 304);
    }

    public double r725ssytSeconds() {
        return Util.ToSeconds(this.r725ssyt());
    }

    public BigInteger r725ssytRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 304);
    }

    public double r725ssyqSecondsSq() {
        return Util.Binary16MSSquared(this.data, 320);
    }

    public BigInteger r725ssyqRawValue() {
        return Util.ConvertBigInteger(this.data, 320, 16);
    }

    public long r725sssr() {
        return Util.ConvertUnsignedBinary8(this.data, 336);
    }

    public BigInteger r725sssrAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 336);
    }

    public long r725ssss() {
        return Util.ConvertUnsignedBinary8(this.data, 344);
    }

    public BigInteger r725ssssAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 344);
    }

    public Duration r725ssst() {
        return Util.Binary8MSSeconds(this.data, 352);
    }

    public double r725ssstSeconds() {
        return Util.ToSeconds(this.r725ssst());
    }

    public BigInteger r725ssstRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 352);
    }

    public double r725sssqSecondsSq() {
        return Util.Binary16MSSquared(this.data, 368);
    }

    public BigInteger r725sssqRawValue() {
        return Util.ConvertBigInteger(this.data, 368, 16);
    }

    public static SerializationControlSection create(byte[] Data2, int offset, int length) {
        return new SerializationControlSection(Data2, offset, length);
    }

    static enum Field {
        r725sgmo(0, 1),
        r725scms(16, 8),
        r725scma(24, 8),
        r725scmt(32, 8),
        r725seds(48, 8),
        r725seda(56, 8),
        r725sedt(64, 8),
        r725slas(80, 8),
        r725slaa(88, 8),
        r725slat(96, 8),
        r725ssms(112, 8),
        r725ssma(120, 8),
        r725ssmt(128, 8),
        r725slos(144, 8),
        r725sloa(152, 8),
        r725slot(160, 8),
        r725scls(176, 8),
        r725scla(184, 8),
        r725sclt(192, 8),
        r725slrc(208, 8),
        r725slrt(216, 8),
        r725slrq(224, 16),
        r725sstr(240, 8),
        r725ssts(248, 8),
        r725sstt(256, 8),
        r725sstq(272, 16),
        r725ssyr(288, 8),
        r725ssys(296, 8),
        r725ssyt(304, 8),
        r725ssyq(320, 16),
        r725sssr(336, 8),
        r725ssss(344, 8),
        r725ssst(352, 8),
        r725sssq(368, 16);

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

