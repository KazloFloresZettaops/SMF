/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42;

import com.blackhillsoftware.smf.SmfRecord;
import com.blackhillsoftware.smf.internal.Util;
import com.blackhillsoftware.smf.smf42.Smf42Record;
import com.blackhillsoftware.smf.smf42.subtype23.RmmSecurity;
import java.util.List;

public final class Smf4223Record
extends Smf42Record {
    private List<RmmSecurity> m_RmmSecurity = null;

    public Smf4223Record(byte[] data) {
        super(data);
    }

    public Smf4223Record(SmfRecord record) {
        super(record);
    }

    public static Smf4223Record from(SmfRecord record) {
        return new Smf4223Record(record);
    }

    public static Smf4223Record from(byte[] data) {
        return new Smf4223Record(data);
    }

    public List<RmmSecurity> rmmAudit() {
        this.m_RmmSecurity = Util.sectionsFromTriplet(this.m_RmmSecurity, this.data, () -> this.subtype23Header().smf4223sec(), () -> this.subtype23Header().smf4223lsc(), () -> this.subtype23Header().smf4223nsc(), RmmSecurity::create);
        return this.m_RmmSecurity;
    }
}

