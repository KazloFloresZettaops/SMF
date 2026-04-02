/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.db2.section;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.db2.SmfDb2Record;
import com.blackhillsoftware.smf.internal.Util;

public final class Qwda
extends SmfData {
    private Qwda(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        super(Data2, offset, length);
    }

    public String qwdaxcqo() {
        return Util.ConvertEbcdic(this.data, 0, 8);
    }

    public static Qwda create(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        return new Qwda(Data2, offset, length, parent);
    }

    static enum Field {
        qwdaxcqo(0, 8);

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

