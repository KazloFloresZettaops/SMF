/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class Subtype11Header
extends SmfData {
    public static final int SMF42LB = 8;
    public static final int SMF42SB_LEN = 8;

    private Subtype11Header(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int smf42xro() {
        return Util.ConvertSignedBinary4(this.data, 0);
    }

    public int smf42xrl() {
        return Util.ConvertUnsignedBinary2(this.data, 4);
    }

    public int smf42xrn() {
        return Util.ConvertUnsignedBinary2(this.data, 6);
    }

    public static Subtype11Header create(byte[] Data2, int offset, int length) {
        return new Subtype11Header(Data2, offset, length);
    }

    static enum Field {
        smf42xro(0, 4),
        smf42xrl(4, 2),
        smf42xrn(6, 2);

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

