/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.monitoring.fields;

import com.blackhillsoftware.smf.cics.monitoring.fields.MonitoringField;

public class MultiCountField
extends MonitoringField {
    private MultiCountField(String owner, String Identifier) {
        super(owner, Identifier);
    }

    private MultiCountField(String owner, String Identifier, String name) {
        super(owner, Identifier, name);
    }

    static MultiCountField define(String owner, String identifier, String name) {
        return new MultiCountField(owner, identifier, name);
    }

    public static MultiCountField define(String owner, String identifier) {
        return new MultiCountField(owner, identifier);
    }
}

