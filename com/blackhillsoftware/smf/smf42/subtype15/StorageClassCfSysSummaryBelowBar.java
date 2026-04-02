/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42.subtype15;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;
import java.time.Duration;

public final class StorageClassCfSysSummaryBelowBar
extends SmfData {
    public static final int SMF42F1C_LEN = 168;
    public static final int SMF42F1D_LEN = 168;
    public static final int SMF42F1B_LEN = 336;
    public static final int SMF42F1F_LEN = 168;
    public static final int SMF42F1G_LEN = 168;
    public static final int SMF42F1H_LEN = 168;
    public static final int SMF42F1I_LEN = 168;
    public static final int SMF42F1E_LEN = 672;
    public static final int SMF42FX3_LEN = 128;
    public static final int SMF42FX4_LEN = 32;
    public static final int SMF420FB_LEN = 1352;

    private StorageClassCfSysSummaryBelowBar(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public Duration smf42fba() {
        return Util.Binary4_Seconds(this.data, 0);
    }

    public double smf42fbaSeconds() {
        return Util.ToSeconds(this.smf42fba());
    }

    public long smf42fbaRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public String smf42f03() {
        return Util.ConvertEbcdic(this.data, 4, 12);
    }

    public int smf42fbb() {
        return Util.ConvertUnsignedBinary2(this.data, 16);
    }

    public String smf42fbc() {
        if (this.data.length >= 18 + this.smf42fbb()) {
            return Util.ConvertEbcdic(this.data, 18, this.smf42fbb());
        }
        return null;
    }

    public int smf42f04() {
        return Util.ConvertUnsignedBinary2(this.data, 48);
    }

    public String smf42fbd() {
        if (this.data.length >= 50 + this.smf42f04()) {
            return Util.ConvertEbcdic(this.data, 50, this.smf42f04());
        }
        return null;
    }

    public String smf42fbe() {
        return Util.ConvertEbcdic(this.data, 80, 8);
    }

    public String smf42fbg() {
        return Util.ConvertEbcdic(this.data, 98, 30);
    }

    public long smf42fbh() {
        return Util.ConvertUnsignedBinary4(this.data, 128);
    }

    public long smf42fbi() {
        return Util.ConvertUnsignedBinary4(this.data, 132);
    }

    public long smf42fbj() {
        return Util.ConvertUnsignedBinary4(this.data, 136);
    }

    public int smf42fb2() {
        return Util.ConvertUnsignedBinary2(this.data, 140);
    }

    public int smf42fb3() {
        return Util.ConvertUnsignedBinary2(this.data, 142);
    }

    public long smf42fta() {
        return Util.ConvertUnsignedBinary4(this.data, 152);
    }

    public long smf42ftb() {
        return Util.ConvertUnsignedBinary4(this.data, 156);
    }

    public long smf42fia() {
        return Util.ConvertUnsignedBinary4(this.data, 160);
    }

    public long smf42fib() {
        return Util.ConvertUnsignedBinary4(this.data, 164);
    }

    public long smf42fic() {
        return Util.ConvertUnsignedBinary4(this.data, 168);
    }

    public long smf42fid() {
        return Util.ConvertUnsignedBinary4(this.data, 172);
    }

    public long smf42fie() {
        return Util.ConvertUnsignedBinary4(this.data, 176);
    }

    public long smf42fif() {
        return Util.ConvertUnsignedBinary4(this.data, 180);
    }

    public long smf42fig() {
        return Util.ConvertUnsignedBinary4(this.data, 184);
    }

    public long smf42fih() {
        return Util.ConvertUnsignedBinary4(this.data, 188);
    }

    public long smf42fii() {
        return Util.ConvertUnsignedBinary4(this.data, 192);
    }

    public long smf42fij() {
        return Util.ConvertUnsignedBinary4(this.data, 196);
    }

    public long smf42fik() {
        return Util.ConvertUnsignedBinary4(this.data, 200);
    }

    public long smf42fil() {
        return Util.ConvertUnsignedBinary4(this.data, 204);
    }

    public long smf42fim() {
        return Util.ConvertUnsignedBinary4(this.data, 208);
    }

    public long smf42fin() {
        return Util.ConvertUnsignedBinary4(this.data, 212);
    }

    public long smf42fio() {
        return Util.ConvertUnsignedBinary4(this.data, 216);
    }

    public long smf42fip() {
        return Util.ConvertUnsignedBinary4(this.data, 220);
    }

    public long smf42fiq() {
        return Util.ConvertUnsignedBinary8(this.data, 224);
    }

    public BigInteger smf42fiqAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 224);
    }

    public long smf42fir() {
        return Util.ConvertUnsignedBinary4(this.data, 232);
    }

    public long smf42fis() {
        return Util.ConvertUnsignedBinary4(this.data, 236);
    }

    public long smf42fit() {
        return Util.ConvertUnsignedBinary8(this.data, 240);
    }

    public BigInteger smf42fitAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 240);
    }

    public long smf42fiu() {
        return Util.ConvertUnsignedBinary8(this.data, 248);
    }

    public BigInteger smf42fiuAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 248);
    }

    public Duration smf42fiw() {
        return Util.Binary8MSSeconds(this.data, 272);
    }

    public double smf42fiwSeconds() {
        return Util.ToSeconds(this.smf42fiw());
    }

    public BigInteger smf42fiwRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 272);
    }

    public Duration smf42fix() {
        return Util.Binary4MS(this.data, 280);
    }

    public double smf42fixSeconds() {
        return Util.ToSeconds(this.smf42fix());
    }

    public long smf42fixRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 280);
    }

    public Duration smf42fiy() {
        return Util.Binary4MS(this.data, 284);
    }

    public double smf42fiySeconds() {
        return Util.ToSeconds(this.smf42fiy());
    }

    public long smf42fiyRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 284);
    }

    public long smf42fja() {
        return Util.ConvertUnsignedBinary4(this.data, 328);
    }

    public long smf42fjb() {
        return Util.ConvertUnsignedBinary4(this.data, 332);
    }

    public long smf42fjc() {
        return Util.ConvertUnsignedBinary4(this.data, 336);
    }

    public long smf42fjd() {
        return Util.ConvertUnsignedBinary4(this.data, 340);
    }

    public long smf42fje() {
        return Util.ConvertUnsignedBinary4(this.data, 344);
    }

    public long smf42fjf() {
        return Util.ConvertUnsignedBinary4(this.data, 348);
    }

    public long smf42fjg() {
        return Util.ConvertUnsignedBinary4(this.data, 352);
    }

    public long smf42fjh() {
        return Util.ConvertUnsignedBinary4(this.data, 356);
    }

    public long smf42fji() {
        return Util.ConvertUnsignedBinary4(this.data, 360);
    }

    public long smf42fjj() {
        return Util.ConvertUnsignedBinary4(this.data, 364);
    }

    public long smf42fjk() {
        return Util.ConvertUnsignedBinary4(this.data, 368);
    }

    public long smf42fjl() {
        return Util.ConvertUnsignedBinary4(this.data, 372);
    }

    public long smf42fjm() {
        return Util.ConvertUnsignedBinary4(this.data, 376);
    }

    public long smf42fjn() {
        return Util.ConvertUnsignedBinary4(this.data, 380);
    }

    public long smf42fjo() {
        return Util.ConvertUnsignedBinary4(this.data, 384);
    }

    public long smf42fjp() {
        return Util.ConvertUnsignedBinary4(this.data, 388);
    }

    public long smf42fjq() {
        return Util.ConvertUnsignedBinary8(this.data, 392);
    }

    public BigInteger smf42fjqAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 392);
    }

    public long smf42fjr() {
        return Util.ConvertUnsignedBinary4(this.data, 400);
    }

    public long smf42fjs() {
        return Util.ConvertUnsignedBinary4(this.data, 404);
    }

    public long smf42fjt() {
        return Util.ConvertUnsignedBinary8(this.data, 408);
    }

    public BigInteger smf42fjtAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 408);
    }

    public long smf42fju() {
        return Util.ConvertUnsignedBinary8(this.data, 416);
    }

    public BigInteger smf42fjuAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 416);
    }

    public Duration smf42fjw() {
        return Util.Binary8MSSeconds(this.data, 440);
    }

    public double smf42fjwSeconds() {
        return Util.ToSeconds(this.smf42fjw());
    }

    public BigInteger smf42fjwRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 440);
    }

    public Duration smf42fjx() {
        return Util.Binary4MS(this.data, 448);
    }

    public double smf42fjxSeconds() {
        return Util.ToSeconds(this.smf42fjx());
    }

    public long smf42fjxRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 448);
    }

    public Duration smf42fjy() {
        return Util.Binary4MS(this.data, 452);
    }

    public double smf42fjySeconds() {
        return Util.ToSeconds(this.smf42fjy());
    }

    public long smf42fjyRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 452);
    }

    public long smf42fka() {
        return Util.ConvertUnsignedBinary4(this.data, 496);
    }

    public long smf42fkb() {
        return Util.ConvertUnsignedBinary4(this.data, 500);
    }

    public long smf42fkc() {
        return Util.ConvertUnsignedBinary4(this.data, 504);
    }

    public long smf42fkd() {
        return Util.ConvertUnsignedBinary4(this.data, 508);
    }

    public long smf42fke() {
        return Util.ConvertUnsignedBinary4(this.data, 512);
    }

    public long smf42fkf() {
        return Util.ConvertUnsignedBinary4(this.data, 516);
    }

    public long smf42fkg() {
        return Util.ConvertUnsignedBinary4(this.data, 520);
    }

    public long smf42fkh() {
        return Util.ConvertUnsignedBinary4(this.data, 524);
    }

    public long smf42fki() {
        return Util.ConvertUnsignedBinary4(this.data, 528);
    }

    public long smf42fkj() {
        return Util.ConvertUnsignedBinary4(this.data, 532);
    }

    public long smf42fkk() {
        return Util.ConvertUnsignedBinary4(this.data, 536);
    }

    public long smf42fkl() {
        return Util.ConvertUnsignedBinary4(this.data, 540);
    }

    public long smf42fkm() {
        return Util.ConvertUnsignedBinary4(this.data, 544);
    }

    public long smf42fkn() {
        return Util.ConvertUnsignedBinary4(this.data, 548);
    }

    public long smf42fko() {
        return Util.ConvertUnsignedBinary4(this.data, 552);
    }

    public long smf42fkp() {
        return Util.ConvertUnsignedBinary4(this.data, 556);
    }

    public long smf42fkq() {
        return Util.ConvertUnsignedBinary8(this.data, 560);
    }

    public BigInteger smf42fkqAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 560);
    }

    public long smf42fkr() {
        return Util.ConvertUnsignedBinary4(this.data, 568);
    }

    public long smf42fks() {
        return Util.ConvertUnsignedBinary4(this.data, 572);
    }

    public long smf42fkt() {
        return Util.ConvertUnsignedBinary8(this.data, 576);
    }

    public BigInteger smf42fktAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 576);
    }

    public long smf42fku() {
        return Util.ConvertUnsignedBinary8(this.data, 584);
    }

    public BigInteger smf42fkuAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 584);
    }

    public Duration smf42fkw() {
        return Util.Binary8MSSeconds(this.data, 608);
    }

    public double smf42fkwSeconds() {
        return Util.ToSeconds(this.smf42fkw());
    }

    public BigInteger smf42fkwRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 608);
    }

    public Duration smf42fkx() {
        return Util.Binary4MS(this.data, 616);
    }

    public double smf42fkxSeconds() {
        return Util.ToSeconds(this.smf42fkx());
    }

    public long smf42fkxRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 616);
    }

    public Duration smf42fky() {
        return Util.Binary4MS(this.data, 620);
    }

    public double smf42fkySeconds() {
        return Util.ToSeconds(this.smf42fky());
    }

    public long smf42fkyRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 620);
    }

    public long smf42fla() {
        return Util.ConvertUnsignedBinary4(this.data, 664);
    }

    public long smf42flb() {
        return Util.ConvertUnsignedBinary4(this.data, 668);
    }

    public long smf42flc() {
        return Util.ConvertUnsignedBinary4(this.data, 672);
    }

    public long smf42fld() {
        return Util.ConvertUnsignedBinary4(this.data, 676);
    }

    public long smf42fle() {
        return Util.ConvertUnsignedBinary4(this.data, 680);
    }

    public long smf42flf() {
        return Util.ConvertUnsignedBinary4(this.data, 684);
    }

    public long smf42fl6() {
        return Util.ConvertUnsignedBinary4(this.data, 688);
    }

    public long smf42flh() {
        return Util.ConvertUnsignedBinary4(this.data, 692);
    }

    public long smf42fli() {
        return Util.ConvertUnsignedBinary4(this.data, 696);
    }

    public long smf42flj() {
        return Util.ConvertUnsignedBinary4(this.data, 700);
    }

    public long smf42flk() {
        return Util.ConvertUnsignedBinary4(this.data, 704);
    }

    public long smf42fll() {
        return Util.ConvertUnsignedBinary4(this.data, 708);
    }

    public long smf42flm() {
        return Util.ConvertUnsignedBinary4(this.data, 712);
    }

    public long smf42fln() {
        return Util.ConvertUnsignedBinary4(this.data, 716);
    }

    public long smf42flo() {
        return Util.ConvertUnsignedBinary4(this.data, 720);
    }

    public long smf42flp() {
        return Util.ConvertUnsignedBinary4(this.data, 724);
    }

    public long smf42flq() {
        return Util.ConvertUnsignedBinary8(this.data, 728);
    }

    public BigInteger smf42flqAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 728);
    }

    public long smf42flr() {
        return Util.ConvertUnsignedBinary4(this.data, 736);
    }

    public long smf42fls() {
        return Util.ConvertUnsignedBinary4(this.data, 740);
    }

    public long smf42flt() {
        return Util.ConvertUnsignedBinary8(this.data, 744);
    }

    public BigInteger smf42fltAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 744);
    }

    public long smf42flu() {
        return Util.ConvertUnsignedBinary8(this.data, 752);
    }

    public BigInteger smf42fluAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 752);
    }

    public Duration smf42flw() {
        return Util.Binary8MSSeconds(this.data, 776);
    }

    public double smf42flwSeconds() {
        return Util.ToSeconds(this.smf42flw());
    }

    public BigInteger smf42flwRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 776);
    }

    public Duration smf42flx() {
        return Util.Binary4MS(this.data, 784);
    }

    public double smf42flxSeconds() {
        return Util.ToSeconds(this.smf42flx());
    }

    public long smf42flxRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 784);
    }

    public Duration smf42fly() {
        return Util.Binary4MS(this.data, 788);
    }

    public double smf42flySeconds() {
        return Util.ToSeconds(this.smf42fly());
    }

    public long smf42flyRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 788);
    }

    public long smf42fma() {
        return Util.ConvertUnsignedBinary4(this.data, 832);
    }

    public long smf42fmb() {
        return Util.ConvertUnsignedBinary4(this.data, 836);
    }

    public long smf42fmc() {
        return Util.ConvertUnsignedBinary4(this.data, 840);
    }

    public long smf42fmd() {
        return Util.ConvertUnsignedBinary4(this.data, 844);
    }

    public long smf42fme() {
        return Util.ConvertUnsignedBinary4(this.data, 848);
    }

    public long smf42fmf() {
        return Util.ConvertUnsignedBinary4(this.data, 852);
    }

    public long smf42fmg() {
        return Util.ConvertUnsignedBinary4(this.data, 856);
    }

    public long smf42fmh() {
        return Util.ConvertUnsignedBinary4(this.data, 860);
    }

    public long smf42fmi() {
        return Util.ConvertUnsignedBinary4(this.data, 864);
    }

    public long smf42fmj() {
        return Util.ConvertUnsignedBinary4(this.data, 868);
    }

    public long smf42fmk() {
        return Util.ConvertUnsignedBinary4(this.data, 872);
    }

    public long smf42fml() {
        return Util.ConvertUnsignedBinary4(this.data, 876);
    }

    public long smf42fmm() {
        return Util.ConvertUnsignedBinary4(this.data, 880);
    }

    public long smf42fmn() {
        return Util.ConvertUnsignedBinary4(this.data, 884);
    }

    public long smf42fmo() {
        return Util.ConvertUnsignedBinary4(this.data, 888);
    }

    public long smf42fmp() {
        return Util.ConvertUnsignedBinary4(this.data, 892);
    }

    public long smf42fmq() {
        return Util.ConvertUnsignedBinary8(this.data, 896);
    }

    public BigInteger smf42fmqAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 896);
    }

    public long smf42fmr() {
        return Util.ConvertUnsignedBinary4(this.data, 904);
    }

    public long smf42fms() {
        return Util.ConvertUnsignedBinary4(this.data, 908);
    }

    public long smf42fmt() {
        return Util.ConvertUnsignedBinary8(this.data, 912);
    }

    public BigInteger smf42fmtAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 912);
    }

    public long smf42fmu() {
        return Util.ConvertUnsignedBinary8(this.data, 920);
    }

    public BigInteger smf42fmuAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 920);
    }

    public Duration smf42fmw() {
        return Util.Binary8MSSeconds(this.data, 944);
    }

    public double smf42fmwSeconds() {
        return Util.ToSeconds(this.smf42fmw());
    }

    public BigInteger smf42fmwRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 944);
    }

    public Duration smf42fmx() {
        return Util.Binary4MS(this.data, 952);
    }

    public double smf42fmxSeconds() {
        return Util.ToSeconds(this.smf42fmx());
    }

    public long smf42fmxRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 952);
    }

    public Duration smf42fmy() {
        return Util.Binary4MS(this.data, 956);
    }

    public double smf42fmySeconds() {
        return Util.ToSeconds(this.smf42fmy());
    }

    public long smf42fmyRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 956);
    }

    public long smf42fna() {
        return Util.ConvertUnsignedBinary4(this.data, 1000);
    }

    public long smf42fnb() {
        return Util.ConvertUnsignedBinary4(this.data, 1004);
    }

    public long smf42fnc() {
        return Util.ConvertUnsignedBinary4(this.data, 1008);
    }

    public long smf42fnd() {
        return Util.ConvertUnsignedBinary4(this.data, 1012);
    }

    public long smf42fne() {
        return Util.ConvertUnsignedBinary4(this.data, 1016);
    }

    public long smf42fnf() {
        return Util.ConvertUnsignedBinary4(this.data, 1020);
    }

    public long smf42fng() {
        return Util.ConvertUnsignedBinary4(this.data, 1024);
    }

    public long smf42fnh() {
        return Util.ConvertUnsignedBinary4(this.data, 1028);
    }

    public long smf42fni() {
        return Util.ConvertUnsignedBinary4(this.data, 1032);
    }

    public long smf42fnj() {
        return Util.ConvertUnsignedBinary4(this.data, 1036);
    }

    public long smf42fnk() {
        return Util.ConvertUnsignedBinary4(this.data, 1040);
    }

    public long smf42fnl() {
        return Util.ConvertUnsignedBinary4(this.data, 1044);
    }

    public long smf42fnm() {
        return Util.ConvertUnsignedBinary4(this.data, 1048);
    }

    public long smf42fnn() {
        return Util.ConvertUnsignedBinary4(this.data, 1052);
    }

    public long smf42fno() {
        return Util.ConvertUnsignedBinary4(this.data, 1056);
    }

    public long smf42fnp() {
        return Util.ConvertUnsignedBinary4(this.data, 1060);
    }

    public long smf42fnq() {
        return Util.ConvertUnsignedBinary8(this.data, 1064);
    }

    public BigInteger smf42fnqAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 1064);
    }

    public long smf42fnr() {
        return Util.ConvertUnsignedBinary4(this.data, 1072);
    }

    public long smf42fns() {
        return Util.ConvertUnsignedBinary4(this.data, 1076);
    }

    public long smf42fnt() {
        return Util.ConvertUnsignedBinary8(this.data, 1080);
    }

    public BigInteger smf42fntAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 1080);
    }

    public long smf42fnu() {
        return Util.ConvertUnsignedBinary8(this.data, 1088);
    }

    public BigInteger smf42fnuAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 1088);
    }

    public Duration smf42fnw() {
        return Util.Binary8MSSeconds(this.data, 1112);
    }

    public double smf42fnwSeconds() {
        return Util.ToSeconds(this.smf42fnw());
    }

    public BigInteger smf42fnwRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 1112);
    }

    public Duration smf42fnx() {
        return Util.Binary4MS(this.data, 1120);
    }

    public double smf42fnxSeconds() {
        return Util.ToSeconds(this.smf42fnx());
    }

    public long smf42fnxRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 1120);
    }

    public Duration smf42fny() {
        return Util.Binary4MS(this.data, 1124);
    }

    public double smf42fnySeconds() {
        return Util.ToSeconds(this.smf42fny());
    }

    public long smf42fnyRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 1124);
    }

    public long smf42fra() {
        return Util.ConvertUnsignedBinary4(this.data, 1168);
    }

    public long smf42frb() {
        return Util.ConvertUnsignedBinary4(this.data, 1172);
    }

    public long smf42frc() {
        return Util.ConvertUnsignedBinary4(this.data, 1176);
    }

    public long smf42frd() {
        return Util.ConvertUnsignedBinary4(this.data, 1180);
    }

    public long smf42fre() {
        return Util.ConvertUnsignedBinary4(this.data, 1184);
    }

    public long smf42frf() {
        return Util.ConvertUnsignedBinary4(this.data, 1188);
    }

    public long smf42fva() {
        return Util.ConvertUnsignedBinary4(this.data, 1192);
    }

    public long smf42fvb() {
        return Util.ConvertUnsignedBinary4(this.data, 1196);
    }

    public long smf42frh() {
        return Util.ConvertUnsignedBinary4(this.data, 1200);
    }

    public long smf42fri() {
        return Util.ConvertUnsignedBinary4(this.data, 1204);
    }

    public long smf42frj() {
        return Util.ConvertUnsignedBinary4(this.data, 1208);
    }

    public long smf42frk() {
        return Util.ConvertUnsignedBinary4(this.data, 1212);
    }

    public long smf42frl() {
        return Util.ConvertUnsignedBinary4(this.data, 1216);
    }

    public long smf42frm() {
        return Util.ConvertUnsignedBinary4(this.data, 1220);
    }

    public long smf42frn() {
        return Util.ConvertUnsignedBinary4(this.data, 1224);
    }

    public long smf42fro() {
        return Util.ConvertUnsignedBinary4(this.data, 1228);
    }

    public long smf42frp() {
        return Util.ConvertUnsignedBinary4(this.data, 1232);
    }

    public long smf42frq() {
        return Util.ConvertUnsignedBinary4(this.data, 1236);
    }

    public long smf42frr() {
        return Util.ConvertUnsignedBinary4(this.data, 1240);
    }

    public long smf42frs() {
        return Util.ConvertUnsignedBinary4(this.data, 1244);
    }

    public long smf42frt() {
        return Util.ConvertUnsignedBinary4(this.data, 1248);
    }

    public long smf42fru() {
        return Util.ConvertUnsignedBinary4(this.data, 1252);
    }

    public long smf42frv() {
        return Util.ConvertUnsignedBinary4(this.data, 1256);
    }

    public long smf42frw() {
        return Util.ConvertUnsignedBinary4(this.data, 1260);
    }

    public long smf42fvd() {
        return Util.ConvertUnsignedBinary4(this.data, 1264);
    }

    public long smf42fve() {
        return Util.ConvertUnsignedBinary4(this.data, 1268);
    }

    public long smf42fvf() {
        return Util.ConvertUnsignedBinary4(this.data, 1272);
    }

    public long smf42fvg() {
        return Util.ConvertUnsignedBinary4(this.data, 1276);
    }

    public long smf42fsh() {
        return Util.ConvertUnsignedBinary4(this.data, 1280);
    }

    public long SMF42FSI() {
        return Util.ConvertUnsignedBinary4(this.data, 1284);
    }

    public long smf42fsj() {
        return Util.ConvertUnsignedBinary4(this.data, 1288);
    }

    public long smf42fsk() {
        return Util.ConvertUnsignedBinary4(this.data, 1292);
    }

    public String smf42fx4() {
        return Util.ConvertEbcdic(this.data, 1296, 32);
    }

    public Duration smf42fqr() {
        return Util.Binary8MSSeconds(this.data, 1296);
    }

    public double smf42fqrSeconds() {
        return Util.ToSeconds(this.smf42fqr());
    }

    public BigInteger smf42fqrRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 1296);
    }

    public long smf42fqs() {
        return Util.ConvertUnsignedBinary4(this.data, 1304);
    }

    public Duration smf42fqu() {
        return Util.Binary4MS(this.data, 1312);
    }

    public double smf42fquSeconds() {
        return Util.ToSeconds(this.smf42fqu());
    }

    public long smf42fquRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 1312);
    }

    public Duration smf42fqv() {
        return Util.Binary4MS(this.data, 1316);
    }

    public double smf42fqvSeconds() {
        return Util.ToSeconds(this.smf42fqv());
    }

    public long smf42fqvRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 1316);
    }

    public String smf42fbm() {
        return Util.ConvertEbcdic(this.data, 1328, 16);
    }

    public String smf42fbn() {
        return Util.ConvertEbcdic(this.data, 1344, 8);
    }

    public static StorageClassCfSysSummaryBelowBar create(byte[] Data2, int offset, int length) {
        return new StorageClassCfSysSummaryBelowBar(Data2, offset, length);
    }

    static enum Field {
        smf42fba(0, 4),
        smf42f03(4, 12),
        smf42fbb(16, 2),
        smf42fbc(18, 0),
        smf42f04(48, 2),
        smf42fbd(50, 0),
        smf42fbe(80, 8),
        smf42fbg(98, 30),
        smf42fbh(128, 4),
        smf42fbi(132, 4),
        smf42fbj(136, 4),
        smf42fb2(140, 2),
        smf42fb3(142, 2),
        smf42fta(152, 4),
        smf42ftb(156, 4),
        smf42fia(160, 4),
        smf42fib(164, 4),
        smf42fic(168, 4),
        smf42fid(172, 4),
        smf42fie(176, 4),
        smf42fif(180, 4),
        smf42fig(184, 4),
        smf42fih(188, 4),
        smf42fii(192, 4),
        smf42fij(196, 4),
        smf42fik(200, 4),
        smf42fil(204, 4),
        smf42fim(208, 4),
        smf42fin(212, 4),
        smf42fio(216, 4),
        smf42fip(220, 4),
        smf42fiq(224, 8),
        smf42fir(232, 4),
        smf42fis(236, 4),
        smf42fit(240, 8),
        smf42fiu(248, 8),
        smf42fiw(272, 8),
        smf42fix(280, 4),
        smf42fiy(284, 4),
        smf42fja(328, 4),
        smf42fjb(332, 4),
        smf42fjc(336, 4),
        smf42fjd(340, 4),
        smf42fje(344, 4),
        smf42fjf(348, 4),
        smf42fjg(352, 4),
        smf42fjh(356, 4),
        smf42fji(360, 4),
        smf42fjj(364, 4),
        smf42fjk(368, 4),
        smf42fjl(372, 4),
        smf42fjm(376, 4),
        smf42fjn(380, 4),
        smf42fjo(384, 4),
        smf42fjp(388, 4),
        smf42fjq(392, 8),
        smf42fjr(400, 4),
        smf42fjs(404, 4),
        smf42fjt(408, 8),
        smf42fju(416, 8),
        smf42fjw(440, 8),
        smf42fjx(448, 4),
        smf42fjy(452, 4),
        smf42fka(496, 4),
        smf42fkb(500, 4),
        smf42fkc(504, 4),
        smf42fkd(508, 4),
        smf42fke(512, 4),
        smf42fkf(516, 4),
        smf42fkg(520, 4),
        smf42fkh(524, 4),
        smf42fki(528, 4),
        smf42fkj(532, 4),
        smf42fkk(536, 4),
        smf42fkl(540, 4),
        smf42fkm(544, 4),
        smf42fkn(548, 4),
        smf42fko(552, 4),
        smf42fkp(556, 4),
        smf42fkq(560, 8),
        smf42fkr(568, 4),
        smf42fks(572, 4),
        smf42fkt(576, 8),
        smf42fku(584, 8),
        smf42fkw(608, 8),
        smf42fkx(616, 4),
        smf42fky(620, 4),
        smf42fla(664, 4),
        smf42flb(668, 4),
        smf42flc(672, 4),
        smf42fld(676, 4),
        smf42fle(680, 4),
        smf42flf(684, 4),
        smf42fl6(688, 4),
        smf42flh(692, 4),
        smf42fli(696, 4),
        smf42flj(700, 4),
        smf42flk(704, 4),
        smf42fll(708, 4),
        smf42flm(712, 4),
        smf42fln(716, 4),
        smf42flo(720, 4),
        smf42flp(724, 4),
        smf42flq(728, 8),
        smf42flr(736, 4),
        smf42fls(740, 4),
        smf42flt(744, 8),
        smf42flu(752, 8),
        smf42flw(776, 8),
        smf42flx(784, 4),
        smf42fly(788, 4),
        smf42fma(832, 4),
        smf42fmb(836, 4),
        smf42fmc(840, 4),
        smf42fmd(844, 4),
        smf42fme(848, 4),
        smf42fmf(852, 4),
        smf42fmg(856, 4),
        smf42fmh(860, 4),
        smf42fmi(864, 4),
        smf42fmj(868, 4),
        smf42fmk(872, 4),
        smf42fml(876, 4),
        smf42fmm(880, 4),
        smf42fmn(884, 4),
        smf42fmo(888, 4),
        smf42fmp(892, 4),
        smf42fmq(896, 8),
        smf42fmr(904, 4),
        smf42fms(908, 4),
        smf42fmt(912, 8),
        smf42fmu(920, 8),
        smf42fmw(944, 8),
        smf42fmx(952, 4),
        smf42fmy(956, 4),
        smf42fna(1000, 4),
        smf42fnb(1004, 4),
        smf42fnc(1008, 4),
        smf42fnd(1012, 4),
        smf42fne(1016, 4),
        smf42fnf(1020, 4),
        smf42fng(1024, 4),
        smf42fnh(1028, 4),
        smf42fni(1032, 4),
        smf42fnj(1036, 4),
        smf42fnk(1040, 4),
        smf42fnl(1044, 4),
        smf42fnm(1048, 4),
        smf42fnn(1052, 4),
        smf42fno(1056, 4),
        smf42fnp(1060, 4),
        smf42fnq(1064, 8),
        smf42fnr(1072, 4),
        smf42fns(1076, 4),
        smf42fnt(1080, 8),
        smf42fnu(1088, 8),
        smf42fnw(1112, 8),
        smf42fnx(1120, 4),
        smf42fny(1124, 4),
        smf42fra(1168, 4),
        smf42frb(1172, 4),
        smf42frc(1176, 4),
        smf42frd(1180, 4),
        smf42fre(1184, 4),
        smf42frf(1188, 4),
        smf42fva(1192, 4),
        smf42fvb(1196, 4),
        smf42frh(1200, 4),
        smf42fri(1204, 4),
        smf42frj(1208, 4),
        smf42frk(1212, 4),
        smf42frl(1216, 4),
        smf42frm(1220, 4),
        smf42frn(1224, 4),
        smf42fro(1228, 4),
        smf42frp(1232, 4),
        smf42frq(1236, 4),
        smf42frr(1240, 4),
        smf42frs(1244, 4),
        smf42frt(1248, 4),
        smf42fru(1252, 4),
        smf42frv(1256, 4),
        smf42frw(1260, 4),
        smf42fvd(1264, 4),
        smf42fve(1268, 4),
        smf42fvf(1272, 4),
        smf42fvg(1276, 4),
        smf42fsh(1280, 4),
        SMF42FSI(1284, 4),
        smf42fsj(1288, 4),
        smf42fsk(1292, 4),
        smf42fx4(1296, 32),
        smf42fqr(1296, 8),
        smf42fqs(1304, 4),
        smf42fqu(1312, 4),
        smf42fqv(1316, 4),
        smf42fbm(1328, 16),
        smf42fbn(1344, 8);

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

