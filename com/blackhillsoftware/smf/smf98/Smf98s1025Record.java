/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf98;

import com.blackhillsoftware.smf.SmfRecord;
import com.blackhillsoftware.smf.internal.Util;
import com.blackhillsoftware.smf.smf98.Smf98Record;
import com.blackhillsoftware.smf.smf98.WicData;
import com.blackhillsoftware.smf.smf98.ims.AggregateCpu;
import com.blackhillsoftware.smf.smf98.ims.AggregateStatistics;
import com.blackhillsoftware.smf.smf98.ims.ExceptionalJob;
import com.blackhillsoftware.smf.smf98.ims.ExceptionalJobIndex;
import java.util.List;

public final class Smf98s1025Record
extends Smf98Record {
    private com.blackhillsoftware.smf.smf98.ims.WicData m_subtype1025WicData = null;
    private List<AggregateStatistics> m_AggregateStatistics = null;
    private List<AggregateCpu> m_AggregateCpu = null;
    private List<ExceptionalJobIndex> m_ExceptionalJobIndex = null;
    private List<ExceptionalJob> m_ExceptionalJob = null;

    Smf98s1025Record(byte[] data) {
        super(data);
        if (this.subType() != 1025) {
            throw new IllegalArgumentException("Incorrect subtype - subtype is " + Integer.toString(this.subType()));
        }
    }

    Smf98s1025Record(SmfRecord record) {
        super(record);
        if (this.subType() != 1025) {
            throw new IllegalArgumentException("Incorrect subtype - subtype is " + Integer.toString(this.subType()));
        }
    }

    public static Smf98s1025Record from(SmfRecord record) {
        return new Smf98s1025Record(record);
    }

    public static Smf98s1025Record from(byte[] data) {
        return new Smf98s1025Record(data);
    }

    public com.blackhillsoftware.smf.smf98.ims.WicData subtype1025WicData() {
        if (this.m_subtype1025WicData != null) {
            return this.m_subtype1025WicData;
        }
        this.m_subtype1025WicData = com.blackhillsoftware.smf.smf98.ims.WicData.create(this.data, this.selfDefiningSection().smf98dof(), WicData.smf98wicdataTripletsLen(this.data, this.selfDefiningSection().smf98dof()) + WicData.Field.tripletsLen.offset() + WicData.Field.tripletsLen.length());
        return this.m_subtype1025WicData;
    }

    public List<AggregateStatistics> aggregateStatistics() {
        this.m_AggregateStatistics = Util.sectionsFromTriplet(this.m_AggregateStatistics, this.data, () -> this.subtype1025WicData().bucket1Of(), () -> this.subtype1025WicData().bucket1Ln(), () -> this.subtype1025WicData().bucket1On(), AggregateStatistics::create);
        return this.m_AggregateStatistics;
    }

    public List<AggregateCpu> aggregateCpu() {
        this.m_AggregateCpu = Util.sectionsFromTriplet(this.m_AggregateCpu, this.data, () -> this.subtype1025WicData().bucket2Of(), () -> this.subtype1025WicData().bucket2Ln(), () -> this.subtype1025WicData().bucket2On(), AggregateCpu::create);
        return this.m_AggregateCpu;
    }

    public List<ExceptionalJobIndex> exceptionalJobIndex() {
        this.m_ExceptionalJobIndex = Util.sectionsFromTriplet(this.m_ExceptionalJobIndex, this.data, () -> this.subtype1025WicData().jobIndexOf(), () -> this.subtype1025WicData().jobIndexLn(), () -> this.subtype1025WicData().jobIndexOn(), ExceptionalJobIndex::create, this.exceptionalJobs());
        return this.m_ExceptionalJobIndex;
    }

    public List<ExceptionalJob> exceptionalJobs() {
        this.m_ExceptionalJob = Util.sectionsFromTriplet(this.m_ExceptionalJob, this.data, () -> this.subtype1025WicData().jobOf(), () -> this.subtype1025WicData().jobLn(), () -> this.subtype1025WicData().jobOn(), ExceptionalJob::create);
        return this.m_ExceptionalJob;
    }
}

