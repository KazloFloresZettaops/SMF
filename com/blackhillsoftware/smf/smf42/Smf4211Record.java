/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42;

import com.blackhillsoftware.smf.SmfRecord;
import com.blackhillsoftware.smf.internal.Util;
import com.blackhillsoftware.smf.smf42.Smf42Record;
import com.blackhillsoftware.smf.smf42.subtype11.XrcSession;
import java.util.List;

public final class Smf4211Record
extends Smf42Record {
    private List<XrcSession> m_XrcSession = null;

    public Smf4211Record(byte[] data) {
        super(data);
    }

    public Smf4211Record(SmfRecord record) {
        super(record);
    }

    public static Smf4211Record from(SmfRecord record) {
        return new Smf4211Record(record);
    }

    public static Smf4211Record from(byte[] data) {
        return new Smf4211Record(data);
    }

    public List<XrcSession> XrcSessions() {
        this.m_XrcSession = Util.sectionsFromTriplet(this.m_XrcSession, this.data, () -> this.subtype11Header().smf42xro(), () -> this.subtype11Header().smf42xrl(), () -> this.subtype11Header().smf42xrn(), XrcSession::create);
        return this.m_XrcSession;
    }
}

