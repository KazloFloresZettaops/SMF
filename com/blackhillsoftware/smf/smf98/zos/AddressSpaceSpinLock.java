/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf98.zos;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import com.blackhillsoftware.smf.smf98.zos.AsidInfo;
import com.blackhillsoftware.smf.smf98.zos.SpinLockSummary;

public final class AddressSpaceSpinLock
extends SmfData {
    private SpinLockSummary m_smf981AsSpinLockTotalSpinInfo = null;
    private AsidInfo m_smf981AsSpinLockTopAsidInfo = null;
    private SpinLockSummary m_smf981AsSpinLockTopSpinInfo = null;

    private AddressSpaceSpinLock(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int numASContribute() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public int numASBrokenUp() {
        return Util.ConvertUnsignedBinary2(this.data, 2);
    }

    public SpinLockSummary totalSpinInfo() {
        if (this.m_smf981AsSpinLockTotalSpinInfo != null) {
            return this.m_smf981AsSpinLockTotalSpinInfo;
        }
        this.m_smf981AsSpinLockTotalSpinInfo = SpinLockSummary.create(this.data, 8, 24);
        return this.m_smf981AsSpinLockTotalSpinInfo;
    }

    public AsidInfo topAsidInfo() {
        if (this.m_smf981AsSpinLockTopAsidInfo != null) {
            return this.m_smf981AsSpinLockTopAsidInfo;
        }
        this.m_smf981AsSpinLockTopAsidInfo = AsidInfo.create(this.data, 56, 56);
        return this.m_smf981AsSpinLockTopAsidInfo;
    }

    public SpinLockSummary topSpinInfo() {
        if (this.m_smf981AsSpinLockTopSpinInfo != null) {
            return this.m_smf981AsSpinLockTopSpinInfo;
        }
        this.m_smf981AsSpinLockTopSpinInfo = SpinLockSummary.create(this.data, 112, 24);
        return this.m_smf981AsSpinLockTopSpinInfo;
    }

    public static AddressSpaceSpinLock create(byte[] Data2, int offset, int length) {
        return new AddressSpaceSpinLock(Data2, offset, length);
    }

    static enum Field {
        numASContribute(0, 2),
        numASBrokenUp(2, 2),
        totalSpinInfo(8, 24),
        topAsidInfo(56, 56),
        topSpinInfo(112, 24);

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

