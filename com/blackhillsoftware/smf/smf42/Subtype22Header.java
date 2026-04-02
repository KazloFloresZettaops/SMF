/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class Subtype22Header
extends SmfData {
    public static final int SMF4222LEN = 16;

    private Subtype22Header(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int smf4222aud() {
        return Util.ConvertSignedBinary4(this.data, 0);
    }

    public int smf4222lad() {
        return Util.ConvertUnsignedBinary2(this.data, 4);
    }

    public int smf4222nad() {
        return Util.ConvertUnsignedBinary2(this.data, 6);
    }

    public int smf4222rec() {
        return Util.ConvertSignedBinary4(this.data, 8);
    }

    public int smf4222lrc() {
        return Util.ConvertUnsignedBinary2(this.data, 12);
    }

    public int smf4222nrc() {
        return Util.ConvertUnsignedBinary2(this.data, 14);
    }

    public String smf4222end() {
        return Util.ConvertEbcdic(this.data, 16, 1);
    }

    public static Subtype22Header create(byte[] Data2, int offset, int length) {
        return new Subtype22Header(Data2, offset, length);
    }

    static enum Field {
        smf4222aud(0, 4),
        smf4222lad(4, 2),
        smf4222nad(6, 2),
        smf4222rec(8, 4),
        smf4222lrc(12, 2),
        smf4222nrc(14, 2),
        smf4222end(16, 1);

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

