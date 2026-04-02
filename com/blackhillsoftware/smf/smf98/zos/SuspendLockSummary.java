/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf98.zos;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import com.blackhillsoftware.smf.smf98.zos.SuspendLockInfo;
import com.blackhillsoftware.smf.smf98.zos.SuspendLockType;

public final class SuspendLockSummary
extends SmfData {
    private SuspendLockInfo m_SuspendLockInfo = null;

    private SuspendLockSummary(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public SuspendLockType suspLockType() {
        return SuspendLockType.forLockId(this.suspLockTypeRawValue());
    }

    public int suspLockTypeRawValue() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public SuspendLockInfo suspendLockInfo() {
        if (this.m_SuspendLockInfo != null) {
            return this.m_SuspendLockInfo;
        }
        this.m_SuspendLockInfo = SuspendLockInfo.create(this.data, 8, 32);
        return this.m_SuspendLockInfo;
    }

    public static SuspendLockSummary create(byte[] Data2, int offset, int length) {
        return new SuspendLockSummary(Data2, offset, length);
    }

    static enum Field {
        suspLockType(0, 2),
        smf981SuspLockSumStats(8, 32);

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

