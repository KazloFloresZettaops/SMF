/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42;

import com.blackhillsoftware.smf.SmfRecord;
import com.blackhillsoftware.smf.internal.Util;
import com.blackhillsoftware.smf.smf42.Smf42Record;
import com.blackhillsoftware.smf.smf42.subtype17.CfLockStructureTotals;
import com.blackhillsoftware.smf.smf42.subtype17.LockStructureSummary;
import java.util.List;

public final class Smf4217Record
extends Smf42Record {
    private List<CfLockStructureTotals> m_CfLockStructureTotals = null;
    private List<LockStructureSummary> m_LockStructureSummary = null;

    public Smf4217Record(byte[] data) {
        super(data);
    }

    public Smf4217Record(SmfRecord record) {
        super(record);
    }

    public static Smf4217Record from(SmfRecord record) {
        return new Smf4217Record(record);
    }

    public static Smf4217Record from(byte[] data) {
        return new Smf4217Record(data);
    }

    public List<CfLockStructureTotals> cfLockStructureTotals() {
        this.m_CfLockStructureTotals = Util.sectionsFromTriplet(this.m_CfLockStructureTotals, this.data, () -> this.subtype17Header().smf42hl1(), () -> this.subtype17Header().smf42hl2(), () -> this.subtype17Header().smf42hl3(), CfLockStructureTotals::create);
        return this.m_CfLockStructureTotals;
    }

    public List<LockStructureSummary> lockStructureSummarys() {
        this.m_LockStructureSummary = Util.sectionsFromTriplet(this.m_LockStructureSummary, this.data, () -> this.subtype17Header().smf42hl4(), () -> this.subtype17Header().smf42hl5(), () -> this.subtype17Header().smf42hl6(), LockStructureSummary::create);
        return this.m_LockStructureSummary;
    }
}

