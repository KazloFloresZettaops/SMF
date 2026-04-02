/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.monitoring.fields;

import com.blackhillsoftware.smf.cics.monitoring.fields.MonitoringField;

public class ByteStringField
extends MonitoringField {
    private ByteStringField(String owner, String Identifier) {
        super(owner, Identifier);
    }

    private ByteStringField(String owner, String Identifier, String name) {
        super(owner, Identifier, name);
    }

    static ByteStringField define(String owner, String identifier, String name) {
        return new ByteStringField(owner, identifier, name);
    }

    public static ByteStringField define(String owner, String identifier) {
        return new ByteStringField(owner, identifier);
    }
}

