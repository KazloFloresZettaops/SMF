/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.db2.section;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.db2.SmfDb2Record;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;

public final class Qw0225
extends SmfData {
    public static final int QW0225CTLP = Integer.MIN_VALUE;
    public static final int QW0225CTLS = 0x40000000;

    private Qw0225(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        super(Data2, offset, length);
    }

    public String qw0225an() {
        return Util.ConvertEbcdic(this.data, 0, 4);
    }

    public long qw0225rg() {
        return Util.ConvertUnsignedBinary4(this.data, 4);
    }

    public long qw0225lo() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public long qw0225hi() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public long qw0225el() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public long qw0225eh() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public long qw0225tp() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public long qw0225ep() {
        return Util.ConvertUnsignedBinary4(this.data, 28);
    }

    public long qw0225cr() {
        return Util.ConvertUnsignedBinary4(this.data, 32);
    }

    public long qw0225mv() {
        return Util.ConvertUnsignedBinary4(this.data, 36);
    }

    public long qw0225so() {
        return Util.ConvertUnsignedBinary4(this.data, 40);
    }

    public long qw0225gs() {
        return Util.ConvertUnsignedBinary4(this.data, 44);
    }

    public long qw0225su() {
        return Util.ConvertUnsignedBinary4(this.data, 48);
    }

    public long qw0225vr() {
        return Util.ConvertUnsignedBinary4(this.data, 52);
    }

    public long qw0225fx() {
        return Util.ConvertUnsignedBinary4(this.data, 56);
    }

    public long qw0225gm() {
        return Util.ConvertUnsignedBinary4(this.data, 60);
    }

    public long qw0225av() {
        return Util.ConvertUnsignedBinary4(this.data, 64);
    }

    public long qw0225ss() {
        return Util.ConvertUnsignedBinary4(this.data, 68);
    }

    public long qw0225va() {
        return Util.ConvertUnsignedBinary8(this.data, 72);
    }

    public BigInteger qw0225vaAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 72);
    }

    public long qw0225fa() {
        return Util.ConvertUnsignedBinary8(this.data, 80);
    }

    public BigInteger qw0225faAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 80);
    }

    public long qw0225ga() {
        return Util.ConvertUnsignedBinary8(this.data, 88);
    }

    public BigInteger qw0225gaAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 88);
    }

    public long qw0225sm() {
        return Util.ConvertUnsignedBinary8(this.data, 96);
    }

    public BigInteger qw0225smAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 96);
    }

    public long qw0225rl() {
        return Util.ConvertUnsignedBinary8(this.data, 104);
    }

    public BigInteger qw0225rlAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 104);
    }

    public long qw0225ax() {
        return Util.ConvertUnsignedBinary8(this.data, 112);
    }

    public BigInteger qw0225axAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 112);
    }

    public long qw0225hvPagesInReal() {
        return Util.ConvertUnsignedBinary8(this.data, 120);
    }

    @Deprecated
    public long qw0225hvpagesinreal() {
        return Util.ConvertUnsignedBinary8(this.data, 120);
    }

    public BigInteger qw0225hvPagesInRealAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 120);
    }

    @Deprecated
    public BigInteger qw0225hvpagesinrealAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 120);
    }

    public long qw0225hvAuxSlots() {
        return Util.ConvertUnsignedBinary8(this.data, 128);
    }

    @Deprecated
    public long qw0225hvauxslots() {
        return Util.ConvertUnsignedBinary8(this.data, 128);
    }

    public BigInteger qw0225hvAuxSlotsAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 128);
    }

    @Deprecated
    public BigInteger qw0225hvauxslotsAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 128);
    }

    public long qw0225hvgPagesInReal() {
        return Util.ConvertUnsignedBinary8(this.data, 136);
    }

    @Deprecated
    public long qw0225hvgpagesinreal() {
        return Util.ConvertUnsignedBinary8(this.data, 136);
    }

    public BigInteger qw0225hvgPagesInRealAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 136);
    }

    @Deprecated
    public BigInteger qw0225hvgpagesinrealAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 136);
    }

    public long qw0225hvgAuxSlots() {
        return Util.ConvertUnsignedBinary8(this.data, 144);
    }

    @Deprecated
    public long qw0225hvgauxslots() {
        return Util.ConvertUnsignedBinary8(this.data, 144);
    }

    public BigInteger qw0225hvgAuxSlotsAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 144);
    }

    @Deprecated
    public BigInteger qw0225hvgauxslotsAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 144);
    }

    public long qw0225priStgReal() {
        return Util.ConvertUnsignedBinary8(this.data, 152);
    }

    @Deprecated
    public long qw0225pristgReal() {
        return Util.ConvertUnsignedBinary8(this.data, 152);
    }

    public BigInteger qw0225priStgRealAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 152);
    }

    @Deprecated
    public BigInteger qw0225pristgRealAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 152);
    }

    public long qw0225priStgAux() {
        return Util.ConvertUnsignedBinary8(this.data, 160);
    }

    @Deprecated
    public long qw0225pristgAux() {
        return Util.ConvertUnsignedBinary8(this.data, 160);
    }

    public BigInteger qw0225priStgAuxAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 160);
    }

    @Deprecated
    public BigInteger qw0225pristgAuxAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 160);
    }

    public long qw02251flgs() {
        return Util.ConvertUnsignedBinary4(this.data, 168);
    }

    public boolean qw0225ctlp() {
        return Util.ConvertFlag(this.data, this.qw02251flgs(), Integer.MIN_VALUE);
    }

    public boolean qw0225ctls() {
        return Util.ConvertFlag(this.data, this.qw02251flgs(), 0x40000000L);
    }

    public long qw0225hvPagesInReal2g() {
        return Util.ConvertUnsignedBinary8(this.data, 176);
    }

    @Deprecated
    public long qw0225hvpagesinreal2g() {
        return Util.ConvertUnsignedBinary8(this.data, 176);
    }

    public BigInteger qw0225hvPagesInReal2gAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 176);
    }

    @Deprecated
    public BigInteger qw0225hvpagesinreal2gAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 176);
    }

    public long qw0225priStgDPage() {
        return Util.ConvertUnsignedBinary8(this.data, 184);
    }

    @Deprecated
    public long qw0225pristgDpage() {
        return Util.ConvertUnsignedBinary8(this.data, 184);
    }

    public BigInteger qw0225priStgDPageAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 184);
    }

    @Deprecated
    public BigInteger qw0225pristgDpageAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 184);
    }

    public static Qw0225 create(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        return new Qw0225(Data2, offset, length, parent);
    }

    static enum Field {
        qw0225an(0, 4),
        qw0225rg(4, 4),
        qw0225lo(8, 4),
        qw0225hi(12, 4),
        qw0225el(16, 4),
        qw0225eh(20, 4),
        qw0225tp(24, 4),
        qw0225ep(28, 4),
        qw0225cr(32, 4),
        qw0225mv(36, 4),
        qw0225so(40, 4),
        qw0225gs(44, 4),
        qw0225su(48, 4),
        qw0225vr(52, 4),
        qw0225fx(56, 4),
        qw0225gm(60, 4),
        qw0225av(64, 4),
        qw0225ss(68, 4),
        qw0225va(72, 8),
        qw0225fa(80, 8),
        qw0225ga(88, 8),
        qw0225sm(96, 8),
        qw0225rl(104, 8),
        qw0225ax(112, 8),
        qw0225hvPagesInReal(120, 8),
        qw0225hvAuxSlots(128, 8),
        qw0225hvgPagesInReal(136, 8),
        qw0225hvgAuxSlots(144, 8),
        qw0225priStgReal(152, 8),
        qw0225priStgAux(160, 8),
        qw02251flgs(168, 4),
        qw0225hvPagesInReal2g(176, 8),
        qw0225priStgDPage(184, 8);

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

