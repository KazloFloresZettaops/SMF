/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.monitoring.fields;

import com.blackhillsoftware.smf.cics.monitoring.fields.MonitoringField;

public class TimestampField
extends MonitoringField {
    private TimestampField(String owner, String Identifier) {
        super(owner, Identifier);
    }

    private TimestampField(String owner, String Identifier, String name) {
        super(owner, Identifier, name);
    }

    static TimestampField define(String owner, String identifier, String name) {
        return new TimestampField(owner, identifier, name);
    }

    public static TimestampField define(String owner, String identifier) {
        return new TimestampField(owner, identifier);
    }
}

