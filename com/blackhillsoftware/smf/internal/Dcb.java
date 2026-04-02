/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.internal;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class Dcb
extends SmfData {
    public static final int DCBDV311 = 33;
    public static final int DCBDV301 = 34;
    public static final int DCBDV303 = 35;
    public static final int DCBDV345 = 36;
    public static final int DCBDV321 = 37;
    public static final int DCBD1305 = 38;
    public static final int DCBDV305 = 39;
    public static final int DCBDV314 = 40;
    public static final int DCBDV330 = 41;
    public static final int DCBDV340 = 42;
    public static final int DCBDV350 = 43;
    public static final int DCBDV375 = 44;
    public static final int DCBDV331 = 45;
    public static final int DCBDV380 = 46;
    public static final int DCBDV390 = 47;
    public static final int DCBMTE = 35;
    public static final int DCBMTT = 59;
    public static final int DCBMTC = 19;
    public static final int DCBMTET = 43;
    public static final int DCBCMPAC = 8;
    public static final int DCBNOPAC = 4;
    public static final int DCBDVMT = 129;
    public static final int DCBDVMT2 = 130;
    public static final int DCBDVMT3 = 131;
    public static final int DCBDVMT4 = 128;
    public static final int DCBDVMT5 = 131;
    public static final int DCBMTDN0 = 3;
    public static final int DCBMTDN1 = 67;
    public static final int DCBMTDN2 = 131;
    public static final int DCBMTDN3 = 195;
    public static final int DCBMTDN4 = 211;
    public static final int DCBPTCDN = 128;
    public static final int DCBPTCDI = 64;
    public static final int DCBPTCDF = 32;
    public static final int DCBPTCDB = 16;
    public static final int DCBPTCDC = 8;
    public static final int DCBPTCDA = 4;
    public static final int DCBPTCDT = 2;
    public static final int DCBDVPTP = 80;
    public static final int DCBPTIC = 16;
    public static final int DCBPTECT = 8;
    public static final int DCBPTECR = 4;
    public static final int DCBPTUCT = 2;
    public static final int DCBPTERR = 1;
    public static final int DCBPRSP0 = 1;
    public static final int DCBPRSP1 = 9;
    public static final int DCBPRSP2 = 17;
    public static final int DCBPRSP3 = 25;
    public static final int DCBDVPR1 = 72;
    public static final int DCBDVPR2 = 74;
    public static final int DCBDVPR3 = 73;
    public static final int DCBDVPR4 = 75;
    public static final int DCBDVPRT = 77;
    public static final int DCBDVPR5 = 78;
    public static final int DCBPRC9 = 32;
    public static final int DCBPRC12 = 16;
    public static final int DCBTRCID = 3;
    public static final int DCBMODEC = 128;
    public static final int DCBMODEE = 64;
    public static final int DCBMODEO = 32;
    public static final int DCBMODER = 16;
    public static final int DCBSTCK2 = 2;
    public static final int DCBSTCK1 = 1;
    public static final int DCBDVCR0 = 65;
    public static final int DCBDVCP0 = 66;
    public static final int DCBDVCRP = 67;
    public static final int DCBDVCR1 = 68;
    public static final int DCBDVCPR = 69;
    public static final int DCBDVCR2 = 70;
    public static final int DCBDVCP1 = 76;
    public static final int DCBFNCBI = 128;
    public static final int DCBFNCBR = 64;
    public static final int DCBFNCBP = 32;
    public static final int DCBFNCBW = 16;
    public static final int DCBFNCBD = 8;
    public static final int DCBFNCBX = 4;
    public static final int DCBFNCBT = 2;
    public static final int DCBEOPFG = 128;
    public static final int DCBORSYN = 128;
    public static final int DCBOREOF = 64;
    public static final int DCBORBFP = 32;
    public static final int DCBDVOR5 = 90;
    public static final int DCBDVOR7 = 91;
    public static final int DCBDVOR8 = 92;
    public static final int DCBDVOR9 = 87;
    public static final int DCBORNRM = 64;
    public static final int DCBORREJ = 32;
    public static final int DCBORERR = 16;
    public static final int DCBORECK = 8;
    public static final int DCBORWLR = 4;
    public static final int DCBORHPR = 2;
    public static final int DCBORDCK = 1;
    public static final int DCBMRBCT = 192;
    public static final int DCBMRDCT = 224;
    public static final int DCBMRSCU = 16;
    public static final int DCBMRPLO = 8;
    public static final int DCBMRPLS = 4;
    public static final int DCBMRERP = 2;
    public static final int DCBMRERS = 1;
    public static final int DCBMRSCC = 128;
    public static final int DCBMRDBG = 64;
    public static final int DCBMRDRU = 32;
    public static final int DCBMRDR = 16;
    public static final int DCBMRPCC = 12;
    public static final int DCBMRDWT = 2;
    public static final int DCBMRUE = 1;
    public static final int DCBDVMR = 93;
    public static final int DCBDVORS = 95;
    public static final int DCBDVMRS = 86;
    public static final int DCBDVDRI = 89;
    public static final int DCBDVTRM = 79;
    public static final int DCBDSGIS = 128;
    public static final int DCBDSGPS = 64;
    public static final int DCBDSGDA = 32;
    public static final int DCBDSGCX = 16;
    public static final int DCBDSGPO = 2;
    public static final int DCBDSGU = 1;
    public static final int DCBDSGGS = 128;
    public static final int DCBDSGTX = 64;
    public static final int DCBDSGTQ = 32;
    public static final int DCBACBM = 8;
    public static final int DCBDSGTR = 4;
    public static final int DCB1DVDS = 128;
    public static final int DCBUPDCM = 64;
    public static final int DCBUPDBT = 48;
    public static final int DCBUPDT = 32;
    public static final int DCBNUPD = 48;
    public static final int DCBSVDEB = 16;
    public static final int DCBH1 = 128;
    public static final int DCBBFT = 112;
    public static final int DCBBFTA = 96;
    public static final int DCBBFTR = 32;
    public static final int DCBBFTS = 64;
    public static final int DCBBFTKR = 32;
    public static final int DCBBFTE = 16;
    public static final int DCBBFTKD = 8;
    public static final int DCBBFTK = 8;
    public static final int DCBBXLRI = 104;
    public static final int DCBH0 = 4;
    public static final int DCBBFA = 3;
    public static final int DCBBFAD = 2;
    public static final int DCBBFAF1 = 1;
    public static final int DCBBFAF2 = 3;
    public static final int DCBRECLA = 224;
    public static final int DCBRECD = 32;
    public static final int DCBRECL = 192;
    public static final int DCBRECF = 128;
    public static final int DCBRECV = 64;
    public static final int DCBRECU = 192;
    public static final int DCBRECTO = 32;
    public static final int DCBRECBR = 16;
    public static final int DCBRECSB = 8;
    public static final int DCBRECCC = 6;
    public static final int DCBRECCA = 4;
    public static final int DCBRECCM = 2;
    public static final int DCBRECC = 0;
    public static final int DCBRECKL = 1;
    public static final int DCBOFLWR = 128;
    public static final int DCBOFIOD = 128;
    public static final int DCBOFLRB = 64;
    public static final int DCBOFEOV = 32;
    public static final int DCBOFOPN = 16;
    public static final int DCBOFPPC = 8;
    public static final int DCBOFTM = 4;
    public static final int DCBOFUEX = 2;
    public static final int DCBOLOCK = 2;
    public static final int DCBOFIOF = 1;
    public static final int DCBOBUSY = 1;
    public static final int DCBIBEC = 192;
    public static final int DCBIFNEP = 0;
    public static final int DCBEX = 64;
    public static final int DCBIFPEC = 192;
    public static final int DCBIBPCT = 48;
    public static final int DCBIFC9 = 32;
    public static final int DCBIFC12 = 16;
    public static final int DCBIBIOE = 12;
    public static final int DCBIFER = 0;
    public static final int DCBIFNE1 = 4;
    public static final int DCBIFTIM = 4;
    public static final int DCBIFNE2 = 8;
    public static final int DCBIFNE3 = 12;
    public static final int DCBMRECP = 128;
    public static final int DCBMRFE = 64;
    public static final int DCBMRGET = 64;
    public static final int DCBMRPTQ = 64;
    public static final int DCBMRAPG = 32;
    public static final int DCBMRRD = 32;
    public static final int DCBMRWRQ = 32;
    public static final int DCBMRCI = 16;
    public static final int DCBMRMVG = 16;
    public static final int DCBMRRDK = 16;
    public static final int DCBMRLCG = 8;
    public static final int DCBMRRDI = 8;
    public static final int DCBMRABC = 4;
    public static final int DCBMRPT1 = 4;
    public static final int DCBMRSBG = 4;
    public static final int DCBMRDBF = 4;
    public static final int DCBPGFXA = 2;
    public static final int DCBMRCRL = 2;
    public static final int DCBMRCHK = 2;
    public static final int DCBMRRDX = 2;
    public static final int DCBMRDMG = 1;
    public static final int DCBMRCK = 1;
    public static final int DCBMRSTL = 128;
    public static final int DCBMRPUT = 64;
    public static final int DCBMRGTQ = 64;
    public static final int DCBMRWRT = 32;
    public static final int DCBMRRDQ = 32;
    public static final int DCBMRMVP = 16;
    public static final int DCBMRWRK = 16;
    public static final int DCBMR5WD = 8;
    public static final int DCBMRLDM = 8;
    public static final int DCBMRLCP = 8;
    public static final int DCBMRIDW = 8;
    public static final int DCBMR4WD = 4;
    public static final int DCBMRPT2 = 4;
    public static final int DCBMRTMD = 4;
    public static final int DCBMRUIP = 4;
    public static final int DCBMR3WD = 2;
    public static final int DCBMRCTL = 2;
    public static final int DCBMRSTK = 2;
    public static final int DCBMRAWR = 2;
    public static final int DCBMR1WD = 1;
    public static final int DCBMRSWA = 1;
    public static final int DCBMRDMD = 1;
    public static final int DCBMRSTI = 1;
    public static final int DCBIFEC = 192;
    public static final int DCBIFPCT = 48;
    public static final int DCBIFIOE = 12;
    public static final int DCBIFLDT = 2;
    public static final int DCBOPTTO = 64;
    public static final int DCBOPTE = 32;
    public static final int DCBOPTF = 16;
    public static final int DCBOPTA = 8;
    public static final int DCBOPTDB = 4;
    public static final int DCBOPTRE = 2;
    public static final int DCBOPTRB = 1;
    public static final int DCBOPTW = 128;
    public static final int DCBOPTU = 64;
    public static final int DCBOPTC = 32;
    public static final int DCBOPTH = 16;
    public static final int DCBOPTO = 16;
    public static final int DCBBCKPT = 16;
    public static final int DCBOPTQ = 8;
    public static final int DCBOPTZ = 4;
    public static final int DCBSRCHD = 4;
    public static final int DCBOPTT = 2;
    public static final int DCBOPTJ = 1;
    public static final int DCBCNTOV = 128;
    public static final int DCBSTQCK = 128;
    public static final int DCBSTFLS = 64;
    public static final int DCBCNSRD = 64;
    public static final int DCBCNEVB = 32;
    public static final int DCBCNEVA = 16;
    public static final int DCBCNCI = 8;
    public static final int DCBCNBRM = 4;
    public static final int DCBCBNDF = 2;
    public static final int DCBCNEXB = 1;
    public static final int DCBCDWDO = 1;
    public static final int DCBCNSTO = 128;
    public static final int DCBCNWR0 = 64;
    public static final int DCBCNCLO = 32;
    public static final int DCBCNIOE = 16;
    public static final int DCBCNBFP = 8;
    public static final int DCBCNCHS = 4;
    public static final int DCBCNFEO = 2;
    public static final int DCBCNQSM = 1;
    public static final int DCBPOPEN = 4;
    public static final int DCBBLBP = 64;
    public static final int DCBQADFS = 56;
    public static final int DCBQADF1 = 32;
    public static final int DCBQADF2 = 16;
    public static final int DCBQADF3 = 8;
    public static final int DCB3525A = 2;
    public static final int DCBQSTRU = 1;
    public static final int DCBLNGBS = 88;
    public static final int DCBLNGPO = 88;
    public static final int DCBERACC = 128;
    public static final int DCBERSKP = 64;
    public static final int DCBERABE = 32;
    public static final int DCBERBAM = 1;
    public static final int DCBLNGQS = 96;
    public static final int DCBLNGPS = 96;

    private Dcb(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public long dcbdcbe() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public long dcbrelad() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public int dcbkeycn() {
        return Util.ConvertUnsignedBinary1(this.data, 4);
    }

    public long dcbfdad() {
        return Util.ConvertUnsignedBinary4(this.data, 5);
    }

    public int dcbdvtba() {
        return Util.ConvertUnsignedBinary3(this.data, 13);
    }

    public boolean dcbdv311() {
        return Util.ConvertEquateValue(this.data, this.dcbdevt(), 33);
    }

    public boolean dcbdv301() {
        return Util.ConvertEquateValue(this.data, this.dcbdevt(), 34);
    }

    public boolean dcbdv303() {
        return Util.ConvertEquateValue(this.data, this.dcbdevt(), 35);
    }

    public boolean dcbdv345() {
        return Util.ConvertEquateValue(this.data, this.dcbdevt(), 36);
    }

    public boolean dcbdv321() {
        return Util.ConvertEquateValue(this.data, this.dcbdevt(), 37);
    }

    public boolean dcbd1305() {
        return Util.ConvertEquateValue(this.data, this.dcbdevt(), 38);
    }

    public boolean dcbdv305() {
        return Util.ConvertEquateValue(this.data, this.dcbdevt(), 39);
    }

    public boolean dcbdv314() {
        return Util.ConvertEquateValue(this.data, this.dcbdevt(), 40);
    }

    public boolean dcbdv330() {
        return Util.ConvertEquateValue(this.data, this.dcbdevt(), 41);
    }

    public boolean dcbdv340() {
        return Util.ConvertEquateValue(this.data, this.dcbdevt(), 42);
    }

    public boolean dcbdv350() {
        return Util.ConvertEquateValue(this.data, this.dcbdevt(), 43);
    }

    public boolean dcbdv375() {
        return Util.ConvertEquateValue(this.data, this.dcbdevt(), 44);
    }

    public boolean dcbdv331() {
        return Util.ConvertEquateValue(this.data, this.dcbdevt(), 45);
    }

    public boolean dcbdv380() {
        return Util.ConvertEquateValue(this.data, this.dcbdevt(), 46);
    }

    public boolean dcbdv390() {
        return Util.ConvertEquateValue(this.data, this.dcbdevt(), 47);
    }

    public int dcbtrbal() {
        return Util.ConvertUnsignedBinary2(this.data, 18);
    }

    public long dcbblkct() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public int dcbtrtch() {
        return Util.ConvertUnsignedBinary1(this.data, 16);
    }

    public boolean dcbmte() {
        return Util.ConvertEquateValue(this.data, this.dcbtrtch(), 35);
    }

    public boolean dcbmtt() {
        return Util.ConvertEquateValue(this.data, this.dcbtrtch(), 59);
    }

    public boolean dcbmtc() {
        return Util.ConvertEquateValue(this.data, this.dcbtrtch(), 19);
    }

    public boolean dcbmtet() {
        return Util.ConvertEquateValue(this.data, this.dcbtrtch(), 43);
    }

    public boolean dcbcmpac() {
        return Util.ConvertFlag(this.data, this.dcbtrtch(), 8);
    }

    public boolean dcbnopac() {
        return Util.ConvertFlag(this.data, this.dcbtrtch(), 4);
    }

    public boolean dcbdvmt() {
        return Util.ConvertEquateValue(this.data, this.dcbdevt(), 129);
    }

    public boolean dcbdvmt2() {
        return Util.ConvertEquateValue(this.data, this.dcbdevt(), 130);
    }

    public boolean dcbdvmt3() {
        return Util.ConvertEquateValue(this.data, this.dcbdevt(), 131);
    }

    public boolean dcbdvmt4() {
        return Util.ConvertEquateValue(this.data, this.dcbdevt(), 128);
    }

    public boolean dcbdvmt5() {
        return Util.ConvertEquateValue(this.data, this.dcbdevt(), 131);
    }

    public int dcbden() {
        return Util.ConvertUnsignedBinary1(this.data, 18);
    }

    public boolean dcbmtdn0() {
        return Util.ConvertEquateValue(this.data, this.dcbden(), 3);
    }

    public boolean dcbmtdn1() {
        return Util.ConvertEquateValue(this.data, this.dcbden(), 67);
    }

    public boolean dcbmtdn2() {
        return Util.ConvertEquateValue(this.data, this.dcbden(), 131);
    }

    public boolean dcbmtdn3() {
        return Util.ConvertEquateValue(this.data, this.dcbden(), 195);
    }

    public boolean dcbmtdn4() {
        return Util.ConvertEquateValue(this.data, this.dcbden(), 211);
    }

    public long dcblctbl() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public int dcbcode() {
        return Util.ConvertUnsignedBinary1(this.data, 16);
    }

    public boolean dcbptcdn() {
        return Util.ConvertFlag(this.data, this.dcbcode(), 128);
    }

    public boolean dcbptcdi() {
        return Util.ConvertFlag(this.data, this.dcbcode(), 64);
    }

    public boolean dcbptcdf() {
        return Util.ConvertFlag(this.data, this.dcbcode(), 32);
    }

    public boolean dcbptcdb() {
        return Util.ConvertFlag(this.data, this.dcbcode(), 16);
    }

    public boolean dcbptcdc() {
        return Util.ConvertFlag(this.data, this.dcbcode(), 8);
    }

    public boolean dcbptcda() {
        return Util.ConvertFlag(this.data, this.dcbcode(), 4);
    }

    public boolean dcbptcdt() {
        return Util.ConvertFlag(this.data, this.dcbcode(), 2);
    }

    public int dcbptflg() {
        return Util.ConvertUnsignedBinary1(this.data, 19);
    }

    public boolean dcbptic() {
        return Util.ConvertFlag(this.data, this.dcbptflg(), 16);
    }

    public boolean dcbptect() {
        return Util.ConvertFlag(this.data, this.dcbptflg(), 8);
    }

    public boolean dcbptecr() {
        return Util.ConvertFlag(this.data, this.dcbptflg(), 4);
    }

    public boolean dcbptuct() {
        return Util.ConvertFlag(this.data, this.dcbptflg(), 2);
    }

    public boolean dcbpterr() {
        return Util.ConvertFlag(this.data, this.dcbptflg(), 1);
    }

    public int dcbprtsp() {
        return Util.ConvertUnsignedBinary1(this.data, 16);
    }

    public boolean dcbprsp0() {
        return Util.ConvertEquateValue(this.data, this.dcbprtsp(), 1);
    }

    public boolean dcbprsp1() {
        return Util.ConvertEquateValue(this.data, this.dcbprtsp(), 9);
    }

    public boolean dcbprsp2() {
        return Util.ConvertEquateValue(this.data, this.dcbprtsp(), 17);
    }

    public boolean dcbprsp3() {
        return Util.ConvertEquateValue(this.data, this.dcbprtsp(), 25);
    }

    public boolean dcbdvpr1() {
        return Util.ConvertEquateValue(this.data, this.dcbdevt(), 72);
    }

    public boolean dcbdvpr2() {
        return Util.ConvertEquateValue(this.data, this.dcbdevt(), 74);
    }

    public boolean dcbdvpr3() {
        return Util.ConvertEquateValue(this.data, this.dcbdevt(), 73);
    }

    public boolean dcbdvpr4() {
        return Util.ConvertEquateValue(this.data, this.dcbdevt(), 75);
    }

    public boolean dcbdvprt() {
        return Util.ConvertEquateValue(this.data, this.dcbdevt(), 77);
    }

    public boolean dcbdvpr5() {
        return Util.ConvertEquateValue(this.data, this.dcbdevt(), 78);
    }

    public int dcbprtov() {
        return Util.ConvertUnsignedBinary1(this.data, 18);
    }

    public boolean dcbprc9() {
        return Util.ConvertFlag(this.data, this.dcbprtov(), 32);
    }

    public boolean dcbprc12() {
        return Util.ConvertFlag(this.data, this.dcbprtov(), 16);
    }

    public int dcbprbyt() {
        return Util.ConvertUnsignedBinary1(this.data, 19);
    }

    public boolean dcbtrcid() {
        return Util.ConvertEquateValue(this.data, this.dcbprbyt(), 3);
    }

    public int dcbmode() {
        return Util.ConvertUnsignedBinary1(this.data, 16);
    }

    public int dcbstack() {
        return Util.ConvertUnsignedBinary1(this.data, 16);
    }

    public boolean dcbmodec() {
        return Util.ConvertFlag(this.data, this.dcbmode(), 128);
    }

    public boolean dcbmodee() {
        return Util.ConvertFlag(this.data, this.dcbmode(), 64);
    }

    public boolean dcbmodeo() {
        return Util.ConvertFlag(this.data, this.dcbmode(), 32);
    }

    public boolean dcbmoder() {
        return Util.ConvertFlag(this.data, this.dcbmode(), 16);
    }

    public boolean dcbstck2() {
        return Util.ConvertFlag(this.data, this.dcbstack(), 2);
    }

    public boolean dcbstck1() {
        return Util.ConvertFlag(this.data, this.dcbstack(), 1);
    }

    public boolean dcbdvcr0() {
        return Util.ConvertEquateValue(this.data, this.dcbdevt(), 65);
    }

    public boolean dcbdvcp0() {
        return Util.ConvertEquateValue(this.data, this.dcbdevt(), 66);
    }

    public boolean dcbdvcrp() {
        return Util.ConvertEquateValue(this.data, this.dcbdevt(), 67);
    }

    public boolean dcbdvcr1() {
        return Util.ConvertEquateValue(this.data, this.dcbdevt(), 68);
    }

    public boolean dcbdvcpr() {
        return Util.ConvertEquateValue(this.data, this.dcbdevt(), 69);
    }

    public boolean dcbdvcr2() {
        return Util.ConvertEquateValue(this.data, this.dcbdevt(), 70);
    }

    public boolean dcbdvcp1() {
        return Util.ConvertEquateValue(this.data, this.dcbdevt(), 76);
    }

    public int dcbfunc() {
        return Util.ConvertUnsignedBinary1(this.data, 19);
    }

    public boolean dcbfncbi() {
        return Util.ConvertFlag(this.data, this.dcbfunc(), 128);
    }

    public boolean dcbfncbr() {
        return Util.ConvertFlag(this.data, this.dcbfunc(), 64);
    }

    public boolean dcbfncbp() {
        return Util.ConvertFlag(this.data, this.dcbfunc(), 32);
    }

    public boolean dcbfncbw() {
        return Util.ConvertFlag(this.data, this.dcbfunc(), 16);
    }

    public boolean dcbfncbd() {
        return Util.ConvertFlag(this.data, this.dcbfunc(), 8);
    }

    public boolean dcbfncbx() {
        return Util.ConvertFlag(this.data, this.dcbfunc(), 4);
    }

    public boolean dcbfncbt() {
        return Util.ConvertFlag(this.data, this.dcbfunc(), 2);
    }

    public int dcbwtoia() {
        return Util.ConvertUnsignedBinary3(this.data, 1);
    }

    public int dcberrca() {
        return Util.ConvertUnsignedBinary3(this.data, 5);
    }

    public int dcblnnum() {
        return Util.ConvertUnsignedBinary1(this.data, 4);
    }

    public int dcblfmat() {
        return Util.ConvertUnsignedBinary1(this.data, 5);
    }

    public int dcborflg() {
        return Util.ConvertUnsignedBinary1(this.data, 6);
    }

    public boolean dcbeopfg() {
        return Util.ConvertFlag(this.data, this.dcborflg(), 128);
    }

    public int dcbdspla() {
        return Util.ConvertUnsignedBinary3(this.data, 9);
    }

    public long dcbfrtba() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public int dcbresca() {
        return Util.ConvertUnsignedBinary3(this.data, 13);
    }

    public int dcbrdlna() {
        return Util.ConvertUnsignedBinary3(this.data, 13);
    }

    public int dcborbyt() {
        return Util.ConvertUnsignedBinary1(this.data, 16);
    }

    public boolean dcborsyn() {
        return Util.ConvertFlag(this.data, this.dcborbyt(), 128);
    }

    public boolean dcboreof() {
        return Util.ConvertFlag(this.data, this.dcborbyt(), 64);
    }

    public boolean dcborbfp() {
        return Util.ConvertFlag(this.data, this.dcborbyt(), 32);
    }

    public boolean dcbdvor5() {
        return Util.ConvertEquateValue(this.data, this.dcbdevt(), 90);
    }

    public boolean dcbdvor7() {
        return Util.ConvertEquateValue(this.data, this.dcbdevt(), 91);
    }

    public boolean dcbdvor8() {
        return Util.ConvertEquateValue(this.data, this.dcbdevt(), 92);
    }

    public boolean dcbdvor9() {
        return Util.ConvertEquateValue(this.data, this.dcbdevt(), 87);
    }

    public int dcbeib() {
        return Util.ConvertUnsignedBinary1(this.data, 18);
    }

    public boolean dcbornrm() {
        return Util.ConvertFlag(this.data, this.dcbeib(), 64);
    }

    public boolean dcborrej() {
        return Util.ConvertFlag(this.data, this.dcbeib(), 32);
    }

    public boolean dcborerr() {
        return Util.ConvertFlag(this.data, this.dcbeib(), 16);
    }

    public boolean dcboreck() {
        return Util.ConvertFlag(this.data, this.dcbeib(), 8);
    }

    public boolean dcborwlr() {
        return Util.ConvertFlag(this.data, this.dcbeib(), 4);
    }

    public boolean dcborhpr() {
        return Util.ConvertFlag(this.data, this.dcbeib(), 2);
    }

    public boolean dcbordck() {
        return Util.ConvertFlag(this.data, this.dcbeib(), 1);
    }

    public String dcbssid() {
        return Util.ConvertEbcdic(this.data, 0, 8);
    }

    public long dcbqsmex() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public long dcbssad() {
        return Util.ConvertUnsignedBinary4(this.data, 4);
    }

    public long dcbimg() {
        return Util.ConvertUnsignedBinary4(this.data, 4);
    }

    public int dcbssada() {
        return Util.ConvertUnsignedBinary3(this.data, 5);
    }

    public long dcbimage() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public int dcbmrfg() {
        return Util.ConvertUnsignedBinary1(this.data, 8);
    }

    public int dcbimaga() {
        return Util.ConvertUnsignedBinary3(this.data, 9);
    }

    public long dcbecblt() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public long dcbhdr() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public int dcbmrind() {
        return Util.ConvertUnsignedBinary1(this.data, 12);
    }

    public boolean dcbmrscu() {
        return Util.ConvertFlag(this.data, this.dcbmrind(), 16);
    }

    public boolean dcbmrplo() {
        return Util.ConvertFlag(this.data, this.dcbmrind(), 8);
    }

    public boolean dcbmrpls() {
        return Util.ConvertFlag(this.data, this.dcbmrind(), 4);
    }

    public boolean dcbmrerp() {
        return Util.ConvertFlag(this.data, this.dcbmrind(), 2);
    }

    public boolean dcbmrers() {
        return Util.ConvertFlag(this.data, this.dcbmrind(), 1);
    }

    public int dcbecbla() {
        return Util.ConvertUnsignedBinary3(this.data, 13);
    }

    public int dcbmrflg() {
        return Util.ConvertUnsignedBinary1(this.data, 16);
    }

    public boolean dcbmrscc() {
        return Util.ConvertFlag(this.data, this.dcbmrflg(), 128);
    }

    public boolean dcbmrdbg() {
        return Util.ConvertFlag(this.data, this.dcbmrflg(), 64);
    }

    public boolean dcbmrdru() {
        return Util.ConvertFlag(this.data, this.dcbmrflg(), 32);
    }

    public boolean dcbmrdr() {
        return Util.ConvertFlag(this.data, this.dcbmrflg(), 16);
    }

    public boolean dcbmrdwt() {
        return Util.ConvertFlag(this.data, this.dcbmrflg(), 2);
    }

    public boolean dcbmrue() {
        return Util.ConvertFlag(this.data, this.dcbmrflg(), 1);
    }

    public boolean dcbdvmr() {
        return Util.ConvertEquateValue(this.data, this.dcbdevt(), 93);
    }

    public boolean dcbdvors() {
        return Util.ConvertEquateValue(this.data, this.dcbdevt(), 95);
    }

    public boolean dcbdvmrs() {
        return Util.ConvertEquateValue(this.data, this.dcbdevt(), 86);
    }

    public boolean dcbdvdri() {
        return Util.ConvertEquateValue(this.data, this.dcbdevt(), 89);
    }

    public int dcbappin() {
        return Util.ConvertUnsignedBinary1(this.data, 18);
    }

    public int dcbkeyle() {
        return Util.ConvertUnsignedBinary1(this.data, 16);
    }

    public int dcbdevt() {
        return Util.ConvertUnsignedBinary1(this.data, 17);
    }

    public boolean dcbdvtrm() {
        return Util.ConvertEquateValue(this.data, this.dcbdevt(), 79);
    }

    public int dcbrel() {
        return Util.ConvertUnsignedBinary3(this.data, 17);
    }

    public long dcbbufcb() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public int dcbbufno() {
        return Util.ConvertUnsignedBinary1(this.data, 20);
    }

    public int dcbbufca() {
        return Util.ConvertUnsignedBinary3(this.data, 21);
    }

    public int dcbbufl() {
        return Util.ConvertUnsignedBinary2(this.data, 24);
    }

    public int dcbdsorg() {
        return Util.ConvertUnsignedBinary2(this.data, 26);
    }

    public int dcbdsrg1() {
        return Util.ConvertUnsignedBinary1(this.data, 26);
    }

    public boolean dcbdsgis() {
        return Util.ConvertFlag(this.data, this.dcbdsorg(), 128, Field.dcbdsorg.length, 0);
    }

    public boolean dcbdsgps() {
        return Util.ConvertFlag(this.data, this.dcbdsorg(), 64, Field.dcbdsorg.length, 0);
    }

    public boolean dcbdsgda() {
        return Util.ConvertFlag(this.data, this.dcbdsorg(), 32, Field.dcbdsorg.length, 0);
    }

    public boolean dcbdsgcx() {
        return Util.ConvertFlag(this.data, this.dcbdsorg(), 16, Field.dcbdsorg.length, 0);
    }

    public boolean dcbdsgpo() {
        return Util.ConvertFlag(this.data, this.dcbdsorg(), 2, Field.dcbdsorg.length, 0);
    }

    public boolean dcbdsgu() {
        return Util.ConvertFlag(this.data, this.dcbdsorg(), 1, Field.dcbdsorg.length, 0);
    }

    public int dcbdsrg2() {
        return Util.ConvertUnsignedBinary1(this.data, 27);
    }

    public boolean dcbdsggs() {
        return Util.ConvertFlag(this.data, this.dcbdsorg(), 128, Field.dcbdsorg.length, 1);
    }

    public boolean dcbdsgtx() {
        return Util.ConvertFlag(this.data, this.dcbdsorg(), 64, Field.dcbdsorg.length, 1);
    }

    public boolean dcbdsgtq() {
        return Util.ConvertFlag(this.data, this.dcbdsorg(), 32, Field.dcbdsorg.length, 1);
    }

    public boolean dcbacbm() {
        return Util.ConvertFlag(this.data, this.dcbdsorg(), 8, Field.dcbdsorg.length, 1);
    }

    public boolean dcbdsgtr() {
        return Util.ConvertFlag(this.data, this.dcbdsorg(), 4, Field.dcbdsorg.length, 1);
    }

    public long dcbiobad() {
        return Util.ConvertUnsignedBinary4(this.data, 28);
    }

    public long dcbicqe() {
        return Util.ConvertUnsignedBinary4(this.data, 28);
    }

    public long dcbodeb() {
        return Util.ConvertUnsignedBinary4(this.data, 28);
    }

    public int dcblnp() {
        return Util.ConvertUnsignedBinary1(this.data, 28);
    }

    public int dcbqslm() {
        return Util.ConvertUnsignedBinary1(this.data, 28);
    }

    public boolean dcb1dvds() {
        return Util.ConvertFlag(this.data, this.dcbqslm(), 128);
    }

    public boolean dcbupdcm() {
        return Util.ConvertFlag(this.data, this.dcbqslm(), 64);
    }

    public boolean dcbupdt() {
        return Util.ConvertEquateValue(this.data, this.dcbqslm(), 32, 48);
    }

    public boolean dcbnupd() {
        return Util.ConvertEquateValue(this.data, this.dcbqslm(), 48, 48);
    }

    public boolean dcbsvdeb() {
        return Util.ConvertFlag(this.data, this.dcbqslm(), 16);
    }

    public int dcbiobaa() {
        return Util.ConvertUnsignedBinary3(this.data, 29);
    }

    public int dcbicqea() {
        return Util.ConvertUnsignedBinary3(this.data, 29);
    }

    public int dcbodeba() {
        return Util.ConvertUnsignedBinary3(this.data, 29);
    }

    public long dcbsvcxl() {
        return Util.ConvertUnsignedBinary4(this.data, 28);
    }

    public int dcbsvcxa() {
        return Util.ConvertUnsignedBinary3(this.data, 29);
    }

    public long dcbeodad() {
        return Util.ConvertUnsignedBinary4(this.data, 32);
    }

    public int dcbhiarc() {
        return Util.ConvertUnsignedBinary1(this.data, 32);
    }

    public int dcbbftek() {
        return Util.ConvertUnsignedBinary1(this.data, 32);
    }

    public int dcbbfaln() {
        return Util.ConvertUnsignedBinary1(this.data, 32);
    }

    public boolean dcbh1() {
        return Util.ConvertEquateValue(this.data, this.dcbbfaln(), 128);
    }

    public boolean dcbbft() {
        return Util.ConvertEquateValue(this.data, this.dcbbfaln(), 112);
    }

    public boolean dcbbfta() {
        return Util.ConvertEquateValue(this.data, this.dcbbfaln(), 96);
    }

    public boolean dcbbftr() {
        return Util.ConvertEquateValue(this.data, this.dcbbfaln(), 32);
    }

    public boolean dcbbfts() {
        return Util.ConvertEquateValue(this.data, this.dcbbfaln(), 64);
    }

    public boolean dcbbftkr() {
        return Util.ConvertEquateValue(this.data, this.dcbbfaln(), 32);
    }

    public boolean dcbbfte() {
        return Util.ConvertEquateValue(this.data, this.dcbbfaln(), 16);
    }

    public boolean dcbbftkd() {
        return Util.ConvertEquateValue(this.data, this.dcbbfaln(), 8);
    }

    public boolean dcbbftk() {
        return Util.ConvertEquateValue(this.data, this.dcbbfaln(), 8);
    }

    public boolean dcbbxlri() {
        return Util.ConvertEquateValue(this.data, this.dcbbfaln(), 104);
    }

    public boolean dcbh0() {
        return Util.ConvertEquateValue(this.data, this.dcbbfaln(), 4);
    }

    public boolean dcbbfa() {
        return Util.ConvertEquateValue(this.data, this.dcbbfaln(), 3);
    }

    public boolean dcbbfad() {
        return Util.ConvertEquateValue(this.data, this.dcbbfaln(), 2);
    }

    public boolean dcbbfaf1() {
        return Util.ConvertEquateValue(this.data, this.dcbbfaln(), 1);
    }

    public boolean dcbbfaf2() {
        return Util.ConvertEquateValue(this.data, this.dcbbfaln(), 3);
    }

    public int dcbeoda() {
        return Util.ConvertUnsignedBinary3(this.data, 33);
    }

    public long dcbexlst() {
        return Util.ConvertUnsignedBinary4(this.data, 36);
    }

    public int dcbrecfm() {
        return Util.ConvertUnsignedBinary1(this.data, 36);
    }

    public boolean dcbrecd() {
        return Util.ConvertFlag(this.data, this.dcbrecfm(), 32);
    }

    public boolean dcbrecf() {
        return Util.ConvertEquateValue(this.data, this.dcbrecfm(), 128, 192);
    }

    public boolean dcbrecv() {
        return Util.ConvertEquateValue(this.data, this.dcbrecfm(), 64, 192);
    }

    public boolean dcbrecu() {
        return Util.ConvertEquateValue(this.data, this.dcbrecfm(), 192, 192);
    }

    public boolean dcbrecto() {
        return Util.ConvertFlag(this.data, this.dcbrecfm(), 32);
    }

    public boolean dcbrecbr() {
        return Util.ConvertFlag(this.data, this.dcbrecfm(), 16);
    }

    public boolean dcbrecsb() {
        return Util.ConvertFlag(this.data, this.dcbrecfm(), 8);
    }

    public boolean dcbrecca() {
        return Util.ConvertEquateValue(this.data, this.dcbrecfm(), 4, 6);
    }

    public boolean dcbreccm() {
        return Util.ConvertEquateValue(this.data, this.dcbrecfm(), 2, 6);
    }

    public boolean dcbrecc() {
        return Util.ConvertEquateValue(this.data, this.dcbrecfm(), 0, 6);
    }

    public boolean dcbreckl() {
        return Util.ConvertFlag(this.data, this.dcbrecfm(), 1);
    }

    public int dcbexlsa() {
        return Util.ConvertUnsignedBinary3(this.data, 37);
    }

    public String dcbddnam() {
        return Util.ConvertEbcdic(this.data, 40, 8);
    }

    public int dcboflgs() {
        return Util.ConvertUnsignedBinary1(this.data, 48);
    }

    public boolean dcboflwr() {
        return Util.ConvertFlag(this.data, this.dcboflgs(), 128);
    }

    public boolean dcbofiod() {
        return Util.ConvertFlag(this.data, this.dcboflgs(), 128);
    }

    public boolean dcboflrb() {
        return Util.ConvertFlag(this.data, this.dcboflgs(), 64);
    }

    public boolean dcbofeov() {
        return Util.ConvertFlag(this.data, this.dcboflgs(), 32);
    }

    public boolean dcbofopn() {
        return Util.ConvertFlag(this.data, this.dcboflgs(), 16);
    }

    public boolean dcbofppc() {
        return Util.ConvertFlag(this.data, this.dcboflgs(), 8);
    }

    public boolean dcboftm() {
        return Util.ConvertFlag(this.data, this.dcboflgs(), 4);
    }

    public boolean dcbofuex() {
        return Util.ConvertFlag(this.data, this.dcboflgs(), 2);
    }

    public boolean dcbolock() {
        return Util.ConvertFlag(this.data, this.dcboflgs(), 2);
    }

    public boolean dcbofiof() {
        return Util.ConvertFlag(this.data, this.dcboflgs(), 1);
    }

    public boolean dcbobusy() {
        return Util.ConvertFlag(this.data, this.dcboflgs(), 1);
    }

    public int dcbiflg() {
        return Util.ConvertUnsignedBinary1(this.data, 49);
    }

    public boolean dcbifnep() {
        return Util.ConvertEquateValue(this.data, this.dcbiflg(), 0, 192);
    }

    public boolean dcbex() {
        return Util.ConvertEquateValue(this.data, this.dcbiflg(), 64, 192);
    }

    public boolean dcbifpec() {
        return Util.ConvertEquateValue(this.data, this.dcbiflg(), 192, 192);
    }

    public boolean dcbifc9() {
        return Util.ConvertFlag(this.data, this.dcbiflg(), 32);
    }

    public boolean dcbifc12() {
        return Util.ConvertFlag(this.data, this.dcbiflg(), 16);
    }

    public boolean dcbifer() {
        return Util.ConvertEquateValue(this.data, this.dcbiflg(), 0, 12);
    }

    public boolean dcbifne1() {
        return Util.ConvertEquateValue(this.data, this.dcbiflg(), 4, 12);
    }

    public boolean dcbiftim() {
        return Util.ConvertEquateValue(this.data, this.dcbiflg(), 4, 12);
    }

    public boolean dcbifne2() {
        return Util.ConvertEquateValue(this.data, this.dcbiflg(), 8, 12);
    }

    public boolean dcbifne3() {
        return Util.ConvertEquateValue(this.data, this.dcbiflg(), 12, 12);
    }

    public int dcbmacr() {
        return Util.ConvertUnsignedBinary2(this.data, 50);
    }

    public int dcbmacr1() {
        return Util.ConvertUnsignedBinary1(this.data, 50);
    }

    public boolean dcbmrecp() {
        return Util.ConvertFlag(this.data, this.dcbmacr1(), 128);
    }

    public boolean dcbmrfe() {
        return Util.ConvertFlag(this.data, this.dcbmacr1(), 64);
    }

    public boolean dcbmrget() {
        return Util.ConvertFlag(this.data, this.dcbmacr1(), 64);
    }

    public boolean dcbmrptq() {
        return Util.ConvertFlag(this.data, this.dcbmacr1(), 64);
    }

    public boolean dcbmrapg() {
        return Util.ConvertFlag(this.data, this.dcbmacr1(), 32);
    }

    public boolean dcbmrrd() {
        return Util.ConvertFlag(this.data, this.dcbmacr1(), 32);
    }

    public boolean dcbmrwrq() {
        return Util.ConvertFlag(this.data, this.dcbmacr1(), 32);
    }

    public boolean dcbmrci() {
        return Util.ConvertFlag(this.data, this.dcbmacr1(), 16);
    }

    public boolean dcbmrmvg() {
        return Util.ConvertFlag(this.data, this.dcbmacr1(), 16);
    }

    public boolean dcbmrrdk() {
        return Util.ConvertFlag(this.data, this.dcbmacr1(), 16);
    }

    public boolean dcbmrlcg() {
        return Util.ConvertFlag(this.data, this.dcbmacr1(), 8);
    }

    public boolean dcbmrrdi() {
        return Util.ConvertFlag(this.data, this.dcbmacr1(), 8);
    }

    public boolean dcbmrabc() {
        return Util.ConvertFlag(this.data, this.dcbmacr1(), 4);
    }

    public boolean dcbmrpt1() {
        return Util.ConvertFlag(this.data, this.dcbmacr1(), 4);
    }

    public boolean dcbmrsbg() {
        return Util.ConvertFlag(this.data, this.dcbmacr1(), 4);
    }

    public boolean dcbmrdbf() {
        return Util.ConvertFlag(this.data, this.dcbmacr1(), 4);
    }

    public boolean dcbpgfxa() {
        return Util.ConvertFlag(this.data, this.dcbmacr1(), 2);
    }

    public boolean dcbmrcrl() {
        return Util.ConvertFlag(this.data, this.dcbmacr1(), 2);
    }

    public boolean dcbmrchk() {
        return Util.ConvertFlag(this.data, this.dcbmacr1(), 2);
    }

    public boolean dcbmrrdx() {
        return Util.ConvertFlag(this.data, this.dcbmacr1(), 2);
    }

    public boolean dcbmrdmg() {
        return Util.ConvertFlag(this.data, this.dcbmacr1(), 1);
    }

    public boolean dcbmrck() {
        return Util.ConvertFlag(this.data, this.dcbmacr1(), 1);
    }

    public int dcbmacr2() {
        return Util.ConvertUnsignedBinary1(this.data, 51);
    }

    public boolean dcbmrstl() {
        return Util.ConvertFlag(this.data, this.dcbmacr2(), 128);
    }

    public boolean dcbmrput() {
        return Util.ConvertFlag(this.data, this.dcbmacr2(), 64);
    }

    public boolean dcbmrgtq() {
        return Util.ConvertFlag(this.data, this.dcbmacr2(), 64);
    }

    public boolean dcbmrwrt() {
        return Util.ConvertFlag(this.data, this.dcbmacr2(), 32);
    }

    public boolean dcbmrrdq() {
        return Util.ConvertFlag(this.data, this.dcbmacr2(), 32);
    }

    public boolean dcbmrmvp() {
        return Util.ConvertFlag(this.data, this.dcbmacr2(), 16);
    }

    public boolean dcbmrwrk() {
        return Util.ConvertFlag(this.data, this.dcbmacr2(), 16);
    }

    public boolean dcbmr5wd() {
        return Util.ConvertFlag(this.data, this.dcbmacr2(), 8);
    }

    public boolean dcbmrldm() {
        return Util.ConvertFlag(this.data, this.dcbmacr2(), 8);
    }

    public boolean dcbmrlcp() {
        return Util.ConvertFlag(this.data, this.dcbmacr2(), 8);
    }

    public boolean dcbmridw() {
        return Util.ConvertFlag(this.data, this.dcbmacr2(), 8);
    }

    public boolean dcbmr4wd() {
        return Util.ConvertFlag(this.data, this.dcbmacr2(), 4);
    }

    public boolean dcbmrpt2() {
        return Util.ConvertFlag(this.data, this.dcbmacr2(), 4);
    }

    public boolean dcbmrtmd() {
        return Util.ConvertFlag(this.data, this.dcbmacr2(), 4);
    }

    public boolean dcbmruip() {
        return Util.ConvertFlag(this.data, this.dcbmacr2(), 4);
    }

    public boolean dcbmr3wd() {
        return Util.ConvertFlag(this.data, this.dcbmacr2(), 2);
    }

    public boolean dcbmrctl() {
        return Util.ConvertFlag(this.data, this.dcbmacr2(), 2);
    }

    public boolean dcbmrstk() {
        return Util.ConvertFlag(this.data, this.dcbmacr2(), 2);
    }

    public boolean dcbmrawr() {
        return Util.ConvertFlag(this.data, this.dcbmacr2(), 2);
    }

    public boolean dcbmr1wd() {
        return Util.ConvertFlag(this.data, this.dcbmacr2(), 1);
    }

    public boolean dcbmrswa() {
        return Util.ConvertFlag(this.data, this.dcbmacr2(), 1);
    }

    public boolean dcbmrdmd() {
        return Util.ConvertFlag(this.data, this.dcbmacr2(), 1);
    }

    public boolean dcbmrsti() {
        return Util.ConvertFlag(this.data, this.dcbmacr2(), 1);
    }

    public int dcbtiot() {
        return Util.ConvertUnsignedBinary2(this.data, 40);
    }

    public int dcbmacrf() {
        return Util.ConvertUnsignedBinary2(this.data, 42);
    }

    public int dcbmacf1() {
        return Util.ConvertUnsignedBinary1(this.data, 42);
    }

    public int dcbmacf2() {
        return Util.ConvertUnsignedBinary1(this.data, 43);
    }

    public long dcbdebad() {
        return Util.ConvertUnsignedBinary4(this.data, 44);
    }

    public int dcbiflgs() {
        return Util.ConvertUnsignedBinary1(this.data, 44);
    }

    public boolean dcbifldt() {
        return Util.ConvertFlag(this.data, this.dcbiflgs(), 2);
    }

    public int dcbdeba() {
        return Util.ConvertUnsignedBinary3(this.data, 45);
    }

    public long dcbread() {
        return Util.ConvertUnsignedBinary4(this.data, 48);
    }

    public long dcbwrite() {
        return Util.ConvertUnsignedBinary4(this.data, 48);
    }

    public int dcboflg() {
        return Util.ConvertUnsignedBinary1(this.data, 48);
    }

    public int dcbreada() {
        return Util.ConvertUnsignedBinary3(this.data, 49);
    }

    public int dcbwrita() {
        return Util.ConvertUnsignedBinary3(this.data, 49);
    }

    public long dcbget() {
        return Util.ConvertUnsignedBinary4(this.data, 48);
    }

    public long dcbput() {
        return Util.ConvertUnsignedBinary4(this.data, 48);
    }

    public int dcboflg1() {
        return Util.ConvertUnsignedBinary1(this.data, 48);
    }

    public int dcbgeta() {
        return Util.ConvertUnsignedBinary3(this.data, 49);
    }

    public int dcbputa() {
        return Util.ConvertUnsignedBinary3(this.data, 49);
    }

    public long dcbcheck() {
        return Util.ConvertUnsignedBinary4(this.data, 52);
    }

    public int dcboptcd() {
        return Util.ConvertUnsignedBinary1(this.data, 52);
    }

    public boolean dcboptto() {
        return Util.ConvertFlag(this.data, this.dcboptcd(), 64);
    }

    public boolean dcbopte() {
        return Util.ConvertFlag(this.data, this.dcboptcd(), 32);
    }

    public boolean dcboptf() {
        return Util.ConvertFlag(this.data, this.dcboptcd(), 16);
    }

    public boolean dcbopta() {
        return Util.ConvertFlag(this.data, this.dcboptcd(), 8);
    }

    public boolean dcboptdb() {
        return Util.ConvertFlag(this.data, this.dcboptcd(), 4);
    }

    public boolean dcboptre() {
        return Util.ConvertFlag(this.data, this.dcboptcd(), 2);
    }

    public boolean dcboptrb() {
        return Util.ConvertFlag(this.data, this.dcboptcd(), 1);
    }

    public int dcbchcka() {
        return Util.ConvertUnsignedBinary3(this.data, 53);
    }

    public long dcbsynad() {
        return Util.ConvertUnsignedBinary4(this.data, 56);
    }

    public int dcbblksi() {
        return Util.ConvertUnsignedBinary2(this.data, 62);
    }

    public long dcbiobsq() {
        return Util.ConvertUnsignedBinary4(this.data, 64);
    }

    public long dcbsqnd() {
        return Util.ConvertUnsignedBinary4(this.data, 68);
    }

    public long dcbiobuq() {
        return Util.ConvertUnsignedBinary4(this.data, 72);
    }

    public long dcbuqnd() {
        return Util.ConvertUnsignedBinary4(this.data, 76);
    }

    public int dcblimct() {
        return Util.ConvertUnsignedBinary3(this.data, 81);
    }

    public long dcbxarg() {
        return Util.ConvertUnsignedBinary4(this.data, 84);
    }

    public int dcbxcnt() {
        return Util.ConvertUnsignedBinary1(this.data, 84);
    }

    public int dcbxarga() {
        return Util.ConvertUnsignedBinary3(this.data, 85);
    }

    public long dcbdrdx() {
        return Util.ConvertUnsignedBinary4(this.data, 88);
    }

    public int dcbmvxno() {
        return Util.ConvertUnsignedBinary1(this.data, 88);
    }

    public int dcbdrdxa() {
        return Util.ConvertUnsignedBinary3(this.data, 89);
    }

    public long dcbdfor() {
        return Util.ConvertUnsignedBinary4(this.data, 92);
    }

    public long dcbdfbk() {
        return Util.ConvertUnsignedBinary4(this.data, 96);
    }

    public long dcbdynb() {
        return Util.ConvertUnsignedBinary4(this.data, 100);
    }

    public boolean dcboptw() {
        return Util.ConvertFlag(this.data, this.dcboptcd(), 128);
    }

    public boolean dcboptu() {
        return Util.ConvertFlag(this.data, this.dcboptcd(), 64);
    }

    public boolean dcboptc() {
        return Util.ConvertFlag(this.data, this.dcboptcd(), 32);
    }

    public boolean dcbopth() {
        return Util.ConvertFlag(this.data, this.dcboptcd(), 16);
    }

    public boolean dcbopto() {
        return Util.ConvertFlag(this.data, this.dcboptcd(), 16);
    }

    public boolean dcbbckpt() {
        return Util.ConvertFlag(this.data, this.dcboptcd(), 16);
    }

    public boolean dcboptq() {
        return Util.ConvertFlag(this.data, this.dcboptcd(), 8);
    }

    public boolean dcboptz() {
        return Util.ConvertFlag(this.data, this.dcboptcd(), 4);
    }

    public boolean dcbsrchd() {
        return Util.ConvertFlag(this.data, this.dcboptcd(), 4);
    }

    public boolean dcboptt() {
        return Util.ConvertFlag(this.data, this.dcboptcd(), 2);
    }

    public boolean dcboptj() {
        return Util.ConvertFlag(this.data, this.dcboptcd(), 1);
    }

    public int dcbiobl() {
        return Util.ConvertUnsignedBinary1(this.data, 56);
    }

    public int dcbsyna() {
        return Util.ConvertUnsignedBinary3(this.data, 57);
    }

    public int dcbflag1() {
        return Util.ConvertUnsignedBinary1(this.data, 60);
    }

    public int dcbcind1() {
        return Util.ConvertUnsignedBinary1(this.data, 60);
    }

    public boolean dcbcntov() {
        return Util.ConvertFlag(this.data, this.dcbcind1(), 128);
    }

    public boolean dcbstqck() {
        return Util.ConvertFlag(this.data, this.dcbcind1(), 128);
    }

    public boolean dcbstfls() {
        return Util.ConvertFlag(this.data, this.dcbcind1(), 64);
    }

    public boolean dcbcnsrd() {
        return Util.ConvertFlag(this.data, this.dcbcind1(), 64);
    }

    public boolean dcbcnevb() {
        return Util.ConvertFlag(this.data, this.dcbcind1(), 32);
    }

    public boolean dcbcneva() {
        return Util.ConvertFlag(this.data, this.dcbcind1(), 16);
    }

    public boolean dcbcnci() {
        return Util.ConvertFlag(this.data, this.dcbcind1(), 8);
    }

    public boolean dcbcnbrm() {
        return Util.ConvertFlag(this.data, this.dcbcind1(), 4);
    }

    public boolean dcbcbndf() {
        return Util.ConvertFlag(this.data, this.dcbcind1(), 2);
    }

    public boolean dcbcnexb() {
        return Util.ConvertFlag(this.data, this.dcbcind1(), 1);
    }

    public boolean dcbcdwdo() {
        return Util.ConvertFlag(this.data, this.dcbcind1(), 1);
    }

    public int dcbcind2() {
        return Util.ConvertUnsignedBinary1(this.data, 61);
    }

    public boolean dcbcnsto() {
        return Util.ConvertFlag(this.data, this.dcbcind2(), 128);
    }

    public boolean dcbcnwr0() {
        return Util.ConvertFlag(this.data, this.dcbcind2(), 64);
    }

    public boolean dcbcnclo() {
        return Util.ConvertFlag(this.data, this.dcbcind2(), 32);
    }

    public boolean dcbcnioe() {
        return Util.ConvertFlag(this.data, this.dcbcind2(), 16);
    }

    public boolean dcbcnbfp() {
        return Util.ConvertFlag(this.data, this.dcbcind2(), 8);
    }

    public boolean dcbcnchs() {
        return Util.ConvertFlag(this.data, this.dcbcind2(), 4);
    }

    public boolean dcbcnfeo() {
        return Util.ConvertFlag(this.data, this.dcbcind2(), 2);
    }

    public boolean dcbcnqsm() {
        return Util.ConvertFlag(this.data, this.dcbcind2(), 1);
    }

    public int dcbwcpo() {
        return Util.ConvertUnsignedBinary1(this.data, 64);
    }

    public int dcbwcpl() {
        return Util.ConvertUnsignedBinary1(this.data, 65);
    }

    public int dcboffsr() {
        return Util.ConvertUnsignedBinary1(this.data, 66);
    }

    public int dcboffsw() {
        return Util.ConvertUnsignedBinary1(this.data, 67);
    }

    public long dcbioba() {
        return Util.ConvertUnsignedBinary4(this.data, 68);
    }

    public int dcbiobb() {
        return Util.ConvertUnsignedBinary3(this.data, 69);
    }

    public long dcbcicb() {
        return Util.ConvertUnsignedBinary4(this.data, 68);
    }

    public int dcbcicba() {
        return Util.ConvertUnsignedBinary3(this.data, 69);
    }

    public int dcbdirct() {
        return Util.ConvertUnsignedBinary2(this.data, 80);
    }

    public int dcbqsws() {
        return Util.ConvertUnsignedBinary1(this.data, 80);
    }

    public boolean dcbpopen() {
        return Util.ConvertFlag(this.data, this.dcbqsws(), 4);
    }

    public int dcbusasi() {
        return Util.ConvertUnsignedBinary1(this.data, 80);
    }

    public boolean dcbblbp() {
        return Util.ConvertFlag(this.data, this.dcbusasi(), 64);
    }

    public boolean dcbqadf1() {
        return Util.ConvertFlag(this.data, this.dcbusasi(), 32);
    }

    public boolean dcbqadf2() {
        return Util.ConvertFlag(this.data, this.dcbusasi(), 16);
    }

    public boolean dcbqadf3() {
        return Util.ConvertFlag(this.data, this.dcbusasi(), 8);
    }

    public boolean dcb3525a() {
        return Util.ConvertFlag(this.data, this.dcbusasi(), 2);
    }

    public boolean dcbqstru() {
        return Util.ConvertFlag(this.data, this.dcbusasi(), 1);
    }

    public int dcbbufof() {
        return Util.ConvertUnsignedBinary1(this.data, 81);
    }

    public int dcbdircq() {
        return Util.ConvertUnsignedBinary1(this.data, 81);
    }

    public long dcbeobr() {
        return Util.ConvertUnsignedBinary4(this.data, 72);
    }

    public int dcbncp() {
        return Util.ConvertUnsignedBinary1(this.data, 72);
    }

    public int dcbeobra() {
        return Util.ConvertUnsignedBinary3(this.data, 73);
    }

    public long dcbeobw() {
        return Util.ConvertUnsignedBinary4(this.data, 76);
    }

    public int dcblrecl() {
        return Util.ConvertUnsignedBinary2(this.data, 82);
    }

    public long dcbcntrl() {
        return Util.ConvertUnsignedBinary4(this.data, 84);
    }

    public long dcbnote() {
        return Util.ConvertUnsignedBinary4(this.data, 84);
    }

    public long dcbpoint() {
        return Util.ConvertUnsignedBinary4(this.data, 84);
    }

    public long dcbgerr() {
        return Util.ConvertUnsignedBinary4(this.data, 52);
    }

    public long dcbperr() {
        return Util.ConvertUnsignedBinary4(this.data, 52);
    }

    public int dcbgerra() {
        return Util.ConvertUnsignedBinary3(this.data, 53);
    }

    public int dcbperra() {
        return Util.ConvertUnsignedBinary3(this.data, 53);
    }

    public long dcblccw() {
        return Util.ConvertUnsignedBinary4(this.data, 72);
    }

    public long dcbeobad() {
        return Util.ConvertUnsignedBinary4(this.data, 72);
    }

    public long dcbcccw() {
        return Util.ConvertUnsignedBinary4(this.data, 76);
    }

    public long dcbrecad() {
        return Util.ConvertUnsignedBinary4(this.data, 76);
    }

    public int dcbreca() {
        return Util.ConvertUnsignedBinary3(this.data, 77);
    }

    public int dcberopt() {
        return Util.ConvertUnsignedBinary1(this.data, 84);
    }

    public boolean dcberacc() {
        return Util.ConvertFlag(this.data, this.dcberopt(), 128);
    }

    public boolean dcberskp() {
        return Util.ConvertFlag(this.data, this.dcberopt(), 64);
    }

    public boolean dcberabe() {
        return Util.ConvertFlag(this.data, this.dcberopt(), 32);
    }

    public boolean dcberbam() {
        return Util.ConvertFlag(this.data, this.dcberopt(), 1);
    }

    public int dcbxlrec() {
        return Util.ConvertUnsignedBinary3(this.data, 85);
    }

    public int dcbprecl() {
        return Util.ConvertUnsignedBinary2(this.data, 90);
    }

    public long dcbeob() {
        return Util.ConvertUnsignedBinary4(this.data, 92);
    }

    public static Dcb create(byte[] Data2, int offset, int length) {
        return new Dcb(Data2, offset, length);
    }

    static enum Field {
        dcbdcbe(0, 4),
        dcbrelad(0, 4),
        dcbkeycn(4, 1),
        dcbfdad(5, 4),
        dcbdvtba(13, 3),
        dcbtrbal(18, 2),
        dcbblkct(12, 4),
        dcbtrtch(16, 1),
        dcbden(18, 1),
        dcblctbl(8, 4),
        dcbcode(16, 1),
        dcbptflg(19, 1),
        dcbprtsp(16, 1),
        dcbprtov(18, 1),
        dcbprbyt(19, 1),
        dcbmode(16, 1),
        dcbstack(16, 1),
        dcbfunc(19, 1),
        dcbwtoia(1, 3),
        dcberrca(5, 3),
        dcblnnum(4, 1),
        dcblfmat(5, 1),
        dcborflg(6, 1),
        dcbdspla(9, 3),
        dcbfrtba(12, 4),
        dcbresca(13, 3),
        dcbrdlna(13, 3),
        dcborbyt(16, 1),
        dcbeib(18, 1),
        dcbssid(0, 8),
        dcbqsmex(0, 4),
        dcbssad(4, 4),
        dcbimg(4, 4),
        dcbssada(5, 3),
        dcbimage(8, 4),
        dcbmrfg(8, 1),
        dcbimaga(9, 3),
        dcbecblt(12, 4),
        dcbhdr(12, 4),
        dcbmrind(12, 1),
        dcbecbla(13, 3),
        dcbmrflg(16, 1),
        dcbappin(18, 1),
        dcbkeyle(16, 1),
        dcbdevt(17, 1),
        dcbrel(17, 3),
        dcbbufcb(20, 4),
        dcbbufno(20, 1),
        dcbbufca(21, 3),
        dcbbufl(24, 2),
        dcbdsorg(26, 2),
        dcbdsrg1(26, 1),
        dcbdsrg2(27, 1),
        dcbiobad(28, 4),
        dcbicqe(28, 4),
        dcbodeb(28, 4),
        dcblnp(28, 1),
        dcbqslm(28, 1),
        dcbiobaa(29, 3),
        dcbicqea(29, 3),
        dcbodeba(29, 3),
        dcbsvcxl(28, 4),
        dcbsvcxa(29, 3),
        dcbeodad(32, 4),
        dcbhiarc(32, 1),
        dcbbftek(32, 1),
        dcbbfaln(32, 1),
        dcbeoda(33, 3),
        dcbexlst(36, 4),
        dcbrecfm(36, 1),
        dcbexlsa(37, 3),
        dcbddnam(40, 8),
        dcboflgs(48, 1),
        dcbiflg(49, 1),
        dcbmacr(50, 2),
        dcbmacr1(50, 1),
        dcbmacr2(51, 1),
        dcbtiot(40, 2),
        dcbmacrf(42, 2),
        dcbmacf1(42, 1),
        dcbmacf2(43, 1),
        dcbdebad(44, 4),
        dcbiflgs(44, 1),
        dcbdeba(45, 3),
        dcbread(48, 4),
        dcbwrite(48, 4),
        dcboflg(48, 1),
        dcbreada(49, 3),
        dcbwrita(49, 3),
        dcbget(48, 4),
        dcbput(48, 4),
        dcboflg1(48, 1),
        dcbgeta(49, 3),
        dcbputa(49, 3),
        dcbcheck(52, 4),
        dcboptcd(52, 1),
        dcbchcka(53, 3),
        dcbsynad(56, 4),
        dcbblksi(62, 2),
        dcbiobsq(64, 4),
        dcbsqnd(68, 4),
        dcbiobuq(72, 4),
        dcbuqnd(76, 4),
        dcblimct(81, 3),
        dcbxarg(84, 4),
        dcbxcnt(84, 1),
        dcbxarga(85, 3),
        dcbdrdx(88, 4),
        dcbmvxno(88, 1),
        dcbdrdxa(89, 3),
        dcbdfor(92, 4),
        dcbdfbk(96, 4),
        dcbdynb(100, 4),
        dcbiobl(56, 1),
        dcbsyna(57, 3),
        dcbflag1(60, 1),
        dcbcind1(60, 1),
        dcbcind2(61, 1),
        dcbwcpo(64, 1),
        dcbwcpl(65, 1),
        dcboffsr(66, 1),
        dcboffsw(67, 1),
        dcbioba(68, 4),
        dcbiobb(69, 3),
        dcbcicb(68, 4),
        dcbcicba(69, 3),
        dcbdirct(80, 2),
        dcbqsws(80, 1),
        dcbusasi(80, 1),
        dcbbufof(81, 1),
        dcbdircq(81, 1),
        dcbeobr(72, 4),
        dcbncp(72, 1),
        dcbeobra(73, 3),
        dcbeobw(76, 4),
        dcblrecl(82, 2),
        dcbcntrl(84, 4),
        dcbnote(84, 4),
        dcbpoint(84, 4),
        dcbgerr(52, 4),
        dcbperr(52, 4),
        dcbgerra(53, 3),
        dcbperra(53, 3),
        dcblccw(72, 4),
        dcbeobad(72, 4),
        dcbcccw(76, 4),
        dcbrecad(76, 4),
        dcbreca(77, 3),
        dcberopt(84, 1),
        dcbxlrec(85, 3),
        dcbprecl(90, 2),
        dcbeob(92, 4);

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

