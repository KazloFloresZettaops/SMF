/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf74.subtype4;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;
import java.time.Duration;

public final class AsynchronousCfDuplexingDataSection
extends SmfData {
    private AsynchronousCfDuplexingDataSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public long r744afo() {
        return Util.ConvertUnsignedBinary8(this.data, 0);
    }

    public BigInteger r744afoAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 0);
    }

    public long r744aheo() {
        return Util.ConvertUnsignedBinary8(this.data, 8);
    }

    public BigInteger r744aheoAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 8);
    }

    public long r744alaoh() {
        return Util.ConvertUnsignedBinary8(this.data, 16);
    }

    public BigInteger r744alaohAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 16);
    }

    public long r744alaosh() {
        return Util.ConvertUnsignedBinary8(this.data, 24);
    }

    public BigInteger r744alaoshAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 24);
    }

    public long r744alcoh() {
        return Util.ConvertUnsignedBinary8(this.data, 32);
    }

    public BigInteger r744alcohAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 32);
    }

    public long r744alcoph() {
        return Util.ConvertUnsignedBinary8(this.data, 40);
    }

    public BigInteger r744alcophAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 40);
    }

    public long r744alao() {
        return Util.ConvertUnsignedBinary8(this.data, 48);
    }

    public BigInteger r744alaoAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 48);
    }

    public long r744alaos() {
        return Util.ConvertUnsignedBinary8(this.data, 56);
    }

    public BigInteger r744alaosAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 56);
    }

    public long r744alco() {
        return Util.ConvertUnsignedBinary8(this.data, 64);
    }

    public BigInteger r744alcoAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 64);
    }

    public long r744alcop() {
        return Util.ConvertUnsignedBinary8(this.data, 72);
    }

    public BigInteger r744alcopAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 72);
    }

    public long r744atpoct() {
        return Util.ConvertUnsignedBinary8(this.data, 80);
    }

    public BigInteger r744atpoctAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 80);
    }

    public long r744atpoc() {
        return Util.ConvertUnsignedBinary8(this.data, 88);
    }

    public BigInteger r744atpocAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 88);
    }

    public long r744arcpot() {
        return Util.ConvertUnsignedBinary8(this.data, 96);
    }

    public BigInteger r744arcpotAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 96);
    }

    public long r744arcpo() {
        return Util.ConvertUnsignedBinary8(this.data, 104);
    }

    public BigInteger r744arcpoAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 104);
    }

    public long r744acqsc() {
        return Util.ConvertUnsignedBinary8(this.data, 112);
    }

    public BigInteger r744acqscAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 112);
    }

    public Duration r744apdt() {
        return Util.Binary8USSeconds(this.data, 120);
    }

    public double r744apdtSeconds() {
        return Util.ToSeconds(this.r744apdt());
    }

    public BigInteger r744apdtRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 120);
    }

    public double r744apdqSecondsSq() {
        return Util.Binary8USSquared(this.data, 128);
    }

    public BigInteger r744apdqRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 128);
    }

    public Duration r744amdt() {
        return Util.Binary8USSeconds(this.data, 136);
    }

    public double r744amdtSeconds() {
        return Util.ToSeconds(this.r744amdt());
    }

    public BigInteger r744amdtRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 136);
    }

    public double r744amdqSecondsSq() {
        return Util.Binary8USSquared(this.data, 144);
    }

    public BigInteger r744amdqRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 144);
    }

    public Duration r744aqdt() {
        return Util.Binary8USSeconds(this.data, 152);
    }

    public double r744aqdtSeconds() {
        return Util.ToSeconds(this.r744aqdt());
    }

    public BigInteger r744aqdtRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 152);
    }

    public double r744aqdqSecondsSq() {
        return Util.Binary8USSquared(this.data, 160);
    }

    public BigInteger r744aqdqRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 160);
    }

    public Duration r744aqst() {
        return Util.Binary8USSeconds(this.data, 168);
    }

    public double r744aqstSeconds() {
        return Util.ToSeconds(this.r744aqst());
    }

    public BigInteger r744aqstRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 168);
    }

    public double r744aqsqSecondsSq() {
        return Util.Binary8USSquared(this.data, 176);
    }

    public BigInteger r744aqsqRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 176);
    }

    public Duration r744acdt() {
        return Util.Binary8USSeconds(this.data, 184);
    }

    public double r744acdtSeconds() {
        return Util.ToSeconds(this.r744acdt());
    }

    public BigInteger r744acdtRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 184);
    }

    public double r744acdqSecondsSq() {
        return Util.Binary8USSquared(this.data, 192);
    }

    public BigInteger r744acdqRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 192);
    }

    public Duration r744ardt() {
        return Util.Binary8USSeconds(this.data, 200);
    }

    public double r744ardtSeconds() {
        return Util.ToSeconds(this.r744ardt());
    }

    public BigInteger r744ardtRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 200);
    }

    public double r744ardqSecondsSq() {
        return Util.Binary8USSquared(this.data, 208);
    }

    public BigInteger r744ardqRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 208);
    }

    public Duration r744aott() {
        return Util.Binary8USSeconds(this.data, 216);
    }

    public double r744aottSeconds() {
        return Util.ToSeconds(this.r744aott());
    }

    public BigInteger r744aottRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 216);
    }

    public double r744aotqSecondsSq() {
        return Util.Binary8USSquared(this.data, 224);
    }

    public BigInteger r744aotqRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 224);
    }

    public Duration r744astt() {
        return Util.Binary8USSeconds(this.data, 232);
    }

    public double r744asttSeconds() {
        return Util.ToSeconds(this.r744astt());
    }

    public BigInteger r744asttRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 232);
    }

    public double r744astqSecondsSq() {
        return Util.Binary8USSquared(this.data, 240);
    }

    public BigInteger r744astqRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 240);
    }

    public static AsynchronousCfDuplexingDataSection create(byte[] Data2, int offset, int length) {
        return new AsynchronousCfDuplexingDataSection(Data2, offset, length);
    }

    static enum Field {
        r744afo(0, 8),
        r744aheo(8, 8),
        r744alaoh(16, 8),
        r744alaosh(24, 8),
        r744alcoh(32, 8),
        r744alcoph(40, 8),
        r744alao(48, 8),
        r744alaos(56, 8),
        r744alco(64, 8),
        r744alcop(72, 8),
        r744atpoct(80, 8),
        r744atpoc(88, 8),
        r744arcpot(96, 8),
        r744arcpo(104, 8),
        r744acqsc(112, 8),
        r744apdt(120, 8),
        r744apdq(128, 8),
        r744amdt(136, 8),
        r744amdq(144, 8),
        r744aqdt(152, 8),
        r744aqdq(160, 8),
        r744aqst(168, 8),
        r744aqsq(176, 8),
        r744acdt(184, 8),
        r744acdq(192, 8),
        r744ardt(200, 8),
        r744ardq(208, 8),
        r744aott(216, 8),
        r744aotq(224, 8),
        r744astt(232, 8),
        r744astq(240, 8);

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

