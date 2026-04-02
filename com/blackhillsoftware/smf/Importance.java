/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf;

public enum Importance {
    DISCRETIONARY("Discretionary"),
    I5("5"),
    I4("4"),
    I3("3"),
    I2("2"),
    I1("1"),
    SYSTEM("System");

    private transient String string;

    private Importance(String name) {
        this.string = name;
    }

    public String toString() {
        return this.string;
    }
}

