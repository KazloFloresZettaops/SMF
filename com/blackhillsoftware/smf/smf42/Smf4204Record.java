/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42;

import com.blackhillsoftware.smf.SmfRecord;
import com.blackhillsoftware.smf.internal.Util;
import com.blackhillsoftware.smf.smf42.Smf42Record;
import com.blackhillsoftware.smf.smf42.subtype4.ConcurrentCopySessionStatistics;
import com.blackhillsoftware.smf.smf42.subtype4.EavConcurrentCopySessionStatistics;
import com.blackhillsoftware.smf.smf42.subtype4.ExtendedSequentialDatasetStatistics;
import java.util.List;

public final class Smf4204Record
extends Smf42Record {
    private List<ConcurrentCopySessionStatistics> m_concurrentCopySessionStatistics = null;
    private List<ExtendedSequentialDatasetStatistics> m_extendedSequentialDatasetStatistics = null;
    private List<EavConcurrentCopySessionStatistics> m_eavConcurrentCopySessionStatistics = null;

    public Smf4204Record(byte[] data) {
        super(data);
    }

    public Smf4204Record(SmfRecord record) {
        super(record);
    }

    public static Smf4204Record from(SmfRecord record) {
        return new Smf4204Record(record);
    }

    public static Smf4204Record from(byte[] data) {
        return new Smf4204Record(data);
    }

    public List<ConcurrentCopySessionStatistics> concurrentCopySessionStatistics() {
        this.m_concurrentCopySessionStatistics = Util.sectionsFromTriplet(this.m_concurrentCopySessionStatistics, this.data, () -> this.subtype4Header().smf42cco(), () -> this.subtype4Header().smf42ccl(), () -> this.subtype4Header().smf42ccn(), ConcurrentCopySessionStatistics::create);
        return this.m_concurrentCopySessionStatistics;
    }

    public List<ExtendedSequentialDatasetStatistics> ExtendedSequentialDatasetStatistics() {
        this.m_extendedSequentialDatasetStatistics = Util.sectionsFromTriplet(this.m_extendedSequentialDatasetStatistics, this.data, () -> this.subtype4Header().smf42exo(), () -> this.subtype4Header().smf42exl(), () -> this.subtype4Header().smf42exn(), ExtendedSequentialDatasetStatistics::create);
        return this.m_extendedSequentialDatasetStatistics;
    }

    public List<EavConcurrentCopySessionStatistics> EavConcurrentCopySessionStatistics() {
        this.m_eavConcurrentCopySessionStatistics = Util.sectionsFromTriplet(this.m_eavConcurrentCopySessionStatistics, this.data, () -> this.subtype4Header().smf42vco(), () -> this.subtype4Header().smf42vcl(), () -> this.subtype4Header().smf42vcn(), EavConcurrentCopySessionStatistics::create);
        return this.m_eavConcurrentCopySessionStatistics;
    }
}

