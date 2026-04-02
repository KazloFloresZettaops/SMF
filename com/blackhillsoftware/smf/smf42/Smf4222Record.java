/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.SmfRecord;
import com.blackhillsoftware.smf.internal.Util;
import com.blackhillsoftware.smf.smf42.Smf42Record;
import com.blackhillsoftware.smf.smf42.subtype22.RmmAudit;
import java.util.List;

public final class Smf4222Record
extends Smf42Record {
    private List<RmmAudit> m_RmmAudit = null;
    private List<SmfData> m_rmmRecord = null;

    public Smf4222Record(byte[] data) {
        super(data);
    }

    public Smf4222Record(SmfRecord record) {
        super(record);
    }

    public static Smf4222Record from(SmfRecord record) {
        return new Smf4222Record(record);
    }

    public static Smf4222Record from(byte[] data) {
        return new Smf4222Record(data);
    }

    public List<RmmAudit> rmmAudit() {
        this.m_RmmAudit = Util.sectionsFromTriplet(this.m_RmmAudit, this.data, () -> this.subtype22Header().smf4222aud(), () -> this.subtype22Header().smf4222lad(), () -> this.subtype22Header().smf4222nad(), RmmAudit::create);
        return this.m_RmmAudit;
    }

    public List<SmfData> rmmRecord() {
        this.m_rmmRecord = Util.sectionsFromTriplet(this.m_rmmRecord, this.data, () -> this.subtype22Header().smf4222rec(), () -> this.subtype22Header().smf4222lrc(), () -> this.subtype22Header().smf4222nrc(), SmfData::new);
        return this.m_rmmRecord;
    }
}

