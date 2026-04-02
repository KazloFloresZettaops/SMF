/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf71.subtype1;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.time.Duration;

public final class PagingDataSection
extends SmfData {
    public static final int SMF71SCM = 128;
    public static final int SMF71PLP = 64;
    public static final int SMF71DmemI = 32;

    private PagingDataSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public long smf71pin() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public long smf71pot() {
        return Util.ConvertUnsignedBinary4(this.data, 4);
    }

    public long smf71prc() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public long smf71ssq() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public long smf71sin() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public long smf71sot() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public long smf71vin() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public long smf71vot() {
        return Util.ConvertUnsignedBinary4(this.data, 28);
    }

    public long smf71sni() {
        return Util.ConvertUnsignedBinary4(this.data, 36);
    }

    public long smf71sno() {
        return Util.ConvertUnsignedBinary4(this.data, 40);
    }

    public long smf71lni() {
        return Util.ConvertUnsignedBinary4(this.data, 48);
    }

    public long smf71afc() {
        return Util.ConvertUnsignedBinary4(this.data, 56);
    }

    public long smf71tfc() {
        return Util.ConvertUnsignedBinary4(this.data, 60);
    }

    public long smf71tsc() {
        return Util.ConvertUnsignedBinary4(this.data, 64);
    }

    public long smf71dsc() {
        return Util.ConvertUnsignedBinary4(this.data, 68);
    }

    public long smf71vsc() {
        return Util.ConvertUnsignedBinary4(this.data, 72);
    }

    public long smf71nsc() {
        return Util.ConvertUnsignedBinary4(this.data, 76);
    }

    public long smf71fin() {
        return Util.ConvertUnsignedBinary4(this.data, 80);
    }

    public long smf71mnf() {
        return Util.ConvertUnsignedBinary4(this.data, 84);
    }

    public long smf71mxf() {
        return Util.ConvertUnsignedBinary4(this.data, 88);
    }

    public long smf71avf() {
        return Util.ConvertUnsignedBinary4(this.data, 92);
    }

    public long smf71mnp() {
        return Util.ConvertUnsignedBinary4(this.data, 96);
    }

    public long smf71mxp() {
        return Util.ConvertUnsignedBinary4(this.data, 100);
    }

    public long smf71avp() {
        return Util.ConvertUnsignedBinary4(this.data, 104);
    }

    public long smf71mns() {
        return Util.ConvertUnsignedBinary4(this.data, 108);
    }

    public long smf71mxs() {
        return Util.ConvertUnsignedBinary4(this.data, 112);
    }

    public long smf71avs() {
        return Util.ConvertUnsignedBinary4(this.data, 116);
    }

    public long smf71mnt() {
        return Util.ConvertUnsignedBinary4(this.data, 120);
    }

    public long smf71mxt() {
        return Util.ConvertUnsignedBinary4(this.data, 124);
    }

    public long smf71avt() {
        return Util.ConvertUnsignedBinary4(this.data, 128);
    }

    public long smf71mnq() {
        return Util.ConvertUnsignedBinary4(this.data, 132);
    }

    public long smf71mxq() {
        return Util.ConvertUnsignedBinary4(this.data, 136);
    }

    public long smf71avq() {
        return Util.ConvertUnsignedBinary4(this.data, 140);
    }

    public long smf71mnc() {
        return Util.ConvertUnsignedBinary4(this.data, 144);
    }

    public long smf71mxc() {
        return Util.ConvertUnsignedBinary4(this.data, 148);
    }

    public long smf71avc() {
        return Util.ConvertUnsignedBinary4(this.data, 152);
    }

    public long smf71mnr() {
        return Util.ConvertUnsignedBinary4(this.data, 156);
    }

    public long smf71mxr() {
        return Util.ConvertUnsignedBinary4(this.data, 160);
    }

    public long smf71avr() {
        return Util.ConvertUnsignedBinary4(this.data, 164);
    }

    public long smf71mnx() {
        return Util.ConvertUnsignedBinary4(this.data, 168);
    }

    public long smf71mxx() {
        return Util.ConvertUnsignedBinary4(this.data, 172);
    }

    public long smf71avx() {
        return Util.ConvertUnsignedBinary4(this.data, 176);
    }

    public long smf71mnu() {
        return Util.ConvertUnsignedBinary4(this.data, 180);
    }

    public long smf71mxu() {
        return Util.ConvertUnsignedBinary4(this.data, 184);
    }

    public long smf71avu() {
        return Util.ConvertUnsignedBinary4(this.data, 188);
    }

    public long smf71mnv() {
        return Util.ConvertUnsignedBinary4(this.data, 192);
    }

    public long smf71mxv() {
        return Util.ConvertUnsignedBinary4(this.data, 196);
    }

    public long smf71avv() {
        return Util.ConvertUnsignedBinary4(this.data, 200);
    }

    public long smf71mnm() {
        return Util.ConvertUnsignedBinary4(this.data, 204);
    }

    public long smf71mxm() {
        return Util.ConvertUnsignedBinary4(this.data, 208);
    }

    public long smf71avm() {
        return Util.ConvertUnsignedBinary4(this.data, 212);
    }

    public long smf71mnb() {
        return Util.ConvertUnsignedBinary4(this.data, 216);
    }

    public long smf71mxb() {
        return Util.ConvertUnsignedBinary4(this.data, 220);
    }

    public long smf71avb() {
        return Util.ConvertUnsignedBinary4(this.data, 224);
    }

    public long smf71mna() {
        return Util.ConvertUnsignedBinary4(this.data, 228);
    }

    public long smf71mxa() {
        return Util.ConvertUnsignedBinary4(this.data, 232);
    }

    public int smf71is1() {
        return Util.ConvertUnsignedBinary2(this.data, 236);
    }

    public int smf71is2() {
        return Util.ConvertUnsignedBinary2(this.data, 238);
    }

    public long smf71vme() {
        return Util.ConvertUnsignedBinary4(this.data, 240);
    }

    public long smf71vmg() {
        return Util.ConvertUnsignedBinary4(this.data, 244);
    }

    public long smf71vre() {
        return Util.ConvertUnsignedBinary4(this.data, 248);
    }

    public long smf71mve() {
        return Util.ConvertUnsignedBinary4(this.data, 252);
    }

    public long smf71xve() {
        return Util.ConvertUnsignedBinary4(this.data, 256);
    }

    public long smf71ave() {
        return Util.ConvertUnsignedBinary4(this.data, 260);
    }

    public long smf71rss() {
        return Util.ConvertUnsignedBinary4(this.data, 264);
    }

    public long smf71exs() {
        return Util.ConvertUnsignedBinary4(this.data, 268);
    }

    public long smf71ees() {
        return Util.ConvertUnsignedBinary4(this.data, 272);
    }

    public long smf71tos() {
        return Util.ConvertUnsignedBinary4(this.data, 276);
    }

    public long smf71txs() {
        return Util.ConvertUnsignedBinary4(this.data, 280);
    }

    public long smf71lgs() {
        return Util.ConvertUnsignedBinary4(this.data, 284);
    }

    public long smf71lfs() {
        return Util.ConvertUnsignedBinary4(this.data, 288);
    }

    public long smf71lss() {
        return Util.ConvertUnsignedBinary4(this.data, 292);
    }

    public long smf71lse() {
        return Util.ConvertUnsignedBinary4(this.data, 296);
    }

    public long smf71nlp() {
        return Util.ConvertUnsignedBinary4(this.data, 300);
    }

    public long smf71xlp() {
        return Util.ConvertUnsignedBinary4(this.data, 304);
    }

    public long smf71alp() {
        return Util.ConvertUnsignedBinary4(this.data, 308);
    }

    public long smf71nlf() {
        return Util.ConvertUnsignedBinary4(this.data, 312);
    }

    public long smf71xlf() {
        return Util.ConvertUnsignedBinary4(this.data, 316);
    }

    public long smf71alf() {
        return Util.ConvertUnsignedBinary4(this.data, 320);
    }

    public long smf71nls() {
        return Util.ConvertUnsignedBinary4(this.data, 324);
    }

    public long smf71xls() {
        return Util.ConvertUnsignedBinary4(this.data, 328);
    }

    public long smf71als() {
        return Util.ConvertUnsignedBinary4(this.data, 332);
    }

    public long smf71mnl() {
        return Util.ConvertUnsignedBinary4(this.data, 336);
    }

    public long smf71mxl() {
        return Util.ConvertUnsignedBinary4(this.data, 340);
    }

    public long smf71avl() {
        return Util.ConvertUnsignedBinary4(this.data, 344);
    }

    public long smf71pmv() {
        return Util.ConvertUnsignedBinary4(this.data, 348);
    }

    public String smf71opt() {
        return Util.ConvertEbcdic(this.data, 352, 8);
    }

    public long smf71pes() {
        return Util.ConvertUnsignedBinary4(this.data, 360);
    }

    public long smf71pea() {
        return Util.ConvertUnsignedBinary4(this.data, 364);
    }

    public long smf71amn() {
        return Util.ConvertUnsignedBinary4(this.data, 368);
    }

    public long smf71amx() {
        return Util.ConvertUnsignedBinary4(this.data, 372);
    }

    public long smf71asa() {
        return Util.ConvertUnsignedBinary4(this.data, 376);
    }

    public long smf71lic() {
        return Util.ConvertUnsignedBinary4(this.data, 380);
    }

    public long smf71hic() {
        return Util.ConvertUnsignedBinary4(this.data, 384);
    }

    public long smf71aca() {
        return Util.ConvertUnsignedBinary4(this.data, 388);
    }

    public long smf71lma() {
        return Util.ConvertUnsignedBinary4(this.data, 392);
    }

    public long smf71hma() {
        return Util.ConvertUnsignedBinary4(this.data, 396);
    }

    public long smf71ama() {
        return Util.ConvertUnsignedBinary4(this.data, 400);
    }

    public long smf71cf() {
        return Util.ConvertUnsignedBinary4(this.data, 404);
    }

    public long smf71ole() {
        return Util.ConvertUnsignedBinary4(this.data, 408);
    }

    public long smf71res() {
        return Util.ConvertUnsignedBinary4(this.data, 412);
    }

    public long smf71msr() {
        return Util.ConvertUnsignedBinary4(this.data, 416);
    }

    public long smf71xsr() {
        return Util.ConvertUnsignedBinary4(this.data, 420);
    }

    public long smf71asr() {
        return Util.ConvertUnsignedBinary4(this.data, 424);
    }

    public long smf71mse() {
        return Util.ConvertUnsignedBinary4(this.data, 428);
    }

    public long smf71xse() {
        return Util.ConvertUnsignedBinary4(this.data, 432);
    }

    public long smf71ase() {
        return Util.ConvertUnsignedBinary4(this.data, 436);
    }

    public long smf71lme() {
        return Util.ConvertUnsignedBinary4(this.data, 440);
    }

    public long smf71lxe() {
        return Util.ConvertUnsignedBinary4(this.data, 444);
    }

    public long smf71lae() {
        return Util.ConvertUnsignedBinary4(this.data, 448);
    }

    public long smf71cme() {
        return Util.ConvertUnsignedBinary4(this.data, 452);
    }

    public long smf71cxe() {
        return Util.ConvertUnsignedBinary4(this.data, 456);
    }

    public long smf71cae() {
        return Util.ConvertUnsignedBinary4(this.data, 460);
    }

    public long smf71mlr() {
        return Util.ConvertUnsignedBinary4(this.data, 464);
    }

    public long smf71xlr() {
        return Util.ConvertUnsignedBinary4(this.data, 468);
    }

    public long smf71alr() {
        return Util.ConvertUnsignedBinary4(this.data, 472);
    }

    public long smf71mle() {
        return Util.ConvertUnsignedBinary4(this.data, 476);
    }

    public long smf71xle() {
        return Util.ConvertUnsignedBinary4(this.data, 480);
    }

    public long smf71ale() {
        return Util.ConvertUnsignedBinary4(this.data, 484);
    }

    public long smf71rme() {
        return Util.ConvertUnsignedBinary4(this.data, 488);
    }

    public long smf71rxe() {
        return Util.ConvertUnsignedBinary4(this.data, 492);
    }

    public long smf71rae() {
        return Util.ConvertUnsignedBinary4(this.data, 496);
    }

    public long smf71isc() {
        return Util.ConvertUnsignedBinary4(this.data, 500);
    }

    public long smf71hme() {
        return Util.ConvertUnsignedBinary4(this.data, 504);
    }

    public long smf71hre() {
        return Util.ConvertUnsignedBinary4(this.data, 508);
    }

    public long smf71hmg() {
        return Util.ConvertUnsignedBinary4(this.data, 512);
    }

    public long smf71hot() {
        return Util.ConvertUnsignedBinary4(this.data, 516);
    }

    public long smf71hin() {
        return Util.ConvertUnsignedBinary4(this.data, 520);
    }

    public long smf71mhe() {
        return Util.ConvertUnsignedBinary4(this.data, 524);
    }

    public long smf71xhe() {
        return Util.ConvertUnsignedBinary4(this.data, 528);
    }

    public long smf71ahe() {
        return Util.ConvertUnsignedBinary4(this.data, 532);
    }

    public long smf71blp() {
        return Util.ConvertUnsignedBinary4(this.data, 536);
    }

    public long smf71blk() {
        return Util.ConvertUnsignedBinary4(this.data, 540);
    }

    public long smf71pws() {
        return Util.ConvertUnsignedBinary4(this.data, 544);
    }

    public long smf71fnm() {
        return Util.ConvertUnsignedBinary4(this.data, 548);
    }

    public Duration smf71pmt() {
        return Util.Binary8CPUTimer(this.data, 552);
    }

    public double smf71pmtSeconds() {
        return Util.ToSeconds(this.smf71pmt());
    }

    public long smf71pmtRawValue() {
        return Util.ConvertSignedBinary8(this.data, 552);
    }

    public long smf71sbi() {
        return Util.ConvertUnsignedBinary4(this.data, 560);
    }

    public long smf71lbi() {
        return Util.ConvertUnsignedBinary4(this.data, 564);
    }

    public double smf71asi() {
        return Util.ConvertLongFPHex(this.data, 568);
    }

    public double smf71aso() {
        return Util.ConvertLongFPHex(this.data, 576);
    }

    public double smf71esi() {
        return Util.ConvertLongFPHex(this.data, 584);
    }

    public double smf71eso() {
        return Util.ConvertLongFPHex(this.data, 592);
    }

    public double smf71mgt() {
        return Util.ConvertLongFPHex(this.data, 600);
    }

    public double smf71xgt() {
        return Util.ConvertLongFPHex(this.data, 608);
    }

    public double smf71agt() {
        return Util.ConvertLongFPHex(this.data, 616);
    }

    public double smf71mgc() {
        return Util.ConvertLongFPHex(this.data, 624);
    }

    public double smf71xgc() {
        return Util.ConvertLongFPHex(this.data, 632);
    }

    public double smf71agc() {
        return Util.ConvertLongFPHex(this.data, 640);
    }

    public double smf71mge() {
        return Util.ConvertLongFPHex(this.data, 648);
    }

    public double smf71xge() {
        return Util.ConvertLongFPHex(this.data, 656);
    }

    public double smf71age() {
        return Util.ConvertLongFPHex(this.data, 664);
    }

    public double smf71mga() {
        return Util.ConvertLongFPHex(this.data, 672);
    }

    public double smf71xga() {
        return Util.ConvertLongFPHex(this.data, 680);
    }

    public double smf71aga() {
        return Util.ConvertLongFPHex(this.data, 688);
    }

    public double smf71mgf() {
        return Util.ConvertLongFPHex(this.data, 696);
    }

    public double smf71xgf() {
        return Util.ConvertLongFPHex(this.data, 704);
    }

    public double smf71agf() {
        return Util.ConvertLongFPHex(this.data, 712);
    }

    public double smf71mgb() {
        return Util.ConvertLongFPHex(this.data, 720);
    }

    public double smf71xgb() {
        return Util.ConvertLongFPHex(this.data, 728);
    }

    public double smf71agb() {
        return Util.ConvertLongFPHex(this.data, 736);
    }

    public double smf71cam() {
        return Util.ConvertLongFPHex(this.data, 744);
    }

    public double smf71cax() {
        return Util.ConvertLongFPHex(this.data, 752);
    }

    public double smf71caa() {
        return Util.ConvertLongFPHex(this.data, 760);
    }

    public double smf71clm() {
        return Util.ConvertLongFPHex(this.data, 768);
    }

    public double smf71clx() {
        return Util.ConvertLongFPHex(this.data, 776);
    }

    public double smf71cla() {
        return Util.ConvertLongFPHex(this.data, 784);
    }

    public double smf71cmm() {
        return Util.ConvertLongFPHex(this.data, 792);
    }

    public double smf71cmx() {
        return Util.ConvertLongFPHex(this.data, 800);
    }

    public double smf71cma() {
        return Util.ConvertLongFPHex(this.data, 808);
    }

    public double smf71chm() {
        return Util.ConvertLongFPHex(this.data, 816);
    }

    public double smf71chx() {
        return Util.ConvertLongFPHex(this.data, 824);
    }

    public double smf71cha() {
        return Util.ConvertLongFPHex(this.data, 832);
    }

    public double smf71eam() {
        return Util.ConvertLongFPHex(this.data, 840);
    }

    public double smf71eax() {
        return Util.ConvertLongFPHex(this.data, 848);
    }

    public double smf71eaa() {
        return Util.ConvertLongFPHex(this.data, 856);
    }

    public double smf71elm() {
        return Util.ConvertLongFPHex(this.data, 864);
    }

    public double smf71elx() {
        return Util.ConvertLongFPHex(this.data, 872);
    }

    public double smf71ela() {
        return Util.ConvertLongFPHex(this.data, 880);
    }

    public double smf71emm() {
        return Util.ConvertLongFPHex(this.data, 888);
    }

    public double smf71emx() {
        return Util.ConvertLongFPHex(this.data, 896);
    }

    public double smf71ema() {
        return Util.ConvertLongFPHex(this.data, 904);
    }

    public double smf71ehm() {
        return Util.ConvertLongFPHex(this.data, 912);
    }

    public double smf71ehx() {
        return Util.ConvertLongFPHex(this.data, 920);
    }

    public double smf71eha() {
        return Util.ConvertLongFPHex(this.data, 928);
    }

    public double smf71mvi() {
        return Util.ConvertLongFPHex(this.data, 936);
    }

    public double smf71xvi() {
        return Util.ConvertLongFPHex(this.data, 944);
    }

    public double smf71avi() {
        return Util.ConvertLongFPHex(this.data, 952);
    }

    public double smf71mhi() {
        return Util.ConvertLongFPHex(this.data, 960);
    }

    public double smf71xhi() {
        return Util.ConvertLongFPHex(this.data, 968);
    }

    public double smf71ahi() {
        return Util.ConvertLongFPHex(this.data, 976);
    }

    public double smf71vws() {
        return Util.ConvertLongFPHex(this.data, 984);
    }

    public double smf71vrs() {
        return Util.ConvertLongFPHex(this.data, 992);
    }

    public double smf71hws() {
        return Util.ConvertLongFPHex(this.data, 1000);
    }

    public double smf71hrs() {
        return Util.ConvertLongFPHex(this.data, 1008);
    }

    public double smf71mfb() {
        return Util.ConvertLongFPHex(this.data, 1016);
    }

    public double smf71xfb() {
        return Util.ConvertLongFPHex(this.data, 1024);
    }

    public double smf71afb() {
        return Util.ConvertLongFPHex(this.data, 1032);
    }

    public double smf71pth() {
        return Util.ConvertLongFPHex(this.data, 1040);
    }

    public double smf71pch() {
        return Util.ConvertLongFPHex(this.data, 1048);
    }

    public double smf71pah() {
        return Util.ConvertLongFPHex(this.data, 1056);
    }

    public double smf71blg() {
        return Util.ConvertLongFPHex(this.data, 1064);
    }

    public double smf71pih() {
        return Util.ConvertLongFPHex(this.data, 1072);
    }

    public double smf71poh() {
        return Util.ConvertLongFPHex(this.data, 1080);
    }

    public long smf71ulm() {
        return Util.ConvertUnsignedBinary4(this.data, 1088);
    }

    public long smf71ulc() {
        return Util.ConvertUnsignedBinary4(this.data, 1092);
    }

    public long smf71uhc() {
        return Util.ConvertUnsignedBinary4(this.data, 1096);
    }

    public long smf71uhx() {
        return Util.ConvertUnsignedBinary4(this.data, 1100);
    }

    public long smf71uam() {
        return Util.ConvertUnsignedBinary4(this.data, 1104);
    }

    public long smf71uac() {
        return Util.ConvertUnsignedBinary4(this.data, 1108);
    }

    public long smf71uax() {
        return Util.ConvertUnsignedBinary4(this.data, 1112);
    }

    public double smf71lom() {
        return Util.ConvertLongFPHex(this.data, 1116);
    }

    public double smf71lox() {
        return Util.ConvertLongFPHex(this.data, 1124);
    }

    public double smf71loa() {
        return Util.ConvertLongFPHex(this.data, 1132);
    }

    public double smf71lrm() {
        return Util.ConvertLongFPHex(this.data, 1140);
    }

    public double smf71lrx() {
        return Util.ConvertLongFPHex(this.data, 1148);
    }

    public double smf71lra() {
        return Util.ConvertLongFPHex(this.data, 1156);
    }

    public double smf71com() {
        return Util.ConvertLongFPHex(this.data, 1164);
    }

    public double smf71cox() {
        return Util.ConvertLongFPHex(this.data, 1172);
    }

    public double smf71coa() {
        return Util.ConvertLongFPHex(this.data, 1180);
    }

    public double smf71crm() {
        return Util.ConvertLongFPHex(this.data, 1188);
    }

    public double smf71crx() {
        return Util.ConvertLongFPHex(this.data, 1196);
    }

    public double smf71cra() {
        return Util.ConvertLongFPHex(this.data, 1204);
    }

    public double smf71cfm() {
        return Util.ConvertLongFPHex(this.data, 1212);
    }

    public double smf71cfx() {
        return Util.ConvertLongFPHex(this.data, 1220);
    }

    public double smf71cfa() {
        return Util.ConvertLongFPHex(this.data, 1228);
    }

    public double smf71csm() {
        return Util.ConvertLongFPHex(this.data, 1236);
    }

    public double smf71csx() {
        return Util.ConvertLongFPHex(this.data, 1244);
    }

    public double smf71csa() {
        return Util.ConvertLongFPHex(this.data, 1252);
    }

    public double smf71som() {
        return Util.ConvertLongFPHex(this.data, 1260);
    }

    public double smf71sox() {
        return Util.ConvertLongFPHex(this.data, 1268);
    }

    public double smf71soa() {
        return Util.ConvertLongFPHex(this.data, 1276);
    }

    public double smf71srm() {
        return Util.ConvertLongFPHex(this.data, 1284);
    }

    public double smf71srx() {
        return Util.ConvertLongFPHex(this.data, 1292);
    }

    public double smf71sra() {
        return Util.ConvertLongFPHex(this.data, 1300);
    }

    public long smf71grn() {
        return Util.ConvertUnsignedBinary4(this.data, 1308);
    }

    public long smf71fbn() {
        return Util.ConvertUnsignedBinary4(this.data, 1312);
    }

    public long smf71frn() {
        return Util.ConvertUnsignedBinary4(this.data, 1316);
    }

    public long smf71ffn() {
        return Util.ConvertUnsignedBinary4(this.data, 1320);
    }

    public long smf711rn() {
        return Util.ConvertUnsignedBinary4(this.data, 1324);
    }

    public long smf71nrn() {
        return Util.ConvertUnsignedBinary4(this.data, 1328);
    }

    public int smf71rfl() {
        return Util.ConvertUnsignedBinary1(this.data, 1332);
    }

    public boolean smf71scm() {
        return Util.ConvertFlag(this.data, this.smf71rfl(), 128);
    }

    public boolean smf71plp() {
        return Util.ConvertFlag(this.data, this.smf71rfl(), 64);
    }

    public boolean smf71DMemI() {
        return Util.ConvertFlag(this.data, this.smf71rfl(), 32);
    }

    public double smf71lfa() {
        return Util.ConvertLongFPHex(this.data, 1336);
    }

    public double smf71l1m() {
        return Util.ConvertLongFPHex(this.data, 1344);
    }

    public double smf71l1x() {
        return Util.ConvertLongFPHex(this.data, 1352);
    }

    public double smf71l1a() {
        return Util.ConvertLongFPHex(this.data, 1360);
    }

    public double smf71l2m() {
        return Util.ConvertLongFPHex(this.data, 1368);
    }

    public double smf71l2x() {
        return Util.ConvertLongFPHex(this.data, 1376);
    }

    public double smf71l2a() {
        return Util.ConvertLongFPHex(this.data, 1384);
    }

    public double smf71l3m() {
        return Util.ConvertLongFPHex(this.data, 1392);
    }

    public double smf71l3x() {
        return Util.ConvertLongFPHex(this.data, 1400);
    }

    public double smf71l3a() {
        return Util.ConvertLongFPHex(this.data, 1408);
    }

    public double smf71l4m() {
        return Util.ConvertLongFPHex(this.data, 1416);
    }

    public double smf71l4x() {
        return Util.ConvertLongFPHex(this.data, 1424);
    }

    public double smf71l4a() {
        return Util.ConvertLongFPHex(this.data, 1432);
    }

    public double smf71l5m() {
        return Util.ConvertLongFPHex(this.data, 1440);
    }

    public double smf71l5x() {
        return Util.ConvertLongFPHex(this.data, 1448);
    }

    public double smf71l5a() {
        return Util.ConvertLongFPHex(this.data, 1456);
    }

    public double smf71l6m() {
        return Util.ConvertLongFPHex(this.data, 1464);
    }

    public double smf71l6x() {
        return Util.ConvertLongFPHex(this.data, 1472);
    }

    public double smf71l6a() {
        return Util.ConvertLongFPHex(this.data, 1480);
    }

    public double smf71l7m() {
        return Util.ConvertLongFPHex(this.data, 1488);
    }

    public double smf71l7x() {
        return Util.ConvertLongFPHex(this.data, 1496);
    }

    public double smf71l7a() {
        return Util.ConvertLongFPHex(this.data, 1504);
    }

    public double smf71s1m() {
        return Util.ConvertLongFPHex(this.data, 1512);
    }

    public double smf71s1x() {
        return Util.ConvertLongFPHex(this.data, 1520);
    }

    public double smf71s1a() {
        return Util.ConvertLongFPHex(this.data, 1528);
    }

    public double smf71s2m() {
        return Util.ConvertLongFPHex(this.data, 1536);
    }

    public double smf71s2x() {
        return Util.ConvertLongFPHex(this.data, 1544);
    }

    public double smf71s2a() {
        return Util.ConvertLongFPHex(this.data, 1552);
    }

    public double smf71s3m() {
        return Util.ConvertLongFPHex(this.data, 1560);
    }

    public double smf71s3x() {
        return Util.ConvertLongFPHex(this.data, 1568);
    }

    public double smf71s3a() {
        return Util.ConvertLongFPHex(this.data, 1576);
    }

    public double smf71s4m() {
        return Util.ConvertLongFPHex(this.data, 1584);
    }

    public double smf71s4x() {
        return Util.ConvertLongFPHex(this.data, 1592);
    }

    public double smf71s4a() {
        return Util.ConvertLongFPHex(this.data, 1600);
    }

    public double smf71s5m() {
        return Util.ConvertLongFPHex(this.data, 1608);
    }

    public double smf71s5x() {
        return Util.ConvertLongFPHex(this.data, 1616);
    }

    public double smf71s5a() {
        return Util.ConvertLongFPHex(this.data, 1624);
    }

    public double smf71s6m() {
        return Util.ConvertLongFPHex(this.data, 1632);
    }

    public double smf71s6x() {
        return Util.ConvertLongFPHex(this.data, 1640);
    }

    public double smf71s6a() {
        return Util.ConvertLongFPHex(this.data, 1648);
    }

    public double smf71c1m() {
        return Util.ConvertLongFPHex(this.data, 1656);
    }

    public double smf71c1x() {
        return Util.ConvertLongFPHex(this.data, 1664);
    }

    public double smf71c1a() {
        return Util.ConvertLongFPHex(this.data, 1672);
    }

    public double smf71c2m() {
        return Util.ConvertLongFPHex(this.data, 1680);
    }

    public double smf71c2x() {
        return Util.ConvertLongFPHex(this.data, 1688);
    }

    public double smf71c2a() {
        return Util.ConvertLongFPHex(this.data, 1696);
    }

    public double smf71c3m() {
        return Util.ConvertLongFPHex(this.data, 1704);
    }

    public double smf71c3x() {
        return Util.ConvertLongFPHex(this.data, 1712);
    }

    public double smf71c3a() {
        return Util.ConvertLongFPHex(this.data, 1720);
    }

    public double smf71c4m() {
        return Util.ConvertLongFPHex(this.data, 1728);
    }

    public double smf71c4x() {
        return Util.ConvertLongFPHex(this.data, 1736);
    }

    public double smf71c4a() {
        return Util.ConvertLongFPHex(this.data, 1744);
    }

    public double smf71tsm() {
        return Util.ConvertLongFPHex(this.data, 1752);
    }

    public double smf71tsx() {
        return Util.ConvertLongFPHex(this.data, 1760);
    }

    public double smf71tsa() {
        return Util.ConvertLongFPHex(this.data, 1768);
    }

    public double smf71asm() {
        return Util.ConvertLongFPHex(this.data, 1776);
    }

    public double smf71asx() {
        return Util.ConvertLongFPHex(this.data, 1784);
    }

    public double smf71asv() {
        return Util.ConvertLongFPHex(this.data, 1792);
    }

    public double smf71bsm() {
        return Util.ConvertLongFPHex(this.data, 1800);
    }

    public double smf71bsx() {
        return Util.ConvertLongFPHex(this.data, 1808);
    }

    public double smf71bsa() {
        return Util.ConvertLongFPHex(this.data, 1816);
    }

    public double smf71usm() {
        return Util.ConvertLongFPHex(this.data, 1824);
    }

    public double smf71usx() {
        return Util.ConvertLongFPHex(this.data, 1832);
    }

    public double smf71usa() {
        return Util.ConvertLongFPHex(this.data, 1840);
    }

    public long smf71tls() {
        return Util.ConvertUnsignedBinary4(this.data, 1848);
    }

    public double smf71s7m() {
        return Util.ConvertLongFPHex(this.data, 1856);
    }

    public double smf71s7x() {
        return Util.ConvertLongFPHex(this.data, 1864);
    }

    public double smf71s7a() {
        return Util.ConvertLongFPHex(this.data, 1872);
    }

    public double smf71lvf() {
        return Util.ConvertLongFPHex(this.data, 1880);
    }

    public double smf71lvs() {
        return Util.ConvertLongFPHex(this.data, 1888);
    }

    public double smf71lvt() {
        return Util.ConvertLongFPHex(this.data, 1896);
    }

    public double smf71lvr() {
        return Util.ConvertLongFPHex(this.data, 1904);
    }

    public double smf71lvx() {
        return Util.ConvertLongFPHex(this.data, 1912);
    }

    public double smf71lvu() {
        return Util.ConvertLongFPHex(this.data, 1920);
    }

    public double smf71lvv() {
        return Util.ConvertLongFPHex(this.data, 1928);
    }

    public double smf71lvm() {
        return Util.ConvertLongFPHex(this.data, 1936);
    }

    public double smf71lvb() {
        return Util.ConvertLongFPHex(this.data, 1944);
    }

    public long smf71mcf() {
        return Util.ConvertUnsignedBinary4(this.data, 1952);
    }

    public double smf71cpm() {
        return Util.ConvertLongFPHex(this.data, 1960);
    }

    public double smf71cpx() {
        return Util.ConvertLongFPHex(this.data, 1968);
    }

    public double smf71cpa() {
        return Util.ConvertLongFPHex(this.data, 1976);
    }

    public double smf714km() {
        return Util.ConvertLongFPHex(this.data, 1984);
    }

    public double smf714kx() {
        return Util.ConvertLongFPHex(this.data, 1992);
    }

    public double smf714ka() {
        return Util.ConvertLongFPHex(this.data, 2000);
    }

    public double smf71plm() {
        return Util.ConvertLongFPHex(this.data, 2008);
    }

    public double smf71plx() {
        return Util.ConvertLongFPHex(this.data, 2016);
    }

    public double smf71pla() {
        return Util.ConvertLongFPHex(this.data, 2024);
    }

    public double smf71gom() {
        return Util.ConvertLongFPHex(this.data, 2032);
    }

    public double smf71gox() {
        return Util.ConvertLongFPHex(this.data, 2040);
    }

    public double smf71goa() {
        return Util.ConvertLongFPHex(this.data, 2048);
    }

    public double smf71grm() {
        return Util.ConvertLongFPHex(this.data, 2056);
    }

    public double smf71grx() {
        return Util.ConvertLongFPHex(this.data, 2064);
    }

    public double smf71gra() {
        return Util.ConvertLongFPHex(this.data, 2072);
    }

    public double smf71gum() {
        return Util.ConvertLongFPHex(this.data, 2080);
    }

    public double smf71gux() {
        return Util.ConvertLongFPHex(this.data, 2088);
    }

    public double smf71gua() {
        return Util.ConvertLongFPHex(this.data, 2096);
    }

    public double smf71guh() {
        return Util.ConvertLongFPHex(this.data, 2104);
    }

    public double smf71gam() {
        return Util.ConvertLongFPHex(this.data, 2112);
    }

    public double smf71gax() {
        return Util.ConvertLongFPHex(this.data, 2120);
    }

    public double smf71gaa() {
        return Util.ConvertLongFPHex(this.data, 2128);
    }

    public double smf71gfm() {
        return Util.ConvertLongFPHex(this.data, 2136);
    }

    public double smf71gfx() {
        return Util.ConvertLongFPHex(this.data, 2144);
    }

    public double smf71gfa() {
        return Util.ConvertLongFPHex(this.data, 2152);
    }

    public double smf71nnf() {
        return Util.ConvertLongFPHex(this.data, 2160);
    }

    public double smf71lsi() {
        return Util.ConvertLongFPHex(this.data, 2168);
    }

    public double smf71lri() {
        return Util.ConvertLongFPHex(this.data, 2176);
    }

    public double smf71mhw() {
        return Util.ConvertLongFPHex(this.data, 2184);
    }

    public double smf71pis() {
        return Util.ConvertLongFPHex(this.data, 2192);
    }

    public double smf71pos() {
        return Util.ConvertLongFPHex(this.data, 2200);
    }

    public double smf71pi1() {
        return Util.ConvertLongFPHex(this.data, 2208);
    }

    public double smf71po1() {
        return Util.ConvertLongFPHex(this.data, 2216);
    }

    public double smf71l8m() {
        return Util.ConvertLongFPHex(this.data, 2224);
    }

    public double smf71l8x() {
        return Util.ConvertLongFPHex(this.data, 2232);
    }

    public double smf71l8a() {
        return Util.ConvertLongFPHex(this.data, 2240);
    }

    public double smf71l9m() {
        return Util.ConvertLongFPHex(this.data, 2248);
    }

    public double smf71l9x() {
        return Util.ConvertLongFPHex(this.data, 2256);
    }

    public double smf71l9a() {
        return Util.ConvertLongFPHex(this.data, 2264);
    }

    public double smf71l10m() {
        return Util.ConvertLongFPHex(this.data, 2272);
    }

    public double smf71l10x() {
        return Util.ConvertLongFPHex(this.data, 2280);
    }

    public double smf71l10a() {
        return Util.ConvertLongFPHex(this.data, 2288);
    }

    public double smf71m6c() {
        return Util.ConvertLongFPHex(this.data, 2296);
    }

    public double smf71x6c() {
        return Util.ConvertLongFPHex(this.data, 2304);
    }

    public double smf71a6c() {
        return Util.ConvertLongFPHex(this.data, 2312);
    }

    public double smf71m6f() {
        return Util.ConvertLongFPHex(this.data, 2320);
    }

    public double smf71x6f() {
        return Util.ConvertLongFPHex(this.data, 2328);
    }

    public double smf71a6f() {
        return Util.ConvertLongFPHex(this.data, 2336);
    }

    public double smf71m6b() {
        return Util.ConvertLongFPHex(this.data, 2344);
    }

    public double smf71x6b() {
        return Util.ConvertLongFPHex(this.data, 2352);
    }

    public double smf71a6b() {
        return Util.ConvertLongFPHex(this.data, 2360);
    }

    public double smf71m6a() {
        return Util.ConvertLongFPHex(this.data, 2368);
    }

    public double smf71x6a() {
        return Util.ConvertLongFPHex(this.data, 2376);
    }

    public double smf71a6a() {
        return Util.ConvertLongFPHex(this.data, 2384);
    }

    public double smf71m6s() {
        return Util.ConvertLongFPHex(this.data, 2392);
    }

    public double smf71x6s() {
        return Util.ConvertLongFPHex(this.data, 2400);
    }

    public double smf71a6s() {
        return Util.ConvertLongFPHex(this.data, 2408);
    }

    public double smf71m6t() {
        return Util.ConvertLongFPHex(this.data, 2416);
    }

    public double smf71x6t() {
        return Util.ConvertLongFPHex(this.data, 2424);
    }

    public double smf71a6t() {
        return Util.ConvertLongFPHex(this.data, 2432);
    }

    public double smf71DMemAssignable2G() {
        return Util.ConvertLongFPHex(this.data, 2440);
    }

    public double smf71DMemNumberOfJobsUsingDmemM() {
        return Util.ConvertLongFPHex(this.data, 2448);
    }

    public double smf71DMemNumberOfJobsUsingDmemX() {
        return Util.ConvertLongFPHex(this.data, 2456);
    }

    public double smf71DMemNumberOfJobsUsingDmemA() {
        return Util.ConvertLongFPHex(this.data, 2464);
    }

    public double smf71DMemTotal2GM() {
        return Util.ConvertLongFPHex(this.data, 2472);
    }

    public double smf71DMemTotal2GX() {
        return Util.ConvertLongFPHex(this.data, 2480);
    }

    public double smf71DMemTotal2GA() {
        return Util.ConvertLongFPHex(this.data, 2488);
    }

    public double smf71DMemTotalOnline2GM() {
        return Util.ConvertLongFPHex(this.data, 2496);
    }

    public double smf71DMemTotalOnline2GX() {
        return Util.ConvertLongFPHex(this.data, 2504);
    }

    public double smf71DMemTotalOnline2GA() {
        return Util.ConvertLongFPHex(this.data, 2512);
    }

    public double smf71DMemAvailable2GM() {
        return Util.ConvertLongFPHex(this.data, 2520);
    }

    public double smf71DMemAvailable2GX() {
        return Util.ConvertLongFPHex(this.data, 2528);
    }

    public double smf71DMemAvailable2GA() {
        return Util.ConvertLongFPHex(this.data, 2536);
    }

    public double smf71DMemRequested2GM() {
        return Util.ConvertLongFPHex(this.data, 2544);
    }

    public double smf71DMemRequested2GX() {
        return Util.ConvertLongFPHex(this.data, 2552);
    }

    public double smf71DMemRequested2GA() {
        return Util.ConvertLongFPHex(this.data, 2560);
    }

    public double smf71DMemMinRequested2GM() {
        return Util.ConvertLongFPHex(this.data, 2568);
    }

    public double smf71DMemMinRequested2GX() {
        return Util.ConvertLongFPHex(this.data, 2576);
    }

    public double smf71DMemMinRequested2GA() {
        return Util.ConvertLongFPHex(this.data, 2584);
    }

    public double smf71DMemAssigned2GM() {
        return Util.ConvertLongFPHex(this.data, 2592);
    }

    public double smf71DMemAssigned2GX() {
        return Util.ConvertLongFPHex(this.data, 2600);
    }

    public double smf71DMemAssigned2GA() {
        return Util.ConvertLongFPHex(this.data, 2608);
    }

    public double smf71DMemInUseAs2GM() {
        return Util.ConvertLongFPHex(this.data, 2616);
    }

    public double smf71DMemInUseAs2GX() {
        return Util.ConvertLongFPHex(this.data, 2624);
    }

    public double smf71DMemInUseAs2GA() {
        return Util.ConvertLongFPHex(this.data, 2632);
    }

    public double smf71DMemInUseAs1MFixedM() {
        return Util.ConvertLongFPHex(this.data, 2640);
    }

    public double smf71DMemInUseAs1MFixedX() {
        return Util.ConvertLongFPHex(this.data, 2648);
    }

    public double smf71DMemInUseAs1MFixedA() {
        return Util.ConvertLongFPHex(this.data, 2656);
    }

    public double smf71DMemInUseAs1MPageableM() {
        return Util.ConvertLongFPHex(this.data, 2664);
    }

    public double smf71DMemInUseAs1MPageableX() {
        return Util.ConvertLongFPHex(this.data, 2672);
    }

    public double smf71DMemInUseAs1MPageableA() {
        return Util.ConvertLongFPHex(this.data, 2680);
    }

    public double smf71DMemInUseAs4KM() {
        return Util.ConvertLongFPHex(this.data, 2688);
    }

    public double smf71DMemInUseAs4KX() {
        return Util.ConvertLongFPHex(this.data, 2696);
    }

    public double smf71DMemInUseAs4KA() {
        return Util.ConvertLongFPHex(this.data, 2704);
    }

    public double smf71DMemInUseAsDATTables4KM() {
        return Util.ConvertLongFPHex(this.data, 2712);
    }

    public double smf71DMemInUseAsDATTables4KX() {
        return Util.ConvertLongFPHex(this.data, 2720);
    }

    public double smf71DMemInUseAsDATTables4KA() {
        return Util.ConvertLongFPHex(this.data, 2728);
    }

    public static PagingDataSection create(byte[] Data2, int offset, int length) {
        return new PagingDataSection(Data2, offset, length);
    }

    static enum Field {
        smf71pin(0, 4),
        smf71pot(4, 4),
        smf71prc(8, 4),
        smf71ssq(12, 4),
        smf71sin(16, 4),
        smf71sot(20, 4),
        smf71vin(24, 4),
        smf71vot(28, 4),
        smf71sni(36, 4),
        smf71sno(40, 4),
        smf71lni(48, 4),
        smf71afc(56, 4),
        smf71tfc(60, 4),
        smf71tsc(64, 4),
        smf71dsc(68, 4),
        smf71vsc(72, 4),
        smf71nsc(76, 4),
        smf71fin(80, 4),
        smf71mnf(84, 4),
        smf71mxf(88, 4),
        smf71avf(92, 4),
        smf71mnp(96, 4),
        smf71mxp(100, 4),
        smf71avp(104, 4),
        smf71mns(108, 4),
        smf71mxs(112, 4),
        smf71avs(116, 4),
        smf71mnt(120, 4),
        smf71mxt(124, 4),
        smf71avt(128, 4),
        smf71mnq(132, 4),
        smf71mxq(136, 4),
        smf71avq(140, 4),
        smf71mnc(144, 4),
        smf71mxc(148, 4),
        smf71avc(152, 4),
        smf71mnr(156, 4),
        smf71mxr(160, 4),
        smf71avr(164, 4),
        smf71mnx(168, 4),
        smf71mxx(172, 4),
        smf71avx(176, 4),
        smf71mnu(180, 4),
        smf71mxu(184, 4),
        smf71avu(188, 4),
        smf71mnv(192, 4),
        smf71mxv(196, 4),
        smf71avv(200, 4),
        smf71mnm(204, 4),
        smf71mxm(208, 4),
        smf71avm(212, 4),
        smf71mnb(216, 4),
        smf71mxb(220, 4),
        smf71avb(224, 4),
        smf71mna(228, 4),
        smf71mxa(232, 4),
        smf71is1(236, 2),
        smf71is2(238, 2),
        smf71vme(240, 4),
        smf71vmg(244, 4),
        smf71vre(248, 4),
        smf71mve(252, 4),
        smf71xve(256, 4),
        smf71ave(260, 4),
        smf71rss(264, 4),
        smf71exs(268, 4),
        smf71ees(272, 4),
        smf71tos(276, 4),
        smf71txs(280, 4),
        smf71lgs(284, 4),
        smf71lfs(288, 4),
        smf71lss(292, 4),
        smf71lse(296, 4),
        smf71nlp(300, 4),
        smf71xlp(304, 4),
        smf71alp(308, 4),
        smf71nlf(312, 4),
        smf71xlf(316, 4),
        smf71alf(320, 4),
        smf71nls(324, 4),
        smf71xls(328, 4),
        smf71als(332, 4),
        smf71mnl(336, 4),
        smf71mxl(340, 4),
        smf71avl(344, 4),
        smf71pmv(348, 4),
        smf71opt(352, 8),
        smf71pes(360, 4),
        smf71pea(364, 4),
        smf71amn(368, 4),
        smf71amx(372, 4),
        smf71asa(376, 4),
        smf71lic(380, 4),
        smf71hic(384, 4),
        smf71aca(388, 4),
        smf71lma(392, 4),
        smf71hma(396, 4),
        smf71ama(400, 4),
        smf71cf(404, 4),
        smf71ole(408, 4),
        smf71res(412, 4),
        smf71msr(416, 4),
        smf71xsr(420, 4),
        smf71asr(424, 4),
        smf71mse(428, 4),
        smf71xse(432, 4),
        smf71ase(436, 4),
        smf71lme(440, 4),
        smf71lxe(444, 4),
        smf71lae(448, 4),
        smf71cme(452, 4),
        smf71cxe(456, 4),
        smf71cae(460, 4),
        smf71mlr(464, 4),
        smf71xlr(468, 4),
        smf71alr(472, 4),
        smf71mle(476, 4),
        smf71xle(480, 4),
        smf71ale(484, 4),
        smf71rme(488, 4),
        smf71rxe(492, 4),
        smf71rae(496, 4),
        smf71isc(500, 4),
        smf71hme(504, 4),
        smf71hre(508, 4),
        smf71hmg(512, 4),
        smf71hot(516, 4),
        smf71hin(520, 4),
        smf71mhe(524, 4),
        smf71xhe(528, 4),
        smf71ahe(532, 4),
        smf71blp(536, 4),
        smf71blk(540, 4),
        smf71pws(544, 4),
        smf71fnm(548, 4),
        smf71pmt(552, 8),
        smf71sbi(560, 4),
        smf71lbi(564, 4),
        smf71asi(568, 8),
        smf71aso(576, 8),
        smf71esi(584, 8),
        smf71eso(592, 8),
        smf71mgt(600, 8),
        smf71xgt(608, 8),
        smf71agt(616, 8),
        smf71mgc(624, 8),
        smf71xgc(632, 8),
        smf71agc(640, 8),
        smf71mge(648, 8),
        smf71xge(656, 8),
        smf71age(664, 8),
        smf71mga(672, 8),
        smf71xga(680, 8),
        smf71aga(688, 8),
        smf71mgf(696, 8),
        smf71xgf(704, 8),
        smf71agf(712, 8),
        smf71mgb(720, 8),
        smf71xgb(728, 8),
        smf71agb(736, 8),
        smf71cam(744, 8),
        smf71cax(752, 8),
        smf71caa(760, 8),
        smf71clm(768, 8),
        smf71clx(776, 8),
        smf71cla(784, 8),
        smf71cmm(792, 8),
        smf71cmx(800, 8),
        smf71cma(808, 8),
        smf71chm(816, 8),
        smf71chx(824, 8),
        smf71cha(832, 8),
        smf71eam(840, 8),
        smf71eax(848, 8),
        smf71eaa(856, 8),
        smf71elm(864, 8),
        smf71elx(872, 8),
        smf71ela(880, 8),
        smf71emm(888, 8),
        smf71emx(896, 8),
        smf71ema(904, 8),
        smf71ehm(912, 8),
        smf71ehx(920, 8),
        smf71eha(928, 8),
        smf71mvi(936, 8),
        smf71xvi(944, 8),
        smf71avi(952, 8),
        smf71mhi(960, 8),
        smf71xhi(968, 8),
        smf71ahi(976, 8),
        smf71vws(984, 8),
        smf71vrs(992, 8),
        smf71hws(1000, 8),
        smf71hrs(1008, 8),
        smf71mfb(1016, 8),
        smf71xfb(1024, 8),
        smf71afb(1032, 8),
        smf71pth(1040, 8),
        smf71pch(1048, 8),
        smf71pah(1056, 8),
        smf71blg(1064, 8),
        smf71pih(1072, 8),
        smf71poh(1080, 8),
        smf71ulm(1088, 4),
        smf71ulc(1092, 4),
        smf71uhc(1096, 4),
        smf71uhx(1100, 4),
        smf71uam(1104, 4),
        smf71uac(1108, 4),
        smf71uax(1112, 4),
        smf71lom(1116, 8),
        smf71lox(1124, 8),
        smf71loa(1132, 8),
        smf71lrm(1140, 8),
        smf71lrx(1148, 8),
        smf71lra(1156, 8),
        smf71com(1164, 8),
        smf71cox(1172, 8),
        smf71coa(1180, 8),
        smf71crm(1188, 8),
        smf71crx(1196, 8),
        smf71cra(1204, 8),
        smf71cfm(1212, 8),
        smf71cfx(1220, 8),
        smf71cfa(1228, 8),
        smf71csm(1236, 8),
        smf71csx(1244, 8),
        smf71csa(1252, 8),
        smf71som(1260, 8),
        smf71sox(1268, 8),
        smf71soa(1276, 8),
        smf71srm(1284, 8),
        smf71srx(1292, 8),
        smf71sra(1300, 8),
        smf71grn(1308, 4),
        smf71fbn(1312, 4),
        smf71frn(1316, 4),
        smf71ffn(1320, 4),
        smf711rn(1324, 4),
        smf71nrn(1328, 4),
        smf71rfl(1332, 1),
        smf71lfa(1336, 8),
        smf71l1m(1344, 8),
        smf71l1x(1352, 8),
        smf71l1a(1360, 8),
        smf71l2m(1368, 8),
        smf71l2x(1376, 8),
        smf71l2a(1384, 8),
        smf71l3m(1392, 8),
        smf71l3x(1400, 8),
        smf71l3a(1408, 8),
        smf71l4m(1416, 8),
        smf71l4x(1424, 8),
        smf71l4a(1432, 8),
        smf71l5m(1440, 8),
        smf71l5x(1448, 8),
        smf71l5a(1456, 8),
        smf71l6m(1464, 8),
        smf71l6x(1472, 8),
        smf71l6a(1480, 8),
        smf71l7m(1488, 8),
        smf71l7x(1496, 8),
        smf71l7a(1504, 8),
        smf71s1m(1512, 8),
        smf71s1x(1520, 8),
        smf71s1a(1528, 8),
        smf71s2m(1536, 8),
        smf71s2x(1544, 8),
        smf71s2a(1552, 8),
        smf71s3m(1560, 8),
        smf71s3x(1568, 8),
        smf71s3a(1576, 8),
        smf71s4m(1584, 8),
        smf71s4x(1592, 8),
        smf71s4a(1600, 8),
        smf71s5m(1608, 8),
        smf71s5x(1616, 8),
        smf71s5a(1624, 8),
        smf71s6m(1632, 8),
        smf71s6x(1640, 8),
        smf71s6a(1648, 8),
        smf71c1m(1656, 8),
        smf71c1x(1664, 8),
        smf71c1a(1672, 8),
        smf71c2m(1680, 8),
        smf71c2x(1688, 8),
        smf71c2a(1696, 8),
        smf71c3m(1704, 8),
        smf71c3x(1712, 8),
        smf71c3a(1720, 8),
        smf71c4m(1728, 8),
        smf71c4x(1736, 8),
        smf71c4a(1744, 8),
        smf71tsm(1752, 8),
        smf71tsx(1760, 8),
        smf71tsa(1768, 8),
        smf71asm(1776, 8),
        smf71asx(1784, 8),
        smf71asv(1792, 8),
        smf71bsm(1800, 8),
        smf71bsx(1808, 8),
        smf71bsa(1816, 8),
        smf71usm(1824, 8),
        smf71usx(1832, 8),
        smf71usa(1840, 8),
        smf71tls(1848, 4),
        smf71s7m(1856, 8),
        smf71s7x(1864, 8),
        smf71s7a(1872, 8),
        smf71lvf(1880, 8),
        smf71lvs(1888, 8),
        smf71lvt(1896, 8),
        smf71lvr(1904, 8),
        smf71lvx(1912, 8),
        smf71lvu(1920, 8),
        smf71lvv(1928, 8),
        smf71lvm(1936, 8),
        smf71lvb(1944, 8),
        smf71mcf(1952, 4),
        smf71cpm(1960, 8),
        smf71cpx(1968, 8),
        smf71cpa(1976, 8),
        smf714km(1984, 8),
        smf714kx(1992, 8),
        smf714ka(2000, 8),
        smf71plm(2008, 8),
        smf71plx(2016, 8),
        smf71pla(2024, 8),
        smf71gom(2032, 8),
        smf71gox(2040, 8),
        smf71goa(2048, 8),
        smf71grm(2056, 8),
        smf71grx(2064, 8),
        smf71gra(2072, 8),
        smf71gum(2080, 8),
        smf71gux(2088, 8),
        smf71gua(2096, 8),
        smf71guh(2104, 8),
        smf71gam(2112, 8),
        smf71gax(2120, 8),
        smf71gaa(2128, 8),
        smf71gfm(2136, 8),
        smf71gfx(2144, 8),
        smf71gfa(2152, 8),
        smf71nnf(2160, 8),
        smf71lsi(2168, 8),
        smf71lri(2176, 8),
        smf71mhw(2184, 8),
        smf71pis(2192, 8),
        smf71pos(2200, 8),
        smf71pi1(2208, 8),
        smf71po1(2216, 8),
        smf71l8m(2224, 8),
        smf71l8x(2232, 8),
        smf71l8a(2240, 8),
        smf71l9m(2248, 8),
        smf71l9x(2256, 8),
        smf71l9a(2264, 8),
        smf71l10m(2272, 8),
        smf71l10x(2280, 8),
        smf71l10a(2288, 8),
        smf71m6c(2296, 8),
        smf71x6c(2304, 8),
        smf71a6c(2312, 8),
        smf71m6f(2320, 8),
        smf71x6f(2328, 8),
        smf71a6f(2336, 8),
        smf71m6b(2344, 8),
        smf71x6b(2352, 8),
        smf71a6b(2360, 8),
        smf71m6a(2368, 8),
        smf71x6a(2376, 8),
        smf71a6a(2384, 8),
        smf71m6s(2392, 8),
        smf71x6s(2400, 8),
        smf71a6s(2408, 8),
        smf71m6t(2416, 8),
        smf71x6t(2424, 8),
        smf71a6t(2432, 8),
        smf71DMemAssignable2G(2440, 8),
        smf71DMemNumberOfJobsUsingDmemM(2448, 8),
        smf71DMemNumberOfJobsUsingDmemX(2456, 8),
        smf71DMemNumberOfJobsUsingDmemA(2464, 8),
        smf71DMemTotal2GM(2472, 8),
        smf71DMemTotal2GX(2480, 8),
        smf71DMemTotal2GA(2488, 8),
        smf71DMemTotalOnline2GM(2496, 8),
        smf71DMemTotalOnline2GX(2504, 8),
        smf71DMemTotalOnline2GA(2512, 8),
        smf71DMemAvailable2GM(2520, 8),
        smf71DMemAvailable2GX(2528, 8),
        smf71DMemAvailable2GA(2536, 8),
        smf71DMemRequested2GM(2544, 8),
        smf71DMemRequested2GX(2552, 8),
        smf71DMemRequested2GA(2560, 8),
        smf71DMemMinRequested2GM(2568, 8),
        smf71DMemMinRequested2GX(2576, 8),
        smf71DMemMinRequested2GA(2584, 8),
        smf71DMemAssigned2GM(2592, 8),
        smf71DMemAssigned2GX(2600, 8),
        smf71DMemAssigned2GA(2608, 8),
        smf71DMemInUseAs2GM(2616, 8),
        smf71DMemInUseAs2GX(2624, 8),
        smf71DMemInUseAs2GA(2632, 8),
        smf71DMemInUseAs1MFixedM(2640, 8),
        smf71DMemInUseAs1MFixedX(2648, 8),
        smf71DMemInUseAs1MFixedA(2656, 8),
        smf71DMemInUseAs1MPageableM(2664, 8),
        smf71DMemInUseAs1MPageableX(2672, 8),
        smf71DMemInUseAs1MPageableA(2680, 8),
        smf71DMemInUseAs4KM(2688, 8),
        smf71DMemInUseAs4KX(2696, 8),
        smf71DMemInUseAs4KA(2704, 8),
        smf71DMemInUseAsDATTables4KM(2712, 8),
        smf71DMemInUseAsDATTables4KX(2720, 8),
        smf71DMemInUseAsDATTables4KA(2728, 8);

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

