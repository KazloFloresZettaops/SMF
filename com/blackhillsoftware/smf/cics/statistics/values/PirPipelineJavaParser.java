/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics.values;

import java.util.HashMap;
import java.util.Map;

public enum PirPipelineJavaParser {
    NA(0),
    JAVA(1),
    NATIVE(2),
    NOT_DEFINED(-16);

    private static Map<Integer, PirPipelineJavaParser> valueMap;
    private final int pirpipelinejavaparser;

    private PirPipelineJavaParser(int pirpipelinejavaparser) {
        this.pirpipelinejavaparser = pirpipelinejavaparser;
    }

    public static PirPipelineJavaParser from(int value) {
        PirPipelineJavaParser result = valueMap.get(value);
        if (result == null) {
            return NOT_DEFINED;
        }
        return result;
    }

    int pirpipelinejavaparser() {
        return this.pirpipelinejavaparser;
    }

    static {
        valueMap = new HashMap<Integer, PirPipelineJavaParser>();
        for (PirPipelineJavaParser x : PirPipelineJavaParser.values()) {
            if (x == NOT_DEFINED) continue;
            valueMap.put(x.pirpipelinejavaparser, x);
        }
    }
}

