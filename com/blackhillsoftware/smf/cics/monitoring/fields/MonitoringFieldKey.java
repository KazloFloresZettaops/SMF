/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.monitoring.fields;

import com.blackhillsoftware.smf.cics.monitoring.fields.MonitoringField;
import java.util.Objects;

class MonitoringFieldKey {
    private String owner;
    private String identifier;

    MonitoringFieldKey(String owner, String identifier) {
        this.owner = owner;
        this.identifier = identifier;
    }

    MonitoringFieldKey(MonitoringField field) {
        this.owner = field.getOwner();
        this.identifier = field.getIdentifier();
    }

    public String getOwner() {
        return this.owner;
    }

    public String getIdentifier() {
        return this.identifier;
    }

    public int hashCode() {
        return Objects.hash(this.identifier, this.owner);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (this.getClass() != obj.getClass()) {
            return false;
        }
        MonitoringFieldKey other = (MonitoringFieldKey)obj;
        return Objects.equals(this.identifier, other.identifier) && Objects.equals(this.owner, other.owner);
    }
}

