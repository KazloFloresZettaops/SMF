/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf98;

import com.blackhillsoftware.smf.SmfRecord;
import com.blackhillsoftware.smf.internal.Util;
import com.blackhillsoftware.smf.smf98.Smf98Record;
import com.blackhillsoftware.smf.smf98.WicData;
import com.blackhillsoftware.smf.smf98.cics.ExceptionalJob;
import com.blackhillsoftware.smf.smf98.cics.ExceptionalJobIndex;
import com.blackhillsoftware.smf.smf98.cics.WicBucket1;
import com.blackhillsoftware.smf.smf98.cics.WicBucket2;
import java.util.List;

public final class Smf98s1024Record
extends Smf98Record {
    private com.blackhillsoftware.smf.smf98.cics.WicData m_subtype1024WicData = null;
    private List<WicBucket1> m_WicBucket1 = null;
    private List<WicBucket2> m_WicBucket2 = null;
    private List<ExceptionalJobIndex> m_ExceptionalJobIndex = null;
    private List<ExceptionalJob> m_ExceptionalJob = null;

    Smf98s1024Record(byte[] data) {
        super(data);
        if (this.subType() != 1024) {
            throw new IllegalArgumentException("Incorrect subtype - subtype is " + Integer.toString(this.subType()));
        }
    }

    Smf98s1024Record(SmfRecord record) {
        super(record);
        if (this.subType() != 1024) {
            throw new IllegalArgumentException("Incorrect subtype - subtype is " + Integer.toString(this.subType()));
        }
    }

    public static Smf98s1024Record from(SmfRecord record) {
        return new Smf98s1024Record(record);
    }

    public static Smf98s1024Record from(byte[] data) {
        return new Smf98s1024Record(data);
    }

    public com.blackhillsoftware.smf.smf98.cics.WicData subtype1024WicData() {
        if (this.m_subtype1024WicData != null) {
            return this.m_subtype1024WicData;
        }
        this.m_subtype1024WicData = com.blackhillsoftware.smf.smf98.cics.WicData.create(this.data, this.selfDefiningSection().smf98dof(), WicData.smf98wicdataTripletsLen(this.data, this.selfDefiningSection().smf98dof()) + WicData.Field.tripletsLen.offset() + WicData.Field.tripletsLen.length());
        return this.m_subtype1024WicData;
    }

    public List<WicBucket1> wicBucket1() {
        this.m_WicBucket1 = Util.sectionsFromTriplet(this.m_WicBucket1, this.data, () -> this.subtype1024WicData().bucket1Of(), () -> this.subtype1024WicData().bucket1Ln(), () -> this.subtype1024WicData().bucket1On(), WicBucket1::create);
        return this.m_WicBucket1;
    }

    public List<WicBucket2> wicBucket2() {
        this.m_WicBucket2 = Util.sectionsFromTriplet(this.m_WicBucket2, this.data, () -> this.subtype1024WicData().bucket2Of(), () -> this.subtype1024WicData().bucket2Ln(), () -> this.subtype1024WicData().bucket2On(), WicBucket2::create);
        return this.m_WicBucket2;
    }

    public List<ExceptionalJobIndex> exceptionalJobIndex() {
        this.m_ExceptionalJobIndex = Util.sectionsFromTriplet(this.m_ExceptionalJobIndex, this.data, () -> this.subtype1024WicData().jobIndexOf(), () -> this.subtype1024WicData().jobIndexLn(), () -> this.subtype1024WicData().jobIndexOn(), ExceptionalJobIndex::create, this.exceptionalJobs());
        return this.m_ExceptionalJobIndex;
    }

    public List<ExceptionalJob> exceptionalJobs() {
        this.m_ExceptionalJob = Util.sectionsFromTriplet(this.m_ExceptionalJob, this.data, () -> this.subtype1024WicData().jobOf(), () -> this.subtype1024WicData().jobLn(), () -> this.subtype1024WicData().jobOn(), ExceptionalJob::create);
        return this.m_ExceptionalJob;
    }
}

