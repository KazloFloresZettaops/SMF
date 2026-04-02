/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf72.subtype5;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;
import java.time.Duration;

public final class GrsQScanStatisticsDataSection
extends SmfData {
    private GrsQScanStatisticsDataSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public String r725qsjn() {
        return Util.ConvertEbcdic(this.data, 0, 8);
    }

    public int r725qssp() {
        return Util.ConvertUnsignedBinary1(this.data, 11);
    }

    public int r725qsas() {
        return Util.ConvertUnsignedBinary2(this.data, 12);
    }

    public long r725qsst() {
        return Util.ConvertSignedBinary8(this.data, 16);
    }

    public String r725qssn() {
        return Util.ConvertEbcdic(this.data, 24, 8);
    }

    public long r725qsrc() {
        return Util.ConvertUnsignedBinary8(this.data, 40);
    }

    public BigInteger r725qsrcAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 40);
    }

    public long r725qssc() {
        return Util.ConvertUnsignedBinary8(this.data, 48);
    }

    public BigInteger r725qsscAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 48);
    }

    public long r725qsrr() {
        return Util.ConvertUnsignedBinary8(this.data, 56);
    }

    public BigInteger r725qsrrAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 56);
    }

    public BigInteger r725qsrq() {
        return Util.ConvertBigInteger(this.data, 64, 16);
    }

    public Duration r725qsti() {
        return Util.Binary8USSeconds(this.data, 80);
    }

    public double r725qstiSeconds() {
        return Util.ToSeconds(this.r725qsti());
    }

    public BigInteger r725qstiRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 80);
    }

    public double r725qstqSecondsSq() {
        return Util.Binary16USSquared(this.data, 88);
    }

    public BigInteger r725qstqRawValue() {
        return Util.ConvertBigInteger(this.data, 88, 16);
    }

    public static GrsQScanStatisticsDataSection create(byte[] Data2, int offset, int length) {
        return new GrsQScanStatisticsDataSection(Data2, offset, length);
    }

    static enum Field {
        r725qsjn(0, 8),
        r725qssp(11, 1),
        r725qsas(12, 2),
        r725qsst(16, 8),
        r725qssn(24, 8),
        r725qsrc(40, 8),
        r725qssc(48, 8),
        r725qsrr(56, 8),
        r725qsrq(64, 16),
        r725qsti(80, 8),
        r725qstq(88, 16);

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

