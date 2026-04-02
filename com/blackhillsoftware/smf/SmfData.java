/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf;

import com.blackhillsoftware.smf.Data;
import com.blackhillsoftware.smf.internal.CreateSection;
import com.blackhillsoftware.smf.internal.Triplet;

public class SmfData
extends Data {
    public SmfData(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public SmfData(byte[] Data2) {
        super(Data2);
    }

    public <T> T createSection(byte[] data, int offset, int length, CreateSection<T> builder) {
        return builder.createSection(data, offset, length);
    }

    public Triplet getTriplet(int offset) {
        return Triplet.get422Triplet(this.data, offset);
    }
}

