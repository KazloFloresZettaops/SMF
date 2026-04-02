/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.db2.section;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.db2.SmfDb2Record;
import com.blackhillsoftware.smf.internal.Util;

public final class Qtgs
extends SmfData {
    public static final int QTGSFCON = Integer.MIN_VALUE;
    public static final int QTGSEND = 120;

    private Qtgs(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        super(Data2, offset, length);
    }

    public long qtgslplk() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public long qtgscplk() {
        return Util.ConvertUnsignedBinary4(this.data, 4);
    }

    public long qtgsuplk() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public long qtgslslm() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public long qtgscslm() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public long qtgsuslm() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public long qtgsiglo() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public long qtgssglo() {
        return Util.ConvertUnsignedBinary4(this.data, 28);
    }

    public long qtgsflse() {
        return Util.ConvertUnsignedBinary4(this.data, 32);
    }

    public long qtgsdrta() {
        return Util.ConvertUnsignedBinary4(this.data, 36);
    }

    public long qtgsntfy() {
        return Util.ConvertUnsignedBinary4(this.data, 40);
    }

    public long qtgsntfr() {
        return Util.ConvertUnsignedBinary4(this.data, 44);
    }

    public long qtgskids() {
        return Util.ConvertUnsignedBinary4(this.data, 48);
    }

    public long qtgspppe() {
        return Util.ConvertUnsignedBinary4(this.data, 52);
    }

    public long qtgspgpe() {
        return Util.ConvertUnsignedBinary4(this.data, 56);
    }

    public long qtgsotpe() {
        return Util.ConvertUnsignedBinary4(this.data, 60);
    }

    public long qtgschnp() {
        return Util.ConvertUnsignedBinary4(this.data, 64);
    }

    public long qtgspemx() {
        return Util.ConvertUnsignedBinary4(this.data, 68);
    }

    public long qtgspeqw() {
        return Util.ConvertUnsignedBinary4(this.data, 72);
    }

    public long qtgsflmg() {
        return Util.ConvertUnsignedBinary4(this.data, 76);
    }

    public long qtgscrej() {
        return Util.ConvertUnsignedBinary4(this.data, 80);
    }

    public long qtgsflgs() {
        return Util.ConvertUnsignedBinary4(this.data, 84);
    }

    public boolean qtgsfcon() {
        return Util.ConvertFlag(this.data, this.qtgsflgs(), Integer.MIN_VALUE);
    }

    public long qtgslcaic() {
        return Util.ConvertUnsignedBinary4(this.data, 88);
    }

    public long qtgsdgbl() {
        return Util.ConvertUnsignedBinary4(this.data, 92);
    }

    public long qtgslicnt() {
        return Util.ConvertUnsignedBinary4(this.data, 96);
    }

    public long qtgsgicnt() {
        return Util.ConvertUnsignedBinary4(this.data, 100);
    }

    public long qtgsgcont() {
        return Util.ConvertUnsignedBinary4(this.data, 104);
    }

    public long qtgsfcont() {
        return Util.ConvertUnsignedBinary4(this.data, 108);
    }

    public long qtgscplok() {
        return Util.ConvertUnsignedBinary4(this.data, 112);
    }

    public long qtgscnoty() {
        return Util.ConvertUnsignedBinary4(this.data, 116);
    }

    public static Qtgs create(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        return new Qtgs(Data2, offset, length, parent);
    }

    static enum Field {
        qtgslplk(0, 4),
        qtgscplk(4, 4),
        qtgsuplk(8, 4),
        qtgslslm(12, 4),
        qtgscslm(16, 4),
        qtgsuslm(20, 4),
        qtgsiglo(24, 4),
        qtgssglo(28, 4),
        qtgsflse(32, 4),
        qtgsdrta(36, 4),
        qtgsntfy(40, 4),
        qtgsntfr(44, 4),
        qtgskids(48, 4),
        qtgspppe(52, 4),
        qtgspgpe(56, 4),
        qtgsotpe(60, 4),
        qtgschnp(64, 4),
        qtgspemx(68, 4),
        qtgspeqw(72, 4),
        qtgsflmg(76, 4),
        qtgscrej(80, 4),
        qtgsflgs(84, 4),
        qtgslcaic(88, 4),
        qtgsdgbl(92, 4),
        qtgslicnt(96, 4),
        qtgsgicnt(100, 4),
        qtgsgcont(104, 4),
        qtgsfcont(108, 4),
        qtgscplok(112, 4),
        qtgscnoty(116, 4);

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

