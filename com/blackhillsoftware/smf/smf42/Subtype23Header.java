/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class Subtype23Header
extends SmfData {
    public static final int SMF4223LEN = 8;

    private Subtype23Header(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int smf4223sec() {
        return Util.ConvertSignedBinary4(this.data, 0);
    }

    public int smf4223lsc() {
        return Util.ConvertUnsignedBinary2(this.data, 4);
    }

    public int smf4223nsc() {
        return Util.ConvertUnsignedBinary2(this.data, 6);
    }

    public String smf4223end() {
        return Util.ConvertEbcdic(this.data, 8, 1);
    }

    public static Subtype23Header create(byte[] Data2, int offset, int length) {
        return new Subtype23Header(Data2, offset, length);
    }

    static enum Field {
        smf4223sec(0, 4),
        smf4223lsc(4, 2),
        smf4223nsc(6, 2),
        smf4223end(8, 1);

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

