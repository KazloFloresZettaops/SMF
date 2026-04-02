/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf92;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;
import java.time.Duration;
import java.time.ZonedDateTime;

public final class PerFilesystemUsageInformation
extends SmfData {
    private PerFilesystemUsageInformation(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public ZonedDateTime smf92fst() {
        return Util.Binary16StckeTime(this.data, 0);
    }

    public BigInteger smf92fstRawValue() {
        return Util.ConvertBigInteger(this.data, 0, 16);
    }

    public long smf92fsvn() {
        return Util.ConvertUnsignedBinary8(this.data, 16);
    }

    public BigInteger smf92fsvnAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 16);
    }

    public long smf92fsvu() {
        return Util.ConvertUnsignedBinary8(this.data, 24);
    }

    public BigInteger smf92fsvuAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 24);
    }

    public long smf92fsop() {
        return Util.ConvertUnsignedBinary8(this.data, 32);
    }

    public BigInteger smf92fsopAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 32);
    }

    public long smf92fsus() {
        return Util.ConvertUnsignedBinary8(this.data, 40);
    }

    public BigInteger smf92fsusAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 40);
    }

    public long smf92fsmt() {
        return Util.ConvertUnsignedBinary8(this.data, 48);
    }

    public BigInteger smf92fsmtAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 48);
    }

    public long smf92fsar() {
        return Util.ConvertUnsignedBinary8(this.data, 56);
    }

    public BigInteger smf92fsarAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 56);
    }

    public Duration smf92fsrr() {
        return Util.Binary8USSeconds(this.data, 64);
    }

    public double smf92fsrrSeconds() {
        return Util.ToSeconds(this.smf92fsrr());
    }

    public BigInteger smf92fsrrRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 64);
    }

    public long smf92fsaw() {
        return Util.ConvertUnsignedBinary8(this.data, 72);
    }

    public BigInteger smf92fsawAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 72);
    }

    public Duration smf92fswr() {
        return Util.Binary8USSeconds(this.data, 80);
    }

    public double smf92fswrSeconds() {
        return Util.ToSeconds(this.smf92fswr());
    }

    public BigInteger smf92fswrRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 80);
    }

    public long smf92fsxr() {
        return Util.ConvertUnsignedBinary8(this.data, 88);
    }

    public BigInteger smf92fsxrAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 88);
    }

    public long smf92fsxw() {
        return Util.ConvertUnsignedBinary8(this.data, 96);
    }

    public BigInteger smf92fsxwAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 96);
    }

    public Duration smf92fsxrr() {
        return Util.Binary8USSeconds(this.data, 104);
    }

    public double smf92fsxrrSeconds() {
        return Util.ToSeconds(this.smf92fsxrr());
    }

    public BigInteger smf92fsxrrRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 104);
    }

    public Duration smf92fsxwr() {
        return Util.Binary8USSeconds(this.data, 112);
    }

    public double smf92fsxwrSeconds() {
        return Util.ToSeconds(this.smf92fsxwr());
    }

    public BigInteger smf92fsxwrRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 112);
    }

    public long smf92fses() {
        return Util.ConvertUnsignedBinary8(this.data, 120);
    }

    public BigInteger smf92fsesAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 120);
    }

    public long smf92fsio() {
        return Util.ConvertUnsignedBinary8(this.data, 128);
    }

    public BigInteger smf92fsioAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 128);
    }

    public long smf92fscm() {
        return Util.ConvertUnsignedBinary8(this.data, 136);
    }

    public BigInteger smf92fscmAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 136);
    }

    public long smf92fsca() {
        return Util.ConvertUnsignedBinary8(this.data, 144);
    }

    public BigInteger smf92fscaAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 144);
    }

    public ZonedDateTime smf92fsmn() {
        return Util.Binary16StckeTime(this.data, 152);
    }

    public BigInteger smf92fsmnRawValue() {
        return Util.ConvertBigInteger(this.data, 152, 16);
    }

    public String smf92fsdd() {
        return Util.ConvertEbcdic(this.data, 168, 8);
    }

    public long smf92fstk() {
        return Util.ConvertUnsignedBinary8(this.data, 176);
    }

    public BigInteger smf92fstkAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 176);
    }

    public long smf92fsdr() {
        return Util.ConvertUnsignedBinary8(this.data, 184);
    }

    public BigInteger smf92fsdrAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 184);
    }

    public long smf92fsdrb() {
        return Util.ConvertUnsignedBinary8(this.data, 192);
    }

    public BigInteger smf92fsdrbAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 192);
    }

    public long smf92fsdw() {
        return Util.ConvertUnsignedBinary8(this.data, 200);
    }

    public BigInteger smf92fsdwAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 200);
    }

    public long smf92fsdwb() {
        return Util.ConvertUnsignedBinary8(this.data, 208);
    }

    public BigInteger smf92fsdwbAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 208);
    }

    public long smf92fsdwc() {
        return Util.ConvertUnsignedBinary8(this.data, 216);
    }

    public BigInteger smf92fsdwcAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 216);
    }

    public long smf92fsdwt() {
        return Util.ConvertUnsignedBinary8(this.data, 224);
    }

    public BigInteger smf92fsdwtAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 224);
    }

    public String smf92fsnm() {
        return Util.ConvertEbcdic(this.data, 232, 45);
    }

    public static PerFilesystemUsageInformation create(byte[] Data2, int offset, int length) {
        return new PerFilesystemUsageInformation(Data2, offset, length);
    }

    static enum Field {
        smf92fst(0, 16),
        smf92fsvn(16, 8),
        smf92fsvu(24, 8),
        smf92fsop(32, 8),
        smf92fsus(40, 8),
        smf92fsmt(48, 8),
        smf92fsar(56, 8),
        smf92fsrr(64, 8),
        smf92fsaw(72, 8),
        smf92fswr(80, 8),
        smf92fsxr(88, 8),
        smf92fsxw(96, 8),
        smf92fsxrr(104, 8),
        smf92fsxwr(112, 8),
        smf92fses(120, 8),
        smf92fsio(128, 8),
        smf92fscm(136, 8),
        smf92fsca(144, 8),
        smf92fsmn(152, 16),
        smf92fsdd(168, 8),
        smf92fstk(176, 8),
        smf92fsdr(184, 8),
        smf92fsdrb(192, 8),
        smf92fsdw(200, 8),
        smf92fsdwb(208, 8),
        smf92fsdwc(216, 8),
        smf92fsdwt(224, 8),
        smf92fsnm(232, 45);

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

