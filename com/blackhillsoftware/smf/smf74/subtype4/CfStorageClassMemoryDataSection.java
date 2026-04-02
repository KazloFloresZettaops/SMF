/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf74.subtype4;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;
import java.time.Duration;

public final class CfStorageClassMemoryDataSection
extends SmfData {
    private CfStorageClassMemoryDataSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public long r744msma() {
        return Util.ConvertUnsignedBinary8(this.data, 0);
    }

    public BigInteger r744msmaAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 0);
    }

    public int r744malg() {
        return Util.ConvertUnsignedBinary1(this.data, 8);
    }

    public long r744mfau() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public long r744miua() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public long r744mius() {
        return Util.ConvertUnsignedBinary8(this.data, 24);
    }

    public BigInteger r744miusAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 24);
    }

    public long r744mema() {
        return Util.ConvertUnsignedBinary4(this.data, 36);
    }

    public long r744meml() {
        return Util.ConvertUnsignedBinary8(this.data, 40);
    }

    public BigInteger r744memlAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 40);
    }

    public long r744meme() {
        return Util.ConvertUnsignedBinary8(this.data, 48);
    }

    public BigInteger r744memeAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 48);
    }

    public long r744menl() {
        return Util.ConvertUnsignedBinary8(this.data, 56);
    }

    public BigInteger r744menlAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 56);
    }

    public long r744mene() {
        return Util.ConvertUnsignedBinary8(this.data, 64);
    }

    public BigInteger r744meneAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 64);
    }

    public int r744mslt() {
        return Util.ConvertUnsignedBinary1(this.data, 72);
    }

    public int r744msut() {
        return Util.ConvertUnsignedBinary1(this.data, 73);
    }

    public int r744mslr() {
        return Util.ConvertUnsignedBinary1(this.data, 74);
    }

    public int r744msur() {
        return Util.ConvertUnsignedBinary1(this.data, 75);
    }

    public long r744mswc() {
        return Util.ConvertUnsignedBinary4(this.data, 76);
    }

    public long r744mrfc() {
        return Util.ConvertUnsignedBinary4(this.data, 80);
    }

    public long r744mrpc() {
        return Util.ConvertUnsignedBinary4(this.data, 84);
    }

    public Duration r744mrst() {
        return Util.Binary8USSeconds(this.data, 88);
    }

    public double r744mrstSeconds() {
        return Util.ToSeconds(this.r744mrst());
    }

    public BigInteger r744mrstRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 88);
    }

    public double r744mrsqSecondsSq() {
        return Util.Binary8USSquared(this.data, 96);
    }

    public BigInteger r744mrsqRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 96);
    }

    public Duration r744mwst() {
        return Util.Binary8USSeconds(this.data, 104);
    }

    public double r744mwstSeconds() {
        return Util.ToSeconds(this.r744mwst());
    }

    public BigInteger r744mwstRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 104);
    }

    public double r744mwsqSecondsSq() {
        return Util.Binary8USSquared(this.data, 112);
    }

    public BigInteger r744mwsqRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 112);
    }

    public long r744mrbt() {
        return Util.ConvertUnsignedBinary8(this.data, 120);
    }

    public BigInteger r744mrbtAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 120);
    }

    public long r744mwbt() {
        return Util.ConvertUnsignedBinary8(this.data, 128);
    }

    public BigInteger r744mwbtAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 128);
    }

    public long r744maec() {
        return Util.ConvertUnsignedBinary4(this.data, 136);
    }

    public long r744msrl() {
        return Util.ConvertUnsignedBinary4(this.data, 140);
    }

    public long r744msrr() {
        return Util.ConvertUnsignedBinary4(this.data, 144);
    }

    public long r744msrm() {
        return Util.ConvertUnsignedBinary4(this.data, 148);
    }

    public long r744mmbl() {
        return Util.ConvertUnsignedBinary4(this.data, 152);
    }

    public long r744mmbe() {
        return Util.ConvertUnsignedBinary4(this.data, 156);
    }

    public long r744mnel() {
        return Util.ConvertUnsignedBinary4(this.data, 160);
    }

    public long r744mnec() {
        return Util.ConvertUnsignedBinary4(this.data, 164);
    }

    public long r744msrk() {
        return Util.ConvertUnsignedBinary4(this.data, 168);
    }

    public static CfStorageClassMemoryDataSection create(byte[] Data2, int offset, int length) {
        return new CfStorageClassMemoryDataSection(Data2, offset, length);
    }

    static enum Field {
        r744msma(0, 8),
        r744malg(8, 1),
        r744mfau(12, 4),
        r744miua(20, 4),
        r744mius(24, 8),
        r744mema(36, 4),
        r744meml(40, 8),
        r744meme(48, 8),
        r744menl(56, 8),
        r744mene(64, 8),
        r744mslt(72, 1),
        r744msut(73, 1),
        r744mslr(74, 1),
        r744msur(75, 1),
        r744mswc(76, 4),
        r744mrfc(80, 4),
        r744mrpc(84, 4),
        r744mrst(88, 8),
        r744mrsq(96, 8),
        r744mwst(104, 8),
        r744mwsq(112, 8),
        r744mrbt(120, 8),
        r744mwbt(128, 8),
        r744maec(136, 4),
        r744msrl(140, 4),
        r744msrr(144, 4),
        r744msrm(148, 4),
        r744mmbl(152, 4),
        r744mmbe(156, 4),
        r744mnel(160, 4),
        r744mnec(164, 4),
        r744msrk(168, 4);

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

