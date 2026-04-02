/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class Subtype10Header
extends SmfData {
    public static final int SMF42LA = 8;
    public static final int SMF42SA_LEN = 8;

    private Subtype10Header(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int smf42vsf() {
        return Util.ConvertSignedBinary4(this.data, 0);
    }

    public int smf42vsl() {
        return Util.ConvertUnsignedBinary2(this.data, 4);
    }

    public int smf42vsn() {
        return Util.ConvertUnsignedBinary2(this.data, 6);
    }

    public static Subtype10Header create(byte[] Data2, int offset, int length) {
        return new Subtype10Header(Data2, offset, length);
    }

    static enum Field {
        smf42vsf(0, 4),
        smf42vsl(4, 2),
        smf42vsn(6, 2);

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

