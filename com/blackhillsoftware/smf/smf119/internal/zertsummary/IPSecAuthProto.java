/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf119.internal.zertsummary;

import java.util.HashMap;
import java.util.Map;

enum IPSecAuthProto {
    ESP(50),
    AH(51),
    NOT_DEFINED(-16);

    private static Map<Integer, IPSecAuthProto> valueMap;
    private final int ipsecauthproto;

    private IPSecAuthProto(int ipsecauthproto) {
        this.ipsecauthproto = ipsecauthproto;
    }

    public static IPSecAuthProto from(int value) {
        IPSecAuthProto result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int ipsecauthproto() {
        return this.ipsecauthproto;
    }

    static {
        valueMap = new HashMap<Integer, IPSecAuthProto>();
        for (IPSecAuthProto x : IPSecAuthProto.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.ipsecauthproto, x);
        }
    }
}

