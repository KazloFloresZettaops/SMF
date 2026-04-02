/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42;

import com.blackhillsoftware.smf.SmfRecord;
import com.blackhillsoftware.smf.internal.Util;
import com.blackhillsoftware.smf.smf42.Smf42Record;
import com.blackhillsoftware.smf.smf42.subtype24.AliasNamesDeleted;
import com.blackhillsoftware.smf.smf42.subtype24.MemberAddReplace;
import com.blackhillsoftware.smf.smf42.subtype24.UserInformation;
import java.util.List;

public final class Smf4224Record
extends Smf42Record {
    private List<MemberAddReplace> m_MemberAddReplace = null;
    private List<AliasNamesDeleted> m_AliasNamesDeleted = null;
    private List<UserInformation> m_UserInformation = null;

    public Smf4224Record(byte[] data) {
        super(data);
    }

    public Smf4224Record(SmfRecord record) {
        super(record);
    }

    public static Smf4224Record from(SmfRecord record) {
        return new Smf4224Record(record);
    }

    public static Smf4224Record from(byte[] data) {
        return new Smf4224Record(data);
    }

    public List<MemberAddReplace> memberAddReplace() {
        this.m_MemberAddReplace = Util.sectionsFromTriplet(this.m_MemberAddReplace, this.data, () -> this.subtype24Header().smf42pn1(), () -> this.subtype24Header().smf42pn2(), () -> this.subtype24Header().smf42pn3(), MemberAddReplace::create);
        return this.m_MemberAddReplace;
    }

    public List<AliasNamesDeleted> aliasNamesDeleted() {
        this.m_AliasNamesDeleted = Util.sectionsFromTriplet(this.m_AliasNamesDeleted, this.data, () -> this.subtype24Header().smf42pn4(), () -> this.subtype24Header().smf42pn5(), () -> this.subtype24Header().smf42pn6(), AliasNamesDeleted::create);
        return this.m_AliasNamesDeleted;
    }

    public List<UserInformation> userInformation() {
        this.m_UserInformation = Util.sectionsFromTriplet(this.m_UserInformation, this.data, () -> this.subtype24Header().smf42pn7(), () -> this.subtype24Header().smf42pn8(), () -> this.subtype24Header().smf42pn9(), UserInformation::create);
        return this.m_UserInformation;
    }
}

