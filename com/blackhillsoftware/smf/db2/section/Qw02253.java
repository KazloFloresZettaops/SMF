/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.db2.section;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.db2.SmfDb2Record;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;

public final class Qw02253
extends SmfData {
    public static final int QW0225CTGP = Integer.MIN_VALUE;
    public static final int QW0225DISC = 0x40000000;
    public static final int QW0225LFAREA = 0x20000000;
    public static final int QW0225DPGS = 0x10000000;

    private Qw02253(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        super(Data2, offset, length);
    }

    public long qw0225ec() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public long qw0225fc() {
        return Util.ConvertUnsignedBinary4(this.data, 4);
    }

    public long qw0225vc() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public long qw0225gc() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public long qw0225fcg() {
        return Util.ConvertUnsignedBinary8(this.data, 16);
    }

    public BigInteger qw0225fcgAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 16);
    }

    public long qw0225vcg() {
        return Util.ConvertUnsignedBinary8(this.data, 24);
    }

    public BigInteger qw0225vcgAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 24);
    }

    public long qw0225gcg() {
        return Util.ConvertUnsignedBinary8(this.data, 32);
    }

    public BigInteger qw0225gcgAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 32);
    }

    public long qw0225smc() {
        return Util.ConvertUnsignedBinary8(this.data, 40);
    }

    public BigInteger qw0225smcAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 40);
    }

    public long qw0225sv() {
        return Util.ConvertUnsignedBinary8(this.data, 48);
    }

    public BigInteger qw0225svAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 48);
    }

    public long qw0225sf() {
        return Util.ConvertUnsignedBinary8(this.data, 56);
    }

    public BigInteger qw0225sfAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 56);
    }

    public long qw0225sg() {
        return Util.ConvertUnsignedBinary8(this.data, 64);
    }

    public BigInteger qw0225sgAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 64);
    }

    public long qw0225sms() {
        return Util.ConvertUnsignedBinary8(this.data, 72);
    }

    public BigInteger qw0225smsAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 72);
    }

    public long qw0225gsgSys() {
        return Util.ConvertUnsignedBinary8(this.data, 80);
    }

    public BigInteger qw0225gsgSysAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 80);
    }

    public long qw0225sugSys() {
        return Util.ConvertUnsignedBinary8(this.data, 88);
    }

    public BigInteger qw0225sugSysAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 88);
    }

    public long qw0225gsg() {
        return Util.ConvertUnsignedBinary8(this.data, 96);
    }

    public BigInteger qw0225gsgAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 96);
    }

    public long qw0225sug() {
        return Util.ConvertUnsignedBinary8(this.data, 104);
    }

    public BigInteger qw0225sugAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 104);
    }

    public long qw02253flgs() {
        return Util.ConvertUnsignedBinary4(this.data, 112);
    }

    public boolean qw0225ctgp() {
        return Util.ConvertFlag(this.data, this.qw02253flgs(), Integer.MIN_VALUE);
    }

    public boolean qw0225disc() {
        return Util.ConvertFlag(this.data, this.qw02253flgs(), 0x40000000L);
    }

    public boolean qw0225lfarea() {
        return Util.ConvertFlag(this.data, this.qw02253flgs(), 0x20000000L);
    }

    public boolean qw0225dpgs() {
        return Util.ConvertFlag(this.data, this.qw02253flgs(), 0x10000000L);
    }

    public long qw0225shrNmOmb() {
        return Util.ConvertUnsignedBinary4(this.data, 116);
    }

    @Deprecated
    public long qw0225shrnmomb() {
        return Util.ConvertUnsignedBinary4(this.data, 116);
    }

    public long qw0225shrPages() {
        return Util.ConvertUnsignedBinary8(this.data, 120);
    }

    @Deprecated
    public long qw0225shrpages() {
        return Util.ConvertUnsignedBinary8(this.data, 120);
    }

    public BigInteger qw0225shrPagesAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 120);
    }

    @Deprecated
    public BigInteger qw0225shrpagesAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 120);
    }

    public long qw0225shrgBytes() {
        return Util.ConvertUnsignedBinary8(this.data, 128);
    }

    @Deprecated
    public long qw0225shrgbytes() {
        return Util.ConvertUnsignedBinary8(this.data, 128);
    }

    public BigInteger qw0225shrgBytesAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 128);
    }

    @Deprecated
    public BigInteger qw0225shrgbytesAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 128);
    }

    public long qw0225shrInReal() {
        return Util.ConvertUnsignedBinary8(this.data, 136);
    }

    @Deprecated
    public long qw0225shrinreal() {
        return Util.ConvertUnsignedBinary8(this.data, 136);
    }

    public BigInteger qw0225shrInRealAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 136);
    }

    @Deprecated
    public BigInteger qw0225shrinrealAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 136);
    }

    public long qw0225shrAuxSlots() {
        return Util.ConvertUnsignedBinary8(this.data, 144);
    }

    @Deprecated
    public long qw0225shrauxslots() {
        return Util.ConvertUnsignedBinary8(this.data, 144);
    }

    public BigInteger qw0225shrAuxSlotsAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 144);
    }

    @Deprecated
    public BigInteger qw0225shrauxslotsAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 144);
    }

    public long qw0225shrPageIns() {
        return Util.ConvertUnsignedBinary8(this.data, 152);
    }

    @Deprecated
    public long qw0225shrpageins() {
        return Util.ConvertUnsignedBinary8(this.data, 152);
    }

    public BigInteger qw0225shrPageInsAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 152);
    }

    @Deprecated
    public BigInteger qw0225shrpageinsAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 152);
    }

    public long qw0225shrPageOuts() {
        return Util.ConvertUnsignedBinary8(this.data, 160);
    }

    @Deprecated
    public long qw0225shrpageouts() {
        return Util.ConvertUnsignedBinary8(this.data, 160);
    }

    public BigInteger qw0225shrPageOutsAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 160);
    }

    @Deprecated
    public BigInteger qw0225shrpageoutsAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 160);
    }

    public long qw0225shrStgReal() {
        return Util.ConvertUnsignedBinary8(this.data, 168);
    }

    @Deprecated
    public long qw0225shrstgReal() {
        return Util.ConvertUnsignedBinary8(this.data, 168);
    }

    public BigInteger qw0225shrStgRealAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 168);
    }

    @Deprecated
    public BigInteger qw0225shrstgRealAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 168);
    }

    public long qw0225shrStgAux() {
        return Util.ConvertUnsignedBinary8(this.data, 176);
    }

    @Deprecated
    public long qw0225shrstgAux() {
        return Util.ConvertUnsignedBinary8(this.data, 176);
    }

    public BigInteger qw0225shrStgAuxAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 176);
    }

    @Deprecated
    public BigInteger qw0225shrstgAuxAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 176);
    }

    public long qw0225shrStkStgReal() {
        return Util.ConvertUnsignedBinary8(this.data, 184);
    }

    @Deprecated
    public long qw0225shrstkstgReal() {
        return Util.ConvertUnsignedBinary8(this.data, 184);
    }

    public BigInteger qw0225shrStkStgRealAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 184);
    }

    @Deprecated
    public BigInteger qw0225shrstkstgRealAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 184);
    }

    public long qw0225shrStkStgAux() {
        return Util.ConvertUnsignedBinary8(this.data, 192);
    }

    @Deprecated
    public long qw0225shrstkstgAux() {
        return Util.ConvertUnsignedBinary8(this.data, 192);
    }

    public BigInteger qw0225shrStkStgAuxAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 192);
    }

    @Deprecated
    public BigInteger qw0225shrstkstgAuxAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 192);
    }

    public long qw0225comStgReal() {
        return Util.ConvertUnsignedBinary8(this.data, 200);
    }

    @Deprecated
    public long qw0225comstgReal() {
        return Util.ConvertUnsignedBinary8(this.data, 200);
    }

    public BigInteger qw0225comStgRealAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 200);
    }

    @Deprecated
    public BigInteger qw0225comstgRealAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 200);
    }

    public long qw0225comStgAux() {
        return Util.ConvertUnsignedBinary8(this.data, 208);
    }

    @Deprecated
    public long qw0225comstgAux() {
        return Util.ConvertUnsignedBinary8(this.data, 208);
    }

    public BigInteger qw0225comStgAuxAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 208);
    }

    @Deprecated
    public BigInteger qw0225comstgAuxAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 208);
    }

    public long qw0225shrStgDpage() {
        return Util.ConvertUnsignedBinary8(this.data, 216);
    }

    @Deprecated
    public long qw0225shrstgDpage() {
        return Util.ConvertUnsignedBinary8(this.data, 216);
    }

    public BigInteger qw0225shrStgDpageAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 216);
    }

    @Deprecated
    public BigInteger qw0225shrstgDpageAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 216);
    }

    public long qw0225shrStkStgDpage() {
        return Util.ConvertUnsignedBinary8(this.data, 224);
    }

    @Deprecated
    public long qw0225shrstkstgDpage() {
        return Util.ConvertUnsignedBinary8(this.data, 224);
    }

    public BigInteger qw0225shrStkStgDpageAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 224);
    }

    @Deprecated
    public BigInteger qw0225shrstkstgDpageAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 224);
    }

    public long qw0225comStgDpage() {
        return Util.ConvertUnsignedBinary8(this.data, 232);
    }

    @Deprecated
    public long qw0225comstgDpage() {
        return Util.ConvertUnsignedBinary8(this.data, 232);
    }

    public BigInteger qw0225comStgDpageAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 232);
    }

    @Deprecated
    public BigInteger qw0225comstgDpageAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 232);
    }

    public long qw0225Rs() {
        return Util.ConvertUnsignedBinary4(this.data, 240);
    }

    public long qw0225Warn() {
        return Util.ConvertUnsignedBinary4(this.data, 244);
    }

    public long qw0225RealAvail() {
        return Util.ConvertUnsignedBinary4(this.data, 248);
    }

    @Deprecated
    public long qw0225Realavail() {
        return Util.ConvertUnsignedBinary4(this.data, 248);
    }

    public long qw0225RealAvailLo() {
        return Util.ConvertUnsignedBinary4(this.data, 252);
    }

    @Deprecated
    public long qw0225Realavaillo() {
        return Util.ConvertUnsignedBinary4(this.data, 252);
    }

    public long qw0225RealAvailOk() {
        return Util.ConvertUnsignedBinary4(this.data, 256);
    }

    @Deprecated
    public long qw0225Realavailok() {
        return Util.ConvertUnsignedBinary4(this.data, 256);
    }

    public long qw0225Esqas() {
        return Util.ConvertUnsignedBinary4(this.data, 260);
    }

    public long qw0225EsqaAlloc() {
        return Util.ConvertUnsignedBinary4(this.data, 264);
    }

    public long qw0225EsqaHwm() {
        return Util.ConvertUnsignedBinary4(this.data, 268);
    }

    public long qw0225EcsaAlloc() {
        return Util.ConvertUnsignedBinary4(this.data, 272);
    }

    public long qw0225EcsaHwm() {
        return Util.ConvertUnsignedBinary4(this.data, 276);
    }

    public long qw0225EcsaConv() {
        return Util.ConvertUnsignedBinary4(this.data, 280);
    }

    public long qw0225LMWriteReal() {
        return Util.ConvertUnsignedBinary8(this.data, 288);
    }

    @Deprecated
    public long qw0225LmwriteReal() {
        return Util.ConvertUnsignedBinary8(this.data, 288);
    }

    public BigInteger qw0225LMWriteRealAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 288);
    }

    @Deprecated
    public BigInteger qw0225LmwriteRealAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 288);
    }

    public long qw0225LMWriteAux() {
        return Util.ConvertUnsignedBinary8(this.data, 296);
    }

    @Deprecated
    public long qw0225LmwriteAux() {
        return Util.ConvertUnsignedBinary8(this.data, 296);
    }

    public BigInteger qw0225LMWriteAuxAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 296);
    }

    @Deprecated
    public BigInteger qw0225LmwriteAuxAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 296);
    }

    public long qw0225LMCtrlReal() {
        return Util.ConvertUnsignedBinary8(this.data, 304);
    }

    @Deprecated
    public long qw0225LmctrlReal() {
        return Util.ConvertUnsignedBinary8(this.data, 304);
    }

    public BigInteger qw0225LMCtrlRealAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 304);
    }

    @Deprecated
    public BigInteger qw0225LmctrlRealAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 304);
    }

    public long qw0225LMCtrlAux() {
        return Util.ConvertUnsignedBinary8(this.data, 312);
    }

    @Deprecated
    public long qw0225LmctrlAux() {
        return Util.ConvertUnsignedBinary8(this.data, 312);
    }

    public BigInteger qw0225LMCtrlAuxAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 312);
    }

    @Deprecated
    public BigInteger qw0225LmctrlAuxAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 312);
    }

    public static Qw02253 create(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        return new Qw02253(Data2, offset, length, parent);
    }

    static enum Field {
        qw0225ec(0, 4),
        qw0225fc(4, 4),
        qw0225vc(8, 4),
        qw0225gc(12, 4),
        qw0225fcg(16, 8),
        qw0225vcg(24, 8),
        qw0225gcg(32, 8),
        qw0225smc(40, 8),
        qw0225sv(48, 8),
        qw0225sf(56, 8),
        qw0225sg(64, 8),
        qw0225sms(72, 8),
        qw0225gsgSys(80, 8),
        qw0225sugSys(88, 8),
        qw0225gsg(96, 8),
        qw0225sug(104, 8),
        qw02253flgs(112, 4),
        qw0225shrNmOmb(116, 4),
        qw0225shrPages(120, 8),
        qw0225shrgBytes(128, 8),
        qw0225shrInReal(136, 8),
        qw0225shrAuxSlots(144, 8),
        qw0225shrPageIns(152, 8),
        qw0225shrPageOuts(160, 8),
        qw0225shrStgReal(168, 8),
        qw0225shrStgAux(176, 8),
        qw0225shrStkStgReal(184, 8),
        qw0225shrStkStgAux(192, 8),
        qw0225comStgReal(200, 8),
        qw0225comStgAux(208, 8),
        qw0225shrStgDpage(216, 8),
        qw0225shrStkStgDpage(224, 8),
        qw0225comStgDpage(232, 8),
        qw0225Rs(240, 4),
        qw0225Warn(244, 4),
        qw0225RealAvail(248, 4),
        qw0225RealAvailLo(252, 4),
        qw0225RealAvailOk(256, 4),
        qw0225Esqas(260, 4),
        qw0225EsqaAlloc(264, 4),
        qw0225EsqaHwm(268, 4),
        qw0225EcsaAlloc(272, 4),
        qw0225EcsaHwm(276, 4),
        qw0225EcsaConv(280, 4),
        qw0225LMWriteReal(288, 8),
        qw0225LMWriteAux(296, 8),
        qw0225LMCtrlReal(304, 8),
        qw0225LMCtrlAux(312, 8);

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

