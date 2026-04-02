/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf72.subtype3;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;

public final class WorkManagerResourceManagerStateSection
extends SmfData {
    public static final int R723RDBE = 128;
    public static final int R723REXE = 64;
    public static final int R723RRS1 = 63;

    private WorkManagerResourceManagerStateSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public String r723rtyp() {
        return Util.ConvertEbcdic(this.data, 0, 4);
    }

    public int r723rflg() {
        return Util.ConvertUnsignedBinary1(this.data, 4);
    }

    public boolean r723rdbe() {
        return Util.ConvertFlag(this.data, this.r723rflg(), 128);
    }

    public boolean r723rexe() {
        return Util.ConvertFlag(this.data, this.r723rflg(), 64);
    }

    public long r723ress() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public long r723ract() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public long r723rrdy() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public long r723ridl() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public long r723rwlo() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public long r723rwio() {
        return Util.ConvertUnsignedBinary4(this.data, 28);
    }

    public long r723rwco() {
        return Util.ConvertUnsignedBinary4(this.data, 32);
    }

    public long r723rwds() {
        return Util.ConvertUnsignedBinary4(this.data, 36);
    }

    public long r723rwsl() {
        return Util.ConvertUnsignedBinary4(this.data, 40);
    }

    public long r723rwsn() {
        return Util.ConvertUnsignedBinary4(this.data, 44);
    }

    public long r723rwss() {
        return Util.ConvertUnsignedBinary4(this.data, 48);
    }

    public long r723rwtm() {
        return Util.ConvertUnsignedBinary4(this.data, 52);
    }

    public long r723rwo() {
        return Util.ConvertUnsignedBinary4(this.data, 56);
    }

    public long r723rwms() {
        return Util.ConvertUnsignedBinary4(this.data, 60);
    }

    public long r723rssl() {
        return Util.ConvertUnsignedBinary4(this.data, 64);
    }

    public long r723rsss() {
        return Util.ConvertUnsignedBinary4(this.data, 68);
    }

    public long r723rssn() {
        return Util.ConvertUnsignedBinary4(this.data, 72);
    }

    public long r723rwst() {
        return Util.ConvertUnsignedBinary4(this.data, 76);
    }

    public long r723rwrt() {
        return Util.ConvertUnsignedBinary4(this.data, 80);
    }

    public long r723rwwr() {
        return Util.ConvertUnsignedBinary4(this.data, 84);
    }

    public long r723rapp() {
        return Util.ConvertUnsignedBinary4(this.data, 88);
    }

    public long r723rwnl() {
        return Util.ConvertUnsignedBinary4(this.data, 92);
    }

    public long r723rw01() {
        return Util.ConvertUnsignedBinary4(this.data, 96);
    }

    public long r723rw02() {
        return Util.ConvertUnsignedBinary4(this.data, 100);
    }

    public long r723rw03() {
        return Util.ConvertUnsignedBinary4(this.data, 104);
    }

    public long r723rw04() {
        return Util.ConvertUnsignedBinary4(this.data, 108);
    }

    public long r723rw05() {
        return Util.ConvertUnsignedBinary4(this.data, 112);
    }

    public long r723rw06() {
        return Util.ConvertUnsignedBinary4(this.data, 116);
    }

    public long r723rw07() {
        return Util.ConvertUnsignedBinary4(this.data, 120);
    }

    public long r723rw08() {
        return Util.ConvertUnsignedBinary4(this.data, 124);
    }

    public long r723rw09() {
        return Util.ConvertUnsignedBinary4(this.data, 128);
    }

    public long r723rw10() {
        return Util.ConvertUnsignedBinary4(this.data, 132);
    }

    public long r723rw11() {
        return Util.ConvertUnsignedBinary4(this.data, 136);
    }

    public long r723rw12() {
        return Util.ConvertUnsignedBinary4(this.data, 140);
    }

    public long r723rw13() {
        return Util.ConvertUnsignedBinary4(this.data, 144);
    }

    public long r723rw14() {
        return Util.ConvertUnsignedBinary4(this.data, 148);
    }

    public long r723rw15() {
        return Util.ConvertUnsignedBinary4(this.data, 152);
    }

    public long r723rbpm() {
        return Util.ConvertUnsignedBinary4(this.data, 156);
    }

    public int r723rdnx() {
        return Util.ConvertUnsignedBinary2(this.data, 160);
    }

    public int r723rdnn() {
        return Util.ConvertUnsignedBinary2(this.data, 162);
    }

    public long r723rrs3() {
        return Util.ConvertUnsignedBinary8(this.data, 164);
    }

    public BigInteger r723rrs3AsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 164);
    }

    public static WorkManagerResourceManagerStateSection create(byte[] Data2, int offset, int length) {
        return new WorkManagerResourceManagerStateSection(Data2, offset, length);
    }

    static enum Field {
        r723rtyp(0, 4),
        r723rflg(4, 1),
        r723ress(8, 4),
        r723ract(12, 4),
        r723rrdy(16, 4),
        r723ridl(20, 4),
        r723rwlo(24, 4),
        r723rwio(28, 4),
        r723rwco(32, 4),
        r723rwds(36, 4),
        r723rwsl(40, 4),
        r723rwsn(44, 4),
        r723rwss(48, 4),
        r723rwtm(52, 4),
        r723rwo(56, 4),
        r723rwms(60, 4),
        r723rssl(64, 4),
        r723rsss(68, 4),
        r723rssn(72, 4),
        r723rwst(76, 4),
        r723rwrt(80, 4),
        r723rwwr(84, 4),
        r723rapp(88, 4),
        r723rwnl(92, 4),
        r723rw01(96, 4),
        r723rw02(100, 4),
        r723rw03(104, 4),
        r723rw04(108, 4),
        r723rw05(112, 4),
        r723rw06(116, 4),
        r723rw07(120, 4),
        r723rw08(124, 4),
        r723rw09(128, 4),
        r723rw10(132, 4),
        r723rw11(136, 4),
        r723rw12(140, 4),
        r723rw13(144, 4),
        r723rw14(148, 4),
        r723rw15(152, 4),
        r723rbpm(156, 4),
        r723rdnx(160, 2),
        r723rdnn(162, 2),
        r723rrs3(164, 8);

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

