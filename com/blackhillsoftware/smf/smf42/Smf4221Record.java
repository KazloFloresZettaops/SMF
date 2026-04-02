/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42;

import com.blackhillsoftware.smf.SmfRecord;
import com.blackhillsoftware.smf.internal.Util;
import com.blackhillsoftware.smf.smf42.Smf42Record;
import com.blackhillsoftware.smf.smf42.subtype21.AliasNamesDeleted;
import com.blackhillsoftware.smf.smf42.subtype21.MemberDelete;
import com.blackhillsoftware.smf.smf42.subtype21.UserInformation;
import java.util.List;

public final class Smf4221Record
extends Smf42Record {
    private List<MemberDelete> m_MemberDelete = null;
    private List<AliasNamesDeleted> m_AliasNamesDeleted = null;
    private List<UserInformation> m_UserInformation = null;

    public Smf4221Record(byte[] data) {
        super(data);
    }

    public Smf4221Record(SmfRecord record) {
        super(record);
    }

    public static Smf4221Record from(SmfRecord record) {
        return new Smf4221Record(record);
    }

    public static Smf4221Record from(byte[] data) {
        return new Smf4221Record(data);
    }

    public List<MemberDelete> memberDelete() {
        this.m_MemberDelete = Util.sectionsFromTriplet(this.m_MemberDelete, this.data, () -> this.subtype21Header().smf42ln1(), () -> this.subtype21Header().smf42ln2(), () -> this.subtype21Header().smf42ln3(), MemberDelete::create);
        return this.m_MemberDelete;
    }

    public List<AliasNamesDeleted> aliasNamesDeleted() {
        this.m_AliasNamesDeleted = Util.sectionsFromTriplet(this.m_AliasNamesDeleted, this.data, () -> this.subtype21Header().smf42ln4(), () -> this.subtype21Header().smf42ln5(), () -> this.subtype21Header().smf42ln6(), AliasNamesDeleted::create);
        return this.m_AliasNamesDeleted;
    }

    public List<UserInformation> userInformation() {
        this.m_UserInformation = Util.sectionsFromTriplet(this.m_UserInformation, this.data, () -> this.subtype21Header().smf42ln7(), () -> this.subtype21Header().smf42ln8(), () -> this.subtype21Header().smf42ln9(), UserInformation::create);
        return this.m_UserInformation;
    }
}

