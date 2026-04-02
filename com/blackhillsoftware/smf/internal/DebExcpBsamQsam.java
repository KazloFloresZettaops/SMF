/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.internal;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class DebExcpBsamQsam
extends SmfData {
    public static final int DEBEXFUL = 128;

    private DebExcpBsamQsam(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int debvolsq() {
        return Util.ConvertUnsignedBinary2(this.data, 0, Short.MAX_VALUE);
    }

    public int debvolbt() {
        return Util.ConvertUnsignedBinary1(this.data, 0);
    }

    public boolean debexful() {
        return Util.ConvertFlag(this.data, this.debvolsq(), 128, Field.debvolsq.length, 0);
    }

    public int debvlseq() {
        return Util.ConvertUnsignedBinary1(this.data, 1);
    }

    public int debvolnm() {
        return Util.ConvertUnsignedBinary2(this.data, 2);
    }

    public String debdsnm() {
        return Util.ConvertEbcdic(this.data, 4, 8);
    }

    public long debutsaa() {
        return Util.ConvertUnsignedBinary4(this.data, 4);
    }

    public int debutsab() {
        return Util.ConvertUnsignedBinary3(this.data, 5);
    }

    public int debblksi() {
        return Util.ConvertUnsignedBinary2(this.data, 12);
    }

    public int deblrecl() {
        return Util.ConvertUnsignedBinary2(this.data, 14);
    }

    public int debextnm() {
        return Util.ConvertUnsignedBinary1(this.data, 0);
    }

    public String debdsnam() {
        return Util.ConvertEbcdic(this.data, 0, 8);
    }

    public long debdblk() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public int debdbpt() {
        return Util.ConvertUnsignedBinary1(this.data, 0);
    }

    public int debdbpe() {
        return Util.ConvertUnsignedBinary3(this.data, 1);
    }

    public long debdtpp() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public long debdbpp() {
        return Util.ConvertUnsignedBinary4(this.data, 4);
    }

    public long debdbpef() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public long debtbfra() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public int debtbfrb() {
        return Util.ConvertUnsignedBinary3(this.data, 1);
    }

    public long debtccwa() {
        return Util.ConvertUnsignedBinary4(this.data, 4);
    }

    public int debtccwb() {
        return Util.ConvertUnsignedBinary3(this.data, 5);
    }

    public long debfucba() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public int debfucbb() {
        return Util.ConvertUnsignedBinary3(this.data, 1);
    }

    public long deblucba() {
        return Util.ConvertUnsignedBinary4(this.data, 4);
    }

    public int deblucbb() {
        return Util.ConvertUnsignedBinary3(this.data, 5);
    }

    public long debdcbfa() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public long debput() {
        return Util.ConvertUnsignedBinary4(this.data, 4);
    }

    public long debget() {
        return Util.ConvertUnsignedBinary4(this.data, 4);
    }

    public long debwkpt4() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public long debwkpt5() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public long debcread() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public long debcsetl() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public long debcwrit() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public long debcchk() {
        return Util.ConvertUnsignedBinary4(this.data, 28);
    }

    public long debcrewt() {
        return Util.ConvertUnsignedBinary4(this.data, 32);
    }

    public long debcreck() {
        return Util.ConvertUnsignedBinary4(this.data, 36);
    }

    public long debaread() {
        return Util.ConvertUnsignedBinary4(this.data, 40);
    }

    public long debasetl() {
        return Util.ConvertUnsignedBinary4(this.data, 44);
    }

    public long debawrit() {
        return Util.ConvertUnsignedBinary4(this.data, 48);
    }

    public long debachk() {
        return Util.ConvertUnsignedBinary4(this.data, 52);
    }

    public long debarewt() {
        return Util.ConvertUnsignedBinary4(this.data, 56);
    }

    public long debareck() {
        return Util.ConvertUnsignedBinary4(this.data, 60);
    }

    public long debrpsst() {
        return Util.ConvertUnsignedBinary4(this.data, 64);
    }

    public long debdisad() {
        return Util.ConvertUnsignedBinary4(this.data, 4);
    }

    public long debfreed() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public long debrpsio() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public long debsioa2() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public static DebExcpBsamQsam create(byte[] Data2, int offset, int length) {
        return new DebExcpBsamQsam(Data2, offset, length);
    }

    static enum Field {
        debvolsq(0, 2),
        debvolbt(0, 1),
        debvlseq(1, 1),
        debvolnm(2, 2),
        debdsnm(4, 8),
        debutsaa(4, 4),
        debutsab(5, 3),
        debblksi(12, 2),
        deblrecl(14, 2),
        debextnm(0, 1),
        debdsnam(0, 8),
        debdblk(0, 4),
        debdbpt(0, 1),
        debdbpe(1, 3),
        debdtpp(0, 4),
        debdbpp(4, 4),
        debdbpef(8, 4),
        debtbfra(0, 4),
        debtbfrb(1, 3),
        debtccwa(4, 4),
        debtccwb(5, 3),
        debfucba(0, 4),
        debfucbb(1, 3),
        deblucba(4, 4),
        deblucbb(5, 3),
        debdcbfa(0, 4),
        debput(4, 4),
        debget(4, 4),
        debwkpt4(8, 4),
        debwkpt5(12, 4),
        debcread(16, 4),
        debcsetl(20, 4),
        debcwrit(24, 4),
        debcchk(28, 4),
        debcrewt(32, 4),
        debcreck(36, 4),
        debaread(40, 4),
        debasetl(44, 4),
        debawrit(48, 4),
        debachk(52, 4),
        debarewt(56, 4),
        debareck(60, 4),
        debrpsst(64, 4),
        debdisad(4, 4),
        debfreed(16, 4),
        debrpsio(20, 4),
        debsioa2(24, 4);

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

