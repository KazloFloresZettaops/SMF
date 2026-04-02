/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.db2.section;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.db2.SmfDb2Record;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;

public final class Qw02255
extends SmfData {
    private Qw02255(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        super(Data2, offset, length);
    }

    public long qw0225al() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public long qw0225as() {
        return Util.ConvertUnsignedBinary4(this.data, 4);
    }

    public long qw0225alg() {
        return Util.ConvertUnsignedBinary8(this.data, 8);
    }

    public BigInteger qw0225algAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 8);
    }

    public long qw0225asg() {
        return Util.ConvertUnsignedBinary8(this.data, 16);
    }

    public BigInteger qw0225asgAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 16);
    }

    public long qw0225bb() {
        return Util.ConvertUnsignedBinary8(this.data, 24);
    }

    public BigInteger qw0225bbAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 24);
    }

    public long qw0225rp() {
        return Util.ConvertUnsignedBinary8(this.data, 32);
    }

    public BigInteger qw0225rpAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 32);
    }

    public long qw0225cd() {
        return Util.ConvertUnsignedBinary8(this.data, 40);
    }

    public BigInteger qw0225cdAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 40);
    }

    public long qw0225ar() {
        return Util.ConvertUnsignedBinary8(this.data, 48);
    }

    public BigInteger qw0225arAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 48);
    }

    public static Qw02255 create(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        return new Qw02255(Data2, offset, length, parent);
    }

    static enum Field {
        qw0225al(0, 4),
        qw0225as(4, 4),
        qw0225alg(8, 8),
        qw0225asg(16, 8),
        qw0225bb(24, 8),
        qw0225rp(32, 8),
        qw0225cd(40, 8),
        qw0225ar(48, 8);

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

