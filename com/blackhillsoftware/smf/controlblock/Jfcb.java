/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.controlblock;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.dataset.Disp;
import com.blackhillsoftware.smf.dataset.Dsorg;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public final class Jfcb
extends SmfData {
    private static final byte[] vtocAsDsn = new byte[44];
    public static final int JFCCAT = 128;
    public static final int JFCVSL = 64;
    public static final int JFCSDS = 32;
    public static final int JFCTTR = 16;
    public static final int JFCNWRIT = 8;
    public static final int JFCNDSCB = 4;
    public static final int JFCNDCB = 2;
    public static final int JFCPAT = 1;
    public static final int JFCTRKNO = 240;
    public static final int JFCNOREC = 0;
    public static final int JFC18TRK = 16;
    public static final int JFC36TRK = 32;
    public static final int JFC128TK = 48;
    public static final int JFC256TK = 64;
    public static final int JFC384TK = 80;
    public static final int JFCEFMT1 = 96;
    public static final int JFCEFMT2 = 112;
    public static final int JFCEEFM2 = 128;
    public static final int JFCEFMT3 = 144;
    public static final int JFCEEFM3 = 160;
    public static final int JFCEFMT4 = 176;
    public static final int JFCEEFM4 = 192;
    public static final int JFCMEDIA = 15;
    public static final int JFCNOMED = 0;
    public static final int JFCBMED1 = 1;
    public static final int JFCBMED2 = 2;
    public static final int JFCBMED3 = 3;
    public static final int JFCBMED4 = 4;
    public static final int JFCBMED5 = 5;
    public static final int JFCBMED6 = 6;
    public static final int JFCBMED7 = 7;
    public static final int JFCBMED8 = 8;
    public static final int JFCBMED9 = 9;
    public static final int JFCBME10 = 10;
    public static final int JFCBME11 = 11;
    public static final int JFCBME12 = 12;
    public static final int JFCBME13 = 13;
    public static final int JFCOMPTY = 240;
    public static final int JFCCMPNS = 0;
    public static final int JFCNOCMP = 16;
    public static final int JFCBIDRC = 32;
    public static final int JFCBCMPY = 32;
    public static final int JFCSPECL = 15;
    public static final int JFCNOSPC = 0;
    public static final int JFCRDCOM = 1;
    public static final int JFCDSEQN = 128;
    public static final int JFCBAL = 64;
    public static final int JFCBLTM = 32;
    public static final int JFCBLP = 16;
    public static final int JFCSUL = 10;
    public static final int JFCNSL = 4;
    public static final int JFCSL = 2;
    public static final int JFCNL = 1;
    public static final int JFCBFOFL = 128;
    public static final int JFCFNCBI = 128;
    public static final int JFCFNCBR = 64;
    public static final int JFCFNCBP = 32;
    public static final int JFCFNCBW = 16;
    public static final int JFCFNCBD = 8;
    public static final int JFCFNCBX = 4;
    public static final int JFCFNCBT = 2;
    public static final int JFCBMODJ = 128;
    public static final int JFCSTAND = 128;
    public static final int JFCSLCRE = 64;
    public static final int JFCSLDES = 32;
    public static final int JFCDUAL = 16;
    public static final int JFCOPEN = 15;
    public static final int JFCSNSVL = 8;
    public static final int JFCBPWBP = 1;
    public static final int JFCINOP = 128;
    public static final int JFCOUTOP = 64;
    public static final int JFCDEFER = 32;
    public static final int JFCNRPS = 32;
    public static final int JFCMODNW = 16;
    public static final int JFCSDRPS = 8;
    public static final int JFCTRACE = 4;
    public static final int JFCBBUFF = 2;
    public static final int JFCRCTLG = 1;
    public static final int JFCRLSE = 192;
    public static final int JFCLOC = 48;
    public static final int JFCADDED = 12;
    public static final int JFCGDG = 2;
    public static final int JFCPDS = 1;
    public static final int JFCDISP = 192;
    public static final int JFCNEW = 192;
    public static final int JFCMOD = 128;
    public static final int JFCOLD = 64;
    public static final int JFCBRWPW = 48;
    public static final int JFCSECUR = 16;
    public static final int JFCSHARE = 8;
    public static final int JFCENT = 4;
    public static final int JFCREQ = 2;
    public static final int JFCTEMP = 1;
    public static final int JFCDWORD = 2;
    public static final int JFCFWORD = 1;
    public static final int JFCSIM = 64;
    public static final int JFCBBFTA = 96;
    public static final int JFCBBFTR = 32;
    public static final int JFCEXC = 16;
    public static final int JFCDYN = 8;
    public static final int JFCACC = 128;
    public static final int JFCSKP = 64;
    public static final int JFCABN = 32;
    public static final int JFCTOPT = 16;
    public static final int JFCEVEN = 35;
    public static final int JFCTRAN = 59;
    public static final int JFCCONV = 19;
    public static final int JFCTREV = 43;
    public static final int JFCCOMP = 8;
    public static final int JFCNCOMP = 4;
    public static final int JFC1TRAK = 66;
    public static final int JFC2TRAK = 130;
    public static final int JFC4TRAK = 194;
    public static final int JFCBIN = 128;
    public static final int JFCEBCD = 64;
    public static final int JFCMODEO = 32;
    public static final int JFCMODER = 16;
    public static final int JFCTWO = 2;
    public static final int JFCONE = 1;
    public static final int JFCSPTHR = 25;
    public static final int JFCSPTWO = 17;
    public static final int JFCSPONE = 9;
    public static final int JFCSPNO = 1;
    public static final int JFC200 = 3;
    public static final int JFC556 = 67;
    public static final int JFC800 = 131;
    public static final int JFC1600 = 195;
    public static final int JFC6250 = 211;
    public static final int JFCORGIS = 128;
    public static final int JFCORGPS = 64;
    public static final int JFCORGDA = 32;
    public static final int JFCORGCX = 16;
    public static final int JFCORGCQ = 8;
    public static final int JFCORGMQ = 4;
    public static final int JFCORGPO = 2;
    public static final int JFCORGU = 1;
    public static final int JFCORGGS = 128;
    public static final int JFCORGTX = 64;
    public static final int JFCORGTQ = 32;
    public static final int JFCRCFM = 224;
    public static final int JFCFMREC = 192;
    public static final int JFCUND = 192;
    public static final int JFCFIX = 128;
    public static final int JFCVAR = 64;
    public static final int JFCVARD = 32;
    public static final int JFCRFO = 32;
    public static final int JFCRFB = 16;
    public static final int JFCRFS = 8;
    public static final int JFCCHAR = 6;
    public static final int JFCASA = 4;
    public static final int JFCMAC = 2;
    public static final int JFCNOCC = 0;
    public static final int JFCWVCSP = 128;
    public static final int JFCALLOW = 64;
    public static final int JFCPCIBT = 32;
    public static final int JFCBCKPT = 16;
    public static final int JFCPCIX1 = 128;
    public static final int JFCPCIX2 = 64;
    public static final int JFCPCIA1 = 32;
    public static final int JFCPCIA2 = 16;
    public static final int JFCPCIN1 = 8;
    public static final int JFCPCIN2 = 4;
    public static final int JFCPCIR1 = 2;
    public static final int JFCPCIR2 = 1;
    public static final int JFCBEXTP = 128;
    public static final int JFCFOLD = 64;
    private transient List<String> jfcbvols = null;
    public static final int JFCBSPAC = 192;
    public static final int JFCBCYL = 192;
    public static final int JFCBTRK = 128;
    public static final int JFCBAVR = 64;
    public static final int JFCBLKSZ = 16;
    public static final int JFCONTIG = 8;
    public static final int JFCMIXG = 4;
    public static final int JFCALX = 2;
    public static final int JFCROUND = 1;
    public static final int JFCBABS = 0;
    public static final int JFCBLSR = 128;
    public static final int JFCTOPEN = 64;
    public static final int JFCBADSP = 32;
    public static final int JFCBPROT = 16;
    public static final int JFCBCEOV = 8;
    public static final int JFCVRDS = 4;
    public static final int JFCBCKDS = 2;
    public static final int JFCBUAFF = 1;
    public static final int JFCDQDSP = 128;
    public static final int JFCBEXP = 64;
    public static final int JFCBBFTK = 32;
    public static final int JFCPOSID = 16;
    public static final int JFCTEMPS = 8;
    public static final int JFCBDDTK = 4;
    public static final int JFCULEOV = 2;
    public static final int JFCVLDQ1 = 128;
    public static final int JFCVLDQ2 = 64;
    public static final int JFCVLDQ3 = 32;
    public static final int JFCVLDQ4 = 16;
    public static final int JFCVLDQ5 = 8;
    public static final int JFCBLGTH = 176;

    private Jfcb(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public String jfcbqnam() {
        return Util.ConvertEbcdic(this.data, 0, 8);
    }

    public String jfcbdsnm() {
        if (Arrays.equals(vtocAsDsn, Arrays.copyOfRange(this.data, 0, 44))) {
            return "*VTOC*";
        }
        return Util.ConvertEbcdic(this.data, 0, 44);
    }

    public String jfcipltx() {
        return Util.ConvertEbcdic(this.data, 44, 7);
    }

    public String jfcblsrd() {
        return Util.ConvertEbcdic(this.data, 44, 8);
    }

    public String jfcbelnm() {
        return Util.ConvertEbcdic(this.data, 44, 8);
    }

    public int jfcbtsdm() {
        return Util.ConvertUnsignedBinary1(this.data, 52);
    }

    public boolean jfccat() {
        return Util.ConvertFlag(this.data, this.jfcbtsdm(), 128);
    }

    public boolean jfcvsl() {
        return Util.ConvertFlag(this.data, this.jfcbtsdm(), 64);
    }

    public boolean jfcsds() {
        return Util.ConvertFlag(this.data, this.jfcbtsdm(), 32);
    }

    public boolean jfcttr() {
        return Util.ConvertFlag(this.data, this.jfcbtsdm(), 16);
    }

    public boolean jfcnwrit() {
        return Util.ConvertFlag(this.data, this.jfcbtsdm(), 8);
    }

    public boolean jfcndscb() {
        return Util.ConvertFlag(this.data, this.jfcbtsdm(), 4);
    }

    public boolean jfcndcb() {
        return Util.ConvertFlag(this.data, this.jfcbtsdm(), 2);
    }

    public boolean jfcpat() {
        return Util.ConvertFlag(this.data, this.jfcbtsdm(), 1);
    }

    public int jfcbdscb() {
        return Util.ConvertUnsignedBinary3(this.data, 53);
    }

    public String jfcfcbid() {
        return Util.ConvertEbcdic(this.data, 56, 4);
    }

    public String jfcbfrid() {
        return Util.ConvertEbcdic(this.data, 56, 4);
    }

    public long jfcrbido() {
        return Util.ConvertUnsignedBinary4(this.data, 56);
    }

    public int jfcamcro() {
        return Util.ConvertUnsignedBinary2(this.data, 56);
    }

    public int jfcamstr() {
        return Util.ConvertUnsignedBinary2(this.data, 58);
    }

    public int jfcbadbf() {
        return Util.ConvertUnsignedBinary2(this.data, 60);
    }

    public int jfcnlrec() {
        return Util.ConvertUnsignedBinary2(this.data, 62);
    }

    public int jfcbtdsi() {
        return Util.ConvertUnsignedBinary2(this.data, 64);
    }

    public int jfctdsi1() {
        return Util.ConvertUnsignedBinary1(this.data, 64);
    }

    public boolean jfcnorec() {
        return Util.ConvertEquateValue(this.data, this.jfctdsi1(), 0, 240);
    }

    public boolean jfc18trk() {
        return Util.ConvertEquateValue(this.data, this.jfctdsi1(), 16, 240);
    }

    public boolean jfc36trk() {
        return Util.ConvertEquateValue(this.data, this.jfctdsi1(), 32, 240);
    }

    public boolean jfc128tk() {
        return Util.ConvertEquateValue(this.data, this.jfctdsi1(), 48, 240);
    }

    public boolean jfc256tk() {
        return Util.ConvertEquateValue(this.data, this.jfctdsi1(), 64, 240);
    }

    public boolean jfc384tk() {
        return Util.ConvertEquateValue(this.data, this.jfctdsi1(), 80, 240);
    }

    public boolean jfcefmt1() {
        return Util.ConvertEquateValue(this.data, this.jfctdsi1(), 96, 240);
    }

    public boolean jfcefmt2() {
        return Util.ConvertEquateValue(this.data, this.jfctdsi1(), 112, 240);
    }

    public boolean jfceefm2() {
        return Util.ConvertEquateValue(this.data, this.jfctdsi1(), 128, 240);
    }

    public boolean jfcefmt3() {
        return Util.ConvertEquateValue(this.data, this.jfctdsi1(), 144, 240);
    }

    public boolean jfceefm3() {
        return Util.ConvertEquateValue(this.data, this.jfctdsi1(), 160, 240);
    }

    public boolean jfcefmt4() {
        return Util.ConvertEquateValue(this.data, this.jfctdsi1(), 176, 240);
    }

    public boolean jfceefm4() {
        return Util.ConvertEquateValue(this.data, this.jfctdsi1(), 192, 240);
    }

    public boolean jfcnomed() {
        return Util.ConvertEquateValue(this.data, this.jfctdsi1(), 0, 15);
    }

    public boolean jfcbmed1() {
        return Util.ConvertEquateValue(this.data, this.jfctdsi1(), 1, 15);
    }

    public boolean jfcbmed2() {
        return Util.ConvertEquateValue(this.data, this.jfctdsi1(), 2, 15);
    }

    public boolean jfcbmed3() {
        return Util.ConvertEquateValue(this.data, this.jfctdsi1(), 3, 15);
    }

    public boolean jfcbmed4() {
        return Util.ConvertEquateValue(this.data, this.jfctdsi1(), 4, 15);
    }

    public boolean jfcbmed5() {
        return Util.ConvertEquateValue(this.data, this.jfctdsi1(), 5, 15);
    }

    public boolean jfcbmed6() {
        return Util.ConvertEquateValue(this.data, this.jfctdsi1(), 6, 15);
    }

    public boolean jfcbmed7() {
        return Util.ConvertEquateValue(this.data, this.jfctdsi1(), 7, 15);
    }

    public boolean jfcbmed8() {
        return Util.ConvertEquateValue(this.data, this.jfctdsi1(), 8, 15);
    }

    public boolean jfcbmed9() {
        return Util.ConvertEquateValue(this.data, this.jfctdsi1(), 9, 15);
    }

    public boolean jfcbme10() {
        return Util.ConvertEquateValue(this.data, this.jfctdsi1(), 10, 15);
    }

    public boolean jfcbme11() {
        return Util.ConvertEquateValue(this.data, this.jfctdsi1(), 11, 15);
    }

    public boolean jfcbme12() {
        return Util.ConvertEquateValue(this.data, this.jfctdsi1(), 12, 15);
    }

    public boolean jfcbme13() {
        return Util.ConvertEquateValue(this.data, this.jfctdsi1(), 13, 15);
    }

    public int jfctdsi2() {
        return Util.ConvertUnsignedBinary1(this.data, 65);
    }

    public boolean jfccmpns() {
        return Util.ConvertEquateValue(this.data, this.jfctdsi2(), 0, 240);
    }

    public boolean jfcnocmp() {
        return Util.ConvertEquateValue(this.data, this.jfctdsi2(), 16, 240);
    }

    public boolean jfcbidrc() {
        return Util.ConvertEquateValue(this.data, this.jfctdsi2(), 32, 240);
    }

    public boolean jfcbcmpy() {
        return Util.ConvertEquateValue(this.data, this.jfctdsi2(), 32, 240);
    }

    public boolean jfcnospc() {
        return Util.ConvertEquateValue(this.data, this.jfctdsi2(), 0, 15);
    }

    public boolean jfcrdcom() {
        return Util.ConvertEquateValue(this.data, this.jfctdsi2(), 1, 15);
    }

    public int jfcbltyp() {
        return Util.ConvertUnsignedBinary1(this.data, 66);
    }

    public boolean jfcdseqn() {
        return Util.ConvertEquateValue(this.data, this.jfcbltyp(), 128);
    }

    public boolean jfcbal() {
        return Util.ConvertEquateValue(this.data, this.jfcbltyp(), 64);
    }

    public boolean jfcbltm() {
        return Util.ConvertEquateValue(this.data, this.jfcbltyp(), 32);
    }

    public boolean jfcblp() {
        return Util.ConvertEquateValue(this.data, this.jfcbltyp(), 16);
    }

    public boolean jfcsul() {
        return Util.ConvertEquateValue(this.data, this.jfcbltyp(), 10);
    }

    public boolean jfcnsl() {
        return Util.ConvertEquateValue(this.data, this.jfcbltyp(), 4);
    }

    public boolean jfcsl() {
        return Util.ConvertEquateValue(this.data, this.jfcbltyp(), 2);
    }

    public boolean jfcnl() {
        return Util.ConvertEquateValue(this.data, this.jfcbltyp(), 1);
    }

    public int jfcbottr() {
        return Util.ConvertUnsignedBinary3(this.data, 67);
    }

    public int jfcbufof() {
        return Util.ConvertUnsignedBinary1(this.data, 67);
    }

    public boolean jfcbfofl() {
        return Util.ConvertFlag(this.data, this.jfcbufof(), 128);
    }

    public int jfcfunc() {
        return Util.ConvertUnsignedBinary1(this.data, 68);
    }

    public boolean jfcfncbi() {
        return Util.ConvertFlag(this.data, this.jfcfunc(), 128);
    }

    public boolean jfcfncbr() {
        return Util.ConvertFlag(this.data, this.jfcfunc(), 64);
    }

    public boolean jfcfncbp() {
        return Util.ConvertFlag(this.data, this.jfcfunc(), 32);
    }

    public boolean jfcfncbw() {
        return Util.ConvertFlag(this.data, this.jfcfunc(), 16);
    }

    public boolean jfcfncbd() {
        return Util.ConvertFlag(this.data, this.jfcfunc(), 8);
    }

    public boolean jfcfncbx() {
        return Util.ConvertFlag(this.data, this.jfcfunc(), 4);
    }

    public boolean jfcfncbt() {
        return Util.ConvertFlag(this.data, this.jfcfunc(), 2);
    }

    public int jfcbflsq() {
        return Util.ConvertUnsignedBinary2(this.data, 68);
    }

    public int jfcbvlsq() {
        return Util.ConvertUnsignedBinary2(this.data, 70);
    }

    public long jfcbmask() {
        return Util.ConvertUnsignedBinary8(this.data, 72);
    }

    public BigInteger jfcbmaskAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 72);
    }

    public long jfcbops1() {
        return Util.ConvertUnsignedBinary5(this.data, 72);
    }

    public int jfcbmsk1() {
        return Util.ConvertUnsignedBinary1(this.data, 72);
    }

    public int jfcbmsk2() {
        return Util.ConvertUnsignedBinary1(this.data, 73);
    }

    public int jfcbmsk3() {
        return Util.ConvertUnsignedBinary1(this.data, 74);
    }

    public int jfcbmsk4() {
        return Util.ConvertUnsignedBinary1(this.data, 75);
    }

    public int jfcbmsk5() {
        return Util.ConvertUnsignedBinary1(this.data, 76);
    }

    public int jfcbflg1() {
        return Util.ConvertUnsignedBinary1(this.data, 77);
    }

    public boolean jfcstand() {
        return Util.ConvertFlag(this.data, this.jfcbflg1(), 128);
    }

    public boolean jfcslcre() {
        return Util.ConvertFlag(this.data, this.jfcbflg1(), 64);
    }

    public boolean jfcsldes() {
        return Util.ConvertFlag(this.data, this.jfcbflg1(), 32);
    }

    public boolean jfcdual() {
        return Util.ConvertFlag(this.data, this.jfcbflg1(), 16);
    }

    public boolean jfcsnsvl() {
        return Util.ConvertFlag(this.data, this.jfcbflg1(), 8);
    }

    public boolean jfcbpwbp() {
        return Util.ConvertFlag(this.data, this.jfcbflg1(), 1);
    }

    public int jfcbflg2() {
        return Util.ConvertUnsignedBinary1(this.data, 78);
    }

    public boolean jfcinop() {
        return Util.ConvertFlag(this.data, this.jfcbflg2(), 128);
    }

    public boolean jfcoutop() {
        return Util.ConvertFlag(this.data, this.jfcbflg2(), 64);
    }

    public boolean jfcdefer() {
        return Util.ConvertFlag(this.data, this.jfcbflg2(), 32);
    }

    public boolean jfcnrps() {
        return Util.ConvertFlag(this.data, this.jfcbflg2(), 32);
    }

    public boolean jfcmodnw() {
        return Util.ConvertFlag(this.data, this.jfcbflg2(), 16);
    }

    public boolean jfcsdrps() {
        return Util.ConvertFlag(this.data, this.jfcbflg2(), 8);
    }

    public boolean jfctrace() {
        return Util.ConvertFlag(this.data, this.jfcbflg2(), 4);
    }

    public boolean jfcbbuff() {
        return Util.ConvertFlag(this.data, this.jfcbflg2(), 2);
    }

    public boolean jfcrctlg() {
        return Util.ConvertFlag(this.data, this.jfcbflg2(), 1);
    }

    public int jfcbops2() {
        return Util.ConvertUnsignedBinary1(this.data, 79);
    }

    public LocalDate jfcbcrdt() {
        return Util.Binary3_YYDDDD_Date(this.data, 80);
    }

    public int jfcbcrdtRawValue() {
        return Util.ConvertUnsignedBinary3(this.data, 80);
    }

    public LocalDate jfcbxpdt() {
        return Util.Binary3_YYDDDD_Date(this.data, 83);
    }

    public int jfcbxpdtRawValue() {
        return Util.ConvertUnsignedBinary3(this.data, 83);
    }

    public int jfcbind1() {
        return Util.ConvertUnsignedBinary1(this.data, 86);
    }

    public boolean jfcrlse() {
        return Util.ConvertEquateValue(this.data, this.jfcbind1(), 192);
    }

    public boolean jfcloc() {
        return Util.ConvertEquateValue(this.data, this.jfcbind1(), 48);
    }

    public boolean jfcadded() {
        return Util.ConvertEquateValue(this.data, this.jfcbind1(), 12);
    }

    public boolean jfcgdg() {
        return Util.ConvertFlag(this.data, this.jfcbind1(), 2);
    }

    public boolean jfcpds() {
        return Util.ConvertFlag(this.data, this.jfcbind1(), 1);
    }

    public int jfcbind2() {
        return Util.ConvertUnsignedBinary1(this.data, 87);
    }

    public Disp jfcdisp() {
        return Disp.from(Util.ConvertUnsignedBinary1(this.data, 87) & 0xC0);
    }

    public boolean jfcnew() {
        return Util.ConvertEquateValue(this.data, this.jfcbind2(), 192, 192);
    }

    public boolean jfcmod() {
        return Util.ConvertEquateValue(this.data, this.jfcbind2(), 128, 192);
    }

    public boolean jfcold() {
        return Util.ConvertEquateValue(this.data, this.jfcbind2(), 64, 192);
    }

    public boolean jfcbrwpw() {
        return Util.ConvertEquateValue(this.data, this.jfcbind2(), 48, 48);
    }

    public boolean jfcsecur() {
        return Util.ConvertFlag(this.data, this.jfcbind2(), 16);
    }

    public boolean jfcshare() {
        return Util.ConvertFlag(this.data, this.jfcbind2(), 8);
    }

    public boolean jfcent() {
        return Util.ConvertFlag(this.data, this.jfcbind2(), 4);
    }

    public boolean jfcreq() {
        return Util.ConvertFlag(this.data, this.jfcbind2(), 2);
    }

    public boolean jfctemp() {
        return Util.ConvertFlag(this.data, this.jfcbind2(), 1);
    }

    public long jfcamptr() {
        return Util.ConvertUnsignedBinary4(this.data, 88);
    }

    public int jfcamsva() {
        return Util.ConvertUnsignedBinary3(this.data, 88);
    }

    public int jfcbufno() {
        return Util.ConvertUnsignedBinary1(this.data, 88);
    }

    public int jfcbufin() {
        return Util.ConvertUnsignedBinary1(this.data, 88);
    }

    public int jfcbfout() {
        return Util.ConvertUnsignedBinary1(this.data, 88);
    }

    public int jfcbgncp() {
        return Util.ConvertUnsignedBinary1(this.data, 89);
    }

    public int jfcbfaln() {
        return Util.ConvertUnsignedBinary1(this.data, 89);
    }

    public boolean jfcdword() {
        return Util.ConvertFlag(this.data, this.jfcbfaln(), 2);
    }

    public boolean jfcfword() {
        return Util.ConvertFlag(this.data, this.jfcbfaln(), 1);
    }

    public int jfcbftek() {
        return Util.ConvertUnsignedBinary1(this.data, 89);
    }

    public boolean jfcsim() {
        return Util.ConvertEquateValue(this.data, this.jfcbftek(), 64);
    }

    public boolean jfcbbfta() {
        return Util.ConvertEquateValue(this.data, this.jfcbftek(), 96);
    }

    public boolean jfcbbftr() {
        return Util.ConvertEquateValue(this.data, this.jfcbftek(), 32);
    }

    public boolean jfcexc() {
        return Util.ConvertEquateValue(this.data, this.jfcbftek(), 16);
    }

    public boolean jfcdyn() {
        return Util.ConvertEquateValue(this.data, this.jfcbftek(), 8);
    }

    public int jfcbufl() {
        return Util.ConvertUnsignedBinary2(this.data, 90);
    }

    public int jfceropt() {
        return Util.ConvertUnsignedBinary1(this.data, 92);
    }

    public boolean jfcacc() {
        return Util.ConvertFlag(this.data, this.jfceropt(), 128);
    }

    public boolean jfcskp() {
        return Util.ConvertFlag(this.data, this.jfceropt(), 64);
    }

    public boolean jfcabn() {
        return Util.ConvertFlag(this.data, this.jfceropt(), 32);
    }

    public boolean jfctopt() {
        return Util.ConvertFlag(this.data, this.jfceropt(), 16);
    }

    public int jfctrtch() {
        return Util.ConvertUnsignedBinary1(this.data, 93);
    }

    public boolean jfceven() {
        return Util.ConvertEquateValue(this.data, this.jfctrtch(), 35);
    }

    public boolean jfctran() {
        return Util.ConvertEquateValue(this.data, this.jfctrtch(), 59);
    }

    public boolean jfcconv() {
        return Util.ConvertEquateValue(this.data, this.jfctrtch(), 19);
    }

    public boolean jfctrev() {
        return Util.ConvertEquateValue(this.data, this.jfctrtch(), 43);
    }

    public boolean jfccomp() {
        return Util.ConvertEquateValue(this.data, this.jfctrtch(), 8);
    }

    public boolean jfcncomp() {
        return Util.ConvertEquateValue(this.data, this.jfctrtch(), 4);
    }

    public boolean jfc1trak() {
        return Util.ConvertEquateValue(this.data, this.jfctrtch(), 66);
    }

    public boolean jfc2trak() {
        return Util.ConvertEquateValue(this.data, this.jfctrtch(), 130);
    }

    public boolean jfc4trak() {
        return Util.ConvertEquateValue(this.data, this.jfctrtch(), 194);
    }

    public int jfckeyle() {
        return Util.ConvertUnsignedBinary1(this.data, 93);
    }

    public int jfcmode() {
        return Util.ConvertUnsignedBinary1(this.data, 93);
    }

    public boolean jfcbin() {
        return Util.ConvertFlag(this.data, this.jfcmode(), 128);
    }

    public boolean jfcebcd() {
        return Util.ConvertFlag(this.data, this.jfcmode(), 64);
    }

    public boolean jfcmodeo() {
        return Util.ConvertFlag(this.data, this.jfcmode(), 32);
    }

    public boolean jfcmoder() {
        return Util.ConvertFlag(this.data, this.jfcmode(), 16);
    }

    public int jfcstack() {
        return Util.ConvertUnsignedBinary1(this.data, 93);
    }

    public boolean jfctwo() {
        return Util.ConvertFlag(this.data, this.jfcstack(), 2);
    }

    public boolean jfcone() {
        return Util.ConvertFlag(this.data, this.jfcstack(), 1);
    }

    public int jfcprtsp() {
        return Util.ConvertUnsignedBinary1(this.data, 93);
    }

    public boolean jfcspthr() {
        return Util.ConvertEquateValue(this.data, this.jfcprtsp(), 25);
    }

    public boolean jfcsptwo() {
        return Util.ConvertEquateValue(this.data, this.jfcprtsp(), 17);
    }

    public boolean jfcspone() {
        return Util.ConvertEquateValue(this.data, this.jfcprtsp(), 9);
    }

    public boolean jfcspno() {
        return Util.ConvertEquateValue(this.data, this.jfcprtsp(), 1);
    }

    public int jfcden() {
        return Util.ConvertUnsignedBinary1(this.data, 94);
    }

    public boolean jfc200() {
        return Util.ConvertEquateValue(this.data, this.jfcden(), 3);
    }

    public boolean jfc556() {
        return Util.ConvertEquateValue(this.data, this.jfcden(), 67);
    }

    public boolean jfc800() {
        return Util.ConvertEquateValue(this.data, this.jfcden(), 131);
    }

    public boolean jfc1600() {
        return Util.ConvertEquateValue(this.data, this.jfcden(), 195);
    }

    public boolean jfc6250() {
        return Util.ConvertEquateValue(this.data, this.jfcden(), 211);
    }

    public int jfcbabfs() {
        return Util.ConvertUnsignedBinary3(this.data, 95);
    }

    public int jfclimct() {
        return Util.ConvertUnsignedBinary3(this.data, 95);
    }

    public int jfcbothi() {
        return Util.ConvertUnsignedBinary1(this.data, 95);
    }

    public int jfctrkbl() {
        return Util.ConvertUnsignedBinary2(this.data, 96);
    }

    public Dsorg jfcdsorg() {
        return Dsorg.fromDsorgBytes(Util.ConvertUnsignedBinary2(this.data, 98));
    }

    public int jfcdsrg1() {
        return Util.ConvertUnsignedBinary1(this.data, 98);
    }

    public boolean jfcorgis() {
        return Util.ConvertFlag(this.data, this.jfcdsrg1(), 128);
    }

    public boolean jfcorgps() {
        return Util.ConvertFlag(this.data, this.jfcdsrg1(), 64);
    }

    public boolean jfcorgda() {
        return Util.ConvertFlag(this.data, this.jfcdsrg1(), 32);
    }

    public boolean jfcorgcx() {
        return Util.ConvertFlag(this.data, this.jfcdsrg1(), 16);
    }

    public boolean jfcorgcq() {
        return Util.ConvertFlag(this.data, this.jfcdsrg1(), 8);
    }

    public boolean jfcorgmq() {
        return Util.ConvertFlag(this.data, this.jfcdsrg1(), 4);
    }

    public boolean jfcorgpo() {
        return Util.ConvertFlag(this.data, this.jfcdsrg1(), 2);
    }

    public boolean jfcorgu() {
        return Util.ConvertFlag(this.data, this.jfcdsrg1(), 1);
    }

    public int jfcdsrg2() {
        return Util.ConvertUnsignedBinary1(this.data, 99);
    }

    public boolean jfcorggs() {
        return Util.ConvertFlag(this.data, this.jfcdsrg2(), 128);
    }

    public boolean jfcorgtx() {
        return Util.ConvertFlag(this.data, this.jfcdsrg2(), 64);
    }

    public boolean jfcorgtq() {
        return Util.ConvertFlag(this.data, this.jfcdsrg2(), 32);
    }

    public int jfcrecfm() {
        return Util.ConvertUnsignedBinary1(this.data, 100);
    }

    public boolean jfcund() {
        return Util.ConvertEquateValue(this.data, this.jfcrecfm(), 192, 192);
    }

    public boolean jfcfix() {
        return Util.ConvertEquateValue(this.data, this.jfcrecfm(), 128, 192);
    }

    public boolean jfcvar() {
        return Util.ConvertEquateValue(this.data, this.jfcrecfm(), 64, 192);
    }

    public boolean jfcvard() {
        return Util.ConvertFlag(this.data, this.jfcrecfm(), 32);
    }

    public boolean jfcrfo() {
        return Util.ConvertFlag(this.data, this.jfcrecfm(), 32);
    }

    public boolean jfcrfb() {
        return Util.ConvertFlag(this.data, this.jfcrecfm(), 16);
    }

    public boolean jfcrfs() {
        return Util.ConvertFlag(this.data, this.jfcrecfm(), 8);
    }

    public boolean jfcasa() {
        return Util.ConvertEquateValue(this.data, this.jfcrecfm(), 4, 6);
    }

    public boolean jfcmac() {
        return Util.ConvertEquateValue(this.data, this.jfcrecfm(), 2, 6);
    }

    public boolean jfcnocc() {
        return Util.ConvertEquateValue(this.data, this.jfcrecfm(), 0, 6);
    }

    public int jfcoptcd() {
        return Util.ConvertUnsignedBinary1(this.data, 101);
    }

    public boolean jfcwvcsp() {
        return Util.ConvertFlag(this.data, this.jfcoptcd(), 128);
    }

    public boolean jfcallow() {
        return Util.ConvertFlag(this.data, this.jfcoptcd(), 64);
    }

    public boolean jfcpcibt() {
        return Util.ConvertFlag(this.data, this.jfcoptcd(), 32);
    }

    public boolean jfcbckpt() {
        return Util.ConvertFlag(this.data, this.jfcoptcd(), 16);
    }

    public int jfcblksi() {
        return Util.ConvertUnsignedBinary2(this.data, 102);
    }

    public int jfcbufsi() {
        return Util.ConvertUnsignedBinary2(this.data, 102);
    }

    public int jfcbaxbf() {
        return Util.ConvertUnsignedBinary2(this.data, 102);
    }

    public int jfclrecl() {
        return Util.ConvertUnsignedBinary2(this.data, 104);
    }

    public int jfcncp() {
        return Util.ConvertUnsignedBinary1(this.data, 106);
    }

    public int jfcbufmx() {
        return Util.ConvertUnsignedBinary1(this.data, 106);
    }

    public int jfcntm() {
        return Util.ConvertUnsignedBinary1(this.data, 107);
    }

    public int jfcpci() {
        return Util.ConvertUnsignedBinary1(this.data, 107);
    }

    public boolean jfcpcix1() {
        return Util.ConvertFlag(this.data, this.jfcpci(), 128);
    }

    public boolean jfcpcix2() {
        return Util.ConvertFlag(this.data, this.jfcpci(), 64);
    }

    public boolean jfcpcia1() {
        return Util.ConvertFlag(this.data, this.jfcpci(), 32);
    }

    public boolean jfcpcia2() {
        return Util.ConvertFlag(this.data, this.jfcpci(), 16);
    }

    public boolean jfcpcin1() {
        return Util.ConvertFlag(this.data, this.jfcpci(), 8);
    }

    public boolean jfcpcin2() {
        return Util.ConvertFlag(this.data, this.jfcpci(), 4);
    }

    public boolean jfcpcir1() {
        return Util.ConvertFlag(this.data, this.jfcpci(), 2);
    }

    public boolean jfcpcir2() {
        return Util.ConvertFlag(this.data, this.jfcpci(), 1);
    }

    public long jfcresrv() {
        return Util.ConvertUnsignedBinary4(this.data, 108);
    }

    public long jfcrbidc() {
        return Util.ConvertUnsignedBinary4(this.data, 108);
    }

    public int jfcrkp() {
        return Util.ConvertUnsignedBinary2(this.data, 108);
    }

    public int jfccylof() {
        return Util.ConvertUnsignedBinary1(this.data, 110);
    }

    public int jfcintvl() {
        return Util.ConvertUnsignedBinary1(this.data, 112);
    }

    public String jfcucsid() {
        return Util.ConvertEbcdic(this.data, 108, 4);
    }

    public int jfcucsop() {
        return Util.ConvertUnsignedBinary1(this.data, 112);
    }

    public boolean jfcbextp() {
        return Util.ConvertFlag(this.data, this.jfcucsop(), 128);
    }

    public boolean jfcfold() {
        return Util.ConvertFlag(this.data, this.jfcucsop(), 64);
    }

    public int jfcoutli() {
        return Util.ConvertUnsignedBinary3(this.data, 113);
    }

    public int jfcthrsh() {
        return Util.ConvertUnsignedBinary1(this.data, 113);
    }

    public int jfccpri() {
        return Util.ConvertUnsignedBinary1(this.data, 113);
    }

    public int jfcbntcs() {
        return Util.ConvertUnsignedBinary1(this.data, 116);
    }

    public int jfcbnvol() {
        return Util.ConvertUnsignedBinary1(this.data, 117);
    }

    public List<String> jfcbvols() {
        if (this.jfcbvols == null) {
            int nvols = Math.min(this.jfcbnvol(), 5);
            ArrayList<String> result = new ArrayList<String>(nvols);
            for (int i = 0; i < nvols; ++i) {
                result.add(Util.ConvertEbcdic(this.data, 118 + i * 6, 6));
            }
            if (this.jfcbextl() > 0) {
                result.add("...");
            }
            this.jfcbvols = result;
        }
        return this.jfcbvols;
    }

    public int jfcbextl() {
        return Util.ConvertUnsignedBinary1(this.data, 148);
    }

    public int jfcbexad() {
        return Util.ConvertUnsignedBinary3(this.data, 149);
    }

    public int jfcbpqty() {
        return Util.ConvertUnsignedBinary3(this.data, 152);
    }

    public String jfcrunit() {
        return Util.ConvertEbcdic(this.data, 152, 3);
    }

    public int jfcbctri() {
        return Util.ConvertUnsignedBinary1(this.data, 155);
    }

    public boolean jfcbcyl() {
        return Util.ConvertEquateValue(this.data, this.jfcbctri(), 192, 192);
    }

    public boolean jfcbtrk() {
        return Util.ConvertEquateValue(this.data, this.jfcbctri(), 128, 192);
    }

    public boolean jfcbavr() {
        return Util.ConvertEquateValue(this.data, this.jfcbctri(), 64, 192);
    }

    public boolean jfcblksz() {
        return Util.ConvertFlag(this.data, this.jfcbctri(), 16);
    }

    public boolean jfcontig() {
        return Util.ConvertFlag(this.data, this.jfcbctri(), 8);
    }

    public boolean jfcmixg() {
        return Util.ConvertFlag(this.data, this.jfcbctri(), 4);
    }

    public boolean jfcalx() {
        return Util.ConvertFlag(this.data, this.jfcbctri(), 2);
    }

    public boolean jfcround() {
        return Util.ConvertFlag(this.data, this.jfcbctri(), 1);
    }

    public boolean jfcbabs() {
        return Util.ConvertEquateValue(this.data, this.jfcbctri(), 0);
    }

    public int jfcbsqty() {
        return Util.ConvertUnsignedBinary3(this.data, 156);
    }

    public int jfcrqid() {
        return Util.ConvertUnsignedBinary2(this.data, 156);
    }

    public int jfcflgs1() {
        return Util.ConvertUnsignedBinary1(this.data, 159);
    }

    public boolean jfcblsr() {
        return Util.ConvertFlag(this.data, this.jfcflgs1(), 128);
    }

    public boolean jfctopen() {
        return Util.ConvertFlag(this.data, this.jfcflgs1(), 64);
    }

    public boolean jfcbadsp() {
        return Util.ConvertFlag(this.data, this.jfcflgs1(), 32);
    }

    public boolean jfcbprot() {
        return Util.ConvertFlag(this.data, this.jfcflgs1(), 16);
    }

    public boolean jfcbceov() {
        return Util.ConvertFlag(this.data, this.jfcflgs1(), 8);
    }

    public boolean jfcvrds() {
        return Util.ConvertFlag(this.data, this.jfcflgs1(), 4);
    }

    public boolean jfcbckds() {
        return Util.ConvertFlag(this.data, this.jfcflgs1(), 2);
    }

    public boolean jfcbuaff() {
        return Util.ConvertFlag(this.data, this.jfcflgs1(), 1);
    }

    public int jfcbdqty() {
        return Util.ConvertUnsignedBinary3(this.data, 160);
    }

    public int jfcbflg3() {
        return Util.ConvertUnsignedBinary1(this.data, 163);
    }

    public boolean jfcdqdsp() {
        return Util.ConvertFlag(this.data, this.jfcbflg3(), 128);
    }

    public boolean jfcbexp() {
        return Util.ConvertFlag(this.data, this.jfcbflg3(), 64);
    }

    public boolean jfcbbftk() {
        return Util.ConvertFlag(this.data, this.jfcbflg3(), 32);
    }

    public boolean jfcposid() {
        return Util.ConvertFlag(this.data, this.jfcbflg3(), 16);
    }

    public boolean jfctemps() {
        return Util.ConvertFlag(this.data, this.jfcbflg3(), 8);
    }

    public boolean jfcbddtk() {
        return Util.ConvertFlag(this.data, this.jfcbflg3(), 4);
    }

    public boolean jfculeov() {
        return Util.ConvertFlag(this.data, this.jfcbflg3(), 2);
    }

    public int jfcbabst() {
        return Util.ConvertUnsignedBinary2(this.data, 166);
    }

    public int jfcbdrlh() {
        return Util.ConvertUnsignedBinary3(this.data, 171);
    }

    public int jfcbvlct() {
        return Util.ConvertUnsignedBinary1(this.data, 174);
    }

    public int jfcvldq() {
        return Util.ConvertUnsignedBinary1(this.data, 175);
    }

    public boolean jfcvldq1() {
        return Util.ConvertFlag(this.data, this.jfcvldq(), 128);
    }

    public boolean jfcvldq2() {
        return Util.ConvertFlag(this.data, this.jfcvldq(), 64);
    }

    public boolean jfcvldq3() {
        return Util.ConvertFlag(this.data, this.jfcvldq(), 32);
    }

    public boolean jfcvldq4() {
        return Util.ConvertFlag(this.data, this.jfcvldq(), 16);
    }

    public boolean jfcvldq5() {
        return Util.ConvertFlag(this.data, this.jfcvldq(), 8);
    }

    public static Jfcb create(byte[] Data2, int offset, int length) {
        return new Jfcb(Data2, offset, length);
    }

    static {
        for (int i = 0; i < vtocAsDsn.length; ++i) {
            Jfcb.vtocAsDsn[i] = 4;
        }
    }

    static enum Field {
        jfcbqnam(0, 8),
        jfcbdsnm(0, 44),
        jfcipltx(44, 7),
        jfcblsrd(44, 8),
        jfcbelnm(44, 8),
        jfcbtsdm(52, 1),
        jfcbdscb(53, 3),
        jfcfcbid(56, 4),
        jfcbfrid(56, 4),
        jfcrbido(56, 4),
        jfcamcro(56, 2),
        jfcamstr(58, 2),
        jfcbadbf(60, 2),
        jfcnlrec(62, 2),
        jfcbtdsi(64, 2),
        jfctdsi1(64, 1),
        jfctdsi2(65, 1),
        jfcbltyp(66, 1),
        jfcbottr(67, 3),
        jfcbufof(67, 1),
        jfcfunc(68, 1),
        jfcbflsq(68, 2),
        jfcbvlsq(70, 2),
        jfcbmask(72, 8),
        jfcbops1(72, 5),
        jfcbmsk1(72, 1),
        jfcbmsk2(73, 1),
        jfcbmsk3(74, 1),
        jfcbmsk4(75, 1),
        jfcbmsk5(76, 1),
        jfcbflg1(77, 1),
        jfcbflg2(78, 1),
        jfcbops2(79, 1),
        jfcbcrdt(80, 3),
        jfcbxpdt(83, 3),
        jfcbind1(86, 1),
        jfcbind2(87, 1),
        jfcamptr(88, 4),
        jfcamsva(88, 3),
        jfcbufno(88, 1),
        jfcbufin(88, 1),
        jfcbfout(88, 1),
        jfcbgncp(89, 1),
        jfcbfaln(89, 1),
        jfcbftek(89, 1),
        jfcbufl(90, 2),
        jfceropt(92, 1),
        jfctrtch(93, 1),
        jfckeyle(93, 1),
        jfcmode(93, 1),
        jfcstack(93, 1),
        jfcprtsp(93, 1),
        jfcden(94, 1),
        jfcbabfs(95, 3),
        jfclimct(95, 3),
        jfcbothi(95, 1),
        jfctrkbl(96, 2),
        jfcdsorg(98, 2),
        jfcdsrg1(98, 1),
        jfcdsrg2(99, 1),
        jfcrecfm(100, 1),
        jfcoptcd(101, 1),
        jfcblksi(102, 2),
        jfcbufsi(102, 2),
        jfcbaxbf(102, 2),
        jfclrecl(104, 2),
        jfcncp(106, 1),
        jfcbufmx(106, 1),
        jfcntm(107, 1),
        jfcpci(107, 1),
        jfcresrv(108, 4),
        jfcrbidc(108, 4),
        jfcrkp(108, 2),
        jfccylof(110, 1),
        jfcintvl(112, 1),
        jfcucsid(108, 4),
        jfcucsop(112, 1),
        jfcoutli(113, 3),
        jfcthrsh(113, 1),
        jfccpri(113, 1),
        jfcbntcs(116, 1),
        jfcbnvol(117, 1),
        jfcbvols(118, 30),
        jfcbextl(148, 1),
        jfcbexad(149, 3),
        jfcbpqty(152, 3),
        jfcrunit(152, 3),
        jfcbctri(155, 1),
        jfcbsqty(156, 3),
        jfcrqid(156, 2),
        jfcflgs1(159, 1),
        jfcbdqty(160, 3),
        jfcbflg3(163, 1),
        jfcbabst(166, 2),
        jfcbdrlh(171, 3),
        jfcbvlct(174, 1),
        jfcvldq(175, 1);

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

