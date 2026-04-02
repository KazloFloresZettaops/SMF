/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42;

import com.blackhillsoftware.smf.SmfRecord;
import com.blackhillsoftware.smf.smf42.Smf42Record;
import com.blackhillsoftware.smf.smf42.subtype9.BDE37AbendData;
import com.blackhillsoftware.smf.smf42.subtype9.SmsData;

public final class Smf4209Record
extends Smf42Record {
    private BDE37AbendData m_BDE37AbendData = null;
    private SmsData m_SmsData = null;

    public Smf4209Record(byte[] data) {
        super(data);
    }

    public Smf4209Record(SmfRecord record) {
        super(record);
    }

    public static Smf4209Record from(SmfRecord record) {
        return new Smf4209Record(record);
    }

    public static Smf4209Record from(byte[] data) {
        return new Smf4209Record(data);
    }

    public BDE37AbendData bde37AbendData() {
        if (this.m_BDE37AbendData == null) {
            this.m_BDE37AbendData = BDE37AbendData.create(this.data, this.subtype9Header().smf42abo(), this.subtype9Header().smf42abl());
        }
        return this.m_BDE37AbendData;
    }

    public SmsData smsData() {
        if (this.m_SmsData == null && this.subtype9Header().smf42sml() > 0) {
            this.m_SmsData = SmsData.create(this.data, this.subtype9Header().smf42smo(), this.subtype9Header().smf42sml());
        }
        return this.m_SmsData;
    }
}

