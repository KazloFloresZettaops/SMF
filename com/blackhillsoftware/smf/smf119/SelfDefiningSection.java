/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf119;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class SelfDefiningSection
extends SmfData {
    public static final int SMF119SDLN = 20;

    private SelfDefiningSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int smf119sdTrn() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public int smf119idoff() {
        return Util.ConvertSignedBinary4(this.data, 4);
    }

    public int smf119idlen() {
        return Util.ConvertUnsignedBinary2(this.data, 8);
    }

    public int smf119idnum() {
        return Util.ConvertUnsignedBinary2(this.data, 10);
    }

    public int smf119s1off() {
        return Util.ConvertSignedBinary4(this.data, 12);
    }

    public int smf119s1len() {
        return Util.ConvertUnsignedBinary2(this.data, 16);
    }

    public int smf119s1num() {
        return Util.ConvertUnsignedBinary2(this.data, 18);
    }

    public static SelfDefiningSection create(byte[] Data2, int offset, int length) {
        return new SelfDefiningSection(Data2, offset, length);
    }

    static enum Field {
        smf119sdTrn(0, 2),
        smf119idoff(4, 4),
        smf119idlen(8, 2),
        smf119idnum(10, 2),
        smf119s1off(12, 4),
        smf119s1len(16, 2),
        smf119s1num(18, 2);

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

