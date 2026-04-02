/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf98.cics;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;
import java.time.Duration;

public final class ExceptionalJob
extends SmfData {
    private ExceptionalJob(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int jobId() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public String jobName() {
        return Util.ConvertEbcdic(this.data, 2, 8);
    }

    public long uniqueTranNames() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public long trans() {
        return Util.ConvertUnsignedBinary8(this.data, 16);
    }

    public BigInteger transAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 16);
    }

    public Duration avgRespTimeTod() {
        return Util.Binary8StckInterval(this.data, 24);
    }

    public double avgRespTimeTodSeconds() {
        return Util.ToSeconds(this.avgRespTimeTod());
    }

    public long avgRespTimeTodRawValue() {
        return Util.ConvertSignedBinary8(this.data, 24);
    }

    public Duration avgTimeTod() {
        return Util.Binary8StckInterval(this.data, 32);
    }

    public double avgTimeTodSeconds() {
        return Util.ToSeconds(this.avgTimeTod());
    }

    public long avgTimeTodRawValue() {
        return Util.ConvertSignedBinary8(this.data, 32);
    }

    public Duration totCpTimeTod() {
        return Util.Binary8StckInterval(this.data, 40);
    }

    public double totCpTimeTodSeconds() {
        return Util.ToSeconds(this.totCpTimeTod());
    }

    public long totCpTimeTodRawValue() {
        return Util.ConvertSignedBinary8(this.data, 40);
    }

    public Duration totZiipTimeTod() {
        return Util.Binary8StckInterval(this.data, 48);
    }

    public double totZiipTimeTodSeconds() {
        return Util.ToSeconds(this.totZiipTimeTod());
    }

    public long totZiipTimeTodRawValue() {
        return Util.ConvertSignedBinary8(this.data, 48);
    }

    public String topTransTranName() {
        return Util.ConvertEbcdic(this.data, 56, 4);
    }

    public long topTransTrans() {
        return Util.ConvertUnsignedBinary4(this.data, 60);
    }

    public String topAvgRespTranName() {
        return Util.ConvertEbcdic(this.data, 64, 4);
    }

    public long topAvgRespTrans() {
        return Util.ConvertUnsignedBinary4(this.data, 68);
    }

    public Duration topAvgRespAvgResptimeTod() {
        return Util.Binary8StckInterval(this.data, 72);
    }

    public double topAvgRespAvgResptimeTodSeconds() {
        return Util.ToSeconds(this.topAvgRespAvgResptimeTod());
    }

    public long topAvgRespAvgResptimeTodRawValue() {
        return Util.ConvertSignedBinary8(this.data, 72);
    }

    public String topAvgCpuTranName() {
        return Util.ConvertEbcdic(this.data, 80, 4);
    }

    public long topAvgCpuTrans() {
        return Util.ConvertUnsignedBinary4(this.data, 84);
    }

    public Duration topAvgCpuAvgTimeTod() {
        return Util.Binary8StckInterval(this.data, 88);
    }

    public double topAvgCpuAvgTimeTodSeconds() {
        return Util.ToSeconds(this.topAvgCpuAvgTimeTod());
    }

    public long topAvgCpuAvgTimeTodRawValue() {
        return Util.ConvertSignedBinary8(this.data, 88);
    }

    public String topTotCpTranName() {
        return Util.ConvertEbcdic(this.data, 96, 4);
    }

    public long topTotCpTrans() {
        return Util.ConvertUnsignedBinary4(this.data, 100);
    }

    public Duration topTotCpTotCpTimeTod() {
        return Util.Binary8StckInterval(this.data, 104);
    }

    public double topTotCpTotCpTimeTodSeconds() {
        return Util.ToSeconds(this.topTotCpTotCpTimeTod());
    }

    public long topTotCpTotCpTimeTodRawValue() {
        return Util.ConvertSignedBinary8(this.data, 104);
    }

    public String topTotZiipTranName() {
        return Util.ConvertEbcdic(this.data, 112, 4);
    }

    public long topTotZiipTrans() {
        return Util.ConvertUnsignedBinary4(this.data, 116);
    }

    public Duration topTotZiipTotZiipTimeTod() {
        return Util.Binary8StckInterval(this.data, 120);
    }

    public double topTotZiipTotZiipTimeTodSeconds() {
        return Util.ToSeconds(this.topTotZiipTotZiipTimeTod());
    }

    public long topTotZiipTotZiipTimeTodRawValue() {
        return Util.ConvertSignedBinary8(this.data, 120);
    }

    public static ExceptionalJob create(byte[] Data2, int offset, int length) {
        return new ExceptionalJob(Data2, offset, length);
    }

    static enum Field {
        jobId(0, 2),
        jobName(2, 8),
        uniqueTranNames(12, 4),
        trans(16, 8),
        avgRespTimeTod(24, 8),
        avgTimeTod(32, 8),
        totCpTimeTod(40, 8),
        totZiipTimeTod(48, 8),
        topTransTranName(56, 4),
        topTransTrans(60, 4),
        topAvgRespTranName(64, 4),
        topAvgRespTrans(68, 4),
        topAvgRespAvgResptimeTod(72, 8),
        topAvgCpuTranName(80, 4),
        topAvgCpuTrans(84, 4),
        topAvgCpuAvgTimeTod(88, 8),
        topTotCpTranName(96, 4),
        topTotCpTrans(100, 4),
        topTotCpTotCpTimeTod(104, 8),
        topTotZiipTranName(112, 4),
        topTotZiipTrans(116, 4),
        topTotZiipTotZiipTimeTod(120, 8);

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

