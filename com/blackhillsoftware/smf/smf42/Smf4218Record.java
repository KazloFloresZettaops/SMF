/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42;

import com.blackhillsoftware.smf.SmfRecord;
import com.blackhillsoftware.smf.internal.Util;
import com.blackhillsoftware.smf.smf42.Smf42Record;
import com.blackhillsoftware.smf.smf42.subtype18.CfCachePartitionActivityTotals;
import com.blackhillsoftware.smf.smf42.subtype18.CfCachePartitionSummary;
import com.blackhillsoftware.smf.smf42.subtype18.DirectoryElementRatioData;
import java.util.List;

public final class Smf4218Record
extends Smf42Record {
    private List<CfCachePartitionActivityTotals> m_CfCachePartitionActivityTotals = null;
    private List<CfCachePartitionSummary> m_CfCachePartitionSummary = null;
    private List<DirectoryElementRatioData> m_DirectoryElementRatioData = null;

    public Smf4218Record(byte[] data) {
        super(data);
    }

    public Smf4218Record(SmfRecord record) {
        super(record);
    }

    public static Smf4218Record from(SmfRecord record) {
        return new Smf4218Record(record);
    }

    public static Smf4218Record from(byte[] data) {
        return new Smf4218Record(data);
    }

    public List<CfCachePartitionActivityTotals> cfCachePartitionActivityTotals() {
        this.m_CfCachePartitionActivityTotals = Util.sectionsFromTriplet(this.m_CfCachePartitionActivityTotals, this.data, () -> this.subtype18Header().smf42im1(), () -> this.subtype18Header().smf42im2(), () -> this.subtype18Header().smf42im3(), CfCachePartitionActivityTotals::create);
        return this.m_CfCachePartitionActivityTotals;
    }

    public List<CfCachePartitionSummary> cfCachePartitionSummarys() {
        this.m_CfCachePartitionSummary = Util.sectionsFromTriplet(this.m_CfCachePartitionSummary, this.data, () -> this.subtype18Header().smf42im4(), () -> this.subtype18Header().smf42im5(), () -> this.subtype18Header().smf42im6(), CfCachePartitionSummary::create);
        return this.m_CfCachePartitionSummary;
    }

    public List<DirectoryElementRatioData> directoryElementRatioData() {
        this.m_DirectoryElementRatioData = Util.sectionsFromTriplet(this.m_DirectoryElementRatioData, this.data, () -> this.subtype18Header().smf42im7(), () -> this.subtype18Header().smf42im8(), () -> this.subtype18Header().smf42im9(), DirectoryElementRatioData::create);
        return this.m_DirectoryElementRatioData;
    }
}

