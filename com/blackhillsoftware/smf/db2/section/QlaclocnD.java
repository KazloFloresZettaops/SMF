/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.db2.section;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class QlaclocnD
extends SmfData {
    boolean utf8;

    private QlaclocnD(byte[] Data2, int offset, int length, boolean isUtf8) {
        super(Data2, offset, length);
        this.utf8 = isUtf8;
    }

    public int qlaclocnLen() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public String qlaclocnVar() {
        return Util.ConvertEbcdicOrUtf8(this.data, 2, 128, this.utf8);
    }

    public static QlaclocnD create(byte[] Data2, int offset, int length, boolean isUtf8) {
        return new QlaclocnD(Data2, offset, length, isUtf8);
    }

    static enum Field {
        qlaclocnLen(0, 2),
        qlaclocnVar(2, 128);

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

