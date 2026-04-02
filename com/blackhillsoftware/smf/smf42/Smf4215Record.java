/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42;

import com.blackhillsoftware.smf.SmfRecord;
import com.blackhillsoftware.smf.internal.Util;
import com.blackhillsoftware.smf.smf42.Smf42Record;
import com.blackhillsoftware.smf.smf42.subtype15.StorageClassCfSysSummaryAboveBar;
import com.blackhillsoftware.smf.smf42.subtype15.StorageClassCfSysSummaryBelowBar;
import com.blackhillsoftware.smf.smf42.subtype15.StorageClassSummaryAboveBar;
import com.blackhillsoftware.smf.smf42.subtype15.StorageClassSummaryBelowBar;
import java.util.List;

public final class Smf4215Record
extends Smf42Record {
    private List<StorageClassSummaryBelowBar> m_StorageClassSummaryBelowBar = null;
    private List<StorageClassCfSysSummaryBelowBar> m_StorageClassCfSysSummaryBelowBar = null;
    private List<StorageClassSummaryAboveBar> m_StorageClassSummaryAboveBar = null;
    private List<StorageClassCfSysSummaryAboveBar> m_StorageClassCfSysSummaryAboveBar = null;

    public Smf4215Record(byte[] data) {
        super(data);
    }

    public Smf4215Record(SmfRecord record) {
        super(record);
    }

    public static Smf4215Record from(SmfRecord record) {
        return new Smf4215Record(record);
    }

    public static Smf4215Record from(byte[] data) {
        return new Smf4215Record(data);
    }

    public List<StorageClassSummaryBelowBar> storageClassSummaryBelowBar() {
        this.m_StorageClassSummaryBelowBar = Util.sectionsFromTriplet(this.m_StorageClassSummaryBelowBar, this.data, () -> this.subtype15Header().smf42fc1(), () -> this.subtype15Header().smf42fc2(), () -> this.subtype15Header().smf42fc3(), StorageClassSummaryBelowBar::create);
        return this.m_StorageClassSummaryBelowBar;
    }

    public List<StorageClassCfSysSummaryBelowBar> storageClassCfSysSummaryBelowBar() {
        this.m_StorageClassCfSysSummaryBelowBar = Util.sectionsFromTriplet(this.m_StorageClassCfSysSummaryBelowBar, this.data, () -> this.subtype15Header().smf42fc4(), () -> this.subtype15Header().smf42fc5(), () -> this.subtype15Header().smf42fc6(), StorageClassCfSysSummaryBelowBar::create);
        return this.m_StorageClassCfSysSummaryBelowBar;
    }

    public List<StorageClassSummaryAboveBar> storageClassSummaryAboveBar() {
        this.m_StorageClassSummaryAboveBar = Util.sectionsFromTriplet(this.m_StorageClassSummaryAboveBar, this.data, () -> this.subtype15Header().smf2afc1(), () -> this.subtype15Header().smf2afc2(), () -> this.subtype15Header().smf2afc3(), StorageClassSummaryAboveBar::create);
        return this.m_StorageClassSummaryAboveBar;
    }

    public List<StorageClassCfSysSummaryAboveBar> storageClassCfSysSummaryAboveBar() {
        this.m_StorageClassCfSysSummaryAboveBar = Util.sectionsFromTriplet(this.m_StorageClassCfSysSummaryAboveBar, this.data, () -> this.subtype15Header().smf2afc4(), () -> this.subtype15Header().smf2afc5(), () -> this.subtype15Header().smf2afc6(), StorageClassCfSysSummaryAboveBar::create);
        return this.m_StorageClassCfSysSummaryAboveBar;
    }
}

