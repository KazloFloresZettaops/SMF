/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics.values;

import java.util.HashMap;
import java.util.Map;

public enum DhdTemplateContents {
    BINARY(1),
    EBCDIC(2),
    NOT_DEFINED(-16);

    private static Map<Integer, DhdTemplateContents> valueMap;
    private final int dhdtemplatecontents;

    private DhdTemplateContents(int dhdtemplatecontents) {
        this.dhdtemplatecontents = dhdtemplatecontents;
    }

    public static DhdTemplateContents from(int value) {
        DhdTemplateContents result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int dhdtemplatecontents() {
        return this.dhdtemplatecontents;
    }

    static {
        valueMap = new HashMap<Integer, DhdTemplateContents>();
        for (DhdTemplateContents x : DhdTemplateContents.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.dhdtemplatecontents, x);
        }
    }
}

