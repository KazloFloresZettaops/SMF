/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf98.zos;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import com.blackhillsoftware.smf.smf98.zos.AsidInfo;
import com.blackhillsoftware.smf.smf98.zos.ExecutionEfficiencyDetail;

public final class ExecutionEfficiency
extends SmfData {
    public static final int SMF98_1_ExEff_Top_As_SigWorse = 128;
    public static final int SMF98_1_ExEff_Top_As_SigCpuHighCpi = 64;
    private ExecutionEfficiencyDetail m_smf981ExEffTotalExEffInfo = null;
    private AsidInfo m_smf981ExEffTopAsidInfo = null;
    private ExecutionEfficiencyDetail m_smf981ExEffTopExEffInfo = null;

    private ExecutionEfficiency(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int threadDensity() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public int numAsContribute() {
        return Util.ConvertUnsignedBinary2(this.data, 2);
    }

    public int numAsBrokenUp() {
        return Util.ConvertUnsignedBinary2(this.data, 4);
    }

    public int flags() {
        return Util.ConvertUnsignedBinary1(this.data, 6);
    }

    public ExecutionEfficiencyDetail totalExEffInfo() {
        if (this.m_smf981ExEffTotalExEffInfo != null) {
            return this.m_smf981ExEffTotalExEffInfo;
        }
        this.m_smf981ExEffTotalExEffInfo = ExecutionEfficiencyDetail.create(this.data, 8, 24);
        return this.m_smf981ExEffTotalExEffInfo;
    }

    public AsidInfo topAsidInfo() {
        if (this.m_smf981ExEffTopAsidInfo != null) {
            return this.m_smf981ExEffTopAsidInfo;
        }
        this.m_smf981ExEffTopAsidInfo = AsidInfo.create(this.data, 32, 56);
        return this.m_smf981ExEffTopAsidInfo;
    }

    public ExecutionEfficiencyDetail topExEffInfo() {
        if (this.m_smf981ExEffTopExEffInfo != null) {
            return this.m_smf981ExEffTopExEffInfo;
        }
        this.m_smf981ExEffTopExEffInfo = ExecutionEfficiencyDetail.create(this.data, 88, 24);
        return this.m_smf981ExEffTopExEffInfo;
    }

    public static ExecutionEfficiency create(byte[] Data2, int offset, int length) {
        return new ExecutionEfficiency(Data2, offset, length);
    }

    static enum Field {
        threadDensity(0, 2),
        numAsContribute(2, 2),
        numAsBrokenUp(4, 2),
        flags(6, 1),
        smf981ExEffTotalExEffInfo(8, 24),
        smf981ExEffTopAsidInfo(32, 56),
        smf981ExEffTopExEffInfo(88, 24);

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

