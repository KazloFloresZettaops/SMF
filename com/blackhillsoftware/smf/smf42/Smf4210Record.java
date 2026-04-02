/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42;

import com.blackhillsoftware.smf.SmfRecord;
import com.blackhillsoftware.smf.internal.Util;
import com.blackhillsoftware.smf.smf42.Smf42Record;
import com.blackhillsoftware.smf.smf42.subtype10.VolumeSelectionFailure;
import java.util.List;

public final class Smf4210Record
extends Smf42Record {
    private List<VolumeSelectionFailure> m_VolumeSelectionFailure = null;

    public Smf4210Record(byte[] data) {
        super(data);
    }

    public Smf4210Record(SmfRecord record) {
        super(record);
    }

    public static Smf4210Record from(SmfRecord record) {
        return new Smf4210Record(record);
    }

    public static Smf4210Record from(byte[] data) {
        return new Smf4210Record(data);
    }

    public List<VolumeSelectionFailure> volumeSelectionFailures() {
        this.m_VolumeSelectionFailure = Util.sectionsFromTriplet(this.m_VolumeSelectionFailure, this.data, () -> this.subtype10Header().smf42vsf(), () -> this.subtype10Header().smf42vsl(), () -> this.subtype10Header().smf42vsn(), VolumeSelectionFailure::create);
        return this.m_VolumeSelectionFailure;
    }

    @Deprecated
    public List<VolumeSelectionFailure> VolumeSelectionFailures() {
        return this.volumeSelectionFailures();
    }
}

