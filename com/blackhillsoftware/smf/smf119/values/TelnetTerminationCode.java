/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf119.values;

import java.util.HashMap;
import java.util.Map;

public enum TelnetTerminationCode {
    Unbind(1),
    Clientdisc(2),
    InactSess(3),
    InactPrnt(4),
    InactKeep(5),
    Timemark(6),
    Nsexit(7),
    TPEND(8),
    Error(9),
    TKO(10),
    TKOR(11),
    Abend(12),
    Unknown(13),
    Unbind02(14),
    UnbindQs(15),
    CloseErr(16),
    UssLogoff(17),
    StopPort(18),
    StopTran(19),
    TranClose(20),
    AscDrop(21),
    SysLogoff(22),
    NOT_DEFINED(-16);

    private static Map<Integer, TelnetTerminationCode> valueMap;
    private final int telnetterminationcode;

    private TelnetTerminationCode(int telnetterminationcode) {
        this.telnetterminationcode = telnetterminationcode;
    }

    public static TelnetTerminationCode from(int value) {
        TelnetTerminationCode result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int telnetterminationcode() {
        return this.telnetterminationcode;
    }

    static {
        valueMap = new HashMap<Integer, TelnetTerminationCode>();
        for (TelnetTerminationCode x : TelnetTerminationCode.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.telnetterminationcode, x);
        }
    }
}

