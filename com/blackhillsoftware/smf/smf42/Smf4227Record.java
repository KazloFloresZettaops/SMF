/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42;

import com.blackhillsoftware.smf.SmfRecord;
import com.blackhillsoftware.smf.internal.Util;
import com.blackhillsoftware.smf.smf42.Smf42Record;
import com.blackhillsoftware.smf.smf42.subtype27.DscbChangeSection;
import com.blackhillsoftware.smf.smf42.subtype27.VtocUpdateSection;
import java.util.List;

public final class Smf4227Record
extends Smf42Record {
    private List<VtocUpdateSection> m_VtocUpdateSection = null;
    private List<DscbChangeSection> m_DscbChangeSection = null;
    private List<DscbChangeSection> m_OldDscbSection = null;
    private List<DscbChangeSection> m_NewDscbSection = null;

    public Smf4227Record(byte[] data) {
        super(data);
    }

    public Smf4227Record(SmfRecord record) {
        super(record);
    }

    public static Smf4227Record from(SmfRecord record) {
        return new Smf4227Record(record);
    }

    public static Smf4227Record from(byte[] data) {
        return new Smf4227Record(data);
    }

    public List<VtocUpdateSection> vtocUpdateSections() {
        this.m_VtocUpdateSection = Util.sectionsFromTriplet(this.m_VtocUpdateSection, this.data, () -> this.subtype27Header().smf4227r1(), () -> this.subtype27Header().smf4227r2(), () -> this.subtype27Header().smf4227r3(), VtocUpdateSection::create);
        return this.m_VtocUpdateSection;
    }

    @Deprecated
    public List<DscbChangeSection> dscbChangeSections() {
        this.m_DscbChangeSection = Util.sectionsFromTriplet(this.m_DscbChangeSection, this.data, () -> this.subtype27Header().smf4227r4(), () -> this.subtype27Header().smf4227r5(), () -> this.subtype27Header().smf4227r6(), DscbChangeSection::create);
        return this.m_DscbChangeSection;
    }

    public List<DscbChangeSection> oldDscbSections() {
        this.m_OldDscbSection = Util.sectionsFromTriplet(this.m_OldDscbSection, this.data, () -> this.subtype27Header().smf4227r4(), () -> this.subtype27Header().smf4227r5(), () -> this.subtype27Header().smf4227r6(), DscbChangeSection::create);
        return this.m_OldDscbSection;
    }

    public List<DscbChangeSection> newDscbSections() {
        this.m_NewDscbSection = Util.sectionsFromTriplet(this.m_NewDscbSection, this.data, () -> this.subtype27Header().smf4227r7(), () -> this.subtype27Header().smf4227r8(), () -> this.subtype27Header().smf4227r9(), DscbChangeSection::create);
        return this.m_NewDscbSection;
    }
}

