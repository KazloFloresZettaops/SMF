/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.db2.section;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.db2.SmfDb2Record;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;
import java.time.Duration;
import java.time.ZonedDateTime;

public final class Qwac
extends SmfData {
    public static final int QWACCLS2 = 1;
    public static final int QWACCLS3 = 2;
    public static final int QWACCL2O = 4;
    public static final int QWACCL3O = 8;
    public static final int QWACCL7O = 16;
    public static final int QWACCL8O = 32;
    public static final int QWACPARR = 64;
    public static final int QWACBADE = 1024;
    public static final int QWAC_RU_PARQRY = 32768;
    public static final int QWAC_RU_AT = 16384;
    public static final int QWAC_PQSYNC = 640;
    public static final int QWACEND = 728;
    public static final int QWACRACC = 1;
    public static final int QWACRSTG = 2;
    public static final int QWACRSTL = 3;
    public static final int QWACRIFI = 4;
    public static final int QWACRSUS = 6;
    public static final int QWACRNUS = 8;
    public static final int QWACRINA = 10;
    public static final int QWACRIN2 = 11;
    public static final int QWACRDEA = 12;
    public static final int QWACRAAC = 14;
    public static final int QWACEOTN = 16;
    public static final int QWACEOTA = 20;
    public static final int QWACEOMA = 24;
    public static final int QWACRESI = 28;
    public static final int QWACCANF = 32;
    public static final int QWACETIN = 40;
    public static final int QWACETIA = 44;
    public static final int QWACEMIA = 48;
    public static final int QWACCNFI = 56;

    private Qwac(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        super(Data2, offset, length);
    }

    public ZonedDateTime qwacbsc() {
        return Util.Binary8xStckTime(this.data, 0);
    }

    public BigInteger qwacbscRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 0);
    }

    public ZonedDateTime qwacesc() {
        return Util.Binary8xStckTime(this.data, 8);
    }

    public BigInteger qwacescRawValue() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 8);
    }

    public Duration qwacbjst() {
        return Util.Binary8StckInterval(this.data, 16);
    }

    public double qwacbjstSeconds() {
        return Util.ToSeconds(this.qwacbjst());
    }

    public long qwacbjstRawValue() {
        return Util.ConvertSignedBinary8(this.data, 16);
    }

    public Duration qwacejst() {
        return Util.Binary8StckInterval(this.data, 24);
    }

    public double qwacejstSeconds() {
        return Util.ToSeconds(this.qwacejst());
    }

    public long qwacejstRawValue() {
        return Util.ConvertSignedBinary8(this.data, 24);
    }

    public Duration qwacbsrb() {
        return Util.Binary8StckInterval(this.data, 32);
    }

    public double qwacbsrbSeconds() {
        return Util.ToSeconds(this.qwacbsrb());
    }

    public long qwacbsrbRawValue() {
        return Util.ConvertSignedBinary8(this.data, 32);
    }

    public Duration qwacesrb() {
        return Util.Binary8StckInterval(this.data, 40);
    }

    public double qwacesrbSeconds() {
        return Util.ToSeconds(this.qwacesrb());
    }

    public long qwacesrbRawValue() {
        return Util.ConvertSignedBinary8(this.data, 40);
    }

    public long qwacrinv() {
        return Util.ConvertUnsignedBinary4(this.data, 48);
    }

    public String qwacnid() {
        return Util.ConvertEbcdic(this.data, 52, 16);
    }

    public long qwaccomm() {
        return Util.ConvertUnsignedBinary4(this.data, 68);
    }

    public long qwacabrt() {
        return Util.ConvertUnsignedBinary4(this.data, 72);
    }

    public Duration qwacasc() {
        return Util.Binary8StckInterval(this.data, 76);
    }

    public double qwacascSeconds() {
        return Util.ToSeconds(this.qwacasc());
    }

    public long qwacascRawValue() {
        return Util.ConvertSignedBinary8(this.data, 76);
    }

    public Duration qwacajst() {
        return Util.Binary8StckInterval(this.data, 84);
    }

    public double qwacajstSeconds() {
        return Util.ToSeconds(this.qwacajst());
    }

    public long qwacajstRawValue() {
        return Util.ConvertSignedBinary8(this.data, 84);
    }

    public Duration qwacasrb() {
        return Util.Binary8StckInterval(this.data, 92);
    }

    public double qwacasrbSeconds() {
        return Util.ToSeconds(this.qwacasrb());
    }

    public long qwacasrbRawValue() {
        return Util.ConvertSignedBinary8(this.data, 92);
    }

    public Duration qwacawti() {
        return Util.Binary8StckInterval(this.data, 100);
    }

    public double qwacawtiSeconds() {
        return Util.ToSeconds(this.qwacawti());
    }

    public long qwacawtiRawValue() {
        return Util.ConvertSignedBinary8(this.data, 100);
    }

    public Duration qwacawtl() {
        return Util.Binary8StckInterval(this.data, 108);
    }

    public double qwacawtlSeconds() {
        return Util.ToSeconds(this.qwacawtl());
    }

    public long qwacawtlRawValue() {
        return Util.ConvertSignedBinary8(this.data, 108);
    }

    public long qwacarna() {
        return Util.ConvertUnsignedBinary4(this.data, 116);
    }

    public long qwacarne() {
        return Util.ConvertUnsignedBinary4(this.data, 120);
    }

    public Duration qwacawtr() {
        return Util.Binary8StckInterval(this.data, 124);
    }

    public double qwacawtrSeconds() {
        return Util.ToSeconds(this.qwacawtr());
    }

    public long qwacawtrRawValue() {
        return Util.ConvertSignedBinary8(this.data, 124);
    }

    public Duration qwacawtw() {
        return Util.Binary8StckInterval(this.data, 132);
    }

    public double qwacawtwSeconds() {
        return Util.ToSeconds(this.qwacawtw());
    }

    public long qwacawtwRawValue() {
        return Util.ConvertSignedBinary8(this.data, 132);
    }

    public Duration qwacawte() {
        return Util.Binary8StckInterval(this.data, 140);
    }

    public double qwacawteSeconds() {
        return Util.ToSeconds(this.qwacawte());
    }

    public long qwacawteRawValue() {
        return Util.ConvertSignedBinary8(this.data, 140);
    }

    public Duration qwacawlh() {
        return Util.Binary8StckInterval(this.data, 148);
    }

    public double qwacawlhSeconds() {
        return Util.ToSeconds(this.qwacawlh());
    }

    public long qwacawlhRawValue() {
        return Util.ConvertSignedBinary8(this.data, 148);
    }

    public long qwacarnl() {
        return Util.ConvertUnsignedBinary4(this.data, 156);
    }

    public long qwacarnr() {
        return Util.ConvertUnsignedBinary4(this.data, 160);
    }

    public long qwacarnw() {
        return Util.ConvertUnsignedBinary4(this.data, 164);
    }

    public long qwacarns() {
        return Util.ConvertUnsignedBinary4(this.data, 168);
    }

    public long qwacarlh() {
        return Util.ConvertUnsignedBinary4(this.data, 172);
    }

    public long qwacarlg() {
        return Util.ConvertUnsignedBinary4(this.data, 176);
    }

    public Duration qwacawlg() {
        return Util.Binary8StckInterval(this.data, 180);
    }

    public double qwacawlgSeconds() {
        return Util.ToSeconds(this.qwacawlg());
    }

    public long qwacawlgRawValue() {
        return Util.ConvertSignedBinary8(this.data, 180);
    }

    public long qwacalbc() {
        return Util.ConvertUnsignedBinary4(this.data, 188);
    }

    public Duration qwacalbw() {
        return Util.Binary8StckInterval(this.data, 192);
    }

    public double qwacalbwSeconds() {
        return Util.ToSeconds(this.qwacalbw());
    }

    public long qwacalbwRawValue() {
        return Util.ConvertSignedBinary8(this.data, 192);
    }

    public long qwacaacc() {
        return Util.ConvertUnsignedBinary4(this.data, 200);
    }

    public Duration qwacaacw() {
        return Util.Binary8StckInterval(this.data, 204);
    }

    public double qwacaacwSeconds() {
        return Util.ToSeconds(this.qwacaacw());
    }

    public long qwacaacwRawValue() {
        return Util.ConvertSignedBinary8(this.data, 204);
    }

    public Duration qwacawtp() {
        return Util.Binary8StckInterval(this.data, 212);
    }

    public double qwacawtpSeconds() {
        return Util.ToSeconds(this.qwacawtp());
    }

    public long qwacawtpRawValue() {
        return Util.ConvertSignedBinary8(this.data, 212);
    }

    public long qwacarnh() {
        return Util.ConvertUnsignedBinary4(this.data, 220);
    }

    public int qwacflgs() {
        return Util.ConvertUnsignedBinary2(this.data, 224);
    }

    public boolean qwaccls2() {
        return Util.ConvertFlag(this.data, this.qwacflgs(), 1, Field.qwacflgs.length, 1);
    }

    public boolean qwaccls3() {
        return Util.ConvertFlag(this.data, this.qwacflgs(), 2, Field.qwacflgs.length, 1);
    }

    public boolean qwaccl2o() {
        return Util.ConvertFlag(this.data, this.qwacflgs(), 4, Field.qwacflgs.length, 1);
    }

    public boolean qwaccl3o() {
        return Util.ConvertFlag(this.data, this.qwacflgs(), 8, Field.qwacflgs.length, 1);
    }

    public boolean qwaccl7o() {
        return Util.ConvertFlag(this.data, this.qwacflgs(), 16, Field.qwacflgs.length, 1);
    }

    public boolean qwaccl8o() {
        return Util.ConvertFlag(this.data, this.qwacflgs(), 32, Field.qwacflgs.length, 1);
    }

    public boolean qwacparr() {
        return Util.ConvertFlag(this.data, this.qwacflgs(), 64, Field.qwacflgs.length, 1);
    }

    public boolean qwacbade() {
        return Util.ConvertFlag(this.data, this.qwacflgs(), 1024);
    }

    public int qwacpkgn() {
        return Util.ConvertUnsignedBinary2(this.data, 226);
    }

    public Duration qwacawtg() {
        return Util.Binary8StckInterval(this.data, 228);
    }

    public double qwacawtgSeconds() {
        return Util.ToSeconds(this.qwacawtg());
    }

    public long qwacawtgRawValue() {
        return Util.ConvertSignedBinary8(this.data, 228);
    }

    public Duration qwacawtj() {
        return Util.Binary8StckInterval(this.data, 236);
    }

    public double qwacawtjSeconds() {
        return Util.ToSeconds(this.qwacawtj());
    }

    public long qwacawtjRawValue() {
        return Util.ConvertSignedBinary8(this.data, 236);
    }

    public long qwacarng() {
        return Util.ConvertUnsignedBinary4(this.data, 244);
    }

    public long qwacarnj() {
        return Util.ConvertUnsignedBinary4(this.data, 248);
    }

    public Duration qwacspcp() {
        return Util.Binary8StckInterval(this.data, 252);
    }

    public double qwacspcpSeconds() {
        return Util.ToSeconds(this.qwacspcp());
    }

    public long qwacspcpRawValue() {
        return Util.ConvertSignedBinary8(this.data, 252);
    }

    public Duration qwacsptt() {
        return Util.Binary8StckInterval(this.data, 260);
    }

    public double qwacspttSeconds() {
        return Util.ToSeconds(this.qwacsptt());
    }

    public long qwacspttRawValue() {
        return Util.ConvertSignedBinary8(this.data, 260);
    }

    public long qwacspne() {
        return Util.ConvertUnsignedBinary4(this.data, 268);
    }

    public Duration qwaccast() {
        return Util.Binary8StckInterval(this.data, 272);
    }

    public double qwaccastSeconds() {
        return Util.ToSeconds(this.qwaccast());
    }

    public long qwaccastRawValue() {
        return Util.ConvertSignedBinary8(this.data, 272);
    }

    public long qwaccanm() {
        return Util.ConvertUnsignedBinary4(this.data, 280);
    }

    public long qwacpcnt() {
        return Util.ConvertUnsignedBinary4(this.data, 284);
    }

    public long qwacpace() {
        return Util.ConvertUnsignedBinary4(this.data, 288);
    }

    public long qwacsucv() {
        return Util.ConvertUnsignedBinary4(this.data, 292);
    }

    public String qwacwlme() {
        return Util.ConvertEbcdic(this.data, 296, 8);
    }

    public long qwaclrn() {
        return Util.ConvertUnsignedBinary4(this.data, 304);
    }

    public long qwaclrab() {
        return Util.ConvertUnsignedBinary8(this.data, 308);
    }

    public BigInteger qwaclrabAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 308);
    }

    public Duration qwacudcp() {
        return Util.Binary8StckInterval(this.data, 316);
    }

    public double qwacudcpSeconds() {
        return Util.ToSeconds(this.qwacudcp());
    }

    public long qwacudcpRawValue() {
        return Util.ConvertSignedBinary8(this.data, 316);
    }

    public Duration qwacudtt() {
        return Util.Binary8StckInterval(this.data, 324);
    }

    public double qwacudttSeconds() {
        return Util.ToSeconds(this.qwacudtt());
    }

    public long qwacudttRawValue() {
        return Util.ConvertSignedBinary8(this.data, 324);
    }

    public long qwacudne() {
        return Util.ConvertUnsignedBinary4(this.data, 332);
    }

    public Duration qwacudst() {
        return Util.Binary8StckInterval(this.data, 336);
    }

    public double qwacudstSeconds() {
        return Util.ToSeconds(this.qwacudst());
    }

    public long qwacudstRawValue() {
        return Util.ConvertSignedBinary8(this.data, 336);
    }

    public Duration qwacudea() {
        return Util.Binary8StckInterval(this.data, 344);
    }

    public double qwacudeaSeconds() {
        return Util.ToSeconds(this.qwacudea());
    }

    public long qwacudeaRawValue() {
        return Util.ConvertSignedBinary8(this.data, 344);
    }

    public Duration qwacudeb() {
        return Util.Binary8StckInterval(this.data, 352);
    }

    public double qwacudebSeconds() {
        return Util.ToSeconds(this.qwacudeb());
    }

    public long qwacudebRawValue() {
        return Util.ConvertSignedBinary8(this.data, 352);
    }

    public Duration qwactrtt() {
        return Util.Binary8StckInterval(this.data, 360);
    }

    public double qwactrttSeconds() {
        return Util.ToSeconds(this.qwactrtt());
    }

    public long qwactrttRawValue() {
        return Util.ConvertSignedBinary8(this.data, 360);
    }

    public Duration qwactret() {
        return Util.Binary8StckInterval(this.data, 368);
    }

    public double qwactretSeconds() {
        return Util.ToSeconds(this.qwactret());
    }

    public long qwactretRawValue() {
        return Util.ConvertSignedBinary8(this.data, 368);
    }

    public Duration qwacawtd() {
        return Util.Binary8StckInterval(this.data, 376);
    }

    public double qwacawtdSeconds() {
        return Util.ToSeconds(this.qwacawtd());
    }

    public long qwacawtdRawValue() {
        return Util.ConvertSignedBinary8(this.data, 376);
    }

    public long qwacawcd() {
        return Util.ConvertUnsignedBinary8(this.data, 384);
    }

    public BigInteger qwacawcdAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 384);
    }

    public Duration qwacspea() {
        return Util.Binary8StckInterval(this.data, 392);
    }

    public double qwacspeaSeconds() {
        return Util.ToSeconds(this.qwacspea());
    }

    public long qwacspeaRawValue() {
        return Util.ConvertSignedBinary8(this.data, 392);
    }

    public Duration qwacspeb() {
        return Util.Binary8StckInterval(this.data, 400);
    }

    public double qwacspebSeconds() {
        return Util.ToSeconds(this.qwacspeb());
    }

    public long qwacspebRawValue() {
        return Util.ConvertSignedBinary8(this.data, 400);
    }

    public Duration qwactrte() {
        return Util.Binary8StckInterval(this.data, 408);
    }

    public double qwactrteSeconds() {
        return Util.ToSeconds(this.qwactrte());
    }

    public long qwactrteRawValue() {
        return Util.ConvertSignedBinary8(this.data, 408);
    }

    public Duration qwactree() {
        return Util.Binary8StckInterval(this.data, 416);
    }

    public double qwactreeSeconds() {
        return Util.ToSeconds(this.qwactree());
    }

    public long qwactreeRawValue() {
        return Util.ConvertSignedBinary8(this.data, 416);
    }

    public long qwacsvpt() {
        return Util.ConvertUnsignedBinary4(this.data, 424);
    }

    public long qwacrlsv() {
        return Util.ConvertUnsignedBinary4(this.data, 428);
    }

    public long qwacrbsv() {
        return Util.ConvertUnsignedBinary4(this.data, 432);
    }

    public Duration qwacawtk() {
        return Util.Binary8StckInterval(this.data, 436);
    }

    public double qwacawtkSeconds() {
        return Util.ToSeconds(this.qwacawtk());
    }

    public long qwacawtkRawValue() {
        return Util.ConvertSignedBinary8(this.data, 436);
    }

    public Duration qwacawtm() {
        return Util.Binary8StckInterval(this.data, 444);
    }

    public double qwacawtmSeconds() {
        return Util.ToSeconds(this.qwacawtm());
    }

    public long qwacawtmRawValue() {
        return Util.ConvertSignedBinary8(this.data, 444);
    }

    public Duration qwacawtn() {
        return Util.Binary8StckInterval(this.data, 452);
    }

    public double qwacawtnSeconds() {
        return Util.ToSeconds(this.qwacawtn());
    }

    public long qwacawtnRawValue() {
        return Util.ConvertSignedBinary8(this.data, 452);
    }

    public Duration qwacawto() {
        return Util.Binary8StckInterval(this.data, 460);
    }

    public double qwacawtoSeconds() {
        return Util.ToSeconds(this.qwacawto());
    }

    public long qwacawtoRawValue() {
        return Util.ConvertSignedBinary8(this.data, 460);
    }

    public Duration qwacawtq() {
        return Util.Binary8StckInterval(this.data, 468);
    }

    public double qwacawtqSeconds() {
        return Util.ToSeconds(this.qwacawtq());
    }

    public long qwacawtqRawValue() {
        return Util.ConvertSignedBinary8(this.data, 468);
    }

    public long qwacarnk() {
        return Util.ConvertUnsignedBinary4(this.data, 476);
    }

    public long qwacarnm() {
        return Util.ConvertUnsignedBinary4(this.data, 480);
    }

    public long qwacarnn() {
        return Util.ConvertUnsignedBinary4(this.data, 484);
    }

    public long qwacarno() {
        return Util.ConvertUnsignedBinary4(this.data, 488);
    }

    public long qwacarnq() {
        return Util.ConvertUnsignedBinary4(this.data, 492);
    }

    public Duration qwaccls1Ziip() {
        return Util.Binary8StckInterval(this.data, 496);
    }

    public double qwaccls1ZiipSeconds() {
        return Util.ToSeconds(this.qwaccls1Ziip());
    }

    public long qwaccls1ZiipRawValue() {
        return Util.ConvertSignedBinary8(this.data, 496);
    }

    public Duration qwaccls2Ziip() {
        return Util.Binary8StckInterval(this.data, 504);
    }

    public double qwaccls2ZiipSeconds() {
        return Util.ToSeconds(this.qwaccls2Ziip());
    }

    public long qwaccls2ZiipRawValue() {
        return Util.ConvertSignedBinary8(this.data, 504);
    }

    public Duration qwactrttZiip() {
        return Util.Binary8StckInterval(this.data, 512);
    }

    public double qwactrttZiipSeconds() {
        return Util.ToSeconds(this.qwactrttZiip());
    }

    public long qwactrttZiipRawValue() {
        return Util.ConvertSignedBinary8(this.data, 512);
    }

    public Duration qwacziipEligible() {
        return Util.Binary8StckInterval(this.data, 520);
    }

    public double qwacziipEligibleSeconds() {
        return Util.ToSeconds(this.qwacziipEligible());
    }

    public long qwacziipEligibleRawValue() {
        return Util.ConvertSignedBinary8(this.data, 520);
    }

    public Duration qwacspnfZiip() {
        return Util.Binary8StckInterval(this.data, 528);
    }

    public double qwacspnfZiipSeconds() {
        return Util.ToSeconds(this.qwacspnfZiip());
    }

    public long qwacspnfZiipRawValue() {
        return Util.ConvertSignedBinary8(this.data, 528);
    }

    public Duration qwacudfnfZiip() {
        return Util.Binary8StckInterval(this.data, 536);
    }

    public double qwacudfnfZiipSeconds() {
        return Util.ToSeconds(this.qwacudfnfZiip());
    }

    public long qwacudfnfZiipRawValue() {
        return Util.ConvertSignedBinary8(this.data, 536);
    }

    public Duration qwacspnfElap() {
        return Util.Binary8StckInterval(this.data, 544);
    }

    public double qwacspnfElapSeconds() {
        return Util.ToSeconds(this.qwacspnfElap());
    }

    public long qwacspnfElapRawValue() {
        return Util.ConvertSignedBinary8(this.data, 544);
    }

    public Duration qwacspnfCp() {
        return Util.Binary8StckInterval(this.data, 552);
    }

    public double qwacspnfCpSeconds() {
        return Util.ToSeconds(this.qwacspnfCp());
    }

    public long qwacspnfCpRawValue() {
        return Util.ConvertSignedBinary8(this.data, 552);
    }

    public Duration qwacudfnfElap() {
        return Util.Binary8StckInterval(this.data, 560);
    }

    public double qwacudfnfElapSeconds() {
        return Util.ToSeconds(this.qwacudfnfElap());
    }

    public long qwacudfnfElapRawValue() {
        return Util.ConvertSignedBinary8(this.data, 560);
    }

    public Duration qwacudfnfCp() {
        return Util.Binary8StckInterval(this.data, 568);
    }

    public double qwacudfnfCpSeconds() {
        return Util.ToSeconds(this.qwacudfnfCp());
    }

    public long qwacudfnfCpRawValue() {
        return Util.ConvertSignedBinary8(this.data, 568);
    }

    public Duration qwacspCls1se() {
        return Util.Binary8StckInterval(this.data, 576);
    }

    public double qwacspCls1seSeconds() {
        return Util.ToSeconds(this.qwacspCls1se());
    }

    public long qwacspCls1seRawValue() {
        return Util.ConvertSignedBinary8(this.data, 576);
    }

    public Duration qwacspCls2se() {
        return Util.Binary8StckInterval(this.data, 584);
    }

    public double qwacspCls2seSeconds() {
        return Util.ToSeconds(this.qwacspCls2se());
    }

    public long qwacspCls2seRawValue() {
        return Util.ConvertSignedBinary8(this.data, 584);
    }

    public Duration qwacudfCls1se() {
        return Util.Binary8StckInterval(this.data, 592);
    }

    public double qwacudfCls1seSeconds() {
        return Util.ToSeconds(this.qwacudfCls1se());
    }

    public long qwacudfCls1seRawValue() {
        return Util.ConvertSignedBinary8(this.data, 592);
    }

    public Duration qwacudfCls2se() {
        return Util.Binary8StckInterval(this.data, 600);
    }

    public double qwacudfCls2seSeconds() {
        return Util.ToSeconds(this.qwacudfCls2se());
    }

    public long qwacudfCls2seRawValue() {
        return Util.ConvertSignedBinary8(this.data, 600);
    }

    public Duration qwactrteSe() {
        return Util.Binary8StckInterval(this.data, 608);
    }

    public double qwactrteSeSeconds() {
        return Util.ToSeconds(this.qwactrteSe());
    }

    public long qwactrteSeRawValue() {
        return Util.ConvertSignedBinary8(this.data, 608);
    }

    public Duration qwacAtWait() {
        return Util.Binary8StckInterval(this.data, 616);
    }

    public double qwacAtWaitSeconds() {
        return Util.ToSeconds(this.qwacAtWait());
    }

    public long qwacAtWaitRawValue() {
        return Util.ConvertSignedBinary8(this.data, 616);
    }

    public long qwacAtCount() {
        return Util.ConvertUnsignedBinary4(this.data, 624);
    }

    public long qwacPtCount() {
        return Util.ConvertUnsignedBinary4(this.data, 628);
    }

    public int qwacflgs2() {
        return Util.ConvertUnsignedBinary2(this.data, 632);
    }

    public boolean qwacRuParqry() {
        return Util.ConvertFlag(this.data, this.qwacflgs2(), 32768);
    }

    public boolean qwacRuAt() {
        return Util.ConvertFlag(this.data, this.qwacflgs2(), 16384);
    }

    public String qwacProfmonType() {
        return Util.ConvertEbcdic(this.data, 634, 1);
    }

    public long qwacProfmonPid() {
        return Util.ConvertUnsignedBinary4(this.data, 636);
    }

    public Duration qwacPqsWait() {
        return Util.Binary8StckInterval(this.data, 640);
    }

    public double qwacPqsWaitSeconds() {
        return Util.ToSeconds(this.qwacPqsWait());
    }

    public long qwacPqsWaitRawValue() {
        return Util.ConvertSignedBinary8(this.data, 640);
    }

    public long qwacPqsCount() {
        return Util.ConvertUnsignedBinary4(this.data, 648);
    }

    public Duration qwacAccelEligEla() {
        return Util.Binary8StckInterval(this.data, 652);
    }

    public double qwacAccelEligElaSeconds() {
        return Util.ToSeconds(this.qwacAccelEligEla());
    }

    public long qwacAccelEligElaRawValue() {
        return Util.ConvertSignedBinary8(this.data, 652);
    }

    public Duration qwacAccelEligCp() {
        return Util.Binary8StckInterval(this.data, 660);
    }

    public double qwacAccelEligCpSeconds() {
        return Util.ToSeconds(this.qwacAccelEligCp());
    }

    public long qwacAccelEligCpRawValue() {
        return Util.ConvertSignedBinary8(this.data, 660);
    }

    public Duration qwacAccelEligSe() {
        return Util.Binary8StckInterval(this.data, 668);
    }

    public double qwacAccelEligSeSeconds() {
        return Util.ToSeconds(this.qwacAccelEligSe());
    }

    public long qwacAccelEligSeRawValue() {
        return Util.ConvertSignedBinary8(this.data, 668);
    }

    public long qwacWorkfileMax() {
        return Util.ConvertUnsignedBinary8(this.data, 680);
    }

    public BigInteger qwacWorkfileMaxAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 680);
    }

    public long qwacWorkfileCurr() {
        return Util.ConvertUnsignedBinary8(this.data, 688);
    }

    public BigInteger qwacWorkfileCurrAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 688);
    }

    public Duration qwacAidbFnsElap() {
        return Util.Binary8StckInterval(this.data, 696);
    }

    public double qwacAidbFnsElapSeconds() {
        return Util.ToSeconds(this.qwacAidbFnsElap());
    }

    public long qwacAidbFnsElapRawValue() {
        return Util.ConvertSignedBinary8(this.data, 696);
    }

    public Duration qwacAidbFnsCp() {
        return Util.Binary8StckInterval(this.data, 704);
    }

    public double qwacAidbFnsCpSeconds() {
        return Util.ToSeconds(this.qwacAidbFnsCp());
    }

    public long qwacAidbFnsCpRawValue() {
        return Util.ConvertSignedBinary8(this.data, 704);
    }

    public Duration qwacAidbFnsZiip() {
        return Util.Binary8StckInterval(this.data, 712);
    }

    public double qwacAidbFnsZiipSeconds() {
        return Util.ToSeconds(this.qwacAidbFnsZiip());
    }

    public long qwacAidbFnsZiipRawValue() {
        return Util.ConvertSignedBinary8(this.data, 712);
    }

    public long qwacAidbCount() {
        return Util.ConvertUnsignedBinary8(this.data, 720);
    }

    public BigInteger qwacAidbCountAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 720);
    }

    public static Qwac create(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        return new Qwac(Data2, offset, length, parent);
    }

    static enum Field {
        qwacbsc(0, 8),
        qwacesc(8, 8),
        qwacbjst(16, 8),
        qwacejst(24, 8),
        qwacbsrb(32, 8),
        qwacesrb(40, 8),
        qwacrinv(48, 4),
        qwacnid(52, 16),
        qwaccomm(68, 4),
        qwacabrt(72, 4),
        qwacasc(76, 8),
        qwacajst(84, 8),
        qwacasrb(92, 8),
        qwacawti(100, 8),
        qwacawtl(108, 8),
        qwacarna(116, 4),
        qwacarne(120, 4),
        qwacawtr(124, 8),
        qwacawtw(132, 8),
        qwacawte(140, 8),
        qwacawlh(148, 8),
        qwacarnl(156, 4),
        qwacarnr(160, 4),
        qwacarnw(164, 4),
        qwacarns(168, 4),
        qwacarlh(172, 4),
        qwacarlg(176, 4),
        qwacawlg(180, 8),
        qwacalbc(188, 4),
        qwacalbw(192, 8),
        qwacaacc(200, 4),
        qwacaacw(204, 8),
        qwacawtp(212, 8),
        qwacarnh(220, 4),
        qwacflgs(224, 2),
        qwacpkgn(226, 2),
        qwacawtg(228, 8),
        qwacawtj(236, 8),
        qwacarng(244, 4),
        qwacarnj(248, 4),
        qwacspcp(252, 8),
        qwacsptt(260, 8),
        qwacspne(268, 4),
        qwaccast(272, 8),
        qwaccanm(280, 4),
        qwacpcnt(284, 4),
        qwacpace(288, 4),
        qwacsucv(292, 4),
        qwacwlme(296, 8),
        qwaclrn(304, 4),
        qwaclrab(308, 8),
        qwacudcp(316, 8),
        qwacudtt(324, 8),
        qwacudne(332, 4),
        qwacudst(336, 8),
        qwacudea(344, 8),
        qwacudeb(352, 8),
        qwactrtt(360, 8),
        qwactret(368, 8),
        qwacawtd(376, 8),
        qwacawcd(384, 8),
        qwacspea(392, 8),
        qwacspeb(400, 8),
        qwactrte(408, 8),
        qwactree(416, 8),
        qwacsvpt(424, 4),
        qwacrlsv(428, 4),
        qwacrbsv(432, 4),
        qwacawtk(436, 8),
        qwacawtm(444, 8),
        qwacawtn(452, 8),
        qwacawto(460, 8),
        qwacawtq(468, 8),
        qwacarnk(476, 4),
        qwacarnm(480, 4),
        qwacarnn(484, 4),
        qwacarno(488, 4),
        qwacarnq(492, 4),
        qwaccls1Ziip(496, 8),
        qwaccls2Ziip(504, 8),
        qwactrttZiip(512, 8),
        qwacziipEligible(520, 8),
        qwacspnfZiip(528, 8),
        qwacudfnfZiip(536, 8),
        qwacspnfElap(544, 8),
        qwacspnfCp(552, 8),
        qwacudfnfElap(560, 8),
        qwacudfnfCp(568, 8),
        qwacspCLS1se(576, 8),
        qwacspCLS2se(584, 8),
        qwacudfCLS1se(592, 8),
        qwacudfCLS2se(600, 8),
        qwactrteSe(608, 8),
        qwacAtWait(616, 8),
        qwacAtCount(624, 4),
        qwacPtCount(628, 4),
        qwacflgs2(632, 2),
        qwacProfmonType(634, 1),
        qwacProfmonPid(636, 4),
        qwacPqsWait(640, 8),
        qwacPqsCount(648, 4),
        qwacAccelEligEla(652, 8),
        qwacAccelEligCp(660, 8),
        qwacAccelEligSe(668, 8),
        qwacWorkfileMax(680, 8),
        qwacWorkfileCurr(688, 8),
        qwacAidbFnsElap(696, 8),
        qwacAidbFnsCp(704, 8),
        qwacAidbFnsZiip(712, 8),
        qwacAidbCount(720, 8);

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

