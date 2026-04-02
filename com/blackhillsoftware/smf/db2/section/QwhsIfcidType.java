/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.db2.section;

import com.blackhillsoftware.smf.SmfData;

public final class QwhsIfcidType
extends SmfData {
    public static final int QWHS0000 = 0;
    public static final int QWHS0001 = 1;
    public static final int QWHS0002 = 2;
    public static final int QWHS0003 = 3;

    private QwhsIfcidType(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public static QwhsIfcidType create(byte[] Data2, int offset, int length) {
        return new QwhsIfcidType(Data2, offset, length);
    }

    static enum Field {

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

