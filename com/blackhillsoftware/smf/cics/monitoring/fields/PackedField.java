/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.monitoring.fields;

import com.blackhillsoftware.smf.cics.monitoring.fields.MonitoringField;

public class PackedField
extends MonitoringField {
    private PackedField(String owner, String Identifier) {
        super(owner, Identifier);
    }

    private PackedField(String owner, String Identifier, String name) {
        super(owner, Identifier, name);
    }

    static PackedField define(String owner, String identifier, String name) {
        return new PackedField(owner, identifier, name);
    }

    public static PackedField define(String owner, String identifier) {
        return new PackedField(owner, identifier);
    }
}

