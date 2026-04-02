/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42;

import com.blackhillsoftware.smf.SmfRecord;
import com.blackhillsoftware.smf.internal.Util;
import com.blackhillsoftware.smf.smf42.Smf42Record;
import com.blackhillsoftware.smf.smf42.subtype20.StowInitialize;
import com.blackhillsoftware.smf.smf42.subtype20.UserInformation;
import java.util.List;

public final class Smf4220Record
extends Smf42Record {
    private List<StowInitialize> m_StowInitialize = null;
    private List<UserInformation> m_UserInformation = null;

    public Smf4220Record(byte[] data) {
        super(data);
    }

    public Smf4220Record(SmfRecord record) {
        super(record);
    }

    public static Smf4220Record from(SmfRecord record) {
        return new Smf4220Record(record);
    }

    public static Smf4220Record from(byte[] data) {
        return new Smf4220Record(data);
    }

    public List<StowInitialize> stowInitialize() {
        this.m_StowInitialize = Util.sectionsFromTriplet(this.m_StowInitialize, this.data, () -> this.subtype20Header().smf42kn1(), () -> this.subtype20Header().smf42kn2(), () -> this.subtype20Header().smf42kn3(), StowInitialize::create);
        return this.m_StowInitialize;
    }

    public List<UserInformation> userInformation() {
        this.m_UserInformation = Util.sectionsFromTriplet(this.m_UserInformation, this.data, () -> this.subtype20Header().smf42kn4(), () -> this.subtype20Header().smf42kn5(), () -> this.subtype20Header().smf42kn6(), UserInformation::create);
        return this.m_UserInformation;
    }
}

