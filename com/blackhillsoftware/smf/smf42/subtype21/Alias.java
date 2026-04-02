/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42.subtype21;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class Alias
extends SmfData {
    private Alias(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int smf42lal() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public String smf42lan() {
        if (this.data.length >= 2 + this.smf42lal()) {
            return Util.ConvertEbcdic(this.data, 2, this.smf42lal());
        }
        return null;
    }

    public static Alias create(byte[] Data2, int offset, int length) {
        return new Alias(Data2, offset, length);
    }

    static enum Field {
        smf42lal(0, 2),
        smf42lan(2, 0);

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

