/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.monitoring.fields;

import com.blackhillsoftware.smf.cics.monitoring.fields.MonitoringField;

public class CountField
extends MonitoringField {
    private CountField(String owner, String Identifier) {
        super(owner, Identifier);
    }

    private CountField(String owner, String Identifier, String name) {
        super(owner, Identifier, name);
    }

    static CountField define(String owner, String identifier, String name) {
        return new CountField(owner, identifier, name);
    }

    public static CountField define(String owner, String identifier) {
        return new CountField(owner, identifier);
    }
}

