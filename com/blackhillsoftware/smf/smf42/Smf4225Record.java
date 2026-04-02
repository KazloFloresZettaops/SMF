/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42;

import com.blackhillsoftware.smf.SmfRecord;
import com.blackhillsoftware.smf.internal.Util;
import com.blackhillsoftware.smf.smf42.Smf42Record;
import com.blackhillsoftware.smf.smf42.subtype25.MemberRename;
import com.blackhillsoftware.smf.smf42.subtype25.OriginalName;
import com.blackhillsoftware.smf.smf42.subtype25.UserInformation;
import java.util.List;

public final class Smf4225Record
extends Smf42Record {
    private List<MemberRename> m_MemberRename = null;
    private List<OriginalName> m_OriginalName = null;
    private List<UserInformation> m_UserInformation = null;

    public Smf4225Record(byte[] data) {
        super(data);
    }

    public Smf4225Record(SmfRecord record) {
        super(record);
    }

    public static Smf4225Record from(SmfRecord record) {
        return new Smf4225Record(record);
    }

    public static Smf4225Record from(byte[] data) {
        return new Smf4225Record(data);
    }

    public List<MemberRename> memberRename() {
        this.m_MemberRename = Util.sectionsFromTriplet(this.m_MemberRename, this.data, () -> this.subtype25Header().smf42qn1(), () -> this.subtype25Header().smf42qn2(), () -> this.subtype25Header().smf42qn3(), MemberRename::create);
        return this.m_MemberRename;
    }

    public List<OriginalName> originalName() {
        this.m_OriginalName = Util.sectionsFromTriplet(this.m_OriginalName, this.data, () -> this.subtype25Header().smf42qn4(), () -> this.subtype25Header().smf42qn5(), () -> this.subtype25Header().smf42qn6(), OriginalName::create);
        return this.m_OriginalName;
    }

    public List<UserInformation> userInformation() {
        this.m_UserInformation = Util.sectionsFromTriplet(this.m_UserInformation, this.data, () -> this.subtype25Header().smf42qn7(), () -> this.subtype25Header().smf42qn8(), () -> this.subtype25Header().smf42qn9(), UserInformation::create);
        return this.m_UserInformation;
    }
}

