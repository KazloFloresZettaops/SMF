/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.db2.section;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.db2.SmfDb2Record;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;

public final class Qxst
extends SmfData {
    private Qxst(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        super(Data2, offset, length);
    }

    public int qxid() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public int qxlen() {
        return Util.ConvertUnsignedBinary2(this.data, 2);
    }

    public String qxeye() {
        return Util.ConvertEbcdic(this.data, 4, 4);
    }

    public long qxselect() {
        return Util.ConvertUnsignedBinary8(this.data, 8);
    }

    public BigInteger qxselectAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 8);
    }

    public long qxinsrt() {
        return Util.ConvertUnsignedBinary8(this.data, 16);
    }

    public BigInteger qxinsrtAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 16);
    }

    public long qxupdte() {
        return Util.ConvertUnsignedBinary8(this.data, 24);
    }

    public BigInteger qxupdteAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 24);
    }

    public long qxdelet() {
        return Util.ConvertUnsignedBinary8(this.data, 32);
    }

    public BigInteger qxdeletAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 32);
    }

    public long qxdesc() {
        return Util.ConvertUnsignedBinary8(this.data, 40);
    }

    public BigInteger qxdescAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 40);
    }

    public long qxprep() {
        return Util.ConvertUnsignedBinary8(this.data, 48);
    }

    public BigInteger qxprepAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 48);
    }

    public long qxopen() {
        return Util.ConvertUnsignedBinary8(this.data, 56);
    }

    public BigInteger qxopenAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 56);
    }

    public long qxclose() {
        return Util.ConvertUnsignedBinary8(this.data, 64);
    }

    public BigInteger qxcloseAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 64);
    }

    public long qxcrtab() {
        return Util.ConvertUnsignedBinary8(this.data, 72);
    }

    public BigInteger qxcrtabAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 72);
    }

    public long qxcrinx() {
        return Util.ConvertUnsignedBinary8(this.data, 80);
    }

    public BigInteger qxcrinxAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 80);
    }

    public long qxctabs() {
        return Util.ConvertUnsignedBinary8(this.data, 88);
    }

    public BigInteger qxctabsAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 88);
    }

    public long qxcrsyn() {
        return Util.ConvertUnsignedBinary8(this.data, 96);
    }

    public BigInteger qxcrsynAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 96);
    }

    public long qxcrdab() {
        return Util.ConvertUnsignedBinary8(this.data, 104);
    }

    public BigInteger qxcrdabAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 104);
    }

    public long qxcrstg() {
        return Util.ConvertUnsignedBinary8(this.data, 112);
    }

    public BigInteger qxcrstgAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 112);
    }

    public long qxdefvu() {
        return Util.ConvertUnsignedBinary8(this.data, 120);
    }

    public BigInteger qxdefvuAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 120);
    }

    public long qxdrpix() {
        return Util.ConvertUnsignedBinary8(this.data, 128);
    }

    public BigInteger qxdrpixAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 128);
    }

    public long qxdrpta() {
        return Util.ConvertUnsignedBinary8(this.data, 136);
    }

    public BigInteger qxdrptaAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 136);
    }

    public long qxdrpts() {
        return Util.ConvertUnsignedBinary8(this.data, 144);
    }

    public BigInteger qxdrptsAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 144);
    }

    public long qxdrpdb() {
        return Util.ConvertUnsignedBinary8(this.data, 152);
    }

    public BigInteger qxdrpdbAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 152);
    }

    public long qxdrpsy() {
        return Util.ConvertUnsignedBinary8(this.data, 160);
    }

    public BigInteger qxdrpsyAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 160);
    }

    public long qxdrpst() {
        return Util.ConvertUnsignedBinary8(this.data, 168);
    }

    public BigInteger qxdrpstAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 168);
    }

    public long qxdrpvu() {
        return Util.ConvertUnsignedBinary8(this.data, 176);
    }

    public BigInteger qxdrpvuAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 176);
    }

    public long qxaltst() {
        return Util.ConvertUnsignedBinary8(this.data, 184);
    }

    public BigInteger qxaltstAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 184);
    }

    public long qxfetch() {
        return Util.ConvertUnsignedBinary8(this.data, 192);
    }

    public BigInteger qxfetchAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 192);
    }

    public long qxaltts() {
        return Util.ConvertUnsignedBinary8(this.data, 200);
    }

    public BigInteger qxalttsAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 200);
    }

    public long qxaltta() {
        return Util.ConvertUnsignedBinary8(this.data, 208);
    }

    public BigInteger qxalttaAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 208);
    }

    public long qxaltix() {
        return Util.ConvertUnsignedBinary8(this.data, 216);
    }

    public BigInteger qxaltixAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 216);
    }

    public long qxcmton() {
        return Util.ConvertUnsignedBinary8(this.data, 224);
    }

    public BigInteger qxcmtonAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 224);
    }

    public long qxlock() {
        return Util.ConvertUnsignedBinary8(this.data, 232);
    }

    public BigInteger qxlockAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 232);
    }

    public long qxgrant() {
        return Util.ConvertUnsignedBinary8(this.data, 240);
    }

    public BigInteger qxgrantAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 240);
    }

    public long qxrevok() {
        return Util.ConvertUnsignedBinary8(this.data, 248);
    }

    public BigInteger qxrevokAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 248);
    }

    public long qxincrb() {
        return Util.ConvertUnsignedBinary8(this.data, 256);
    }

    public BigInteger qxincrbAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 256);
    }

    public long qxlabon() {
        return Util.ConvertUnsignedBinary8(this.data, 264);
    }

    public BigInteger qxlabonAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 264);
    }

    public long qxsetsql() {
        return Util.ConvertUnsignedBinary8(this.data, 272);
    }

    public BigInteger qxsetsqlAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 272);
    }

    public long qxcrals() {
        return Util.ConvertUnsignedBinary8(this.data, 280);
    }

    public BigInteger qxcralsAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 280);
    }

    public long qxdrpal() {
        return Util.ConvertUnsignedBinary8(this.data, 288);
    }

    public BigInteger qxdrpalAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 288);
    }

    public long qxmiap() {
        return Util.ConvertUnsignedBinary8(this.data, 296);
    }

    public BigInteger qxmiapAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 296);
    }

    public long qxnsmiap() {
        return Util.ConvertUnsignedBinary8(this.data, 304);
    }

    public BigInteger qxnsmiapAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 304);
    }

    public long qxmrmiap() {
        return Util.ConvertUnsignedBinary8(this.data, 312);
    }

    public BigInteger qxmrmiapAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 312);
    }

    public long qxsethv() {
        return Util.ConvertUnsignedBinary8(this.data, 320);
    }

    public BigInteger qxsethvAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 320);
    }

    public long qxaldab() {
        return Util.ConvertUnsignedBinary8(this.data, 328);
    }

    public BigInteger qxaldabAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 328);
    }

    public long qxdrppkg() {
        return Util.ConvertUnsignedBinary8(this.data, 336);
    }

    public BigInteger qxdrppkgAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 336);
    }

    public long qxdscrtb() {
        return Util.ConvertUnsignedBinary8(this.data, 344);
    }

    public BigInteger qxdscrtbAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 344);
    }

    public long qxmaxdeg() {
        return Util.ConvertUnsignedBinary8(this.data, 352);
    }

    public BigInteger qxmaxdegAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 352);
    }

    public long qxtotgrp() {
        return Util.ConvertUnsignedBinary8(this.data, 360);
    }

    public BigInteger qxtotgrpAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 360);
    }

    public long qxdegcur() {
        return Util.ConvertUnsignedBinary8(this.data, 368);
    }

    public BigInteger qxdegcurAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 368);
    }

    public long qxdegesa() {
        return Util.ConvertUnsignedBinary8(this.data, 376);
    }

    public BigInteger qxdegesaAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 376);
    }

    public long qxdegbuf() {
        return Util.ConvertUnsignedBinary8(this.data, 384);
    }

    public BigInteger qxdegbufAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 384);
    }

    public long qxredgrp() {
        return Util.ConvertUnsignedBinary8(this.data, 392);
    }

    public BigInteger qxredgrpAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 392);
    }

    public long qxnorgrp() {
        return Util.ConvertUnsignedBinary8(this.data, 400);
    }

    public BigInteger qxnorgrpAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 400);
    }

    public long qxcon1() {
        return Util.ConvertUnsignedBinary8(this.data, 408);
    }

    public BigInteger qxcon1AsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 408);
    }

    public long qxcon2() {
        return Util.ConvertUnsignedBinary8(this.data, 416);
    }

    public BigInteger qxcon2AsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 416);
    }

    public long qxrel() {
        return Util.ConvertUnsignedBinary8(this.data, 424);
    }

    public BigInteger qxrelAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 424);
    }

    public long qxsetcon() {
        return Util.ConvertUnsignedBinary8(this.data, 432);
    }

    public BigInteger qxsetconAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 432);
    }

    public long qxsetcdg() {
        return Util.ConvertUnsignedBinary8(this.data, 440);
    }

    public BigInteger qxsetcdgAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 440);
    }

    public long qxsetcrl() {
        return Util.ConvertUnsignedBinary8(this.data, 448);
    }

    public BigInteger qxsetcrlAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 448);
    }

    public long qxcall() {
        return Util.ConvertUnsignedBinary8(this.data, 456);
    }

    public BigInteger qxcallAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 456);
    }

    public long qxcallab() {
        return Util.ConvertUnsignedBinary8(this.data, 464);
    }

    public BigInteger qxcallabAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 464);
    }

    public long qxcallto() {
        return Util.ConvertUnsignedBinary8(this.data, 472);
    }

    public BigInteger qxcalltoAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 472);
    }

    public long qxcallrj() {
        return Util.ConvertUnsignedBinary8(this.data, 480);
    }

    public BigInteger qxcallrjAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 480);
    }

    public int qxrlfdpa() {
        return Util.ConvertUnsignedBinary1(this.data, 488);
    }

    public long qxcoorno() {
        return Util.ConvertUnsignedBinary8(this.data, 496);
    }

    public BigInteger qxcoornoAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 496);
    }

    public long qxisorr() {
        return Util.ConvertUnsignedBinary8(this.data, 504);
    }

    public BigInteger qxisorrAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 504);
    }

    public long qxcrgtt() {
        return Util.ConvertUnsignedBinary8(this.data, 512);
    }

    public BigInteger qxcrgttAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 512);
    }

    public long qxstreop() {
        return Util.ConvertUnsignedBinary8(this.data, 520);
    }

    public BigInteger qxstreopAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 520);
    }

    public long qxxcbpnx() {
        return Util.ConvertUnsignedBinary8(this.data, 528);
    }

    public BigInteger qxxcbpnxAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 528);
    }

    public long qxxcskip() {
        return Util.ConvertUnsignedBinary8(this.data, 536);
    }

    public BigInteger qxxcskipAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 536);
    }

    public long qxalocl() {
        return Util.ConvertUnsignedBinary8(this.data, 544);
    }

    public BigInteger qxaloclAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 544);
    }

    public long qxalocc() {
        return Util.ConvertUnsignedBinary8(this.data, 552);
    }

    public BigInteger qxaloccAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 552);
    }

    public long qxstfnd() {
        return Util.ConvertUnsignedBinary8(this.data, 560);
    }

    public BigInteger qxstfndAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 560);
    }

    public long qxstnfnd() {
        return Util.ConvertUnsignedBinary8(this.data, 568);
    }

    public BigInteger qxstnfndAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 568);
    }

    public long qxstiprp() {
        return Util.ConvertUnsignedBinary8(this.data, 576);
    }

    public BigInteger qxstiprpAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 576);
    }

    public long qxstnprp() {
        return Util.ConvertUnsignedBinary8(this.data, 584);
    }

    public BigInteger qxstnprpAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 584);
    }

    public long qxstdexp() {
        return Util.ConvertUnsignedBinary8(this.data, 592);
    }

    public BigInteger qxstdexpAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 592);
    }

    public long qxstdinv() {
        return Util.ConvertUnsignedBinary8(this.data, 600);
    }

    public BigInteger qxstdinvAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 600);
    }

    public long qxrntab() {
        return Util.ConvertUnsignedBinary8(this.data, 608);
    }

    public BigInteger qxrntabAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 608);
    }

    public long qxctrig() {
        return Util.ConvertUnsignedBinary8(this.data, 616);
    }

    public BigInteger qxctrigAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 616);
    }

    public long qxdrptr() {
        return Util.ConvertUnsignedBinary8(this.data, 624);
    }

    public BigInteger qxdrptrAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 624);
    }

    public long qxsetpth() {
        return Util.ConvertUnsignedBinary8(this.data, 632);
    }

    public BigInteger qxsetpthAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 632);
    }

    public long qxdrpfn() {
        return Util.ConvertUnsignedBinary8(this.data, 640);
    }

    public BigInteger qxdrpfnAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 640);
    }

    public long qxdrppr() {
        return Util.ConvertUnsignedBinary8(this.data, 648);
    }

    public BigInteger qxdrpprAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 648);
    }

    public long qxcdist() {
        return Util.ConvertUnsignedBinary8(this.data, 656);
    }

    public BigInteger qxcdistAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 656);
    }

    public long qxddist() {
        return Util.ConvertUnsignedBinary8(this.data, 664);
    }

    public BigInteger qxddistAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 664);
    }

    public long qxcrudf() {
        return Util.ConvertUnsignedBinary8(this.data, 672);
    }

    public BigInteger qxcrudfAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 672);
    }

    public long qxcrpro() {
        return Util.ConvertUnsignedBinary8(this.data, 680);
    }

    public BigInteger qxcrproAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 680);
    }

    public long qxholdl() {
        return Util.ConvertUnsignedBinary8(this.data, 688);
    }

    public BigInteger qxholdlAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 688);
    }

    public long qxfreel() {
        return Util.ConvertUnsignedBinary8(this.data, 696);
    }

    public BigInteger qxfreelAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 696);
    }

    public long qxrepop1() {
        return Util.ConvertUnsignedBinary8(this.data, 704);
    }

    public BigInteger qxrepop1AsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 704);
    }

    public long qxrepop2() {
        return Util.ConvertUnsignedBinary8(this.data, 712);
    }

    public BigInteger qxrepop2AsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 712);
    }

    public long qxcratb() {
        return Util.ConvertUnsignedBinary8(this.data, 720);
    }

    public BigInteger qxcratbAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 720);
    }

    public long qxstlobv() {
        return Util.ConvertUnsignedBinary8(this.data, 728);
    }

    public BigInteger qxstlobvAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 728);
    }

    public long qxaludf() {
        return Util.ConvertUnsignedBinary8(this.data, 736);
    }

    public BigInteger qxaludfAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 736);
    }

    public long qxalpro() {
        return Util.ConvertUnsignedBinary8(this.data, 744);
    }

    public BigInteger qxalproAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 744);
    }

    public long qxroimat() {
        return Util.ConvertUnsignedBinary8(this.data, 752);
    }

    public BigInteger qxroimatAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 752);
    }

    public long qxroiidx() {
        return Util.ConvertUnsignedBinary8(this.data, 760);
    }

    public BigInteger qxroiidxAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 760);
    }

    public long qxroits() {
        return Util.ConvertUnsignedBinary8(this.data, 768);
    }

    public BigInteger qxroitsAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 768);
    }

    public long qxsttrg() {
        return Util.ConvertUnsignedBinary8(this.data, 776);
    }

    public BigInteger qxsttrgAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 776);
    }

    public long qxrowtrg() {
        return Util.ConvertUnsignedBinary8(this.data, 784);
    }

    public BigInteger qxrowtrgAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 784);
    }

    public long qxtrgerr() {
        return Util.ConvertUnsignedBinary8(this.data, 792);
    }

    public BigInteger qxtrgerrAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 792);
    }

    public long qxcascdp() {
        return Util.ConvertUnsignedBinary8(this.data, 800);
    }

    public BigInteger qxcascdpAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 800);
    }

    public long qxcaud() {
        return Util.ConvertUnsignedBinary8(this.data, 808);
    }

    public BigInteger qxcaudAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 808);
    }

    public long qxcaudab() {
        return Util.ConvertUnsignedBinary8(this.data, 816);
    }

    public BigInteger qxcaudabAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 816);
    }

    public long qxcaudto() {
        return Util.ConvertUnsignedBinary8(this.data, 824);
    }

    public BigInteger qxcaudtoAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 824);
    }

    public long qxcaudrj() {
        return Util.ConvertUnsignedBinary8(this.data, 832);
    }

    public BigInteger qxcaudrjAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 832);
    }

    public long qxsetcpr() {
        return Util.ConvertUnsignedBinary8(this.data, 840);
    }

    public BigInteger qxsetcprAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 840);
    }

    public long qxdclgtt() {
        return Util.ConvertUnsignedBinary8(this.data, 848);
    }

    public BigInteger qxdclgttAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 848);
    }

    public long qxdegdtt() {
        return Util.ConvertUnsignedBinary8(this.data, 856);
    }

    public BigInteger qxdegdttAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 856);
    }

    public long qxcreseq() {
        return Util.ConvertUnsignedBinary8(this.data, 864);
    }

    public BigInteger qxcreseqAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 864);
    }

    public long qxaltseq() {
        return Util.ConvertUnsignedBinary8(this.data, 872);
    }

    public BigInteger qxaltseqAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 872);
    }

    public long qxdroseq() {
        return Util.ConvertUnsignedBinary8(this.data, 880);
    }

    public BigInteger qxdroseqAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 880);
    }

    public long qxprresi() {
        return Util.ConvertUnsignedBinary8(this.data, 888);
    }

    public BigInteger qxprresiAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 888);
    }

    public long qxaltvw() {
        return Util.ConvertUnsignedBinary8(this.data, 896);
    }

    public BigInteger qxaltvwAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 896);
    }

    public long qxaltjr() {
        return Util.ConvertUnsignedBinary8(this.data, 904);
    }

    public BigInteger qxaltjrAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 904);
    }

    public long qxmerge() {
        return Util.ConvertUnsignedBinary8(this.data, 912);
    }

    public BigInteger qxmergeAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 912);
    }

    public long qxtrtbl() {
        return Util.ConvertUnsignedBinary8(this.data, 920);
    }

    public BigInteger qxtrtblAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 920);
    }

    public long qxcrrol() {
        return Util.ConvertUnsignedBinary8(this.data, 928);
    }

    public BigInteger qxcrrolAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 928);
    }

    public long qxdrprol() {
        return Util.ConvertUnsignedBinary8(this.data, 936);
    }

    public BigInteger qxdrprolAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 936);
    }

    public long qxcrctx() {
        return Util.ConvertUnsignedBinary8(this.data, 944);
    }

    public BigInteger qxcrctxAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 944);
    }

    public long qxaltctx() {
        return Util.ConvertUnsignedBinary8(this.data, 952);
    }

    public BigInteger qxaltctxAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 952);
    }

    public long qxdrpctx() {
        return Util.ConvertUnsignedBinary8(this.data, 960);
    }

    public BigInteger qxdrpctxAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 960);
    }

    public long qxrnix() {
        return Util.ConvertUnsignedBinary8(this.data, 968);
    }

    public BigInteger qxrnixAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 968);
    }

    public long qxstxmlv() {
        return Util.ConvertUnsignedBinary8(this.data, 976);
    }

    public BigInteger qxstxmlvAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 976);
    }

    public long qxrwsfetchd() {
        return Util.ConvertUnsignedBinary8(this.data, 984);
    }

    public BigInteger qxrwsfetchdAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 984);
    }

    public long qxrwsinsrtd() {
        return Util.ConvertUnsignedBinary8(this.data, 992);
    }

    public BigInteger qxrwsinsrtdAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 992);
    }

    public long qxrwsupdtd() {
        return Util.ConvertUnsignedBinary8(this.data, 1000);
    }

    public BigInteger qxrwsupdtdAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 1000);
    }

    public long qxrwsdeletd() {
        return Util.ConvertUnsignedBinary8(this.data, 1008);
    }

    public BigInteger qxrwsdeletdAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 1008);
    }

    public long qxstcwlp() {
        return Util.ConvertUnsignedBinary8(this.data, 1016);
    }

    public BigInteger qxstcwlpAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 1016);
    }

    public long qxstcwlr() {
        return Util.ConvertUnsignedBinary8(this.data, 1024);
    }

    public BigInteger qxstcwlrAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 1024);
    }

    public long qxstcwlm() {
        return Util.ConvertUnsignedBinary8(this.data, 1032);
    }

    public BigInteger qxstcwlmAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 1032);
    }

    public long qxstcwld() {
        return Util.ConvertUnsignedBinary8(this.data, 1040);
    }

    public BigInteger qxstcwldAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 1040);
    }

    public long qxpfslnum() {
        return Util.ConvertUnsignedBinary8(this.data, 1048);
    }

    public BigInteger qxpfslnumAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 1048);
    }

    public long qxpfsenum() {
        return Util.ConvertUnsignedBinary8(this.data, 1056);
    }

    public BigInteger qxpfsenumAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 1056);
    }

    public long qxpfsenumg() {
        return Util.ConvertUnsignedBinary8(this.data, 1064);
    }

    public BigInteger qxpfsenumgAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 1064);
    }

    public long qxpfmaxu() {
        return Util.ConvertUnsignedBinary8(this.data, 1072);
    }

    public BigInteger qxpfmaxuAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 1072);
    }

    public long qxpfmaxug() {
        return Util.ConvertUnsignedBinary8(this.data, 1080);
    }

    public BigInteger qxpfmaxugAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 1080);
    }

    public long qxwfrids() {
        return Util.ConvertUnsignedBinary8(this.data, 1088);
    }

    public BigInteger qxwfridsAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 1088);
    }

    public long qxwfridt() {
        return Util.ConvertUnsignedBinary8(this.data, 1096);
    }

    public BigInteger qxwfridtAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 1096);
    }

    public long qxhjincs() {
        return Util.ConvertUnsignedBinary8(this.data, 1104);
    }

    public BigInteger qxhjincsAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 1104);
    }

    public long qxhjinct() {
        return Util.ConvertUnsignedBinary8(this.data, 1112);
    }

    public BigInteger qxhjinctAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 1112);
    }

    public long qxrsmiap() {
        return Util.ConvertUnsignedBinary8(this.data, 1120);
    }

    public BigInteger qxrsmiapAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 1120);
    }

    public long qxcremp() {
        return Util.ConvertUnsignedBinary8(this.data, 1128);
    }

    public BigInteger qxcrempAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 1128);
    }

    public long qxdrpmp() {
        return Util.ConvertUnsignedBinary8(this.data, 1136);
    }

    public BigInteger qxdrpmpAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 1136);
    }

    public long qxaltmp() {
        return Util.ConvertUnsignedBinary8(this.data, 1144);
    }

    public BigInteger qxaltmpAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 1144);
    }

    public long qxcrtsv() {
        return Util.ConvertUnsignedBinary8(this.data, 1152);
    }

    public BigInteger qxcrtsvAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 1152);
    }

    public long qxdrpsv() {
        return Util.ConvertUnsignedBinary8(this.data, 1160);
    }

    public BigInteger qxdrpsvAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 1160);
    }

    public long qxdegat() {
        return Util.ConvertUnsignedBinary8(this.data, 1168);
    }

    public BigInteger qxdegatAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 1168);
    }

    public long qxstarrayExpansions() {
        return Util.ConvertUnsignedBinary8(this.data, 1176);
    }

    public BigInteger qxstarrayExpansionsAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 1176);
    }

    public long qxstoredgrp() {
        return Util.ConvertUnsignedBinary8(this.data, 1192);
    }

    public BigInteger qxstoredgrpAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 1192);
    }

    public long qxstodgngrp() {
        return Util.ConvertUnsignedBinary8(this.data, 1200);
    }

    public BigInteger qxstodgngrpAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 1200);
    }

    public long qxmaxestidg() {
        return Util.ConvertUnsignedBinary8(this.data, 1208);
    }

    public BigInteger qxmaxestidgAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 1208);
    }

    public long qxmaxplandg() {
        return Util.ConvertUnsignedBinary8(this.data, 1216);
    }

    public BigInteger qxmaxplandgAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 1216);
    }

    public long qxparopt() {
        return Util.ConvertUnsignedBinary8(this.data, 1224);
    }

    public BigInteger qxparoptAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 1224);
    }

    public long qxn1093a() {
        return Util.ConvertUnsignedBinary8(this.data, 1232);
    }

    public BigInteger qxn1093aAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 1232);
    }

    public long qxn1093b() {
        return Util.ConvertUnsignedBinary8(this.data, 1240);
    }

    public BigInteger qxn1093bAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 1240);
    }

    public long qxsistor() {
        return Util.ConvertUnsignedBinary8(this.data, 1248);
    }

    public BigInteger qxsistorAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 1248);
    }

    public long qxsiwf() {
        return Util.ConvertUnsignedBinary8(this.data, 1256);
    }

    public BigInteger qxsiwfAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 1256);
    }

    public long qxreftbl() {
        return Util.ConvertUnsignedBinary8(this.data, 1264);
    }

    public BigInteger qxreftblAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 1264);
    }

    public long qxtrnown() {
        return Util.ConvertUnsignedBinary8(this.data, 1272);
    }

    public BigInteger qxtrnownAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 1272);
    }

    public long qxrwsinsrtdalg1() {
        return Util.ConvertUnsignedBinary8(this.data, 1280);
    }

    public BigInteger qxrwsinsrtdalg1AsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 1280);
    }

    public long qxrwsinsrtdalg2() {
        return Util.ConvertUnsignedBinary8(this.data, 1288);
    }

    public BigInteger qxrwsinsrtdalg2AsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 1288);
    }

    public long qxrsdmad() {
        return Util.ConvertUnsignedBinary8(this.data, 1312);
    }

    public BigInteger qxrsdmadAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 1312);
    }

    public long qxr1boad() {
        return Util.ConvertUnsignedBinary8(this.data, 1320);
    }

    public BigInteger qxr1boadAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 1320);
    }

    public long qxstsrt() {
        return Util.ConvertUnsignedBinary8(this.data, 1344);
    }

    public BigInteger qxstsrtAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 1344);
    }

    public long qxstsrtl() {
        return Util.ConvertUnsignedBinary8(this.data, 1352);
    }

    public BigInteger qxstsrtlAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 1352);
    }

    public long qxstsfnd() {
        return Util.ConvertUnsignedBinary8(this.data, 1384);
    }

    public BigInteger qxstsfndAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 1384);
    }

    public long qxstmlsfnd() {
        return Util.ConvertUnsignedBinary8(this.data, 1392);
    }

    public BigInteger qxstmlsfndAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 1392);
    }

    public long qxstTimeoutFromAppl() {
        return Util.ConvertUnsignedBinary8(this.data, 1400);
    }

    public BigInteger qxstTimeoutFromApplAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 1400);
    }

    public long qxstTimeoutFromProf() {
        return Util.ConvertUnsignedBinary8(this.data, 1408);
    }

    public BigInteger qxstTimeoutFromProfAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 1408);
    }

    public long qxstehlst() {
        return Util.ConvertUnsignedBinary8(this.data, 1432);
    }

    public BigInteger qxstehlstAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 1432);
    }

    public long qxsthvlst() {
        return Util.ConvertUnsignedBinary8(this.data, 1440);
    }

    public BigInteger qxsthvlstAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 1440);
    }

    public long qxstmlsrt() {
        return Util.ConvertUnsignedBinary8(this.data, 1448);
    }

    public BigInteger qxstmlsrtAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 1448);
    }

    public long qxrfmiap() {
        return Util.ConvertUnsignedBinary8(this.data, 1472);
    }

    public BigInteger qxrfmiapAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 1472);
    }

    public long qxincrbInvstmt() {
        return Util.ConvertUnsignedBinary8(this.data, 1480);
    }

    public BigInteger qxincrbInvstmtAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 1480);
    }

    public long qxincrbAprRedrive() {
        return Util.ConvertUnsignedBinary8(this.data, 1488);
    }

    public BigInteger qxincrbAprRedriveAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 1488);
    }

    public static Qxst create(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        return new Qxst(Data2, offset, length, parent);
    }

    static enum Field {
        qxid(0, 2),
        qxlen(2, 2),
        qxeye(4, 4),
        qxselect(8, 8),
        qxinsrt(16, 8),
        qxupdte(24, 8),
        qxdelet(32, 8),
        qxdesc(40, 8),
        qxprep(48, 8),
        qxopen(56, 8),
        qxclose(64, 8),
        qxcrtab(72, 8),
        qxcrinx(80, 8),
        qxctabs(88, 8),
        qxcrsyn(96, 8),
        qxcrdab(104, 8),
        qxcrstg(112, 8),
        qxdefvu(120, 8),
        qxdrpix(128, 8),
        qxdrpta(136, 8),
        qxdrpts(144, 8),
        qxdrpdb(152, 8),
        qxdrpsy(160, 8),
        qxdrpst(168, 8),
        qxdrpvu(176, 8),
        qxaltst(184, 8),
        qxfetch(192, 8),
        qxaltts(200, 8),
        qxaltta(208, 8),
        qxaltix(216, 8),
        qxcmton(224, 8),
        qxlock(232, 8),
        qxgrant(240, 8),
        qxrevok(248, 8),
        qxincrb(256, 8),
        qxlabon(264, 8),
        qxsetsql(272, 8),
        qxcrals(280, 8),
        qxdrpal(288, 8),
        qxmiap(296, 8),
        qxnsmiap(304, 8),
        qxmrmiap(312, 8),
        qxsethv(320, 8),
        qxaldab(328, 8),
        qxdrppkg(336, 8),
        qxdscrtb(344, 8),
        qxmaxdeg(352, 8),
        qxtotgrp(360, 8),
        qxdegcur(368, 8),
        qxdegesa(376, 8),
        qxdegbuf(384, 8),
        qxredgrp(392, 8),
        qxnorgrp(400, 8),
        qxcon1(408, 8),
        qxcon2(416, 8),
        qxrel(424, 8),
        qxsetcon(432, 8),
        qxsetcdg(440, 8),
        qxsetcrl(448, 8),
        qxcall(456, 8),
        qxcallab(464, 8),
        qxcallto(472, 8),
        qxcallrj(480, 8),
        qxrlfdpa(488, 1),
        qxcoorno(496, 8),
        qxisorr(504, 8),
        qxcrgtt(512, 8),
        qxstreop(520, 8),
        qxxcbpnx(528, 8),
        qxxcskip(536, 8),
        qxalocl(544, 8),
        qxalocc(552, 8),
        qxstfnd(560, 8),
        qxstnfnd(568, 8),
        qxstiprp(576, 8),
        qxstnprp(584, 8),
        qxstdexp(592, 8),
        qxstdinv(600, 8),
        qxrntab(608, 8),
        qxctrig(616, 8),
        qxdrptr(624, 8),
        qxsetpth(632, 8),
        qxdrpfn(640, 8),
        qxdrppr(648, 8),
        qxcdist(656, 8),
        qxddist(664, 8),
        qxcrudf(672, 8),
        qxcrpro(680, 8),
        qxholdl(688, 8),
        qxfreel(696, 8),
        qxrepop1(704, 8),
        qxrepop2(712, 8),
        qxcratb(720, 8),
        qxstlobv(728, 8),
        qxaludf(736, 8),
        qxalpro(744, 8),
        qxroimat(752, 8),
        qxroiidx(760, 8),
        qxroits(768, 8),
        qxsttrg(776, 8),
        qxrowtrg(784, 8),
        qxtrgerr(792, 8),
        qxcascdp(800, 8),
        qxcaud(808, 8),
        qxcaudab(816, 8),
        qxcaudto(824, 8),
        qxcaudrj(832, 8),
        qxsetcpr(840, 8),
        qxdclgtt(848, 8),
        qxdegdtt(856, 8),
        qxcreseq(864, 8),
        qxaltseq(872, 8),
        qxdroseq(880, 8),
        qxprresi(888, 8),
        qxaltvw(896, 8),
        qxaltjr(904, 8),
        qxmerge(912, 8),
        qxtrtbl(920, 8),
        qxcrrol(928, 8),
        qxdrprol(936, 8),
        qxcrctx(944, 8),
        qxaltctx(952, 8),
        qxdrpctx(960, 8),
        qxrnix(968, 8),
        qxstxmlv(976, 8),
        qxrwsfetchd(984, 8),
        qxrwsinsrtd(992, 8),
        qxrwsupdtd(1000, 8),
        qxrwsdeletd(1008, 8),
        qxstcwlp(1016, 8),
        qxstcwlr(1024, 8),
        qxstcwlm(1032, 8),
        qxstcwld(1040, 8),
        qxpfslnum(1048, 8),
        qxpfsenum(1056, 8),
        qxpfsenumg(1064, 8),
        qxpfmaxu(1072, 8),
        qxpfmaxug(1080, 8),
        qxwfrids(1088, 8),
        qxwfridt(1096, 8),
        qxhjincs(1104, 8),
        qxhjinct(1112, 8),
        qxrsmiap(1120, 8),
        qxcremp(1128, 8),
        qxdrpmp(1136, 8),
        qxaltmp(1144, 8),
        qxcrtsv(1152, 8),
        qxdrpsv(1160, 8),
        qxdegat(1168, 8),
        qxstarrayExpansions(1176, 8),
        qxstoredgrp(1192, 8),
        qxstodgngrp(1200, 8),
        qxmaxestidg(1208, 8),
        qxmaxplandg(1216, 8),
        qxparopt(1224, 8),
        qxn1093a(1232, 8),
        qxn1093b(1240, 8),
        qxsistor(1248, 8),
        qxsiwf(1256, 8),
        qxreftbl(1264, 8),
        qxtrnown(1272, 8),
        qxrwsinsrtdalg1(1280, 8),
        qxrwsinsrtdalg2(1288, 8),
        qxrsdmad(1312, 8),
        qxr1boad(1320, 8),
        qxstsrt(1344, 8),
        qxstsrtl(1352, 8),
        qxstsfnd(1384, 8),
        qxstmlsfnd(1392, 8),
        qxstTimeoutFromAppl(1400, 8),
        qxstTimeoutFromProf(1408, 8),
        qxstehlst(1432, 8),
        qxsthvlst(1440, 8),
        qxstmlsrt(1448, 8),
        qxrfmiap(1472, 8),
        qxincrbInvstmt(1480, 8),
        qxincrbAprRedrive(1488, 8);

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

