/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42;

import com.blackhillsoftware.smf.SmfRecord;
import com.blackhillsoftware.smf.internal.Util;
import com.blackhillsoftware.smf.smf42.Smf42Record;
import com.blackhillsoftware.smf.smf42.subtype16.DatasetCfSysSummaryAboveBar;
import com.blackhillsoftware.smf.smf42.subtype16.DatasetCfSysSummaryBelowBar;
import com.blackhillsoftware.smf.smf42.subtype16.DatasetSummaryAboveBar;
import com.blackhillsoftware.smf.smf42.subtype16.DatasetSummaryBelowBar;
import java.util.List;

public final class Smf4216Record
extends Smf42Record {
    private List<DatasetSummaryBelowBar> m_DatasetSummaryBelowBar = null;
    private List<DatasetCfSysSummaryBelowBar> m_DatasetCfSysSummaryBelowBar = null;
    private List<DatasetSummaryAboveBar> m_DatasetSummaryAboveBar = null;
    private List<DatasetCfSysSummaryAboveBar> m_DatasetCfSysSummaryAboveBar = null;

    public Smf4216Record(byte[] data) {
        super(data);
    }

    public Smf4216Record(SmfRecord record) {
        super(record);
    }

    public static Smf4216Record from(SmfRecord record) {
        return new Smf4216Record(record);
    }

    public static Smf4216Record from(byte[] data) {
        return new Smf4216Record(data);
    }

    public List<DatasetSummaryBelowBar> datasetSummaryBelowBar() {
        this.m_DatasetSummaryBelowBar = Util.sectionsFromTriplet(this.m_DatasetSummaryBelowBar, this.data, () -> this.subtype16Header().smf42gd1(), () -> this.subtype16Header().smf42gd2(), () -> this.subtype16Header().smf42gd3(), DatasetSummaryBelowBar::create);
        return this.m_DatasetSummaryBelowBar;
    }

    public List<DatasetCfSysSummaryBelowBar> datasetCfSysSummaryBelowBar() {
        this.m_DatasetCfSysSummaryBelowBar = Util.sectionsFromTriplet(this.m_DatasetCfSysSummaryBelowBar, this.data, () -> this.subtype16Header().smf42gd4(), () -> this.subtype16Header().smf42gd5(), () -> this.subtype16Header().smf42gd6(), DatasetCfSysSummaryBelowBar::create);
        return this.m_DatasetCfSysSummaryBelowBar;
    }

    public List<DatasetSummaryAboveBar> datasetSummaryAboveBar() {
        this.m_DatasetSummaryAboveBar = Util.sectionsFromTriplet(this.m_DatasetSummaryAboveBar, this.data, () -> this.subtype16Header().smf2agd1(), () -> this.subtype16Header().smf2agd2(), () -> this.subtype16Header().smf2agd3(), DatasetSummaryAboveBar::create);
        return this.m_DatasetSummaryAboveBar;
    }

    public List<DatasetCfSysSummaryAboveBar> datasetCfSysSummaryAboveBar() {
        this.m_DatasetCfSysSummaryAboveBar = Util.sectionsFromTriplet(this.m_DatasetCfSysSummaryAboveBar, this.data, () -> this.subtype16Header().smf2agd4(), () -> this.subtype16Header().smf2agd5(), () -> this.subtype16Header().smf2agd6(), DatasetCfSysSummaryAboveBar::create);
        return this.m_DatasetCfSysSummaryAboveBar;
    }
}

