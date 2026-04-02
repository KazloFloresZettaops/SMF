/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42;

import com.blackhillsoftware.smf.SmfRecord;
import com.blackhillsoftware.smf.internal.Util;
import com.blackhillsoftware.smf.smf42.Smf42Record;
import com.blackhillsoftware.smf.smf42.subtype2.ControlUnitCacheSummary;
import com.blackhillsoftware.smf.smf42.subtype2.VolumeStatus;
import java.util.List;

public class Smf4202Record
extends Smf42Record {
    private List<ControlUnitCacheSummary> m_controlUnitCacheSummary = null;
    private List<VolumeStatus> m_volumeStatus = null;

    public Smf4202Record(byte[] data) {
        super(data);
    }

    public Smf4202Record(SmfRecord record) {
        super(record);
    }

    public static Smf4202Record from(SmfRecord record) {
        return new Smf4202Record(record);
    }

    public static Smf4202Record from(byte[] data) {
        return new Smf4202Record(data);
    }

    public List<ControlUnitCacheSummary> controlUnitCacheSummarys() {
        this.m_controlUnitCacheSummary = Util.sectionsFromTriplet(this.m_controlUnitCacheSummary, this.data, () -> this.subtype2Header().smf42cuo(), () -> this.subtype2Header().smf42cul(), () -> this.subtype2Header().smf42cun(), ControlUnitCacheSummary::create);
        return this.m_controlUnitCacheSummary;
    }

    public List<VolumeStatus> volumeStatuses() {
        this.m_volumeStatus = Util.sectionsFromTriplet(this.m_volumeStatus, this.data, () -> this.subtype2Header().smf42vlo(), () -> this.subtype2Header().smf42vll(), () -> this.subtype2Header().smf42vln(), VolumeStatus::create);
        return this.m_volumeStatus;
    }
}

