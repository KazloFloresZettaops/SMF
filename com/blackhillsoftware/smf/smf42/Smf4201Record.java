/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42;

import com.blackhillsoftware.smf.SmfRecord;
import com.blackhillsoftware.smf.internal.Util;
import com.blackhillsoftware.smf.smf42.Smf42Record;
import com.blackhillsoftware.smf.smf42.subtype1.BmfTotals;
import com.blackhillsoftware.smf.smf42.subtype1.StorageClassSummary;
import java.util.List;

public final class Smf4201Record
extends Smf42Record {
    private List<BmfTotals> m_bmfTotals = null;
    private List<StorageClassSummary> m_storageClassSummary = null;

    public Smf4201Record(byte[] data) {
        super(data);
    }

    public Smf4201Record(SmfRecord record) {
        super(record);
    }

    public static Smf4201Record from(SmfRecord record) {
        return new Smf4201Record(record);
    }

    public static Smf4201Record from(byte[] data) {
        return new Smf4201Record(data);
    }

    public List<BmfTotals> bmfTotals() {
        this.m_bmfTotals = Util.sectionsFromTriplet(this.m_bmfTotals, this.data, () -> this.subtype1Header().smf42bmo(), () -> this.subtype1Header().smf42bml(), () -> this.subtype1Header().smf42bmn(), BmfTotals::create);
        return this.m_bmfTotals;
    }

    public List<StorageClassSummary> storageClassSummarys() {
        this.m_storageClassSummary = Util.sectionsFromTriplet(this.m_storageClassSummary, this.data, () -> this.subtype1Header().smf42sco(), () -> this.subtype1Header().smf42scl(), () -> this.subtype1Header().smf42scn(), StorageClassSummary::create);
        return this.m_storageClassSummary;
    }
}

