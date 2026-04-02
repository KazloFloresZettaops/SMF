/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class Subtype6Header
extends SmfData {
    public static final int SMF42L6 = 8;
    public static final int SMF42LN = 36;
    public static final int SMF42S6_LEN = 8;

    private Subtype6Header(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int smf42jho() {
        return Util.ConvertSignedBinary4(this.data, 0);
    }

    public int smf42jhl() {
        return Util.ConvertUnsignedBinary2(this.data, 4);
    }

    public int smf42jhn() {
        return Util.ConvertUnsignedBinary2(this.data, 6);
    }

    public static Subtype6Header create(byte[] Data2, int offset, int length) {
        return new Subtype6Header(Data2, offset, length);
    }

    static enum Field {
        smf42jho(0, 4),
        smf42jhl(4, 2),
        smf42jhn(6, 2);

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

