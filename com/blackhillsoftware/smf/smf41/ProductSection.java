/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf41;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class ProductSection
extends SmfData {
    private ProductSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public String smf41pl() {
        return Util.ConvertEbcdic(this.data, 0, 8);
    }

    public String smf41pn() {
        return Util.ConvertEbcdic(this.data, 8, 16);
    }

    public static ProductSection create(byte[] Data2, int offset, int length) {
        return new ProductSection(Data2, offset, length);
    }

    static enum Field {
        smf41pl(0, 8),
        smf41pn(8, 16);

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

