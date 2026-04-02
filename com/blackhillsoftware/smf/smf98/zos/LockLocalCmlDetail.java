/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf98.zos;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.smf98.zos.SuspendLockDetail;
import com.blackhillsoftware.smf.smf98.zos.SuspendLockInfo;

public final class LockLocalCmlDetail
extends SmfData {
    private SuspendLockDetail m_lockLocalCMLDetSuspLockCommon = null;
    private SuspendLockInfo m_lockLocalCmlDetAssocStat = null;
    private SuspendLockInfo m_smf981LockLocalCmlDetAll = null;

    private LockLocalCmlDetail(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public SuspendLockDetail lockLocalCMLDetSuspLockCommon() {
        if (this.m_lockLocalCMLDetSuspLockCommon != null) {
            return this.m_lockLocalCMLDetSuspLockCommon;
        }
        this.m_lockLocalCMLDetSuspLockCommon = SuspendLockDetail.create(this.data, 0, 96);
        return this.m_lockLocalCMLDetSuspLockCommon;
    }

    public SuspendLockInfo lockLocalCmlDetAssocStat() {
        if (this.m_lockLocalCmlDetAssocStat != null) {
            return this.m_lockLocalCmlDetAssocStat;
        }
        this.m_lockLocalCmlDetAssocStat = SuspendLockInfo.create(this.data, 120, 32);
        return this.m_lockLocalCmlDetAssocStat;
    }

    public SuspendLockInfo smf981LockLocalCmlDetAll() {
        if (this.m_smf981LockLocalCmlDetAll != null) {
            return this.m_smf981LockLocalCmlDetAll;
        }
        this.m_smf981LockLocalCmlDetAll = SuspendLockInfo.create(this.data, 176, 32);
        return this.m_smf981LockLocalCmlDetAll;
    }

    public static LockLocalCmlDetail create(byte[] Data2, int offset, int length) {
        return new LockLocalCmlDetail(Data2, offset, length);
    }

    static enum Field {
        smf981LockLocalCMLDetSuspLockCommon(0, 96),
        smf981LockLocalCmlDetAssocStat(120, 32),
        smf981LockLocalCmlDetAll(176, 32);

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

