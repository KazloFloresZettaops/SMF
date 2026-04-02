/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf119.internal.zertsummary;

import java.util.HashMap;
import java.util.Map;

enum IPSecPseudoRandFunc {
    UNKNOWN(0),
    NONE(1),
    HMAC_SHA2_256(2),
    HMAC_SHA2_384(3),
    HMAC_SHA2_512(4),
    AES_128_XCBC(5),
    HMAC_MD5(6),
    HMAC_SHA1(7),
    NOT_DEFINED(-16);

    private static Map<Integer, IPSecPseudoRandFunc> valueMap;
    private final int ipsecpseudorandfunc;

    private IPSecPseudoRandFunc(int ipsecpseudorandfunc) {
        this.ipsecpseudorandfunc = ipsecpseudorandfunc;
    }

    public static IPSecPseudoRandFunc from(int value) {
        IPSecPseudoRandFunc result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int ipsecpseudorandfunc() {
        return this.ipsecpseudorandfunc;
    }

    static {
        valueMap = new HashMap<Integer, IPSecPseudoRandFunc>();
        for (IPSecPseudoRandFunc x : IPSecPseudoRandFunc.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.ipsecpseudorandfunc, x);
        }
    }
}

