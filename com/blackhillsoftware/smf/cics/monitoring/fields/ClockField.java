/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.monitoring.fields;

import com.blackhillsoftware.smf.cics.monitoring.fields.MonitoringField;

public class ClockField
extends MonitoringField {
    private ClockField(String owner, String identifier) {
        super(owner, identifier);
    }

    private ClockField(String owner, String Identifier, String name) {
        super(owner, Identifier, name);
    }

    static ClockField define(String owner, String identifier, String name) {
        return new ClockField(owner, identifier, name);
    }

    public static ClockField define(String owner, String identifier) {
        return new ClockField(owner, identifier);
    }
}

