/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf98.zos;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import com.blackhillsoftware.smf.smf98.zos.AsidInfo;
import com.blackhillsoftware.smf.smf98.zos.WorkUnitDispatch;
import com.blackhillsoftware.smf.smf98.zos.WorkUnitType;

public final class WorkUnit
extends SmfData {
    private WorkUnitDispatch m_smf981WorkUnitTotalDispInfo = null;
    private AsidInfo m_smf981WorkUnitTopAsidInfo = null;
    private WorkUnitDispatch m_smf981WorkUnitTopDispInfo = null;

    private WorkUnit(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public WorkUnitType workUnitType() {
        return WorkUnitType.forWorkUnitId(this.workUnitTypeRawValue());
    }

    public int workUnitTypeRawValue() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public int numAsContribute() {
        return Util.ConvertUnsignedBinary2(this.data, 2);
    }

    public int numAsBrokenUp() {
        return Util.ConvertUnsignedBinary2(this.data, 4);
    }

    public WorkUnitDispatch totalDispInfo() {
        if (this.m_smf981WorkUnitTotalDispInfo != null) {
            return this.m_smf981WorkUnitTotalDispInfo;
        }
        this.m_smf981WorkUnitTotalDispInfo = WorkUnitDispatch.create(this.data, 8, 24);
        return this.m_smf981WorkUnitTotalDispInfo;
    }

    public AsidInfo topAsidInfo() {
        if (this.m_smf981WorkUnitTopAsidInfo != null) {
            return this.m_smf981WorkUnitTopAsidInfo;
        }
        this.m_smf981WorkUnitTopAsidInfo = AsidInfo.create(this.data, 32, 56);
        return this.m_smf981WorkUnitTopAsidInfo;
    }

    public WorkUnitDispatch topDispInfo() {
        if (this.m_smf981WorkUnitTopDispInfo != null) {
            return this.m_smf981WorkUnitTopDispInfo;
        }
        this.m_smf981WorkUnitTopDispInfo = WorkUnitDispatch.create(this.data, 88, 24);
        return this.m_smf981WorkUnitTopDispInfo;
    }

    public static WorkUnit create(byte[] Data2, int offset, int length) {
        return new WorkUnit(Data2, offset, length);
    }

    static enum Field {
        workUnitType(0, 2),
        numAsContribute(2, 2),
        numAsBrokenUp(4, 2),
        totalDispInfo(8, 24),
        topAsidInfo(32, 56),
        topDispInfo(88, 24);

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

