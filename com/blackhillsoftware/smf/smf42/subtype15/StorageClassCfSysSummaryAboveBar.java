/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42.subtype15;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;
import java.time.Duration;

public final class StorageClassCfSysSummaryAboveBar
extends SmfData {
    public static final int SMF2AF1C_LEN = 168;
    public static final int SMF2AF1D_LEN = 168;
    public static final int SMF2AF1B_LEN = 336;
    public static final int SMF2AF1F_LEN = 168;
    public static final int SMF2AF1G_LEN = 168;
    public static final int SMF2AF1H_LEN = 168;
    public static final int SMF2AF1I_LEN = 168;
    public static final int SMF2AF1E_LEN = 672;
    public static final int SMF2AFX3_LEN = 128;
    public static final int SMF2AFX4_LEN = 32;
    public static final int SMF2A0FB_LEN = 1352;

    private StorageClassCfSysSummaryAboveBar(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public Duration smf2afba() {
        return Util.Binary4_Seconds(this.data, 0);
    }

    public double smf2afbaSeconds() {
        return Util.ToSeconds(this.smf2afba());
    }

    public long smf2afbaRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public String smf2af03() {
        return Util.ConvertEbcdic(this.data, 4, 12);
    }

    public int smf2afbb() {
        return Util.ConvertUnsignedBinary2(this.data, 16);
    }

    public String smf2afbc() {
        if (this.data.length >= 18 + this.smf2afbb()) {
            return Util.ConvertEbcdic(this.data, 18, this.smf2afbb());
        }
        return null;
    }

    public int smf2af04() {
        return Util.ConvertUnsignedBinary2(this.data, 48);
    }

    public String smf2afbd() {
        if (this.data.length >= 50 + this.smf2af04()) {
            return Util.ConvertEbcdic(this.data, 50, this.smf2af04());
        }
        return null;
    }

    public String smf2afbe() {
        return Util.ConvertEbcdic(this.data, 80, 8);
    }

    public String smf2afbg() {
        return Util.ConvertEbcdic(this.data, 98, 30);
    }

    public long smf2afbh() {
        return Util.ConvertUnsignedBinary4(this.data, 128);
    }

    public long smf2afbi() {
        return Util.ConvertUnsignedBinary4(this.data, 132);
    }

    public long smf2afbj() {
        return Util.ConvertUnsignedBinary4(this.data, 136);
    }

    public int smf2afb2() {
        return Util.ConvertUnsignedBinary2(this.data, 140);
    }

    public int smf2afb3() {
        return Util.ConvertUnsignedBinary2(this.data, 142);
    }

    public String smf2afy2() {
        return Util.ConvertEbcdic(this.data, 152, 8);
    }

    public long smf42ftaa() {
        return Util.ConvertUnsignedBinary4(this.data, 152);
    }

    public long smf42ftba() {
        return Util.ConvertUnsignedBinary4(this.data, 156);
    }

    public long smf2afia() {
        return Util.ConvertUnsignedBinary4(this.data, 160);
    }

    public long smf2afib() {
        return Util.ConvertUnsignedBinary4(this.data, 164);
    }

    public long smf2afic() {
        return Util.ConvertUnsignedBinary4(this.data, 168);
    }

    public long smf2afid() {
        return Util.ConvertUnsignedBinary4(this.data, 172);
    }

    public long smf2afie() {
        return Util.ConvertUnsignedBinary4(this.data, 176);
    }

    public long smf2afif() {
        return Util.ConvertUnsignedBinary4(this.data, 180);
    }

    public long smf2afig() {
        return Util.ConvertUnsignedBinary4(this.data, 184);
    }

    public long smf2afih() {
        return Util.ConvertUnsignedBinary4(this.data, 188);
    }

    public long smf2afii() {
        return Util.ConvertUnsignedBinary4(this.data, 192);
    }

    public long smf2afij() {
        return Util.ConvertUnsignedBinary4(this.data, 196);
    }

    public long smf2afik() {
        return Util.ConvertUnsignedBinary4(this.data, 200);
    }

    public long smf2afil() {
        return Util.ConvertUnsignedBinary4(this.data, 204);
    }

    public long smf2afim() {
        return Util.ConvertUnsignedBinary4(this.data, 208);
    }

    public long smf2afin() {
        return Util.ConvertUnsignedBinary4(this.data, 212);
    }

    public long smf2afio() {
        return Util.ConvertUnsignedBinary4(this.data, 216);
    }

    public long smf2afip() {
        return Util.ConvertUnsignedBinary4(this.data, 220);
    }

    public long smf2afiq() {
        return Util.ConvertUnsignedBinary8(this.data, 224);
    }

    public BigInteger smf2afiqAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 224);
    }

    public long smf2afir() {
        return Util.ConvertUnsignedBinary4(this.data, 232);
    }

    public long smf2afis() {
        return Util.ConvertUnsignedBinary4(this.data, 236);
    }

    public long smf2afit() {
        return Util.ConvertUnsignedBinary8(this.data, 240);
    }

    public BigInteger smf2afitAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 240);
    }

    public long smf2afiu() {
        return Util.ConvertUnsignedBinary8(this.data, 248);
    }

    public BigInteger smf2afiuAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 248);
    }

    public Duration smf2afiw() {
        return Util.Binary8MSSeconds(this.data, 272);
    }

    public double smf2afiwSeconds() {
        return Util.ToSeconds(this.smf2afiw());
    }

    public BigInteger smf2afiwRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 272);
    }

    public Duration smf2afix() {
        return Util.Binary4MS(this.data, 280);
    }

    public double smf2afixSeconds() {
        return Util.ToSeconds(this.smf2afix());
    }

    public long smf2afixRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 280);
    }

    public Duration smf2afiy() {
        return Util.Binary4MS(this.data, 284);
    }

    public double smf2afiySeconds() {
        return Util.ToSeconds(this.smf2afiy());
    }

    public long smf2afiyRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 284);
    }

    public long smf2afja() {
        return Util.ConvertUnsignedBinary4(this.data, 328);
    }

    public long smf2afjb() {
        return Util.ConvertUnsignedBinary4(this.data, 332);
    }

    public long smf2afjc() {
        return Util.ConvertUnsignedBinary4(this.data, 336);
    }

    public long smf2afjd() {
        return Util.ConvertUnsignedBinary4(this.data, 340);
    }

    public long smf2afje() {
        return Util.ConvertUnsignedBinary4(this.data, 344);
    }

    public long smf2afjf() {
        return Util.ConvertUnsignedBinary4(this.data, 348);
    }

    public long smf2afjg() {
        return Util.ConvertUnsignedBinary4(this.data, 352);
    }

    public long smf2afjh() {
        return Util.ConvertUnsignedBinary4(this.data, 356);
    }

    public long smf2afji() {
        return Util.ConvertUnsignedBinary4(this.data, 360);
    }

    public long smf2afjj() {
        return Util.ConvertUnsignedBinary4(this.data, 364);
    }

    public long smf2afjk() {
        return Util.ConvertUnsignedBinary4(this.data, 368);
    }

    public long smf2afjl() {
        return Util.ConvertUnsignedBinary4(this.data, 372);
    }

    public long smf2afjm() {
        return Util.ConvertUnsignedBinary4(this.data, 376);
    }

    public long smf2afjn() {
        return Util.ConvertUnsignedBinary4(this.data, 380);
    }

    public long smf2afjo() {
        return Util.ConvertUnsignedBinary4(this.data, 384);
    }

    public long smf2afjp() {
        return Util.ConvertUnsignedBinary4(this.data, 388);
    }

    public long smf2afjq() {
        return Util.ConvertUnsignedBinary8(this.data, 392);
    }

    public BigInteger smf2afjqAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 392);
    }

    public long smf2afjr() {
        return Util.ConvertUnsignedBinary4(this.data, 400);
    }

    public long smf2afjs() {
        return Util.ConvertUnsignedBinary4(this.data, 404);
    }

    public long smf2afjt() {
        return Util.ConvertUnsignedBinary8(this.data, 408);
    }

    public BigInteger smf2afjtAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 408);
    }

    public long smf2afju() {
        return Util.ConvertUnsignedBinary8(this.data, 416);
    }

    public BigInteger smf2afjuAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 416);
    }

    public Duration smf2afjw() {
        return Util.Binary8MSSeconds(this.data, 440);
    }

    public double smf2afjwSeconds() {
        return Util.ToSeconds(this.smf2afjw());
    }

    public BigInteger smf2afjwRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 440);
    }

    public Duration smf2afjx() {
        return Util.Binary4MS(this.data, 448);
    }

    public double smf2afjxSeconds() {
        return Util.ToSeconds(this.smf2afjx());
    }

    public long smf2afjxRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 448);
    }

    public Duration smf2afjy() {
        return Util.Binary4MS(this.data, 452);
    }

    public double smf2afjySeconds() {
        return Util.ToSeconds(this.smf2afjy());
    }

    public long smf2afjyRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 452);
    }

    public long smf2afka() {
        return Util.ConvertUnsignedBinary4(this.data, 496);
    }

    public long smf2afkb() {
        return Util.ConvertUnsignedBinary4(this.data, 500);
    }

    public long smf2afkc() {
        return Util.ConvertUnsignedBinary4(this.data, 504);
    }

    public long smf2afkd() {
        return Util.ConvertUnsignedBinary4(this.data, 508);
    }

    public long smf2afke() {
        return Util.ConvertUnsignedBinary4(this.data, 512);
    }

    public long smf2afkf() {
        return Util.ConvertUnsignedBinary4(this.data, 516);
    }

    public long smf2afkg() {
        return Util.ConvertUnsignedBinary4(this.data, 520);
    }

    public long smf2afkh() {
        return Util.ConvertUnsignedBinary4(this.data, 524);
    }

    public long smf2afki() {
        return Util.ConvertUnsignedBinary4(this.data, 528);
    }

    public long smf2afkj() {
        return Util.ConvertUnsignedBinary4(this.data, 532);
    }

    public long smf2afkk() {
        return Util.ConvertUnsignedBinary4(this.data, 536);
    }

    public long smf2afkl() {
        return Util.ConvertUnsignedBinary4(this.data, 540);
    }

    public long smf2afkm() {
        return Util.ConvertUnsignedBinary4(this.data, 544);
    }

    public long smf2afkn() {
        return Util.ConvertUnsignedBinary4(this.data, 548);
    }

    public long smf2afko() {
        return Util.ConvertUnsignedBinary4(this.data, 552);
    }

    public long smf2afkp() {
        return Util.ConvertUnsignedBinary4(this.data, 556);
    }

    public long smf2afkq() {
        return Util.ConvertUnsignedBinary8(this.data, 560);
    }

    public BigInteger smf2afkqAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 560);
    }

    public long smf2afkr() {
        return Util.ConvertUnsignedBinary4(this.data, 568);
    }

    public long smf2afks() {
        return Util.ConvertUnsignedBinary4(this.data, 572);
    }

    public long smf2afkt() {
        return Util.ConvertUnsignedBinary8(this.data, 576);
    }

    public BigInteger smf2afktAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 576);
    }

    public long smf2afku() {
        return Util.ConvertUnsignedBinary8(this.data, 584);
    }

    public BigInteger smf2afkuAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 584);
    }

    public Duration smf2afkw() {
        return Util.Binary8MSSeconds(this.data, 608);
    }

    public double smf2afkwSeconds() {
        return Util.ToSeconds(this.smf2afkw());
    }

    public BigInteger smf2afkwRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 608);
    }

    public Duration smf2afkx() {
        return Util.Binary4MS(this.data, 616);
    }

    public double smf2afkxSeconds() {
        return Util.ToSeconds(this.smf2afkx());
    }

    public long smf2afkxRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 616);
    }

    public Duration smf2afky() {
        return Util.Binary4MS(this.data, 620);
    }

    public double smf2afkySeconds() {
        return Util.ToSeconds(this.smf2afky());
    }

    public long smf2afkyRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 620);
    }

    public long smf2afla() {
        return Util.ConvertUnsignedBinary4(this.data, 664);
    }

    public long smf2aflb() {
        return Util.ConvertUnsignedBinary4(this.data, 668);
    }

    public long smf2aflc() {
        return Util.ConvertUnsignedBinary4(this.data, 672);
    }

    public long smf2afld() {
        return Util.ConvertUnsignedBinary4(this.data, 676);
    }

    public long smf2afle() {
        return Util.ConvertUnsignedBinary4(this.data, 680);
    }

    public long smf2aflf() {
        return Util.ConvertUnsignedBinary4(this.data, 684);
    }

    public long smf2afl6() {
        return Util.ConvertUnsignedBinary4(this.data, 688);
    }

    public long smf2aflh() {
        return Util.ConvertUnsignedBinary4(this.data, 692);
    }

    public long smf2afli() {
        return Util.ConvertUnsignedBinary4(this.data, 696);
    }

    public long smf2aflj() {
        return Util.ConvertUnsignedBinary4(this.data, 700);
    }

    public long smf2aflk() {
        return Util.ConvertUnsignedBinary4(this.data, 704);
    }

    public long smf2afll() {
        return Util.ConvertUnsignedBinary4(this.data, 708);
    }

    public long smf2aflm() {
        return Util.ConvertUnsignedBinary4(this.data, 712);
    }

    public long smf2afln() {
        return Util.ConvertUnsignedBinary4(this.data, 716);
    }

    public long smf2aflo() {
        return Util.ConvertUnsignedBinary4(this.data, 720);
    }

    public long smf2aflp() {
        return Util.ConvertUnsignedBinary4(this.data, 724);
    }

    public long smf2aflq() {
        return Util.ConvertUnsignedBinary8(this.data, 728);
    }

    public BigInteger smf2aflqAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 728);
    }

    public long smf2aflr() {
        return Util.ConvertUnsignedBinary4(this.data, 736);
    }

    public long smf2afls() {
        return Util.ConvertUnsignedBinary4(this.data, 740);
    }

    public long smf2aflt() {
        return Util.ConvertUnsignedBinary8(this.data, 744);
    }

    public BigInteger smf2afltAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 744);
    }

    public long smf2aflu() {
        return Util.ConvertUnsignedBinary8(this.data, 752);
    }

    public BigInteger smf2afluAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 752);
    }

    public Duration smf2aflw() {
        return Util.Binary8MSSeconds(this.data, 776);
    }

    public double smf2aflwSeconds() {
        return Util.ToSeconds(this.smf2aflw());
    }

    public BigInteger smf2aflwRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 776);
    }

    public Duration smf2aflx() {
        return Util.Binary4MS(this.data, 784);
    }

    public double smf2aflxSeconds() {
        return Util.ToSeconds(this.smf2aflx());
    }

    public long smf2aflxRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 784);
    }

    public Duration smf2afly() {
        return Util.Binary4MS(this.data, 788);
    }

    public double smf2aflySeconds() {
        return Util.ToSeconds(this.smf2afly());
    }

    public long smf2aflyRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 788);
    }

    public long smf2afma() {
        return Util.ConvertUnsignedBinary4(this.data, 832);
    }

    public long smf2afmb() {
        return Util.ConvertUnsignedBinary4(this.data, 836);
    }

    public long smf2afmc() {
        return Util.ConvertUnsignedBinary4(this.data, 840);
    }

    public long smf2afmd() {
        return Util.ConvertUnsignedBinary4(this.data, 844);
    }

    public long smf2afme() {
        return Util.ConvertUnsignedBinary4(this.data, 848);
    }

    public long smf2afmf() {
        return Util.ConvertUnsignedBinary4(this.data, 852);
    }

    public long smf2afmg() {
        return Util.ConvertUnsignedBinary4(this.data, 856);
    }

    public long smf2afmh() {
        return Util.ConvertUnsignedBinary4(this.data, 860);
    }

    public long smf2afmi() {
        return Util.ConvertUnsignedBinary4(this.data, 864);
    }

    public long smf2afmj() {
        return Util.ConvertUnsignedBinary4(this.data, 868);
    }

    public long smf2afmk() {
        return Util.ConvertUnsignedBinary4(this.data, 872);
    }

    public long smf2afml() {
        return Util.ConvertUnsignedBinary4(this.data, 876);
    }

    public long smf2afmm() {
        return Util.ConvertUnsignedBinary4(this.data, 880);
    }

    public long smf2afmn() {
        return Util.ConvertUnsignedBinary4(this.data, 884);
    }

    public long smf2afmo() {
        return Util.ConvertUnsignedBinary4(this.data, 888);
    }

    public long smf2afmp() {
        return Util.ConvertUnsignedBinary4(this.data, 892);
    }

    public long smf2afmq() {
        return Util.ConvertUnsignedBinary8(this.data, 896);
    }

    public BigInteger smf2afmqAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 896);
    }

    public long smf2afmr() {
        return Util.ConvertUnsignedBinary4(this.data, 904);
    }

    public long smf2afms() {
        return Util.ConvertUnsignedBinary4(this.data, 908);
    }

    public long smf2afmt() {
        return Util.ConvertUnsignedBinary8(this.data, 912);
    }

    public BigInteger smf2afmtAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 912);
    }

    public long smf2afmu() {
        return Util.ConvertUnsignedBinary8(this.data, 920);
    }

    public BigInteger smf2afmuAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 920);
    }

    public Duration smf2afmw() {
        return Util.Binary8MSSeconds(this.data, 944);
    }

    public double smf2afmwSeconds() {
        return Util.ToSeconds(this.smf2afmw());
    }

    public BigInteger smf2afmwRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 944);
    }

    public Duration smf2afmx() {
        return Util.Binary4MS(this.data, 952);
    }

    public double smf2afmxSeconds() {
        return Util.ToSeconds(this.smf2afmx());
    }

    public long smf2afmxRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 952);
    }

    public Duration smf2afmy() {
        return Util.Binary4MS(this.data, 956);
    }

    public double smf2afmySeconds() {
        return Util.ToSeconds(this.smf2afmy());
    }

    public long smf2afmyRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 956);
    }

    public long smf2afna() {
        return Util.ConvertUnsignedBinary4(this.data, 1000);
    }

    public long smf2afnb() {
        return Util.ConvertUnsignedBinary4(this.data, 1004);
    }

    public long smf2afnc() {
        return Util.ConvertUnsignedBinary4(this.data, 1008);
    }

    public long smf2afnd() {
        return Util.ConvertUnsignedBinary4(this.data, 1012);
    }

    public long smf2afne() {
        return Util.ConvertUnsignedBinary4(this.data, 1016);
    }

    public long smf2afnf() {
        return Util.ConvertUnsignedBinary4(this.data, 1020);
    }

    public long smf2afng() {
        return Util.ConvertUnsignedBinary4(this.data, 1024);
    }

    public long smf2afnh() {
        return Util.ConvertUnsignedBinary4(this.data, 1028);
    }

    public long smf2afni() {
        return Util.ConvertUnsignedBinary4(this.data, 1032);
    }

    public long smf2afnj() {
        return Util.ConvertUnsignedBinary4(this.data, 1036);
    }

    public long smf2afnk() {
        return Util.ConvertUnsignedBinary4(this.data, 1040);
    }

    public long smf2afnl() {
        return Util.ConvertUnsignedBinary4(this.data, 1044);
    }

    public long smf2afnm() {
        return Util.ConvertUnsignedBinary4(this.data, 1048);
    }

    public long smf2afnn() {
        return Util.ConvertUnsignedBinary4(this.data, 1052);
    }

    public long smf2afno() {
        return Util.ConvertUnsignedBinary4(this.data, 1056);
    }

    public long smf2afnp() {
        return Util.ConvertUnsignedBinary4(this.data, 1060);
    }

    public long smf2afnq() {
        return Util.ConvertUnsignedBinary8(this.data, 1064);
    }

    public BigInteger smf2afnqAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 1064);
    }

    public long smf2afnr() {
        return Util.ConvertUnsignedBinary4(this.data, 1072);
    }

    public long smf2afns() {
        return Util.ConvertUnsignedBinary4(this.data, 1076);
    }

    public long smf2afnt() {
        return Util.ConvertUnsignedBinary8(this.data, 1080);
    }

    public BigInteger smf2afntAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 1080);
    }

    public long smf2afnu() {
        return Util.ConvertUnsignedBinary8(this.data, 1088);
    }

    public BigInteger smf2afnuAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 1088);
    }

    public Duration smf2afnw() {
        return Util.Binary8MSSeconds(this.data, 1112);
    }

    public double smf2afnwSeconds() {
        return Util.ToSeconds(this.smf2afnw());
    }

    public BigInteger smf2afnwRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 1112);
    }

    public Duration smf2afnx() {
        return Util.Binary4MS(this.data, 1120);
    }

    public double smf2afnxSeconds() {
        return Util.ToSeconds(this.smf2afnx());
    }

    public long smf2afnxRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 1120);
    }

    public Duration smf2afny() {
        return Util.Binary4MS(this.data, 1124);
    }

    public double smf2afnySeconds() {
        return Util.ToSeconds(this.smf2afny());
    }

    public long smf2afnyRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 1124);
    }

    public String smf2afx3() {
        return Util.ConvertEbcdic(this.data, 1168, 128);
    }

    public long smf2afra() {
        return Util.ConvertUnsignedBinary4(this.data, 1168);
    }

    public long smf2afrb() {
        return Util.ConvertUnsignedBinary4(this.data, 1172);
    }

    public long smf2afrc() {
        return Util.ConvertUnsignedBinary4(this.data, 1176);
    }

    public long smf2afrd() {
        return Util.ConvertUnsignedBinary4(this.data, 1180);
    }

    public long smf2afre() {
        return Util.ConvertUnsignedBinary4(this.data, 1184);
    }

    public long smf2afrf() {
        return Util.ConvertUnsignedBinary4(this.data, 1188);
    }

    public long smf42fvaa() {
        return Util.ConvertUnsignedBinary4(this.data, 1192);
    }

    public long smf42fvba() {
        return Util.ConvertUnsignedBinary4(this.data, 1196);
    }

    public long smf2afrh() {
        return Util.ConvertUnsignedBinary4(this.data, 1200);
    }

    public long smf2afri() {
        return Util.ConvertUnsignedBinary4(this.data, 1204);
    }

    public long smf2afrj() {
        return Util.ConvertUnsignedBinary4(this.data, 1208);
    }

    public long smf2afrk() {
        return Util.ConvertUnsignedBinary4(this.data, 1212);
    }

    public long smf2afrl() {
        return Util.ConvertUnsignedBinary4(this.data, 1216);
    }

    public long smf2afrm() {
        return Util.ConvertUnsignedBinary4(this.data, 1220);
    }

    public long smf2afrn() {
        return Util.ConvertUnsignedBinary4(this.data, 1224);
    }

    public long smf2afro() {
        return Util.ConvertUnsignedBinary4(this.data, 1228);
    }

    public long smf2afrp() {
        return Util.ConvertUnsignedBinary4(this.data, 1232);
    }

    public long smf2afrq() {
        return Util.ConvertUnsignedBinary4(this.data, 1236);
    }

    public long smf2afrr() {
        return Util.ConvertUnsignedBinary4(this.data, 1240);
    }

    public long smf2afrs() {
        return Util.ConvertUnsignedBinary4(this.data, 1244);
    }

    public long smf2afrt() {
        return Util.ConvertUnsignedBinary4(this.data, 1248);
    }

    public long smf2afru() {
        return Util.ConvertUnsignedBinary4(this.data, 1252);
    }

    public long smf2afrv() {
        return Util.ConvertUnsignedBinary4(this.data, 1256);
    }

    public long smf2afrw() {
        return Util.ConvertUnsignedBinary4(this.data, 1260);
    }

    public long smf42fvda() {
        return Util.ConvertUnsignedBinary4(this.data, 1264);
    }

    public long smf42fvea() {
        return Util.ConvertUnsignedBinary4(this.data, 1268);
    }

    public long smf42fvfa() {
        return Util.ConvertUnsignedBinary4(this.data, 1272);
    }

    public long smf42fvga() {
        return Util.ConvertUnsignedBinary4(this.data, 1276);
    }

    public long smf42fsha() {
        return Util.ConvertUnsignedBinary4(this.data, 1280);
    }

    public long SMF42FSIA() {
        return Util.ConvertUnsignedBinary4(this.data, 1284);
    }

    public long smf42fsja() {
        return Util.ConvertUnsignedBinary4(this.data, 1288);
    }

    public long smf42fska() {
        return Util.ConvertUnsignedBinary4(this.data, 1292);
    }

    public String smf2afx4() {
        return Util.ConvertEbcdic(this.data, 1296, 32);
    }

    public Duration smf2afqr() {
        return Util.Binary8MSSeconds(this.data, 1296);
    }

    public double smf2afqrSeconds() {
        return Util.ToSeconds(this.smf2afqr());
    }

    public BigInteger smf2afqrRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 1296);
    }

    public long smf2afqs() {
        return Util.ConvertUnsignedBinary4(this.data, 1304);
    }

    public Duration smf2afqu() {
        return Util.Binary4MS(this.data, 1312);
    }

    public double smf2afquSeconds() {
        return Util.ToSeconds(this.smf2afqu());
    }

    public long smf2afquRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 1312);
    }

    public Duration smf2afqv() {
        return Util.Binary4MS(this.data, 1316);
    }

    public double smf2afqvSeconds() {
        return Util.ToSeconds(this.smf2afqv());
    }

    public long smf2afqvRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 1316);
    }

    public String smf2afbm() {
        return Util.ConvertEbcdic(this.data, 1328, 16);
    }

    public String smf2afbn() {
        return Util.ConvertEbcdic(this.data, 1344, 8);
    }

    public static StorageClassCfSysSummaryAboveBar create(byte[] Data2, int offset, int length) {
        return new StorageClassCfSysSummaryAboveBar(Data2, offset, length);
    }

    static enum Field {
        smf2afba(0, 4),
        smf2af03(4, 12),
        smf2afbb(16, 2),
        smf2afbc(18, 0),
        smf2af04(48, 2),
        smf2afbd(50, 0),
        smf2afbe(80, 8),
        smf2afbg(98, 30),
        smf2afbh(128, 4),
        smf2afbi(132, 4),
        smf2afbj(136, 4),
        smf2afb2(140, 2),
        smf2afb3(142, 2),
        smf2afy2(152, 8),
        smf42ftaa(152, 4),
        smf42ftba(156, 4),
        smf2afia(160, 4),
        smf2afib(164, 4),
        smf2afic(168, 4),
        smf2afid(172, 4),
        smf2afie(176, 4),
        smf2afif(180, 4),
        smf2afig(184, 4),
        smf2afih(188, 4),
        smf2afii(192, 4),
        smf2afij(196, 4),
        smf2afik(200, 4),
        smf2afil(204, 4),
        smf2afim(208, 4),
        smf2afin(212, 4),
        smf2afio(216, 4),
        smf2afip(220, 4),
        smf2afiq(224, 8),
        smf2afir(232, 4),
        smf2afis(236, 4),
        smf2afit(240, 8),
        smf2afiu(248, 8),
        smf2afiw(272, 8),
        smf2afix(280, 4),
        smf2afiy(284, 4),
        smf2afja(328, 4),
        smf2afjb(332, 4),
        smf2afjc(336, 4),
        smf2afjd(340, 4),
        smf2afje(344, 4),
        smf2afjf(348, 4),
        smf2afjg(352, 4),
        smf2afjh(356, 4),
        smf2afji(360, 4),
        smf2afjj(364, 4),
        smf2afjk(368, 4),
        smf2afjl(372, 4),
        smf2afjm(376, 4),
        smf2afjn(380, 4),
        smf2afjo(384, 4),
        smf2afjp(388, 4),
        smf2afjq(392, 8),
        smf2afjr(400, 4),
        smf2afjs(404, 4),
        smf2afjt(408, 8),
        smf2afju(416, 8),
        smf2afjw(440, 8),
        smf2afjx(448, 4),
        smf2afjy(452, 4),
        smf2afka(496, 4),
        smf2afkb(500, 4),
        smf2afkc(504, 4),
        smf2afkd(508, 4),
        smf2afke(512, 4),
        smf2afkf(516, 4),
        smf2afkg(520, 4),
        smf2afkh(524, 4),
        smf2afki(528, 4),
        smf2afkj(532, 4),
        smf2afkk(536, 4),
        smf2afkl(540, 4),
        smf2afkm(544, 4),
        smf2afkn(548, 4),
        smf2afko(552, 4),
        smf2afkp(556, 4),
        smf2afkq(560, 8),
        smf2afkr(568, 4),
        smf2afks(572, 4),
        smf2afkt(576, 8),
        smf2afku(584, 8),
        smf2afkw(608, 8),
        smf2afkx(616, 4),
        smf2afky(620, 4),
        smf2afla(664, 4),
        smf2aflb(668, 4),
        smf2aflc(672, 4),
        smf2afld(676, 4),
        smf2afle(680, 4),
        smf2aflf(684, 4),
        smf2afl6(688, 4),
        smf2aflh(692, 4),
        smf2afli(696, 4),
        smf2aflj(700, 4),
        smf2aflk(704, 4),
        smf2afll(708, 4),
        smf2aflm(712, 4),
        smf2afln(716, 4),
        smf2aflo(720, 4),
        smf2aflp(724, 4),
        smf2aflq(728, 8),
        smf2aflr(736, 4),
        smf2afls(740, 4),
        smf2aflt(744, 8),
        smf2aflu(752, 8),
        smf2aflw(776, 8),
        smf2aflx(784, 4),
        smf2afly(788, 4),
        smf2afma(832, 4),
        smf2afmb(836, 4),
        smf2afmc(840, 4),
        smf2afmd(844, 4),
        smf2afme(848, 4),
        smf2afmf(852, 4),
        smf2afmg(856, 4),
        smf2afmh(860, 4),
        smf2afmi(864, 4),
        smf2afmj(868, 4),
        smf2afmk(872, 4),
        smf2afml(876, 4),
        smf2afmm(880, 4),
        smf2afmn(884, 4),
        smf2afmo(888, 4),
        smf2afmp(892, 4),
        smf2afmq(896, 8),
        smf2afmr(904, 4),
        smf2afms(908, 4),
        smf2afmt(912, 8),
        smf2afmu(920, 8),
        smf2afmw(944, 8),
        smf2afmx(952, 4),
        smf2afmy(956, 4),
        smf2afna(1000, 4),
        smf2afnb(1004, 4),
        smf2afnc(1008, 4),
        smf2afnd(1012, 4),
        smf2afne(1016, 4),
        smf2afnf(1020, 4),
        smf2afng(1024, 4),
        smf2afnh(1028, 4),
        smf2afni(1032, 4),
        smf2afnj(1036, 4),
        smf2afnk(1040, 4),
        smf2afnl(1044, 4),
        smf2afnm(1048, 4),
        smf2afnn(1052, 4),
        smf2afno(1056, 4),
        smf2afnp(1060, 4),
        smf2afnq(1064, 8),
        smf2afnr(1072, 4),
        smf2afns(1076, 4),
        smf2afnt(1080, 8),
        smf2afnu(1088, 8),
        smf2afnw(1112, 8),
        smf2afnx(1120, 4),
        smf2afny(1124, 4),
        smf2afx3(1168, 128),
        smf2afra(1168, 4),
        smf2afrb(1172, 4),
        smf2afrc(1176, 4),
        smf2afrd(1180, 4),
        smf2afre(1184, 4),
        smf2afrf(1188, 4),
        smf42fvaa(1192, 4),
        smf42fvba(1196, 4),
        smf2afrh(1200, 4),
        smf2afri(1204, 4),
        smf2afrj(1208, 4),
        smf2afrk(1212, 4),
        smf2afrl(1216, 4),
        smf2afrm(1220, 4),
        smf2afrn(1224, 4),
        smf2afro(1228, 4),
        smf2afrp(1232, 4),
        smf2afrq(1236, 4),
        smf2afrr(1240, 4),
        smf2afrs(1244, 4),
        smf2afrt(1248, 4),
        smf2afru(1252, 4),
        smf2afrv(1256, 4),
        smf2afrw(1260, 4),
        smf42fvda(1264, 4),
        smf42fvea(1268, 4),
        smf42fvfa(1272, 4),
        smf42fvga(1276, 4),
        smf42fsha(1280, 4),
        SMF42FSIA(1284, 4),
        smf42fsja(1288, 4),
        smf42fska(1292, 4),
        smf2afx4(1296, 32),
        smf2afqr(1296, 8),
        smf2afqs(1304, 4),
        smf2afqu(1312, 4),
        smf2afqv(1316, 4),
        smf2afbm(1328, 16),
        smf2afbn(1344, 8);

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

