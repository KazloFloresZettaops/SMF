/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.db2.section;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.db2.SmfDb2Record;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;

public final class Qwos
extends SmfData {
    public static final int QWOSEND = 76;

    private Qwos(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        super(Data2, offset, length);
    }

    public long qwoslncp() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public long qwoslpru() {
        return Util.ConvertUnsignedBinary4(this.data, 4);
    }

    public long qwosdb2u() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public long qwosmstu() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public long qwosdbmu() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public long qwoslpir() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public long qwosdpir() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public long qwoslrst() {
        return Util.ConvertUnsignedBinary4(this.data, 28);
    }

    public long qwoslrsf() {
        return Util.ConvertUnsignedBinary4(this.data, 32);
    }

    public long qwosdrsu() {
        return Util.ConvertUnsignedBinary4(this.data, 36);
    }

    public long qwoslvst() {
        return Util.ConvertUnsignedBinary4(this.data, 40);
    }

    public long qwoslvsf() {
        return Util.ConvertUnsignedBinary4(this.data, 44);
    }

    public long qwosdvsu() {
        return Util.ConvertUnsignedBinary4(this.data, 48);
    }

    public long qwosluic() {
        return Util.ConvertUnsignedBinary4(this.data, 52);
    }

    public int qwosflg() {
        return Util.ConvertUnsignedBinary1(this.data, 56);
    }

    public int qwosflg1() {
        return Util.ConvertUnsignedBinary1(this.data, 57);
    }

    public long qwosrcde() {
        return Util.ConvertUnsignedBinary4(this.data, 60);
    }

    public long qwosrsnc() {
        return Util.ConvertUnsignedBinary4(this.data, 64);
    }

    public long qwosreal() {
        return Util.ConvertUnsignedBinary8(this.data, 68);
    }

    public BigInteger qwosrealAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 68);
    }

    public static Qwos create(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        return new Qwos(Data2, offset, length, parent);
    }

    static enum Field {
        qwoslncp(0, 4),
        qwoslpru(4, 4),
        qwosdb2u(8, 4),
        qwosmstu(12, 4),
        qwosdbmu(16, 4),
        qwoslpir(20, 4),
        qwosdpir(24, 4),
        qwoslrst(28, 4),
        qwoslrsf(32, 4),
        qwosdrsu(36, 4),
        qwoslvst(40, 4),
        qwoslvsf(44, 4),
        qwosdvsu(48, 4),
        qwosluic(52, 4),
        qwosflg(56, 1),
        qwosflg1(57, 1),
        qwosrcde(60, 4),
        qwosrsnc(64, 4),
        qwosreal(68, 8);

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

