/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf74.subtype9;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;
import java.time.Duration;

public final class PcieHardwareAcceleratorDataSection
extends SmfData {
    private PcieHardwareAcceleratorDataSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public long r749ftyp() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public String r749fdsc() {
        return Util.ConvertEbcdic(this.data, 4, 32);
    }

    public long r749frqc() {
        return Util.ConvertUnsignedBinary4(this.data, 36);
    }

    public long r749frqe() {
        return Util.ConvertUnsignedBinary4(this.data, 40);
    }

    public long r749fqfl() {
        return Util.ConvertUnsignedBinary4(this.data, 44);
    }

    public Duration r749ftet() {
        return Util.Binary8USSeconds(this.data, 48);
    }

    public double r749ftetSeconds() {
        return Util.ToSeconds(this.r749ftet());
    }

    public BigInteger r749ftetRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 48);
    }

    public double r749fsqeSecondsSq() {
        return Util.Binary16USSquared(this.data, 56);
    }

    public BigInteger r749fsqeRawValue() {
        return Util.ConvertBigInteger(this.data, 56, 16);
    }

    public Duration r749ftqt() {
        return Util.Binary8USSeconds(this.data, 72);
    }

    public double r749ftqtSeconds() {
        return Util.ToSeconds(this.r749ftqt());
    }

    public BigInteger r749ftqtRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 72);
    }

    public double r749fsqqSecondsSq() {
        return Util.Binary16USSquared(this.data, 80);
    }

    public BigInteger r749fsqqRawValue() {
        return Util.ConvertBigInteger(this.data, 80, 16);
    }

    public long r749fdrd() {
        return Util.ConvertUnsignedBinary8(this.data, 96);
    }

    public BigInteger r749fdrdAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 96);
    }

    public long r749fdwr() {
        return Util.ConvertUnsignedBinary8(this.data, 104);
    }

    public BigInteger r749fdwrAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 104);
    }

    public static PcieHardwareAcceleratorDataSection create(byte[] Data2, int offset, int length) {
        return new PcieHardwareAcceleratorDataSection(Data2, offset, length);
    }

    static enum Field {
        r749ftyp(0, 4),
        r749fdsc(4, 32),
        r749frqc(36, 4),
        r749frqe(40, 4),
        r749fqfl(44, 4),
        r749ftet(48, 8),
        r749fsqe(56, 16),
        r749ftqt(72, 8),
        r749fsqq(80, 16),
        r749fdrd(96, 8),
        r749fdwr(104, 8);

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

