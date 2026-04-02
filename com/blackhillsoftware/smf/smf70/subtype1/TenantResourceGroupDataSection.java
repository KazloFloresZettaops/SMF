/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf70.subtype1;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;

public final class TenantResourceGroupDataSection
extends SmfData {
    private TenantResourceGroupDataSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public String smf70TrgName() {
        return Util.ConvertEbcdic(this.data, 0, 8);
    }

    public String smf70TrgDesc() {
        return Util.ConvertEbcdic(this.data, 8, 32);
    }

    public String smf70TrgTntid() {
        return Util.ConvertEbcdic(this.data, 40, 8);
    }

    public String smf70TrgTntname() {
        return Util.ConvertEbcdic(this.data, 48, 32);
    }

    public String smf70TrgSbid() {
        return Util.ConvertEbcdic(this.data, 80, 64);
    }

    public long smf70TrgSucp() {
        return Util.ConvertUnsignedBinary8(this.data, 144);
    }

    public BigInteger smf70TrgSucpAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 144);
    }

    public long smf70TrgSuifa() {
        return Util.ConvertUnsignedBinary8(this.data, 152);
    }

    public BigInteger smf70TrgSuifaAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 152);
    }

    public long smf70TrgSusup() {
        return Util.ConvertUnsignedBinary8(this.data, 160);
    }

    public BigInteger smf70TrgSusupAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 160);
    }

    public long smf70TrgLac() {
        return Util.ConvertUnsignedBinary8(this.data, 168);
    }

    public BigInteger smf70TrgLacAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 168);
    }

    public long smf70TrgMem() {
        return Util.ConvertUnsignedBinary8(this.data, 180);
    }

    public BigInteger smf70TrgMemAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 180);
    }

    public static TenantResourceGroupDataSection create(byte[] Data2, int offset, int length) {
        return new TenantResourceGroupDataSection(Data2, offset, length);
    }

    static enum Field {
        smf70TrgName(0, 8),
        smf70TrgDesc(8, 32),
        smf70TrgTntid(40, 8),
        smf70TrgTntname(48, 32),
        smf70TrgSbid(80, 64),
        smf70TrgSucp(144, 8),
        smf70TrgSuifa(152, 8),
        smf70TrgSusup(160, 8),
        smf70TrgLac(168, 8),
        smf70TrgMem(180, 8);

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

