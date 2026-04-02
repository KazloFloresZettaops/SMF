/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42.subtype15;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;
import java.time.Duration;

public final class StorageClassSummaryBelowBar
extends SmfData {
    public static final int SMF42FSC = 128;
    public static final int SMF42FST = 64;
    public static final int SMF42FA3_LEN = 168;
    public static final int SMF42FA4_LEN = 168;
    public static final int SMF42FA6_LEN = 168;
    public static final int SMF42FA7_LEN = 168;
    public static final int SMF42FA8_LEN = 168;
    public static final int SMF42FA9_LEN = 168;
    public static final int SMF42FA5_LEN = 672;
    public static final int SMF42FX1_LEN = 128;
    public static final int SMF42FX2_LEN = 32;
    public static final int SMF420FA_LEN = 1304;

    private StorageClassSummaryBelowBar(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public Duration smf42faa() {
        return Util.Binary4_Seconds(this.data, 0);
    }

    public double smf42faaSeconds() {
        return Util.ToSeconds(this.smf42faa());
    }

    public long smf42faaRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public String smf42f00() {
        return Util.ConvertEbcdic(this.data, 4, 12);
    }

    public int smf42fab() {
        return Util.ConvertUnsignedBinary2(this.data, 16);
    }

    public String smf42fac() {
        if (this.data.length >= 18 + this.smf42fab()) {
            return Util.ConvertEbcdic(this.data, 18, this.smf42fab());
        }
        return null;
    }

    public int smf42f01() {
        return Util.ConvertUnsignedBinary2(this.data, 48);
    }

    public String smf42fad() {
        if (this.data.length >= 50 + this.smf42f01()) {
            return Util.ConvertEbcdic(this.data, 50, this.smf42f01());
        }
        return null;
    }

    public long smf42fae() {
        return Util.ConvertUnsignedBinary4(this.data, 80);
    }

    public long smf42faf() {
        return Util.ConvertUnsignedBinary4(this.data, 84);
    }

    public long smf42fag() {
        return Util.ConvertUnsignedBinary4(this.data, 88);
    }

    public int smf42f02() {
        return Util.ConvertUnsignedBinary2(this.data, 92);
    }

    public int smf42f12() {
        return Util.ConvertUnsignedBinary2(this.data, 94);
    }

    public int smf42fy3() {
        return Util.ConvertUnsignedBinary1(this.data, 103);
    }

    public boolean smf42fsc() {
        return Util.ConvertFlag(this.data, this.smf42fy3(), 128);
    }

    public boolean smf42fst() {
        return Util.ConvertFlag(this.data, this.smf42fy3(), 64);
    }

    public long smf42fsa() {
        return Util.ConvertUnsignedBinary4(this.data, 104);
    }

    public long smf42fsb() {
        return Util.ConvertUnsignedBinary4(this.data, 108);
    }

    public long smf42fca() {
        return Util.ConvertUnsignedBinary4(this.data, 112);
    }

    public long smf42fcb() {
        return Util.ConvertUnsignedBinary4(this.data, 116);
    }

    public long smf42fcc() {
        return Util.ConvertUnsignedBinary4(this.data, 120);
    }

    public long smf42fcd() {
        return Util.ConvertUnsignedBinary4(this.data, 124);
    }

    public long smf42fce() {
        return Util.ConvertUnsignedBinary4(this.data, 128);
    }

    public long smf42fcf() {
        return Util.ConvertUnsignedBinary4(this.data, 132);
    }

    public long smf42fcg() {
        return Util.ConvertUnsignedBinary4(this.data, 136);
    }

    public long smf42fch() {
        return Util.ConvertUnsignedBinary4(this.data, 140);
    }

    public long smf42fci() {
        return Util.ConvertUnsignedBinary4(this.data, 144);
    }

    public long smf42fcj() {
        return Util.ConvertUnsignedBinary4(this.data, 148);
    }

    public long smf42fck() {
        return Util.ConvertUnsignedBinary4(this.data, 152);
    }

    public long smf42fcl() {
        return Util.ConvertUnsignedBinary4(this.data, 156);
    }

    public long smf42fcm() {
        return Util.ConvertUnsignedBinary4(this.data, 160);
    }

    public long smf42fcn() {
        return Util.ConvertUnsignedBinary4(this.data, 164);
    }

    public long smf42fco() {
        return Util.ConvertUnsignedBinary4(this.data, 168);
    }

    public long smf42fcp() {
        return Util.ConvertUnsignedBinary4(this.data, 172);
    }

    public long smf42fcq() {
        return Util.ConvertUnsignedBinary8(this.data, 176);
    }

    public BigInteger smf42fcqAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 176);
    }

    public long smf42fcr() {
        return Util.ConvertUnsignedBinary4(this.data, 184);
    }

    public long smf42fcs() {
        return Util.ConvertUnsignedBinary4(this.data, 188);
    }

    public long smf42fct() {
        return Util.ConvertUnsignedBinary8(this.data, 192);
    }

    public BigInteger smf42fctAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 192);
    }

    public long smf42fcu() {
        return Util.ConvertUnsignedBinary8(this.data, 200);
    }

    public BigInteger smf42fcuAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 200);
    }

    public Duration smf42fcw() {
        return Util.Binary8MSSeconds(this.data, 224);
    }

    public double smf42fcwSeconds() {
        return Util.ToSeconds(this.smf42fcw());
    }

    public BigInteger smf42fcwRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 224);
    }

    public Duration smf42fcx() {
        return Util.Binary4MS(this.data, 232);
    }

    public double smf42fcxSeconds() {
        return Util.ToSeconds(this.smf42fcx());
    }

    public long smf42fcxRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 232);
    }

    public Duration smf42fcy() {
        return Util.Binary4MS(this.data, 236);
    }

    public double smf42fcySeconds() {
        return Util.ToSeconds(this.smf42fcy());
    }

    public long smf42fcyRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 236);
    }

    public long smf42fda() {
        return Util.ConvertUnsignedBinary4(this.data, 280);
    }

    public long smf42fdb() {
        return Util.ConvertUnsignedBinary4(this.data, 284);
    }

    public long smf42fdc() {
        return Util.ConvertUnsignedBinary4(this.data, 288);
    }

    public long smf42fdd() {
        return Util.ConvertUnsignedBinary4(this.data, 292);
    }

    public long smf42fde() {
        return Util.ConvertUnsignedBinary4(this.data, 296);
    }

    public long smf42fdf() {
        return Util.ConvertUnsignedBinary4(this.data, 300);
    }

    public long smf42fdg() {
        return Util.ConvertUnsignedBinary4(this.data, 304);
    }

    public long smf42fdh() {
        return Util.ConvertUnsignedBinary4(this.data, 308);
    }

    public long smf42fdi() {
        return Util.ConvertUnsignedBinary4(this.data, 312);
    }

    public long smf42fdj() {
        return Util.ConvertUnsignedBinary4(this.data, 316);
    }

    public long smf42fdk() {
        return Util.ConvertUnsignedBinary4(this.data, 320);
    }

    public long smf42fdl() {
        return Util.ConvertUnsignedBinary4(this.data, 324);
    }

    public long smf42fdm() {
        return Util.ConvertUnsignedBinary4(this.data, 328);
    }

    public long smf42fdn() {
        return Util.ConvertUnsignedBinary4(this.data, 332);
    }

    public long smf42fdo() {
        return Util.ConvertUnsignedBinary4(this.data, 336);
    }

    public long smf42fdp() {
        return Util.ConvertUnsignedBinary4(this.data, 340);
    }

    public long smf42fdq() {
        return Util.ConvertUnsignedBinary8(this.data, 344);
    }

    public BigInteger smf42fdqAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 344);
    }

    public long smf42fdr() {
        return Util.ConvertUnsignedBinary4(this.data, 352);
    }

    public long smf42fds() {
        return Util.ConvertUnsignedBinary4(this.data, 356);
    }

    public long smf42fdt() {
        return Util.ConvertUnsignedBinary8(this.data, 360);
    }

    public BigInteger smf42fdtAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 360);
    }

    public long smf42fdu() {
        return Util.ConvertUnsignedBinary8(this.data, 368);
    }

    public BigInteger smf42fduAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 368);
    }

    public Duration smf42fdw() {
        return Util.Binary8MSSeconds(this.data, 392);
    }

    public double smf42fdwSeconds() {
        return Util.ToSeconds(this.smf42fdw());
    }

    public BigInteger smf42fdwRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 392);
    }

    public Duration smf42fdx() {
        return Util.Binary4MS(this.data, 400);
    }

    public double smf42fdxSeconds() {
        return Util.ToSeconds(this.smf42fdx());
    }

    public long smf42fdxRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 400);
    }

    public Duration smf42fdy() {
        return Util.Binary4MS(this.data, 404);
    }

    public double smf42fdySeconds() {
        return Util.ToSeconds(this.smf42fdy());
    }

    public long smf42fdyRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 404);
    }

    public long smf42fea() {
        return Util.ConvertUnsignedBinary4(this.data, 448);
    }

    public long smf42feb() {
        return Util.ConvertUnsignedBinary4(this.data, 452);
    }

    public long smf42fec() {
        return Util.ConvertUnsignedBinary4(this.data, 456);
    }

    public long smf42fed() {
        return Util.ConvertUnsignedBinary4(this.data, 460);
    }

    public long smf42fee() {
        return Util.ConvertUnsignedBinary4(this.data, 464);
    }

    public long smf42fef() {
        return Util.ConvertUnsignedBinary4(this.data, 468);
    }

    public long smf42feg() {
        return Util.ConvertUnsignedBinary4(this.data, 472);
    }

    public long smf42feh() {
        return Util.ConvertUnsignedBinary4(this.data, 476);
    }

    public long smf42fei() {
        return Util.ConvertUnsignedBinary4(this.data, 480);
    }

    public long smf42fej() {
        return Util.ConvertUnsignedBinary4(this.data, 484);
    }

    public long smf42fek() {
        return Util.ConvertUnsignedBinary4(this.data, 488);
    }

    public long smf42fel() {
        return Util.ConvertUnsignedBinary4(this.data, 492);
    }

    public long smf42fem() {
        return Util.ConvertUnsignedBinary4(this.data, 496);
    }

    public long smf42fen() {
        return Util.ConvertUnsignedBinary4(this.data, 500);
    }

    public long smf42feo() {
        return Util.ConvertUnsignedBinary4(this.data, 504);
    }

    public long smf42fep() {
        return Util.ConvertUnsignedBinary4(this.data, 508);
    }

    public long smf42feq() {
        return Util.ConvertUnsignedBinary8(this.data, 512);
    }

    public BigInteger smf42feqAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 512);
    }

    public long smf42fer() {
        return Util.ConvertUnsignedBinary4(this.data, 520);
    }

    public long smf42fes() {
        return Util.ConvertUnsignedBinary4(this.data, 524);
    }

    public long smf42fet() {
        return Util.ConvertUnsignedBinary8(this.data, 528);
    }

    public BigInteger smf42fetAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 528);
    }

    public long smf42feu() {
        return Util.ConvertUnsignedBinary8(this.data, 536);
    }

    public BigInteger smf42feuAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 536);
    }

    public Duration smf42few() {
        return Util.Binary8MSSeconds(this.data, 560);
    }

    public double smf42fewSeconds() {
        return Util.ToSeconds(this.smf42few());
    }

    public BigInteger smf42fewRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 560);
    }

    public Duration smf42fex() {
        return Util.Binary4MS(this.data, 568);
    }

    public double smf42fexSeconds() {
        return Util.ToSeconds(this.smf42fex());
    }

    public long smf42fexRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 568);
    }

    public Duration smf42fey() {
        return Util.Binary4MS(this.data, 572);
    }

    public double smf42feySeconds() {
        return Util.ToSeconds(this.smf42fey());
    }

    public long smf42feyRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 572);
    }

    public long smf42ffa() {
        return Util.ConvertUnsignedBinary4(this.data, 616);
    }

    public long smf42ffb() {
        return Util.ConvertUnsignedBinary4(this.data, 620);
    }

    public long smf42ffc() {
        return Util.ConvertUnsignedBinary4(this.data, 624);
    }

    public long smf42ffd() {
        return Util.ConvertUnsignedBinary4(this.data, 628);
    }

    public long smf42ffe() {
        return Util.ConvertUnsignedBinary4(this.data, 632);
    }

    public long smf42fff() {
        return Util.ConvertUnsignedBinary4(this.data, 636);
    }

    public long smf42ffg() {
        return Util.ConvertUnsignedBinary4(this.data, 640);
    }

    public long smf42ffh() {
        return Util.ConvertUnsignedBinary4(this.data, 644);
    }

    public long smf42ffi() {
        return Util.ConvertUnsignedBinary4(this.data, 648);
    }

    public long smf42ffj() {
        return Util.ConvertUnsignedBinary4(this.data, 652);
    }

    public long smf42ffk() {
        return Util.ConvertUnsignedBinary4(this.data, 656);
    }

    public long smf42ffl() {
        return Util.ConvertUnsignedBinary4(this.data, 660);
    }

    public long smf42ffm() {
        return Util.ConvertUnsignedBinary4(this.data, 664);
    }

    public long smf42ffn() {
        return Util.ConvertUnsignedBinary4(this.data, 668);
    }

    public long smf42ffo() {
        return Util.ConvertUnsignedBinary4(this.data, 672);
    }

    public long smf42ffp() {
        return Util.ConvertUnsignedBinary4(this.data, 676);
    }

    public long smf42ffq() {
        return Util.ConvertUnsignedBinary8(this.data, 680);
    }

    public BigInteger smf42ffqAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 680);
    }

    public long smf42ffr() {
        return Util.ConvertUnsignedBinary4(this.data, 688);
    }

    public long smf42ffs() {
        return Util.ConvertUnsignedBinary4(this.data, 692);
    }

    public long smf42fft() {
        return Util.ConvertUnsignedBinary8(this.data, 696);
    }

    public BigInteger smf42fftAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 696);
    }

    public long smf42ffu() {
        return Util.ConvertUnsignedBinary8(this.data, 704);
    }

    public BigInteger smf42ffuAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 704);
    }

    public Duration smf42ffw() {
        return Util.Binary8MSSeconds(this.data, 728);
    }

    public double smf42ffwSeconds() {
        return Util.ToSeconds(this.smf42ffw());
    }

    public BigInteger smf42ffwRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 728);
    }

    public Duration smf42ffx() {
        return Util.Binary4MS(this.data, 736);
    }

    public double smf42ffxSeconds() {
        return Util.ToSeconds(this.smf42ffx());
    }

    public long smf42ffxRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 736);
    }

    public Duration smf42ffy() {
        return Util.Binary4MS(this.data, 740);
    }

    public double smf42ffySeconds() {
        return Util.ToSeconds(this.smf42ffy());
    }

    public long smf42ffyRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 740);
    }

    public long smf42fga() {
        return Util.ConvertUnsignedBinary4(this.data, 784);
    }

    public long smf42fgb() {
        return Util.ConvertUnsignedBinary4(this.data, 788);
    }

    public long smf42fgc() {
        return Util.ConvertUnsignedBinary4(this.data, 792);
    }

    public long smf42fgd() {
        return Util.ConvertUnsignedBinary4(this.data, 796);
    }

    public long smf42fge() {
        return Util.ConvertUnsignedBinary4(this.data, 800);
    }

    public long smf42fgf() {
        return Util.ConvertUnsignedBinary4(this.data, 804);
    }

    public long smf42fgg() {
        return Util.ConvertUnsignedBinary4(this.data, 808);
    }

    public long smf42fgh() {
        return Util.ConvertUnsignedBinary4(this.data, 812);
    }

    public long smf42fgi() {
        return Util.ConvertUnsignedBinary4(this.data, 816);
    }

    public long smf42fgj() {
        return Util.ConvertUnsignedBinary4(this.data, 820);
    }

    public long smf42fgk() {
        return Util.ConvertUnsignedBinary4(this.data, 824);
    }

    public long smf42fgl() {
        return Util.ConvertUnsignedBinary4(this.data, 828);
    }

    public long smf42fgm() {
        return Util.ConvertUnsignedBinary4(this.data, 832);
    }

    public long smf42fgn() {
        return Util.ConvertUnsignedBinary4(this.data, 836);
    }

    public long smf42fgo() {
        return Util.ConvertUnsignedBinary4(this.data, 840);
    }

    public long smf42fgp() {
        return Util.ConvertUnsignedBinary4(this.data, 844);
    }

    public long smf42fgq() {
        return Util.ConvertUnsignedBinary8(this.data, 848);
    }

    public BigInteger smf42fgqAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 848);
    }

    public long smf42fgr() {
        return Util.ConvertUnsignedBinary4(this.data, 856);
    }

    public long smf42fgs() {
        return Util.ConvertUnsignedBinary4(this.data, 860);
    }

    public long smf42fgt() {
        return Util.ConvertUnsignedBinary8(this.data, 864);
    }

    public BigInteger smf42fgtAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 864);
    }

    public long smf42fgu() {
        return Util.ConvertUnsignedBinary8(this.data, 872);
    }

    public BigInteger smf42fguAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 872);
    }

    public Duration smf42fgw() {
        return Util.Binary8MSSeconds(this.data, 896);
    }

    public double smf42fgwSeconds() {
        return Util.ToSeconds(this.smf42fgw());
    }

    public BigInteger smf42fgwRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 896);
    }

    public Duration smf42fgx() {
        return Util.Binary4MS(this.data, 904);
    }

    public double smf42fgxSeconds() {
        return Util.ToSeconds(this.smf42fgx());
    }

    public long smf42fgxRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 904);
    }

    public Duration smf42fgy() {
        return Util.Binary4MS(this.data, 908);
    }

    public double smf42fgySeconds() {
        return Util.ToSeconds(this.smf42fgy());
    }

    public long smf42fgyRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 908);
    }

    public long smf42fha() {
        return Util.ConvertUnsignedBinary4(this.data, 952);
    }

    public long smf42fhb() {
        return Util.ConvertUnsignedBinary4(this.data, 956);
    }

    public long smf42fhc() {
        return Util.ConvertUnsignedBinary4(this.data, 960);
    }

    public long smf42fhd() {
        return Util.ConvertUnsignedBinary4(this.data, 964);
    }

    public long smf42fhe() {
        return Util.ConvertUnsignedBinary4(this.data, 968);
    }

    public long smf42fhf() {
        return Util.ConvertUnsignedBinary4(this.data, 972);
    }

    public long smf42fhg() {
        return Util.ConvertUnsignedBinary4(this.data, 976);
    }

    public long smf42fhh() {
        return Util.ConvertUnsignedBinary4(this.data, 980);
    }

    public long smf42fhi() {
        return Util.ConvertUnsignedBinary4(this.data, 984);
    }

    public long smf42fhj() {
        return Util.ConvertUnsignedBinary4(this.data, 988);
    }

    public long smf42fhk() {
        return Util.ConvertUnsignedBinary4(this.data, 992);
    }

    public long smf42fhl() {
        return Util.ConvertUnsignedBinary4(this.data, 996);
    }

    public long smf42fhm() {
        return Util.ConvertUnsignedBinary4(this.data, 1000);
    }

    public long smf42fhn() {
        return Util.ConvertUnsignedBinary4(this.data, 1004);
    }

    public long smf42fho() {
        return Util.ConvertUnsignedBinary4(this.data, 1008);
    }

    public long smf42fhp() {
        return Util.ConvertUnsignedBinary4(this.data, 1012);
    }

    public long smf42fhq() {
        return Util.ConvertUnsignedBinary8(this.data, 1016);
    }

    public BigInteger smf42fhqAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 1016);
    }

    public long smf42fhr() {
        return Util.ConvertUnsignedBinary4(this.data, 1024);
    }

    public long smf42fhs() {
        return Util.ConvertUnsignedBinary4(this.data, 1028);
    }

    public long smf42fht() {
        return Util.ConvertUnsignedBinary8(this.data, 1032);
    }

    public BigInteger smf42fhtAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 1032);
    }

    public long smf42fhu() {
        return Util.ConvertUnsignedBinary8(this.data, 1040);
    }

    public BigInteger smf42fhuAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 1040);
    }

    public Duration smf42fhw() {
        return Util.Binary8MSSeconds(this.data, 1064);
    }

    public double smf42fhwSeconds() {
        return Util.ToSeconds(this.smf42fhw());
    }

    public BigInteger smf42fhwRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 1064);
    }

    public Duration smf42fhx() {
        return Util.Binary4MS(this.data, 1072);
    }

    public double smf42fhxSeconds() {
        return Util.ToSeconds(this.smf42fhx());
    }

    public long smf42fhxRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 1072);
    }

    public Duration smf42fhy() {
        return Util.Binary4MS(this.data, 1076);
    }

    public double smf42fhySeconds() {
        return Util.ToSeconds(this.smf42fhy());
    }

    public long smf42fhyRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 1076);
    }

    public long smf42foa() {
        return Util.ConvertUnsignedBinary4(this.data, 1120);
    }

    public long smf42fob() {
        return Util.ConvertUnsignedBinary4(this.data, 1124);
    }

    public long smf42foc() {
        return Util.ConvertUnsignedBinary4(this.data, 1128);
    }

    public long smf42fod() {
        return Util.ConvertUnsignedBinary4(this.data, 1132);
    }

    public long smf42foe() {
        return Util.ConvertUnsignedBinary4(this.data, 1136);
    }

    public long smf42fof() {
        return Util.ConvertUnsignedBinary4(this.data, 1140);
    }

    public long smf42fua() {
        return Util.ConvertUnsignedBinary4(this.data, 1144);
    }

    public long smf42fub() {
        return Util.ConvertUnsignedBinary4(this.data, 1148);
    }

    public long smf42foh() {
        return Util.ConvertUnsignedBinary4(this.data, 1152);
    }

    public long smf42foi() {
        return Util.ConvertUnsignedBinary4(this.data, 1156);
    }

    public long smf42foj() {
        return Util.ConvertUnsignedBinary4(this.data, 1160);
    }

    public long smf42fok() {
        return Util.ConvertUnsignedBinary4(this.data, 1164);
    }

    public long smf42fol() {
        return Util.ConvertUnsignedBinary4(this.data, 1168);
    }

    public long smf42fom() {
        return Util.ConvertUnsignedBinary4(this.data, 1172);
    }

    public long smf42fon() {
        return Util.ConvertUnsignedBinary4(this.data, 1176);
    }

    public long smf42foo() {
        return Util.ConvertUnsignedBinary4(this.data, 1180);
    }

    public long smf42fop() {
        return Util.ConvertUnsignedBinary4(this.data, 1184);
    }

    public long smf42foq() {
        return Util.ConvertUnsignedBinary4(this.data, 1188);
    }

    public long smf42for() {
        return Util.ConvertUnsignedBinary4(this.data, 1192);
    }

    public long smf42fos() {
        return Util.ConvertUnsignedBinary4(this.data, 1196);
    }

    public long smf42fot() {
        return Util.ConvertUnsignedBinary4(this.data, 1200);
    }

    public long smf42fou() {
        return Util.ConvertUnsignedBinary4(this.data, 1204);
    }

    public long smf42fov() {
        return Util.ConvertUnsignedBinary4(this.data, 1208);
    }

    public long smf42fow() {
        return Util.ConvertUnsignedBinary4(this.data, 1212);
    }

    public long smf42fud() {
        return Util.ConvertUnsignedBinary4(this.data, 1216);
    }

    public long smf42fue() {
        return Util.ConvertUnsignedBinary4(this.data, 1220);
    }

    public long smf42fuf() {
        return Util.ConvertUnsignedBinary4(this.data, 1224);
    }

    public long smf42fug() {
        return Util.ConvertUnsignedBinary4(this.data, 1228);
    }

    public long smf42fph() {
        return Util.ConvertUnsignedBinary4(this.data, 1232);
    }

    public long smf42fpi() {
        return Util.ConvertUnsignedBinary4(this.data, 1236);
    }

    public long smf42fpj() {
        return Util.ConvertUnsignedBinary4(this.data, 1240);
    }

    public long smf42fpk() {
        return Util.ConvertUnsignedBinary4(this.data, 1244);
    }

    public Duration smf42fpr() {
        return Util.Binary8MSSeconds(this.data, 1248);
    }

    public double smf42fprSeconds() {
        return Util.ToSeconds(this.smf42fpr());
    }

    public BigInteger smf42fprRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 1248);
    }

    public long smf42fps() {
        return Util.ConvertUnsignedBinary4(this.data, 1256);
    }

    public Duration smf42fpu() {
        return Util.Binary4MS(this.data, 1264);
    }

    public double smf42fpuSeconds() {
        return Util.ToSeconds(this.smf42fpu());
    }

    public long smf42fpuRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 1264);
    }

    public Duration smf42fpv() {
        return Util.Binary4MS(this.data, 1268);
    }

    public double smf42fpvSeconds() {
        return Util.ToSeconds(this.smf42fpv());
    }

    public long smf42fpvRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 1268);
    }

    public String smf42fai() {
        return Util.ConvertEbcdic(this.data, 1280, 16);
    }

    public String smf42faj() {
        return Util.ConvertEbcdic(this.data, 1296, 8);
    }

    public static StorageClassSummaryBelowBar create(byte[] Data2, int offset, int length) {
        return new StorageClassSummaryBelowBar(Data2, offset, length);
    }

    static enum Field {
        smf42faa(0, 4),
        smf42f00(4, 12),
        smf42fab(16, 2),
        smf42fac(18, 0),
        smf42f01(48, 2),
        smf42fad(50, 0),
        smf42fae(80, 4),
        smf42faf(84, 4),
        smf42fag(88, 4),
        smf42f02(92, 2),
        smf42f12(94, 2),
        smf42fy3(103, 1),
        smf42fsa(104, 4),
        smf42fsb(108, 4),
        smf42fca(112, 4),
        smf42fcb(116, 4),
        smf42fcc(120, 4),
        smf42fcd(124, 4),
        smf42fce(128, 4),
        smf42fcf(132, 4),
        smf42fcg(136, 4),
        smf42fch(140, 4),
        smf42fci(144, 4),
        smf42fcj(148, 4),
        smf42fck(152, 4),
        smf42fcl(156, 4),
        smf42fcm(160, 4),
        smf42fcn(164, 4),
        smf42fco(168, 4),
        smf42fcp(172, 4),
        smf42fcq(176, 8),
        smf42fcr(184, 4),
        smf42fcs(188, 4),
        smf42fct(192, 8),
        smf42fcu(200, 8),
        smf42fcw(224, 8),
        smf42fcx(232, 4),
        smf42fcy(236, 4),
        smf42fda(280, 4),
        smf42fdb(284, 4),
        smf42fdc(288, 4),
        smf42fdd(292, 4),
        smf42fde(296, 4),
        smf42fdf(300, 4),
        smf42fdg(304, 4),
        smf42fdh(308, 4),
        smf42fdi(312, 4),
        smf42fdj(316, 4),
        smf42fdk(320, 4),
        smf42fdl(324, 4),
        smf42fdm(328, 4),
        smf42fdn(332, 4),
        smf42fdo(336, 4),
        smf42fdp(340, 4),
        smf42fdq(344, 8),
        smf42fdr(352, 4),
        smf42fds(356, 4),
        smf42fdt(360, 8),
        smf42fdu(368, 8),
        smf42fdw(392, 8),
        smf42fdx(400, 4),
        smf42fdy(404, 4),
        smf42fea(448, 4),
        smf42feb(452, 4),
        smf42fec(456, 4),
        smf42fed(460, 4),
        smf42fee(464, 4),
        smf42fef(468, 4),
        smf42feg(472, 4),
        smf42feh(476, 4),
        smf42fei(480, 4),
        smf42fej(484, 4),
        smf42fek(488, 4),
        smf42fel(492, 4),
        smf42fem(496, 4),
        smf42fen(500, 4),
        smf42feo(504, 4),
        smf42fep(508, 4),
        smf42feq(512, 8),
        smf42fer(520, 4),
        smf42fes(524, 4),
        smf42fet(528, 8),
        smf42feu(536, 8),
        smf42few(560, 8),
        smf42fex(568, 4),
        smf42fey(572, 4),
        smf42ffa(616, 4),
        smf42ffb(620, 4),
        smf42ffc(624, 4),
        smf42ffd(628, 4),
        smf42ffe(632, 4),
        smf42fff(636, 4),
        smf42ffg(640, 4),
        smf42ffh(644, 4),
        smf42ffi(648, 4),
        smf42ffj(652, 4),
        smf42ffk(656, 4),
        smf42ffl(660, 4),
        smf42ffm(664, 4),
        smf42ffn(668, 4),
        smf42ffo(672, 4),
        smf42ffp(676, 4),
        smf42ffq(680, 8),
        smf42ffr(688, 4),
        smf42ffs(692, 4),
        smf42fft(696, 8),
        smf42ffu(704, 8),
        smf42ffw(728, 8),
        smf42ffx(736, 4),
        smf42ffy(740, 4),
        smf42fga(784, 4),
        smf42fgb(788, 4),
        smf42fgc(792, 4),
        smf42fgd(796, 4),
        smf42fge(800, 4),
        smf42fgf(804, 4),
        smf42fgg(808, 4),
        smf42fgh(812, 4),
        smf42fgi(816, 4),
        smf42fgj(820, 4),
        smf42fgk(824, 4),
        smf42fgl(828, 4),
        smf42fgm(832, 4),
        smf42fgn(836, 4),
        smf42fgo(840, 4),
        smf42fgp(844, 4),
        smf42fgq(848, 8),
        smf42fgr(856, 4),
        smf42fgs(860, 4),
        smf42fgt(864, 8),
        smf42fgu(872, 8),
        smf42fgw(896, 8),
        smf42fgx(904, 4),
        smf42fgy(908, 4),
        smf42fha(952, 4),
        smf42fhb(956, 4),
        smf42fhc(960, 4),
        smf42fhd(964, 4),
        smf42fhe(968, 4),
        smf42fhf(972, 4),
        smf42fhg(976, 4),
        smf42fhh(980, 4),
        smf42fhi(984, 4),
        smf42fhj(988, 4),
        smf42fhk(992, 4),
        smf42fhl(996, 4),
        smf42fhm(1000, 4),
        smf42fhn(1004, 4),
        smf42fho(1008, 4),
        smf42fhp(1012, 4),
        smf42fhq(1016, 8),
        smf42fhr(1024, 4),
        smf42fhs(1028, 4),
        smf42fht(1032, 8),
        smf42fhu(1040, 8),
        smf42fhw(1064, 8),
        smf42fhx(1072, 4),
        smf42fhy(1076, 4),
        smf42foa(1120, 4),
        smf42fob(1124, 4),
        smf42foc(1128, 4),
        smf42fod(1132, 4),
        smf42foe(1136, 4),
        smf42fof(1140, 4),
        smf42fua(1144, 4),
        smf42fub(1148, 4),
        smf42foh(1152, 4),
        smf42foi(1156, 4),
        smf42foj(1160, 4),
        smf42fok(1164, 4),
        smf42fol(1168, 4),
        smf42fom(1172, 4),
        smf42fon(1176, 4),
        smf42foo(1180, 4),
        smf42fop(1184, 4),
        smf42foq(1188, 4),
        smf42for(1192, 4),
        smf42fos(1196, 4),
        smf42fot(1200, 4),
        smf42fou(1204, 4),
        smf42fov(1208, 4),
        smf42fow(1212, 4),
        smf42fud(1216, 4),
        smf42fue(1220, 4),
        smf42fuf(1224, 4),
        smf42fug(1228, 4),
        smf42fph(1232, 4),
        smf42fpi(1236, 4),
        smf42fpj(1240, 4),
        smf42fpk(1244, 4),
        smf42fpr(1248, 8),
        smf42fps(1256, 4),
        smf42fpu(1264, 4),
        smf42fpv(1268, 4),
        smf42fai(1280, 16),
        smf42faj(1296, 8);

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

