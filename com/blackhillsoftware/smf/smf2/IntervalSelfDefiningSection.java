/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf2;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class IntervalSelfDefiningSection
extends SmfData {
    private IntervalSelfDefiningSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int smf2isdsLen() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    static int smf2isdsLen(byte[] data, int isdsOffset) {
        return Util.ConvertUnsignedBinary2(data, isdsOffset + 0);
    }

    public int smf2isdsASignOffset() {
        return Util.ConvertSignedBinary4(this.data, 4);
    }

    public int smf2isdsASignLen() {
        return Util.ConvertUnsignedBinary2(this.data, 8);
    }

    public int smf2isdsASignNum() {
        return Util.ConvertUnsignedBinary2(this.data, 10);
    }

    public static IntervalSelfDefiningSection create(byte[] Data2, int offset, int length) {
        return new IntervalSelfDefiningSection(Data2, offset, length);
    }

    static enum Field {
        smf2isdslen(0, 2),
        smf2isdsasignoffset(4, 4),
        smf2isdsasignlen(8, 2),
        smf2isdsasignnum(10, 2);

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

