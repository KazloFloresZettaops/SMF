/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42.subtype15;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;
import java.time.Duration;

public final class StorageClassSummaryAboveBar
extends SmfData {
    public static final int SMF2AFA3_LEN = 168;
    public static final int SMF2AFA4_LEN = 168;
    public static final int SMF2AFA6_LEN = 168;
    public static final int SMF2AFA7_LEN = 168;
    public static final int SMF2AFA8_LEN = 168;
    public static final int SMF2AFA9_LEN = 168;
    public static final int SMF2AFA5_LEN = 672;
    public static final int SMF2AFX1_LEN = 128;
    public static final int SMF2AFX2_LEN = 32;
    public static final int SMF2A0FA_LEN = 1304;

    private StorageClassSummaryAboveBar(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public Duration smf2afaa() {
        return Util.Binary4_Seconds(this.data, 0);
    }

    public double smf2afaaSeconds() {
        return Util.ToSeconds(this.smf2afaa());
    }

    public long smf2afaaRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public String smf2af00() {
        return Util.ConvertEbcdic(this.data, 4, 12);
    }

    public int smf2afab() {
        return Util.ConvertUnsignedBinary2(this.data, 16);
    }

    public String smf2afac() {
        if (this.data.length >= 18 + this.smf2afab()) {
            return Util.ConvertEbcdic(this.data, 18, this.smf2afab());
        }
        return null;
    }

    public int smf2af01() {
        return Util.ConvertUnsignedBinary2(this.data, 48);
    }

    public String smf2afad() {
        if (this.data.length >= 50 + this.smf2af01()) {
            return Util.ConvertEbcdic(this.data, 50, this.smf2af01());
        }
        return null;
    }

    public long smf2afae() {
        return Util.ConvertUnsignedBinary4(this.data, 80);
    }

    public long smf2afaf() {
        return Util.ConvertUnsignedBinary4(this.data, 84);
    }

    public long smf2afag() {
        return Util.ConvertUnsignedBinary4(this.data, 88);
    }

    public int smf2af02() {
        return Util.ConvertUnsignedBinary2(this.data, 92);
    }

    public int smf2af12() {
        return Util.ConvertUnsignedBinary2(this.data, 94);
    }

    public long smf42fsaa() {
        return Util.ConvertUnsignedBinary4(this.data, 104);
    }

    public long smf42fsba() {
        return Util.ConvertUnsignedBinary4(this.data, 108);
    }

    public long smf2afca() {
        return Util.ConvertUnsignedBinary4(this.data, 112);
    }

    public long smf2afcb() {
        return Util.ConvertUnsignedBinary4(this.data, 116);
    }

    public long smf2afcc() {
        return Util.ConvertUnsignedBinary4(this.data, 120);
    }

    public long smf2afcd() {
        return Util.ConvertUnsignedBinary4(this.data, 124);
    }

    public long smf2afce() {
        return Util.ConvertUnsignedBinary4(this.data, 128);
    }

    public long smf2afcf() {
        return Util.ConvertUnsignedBinary4(this.data, 132);
    }

    public long smf2afcg() {
        return Util.ConvertUnsignedBinary4(this.data, 136);
    }

    public long smf2afch() {
        return Util.ConvertUnsignedBinary4(this.data, 140);
    }

    public long smf2afci() {
        return Util.ConvertUnsignedBinary4(this.data, 144);
    }

    public long smf2afcj() {
        return Util.ConvertUnsignedBinary4(this.data, 148);
    }

    public long smf2afck() {
        return Util.ConvertUnsignedBinary4(this.data, 152);
    }

    public long smf2afcl() {
        return Util.ConvertUnsignedBinary4(this.data, 156);
    }

    public long smf2afcm() {
        return Util.ConvertUnsignedBinary4(this.data, 160);
    }

    public long smf2afcn() {
        return Util.ConvertUnsignedBinary4(this.data, 164);
    }

    public long smf2afco() {
        return Util.ConvertUnsignedBinary4(this.data, 168);
    }

    public long smf2afcp() {
        return Util.ConvertUnsignedBinary4(this.data, 172);
    }

    public long smf2afcq() {
        return Util.ConvertUnsignedBinary8(this.data, 176);
    }

    public BigInteger smf2afcqAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 176);
    }

    public long smf2afcr() {
        return Util.ConvertUnsignedBinary4(this.data, 184);
    }

    public long smf2afcs() {
        return Util.ConvertUnsignedBinary4(this.data, 188);
    }

    public long smf2afct() {
        return Util.ConvertUnsignedBinary8(this.data, 192);
    }

    public BigInteger smf2afctAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 192);
    }

    public long smf2afcu() {
        return Util.ConvertUnsignedBinary8(this.data, 200);
    }

    public BigInteger smf2afcuAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 200);
    }

    public Duration smf2afcw() {
        return Util.Binary8MSSeconds(this.data, 224);
    }

    public double smf2afcwSeconds() {
        return Util.ToSeconds(this.smf2afcw());
    }

    public BigInteger smf2afcwRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 224);
    }

    public Duration smf2afcx() {
        return Util.Binary4MS(this.data, 232);
    }

    public double smf2afcxSeconds() {
        return Util.ToSeconds(this.smf2afcx());
    }

    public long smf2afcxRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 232);
    }

    public Duration smf2afcy() {
        return Util.Binary4MS(this.data, 236);
    }

    public double smf2afcySeconds() {
        return Util.ToSeconds(this.smf2afcy());
    }

    public long smf2afcyRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 236);
    }

    public long smf2afda() {
        return Util.ConvertUnsignedBinary4(this.data, 280);
    }

    public long smf2afdb() {
        return Util.ConvertUnsignedBinary4(this.data, 284);
    }

    public long smf2afdc() {
        return Util.ConvertUnsignedBinary4(this.data, 288);
    }

    public long smf2afdd() {
        return Util.ConvertUnsignedBinary4(this.data, 292);
    }

    public long smf2afde() {
        return Util.ConvertUnsignedBinary4(this.data, 296);
    }

    public long smf2afdf() {
        return Util.ConvertUnsignedBinary4(this.data, 300);
    }

    public long smf2afdg() {
        return Util.ConvertUnsignedBinary4(this.data, 304);
    }

    public long smf2afdh() {
        return Util.ConvertUnsignedBinary4(this.data, 308);
    }

    public long smf2afdi() {
        return Util.ConvertUnsignedBinary4(this.data, 312);
    }

    public long smf2afdj() {
        return Util.ConvertUnsignedBinary4(this.data, 316);
    }

    public long smf2afdk() {
        return Util.ConvertUnsignedBinary4(this.data, 320);
    }

    public long smf2afdl() {
        return Util.ConvertUnsignedBinary4(this.data, 324);
    }

    public long smf2afdm() {
        return Util.ConvertUnsignedBinary4(this.data, 328);
    }

    public long smf2afdn() {
        return Util.ConvertUnsignedBinary4(this.data, 332);
    }

    public long smf2afdo() {
        return Util.ConvertUnsignedBinary4(this.data, 336);
    }

    public long smf2afdp() {
        return Util.ConvertUnsignedBinary4(this.data, 340);
    }

    public long smf2afdq() {
        return Util.ConvertUnsignedBinary8(this.data, 344);
    }

    public BigInteger smf2afdqAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 344);
    }

    public long smf2afdr() {
        return Util.ConvertUnsignedBinary4(this.data, 352);
    }

    public long smf2afds() {
        return Util.ConvertUnsignedBinary4(this.data, 356);
    }

    public long smf2afdt() {
        return Util.ConvertUnsignedBinary8(this.data, 360);
    }

    public BigInteger smf2afdtAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 360);
    }

    public long smf2afdu() {
        return Util.ConvertUnsignedBinary8(this.data, 368);
    }

    public BigInteger smf2afduAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 368);
    }

    public Duration smf2afdw() {
        return Util.Binary8MSSeconds(this.data, 392);
    }

    public double smf2afdwSeconds() {
        return Util.ToSeconds(this.smf2afdw());
    }

    public BigInteger smf2afdwRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 392);
    }

    public Duration smf2afdx() {
        return Util.Binary4MS(this.data, 400);
    }

    public double smf2afdxSeconds() {
        return Util.ToSeconds(this.smf2afdx());
    }

    public long smf2afdxRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 400);
    }

    public Duration smf2afdy() {
        return Util.Binary4MS(this.data, 404);
    }

    public double smf2afdySeconds() {
        return Util.ToSeconds(this.smf2afdy());
    }

    public long smf2afdyRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 404);
    }

    public long smf2afea() {
        return Util.ConvertUnsignedBinary4(this.data, 448);
    }

    public long smf2afeb() {
        return Util.ConvertUnsignedBinary4(this.data, 452);
    }

    public long smf2afec() {
        return Util.ConvertUnsignedBinary4(this.data, 456);
    }

    public long smf2afed() {
        return Util.ConvertUnsignedBinary4(this.data, 460);
    }

    public long smf2afee() {
        return Util.ConvertUnsignedBinary4(this.data, 464);
    }

    public long smf2afef() {
        return Util.ConvertUnsignedBinary4(this.data, 468);
    }

    public long smf2afeg() {
        return Util.ConvertUnsignedBinary4(this.data, 472);
    }

    public long smf2afeh() {
        return Util.ConvertUnsignedBinary4(this.data, 476);
    }

    public long smf2afei() {
        return Util.ConvertUnsignedBinary4(this.data, 480);
    }

    public long smf2afej() {
        return Util.ConvertUnsignedBinary4(this.data, 484);
    }

    public long smf2afek() {
        return Util.ConvertUnsignedBinary4(this.data, 488);
    }

    public long smf2afel() {
        return Util.ConvertUnsignedBinary4(this.data, 492);
    }

    public long smf2afem() {
        return Util.ConvertUnsignedBinary4(this.data, 496);
    }

    public long smf2afen() {
        return Util.ConvertUnsignedBinary4(this.data, 500);
    }

    public long smf2afeo() {
        return Util.ConvertUnsignedBinary4(this.data, 504);
    }

    public long smf2afep() {
        return Util.ConvertUnsignedBinary4(this.data, 508);
    }

    public long smf2afeq() {
        return Util.ConvertUnsignedBinary8(this.data, 512);
    }

    public BigInteger smf2afeqAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 512);
    }

    public long smf2afer() {
        return Util.ConvertUnsignedBinary4(this.data, 520);
    }

    public long smf2afes() {
        return Util.ConvertUnsignedBinary4(this.data, 524);
    }

    public long smf2afet() {
        return Util.ConvertUnsignedBinary8(this.data, 528);
    }

    public BigInteger smf2afetAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 528);
    }

    public long smf2afeu() {
        return Util.ConvertUnsignedBinary8(this.data, 536);
    }

    public BigInteger smf2afeuAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 536);
    }

    public Duration smf2afew() {
        return Util.Binary8MSSeconds(this.data, 560);
    }

    public double smf2afewSeconds() {
        return Util.ToSeconds(this.smf2afew());
    }

    public BigInteger smf2afewRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 560);
    }

    public Duration smf2afex() {
        return Util.Binary4MS(this.data, 568);
    }

    public double smf2afexSeconds() {
        return Util.ToSeconds(this.smf2afex());
    }

    public long smf2afexRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 568);
    }

    public Duration smf2afey() {
        return Util.Binary4MS(this.data, 572);
    }

    public double smf2afeySeconds() {
        return Util.ToSeconds(this.smf2afey());
    }

    public long smf2afeyRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 572);
    }

    public long smf2affa() {
        return Util.ConvertUnsignedBinary4(this.data, 616);
    }

    public long smf2affb() {
        return Util.ConvertUnsignedBinary4(this.data, 620);
    }

    public long smf2affc() {
        return Util.ConvertUnsignedBinary4(this.data, 624);
    }

    public long smf2affd() {
        return Util.ConvertUnsignedBinary4(this.data, 628);
    }

    public long smf2affe() {
        return Util.ConvertUnsignedBinary4(this.data, 632);
    }

    public long smf2afff() {
        return Util.ConvertUnsignedBinary4(this.data, 636);
    }

    public long smf2affg() {
        return Util.ConvertUnsignedBinary4(this.data, 640);
    }

    public long smf2affh() {
        return Util.ConvertUnsignedBinary4(this.data, 644);
    }

    public long smf2affi() {
        return Util.ConvertUnsignedBinary4(this.data, 648);
    }

    public long smf2affj() {
        return Util.ConvertUnsignedBinary4(this.data, 652);
    }

    public long smf2affk() {
        return Util.ConvertUnsignedBinary4(this.data, 656);
    }

    public long smf2affl() {
        return Util.ConvertUnsignedBinary4(this.data, 660);
    }

    public long smf2affm() {
        return Util.ConvertUnsignedBinary4(this.data, 664);
    }

    public long smf2affn() {
        return Util.ConvertUnsignedBinary4(this.data, 668);
    }

    public long smf2affo() {
        return Util.ConvertUnsignedBinary4(this.data, 672);
    }

    public long smf2affp() {
        return Util.ConvertUnsignedBinary4(this.data, 676);
    }

    public long smf2affq() {
        return Util.ConvertUnsignedBinary8(this.data, 680);
    }

    public BigInteger smf2affqAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 680);
    }

    public long smf2affr() {
        return Util.ConvertUnsignedBinary4(this.data, 688);
    }

    public long smf2affs() {
        return Util.ConvertUnsignedBinary4(this.data, 692);
    }

    public long smf2afft() {
        return Util.ConvertUnsignedBinary8(this.data, 696);
    }

    public BigInteger smf2afftAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 696);
    }

    public long smf2affu() {
        return Util.ConvertUnsignedBinary8(this.data, 704);
    }

    public BigInteger smf2affuAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 704);
    }

    public Duration smf2affw() {
        return Util.Binary8MSSeconds(this.data, 728);
    }

    public double smf2affwSeconds() {
        return Util.ToSeconds(this.smf2affw());
    }

    public BigInteger smf2affwRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 728);
    }

    public Duration smf2affx() {
        return Util.Binary4MS(this.data, 736);
    }

    public double smf2affxSeconds() {
        return Util.ToSeconds(this.smf2affx());
    }

    public long smf2affxRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 736);
    }

    public Duration smf2affy() {
        return Util.Binary4MS(this.data, 740);
    }

    public double smf2affySeconds() {
        return Util.ToSeconds(this.smf2affy());
    }

    public long smf2affyRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 740);
    }

    public long smf2afga() {
        return Util.ConvertUnsignedBinary4(this.data, 784);
    }

    public long smf2afgb() {
        return Util.ConvertUnsignedBinary4(this.data, 788);
    }

    public long smf2afgc() {
        return Util.ConvertUnsignedBinary4(this.data, 792);
    }

    public long smf2afgd() {
        return Util.ConvertUnsignedBinary4(this.data, 796);
    }

    public long smf2afge() {
        return Util.ConvertUnsignedBinary4(this.data, 800);
    }

    public long smf2afgf() {
        return Util.ConvertUnsignedBinary4(this.data, 804);
    }

    public long smf2afgg() {
        return Util.ConvertUnsignedBinary4(this.data, 808);
    }

    public long smf2afgh() {
        return Util.ConvertUnsignedBinary4(this.data, 812);
    }

    public long smf2afgi() {
        return Util.ConvertUnsignedBinary4(this.data, 816);
    }

    public long smf2afgj() {
        return Util.ConvertUnsignedBinary4(this.data, 820);
    }

    public long smf2afgk() {
        return Util.ConvertUnsignedBinary4(this.data, 824);
    }

    public long smf2afgl() {
        return Util.ConvertUnsignedBinary4(this.data, 828);
    }

    public long smf2afgm() {
        return Util.ConvertUnsignedBinary4(this.data, 832);
    }

    public long smf2afgn() {
        return Util.ConvertUnsignedBinary4(this.data, 836);
    }

    public long smf2afgo() {
        return Util.ConvertUnsignedBinary4(this.data, 840);
    }

    public long smf2afgp() {
        return Util.ConvertUnsignedBinary4(this.data, 844);
    }

    public long smf2afgq() {
        return Util.ConvertUnsignedBinary8(this.data, 848);
    }

    public BigInteger smf2afgqAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 848);
    }

    public long smf2afgr() {
        return Util.ConvertUnsignedBinary4(this.data, 856);
    }

    public long smf2afgs() {
        return Util.ConvertUnsignedBinary4(this.data, 860);
    }

    public long smf2afgt() {
        return Util.ConvertUnsignedBinary8(this.data, 864);
    }

    public BigInteger smf2afgtAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 864);
    }

    public long smf2afgu() {
        return Util.ConvertUnsignedBinary8(this.data, 872);
    }

    public BigInteger smf2afguAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 872);
    }

    public Duration smf2afgw() {
        return Util.Binary8MSSeconds(this.data, 896);
    }

    public double smf2afgwSeconds() {
        return Util.ToSeconds(this.smf2afgw());
    }

    public BigInteger smf2afgwRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 896);
    }

    public Duration smf2afgx() {
        return Util.Binary4MS(this.data, 904);
    }

    public double smf2afgxSeconds() {
        return Util.ToSeconds(this.smf2afgx());
    }

    public long smf2afgxRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 904);
    }

    public Duration smf2afgy() {
        return Util.Binary4MS(this.data, 908);
    }

    public double smf2afgySeconds() {
        return Util.ToSeconds(this.smf2afgy());
    }

    public long smf2afgyRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 908);
    }

    public long smf2afha() {
        return Util.ConvertUnsignedBinary4(this.data, 952);
    }

    public long smf2afhb() {
        return Util.ConvertUnsignedBinary4(this.data, 956);
    }

    public long smf2afhc() {
        return Util.ConvertUnsignedBinary4(this.data, 960);
    }

    public long smf2afhd() {
        return Util.ConvertUnsignedBinary4(this.data, 964);
    }

    public long smf2afhe() {
        return Util.ConvertUnsignedBinary4(this.data, 968);
    }

    public long smf2afhf() {
        return Util.ConvertUnsignedBinary4(this.data, 972);
    }

    public long smf2afhg() {
        return Util.ConvertUnsignedBinary4(this.data, 976);
    }

    public long smf2afhh() {
        return Util.ConvertUnsignedBinary4(this.data, 980);
    }

    public long smf2afhi() {
        return Util.ConvertUnsignedBinary4(this.data, 984);
    }

    public long smf2afhj() {
        return Util.ConvertUnsignedBinary4(this.data, 988);
    }

    public long smf2afhk() {
        return Util.ConvertUnsignedBinary4(this.data, 992);
    }

    public long smf2afhl() {
        return Util.ConvertUnsignedBinary4(this.data, 996);
    }

    public long smf2afhm() {
        return Util.ConvertUnsignedBinary4(this.data, 1000);
    }

    public long smf2afhn() {
        return Util.ConvertUnsignedBinary4(this.data, 1004);
    }

    public long smf2afho() {
        return Util.ConvertUnsignedBinary4(this.data, 1008);
    }

    public long smf2afhp() {
        return Util.ConvertUnsignedBinary4(this.data, 1012);
    }

    public long smf2afhq() {
        return Util.ConvertUnsignedBinary8(this.data, 1016);
    }

    public BigInteger smf2afhqAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 1016);
    }

    public long smf2afhr() {
        return Util.ConvertUnsignedBinary4(this.data, 1024);
    }

    public long smf2afhs() {
        return Util.ConvertUnsignedBinary4(this.data, 1028);
    }

    public long smf2afht() {
        return Util.ConvertUnsignedBinary8(this.data, 1032);
    }

    public BigInteger smf2afhtAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 1032);
    }

    public long smf2afhu() {
        return Util.ConvertUnsignedBinary8(this.data, 1040);
    }

    public BigInteger smf2afhuAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 1040);
    }

    public Duration smf2afhw() {
        return Util.Binary8MSSeconds(this.data, 1064);
    }

    public double smf2afhwSeconds() {
        return Util.ToSeconds(this.smf2afhw());
    }

    public BigInteger smf2afhwRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 1064);
    }

    public Duration smf2afhx() {
        return Util.Binary4MS(this.data, 1072);
    }

    public double smf2afhxSeconds() {
        return Util.ToSeconds(this.smf2afhx());
    }

    public long smf2afhxRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 1072);
    }

    public Duration smf2afhy() {
        return Util.Binary4MS(this.data, 1076);
    }

    public double smf2afhySeconds() {
        return Util.ToSeconds(this.smf2afhy());
    }

    public long smf2afhyRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 1076);
    }

    public long smf2afoa() {
        return Util.ConvertUnsignedBinary4(this.data, 1120);
    }

    public long smf2afob() {
        return Util.ConvertUnsignedBinary4(this.data, 1124);
    }

    public long smf2afoc() {
        return Util.ConvertUnsignedBinary4(this.data, 1128);
    }

    public long smf2afod() {
        return Util.ConvertUnsignedBinary4(this.data, 1132);
    }

    public long smf2afoe() {
        return Util.ConvertUnsignedBinary4(this.data, 1136);
    }

    public long smf2afof() {
        return Util.ConvertUnsignedBinary4(this.data, 1140);
    }

    public long smf42fuaa() {
        return Util.ConvertUnsignedBinary4(this.data, 1144);
    }

    public long smf42fuba() {
        return Util.ConvertUnsignedBinary4(this.data, 1148);
    }

    public long smf2afoh() {
        return Util.ConvertUnsignedBinary4(this.data, 1152);
    }

    public long smf2afoi() {
        return Util.ConvertUnsignedBinary4(this.data, 1156);
    }

    public long smf2afoj() {
        return Util.ConvertUnsignedBinary4(this.data, 1160);
    }

    public long smf2afok() {
        return Util.ConvertUnsignedBinary4(this.data, 1164);
    }

    public long smf2afol() {
        return Util.ConvertUnsignedBinary4(this.data, 1168);
    }

    public long smf2afom() {
        return Util.ConvertUnsignedBinary4(this.data, 1172);
    }

    public long smf2afon() {
        return Util.ConvertUnsignedBinary4(this.data, 1176);
    }

    public long smf2afoo() {
        return Util.ConvertUnsignedBinary4(this.data, 1180);
    }

    public long smf2afop() {
        return Util.ConvertUnsignedBinary4(this.data, 1184);
    }

    public long smf2afoq() {
        return Util.ConvertUnsignedBinary4(this.data, 1188);
    }

    public long smf2afor() {
        return Util.ConvertUnsignedBinary4(this.data, 1192);
    }

    public long smf2afos() {
        return Util.ConvertUnsignedBinary4(this.data, 1196);
    }

    public long smf2afot() {
        return Util.ConvertUnsignedBinary4(this.data, 1200);
    }

    public long smf2afou() {
        return Util.ConvertUnsignedBinary4(this.data, 1204);
    }

    public long smf2afov() {
        return Util.ConvertUnsignedBinary4(this.data, 1208);
    }

    public long smf2afow() {
        return Util.ConvertUnsignedBinary4(this.data, 1212);
    }

    public long smf42fuda() {
        return Util.ConvertUnsignedBinary4(this.data, 1216);
    }

    public long smf42fuea() {
        return Util.ConvertUnsignedBinary4(this.data, 1220);
    }

    public long smf42fufa() {
        return Util.ConvertUnsignedBinary4(this.data, 1224);
    }

    public long smf42fuga() {
        return Util.ConvertUnsignedBinary4(this.data, 1228);
    }

    public long smf42fpha() {
        return Util.ConvertUnsignedBinary4(this.data, 1232);
    }

    public long smf42fpia() {
        return Util.ConvertUnsignedBinary4(this.data, 1236);
    }

    public long smf42fpja() {
        return Util.ConvertUnsignedBinary4(this.data, 1240);
    }

    public long smf42fpka() {
        return Util.ConvertUnsignedBinary4(this.data, 1244);
    }

    public Duration smf2afpr() {
        return Util.Binary8MSSeconds(this.data, 1248);
    }

    public double smf2afprSeconds() {
        return Util.ToSeconds(this.smf2afpr());
    }

    public BigInteger smf2afprRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 1248);
    }

    public long smf2afps() {
        return Util.ConvertUnsignedBinary4(this.data, 1256);
    }

    public Duration smf2afpu() {
        return Util.Binary4MS(this.data, 1264);
    }

    public double smf2afpuSeconds() {
        return Util.ToSeconds(this.smf2afpu());
    }

    public long smf2afpuRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 1264);
    }

    public Duration smf2afpv() {
        return Util.Binary4MS(this.data, 1268);
    }

    public double smf2afpvSeconds() {
        return Util.ToSeconds(this.smf2afpv());
    }

    public long smf2afpvRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 1268);
    }

    public String smf2afai() {
        return Util.ConvertEbcdic(this.data, 1280, 16);
    }

    public String smf2afaj() {
        return Util.ConvertEbcdic(this.data, 1296, 8);
    }

    public static StorageClassSummaryAboveBar create(byte[] Data2, int offset, int length) {
        return new StorageClassSummaryAboveBar(Data2, offset, length);
    }

    static enum Field {
        smf2afaa(0, 4),
        smf2af00(4, 12),
        smf2afab(16, 2),
        smf2afac(18, 0),
        smf2af01(48, 2),
        smf2afad(50, 0),
        smf2afae(80, 4),
        smf2afaf(84, 4),
        smf2afag(88, 4),
        smf2af02(92, 2),
        smf2af12(94, 2),
        smf42fsaa(104, 4),
        smf42fsba(108, 4),
        smf2afca(112, 4),
        smf2afcb(116, 4),
        smf2afcc(120, 4),
        smf2afcd(124, 4),
        smf2afce(128, 4),
        smf2afcf(132, 4),
        smf2afcg(136, 4),
        smf2afch(140, 4),
        smf2afci(144, 4),
        smf2afcj(148, 4),
        smf2afck(152, 4),
        smf2afcl(156, 4),
        smf2afcm(160, 4),
        smf2afcn(164, 4),
        smf2afco(168, 4),
        smf2afcp(172, 4),
        smf2afcq(176, 8),
        smf2afcr(184, 4),
        smf2afcs(188, 4),
        smf2afct(192, 8),
        smf2afcu(200, 8),
        smf2afcw(224, 8),
        smf2afcx(232, 4),
        smf2afcy(236, 4),
        smf2afda(280, 4),
        smf2afdb(284, 4),
        smf2afdc(288, 4),
        smf2afdd(292, 4),
        smf2afde(296, 4),
        smf2afdf(300, 4),
        smf2afdg(304, 4),
        smf2afdh(308, 4),
        smf2afdi(312, 4),
        smf2afdj(316, 4),
        smf2afdk(320, 4),
        smf2afdl(324, 4),
        smf2afdm(328, 4),
        smf2afdn(332, 4),
        smf2afdo(336, 4),
        smf2afdp(340, 4),
        smf2afdq(344, 8),
        smf2afdr(352, 4),
        smf2afds(356, 4),
        smf2afdt(360, 8),
        smf2afdu(368, 8),
        smf2afdw(392, 8),
        smf2afdx(400, 4),
        smf2afdy(404, 4),
        smf2afea(448, 4),
        smf2afeb(452, 4),
        smf2afec(456, 4),
        smf2afed(460, 4),
        smf2afee(464, 4),
        smf2afef(468, 4),
        smf2afeg(472, 4),
        smf2afeh(476, 4),
        smf2afei(480, 4),
        smf2afej(484, 4),
        smf2afek(488, 4),
        smf2afel(492, 4),
        smf2afem(496, 4),
        smf2afen(500, 4),
        smf2afeo(504, 4),
        smf2afep(508, 4),
        smf2afeq(512, 8),
        smf2afer(520, 4),
        smf2afes(524, 4),
        smf2afet(528, 8),
        smf2afeu(536, 8),
        smf2afew(560, 8),
        smf2afex(568, 4),
        smf2afey(572, 4),
        smf2affa(616, 4),
        smf2affb(620, 4),
        smf2affc(624, 4),
        smf2affd(628, 4),
        smf2affe(632, 4),
        smf2afff(636, 4),
        smf2affg(640, 4),
        smf2affh(644, 4),
        smf2affi(648, 4),
        smf2affj(652, 4),
        smf2affk(656, 4),
        smf2affl(660, 4),
        smf2affm(664, 4),
        smf2affn(668, 4),
        smf2affo(672, 4),
        smf2affp(676, 4),
        smf2affq(680, 8),
        smf2affr(688, 4),
        smf2affs(692, 4),
        smf2afft(696, 8),
        smf2affu(704, 8),
        smf2affw(728, 8),
        smf2affx(736, 4),
        smf2affy(740, 4),
        smf2afga(784, 4),
        smf2afgb(788, 4),
        smf2afgc(792, 4),
        smf2afgd(796, 4),
        smf2afge(800, 4),
        smf2afgf(804, 4),
        smf2afgg(808, 4),
        smf2afgh(812, 4),
        smf2afgi(816, 4),
        smf2afgj(820, 4),
        smf2afgk(824, 4),
        smf2afgl(828, 4),
        smf2afgm(832, 4),
        smf2afgn(836, 4),
        smf2afgo(840, 4),
        smf2afgp(844, 4),
        smf2afgq(848, 8),
        smf2afgr(856, 4),
        smf2afgs(860, 4),
        smf2afgt(864, 8),
        smf2afgu(872, 8),
        smf2afgw(896, 8),
        smf2afgx(904, 4),
        smf2afgy(908, 4),
        smf2afha(952, 4),
        smf2afhb(956, 4),
        smf2afhc(960, 4),
        smf2afhd(964, 4),
        smf2afhe(968, 4),
        smf2afhf(972, 4),
        smf2afhg(976, 4),
        smf2afhh(980, 4),
        smf2afhi(984, 4),
        smf2afhj(988, 4),
        smf2afhk(992, 4),
        smf2afhl(996, 4),
        smf2afhm(1000, 4),
        smf2afhn(1004, 4),
        smf2afho(1008, 4),
        smf2afhp(1012, 4),
        smf2afhq(1016, 8),
        smf2afhr(1024, 4),
        smf2afhs(1028, 4),
        smf2afht(1032, 8),
        smf2afhu(1040, 8),
        smf2afhw(1064, 8),
        smf2afhx(1072, 4),
        smf2afhy(1076, 4),
        smf2afoa(1120, 4),
        smf2afob(1124, 4),
        smf2afoc(1128, 4),
        smf2afod(1132, 4),
        smf2afoe(1136, 4),
        smf2afof(1140, 4),
        smf42fuaa(1144, 4),
        smf42fuba(1148, 4),
        smf2afoh(1152, 4),
        smf2afoi(1156, 4),
        smf2afoj(1160, 4),
        smf2afok(1164, 4),
        smf2afol(1168, 4),
        smf2afom(1172, 4),
        smf2afon(1176, 4),
        smf2afoo(1180, 4),
        smf2afop(1184, 4),
        smf2afoq(1188, 4),
        smf2afor(1192, 4),
        smf2afos(1196, 4),
        smf2afot(1200, 4),
        smf2afou(1204, 4),
        smf2afov(1208, 4),
        smf2afow(1212, 4),
        smf42fuda(1216, 4),
        smf42fuea(1220, 4),
        smf42fufa(1224, 4),
        smf42fuga(1228, 4),
        smf42fpha(1232, 4),
        smf42fpia(1236, 4),
        smf42fpja(1240, 4),
        smf42fpka(1244, 4),
        smf2afpr(1248, 8),
        smf2afps(1256, 4),
        smf2afpu(1264, 4),
        smf2afpv(1268, 4),
        smf2afai(1280, 16),
        smf2afaj(1296, 8);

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

