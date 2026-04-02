/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42;

import com.blackhillsoftware.smf.SmfRecord;
import com.blackhillsoftware.smf.internal.Util;
import com.blackhillsoftware.smf.smf42.Smf42Record;
import com.blackhillsoftware.smf.smf42.subtype5.StorageClassResponseTimeStatistics;
import com.blackhillsoftware.smf.smf42.subtype5.VolumeHeader;
import java.util.ArrayList;
import java.util.List;

public final class Smf4205Record
extends Smf42Record {
    private List<StorageClassResponseTimeStatistics> m_StorageClassResponseTimeStatistics = null;
    private List<VolumeHeader> m_VolumeHeader = null;

    public Smf4205Record(byte[] data) {
        super(data);
    }

    public Smf4205Record(SmfRecord record) {
        super(record);
    }

    public static Smf4205Record from(SmfRecord record) {
        return new Smf4205Record(record);
    }

    public static Smf4205Record from(byte[] data) {
        return new Smf4205Record(data);
    }

    public List<StorageClassResponseTimeStatistics> storageClassResponseTimeStatistics() {
        this.m_StorageClassResponseTimeStatistics = Util.sectionsFromTriplet(this.m_StorageClassResponseTimeStatistics, this.data, () -> this.subtype5Header().smf42sro(), () -> this.subtype5Header().smf42srl(), () -> this.subtype5Header().smf42srn(), StorageClassResponseTimeStatistics::create);
        return this.m_StorageClassResponseTimeStatistics;
    }

    public List<VolumeHeader> volumeHeaders() {
        if (this.m_VolumeHeader == null) {
            this.m_VolumeHeader = new ArrayList<VolumeHeader>();
            if (this.subtype5Header().smf42vhn() != 0) {
                VolumeHeader current = VolumeHeader.create(this.data, this.subtype5Header().smf42vho(), this.subtype5Header().smf42vhl());
                this.m_VolumeHeader.add(current);
                while (current.s42vtnxt() != 0) {
                    current = VolumeHeader.create(this.data, current.s42vtnxt(), this.subtype5Header().smf42vhl());
                    this.m_VolumeHeader.add(current);
                }
            }
        }
        return this.m_VolumeHeader;
    }
}

