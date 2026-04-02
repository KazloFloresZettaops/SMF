/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42;

import com.blackhillsoftware.smf.SmfRecord;
import com.blackhillsoftware.smf.internal.Util;
import com.blackhillsoftware.smf.smf42.Smf42Record;
import com.blackhillsoftware.smf.smf42.subtype6.JobHeader;
import java.util.List;

public final class Smf4206Record
extends Smf42Record {
    private List<JobHeader> m_JobHeader = null;

    public Smf4206Record(byte[] data) {
        super(data);
    }

    public Smf4206Record(SmfRecord record) {
        super(record);
    }

    public static Smf4206Record from(SmfRecord record) {
        return new Smf4206Record(record);
    }

    public static Smf4206Record from(byte[] data) {
        return new Smf4206Record(data);
    }

    public List<JobHeader> jobHeaders() {
        this.m_JobHeader = Util.sectionsFromTriplet(this.m_JobHeader, this.data, () -> this.subtype6Header().smf42jho(), () -> this.subtype6Header().smf42jhl(), () -> this.subtype6Header().smf42jhn(), JobHeader::create);
        return this.m_JobHeader;
    }
}

