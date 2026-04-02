/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf90;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import com.blackhillsoftware.smf.security.Token;
import java.math.BigInteger;
import java.time.ZonedDateTime;

public final class LinklstActivationSection
extends SmfData {
    private LinklstActivationSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int smf90t29lnklstSeq() {
        return Util.ConvertSignedBinary4(this.data, 0);
    }

    public String smf90t29lnklstName() {
        return Util.ConvertEbcdic(this.data, 4, 16);
    }

    public ZonedDateTime smf90t29timestamp() {
        return Util.Binary8xStckTime(this.data, 20);
    }

    public BigInteger smf90t29timestampRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 20);
    }

    public long smf90t29consid() {
        return Util.ConvertUnsignedBinary4(this.data, 28);
    }

    public Token smf90t29utoken() {
        return Token.create(this.data, 32, 80);
    }

    public String smf90t29utokenUserid() {
        return Util.ConvertEbcdic(this.data, 96, 8);
    }

    public String smf90t29consName() {
        return Util.ConvertEbcdic(this.data, 112, 8);
    }

    public static LinklstActivationSection create(byte[] Data2, int offset, int length) {
        return new LinklstActivationSection(Data2, offset, length);
    }

    static enum Field {
        smf90t29lnklstSeq(0, 4),
        smf90t29lnklstName(4, 16),
        smf90t29timestamp(20, 8),
        smf90t29consid(28, 4),
        smf90t29utoken(32, 80),
        smf90t29utokenUserid(96, 8),
        smf90t29consName(112, 8);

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

