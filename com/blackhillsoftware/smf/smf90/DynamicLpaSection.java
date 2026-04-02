/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf90;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import com.blackhillsoftware.smf.security.Token;
import com.blackhillsoftware.smf.smf90.DynamicLpaAction;
import java.math.BigInteger;
import java.time.ZonedDateTime;

public final class DynamicLpaSection
extends SmfData {
    private DynamicLpaSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public DynamicLpaAction smf90t31addOrDelete() {
        int value = Util.ConvertUnsignedBinary1(this.data, 0);
        return DynamicLpaAction.from(value);
    }

    public int smf90t31addOrDeleteRawValue() {
        return Util.ConvertUnsignedBinary1(this.data, 0);
    }

    public int smf90t31numMods() {
        return Util.ConvertUnsignedBinary2(this.data, 4);
    }

    public int smf90t31modOffset() {
        return Util.ConvertUnsignedBinary2(this.data, 6);
    }

    public long smf90t31numModsRemaining() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public String smf90t31requestor() {
        return Util.ConvertEbcdic(this.data, 12, 16);
    }

    public ZonedDateTime smf90t31timestamp() {
        return Util.Binary8xStckTime(this.data, 28);
    }

    public BigInteger smf90t31timestampRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 28);
    }

    public long smf90t31consid() {
        return Util.ConvertUnsignedBinary4(this.data, 36);
    }

    public Token smf90t31utoken() {
        return Token.create(this.data, 40, 80);
    }

    public String smf90t31utokenUserid() {
        return Util.ConvertEbcdic(this.data, 104, 8);
    }

    public String smf90t31consName() {
        return Util.ConvertEbcdic(this.data, 120, 8);
    }

    public static DynamicLpaSection create(byte[] Data2, int offset, int length) {
        return new DynamicLpaSection(Data2, offset, length);
    }

    static enum Field {
        smf90t31addOrDelete(0, 1),
        smf90t31numMods(4, 2),
        smf90t31modOffset(6, 2),
        smf90t31numModsRemaining(8, 4),
        smf90t31requestor(12, 16),
        smf90t31timestamp(28, 8),
        smf90t31consid(36, 4),
        smf90t31utoken(40, 80),
        smf90t31utokenUserid(104, 8),
        smf90t31consName(120, 8);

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

