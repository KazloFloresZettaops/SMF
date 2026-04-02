/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42;

import com.blackhillsoftware.smf.SmfRecord;
import com.blackhillsoftware.smf.internal.Util;
import com.blackhillsoftware.smf.smf42.Smf42Record;
import com.blackhillsoftware.smf.smf42.subtype19.SysplexLruStatisticsAboveBar;
import com.blackhillsoftware.smf.smf42.subtype19.SysplexLruStatisticsBelowBar;
import com.blackhillsoftware.smf.smf42.subtype19.SystemLruStatisticsAboveBar;
import com.blackhillsoftware.smf.smf42.subtype19.SystemLruStatisticsBelowBar;
import java.util.List;

public final class Smf4219Record
extends Smf42Record {
    private List<SysplexLruStatisticsBelowBar> m_SysplexLruStatisticsBelowBar = null;
    private List<SystemLruStatisticsBelowBar> m_SystemLruStatisticsBelowBar = null;
    private List<SysplexLruStatisticsAboveBar> m_SysplexLruStatisticsAboveBar = null;
    private List<SystemLruStatisticsAboveBar> m_SystemLruStatisticsAboveBar = null;

    public Smf4219Record(byte[] data) {
        super(data);
    }

    public Smf4219Record(SmfRecord record) {
        super(record);
    }

    public static Smf4219Record from(SmfRecord record) {
        return new Smf4219Record(record);
    }

    public static Smf4219Record from(byte[] data) {
        return new Smf4219Record(data);
    }

    public List<SysplexLruStatisticsBelowBar> sysplexLruStatisticsBelowBar() {
        this.m_SysplexLruStatisticsBelowBar = Util.sectionsFromTriplet(this.m_SysplexLruStatisticsBelowBar, this.data, () -> this.subtype19Header().smf42jn1(), () -> this.subtype19Header().smf42jn2(), () -> this.subtype19Header().smf42jn3(), SysplexLruStatisticsBelowBar::create);
        return this.m_SysplexLruStatisticsBelowBar;
    }

    public List<SystemLruStatisticsBelowBar> systemLruStatisticsBelowBar() {
        this.m_SystemLruStatisticsBelowBar = Util.sectionsFromTriplet(this.m_SystemLruStatisticsBelowBar, this.data, () -> this.subtype19Header().smf42jn4(), () -> this.subtype19Header().smf42jn5(), () -> this.subtype19Header().smf42jn6(), SystemLruStatisticsBelowBar::create);
        return this.m_SystemLruStatisticsBelowBar;
    }

    public List<SysplexLruStatisticsAboveBar> sysplexLruStatisticsAboveBar() {
        this.m_SysplexLruStatisticsAboveBar = Util.sectionsFromTriplet(this.m_SysplexLruStatisticsAboveBar, this.data, () -> this.subtype19Header().smf2ajn1(), () -> this.subtype19Header().smf2ajn2(), () -> this.subtype19Header().smf2ajn3(), SysplexLruStatisticsAboveBar::create);
        return this.m_SysplexLruStatisticsAboveBar;
    }

    public List<SystemLruStatisticsAboveBar> systemLruStatisticsAboveBar() {
        this.m_SystemLruStatisticsAboveBar = Util.sectionsFromTriplet(this.m_SystemLruStatisticsAboveBar, this.data, () -> this.subtype19Header().smf2ajn4(), () -> this.subtype19Header().smf2ajn5(), () -> this.subtype19Header().smf2ajn6(), SystemLruStatisticsAboveBar::create);
        return this.m_SystemLruStatisticsAboveBar;
    }
}

