/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.internal;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class DebDasd
extends SmfData {
    private DebDasd(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public long debucbad() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public int debdvmod() {
        return Util.ConvertUnsignedBinary1(this.data, 0);
    }

    public int debucba() {
        return Util.ConvertUnsignedBinary3(this.data, 1);
    }

    public int debbinum() {
        return Util.ConvertUnsignedBinary2(this.data, 4);
    }

    public int debdvmod31() {
        return Util.ConvertUnsignedBinary1(this.data, 4);
    }

    public int debnmtrkhi() {
        return Util.ConvertUnsignedBinary1(this.data, 5);
    }

    public int debstrcc() {
        return Util.ConvertUnsignedBinary2(this.data, 6);
    }

    public int debstrhh() {
        return Util.ConvertUnsignedBinary2(this.data, 8);
    }

    public int debendcc() {
        return Util.ConvertUnsignedBinary2(this.data, 10);
    }

    public int debendhh() {
        return Util.ConvertUnsignedBinary2(this.data, 12);
    }

    public int debnmtrk() {
        return Util.ConvertUnsignedBinary2(this.data, 14);
    }

    public static DebDasd create(byte[] Data2, int offset, int length) {
        return new DebDasd(Data2, offset, length);
    }

    static enum Field {
        debucbad(0, 4),
        debdvmod(0, 1),
        debucba(1, 3),
        debbinum(4, 2),
        debdvmod31(4, 1),
        debnmtrkhi(5, 1),
        debstrcc(6, 2),
        debstrhh(8, 2),
        debendcc(10, 2),
        debendhh(12, 2),
        debnmtrk(14, 2);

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

