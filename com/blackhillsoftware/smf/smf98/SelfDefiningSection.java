/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf98;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class SelfDefiningSection
extends SmfData {
    private SelfDefiningSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int smf98iof() {
        return Util.ConvertSignedBinary4(this.data, 0);
    }

    public int smf98iln() {
        return Util.ConvertUnsignedBinary2(this.data, 4);
    }

    public int smf98ion() {
        return Util.ConvertUnsignedBinary2(this.data, 6);
    }

    public int smf98csof() {
        return Util.ConvertSignedBinary4(this.data, 8);
    }

    public int smf98csln() {
        return Util.ConvertUnsignedBinary2(this.data, 12);
    }

    public int smf98cson() {
        return Util.ConvertUnsignedBinary2(this.data, 14);
    }

    public int smf98dof() {
        return Util.ConvertSignedBinary4(this.data, 16);
    }

    public int smf98dln() {
        return Util.ConvertUnsignedBinary2(this.data, 20);
    }

    public int smf98don() {
        return Util.ConvertUnsignedBinary2(this.data, 22);
    }

    public static SelfDefiningSection create(byte[] Data2, int offset, int length) {
        return new SelfDefiningSection(Data2, offset, length);
    }

    static enum Field {
        smf98iof(0, 4),
        smf98iln(4, 2),
        smf98ion(6, 2),
        smf98csof(8, 4),
        smf98csln(12, 2),
        smf98cson(14, 2),
        smf98dof(16, 4),
        smf98dln(20, 2),
        smf98don(22, 2);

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

