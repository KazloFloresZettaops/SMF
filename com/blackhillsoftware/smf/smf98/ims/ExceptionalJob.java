/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf98.ims;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;
import java.time.Duration;

public final class ExceptionalJob
extends SmfData {
    private ExceptionalJob(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int exAsid() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public String exJobNm() {
        return Util.ConvertEbcdic(this.data, 2, 8);
    }

    public long exTranCt() {
        return Util.ConvertUnsignedBinary8(this.data, 10);
    }

    public BigInteger exTranCtAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 10);
    }

    public Duration exAvgPrc() {
        return Util.Binary8StckInterval(this.data, 18);
    }

    public double exAvgPrcSeconds() {
        return Util.ToSeconds(this.exAvgPrc());
    }

    public long exAvgPrcRawValue() {
        return Util.ConvertSignedBinary8(this.data, 18);
    }

    public Duration exAvgEla() {
        return Util.Binary8StckInterval(this.data, 26);
    }

    public double exAvgElaSeconds() {
        return Util.ToSeconds(this.exAvgEla());
    }

    public long exAvgElaRawValue() {
        return Util.ConvertSignedBinary8(this.data, 26);
    }

    public Duration exTotCP() {
        return Util.Binary8StckInterval(this.data, 34);
    }

    public double exTotCPSeconds() {
        return Util.ToSeconds(this.exTotCP());
    }

    public long exTotCPRawValue() {
        return Util.ConvertSignedBinary8(this.data, 34);
    }

    public Duration exTotZP() {
        return Util.Binary8StckInterval(this.data, 42);
    }

    public double exTotZPSeconds() {
        return Util.ToSeconds(this.exTotZP());
    }

    public long exTotZPRawValue() {
        return Util.ConvertSignedBinary8(this.data, 42);
    }

    public static ExceptionalJob create(byte[] Data2, int offset, int length) {
        return new ExceptionalJob(Data2, offset, length);
    }

    static enum Field {
        exAsid(0, 2),
        exJobNm(2, 8),
        exTranCt(10, 8),
        exAvgPrc(18, 8),
        exAvgEla(26, 8),
        exTotCP(34, 8),
        exTotZP(42, 8);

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

