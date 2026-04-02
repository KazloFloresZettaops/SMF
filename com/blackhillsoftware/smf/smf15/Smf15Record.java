/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf15;

import com.blackhillsoftware.smf.SmfRecord;
import com.blackhillsoftware.smf.smf14.Smf14Record;

public final class Smf15Record
extends Smf14Record {
    public Smf15Record(byte[] data) {
        super(data);
        this.checkType();
    }

    public Smf15Record(SmfRecord record) {
        super(record);
        this.checkType();
    }

    public static Smf15Record from(SmfRecord record) {
        return new Smf15Record(record);
    }

    public static Smf15Record from(byte[] data) {
        return new Smf15Record(data);
    }
}

