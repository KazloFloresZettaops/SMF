/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf90;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class SmfInfoHeader
extends SmfData {
    public static final int SMF90LT5 = 32;

    private SmfInfoHeader(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int smf90osm() {
        return Util.ConvertSignedBinary4(this.data, 0);
    }

    public int smf90lsm() {
        return Util.ConvertUnsignedBinary2(this.data, 4);
    }

    public int smf90nsm() {
        return Util.ConvertUnsignedBinary2(this.data, 6);
    }

    public int smf90oda() {
        return Util.ConvertSignedBinary4(this.data, 8);
    }

    public int smf90lda() {
        return Util.ConvertUnsignedBinary2(this.data, 12);
    }

    public int smf90nda() {
        return Util.ConvertUnsignedBinary2(this.data, 14);
    }

    public int smf90owk() {
        return Util.ConvertSignedBinary4(this.data, 16);
    }

    public int smf90lwk() {
        return Util.ConvertUnsignedBinary2(this.data, 20);
    }

    public int smf90nwk() {
        return Util.ConvertUnsignedBinary2(this.data, 22);
    }

    public int smf90oot() {
        return Util.ConvertSignedBinary4(this.data, 24);
    }

    public int smf90lot() {
        return Util.ConvertUnsignedBinary2(this.data, 28);
    }

    public int smf90not() {
        return Util.ConvertUnsignedBinary2(this.data, 30);
    }

    public static SmfInfoHeader create(byte[] Data2, int offset, int length) {
        return new SmfInfoHeader(Data2, offset, length);
    }

    static enum Field {
        smf90osm(0, 4),
        smf90lsm(4, 2),
        smf90nsm(6, 2),
        smf90oda(8, 4),
        smf90lda(12, 2),
        smf90nda(14, 2),
        smf90owk(16, 4),
        smf90lwk(20, 2),
        smf90nwk(22, 2),
        smf90oot(24, 4),
        smf90lot(28, 2),
        smf90not(30, 2);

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

