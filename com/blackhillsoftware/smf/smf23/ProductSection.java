/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf23;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class ProductSection
extends SmfData {
    private ProductSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int smf23tid() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public String smf23rvn() {
        return Util.ConvertEbcdic(this.data, 2, 2);
    }

    public String smf23pnm() {
        return Util.ConvertEbcdic(this.data, 4, 8);
    }

    public static ProductSection create(byte[] Data2, int offset, int length) {
        return new ProductSection(Data2, offset, length);
    }

    static enum Field {
        smf23tid(0, 2),
        smf23rvn(2, 2),
        smf23pnm(4, 8);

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

