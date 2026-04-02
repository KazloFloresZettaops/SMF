/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42;

import com.blackhillsoftware.smf.SmfRecord;
import com.blackhillsoftware.smf.internal.Util;
import com.blackhillsoftware.smf.smf42.Smf42Record;
import com.blackhillsoftware.smf.smf42.subtype3.EventAudit;
import java.util.List;

public class Smf4203Record
extends Smf42Record {
    private List<EventAudit> m_eventAudit = null;

    public Smf4203Record(byte[] data) {
        super(data);
    }

    public Smf4203Record(SmfRecord record) {
        super(record);
    }

    public static Smf4203Record from(SmfRecord record) {
        return new Smf4203Record(record);
    }

    public static Smf4203Record from(byte[] data) {
        return new Smf4203Record(data);
    }

    public List<EventAudit> eventAudits() {
        this.m_eventAudit = Util.sectionsFromTriplet(this.m_eventAudit, this.data, () -> this.subtype3Header().smf42eao(), () -> this.subtype3Header().smf42eal(), () -> this.subtype3Header().smf42ean(), EventAudit::create);
        return this.m_eventAudit;
    }
}

