/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf98;

import com.blackhillsoftware.smf.SmfRecord;
import com.blackhillsoftware.smf.internal.Util;
import com.blackhillsoftware.smf.smf98.Smf98Record;
import com.blackhillsoftware.smf.smf98.WicData;
import com.blackhillsoftware.smf.smf98.zos.AddressSpaceConsumption;
import com.blackhillsoftware.smf.smf98.zos.EcccSection;
import com.blackhillsoftware.smf.smf98.zos.EnvironmentalSection;
import com.blackhillsoftware.smf.smf98.zos.LockLocalCmlDetail;
import com.blackhillsoftware.smf.smf98.zos.SpinLockDetail;
import com.blackhillsoftware.smf.smf98.zos.SpinLockSummary;
import com.blackhillsoftware.smf.smf98.zos.Subtype1Header;
import com.blackhillsoftware.smf.smf98.zos.SuspendLockDetail;
import com.blackhillsoftware.smf.smf98.zos.SuspendLockSummary;
import com.blackhillsoftware.smf.smf98.zos.UtilizationSection;
import com.blackhillsoftware.smf.smf98.zos.WorkUnitPriorityBucket;
import java.util.List;

public final class Smf98s1Record
extends Smf98Record {
    private Subtype1Header m_Subtype1Header = null;
    private EnvironmentalSection m_EnvironmentalSection = null;
    EcccSection m_EcccSection = null;
    UtilizationSection m_UtilizationSection = null;
    SpinLockSummary m_SpinLockSummary = null;
    private List<SpinLockDetail> m_SpinLockDetail = null;
    private List<SuspendLockSummary> m_SuspendLockSummary = null;
    private SuspendLockSummary m_SuspendLockSummaryMax = null;
    private List<SuspendLockDetail> m_SuspendLockDetail = null;
    private SuspendLockDetail m_SuspendLockDetailMax = null;
    private List<LockLocalCmlDetail> m_LockLocalCmlDetail = null;
    private List<WorkUnitPriorityBucket> m_WorkUnitPriorityBucket = null;
    private List<AddressSpaceConsumption> m_AddressSpaceConsumption = null;

    Smf98s1Record(byte[] data) {
        super(data);
        if (this.subType() != 1) {
            throw new IllegalArgumentException("Incorrect subtype - subtype is " + Integer.toString(this.subType()));
        }
    }

    Smf98s1Record(SmfRecord record) {
        super(record);
        if (this.subType() != 1) {
            throw new IllegalArgumentException("Incorrect subtype - subtype is " + Integer.toString(this.subType()));
        }
    }

    public static Smf98s1Record from(SmfRecord record) {
        return new Smf98s1Record(record);
    }

    public static Smf98s1Record from(byte[] data) {
        return new Smf98s1Record(data);
    }

    public Subtype1Header subtype1Header() {
        if (this.m_Subtype1Header != null) {
            return this.m_Subtype1Header;
        }
        this.m_Subtype1Header = Subtype1Header.create(this.data, this.selfDefiningSection().smf98dof(), WicData.smf98wicdataTripletsLen(this.data, this.selfDefiningSection().smf98dof()) + WicData.Field.tripletsLen.offset() + WicData.Field.tripletsLen.length());
        return this.m_Subtype1Header;
    }

    public EnvironmentalSection environmentalSection() {
        if (this.m_EnvironmentalSection != null) {
            return this.m_EnvironmentalSection;
        }
        if (this.subtype1Header().envOn() == 0) {
            return null;
        }
        this.m_EnvironmentalSection = EnvironmentalSection.create(this.data, this.subtype1Header().envOf(), this.subtype1Header().envLn());
        return this.m_EnvironmentalSection;
    }

    public EcccSection ecccSection() {
        if (this.m_EcccSection != null) {
            return this.m_EcccSection;
        }
        if (this.subtype1Header().ecccOn() == 0) {
            return null;
        }
        this.m_EcccSection = EcccSection.create(this.data, this.subtype1Header().ecccOf(), this.subtype1Header().ecccLn());
        return this.m_EcccSection;
    }

    public UtilizationSection utilizationSection() {
        if (this.m_UtilizationSection != null) {
            return this.m_UtilizationSection;
        }
        if (this.subtype1Header().utOn() == 0) {
            return null;
        }
        this.m_UtilizationSection = UtilizationSection.create(this.data, this.subtype1Header().utOf(), this.subtype1Header().utLn());
        return this.m_UtilizationSection;
    }

    public SpinLockSummary spinLockSummary() {
        if (this.m_SpinLockSummary != null) {
            return this.m_SpinLockSummary;
        }
        if (this.subtype1Header().lockSpinSumOn() == 0) {
            return null;
        }
        this.m_SpinLockSummary = SpinLockSummary.create(this.data, this.subtype1Header().lockSpinSumOf(), this.subtype1Header().lockSpinSumLn());
        return this.m_SpinLockSummary;
    }

    public List<SpinLockDetail> spinLockDetails() {
        this.m_SpinLockDetail = Util.sectionsFromTriplet(this.m_SpinLockDetail, this.data, () -> this.subtype1Header().lockSpinDetOf(), () -> this.subtype1Header().lockSpinDetLn(), () -> this.subtype1Header().lockSpinDetOn(), SpinLockDetail::create);
        return this.m_SpinLockDetail;
    }

    public List<SuspendLockSummary> suspendLockSummary() {
        this.m_SuspendLockSummary = Util.sectionsFromTriplet(this.m_SuspendLockSummary, this.data, () -> this.subtype1Header().lockSuspendSumOf(), () -> this.subtype1Header().lockSuspendSumLn(), () -> this.subtype1Header().lockSuspendSumOn(), SuspendLockSummary::create);
        return this.m_SuspendLockSummary;
    }

    public SuspendLockSummary suspendLockSummaryMax() {
        if (this.m_SuspendLockSummaryMax != null || this.subtype1Header().lockSuspendSumOn() == 0) {
            return this.m_SuspendLockSummaryMax;
        }
        this.m_SuspendLockSummaryMax = SuspendLockSummary.create(this.data, this.subtype1Header().lockSuspendMaxSumOf(), this.subtype1Header().lockSuspendSumLn());
        return this.m_SuspendLockSummaryMax;
    }

    public List<SuspendLockDetail> suspendLockDetail() {
        this.m_SuspendLockDetail = Util.sectionsFromTriplet(this.m_SuspendLockDetail, this.data, () -> this.subtype1Header().lockSuspendDetOf(), () -> this.subtype1Header().lockSuspendDetLn(), () -> this.subtype1Header().lockSuspendDetOn(), SuspendLockDetail::create);
        return this.m_SuspendLockDetail;
    }

    public SuspendLockDetail suspendLockDetailMax() {
        if (this.m_SuspendLockDetailMax != null || this.subtype1Header().lockSuspendSumOn() == 0) {
            return this.m_SuspendLockDetailMax;
        }
        this.m_SuspendLockDetailMax = SuspendLockDetail.create(this.data, this.subtype1Header().lockSuspendMaxDetOf(), this.subtype1Header().lockSuspendDetLn());
        return this.m_SuspendLockDetailMax;
    }

    public List<LockLocalCmlDetail> lockLocalCmlDetail() {
        this.m_LockLocalCmlDetail = Util.sectionsFromTriplet(this.m_LockLocalCmlDetail, this.data, () -> this.subtype1Header().lockLocalCMLDetOf(), () -> this.subtype1Header().lockLocalCMLDetLn(), () -> this.subtype1Header().lockLocalCMLDetOn(), LockLocalCmlDetail::create);
        return this.m_LockLocalCmlDetail;
    }

    public List<WorkUnitPriorityBucket> workUnitPriorityBuckets() {
        this.m_WorkUnitPriorityBucket = Util.sectionsFromTriplet(this.m_WorkUnitPriorityBucket, this.data, () -> this.subtype1Header().priorityBucketOf(), () -> this.subtype1Header().priorityBucketLn(), () -> this.subtype1Header().priorityBucketOn(), WorkUnitPriorityBucket::create);
        return this.m_WorkUnitPriorityBucket;
    }

    public List<AddressSpaceConsumption> addressSpaceConsumption() {
        this.m_AddressSpaceConsumption = Util.sectionsFromTriplet(this.m_AddressSpaceConsumption, this.data, () -> this.subtype1Header().consumeOf(), () -> this.subtype1Header().consumeLn(), () -> this.subtype1Header().consumeOn(), AddressSpaceConsumption::create);
        return this.m_AddressSpaceConsumption;
    }
}

