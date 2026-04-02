/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf92;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;

public final class SubcomponentStorageUsageEntry
extends SmfData {
    private SubcomponentStorageUsageEntry(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public long smf92hcta() {
        return Util.ConvertUnsignedBinary8(this.data, 0);
    }

    public BigInteger smf92hctaAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 0);
    }

    public long smf92hctb() {
        return Util.ConvertUnsignedBinary8(this.data, 8);
    }

    public BigInteger smf92hctbAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 8);
    }

    public long smf92hcpa() {
        return Util.ConvertUnsignedBinary8(this.data, 16);
    }

    public BigInteger smf92hcpaAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 16);
    }

    public long smf92hcpb() {
        return Util.ConvertUnsignedBinary8(this.data, 24);
    }

    public BigInteger smf92hcpbAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 24);
    }

    public long smf92hcaa() {
        return Util.ConvertUnsignedBinary8(this.data, 32);
    }

    public BigInteger smf92hcaaAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 32);
    }

    public long smf92hcab() {
        return Util.ConvertUnsignedBinary8(this.data, 40);
    }

    public BigInteger smf92hcabAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 40);
    }

    public long smf92hcfa() {
        return Util.ConvertUnsignedBinary8(this.data, 48);
    }

    public BigInteger smf92hcfaAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 48);
    }

    public long smf92hcfb() {
        return Util.ConvertUnsignedBinary8(this.data, 56);
    }

    public BigInteger smf92hcfbAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 56);
    }

    public String smf92hcds() {
        return Util.ConvertEbcdic(this.data, 64, 84);
    }

    public static SubcomponentStorageUsageEntry create(byte[] Data2, int offset, int length) {
        return new SubcomponentStorageUsageEntry(Data2, offset, length);
    }

    static enum Field {
        smf92hcta(0, 8),
        smf92hctb(8, 8),
        smf92hcpa(16, 8),
        smf92hcpb(24, 8),
        smf92hcaa(32, 8),
        smf92hcab(40, 8),
        smf92hcfa(48, 8),
        smf92hcfb(56, 8),
        smf92hcds(64, 84);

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

