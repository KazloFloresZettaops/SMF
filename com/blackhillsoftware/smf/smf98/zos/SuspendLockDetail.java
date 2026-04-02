/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf98.zos;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import com.blackhillsoftware.smf.smf98.zos.AsidInfo;
import com.blackhillsoftware.smf.smf98.zos.SuspendLockInfo;
import com.blackhillsoftware.smf.smf98.zos.SuspendLockType;

public final class SuspendLockDetail
extends SmfData {
    private AsidInfo m_AsidInfo = null;
    private SuspendLockInfo m_SuspendLockInfo = null;

    private SuspendLockDetail(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public SuspendLockType suspLockType() {
        return SuspendLockType.forLockId(this.suspLockTypeRawValue());
    }

    public int suspLockTypeRawValue() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public int pos() {
        return Util.ConvertUnsignedBinary2(this.data, 2);
    }

    public AsidInfo asidInfo() {
        if (this.m_AsidInfo != null) {
            return this.m_AsidInfo;
        }
        this.m_AsidInfo = AsidInfo.create(this.data, 8, 56);
        return this.m_AsidInfo;
    }

    public SuspendLockInfo suspendLockInfo() {
        if (this.m_SuspendLockInfo != null) {
            return this.m_SuspendLockInfo;
        }
        this.m_SuspendLockInfo = SuspendLockInfo.create(this.data, 64, 32);
        return this.m_SuspendLockInfo;
    }

    public static SuspendLockDetail create(byte[] Data2, int offset, int length) {
        return new SuspendLockDetail(Data2, offset, length);
    }

    static enum Field {
        suspLockType(0, 2),
        pos(2, 2),
        asidInfo(8, 56),
        asidSum(64, 32);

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

