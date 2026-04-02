/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class Subtype9Header
extends SmfData {
    public static final int SMF42L9 = 16;
    public static final int SMF42S9_LEN = 16;

    private Subtype9Header(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int smf42abo() {
        return Util.ConvertSignedBinary4(this.data, 0);
    }

    public int smf42abl() {
        return Util.ConvertUnsignedBinary2(this.data, 4);
    }

    public int smf42abn() {
        return Util.ConvertUnsignedBinary2(this.data, 6);
    }

    public int smf42smo() {
        return Util.ConvertSignedBinary4(this.data, 8);
    }

    public int smf42sml() {
        return Util.ConvertUnsignedBinary2(this.data, 12);
    }

    public int smf42smn() {
        return Util.ConvertUnsignedBinary2(this.data, 14);
    }

    public static Subtype9Header create(byte[] Data2, int offset, int length) {
        return new Subtype9Header(Data2, offset, length);
    }

    static enum Field {
        smf42abo(0, 4),
        smf42abl(4, 2),
        smf42abn(6, 2),
        smf42smo(8, 4),
        smf42sml(12, 2),
        smf42smn(14, 2);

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

