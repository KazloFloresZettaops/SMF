/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42.subtype20;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class StowInitialize
extends SmfData {
    private StowInitialize(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public String smf42kjb() {
        return Util.ConvertEbcdic(this.data, 0, 8);
    }

    public String smf42kst() {
        return Util.ConvertEbcdic(this.data, 8, 8);
    }

    public String smf42kpr() {
        return Util.ConvertEbcdic(this.data, 16, 8);
    }

    public String smf42kds() {
        return Util.ConvertEbcdic(this.data, 24, 44);
    }

    public String smf42kvs() {
        return Util.ConvertEbcdic(this.data, 68, 6);
    }

    public static StowInitialize create(byte[] Data2, int offset, int length) {
        return new StowInitialize(Data2, offset, length);
    }

    static enum Field {
        smf42kjb(0, 8),
        smf42kst(8, 8),
        smf42kpr(16, 8),
        smf42kds(24, 44),
        smf42kvs(68, 6);

        private final int offset;
        private final int length;

        private Field(int offset, int length) {
            this.offset = offset;
            this.length = length;
        }

        private Field() {
            this.offset = 0;
            this.length = 0;
        }

        int offset() {
            return this.offset;
        }

        int length() {
            return this.length;
        }
    }
}

