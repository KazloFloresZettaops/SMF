/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.db2.section;

import com.blackhillsoftware.smf.SmfData;

public final class QwhcConnectionType
extends SmfData {
    public static final int QWHCTSO = 1;
    public static final int QWHCDB2C = 2;
    public static final int QWHCDLIB = 3;
    public static final int QWHCCICS = 4;
    public static final int QWHCIMSB = 5;
    public static final int QWHCIMSM = 6;
    public static final int QWHCDUW = 7;
    public static final int QWHCRUW = 8;
    public static final int QWHCICTL = 9;
    public static final int QWHCTBMP = 10;
    public static final int QWHCUTIL = 11;
    public static final int QWHCTRRS = 12;

    private QwhcConnectionType(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public static QwhcConnectionType create(byte[] Data2, int offset, int length) {
        return new QwhcConnectionType(Data2, offset, length);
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

