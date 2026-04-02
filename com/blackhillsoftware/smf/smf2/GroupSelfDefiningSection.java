/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf2;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class GroupSelfDefiningSection
extends SmfData {
    private GroupSelfDefiningSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int smf2gsdsLen() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    static int smf2gsdsLen(byte[] data, int gsdsOffset) {
        return Util.ConvertUnsignedBinary2(data, gsdsOffset + 0);
    }

    public int smf2gsdsASignOffset() {
        return Util.ConvertSignedBinary4(this.data, 4);
    }

    public int smf2gsdsASignLen() {
        return Util.ConvertUnsignedBinary2(this.data, 8);
    }

    public int smf2gsdsASignNum() {
        return Util.ConvertUnsignedBinary2(this.data, 10);
    }

    public static GroupSelfDefiningSection create(byte[] Data2, int offset, int length) {
        return new GroupSelfDefiningSection(Data2, offset, length);
    }

    static enum Field {
        smf2gsdslen(0, 2),
        smf2gsdsasignoffset(4, 4),
        smf2gsdsasignlen(8, 2),
        smf2gsdsasignnum(10, 2);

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

