/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.internal;

import com.blackhillsoftware.smf.internal.Util;

public class Triplet {
    public static final Triplet ZEROS = new Triplet(0, 0, 0);
    public static final int LENGTH_422 = 8;
    private final int offset;
    private final int length;
    private final int count;

    public Triplet(int offset, int length, int count) {
        this.offset = offset;
        this.length = length;
        this.count = count;
    }

    public int getOffset() {
        return this.offset;
    }

    public int getLength() {
        return this.length;
    }

    public int getCount() {
        return this.count;
    }

    public static Triplet get422Triplet(byte[] data, int offset) {
        if (data.length <= offset) {
            return ZEROS;
        }
        return new Triplet(Util.ConvertSignedBinary4(data, offset), Util.ConvertUnsignedBinary2(data, offset + 4), Util.ConvertUnsignedBinary2(data, offset + 4 + 2));
    }
}

