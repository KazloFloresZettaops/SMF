/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics.cics420;

import com.blackhillsoftware.smf.SmfData;

public final class Dsgtcbmd
extends SmfData {
    private Dsgtcbmd(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public static Dsgtcbmd create(byte[] Data2, int offset, int length) {
        return new Dsgtcbmd(Data2, offset, length);
    }

    static enum Field {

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

