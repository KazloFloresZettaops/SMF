/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.monitoring.fields;

import com.blackhillsoftware.smf.cics.monitoring.fields.MonitoringField;

public class TrannumField
extends MonitoringField {
    private TrannumField(String owner, String Identifier) {
        super(owner, Identifier);
    }

    private TrannumField(String owner, String Identifier, String name) {
        super(owner, Identifier, name);
    }

    static TrannumField define(String owner, String identifier, String name) {
        return new TrannumField(owner, identifier, name);
    }

    public static TrannumField define(String owner, String identifier) {
        return new TrannumField(owner, identifier);
    }
}

