/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf119.values;

import java.util.HashMap;
import java.util.Map;

public enum SmcReason {
    RmdaConn(20499),
    LinkTerm(20993),
    VirtStrg(20995),
    ExceedFxm(20996),
    NoRmbes(20997),
    NoVlanId(20998),
    NoActRNICs(21001),
    OutOfSynch(21017),
    SubnetMism(21022),
    LnkActTout(21027),
    NoRmtSupp(21249),
    NoSmcRte(21250),
    NoActRNIC(21251),
    ConnLocal(21252),
    NoStorClc(21254),
    ConnIpsec(21255),
    FrcaSvr(21256),
    PascalApi(21257),
    PortNosmcr(21258),
    PortNosmc(21258),
    InvalidMtu(21259),
    NoPrefix(21260),
    Autosmc(21261),
    DNoActIsm(21262),
    DNoSmcdRmt(21263),
    NoMatchVer(21264),
    DBadSyseid(21265),
    ExclList(21266),
    NotPermit(21267),
    NoSmcrLcl(21268),
    NoSmclLcl(21269),
    NoSmcOpt(21270),
    RV2NotEnbl(21281),
    V2NoEid(21282),
    RV2NoRnic(21283),
    RV2NoRmt(21284),
    DV2NoRmt(21285),
    DV2NoLcl(21286),
    DNoSmcdRch(22280),
    DLinkTerm(22529),
    DVirtStrg(22531),
    DExceedFxm(22532),
    DNoDmbes(22533),
    DNoVlanid(22534),
    DNoActIsms(22537),
    DOutOfSynch(22553),
    DSubnetMism(22558),
    DSameEndpt(22561),
    DInvalidSt(22562),
    NOT_DEFINED(-16);

    private static Map<Integer, SmcReason> valueMap;
    private final int smcreason;

    private SmcReason(int smcreason) {
        this.smcreason = smcreason;
    }

    public static SmcReason from(int value) {
        SmcReason result = valueMap.get(value);
        if (result == null) {
            return value != 0 ? NOT_DEFINED : null;
        }
        return result;
    }

    int smcreason() {
        return this.smcreason;
    }

    static {
        valueMap = new HashMap<Integer, SmcReason>();
        for (SmcReason x : SmcReason.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.smcreason, x);
        }
    }
}

