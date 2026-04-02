/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf119.internal.zertsummary;

import java.util.HashMap;
import java.util.Map;

enum SSHProtocolVersion {
    VER1(1),
    VER2(2),
    NOT_DEFINED(-16);

    private static Map<Integer, SSHProtocolVersion> valueMap;
    private final int sshprotocolversion;

    private SSHProtocolVersion(int sshprotocolversion) {
        this.sshprotocolversion = sshprotocolversion;
    }

    public static SSHProtocolVersion from(int value) {
        SSHProtocolVersion result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int sshprotocolversion() {
        return this.sshprotocolversion;
    }

    static {
        valueMap = new HashMap<Integer, SSHProtocolVersion>();
        for (SSHProtocolVersion x : SSHProtocolVersion.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.sshprotocolversion, x);
        }
    }
}

