/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42.subtype16;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;
import java.time.Duration;

public final class DatasetCfSysSummaryAboveBar
extends SmfData {
    public static final int SMF2AGBI0 = Integer.MIN_VALUE;
    public static final int SMF2AGBI1 = 0x40000000;
    public static final int SMF2AG1C_LEN = 168;
    public static final int SMF2AG1D_LEN = 168;
    public static final int SMF2AG1B_LEN = 336;
    public static final int SMF2AG1F_LEN = 168;
    public static final int SMF2AG1G_LEN = 168;
    public static final int SMF2AG1H_LEN = 168;
    public static final int SMF2AG1I_LEN = 168;
    public static final int SMF2AG1E_LEN = 672;
    public static final int SMF2AGX6_LEN = 128;
    public static final int SMF2AFX8_LEN = 64;
    public static final int SMF2A0GB_LEN = 1504;

    private DatasetCfSysSummaryAboveBar(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public Duration smf2agba() {
        return Util.Binary4_Seconds(this.data, 0);
    }

    public double smf2agbaSeconds() {
        return Util.ToSeconds(this.smf2agba());
    }

    public long smf2agbaRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public String smf2agbb() {
        return Util.ConvertEbcdic(this.data, 16, 44);
    }

    public String smf2agbc() {
        return Util.ConvertEbcdic(this.data, 64, 44);
    }

    public int smf2agbd() {
        return Util.ConvertUnsignedBinary2(this.data, 112);
    }

    public String smf2agbe() {
        if (this.data.length >= 114 + this.smf2agbd()) {
            return Util.ConvertEbcdic(this.data, 114, this.smf2agbd());
        }
        return null;
    }

    public int smf2aa08() {
        return Util.ConvertUnsignedBinary2(this.data, 144);
    }

    public String smf2agbf() {
        if (this.data.length >= 146 + this.smf2aa08()) {
            return Util.ConvertEbcdic(this.data, 146, this.smf2aa08());
        }
        return null;
    }

    public String smf2agbg() {
        return Util.ConvertEbcdic(this.data, 178, 30);
    }

    public String smf2agbh() {
        return Util.ConvertEbcdic(this.data, 208, 8);
    }

    public long smf2agbi() {
        return Util.ConvertUnsignedBinary4(this.data, 224);
    }

    public boolean smf2agbi0() {
        return Util.ConvertFlag(this.data, this.smf2agbi(), Integer.MIN_VALUE);
    }

    public boolean smf2agbi1() {
        return Util.ConvertFlag(this.data, this.smf2agbi(), 0x40000000L);
    }

    public String smf2aa09() {
        return Util.ConvertEbcdic(this.data, 228, 12);
    }

    public long smf2agbk() {
        return Util.ConvertUnsignedBinary4(this.data, 240);
    }

    public long smf2agbl() {
        return Util.ConvertUnsignedBinary4(this.data, 244);
    }

    public long smf2agbm() {
        return Util.ConvertUnsignedBinary4(this.data, 248);
    }

    public int smf2agz8() {
        return Util.ConvertUnsignedBinary2(this.data, 252);
    }

    public int smf2agz9() {
        return Util.ConvertUnsignedBinary2(this.data, 254);
    }

    public String smf2agbn() {
        return Util.ConvertEbcdic(this.data, 256, 8);
    }

    public String smf2agbo() {
        return Util.ConvertEbcdic(this.data, 264, 8);
    }

    public String smf2agbp() {
        return Util.ConvertEbcdic(this.data, 272, 16);
    }

    public long smf2agia() {
        return Util.ConvertUnsignedBinary4(this.data, 288);
    }

    public long smf2agib() {
        return Util.ConvertUnsignedBinary4(this.data, 292);
    }

    public long smf2agic() {
        return Util.ConvertUnsignedBinary4(this.data, 296);
    }

    public long smf2agid() {
        return Util.ConvertUnsignedBinary4(this.data, 300);
    }

    public long smf2agie() {
        return Util.ConvertUnsignedBinary4(this.data, 304);
    }

    public long smf2agif() {
        return Util.ConvertUnsignedBinary4(this.data, 308);
    }

    public long smf2agig() {
        return Util.ConvertUnsignedBinary4(this.data, 312);
    }

    public long smf2agih() {
        return Util.ConvertUnsignedBinary4(this.data, 316);
    }

    public long smf2agii() {
        return Util.ConvertUnsignedBinary4(this.data, 320);
    }

    public long smf2agij() {
        return Util.ConvertUnsignedBinary4(this.data, 324);
    }

    public long smf2agik() {
        return Util.ConvertUnsignedBinary4(this.data, 328);
    }

    public long smf2agil() {
        return Util.ConvertUnsignedBinary4(this.data, 332);
    }

    public long smf2agim() {
        return Util.ConvertUnsignedBinary4(this.data, 336);
    }

    public long smf2agin() {
        return Util.ConvertUnsignedBinary4(this.data, 340);
    }

    public long smf2agio() {
        return Util.ConvertUnsignedBinary4(this.data, 344);
    }

    public long smf2agip() {
        return Util.ConvertUnsignedBinary4(this.data, 348);
    }

    public long smf2agiq() {
        return Util.ConvertUnsignedBinary8(this.data, 352);
    }

    public BigInteger smf2agiqAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 352);
    }

    public long smf2agir() {
        return Util.ConvertUnsignedBinary4(this.data, 360);
    }

    public long smf2agis() {
        return Util.ConvertUnsignedBinary4(this.data, 364);
    }

    public long smf2agit() {
        return Util.ConvertUnsignedBinary8(this.data, 368);
    }

    public BigInteger smf2agitAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 368);
    }

    public long smf2agiu() {
        return Util.ConvertUnsignedBinary8(this.data, 376);
    }

    public BigInteger smf2agiuAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 376);
    }

    public Duration smf2agiw() {
        return Util.Binary8MSSeconds(this.data, 400);
    }

    public double smf2agiwSeconds() {
        return Util.ToSeconds(this.smf2agiw());
    }

    public BigInteger smf2agiwRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 400);
    }

    public Duration smf2agix() {
        return Util.Binary4MS(this.data, 408);
    }

    public double smf2agixSeconds() {
        return Util.ToSeconds(this.smf2agix());
    }

    public long smf2agixRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 408);
    }

    public Duration smf2agiy() {
        return Util.Binary4MS(this.data, 412);
    }

    public double smf2agiySeconds() {
        return Util.ToSeconds(this.smf2agiy());
    }

    public long smf2agiyRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 412);
    }

    public long smf2agja() {
        return Util.ConvertUnsignedBinary4(this.data, 456);
    }

    public long smf2agjb() {
        return Util.ConvertUnsignedBinary4(this.data, 460);
    }

    public long smf2agjc() {
        return Util.ConvertUnsignedBinary4(this.data, 464);
    }

    public long smf2agjd() {
        return Util.ConvertUnsignedBinary4(this.data, 468);
    }

    public long smf2agje() {
        return Util.ConvertUnsignedBinary4(this.data, 472);
    }

    public long smf2agjf() {
        return Util.ConvertUnsignedBinary4(this.data, 476);
    }

    public long smf2agjg() {
        return Util.ConvertUnsignedBinary4(this.data, 480);
    }

    public long smf2agjh() {
        return Util.ConvertUnsignedBinary4(this.data, 484);
    }

    public long smf2agji() {
        return Util.ConvertUnsignedBinary4(this.data, 488);
    }

    public long smf2agjj() {
        return Util.ConvertUnsignedBinary4(this.data, 492);
    }

    public long smf2agjk() {
        return Util.ConvertUnsignedBinary4(this.data, 496);
    }

    public long smf2agjl() {
        return Util.ConvertUnsignedBinary4(this.data, 500);
    }

    public long smf2agjm() {
        return Util.ConvertUnsignedBinary4(this.data, 504);
    }

    public long smf2agjn() {
        return Util.ConvertUnsignedBinary4(this.data, 508);
    }

    public long smf2agjo() {
        return Util.ConvertUnsignedBinary4(this.data, 512);
    }

    public long smf2agjp() {
        return Util.ConvertUnsignedBinary4(this.data, 516);
    }

    public long smf2agjq() {
        return Util.ConvertUnsignedBinary8(this.data, 520);
    }

    public BigInteger smf2agjqAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 520);
    }

    public long smf2agjr() {
        return Util.ConvertUnsignedBinary4(this.data, 528);
    }

    public long smf2agjs() {
        return Util.ConvertUnsignedBinary4(this.data, 532);
    }

    public long smf2agjt() {
        return Util.ConvertUnsignedBinary8(this.data, 536);
    }

    public BigInteger smf2agjtAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 536);
    }

    public long smf2agju() {
        return Util.ConvertUnsignedBinary8(this.data, 544);
    }

    public BigInteger smf2agjuAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 544);
    }

    public Duration smf2agjw() {
        return Util.Binary8MSSeconds(this.data, 568);
    }

    public double smf2agjwSeconds() {
        return Util.ToSeconds(this.smf2agjw());
    }

    public BigInteger smf2agjwRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 568);
    }

    public Duration smf2agjx() {
        return Util.Binary4MS(this.data, 576);
    }

    public double smf2agjxSeconds() {
        return Util.ToSeconds(this.smf2agjx());
    }

    public long smf2agjxRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 576);
    }

    public Duration smf2agjy() {
        return Util.Binary4MS(this.data, 580);
    }

    public double smf2agjySeconds() {
        return Util.ToSeconds(this.smf2agjy());
    }

    public long smf2agjyRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 580);
    }

    public long smf2agka() {
        return Util.ConvertUnsignedBinary4(this.data, 624);
    }

    public long smf2agkb() {
        return Util.ConvertUnsignedBinary4(this.data, 628);
    }

    public long smf2agkc() {
        return Util.ConvertUnsignedBinary4(this.data, 632);
    }

    public long smf2agkd() {
        return Util.ConvertUnsignedBinary4(this.data, 636);
    }

    public long smf2agke() {
        return Util.ConvertUnsignedBinary4(this.data, 640);
    }

    public long smf2agkf() {
        return Util.ConvertUnsignedBinary4(this.data, 644);
    }

    public long smf2agkg() {
        return Util.ConvertUnsignedBinary4(this.data, 648);
    }

    public long smf2agkh() {
        return Util.ConvertUnsignedBinary4(this.data, 652);
    }

    public long smf2agki() {
        return Util.ConvertUnsignedBinary4(this.data, 656);
    }

    public long smf2agkj() {
        return Util.ConvertUnsignedBinary4(this.data, 660);
    }

    public long smf2agkk() {
        return Util.ConvertUnsignedBinary4(this.data, 664);
    }

    public long smf2agkl() {
        return Util.ConvertUnsignedBinary4(this.data, 668);
    }

    public long smf2agkm() {
        return Util.ConvertUnsignedBinary4(this.data, 672);
    }

    public long smf2agkn() {
        return Util.ConvertUnsignedBinary4(this.data, 676);
    }

    public long smf2agko() {
        return Util.ConvertUnsignedBinary4(this.data, 680);
    }

    public long smf2agkp() {
        return Util.ConvertUnsignedBinary4(this.data, 684);
    }

    public long smf2agkq() {
        return Util.ConvertUnsignedBinary8(this.data, 688);
    }

    public BigInteger smf2agkqAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 688);
    }

    public long smf2agkr() {
        return Util.ConvertUnsignedBinary4(this.data, 696);
    }

    public long smf2agks() {
        return Util.ConvertUnsignedBinary4(this.data, 700);
    }

    public long smf2agkt() {
        return Util.ConvertUnsignedBinary8(this.data, 704);
    }

    public BigInteger smf2agktAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 704);
    }

    public long smf2agku() {
        return Util.ConvertUnsignedBinary8(this.data, 712);
    }

    public BigInteger smf2agkuAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 712);
    }

    public Duration smf2agkw() {
        return Util.Binary8MSSeconds(this.data, 736);
    }

    public double smf2agkwSeconds() {
        return Util.ToSeconds(this.smf2agkw());
    }

    public BigInteger smf2agkwRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 736);
    }

    public Duration smf2agkx() {
        return Util.Binary4MS(this.data, 744);
    }

    public double smf2agkxSeconds() {
        return Util.ToSeconds(this.smf2agkx());
    }

    public long smf2agkxRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 744);
    }

    public Duration smf2agky() {
        return Util.Binary4MS(this.data, 748);
    }

    public double smf2agkySeconds() {
        return Util.ToSeconds(this.smf2agky());
    }

    public long smf2agkyRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 748);
    }

    public long smf2agla() {
        return Util.ConvertUnsignedBinary4(this.data, 792);
    }

    public long smf2aglb() {
        return Util.ConvertUnsignedBinary4(this.data, 796);
    }

    public long smf2aglc() {
        return Util.ConvertUnsignedBinary4(this.data, 800);
    }

    public long smf2agld() {
        return Util.ConvertUnsignedBinary4(this.data, 804);
    }

    public long smf2agle() {
        return Util.ConvertUnsignedBinary4(this.data, 808);
    }

    public long smf2aglf() {
        return Util.ConvertUnsignedBinary4(this.data, 812);
    }

    public long smf2aglg() {
        return Util.ConvertUnsignedBinary4(this.data, 816);
    }

    public long smf2aglh() {
        return Util.ConvertUnsignedBinary4(this.data, 820);
    }

    public long smf2agli() {
        return Util.ConvertUnsignedBinary4(this.data, 824);
    }

    public long smf2aglj() {
        return Util.ConvertUnsignedBinary4(this.data, 828);
    }

    public long smf2aglk() {
        return Util.ConvertUnsignedBinary4(this.data, 832);
    }

    public long smf2agll() {
        return Util.ConvertUnsignedBinary4(this.data, 836);
    }

    public long smf2aglm() {
        return Util.ConvertUnsignedBinary4(this.data, 840);
    }

    public long smf2agln() {
        return Util.ConvertUnsignedBinary4(this.data, 844);
    }

    public long smf2aglo() {
        return Util.ConvertUnsignedBinary4(this.data, 848);
    }

    public long smf2aglp() {
        return Util.ConvertUnsignedBinary4(this.data, 852);
    }

    public long smf2aglq() {
        return Util.ConvertUnsignedBinary8(this.data, 856);
    }

    public BigInteger smf2aglqAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 856);
    }

    public long smf2aglr() {
        return Util.ConvertUnsignedBinary4(this.data, 864);
    }

    public long smf2agls() {
        return Util.ConvertUnsignedBinary4(this.data, 868);
    }

    public long smf2aglt() {
        return Util.ConvertUnsignedBinary8(this.data, 872);
    }

    public BigInteger smf2agltAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 872);
    }

    public long smf2aglu() {
        return Util.ConvertUnsignedBinary8(this.data, 880);
    }

    public BigInteger smf2agluAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 880);
    }

    public Duration smf2aglw() {
        return Util.Binary8MSSeconds(this.data, 904);
    }

    public double smf2aglwSeconds() {
        return Util.ToSeconds(this.smf2aglw());
    }

    public BigInteger smf2aglwRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 904);
    }

    public Duration smf2aglx() {
        return Util.Binary4MS(this.data, 912);
    }

    public double smf2aglxSeconds() {
        return Util.ToSeconds(this.smf2aglx());
    }

    public long smf2aglxRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 912);
    }

    public Duration smf2agly() {
        return Util.Binary4MS(this.data, 916);
    }

    public double smf2aglySeconds() {
        return Util.ToSeconds(this.smf2agly());
    }

    public long smf2aglyRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 916);
    }

    public long smf2agma() {
        return Util.ConvertUnsignedBinary4(this.data, 960);
    }

    public long smf2agmb() {
        return Util.ConvertUnsignedBinary4(this.data, 964);
    }

    public long smf2agmc() {
        return Util.ConvertUnsignedBinary4(this.data, 968);
    }

    public long smf2agmd() {
        return Util.ConvertUnsignedBinary4(this.data, 972);
    }

    public long smf2agme() {
        return Util.ConvertUnsignedBinary4(this.data, 976);
    }

    public long smf2agmf() {
        return Util.ConvertUnsignedBinary4(this.data, 980);
    }

    public long smf2agmg() {
        return Util.ConvertUnsignedBinary4(this.data, 984);
    }

    public long smf2agmh() {
        return Util.ConvertUnsignedBinary4(this.data, 988);
    }

    public long smf2agmi() {
        return Util.ConvertUnsignedBinary4(this.data, 992);
    }

    public long smf2agmj() {
        return Util.ConvertUnsignedBinary4(this.data, 996);
    }

    public long smf2agmk() {
        return Util.ConvertUnsignedBinary4(this.data, 1000);
    }

    public long smf2agml() {
        return Util.ConvertUnsignedBinary4(this.data, 1004);
    }

    public long smf2agmm() {
        return Util.ConvertUnsignedBinary4(this.data, 1008);
    }

    public long smf2agmn() {
        return Util.ConvertUnsignedBinary4(this.data, 1012);
    }

    public long smf2agmo() {
        return Util.ConvertUnsignedBinary4(this.data, 1016);
    }

    public long smf2agmp() {
        return Util.ConvertUnsignedBinary4(this.data, 1020);
    }

    public long smf2agmq() {
        return Util.ConvertUnsignedBinary8(this.data, 1024);
    }

    public BigInteger smf2agmqAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 1024);
    }

    public long smf2agmr() {
        return Util.ConvertUnsignedBinary4(this.data, 1032);
    }

    public long smf2agms() {
        return Util.ConvertUnsignedBinary4(this.data, 1036);
    }

    public long smf2agmt() {
        return Util.ConvertUnsignedBinary8(this.data, 1040);
    }

    public BigInteger smf2agmtAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 1040);
    }

    public long smf2agmu() {
        return Util.ConvertUnsignedBinary8(this.data, 1048);
    }

    public BigInteger smf2agmuAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 1048);
    }

    public Duration smf2agmw() {
        return Util.Binary8MSSeconds(this.data, 1072);
    }

    public double smf2agmwSeconds() {
        return Util.ToSeconds(this.smf2agmw());
    }

    public BigInteger smf2agmwRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 1072);
    }

    public Duration smf2agmx() {
        return Util.Binary4MS(this.data, 1080);
    }

    public double smf2agmxSeconds() {
        return Util.ToSeconds(this.smf2agmx());
    }

    public long smf2agmxRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 1080);
    }

    public Duration smf2agmy() {
        return Util.Binary4MS(this.data, 1084);
    }

    public double smf2agmySeconds() {
        return Util.ToSeconds(this.smf2agmy());
    }

    public long smf2agmyRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 1084);
    }

    public long smf2agna() {
        return Util.ConvertUnsignedBinary4(this.data, 1128);
    }

    public long smf2agnb() {
        return Util.ConvertUnsignedBinary4(this.data, 1132);
    }

    public long smf2agnc() {
        return Util.ConvertUnsignedBinary4(this.data, 1136);
    }

    public long smf2agnd() {
        return Util.ConvertUnsignedBinary4(this.data, 1140);
    }

    public long smf2agne() {
        return Util.ConvertUnsignedBinary4(this.data, 1144);
    }

    public long smf2agnf() {
        return Util.ConvertUnsignedBinary4(this.data, 1148);
    }

    public long smf2agng() {
        return Util.ConvertUnsignedBinary4(this.data, 1152);
    }

    public long smf2agnh() {
        return Util.ConvertUnsignedBinary4(this.data, 1156);
    }

    public long smf2agni() {
        return Util.ConvertUnsignedBinary4(this.data, 1160);
    }

    public long smf2agnj() {
        return Util.ConvertUnsignedBinary4(this.data, 1164);
    }

    public long smf2agnk() {
        return Util.ConvertUnsignedBinary4(this.data, 1168);
    }

    public long smf2agnl() {
        return Util.ConvertUnsignedBinary4(this.data, 1172);
    }

    public long smf2agnm() {
        return Util.ConvertUnsignedBinary4(this.data, 1176);
    }

    public long smf2agnn() {
        return Util.ConvertUnsignedBinary4(this.data, 1180);
    }

    public long smf2agno() {
        return Util.ConvertUnsignedBinary4(this.data, 1184);
    }

    public long smf2agnp() {
        return Util.ConvertUnsignedBinary4(this.data, 1188);
    }

    public long smf2agnq() {
        return Util.ConvertUnsignedBinary8(this.data, 1192);
    }

    public BigInteger smf2agnqAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 1192);
    }

    public long smf2agnr() {
        return Util.ConvertUnsignedBinary4(this.data, 1200);
    }

    public long smf2agns() {
        return Util.ConvertUnsignedBinary4(this.data, 1204);
    }

    public long smf2agnt() {
        return Util.ConvertUnsignedBinary8(this.data, 1208);
    }

    public BigInteger smf2agntAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 1208);
    }

    public long smf2agnu() {
        return Util.ConvertUnsignedBinary8(this.data, 1216);
    }

    public BigInteger smf2agnuAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 1216);
    }

    public Duration smf2agnw() {
        return Util.Binary8MSSeconds(this.data, 1240);
    }

    public double smf2agnwSeconds() {
        return Util.ToSeconds(this.smf2agnw());
    }

    public BigInteger smf2agnwRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 1240);
    }

    public Duration smf2agnx() {
        return Util.Binary4MS(this.data, 1248);
    }

    public double smf2agnxSeconds() {
        return Util.ToSeconds(this.smf2agnx());
    }

    public long smf2agnxRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 1248);
    }

    public Duration smf2agny() {
        return Util.Binary4MS(this.data, 1252);
    }

    public double smf2agnySeconds() {
        return Util.ToSeconds(this.smf2agny());
    }

    public long smf2agnyRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 1252);
    }

    public long smf2agqa() {
        return Util.ConvertUnsignedBinary4(this.data, 1296);
    }

    public long smf2agqb() {
        return Util.ConvertUnsignedBinary4(this.data, 1300);
    }

    public long smf2agqc() {
        return Util.ConvertUnsignedBinary4(this.data, 1304);
    }

    public long smf2agqd() {
        return Util.ConvertUnsignedBinary4(this.data, 1308);
    }

    public long smf2agqe() {
        return Util.ConvertUnsignedBinary4(this.data, 1312);
    }

    public long smf2agqf() {
        return Util.ConvertUnsignedBinary4(this.data, 1316);
    }

    public long smf42gvaa() {
        return Util.ConvertUnsignedBinary4(this.data, 1320);
    }

    public long smf42gvba() {
        return Util.ConvertUnsignedBinary4(this.data, 1324);
    }

    public long smf2agqh() {
        return Util.ConvertUnsignedBinary4(this.data, 1328);
    }

    public long smf2agqi() {
        return Util.ConvertUnsignedBinary4(this.data, 1332);
    }

    public long smf2agqj() {
        return Util.ConvertUnsignedBinary4(this.data, 1336);
    }

    public long smf2agqk() {
        return Util.ConvertUnsignedBinary4(this.data, 1340);
    }

    public long smf2agql() {
        return Util.ConvertUnsignedBinary4(this.data, 1344);
    }

    public long smf2agqm() {
        return Util.ConvertUnsignedBinary4(this.data, 1348);
    }

    public long smf2agqn() {
        return Util.ConvertUnsignedBinary4(this.data, 1352);
    }

    public long smf2agqo() {
        return Util.ConvertUnsignedBinary4(this.data, 1356);
    }

    public long smf2agqp() {
        return Util.ConvertUnsignedBinary4(this.data, 1360);
    }

    public long smf2agqq() {
        return Util.ConvertUnsignedBinary4(this.data, 1364);
    }

    public long smf2agqr() {
        return Util.ConvertUnsignedBinary4(this.data, 1368);
    }

    public long smf2agqs() {
        return Util.ConvertUnsignedBinary4(this.data, 1372);
    }

    public long smf2agqt() {
        return Util.ConvertUnsignedBinary4(this.data, 1376);
    }

    public long smf2agqu() {
        return Util.ConvertUnsignedBinary4(this.data, 1380);
    }

    public long smf2agqv() {
        return Util.ConvertUnsignedBinary4(this.data, 1384);
    }

    public long smf2agqw() {
        return Util.ConvertUnsignedBinary4(this.data, 1388);
    }

    public long smf42gvda() {
        return Util.ConvertUnsignedBinary4(this.data, 1392);
    }

    public long smf42gvea() {
        return Util.ConvertUnsignedBinary4(this.data, 1396);
    }

    public long smf42gvfa() {
        return Util.ConvertUnsignedBinary4(this.data, 1400);
    }

    public long smf42gvga() {
        return Util.ConvertUnsignedBinary4(this.data, 1404);
    }

    public long smf42gtha() {
        return Util.ConvertUnsignedBinary4(this.data, 1408);
    }

    public long smf42gtia() {
        return Util.ConvertUnsignedBinary4(this.data, 1412);
    }

    public long smf42gtja() {
        return Util.ConvertUnsignedBinary4(this.data, 1416);
    }

    public long smf42gtka() {
        return Util.ConvertUnsignedBinary4(this.data, 1420);
    }

    public long smf2agrl() {
        return Util.ConvertUnsignedBinary4(this.data, 1424);
    }

    public long smf2agrm() {
        return Util.ConvertUnsignedBinary4(this.data, 1428);
    }

    public long smf2agrn() {
        return Util.ConvertUnsignedBinary4(this.data, 1432);
    }

    public long smf2agro() {
        return Util.ConvertUnsignedBinary4(this.data, 1436);
    }

    public long smf2agrp() {
        return Util.ConvertUnsignedBinary4(this.data, 1440);
    }

    public long smf2agrr() {
        return Util.ConvertUnsignedBinary4(this.data, 1444);
    }

    public long smf2agrs() {
        return Util.ConvertUnsignedBinary4(this.data, 1448);
    }

    public long smf2agrt() {
        return Util.ConvertUnsignedBinary4(this.data, 1452);
    }

    public long smf2agru() {
        return Util.ConvertUnsignedBinary4(this.data, 1468);
    }

    public String smf2agy2() {
        return Util.ConvertEbcdic(this.data, 1472, 8);
    }

    public long smf42gtaa() {
        return Util.ConvertUnsignedBinary4(this.data, 1472);
    }

    public long smf42gtba() {
        return Util.ConvertUnsignedBinary4(this.data, 1476);
    }

    public String smf2agbq() {
        return Util.ConvertEbcdic(this.data, 1488, 16);
    }

    public static DatasetCfSysSummaryAboveBar create(byte[] Data2, int offset, int length) {
        return new DatasetCfSysSummaryAboveBar(Data2, offset, length);
    }

    static enum Field {
        smf2agba(0, 4),
        smf2agbb(16, 44),
        smf2agbc(64, 44),
        smf2agbd(112, 2),
        smf2agbe(114, 0),
        smf2aa08(144, 2),
        smf2agbf(146, 0),
        smf2agbg(178, 30),
        smf2agbh(208, 8),
        smf2agbi(224, 4),
        smf2aa09(228, 12),
        smf2agbk(240, 4),
        smf2agbl(244, 4),
        smf2agbm(248, 4),
        smf2agz8(252, 2),
        smf2agz9(254, 2),
        smf2agbn(256, 8),
        smf2agbo(264, 8),
        smf2agbp(272, 16),
        smf2agia(288, 4),
        smf2agib(292, 4),
        smf2agic(296, 4),
        smf2agid(300, 4),
        smf2agie(304, 4),
        smf2agif(308, 4),
        smf2agig(312, 4),
        smf2agih(316, 4),
        smf2agii(320, 4),
        smf2agij(324, 4),
        smf2agik(328, 4),
        smf2agil(332, 4),
        smf2agim(336, 4),
        smf2agin(340, 4),
        smf2agio(344, 4),
        smf2agip(348, 4),
        smf2agiq(352, 8),
        smf2agir(360, 4),
        smf2agis(364, 4),
        smf2agit(368, 8),
        smf2agiu(376, 8),
        smf2agiw(400, 8),
        smf2agix(408, 4),
        smf2agiy(412, 4),
        smf2agja(456, 4),
        smf2agjb(460, 4),
        smf2agjc(464, 4),
        smf2agjd(468, 4),
        smf2agje(472, 4),
        smf2agjf(476, 4),
        smf2agjg(480, 4),
        smf2agjh(484, 4),
        smf2agji(488, 4),
        smf2agjj(492, 4),
        smf2agjk(496, 4),
        smf2agjl(500, 4),
        smf2agjm(504, 4),
        smf2agjn(508, 4),
        smf2agjo(512, 4),
        smf2agjp(516, 4),
        smf2agjq(520, 8),
        smf2agjr(528, 4),
        smf2agjs(532, 4),
        smf2agjt(536, 8),
        smf2agju(544, 8),
        smf2agjw(568, 8),
        smf2agjx(576, 4),
        smf2agjy(580, 4),
        smf2agka(624, 4),
        smf2agkb(628, 4),
        smf2agkc(632, 4),
        smf2agkd(636, 4),
        smf2agke(640, 4),
        smf2agkf(644, 4),
        smf2agkg(648, 4),
        smf2agkh(652, 4),
        smf2agki(656, 4),
        smf2agkj(660, 4),
        smf2agkk(664, 4),
        smf2agkl(668, 4),
        smf2agkm(672, 4),
        smf2agkn(676, 4),
        smf2agko(680, 4),
        smf2agkp(684, 4),
        smf2agkq(688, 8),
        smf2agkr(696, 4),
        smf2agks(700, 4),
        smf2agkt(704, 8),
        smf2agku(712, 8),
        smf2agkw(736, 8),
        smf2agkx(744, 4),
        smf2agky(748, 4),
        smf2agla(792, 4),
        smf2aglb(796, 4),
        smf2aglc(800, 4),
        smf2agld(804, 4),
        smf2agle(808, 4),
        smf2aglf(812, 4),
        smf2aglg(816, 4),
        smf2aglh(820, 4),
        smf2agli(824, 4),
        smf2aglj(828, 4),
        smf2aglk(832, 4),
        smf2agll(836, 4),
        smf2aglm(840, 4),
        smf2agln(844, 4),
        smf2aglo(848, 4),
        smf2aglp(852, 4),
        smf2aglq(856, 8),
        smf2aglr(864, 4),
        smf2agls(868, 4),
        smf2aglt(872, 8),
        smf2aglu(880, 8),
        smf2aglw(904, 8),
        smf2aglx(912, 4),
        smf2agly(916, 4),
        smf2agma(960, 4),
        smf2agmb(964, 4),
        smf2agmc(968, 4),
        smf2agmd(972, 4),
        smf2agme(976, 4),
        smf2agmf(980, 4),
        smf2agmg(984, 4),
        smf2agmh(988, 4),
        smf2agmi(992, 4),
        smf2agmj(996, 4),
        smf2agmk(1000, 4),
        smf2agml(1004, 4),
        smf2agmm(1008, 4),
        smf2agmn(1012, 4),
        smf2agmo(1016, 4),
        smf2agmp(1020, 4),
        smf2agmq(1024, 8),
        smf2agmr(1032, 4),
        smf2agms(1036, 4),
        smf2agmt(1040, 8),
        smf2agmu(1048, 8),
        smf2agmw(1072, 8),
        smf2agmx(1080, 4),
        smf2agmy(1084, 4),
        smf2agna(1128, 4),
        smf2agnb(1132, 4),
        smf2agnc(1136, 4),
        smf2agnd(1140, 4),
        smf2agne(1144, 4),
        smf2agnf(1148, 4),
        smf2agng(1152, 4),
        smf2agnh(1156, 4),
        smf2agni(1160, 4),
        smf2agnj(1164, 4),
        smf2agnk(1168, 4),
        smf2agnl(1172, 4),
        smf2agnm(1176, 4),
        smf2agnn(1180, 4),
        smf2agno(1184, 4),
        smf2agnp(1188, 4),
        smf2agnq(1192, 8),
        smf2agnr(1200, 4),
        smf2agns(1204, 4),
        smf2agnt(1208, 8),
        smf2agnu(1216, 8),
        smf2agnw(1240, 8),
        smf2agnx(1248, 4),
        smf2agny(1252, 4),
        smf2agqa(1296, 4),
        smf2agqb(1300, 4),
        smf2agqc(1304, 4),
        smf2agqd(1308, 4),
        smf2agqe(1312, 4),
        smf2agqf(1316, 4),
        smf42gvaa(1320, 4),
        smf42gvba(1324, 4),
        smf2agqh(1328, 4),
        smf2agqi(1332, 4),
        smf2agqj(1336, 4),
        smf2agqk(1340, 4),
        smf2agql(1344, 4),
        smf2agqm(1348, 4),
        smf2agqn(1352, 4),
        smf2agqo(1356, 4),
        smf2agqp(1360, 4),
        smf2agqq(1364, 4),
        smf2agqr(1368, 4),
        smf2agqs(1372, 4),
        smf2agqt(1376, 4),
        smf2agqu(1380, 4),
        smf2agqv(1384, 4),
        smf2agqw(1388, 4),
        smf42gvda(1392, 4),
        smf42gvea(1396, 4),
        smf42gvfa(1400, 4),
        smf42gvga(1404, 4),
        smf42gtha(1408, 4),
        smf42gtia(1412, 4),
        smf42gtja(1416, 4),
        smf42gtka(1420, 4),
        smf2agrl(1424, 4),
        smf2agrm(1428, 4),
        smf2agrn(1432, 4),
        smf2agro(1436, 4),
        smf2agrp(1440, 4),
        smf2agrr(1444, 4),
        smf2agrs(1448, 4),
        smf2agrt(1452, 4),
        smf2agru(1468, 4),
        smf2agy2(1472, 8),
        smf42gtaa(1472, 4),
        smf42gtba(1476, 4),
        smf2agbq(1488, 16);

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

