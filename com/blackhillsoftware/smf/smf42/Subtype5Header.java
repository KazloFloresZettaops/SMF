/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class Subtype5Header
extends SmfData {
    public static final int SMF42L5 = 16;
    public static final int SMF42S5_LEN = 16;

    private Subtype5Header(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int smf42sro() {
        return Util.ConvertSignedBinary4(this.data, 0);
    }

    public int smf42srl() {
        return Util.ConvertUnsignedBinary2(this.data, 4);
    }

    public int smf42srn() {
        return Util.ConvertUnsignedBinary2(this.data, 6);
    }

    public int smf42vho() {
        return Util.ConvertSignedBinary4(this.data, 8);
    }

    public int smf42vhl() {
        return Util.ConvertUnsignedBinary2(this.data, 12);
    }

    public int smf42vhn() {
        return Util.ConvertUnsignedBinary2(this.data, 14);
    }

    public static Subtype5Header create(byte[] Data2, int offset, int length) {
        return new Subtype5Header(Data2, offset, length);
    }

    static enum Field {
        smf42sro(0, 4),
        smf42srl(4, 2),
        smf42srn(6, 2),
        smf42vho(8, 4),
        smf42vhl(12, 2),
        smf42vhn(14, 2);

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

