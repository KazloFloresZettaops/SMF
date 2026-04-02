/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.db2.section;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.db2.SmfDb2Record;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;

public final class Qvas
extends SmfData {
    public static final int QVASEND = 88;

    private Qvas(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        super(Data2, offset, length);
    }

    public long qvassusp() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public long qvasxsus() {
        return Util.ConvertUnsignedBinary4(this.data, 4);
    }

    public long qvasxsut() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public long qvasxaus() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public long qvasxaut() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public long qvasxsrs() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public long qvasxsrt() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public long qvasadur() {
        return Util.ConvertUnsignedBinary4(this.data, 28);
    }

    public long qvasaddl() {
        return Util.ConvertUnsignedBinary4(this.data, 32);
    }

    public long qvasadir() {
        return Util.ConvertUnsignedBinary4(this.data, 36);
    }

    public long qvascbos() {
        return Util.ConvertUnsignedBinary4(this.data, 40);
    }

    public long qvascbof() {
        return Util.ConvertUnsignedBinary4(this.data, 44);
    }

    public long qvasmbos() {
        return Util.ConvertUnsignedBinary4(this.data, 48);
    }

    public long qvasmbof() {
        return Util.ConvertUnsignedBinary4(this.data, 52);
    }

    public long qvasbrpt() {
        return Util.ConvertUnsignedBinary8(this.data, 56);
    }

    public BigInteger qvasbrptAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 56);
    }

    public long qvasbrp() {
        return Util.ConvertUnsignedBinary8(this.data, 64);
    }

    public BigInteger qvasbrpAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 64);
    }

    public long qvasaceb() {
        return Util.ConvertUnsignedBinary8(this.data, 72);
    }

    public BigInteger qvasacebAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 72);
    }

    public long qvasacef() {
        return Util.ConvertUnsignedBinary8(this.data, 80);
    }

    public BigInteger qvasacefAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 80);
    }

    public static Qvas create(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        return new Qvas(Data2, offset, length, parent);
    }

    static enum Field {
        qvassusp(0, 4),
        qvasxsus(4, 4),
        qvasxsut(8, 4),
        qvasxaus(12, 4),
        qvasxaut(16, 4),
        qvasxsrs(20, 4),
        qvasxsrt(24, 4),
        qvasadur(28, 4),
        qvasaddl(32, 4),
        qvasadir(36, 4),
        qvascbos(40, 4),
        qvascbof(44, 4),
        qvasmbos(48, 4),
        qvasmbof(52, 4),
        qvasbrpt(56, 8),
        qvasbrp(64, 8),
        qvasaceb(72, 8),
        qvasacef(80, 8);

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

