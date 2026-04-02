/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf119.values;

import java.util.HashMap;
import java.util.Map;

public enum ConnectionTerminationCode {
    FrcaError(17),
    FrcaFin(18),
    StkTerm(33),
    NoDVipaOwner(34),
    IDSTagged(49),
    NetaccessDeny(50),
    InvAck(51),
    Admin(65),
    BoundIPDel(66),
    NotAccepted(81),
    AppClose(82),
    PascalClose(83),
    PascalDisco(84),
    AcceptError(85),
    RSTRcvd(97),
    MultipleRexmit(113),
    ZeroWindow(114),
    KeepaliveFail(115),
    NoFIN(116),
    GlobalStall(117),
    QueueSize(118),
    Enforcement(119),
    Attls(120),
    NOT_DEFINED(-16);

    private static Map<Integer, ConnectionTerminationCode> valueMap;
    private final int connectionterminationcode;

    private ConnectionTerminationCode(int connectionterminationcode) {
        this.connectionterminationcode = connectionterminationcode;
    }

    public static ConnectionTerminationCode from(int value) {
        ConnectionTerminationCode result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int connectionterminationcode() {
        return this.connectionterminationcode;
    }

    static {
        valueMap = new HashMap<Integer, ConnectionTerminationCode>();
        for (ConnectionTerminationCode x : ConnectionTerminationCode.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.connectionterminationcode, x);
        }
    }
}

