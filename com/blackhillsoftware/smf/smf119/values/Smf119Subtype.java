/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf119.values;

import java.util.HashMap;
import java.util.Map;

public enum Smf119Subtype {
    TCPInit(1),
    TCPTerm(2),
    FTPClient(3),
    ProfEvent(4),
    TCPStats(5),
    IFStats(6),
    PortStats(7),
    StackSS(8),
    UDPClose(10),
    ZertDetail(11),
    ZertSummary(12),
    TNSvrInit(20),
    TNSvrTerm(21),
    TSOCInit(22),
    TSOCTerm(23),
    TnProfile(24),
    DVIPAStChg(32),
    DVIPARem(33),
    TgtAdd(34),
    TgtRem(35),
    TgtSvrStrt(36),
    TgtSvrEnd(37),
    SmcdLnkStats(38),
    SmcdLnkStart(39),
    SmcdLnkEnd(40),
    SmcrGrpStats(41),
    SmcrLnkStart(42),
    SmcrLnkEnd(43),
    RnicStats(44),
    IsmStats(45),
    SMTPConfig(48),
    SMTPConn(49),
    SMTPMail(50),
    SMTPSpool(51),
    SMTPStats(52),
    FTPServer(70),
    FTPDConfig(71),
    FTPLogonF(72),
    IKETunActRef(73),
    IkeTunDeactExp(74),
    DynTunActRef(75),
    DynTunDeact(76),
    DynTunAdd(77),
    DynTunRem(78),
    ManTunAct(79),
    ManTunDeact(80),
    Ds3270(81),
    SSH94(94),
    SSH95(95),
    SSH96(96),
    SSH97(97),
    SSH98(98),
    NOT_DEFINED(-16);

    private static Map<Integer, Smf119Subtype> valueMap;
    private final int smf119subtype;

    private Smf119Subtype(int smf119subtype) {
        this.smf119subtype = smf119subtype;
    }

    public static Smf119Subtype from(int value) {
        Smf119Subtype result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int smf119subtype() {
        return this.smf119subtype;
    }

    static {
        valueMap = new HashMap<Integer, Smf119Subtype>();
        for (Smf119Subtype x : Smf119Subtype.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.smf119subtype, x);
        }
    }
}

