/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.db2.section;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class QwhceuidD
extends SmfData {
    private QwhceuidD(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int qwhceuidLen() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public String qwhceuidVar() {
        if (this.data.length >= 2 + this.qwhceuidLen()) {
            return Util.ConvertEbcdic(this.data, 2, this.qwhceuidLen());
        }
        return null;
    }

    public static QwhceuidD create(byte[] Data2, int offset, int length) {
        return new QwhceuidD(Data2, offset, length);
    }

    static enum Field {
        qwhceuidLen(0, 2),
        qwhceuidVar(2, 0);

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

