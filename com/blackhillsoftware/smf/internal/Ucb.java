/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.internal;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;

public final class Ucb
extends SmfData {
    public static final int UCBVRDEV = 128;
    public static final int UCBJES3 = 64;
    public static final int UCBDUC = 32;
    public static final int UCBJ3DV = 16;
    public static final int UCBOLDSM = 8;
    public static final int UCBMMSGP = 4;
    public static final int UCBDCONS = 2;
    public static final int UCBMONT = 1;
    public static final int UCBDCC = 128;
    public static final int UCBAF = 64;
    public static final int UCBAMV = 64;
    public static final int UCBSMS = 32;
    public static final int UCBVSDR = 16;
    public static final int UCBENVRD = 8;
    public static final int UCBNALOC = 4;
    public static final int UCBALTCU = 2;
    public static final int UCBCUIR = 1;
    public static final int UCBSTND = 255;
    public static final int UCBIDCPY = 204;
    public static final int UCBGUCB = 17;
    public static final int UCBST1 = 18;
    public static final int UCBST3 = 253;
    public static final int UCBONLI = 128;
    public static final int UCBCHGS = 64;
    public static final int UCBRESV = 32;
    public static final int UCBUNLD = 16;
    public static final int UCBALOC = 8;
    public static final int UCBPRES = 4;
    public static final int UCBSYSR = 2;
    public static final int UCBDADI = 1;
    public static final int UCBDEFER = 128;
    public static final int UCBNRY = 64;
    public static final int UCBNOTRD = 64;
    public static final int UCBPERM = 32;
    public static final int UCBPSNS = 16;
    public static final int UCBSTRT = 8;
    public static final int UCBHALT = 4;
    public static final int UCBCLEAR = 2;
    public static final int UCBBOX = 1;
    public static final int UCBINCPT = 128;
    public static final int UCBNOPTH = 64;
    public static final int UCBNOCON = 32;
    public static final int UCBHILVL = 16;
    public static final int UCBHDET = 8;
    public static final int UCBIOSN = 4;
    public static final int UCBIN = 128;
    public static final int UCBOUT = 64;
    public static final int UCBPUB = 32;
    public static final int UCBREW = 16;
    public static final int UCBMTPXP = 8;
    public static final int UCBVORSN = 4;
    public static final int UCBVHRSN = 2;
    public static final int UCBVLRSN = 1;
    public static final int UCB1FEA0 = 128;
    public static final int UCB1FEA1 = 64;
    public static final int UCB1FEA2 = 32;
    public static final int UCB1FEA3 = 16;
    public static final int UCB1FEA4 = 8;
    public static final int UCB1FEA5 = 4;
    public static final int UCB1FEA6 = 2;
    public static final int UCB1FEA7 = 1;
    public static final int UCB2OPT0 = 128;
    public static final int UCB2OPT1 = 64;
    public static final int UCB2OPT2 = 32;
    public static final int UCB2OPT3 = 16;
    public static final int UCB2OPT4 = 8;
    public static final int UCB2OPT5 = 4;
    public static final int UCB2OPT6 = 2;
    public static final int UCB2OPT7 = 1;
    public static final int UCB3TAPE = 128;
    public static final int UCB3COMM = 64;
    public static final int UCB3CTC = 65;
    public static final int UCB3DACC = 32;
    public static final int UCB3DISP = 16;
    public static final int UCB3UREC = 8;
    public static final int UCB3CHAR = 4;
    public static final int UCBATTP = 128;
    public static final int UCBITFP = 64;
    public static final int UCBUDE = 32;
    public static final int UCBIVRS = 8;
    public static final int UCBIVRR = 4;
    public static final int UCBDDRSW = 1;
    public static final int UCBBSVL = 128;
    public static final int UCBDVSHR = 128;
    public static final int UCBPGFL = 64;
    public static final int UCBPRSRS = 32;
    public static final int UCBBALB = 32;
    public static final int UCBBPRV = 16;
    public static final int UCBBPUB = 8;
    public static final int UCBBSTR = 4;
    public static final int UCBSHAR = 2;
    public static final int UCBBNUL = 1;
    public static final int UCBMOUNT = 128;
    public static final int UCBDMC = 127;
    public static final int UCBMDSE1 = 128;
    public static final int UCBWDAV = 64;
    public static final int UCBDPAVB = 32;
    public static final int UCBDPAVA = 16;
    public static final int UCBSDSE1 = 8;
    public static final int UCBDCMBU = 4;
    public static final int UCBDPAVH = 2;
    public static final int UCBRR = 32;
    public static final int UCBRPS = 16;
    public static final int UCBRVDEV = 8;
    public static final int UCBRODEV = 4;
    public static final int UCBROSS = 2;
    public static final int UCBRONSER = 1;
    public static final int UCBTXMS = 128;
    public static final int UCBTPSF = 64;
    public static final int UCBTVCMP = 32;
    public static final int UCBTLPOS = 16;
    public static final int UCBTDMSI = 8;
    public static final int UCBNLTP = 128;
    public static final int UCBNSLTP = 64;
    public static final int UCBDQDSP = 32;
    public static final int UCBTFL1S = 24;
    public static final int UCBCSL = 8;
    public static final int UCBCSLAC = 4;
    public static final int UCBLKAHP = 2;
    public static final int UCBBLP = 1;
    public static final int UCBESV = 128;
    public static final int UCBEVA = 64;
    public static final int UCBESVC = 32;
    public static final int UCBERPC = 16;
    public static final int UCBESVE = 8;
    public static final int UCBPERR = 4;
    public static final int UCBMTDSM = 128;
    public static final int UCBMTKEP = 64;
    public static final int UCBMTRET = 32;
    public static final int UCBD1600 = 4;
    public static final int UCBD6250 = 2;
    public static final int UCBDUDN1 = 32;
    public static final int UCBDUDN2 = 16;
    public static final int UCBRWTAU = 8;
    public static final int UCBCOMPA = 4;
    public static final int UCB3400 = 3;
    public static final int UCB3423 = 130;
    public static final int UCB3480 = 128;
    public static final int UCB3490 = 129;
    public static final int UCB3591 = 131;
    public static final int UCBOFMCR = 128;
    public static final int UCBOFSP = 64;
    public static final int UCBOFNL = 32;
    public static final int UCBOFPTR = 16;
    public static final int UCBRSV65 = 8;
    public static final int UCBRSV66 = 4;
    public static final int UCBRSV67 = 2;
    public static final int UCBRSV68 = 1;
    public static final int UCBRSV69 = 128;
    public static final int UCBRSV70 = 64;
    public static final int UCBRSV71 = 32;
    public static final int UCBRSV72 = 16;
    public static final int UCBRSV73 = 8;
    public static final int UCBRSV74 = 4;
    public static final int UCBRSV75 = 2;
    public static final int UCBRSV76 = 1;
    public static final int UCBOLTEP = 128;
    public static final int UCBRTIAC = 8;
    public static final int UCBRIPND = 4;
    public static final int UCBSKPFG = 2;
    public static final int UCBATRCD = 1;
    public static final int UCBOIP = 128;
    public static final int UCBDRO = 64;
    public static final int UCBDRNO = 32;
    public static final int UCBBTAM = 16;
    public static final int UCBUPM = 8;
    public static final int UCBRPND = 4;
    public static final int UCBDWNR = 2;
    public static final int UCBRV039 = 1;
    public static final int UCB3791L = 241;
    public static final int UCB42AD1 = 17;
    public static final int UCBCTC80 = 128;
    public static final int UCBCCLAW = 128;
    public static final int UCBNORMF = 128;
    public static final int UCBCABYP = 64;
    public static final int UCBCEMUA = 32;
    public static final int UCBCDIAG = 16;
    public static final int UCBPCTC = 0;
    public static final int UCBSCTC = 1;
    public static final int UCBBCTC = 2;
    public static final int UCBRS6K = 3;
    public static final int UCB3172 = 4;
    public static final int UCBOSA = 5;
    public static final int UCBOSAD = 6;
    public static final int UCBIQD = 7;
    public static final int UCBOSN = 8;
    public static final int UCBOSX = 9;
    public static final int UCBOSM = 10;
    public static final int UCBOSAF = 15;
    public static final int UCBFCTC = 32;
    public static final int UCBFBRC = 33;

    private Ucb(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int ucbjbnr() {
        return Util.ConvertUnsignedBinary1(this.data, 0);
    }

    public boolean ucbvrdev() {
        return Util.ConvertFlag(this.data, this.ucbjbnr(), 128);
    }

    public boolean ucbjes3() {
        return Util.ConvertFlag(this.data, this.ucbjbnr(), 64);
    }

    public boolean ucbduc() {
        return Util.ConvertFlag(this.data, this.ucbjbnr(), 32);
    }

    public boolean ucbj3dv() {
        return Util.ConvertFlag(this.data, this.ucbjbnr(), 16);
    }

    public boolean ucboldsm() {
        return Util.ConvertFlag(this.data, this.ucbjbnr(), 8);
    }

    public boolean ucbmmsgp() {
        return Util.ConvertFlag(this.data, this.ucbjbnr(), 4);
    }

    public boolean ucbdcons() {
        return Util.ConvertFlag(this.data, this.ucbjbnr(), 2);
    }

    public boolean ucbmont() {
        return Util.ConvertFlag(this.data, this.ucbjbnr(), 1);
    }

    public int ucbfl5() {
        return Util.ConvertUnsignedBinary1(this.data, 1);
    }

    public boolean ucbdcc() {
        return Util.ConvertFlag(this.data, this.ucbfl5(), 128);
    }

    public boolean ucbaf() {
        return Util.ConvertFlag(this.data, this.ucbfl5(), 64);
    }

    public boolean ucbamv() {
        return Util.ConvertFlag(this.data, this.ucbfl5(), 64);
    }

    public boolean ucbsms() {
        return Util.ConvertFlag(this.data, this.ucbfl5(), 32);
    }

    public boolean ucbvsdr() {
        return Util.ConvertFlag(this.data, this.ucbfl5(), 16);
    }

    public boolean ucbenvrd() {
        return Util.ConvertFlag(this.data, this.ucbfl5(), 8);
    }

    public boolean ucbnaloc() {
        return Util.ConvertFlag(this.data, this.ucbfl5(), 4);
    }

    public boolean ucbaltcu() {
        return Util.ConvertFlag(this.data, this.ucbfl5(), 2);
    }

    public boolean ucbcuir() {
        return Util.ConvertFlag(this.data, this.ucbfl5(), 1);
    }

    public int ucbid() {
        return Util.ConvertUnsignedBinary1(this.data, 2);
    }

    public boolean ucbstnd() {
        return Util.ConvertEquateValue(this.data, this.ucbid(), 255);
    }

    public boolean ucbidcpy() {
        return Util.ConvertEquateValue(this.data, this.ucbid(), 204);
    }

    public boolean ucbgucb() {
        return Util.ConvertEquateValue(this.data, this.ucbid(), 17);
    }

    public boolean ucbst1() {
        return Util.ConvertEquateValue(this.data, this.ucbid(), 18);
    }

    public boolean ucbst3() {
        return Util.ConvertEquateValue(this.data, this.ucbid(), 253);
    }

    public int ucbstat() {
        return Util.ConvertUnsignedBinary1(this.data, 3);
    }

    public boolean ucbonli() {
        return Util.ConvertFlag(this.data, this.ucbstat(), 128);
    }

    public boolean ucbchgs() {
        return Util.ConvertFlag(this.data, this.ucbstat(), 64);
    }

    public boolean ucbresv() {
        return Util.ConvertFlag(this.data, this.ucbstat(), 32);
    }

    public boolean ucbunld() {
        return Util.ConvertFlag(this.data, this.ucbstat(), 16);
    }

    public boolean ucbaloc() {
        return Util.ConvertFlag(this.data, this.ucbstat(), 8);
    }

    public boolean ucbpres() {
        return Util.ConvertFlag(this.data, this.ucbstat(), 4);
    }

    public boolean ucbsysr() {
        return Util.ConvertFlag(this.data, this.ucbstat(), 2);
    }

    public boolean ucbdadi() {
        return Util.ConvertFlag(this.data, this.ucbstat(), 1);
    }

    public int ucbchan() {
        return Util.ConvertUnsignedBinary2(this.data, 4);
    }

    public int ucbsfls() {
        return Util.ConvertUnsignedBinary2(this.data, 6);
    }

    public int ucbfla() {
        return Util.ConvertUnsignedBinary1(this.data, 6);
    }

    public boolean ucbdefer() {
        return Util.ConvertFlag(this.data, this.ucbfla(), 128);
    }

    public boolean ucbnry() {
        return Util.ConvertFlag(this.data, this.ucbfla(), 64);
    }

    public boolean ucbnotrd() {
        return Util.ConvertFlag(this.data, this.ucbfla(), 64);
    }

    public boolean ucbperm() {
        return Util.ConvertFlag(this.data, this.ucbfla(), 32);
    }

    public boolean ucbpsns() {
        return Util.ConvertFlag(this.data, this.ucbfla(), 16);
    }

    public boolean ucbstrt() {
        return Util.ConvertFlag(this.data, this.ucbfla(), 8);
    }

    public boolean ucbhalt() {
        return Util.ConvertFlag(this.data, this.ucbfla(), 4);
    }

    public boolean ucbclear() {
        return Util.ConvertFlag(this.data, this.ucbfla(), 2);
    }

    public boolean ucbbox() {
        return Util.ConvertFlag(this.data, this.ucbfla(), 1);
    }

    public int ucbflb() {
        return Util.ConvertUnsignedBinary1(this.data, 7);
    }

    public boolean ucbincpt() {
        return Util.ConvertFlag(this.data, this.ucbflb(), 128);
    }

    public boolean ucbnopth() {
        return Util.ConvertFlag(this.data, this.ucbflb(), 64);
    }

    public boolean ucbnocon() {
        return Util.ConvertFlag(this.data, this.ucbflb(), 32);
    }

    public boolean ucbhilvl() {
        return Util.ConvertFlag(this.data, this.ucbflb(), 16);
    }

    public boolean ucbhdet() {
        return Util.ConvertFlag(this.data, this.ucbflb(), 8);
    }

    public boolean ucbiosn() {
        return Util.ConvertFlag(this.data, this.ucbflb(), 4);
    }

    public long ucbnxucb() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public int ucbwgt() {
        return Util.ConvertUnsignedBinary1(this.data, 12);
    }

    public boolean ucbin() {
        return Util.ConvertFlag(this.data, this.ucbwgt(), 128);
    }

    public boolean ucbout() {
        return Util.ConvertFlag(this.data, this.ucbwgt(), 64);
    }

    public boolean ucbpub() {
        return Util.ConvertFlag(this.data, this.ucbwgt(), 32);
    }

    public boolean ucbrew() {
        return Util.ConvertFlag(this.data, this.ucbwgt(), 16);
    }

    public boolean ucbmtpxp() {
        return Util.ConvertFlag(this.data, this.ucbwgt(), 8);
    }

    public boolean ucbvorsn() {
        return Util.ConvertFlag(this.data, this.ucbwgt(), 4);
    }

    public boolean ucbvhrsn() {
        return Util.ConvertFlag(this.data, this.ucbwgt(), 2);
    }

    public boolean ucbvlrsn() {
        return Util.ConvertFlag(this.data, this.ucbwgt(), 1);
    }

    public String ucbname() {
        return Util.ConvertEbcdic(this.data, 13, 3);
    }

    public long ucbtyp() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public int ucbtbyt1() {
        return Util.ConvertUnsignedBinary1(this.data, 16);
    }

    public boolean ucb1fea0() {
        return Util.ConvertFlag(this.data, this.ucbtbyt1(), 128);
    }

    public boolean ucb1fea1() {
        return Util.ConvertFlag(this.data, this.ucbtbyt1(), 64);
    }

    public boolean ucb1fea2() {
        return Util.ConvertFlag(this.data, this.ucbtbyt1(), 32);
    }

    public boolean ucb1fea3() {
        return Util.ConvertFlag(this.data, this.ucbtbyt1(), 16);
    }

    public boolean ucb1fea4() {
        return Util.ConvertFlag(this.data, this.ucbtbyt1(), 8);
    }

    public boolean ucb1fea5() {
        return Util.ConvertFlag(this.data, this.ucbtbyt1(), 4);
    }

    public boolean ucb1fea6() {
        return Util.ConvertFlag(this.data, this.ucbtbyt1(), 2);
    }

    public boolean ucb1fea7() {
        return Util.ConvertFlag(this.data, this.ucbtbyt1(), 1);
    }

    public int ucbtbyt2() {
        return Util.ConvertUnsignedBinary1(this.data, 17);
    }

    public boolean ucb2opt0() {
        return Util.ConvertFlag(this.data, this.ucbtbyt2(), 128);
    }

    public boolean ucb2opt1() {
        return Util.ConvertFlag(this.data, this.ucbtbyt2(), 64);
    }

    public boolean ucb2opt2() {
        return Util.ConvertFlag(this.data, this.ucbtbyt2(), 32);
    }

    public boolean ucb2opt3() {
        return Util.ConvertFlag(this.data, this.ucbtbyt2(), 16);
    }

    public boolean ucb2opt4() {
        return Util.ConvertFlag(this.data, this.ucbtbyt2(), 8);
    }

    public boolean ucb2opt5() {
        return Util.ConvertFlag(this.data, this.ucbtbyt2(), 4);
    }

    public boolean ucb2opt6() {
        return Util.ConvertFlag(this.data, this.ucbtbyt2(), 2);
    }

    public boolean ucb2opt7() {
        return Util.ConvertFlag(this.data, this.ucbtbyt2(), 1);
    }

    public int ucbdvcls() {
        return Util.ConvertUnsignedBinary1(this.data, 18);
    }

    public int ucbtbyt3() {
        return Util.ConvertUnsignedBinary1(this.data, 18);
    }

    public boolean ucb3tape() {
        return Util.ConvertFlag(this.data, this.ucbdvcls(), 128);
    }

    public boolean ucb3comm() {
        return Util.ConvertFlag(this.data, this.ucbdvcls(), 64);
    }

    public boolean ucb3ctc() {
        return Util.ConvertEquateValue(this.data, this.ucbdvcls(), 65);
    }

    public boolean ucb3dacc() {
        return Util.ConvertFlag(this.data, this.ucbdvcls(), 32);
    }

    public boolean ucb3disp() {
        return Util.ConvertFlag(this.data, this.ucbdvcls(), 16);
    }

    public boolean ucb3urec() {
        return Util.ConvertFlag(this.data, this.ucbdvcls(), 8);
    }

    public boolean ucb3char() {
        return Util.ConvertFlag(this.data, this.ucbdvcls(), 4);
    }

    public int ucbuntyp() {
        return Util.ConvertUnsignedBinary1(this.data, 19);
    }

    public int ucbtbyt4() {
        return Util.ConvertUnsignedBinary1(this.data, 19);
    }

    public long ucbextpt() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public int ucbflc() {
        return Util.ConvertUnsignedBinary1(this.data, 20);
    }

    public boolean ucbattp() {
        return Util.ConvertFlag(this.data, this.ucbflc(), 128);
    }

    public boolean ucbitfp() {
        return Util.ConvertFlag(this.data, this.ucbflc(), 64);
    }

    public boolean ucbude() {
        return Util.ConvertFlag(this.data, this.ucbflc(), 32);
    }

    public boolean ucbivrs() {
        return Util.ConvertFlag(this.data, this.ucbflc(), 8);
    }

    public boolean ucbivrr() {
        return Util.ConvertFlag(this.data, this.ucbflc(), 4);
    }

    public boolean ucbddrsw() {
        return Util.ConvertFlag(this.data, this.ucbflc(), 1);
    }

    public int ucbextp() {
        return Util.ConvertUnsignedBinary3(this.data, 21);
    }

    public long ucbvtoc() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public String ucbvoli() {
        return Util.ConvertEbcdic(this.data, 28, 6);
    }

    public int ucbstab() {
        return Util.ConvertUnsignedBinary1(this.data, 34);
    }

    public boolean ucbbsvl() {
        return Util.ConvertFlag(this.data, this.ucbstab(), 128);
    }

    public boolean ucbdvshr() {
        return Util.ConvertFlag(this.data, this.ucbstab(), 128);
    }

    public boolean ucbpgfl() {
        return Util.ConvertFlag(this.data, this.ucbstab(), 64);
    }

    public boolean ucbprsrs() {
        return Util.ConvertFlag(this.data, this.ucbstab(), 32);
    }

    public boolean ucbbalb() {
        return Util.ConvertFlag(this.data, this.ucbstab(), 32);
    }

    public boolean ucbbprv() {
        return Util.ConvertFlag(this.data, this.ucbstab(), 16);
    }

    public boolean ucbbpub() {
        return Util.ConvertFlag(this.data, this.ucbstab(), 8);
    }

    public boolean ucbbstr() {
        return Util.ConvertFlag(this.data, this.ucbstab(), 4);
    }

    public boolean ucbshar() {
        return Util.ConvertFlag(this.data, this.ucbstab(), 2);
    }

    public boolean ucbbnul() {
        return Util.ConvertFlag(this.data, this.ucbstab(), 1);
    }

    public int ucbdmct() {
        return Util.ConvertUnsignedBinary1(this.data, 35);
    }

    public boolean ucbmount() {
        return Util.ConvertFlag(this.data, this.ucbdmct(), 128);
    }

    public int ucbsqc() {
        return Util.ConvertUnsignedBinary1(this.data, 36);
    }

    public int ucbfl4() {
        return Util.ConvertUnsignedBinary1(this.data, 37);
    }

    public boolean ucbmdse1() {
        return Util.ConvertFlag(this.data, this.ucbfl4(), 128);
    }

    public boolean ucbwdav() {
        return Util.ConvertFlag(this.data, this.ucbfl4(), 64);
    }

    public boolean ucbdpavb() {
        return Util.ConvertFlag(this.data, this.ucbfl4(), 32);
    }

    public boolean ucbdpava() {
        return Util.ConvertFlag(this.data, this.ucbfl4(), 16);
    }

    public boolean ucbsdse1() {
        return Util.ConvertFlag(this.data, this.ucbfl4(), 8);
    }

    public boolean ucbdcmbu() {
        return Util.ConvertFlag(this.data, this.ucbfl4(), 4);
    }

    public boolean ucbdpavh() {
        return Util.ConvertFlag(this.data, this.ucbfl4(), 2);
    }

    public int ucbuser() {
        return Util.ConvertUnsignedBinary2(this.data, 38);
    }

    public long ucbbase() {
        return Util.ConvertUnsignedBinary4(this.data, 40);
    }

    public long ucbnexp() {
        return Util.ConvertUnsignedBinary4(this.data, 44);
    }

    public long ucbpavbi() {
        return Util.ConvertUnsignedBinary8(this.data, 48);
    }

    public BigInteger ucbpavbiAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 48);
    }

    public boolean ucbrr() {
        return Util.ConvertFlag(this.data, this.ucbtbyt2(), 32);
    }

    public boolean ucbrps() {
        return Util.ConvertFlag(this.data, this.ucbtbyt2(), 16);
    }

    public boolean ucbrvdev() {
        return Util.ConvertFlag(this.data, this.ucbtbyt2(), 8);
    }

    public boolean ucbrodev() {
        return Util.ConvertFlag(this.data, this.ucbtbyt2(), 4);
    }

    public boolean ucbross() {
        return Util.ConvertFlag(this.data, this.ucbtbyt2(), 2);
    }

    public boolean ucbronser() {
        return Util.ConvertFlag(this.data, this.ucbtbyt2(), 1);
    }

    public int ucbfsct() {
        return Util.ConvertUnsignedBinary2(this.data, 24);
    }

    public int ucbfseq() {
        return Util.ConvertUnsignedBinary2(this.data, 26);
    }

    public String ucbfser() {
        return Util.ConvertEbcdic(this.data, 36, 6);
    }

    public int ucbtfl2() {
        return Util.ConvertUnsignedBinary1(this.data, 42);
    }

    public boolean ucbtxms() {
        return Util.ConvertFlag(this.data, this.ucbtfl2(), 128);
    }

    public boolean ucbtpsf() {
        return Util.ConvertFlag(this.data, this.ucbtfl2(), 64);
    }

    public boolean ucbtvcmp() {
        return Util.ConvertFlag(this.data, this.ucbtfl2(), 32);
    }

    public boolean ucbtlpos() {
        return Util.ConvertFlag(this.data, this.ucbtfl2(), 16);
    }

    public boolean ucbtdmsi() {
        return Util.ConvertFlag(this.data, this.ucbtfl2(), 8);
    }

    public int ucbtfl1() {
        return Util.ConvertUnsignedBinary1(this.data, 43);
    }

    public boolean ucbnltp() {
        return Util.ConvertFlag(this.data, this.ucbtfl1(), 128);
    }

    public boolean ucbnsltp() {
        return Util.ConvertFlag(this.data, this.ucbtfl1(), 64);
    }

    public boolean ucbdqdsp() {
        return Util.ConvertFlag(this.data, this.ucbtfl1(), 32);
    }

    public boolean ucbtfl1s() {
        return Util.ConvertEquateValue(this.data, this.ucbtfl1(), 24);
    }

    public boolean ucbcsl() {
        return Util.ConvertFlag(this.data, this.ucbtfl1(), 8);
    }

    public boolean ucbcslac() {
        return Util.ConvertFlag(this.data, this.ucbtfl1(), 4);
    }

    public boolean ucblkahp() {
        return Util.ConvertFlag(this.data, this.ucbtfl1(), 2);
    }

    public boolean ucbblp() {
        return Util.ConvertFlag(this.data, this.ucbtfl1(), 1);
    }

    public long ucbxtn() {
        return Util.ConvertUnsignedBinary4(this.data, 44);
    }

    public int ucbvopt() {
        return Util.ConvertUnsignedBinary1(this.data, 44);
    }

    public boolean ucbesv() {
        return Util.ConvertFlag(this.data, this.ucbvopt(), 128);
    }

    public boolean ucbeva() {
        return Util.ConvertFlag(this.data, this.ucbvopt(), 64);
    }

    public boolean ucbesvc() {
        return Util.ConvertFlag(this.data, this.ucbvopt(), 32);
    }

    public boolean ucberpc() {
        return Util.ConvertFlag(this.data, this.ucbvopt(), 16);
    }

    public boolean ucbesve() {
        return Util.ConvertFlag(this.data, this.ucbvopt(), 8);
    }

    public boolean ucbperr() {
        return Util.ConvertFlag(this.data, this.ucbvopt(), 4);
    }

    public int ucbxtnb() {
        return Util.ConvertUnsignedBinary3(this.data, 45);
    }

    public int ucbmt() {
        return Util.ConvertUnsignedBinary2(this.data, 48);
    }

    public int ucbctd() {
        return Util.ConvertUnsignedBinary2(this.data, 48);
    }

    public int ucbobrid() {
        return Util.ConvertUnsignedBinary1(this.data, 50);
    }

    public int ucbmdrid() {
        return Util.ConvertUnsignedBinary1(this.data, 51);
    }

    public int ucbtr() {
        return Util.ConvertUnsignedBinary1(this.data, 52);
    }

    public int ucbmtfl1() {
        return Util.ConvertUnsignedBinary1(this.data, 52);
    }

    public boolean ucbmtdsm() {
        return Util.ConvertFlag(this.data, this.ucbmtfl1(), 128);
    }

    public boolean ucbmtkep() {
        return Util.ConvertFlag(this.data, this.ucbmtfl1(), 64);
    }

    public boolean ucbmtret() {
        return Util.ConvertFlag(this.data, this.ucbmtfl1(), 32);
    }

    public int ucbtw() {
        return Util.ConvertUnsignedBinary1(this.data, 53);
    }

    public int ucbsio() {
        return Util.ConvertUnsignedBinary2(this.data, 54);
    }

    public int ucbpr() {
        return Util.ConvertUnsignedBinary1(this.data, 56);
    }

    public int ucbpw() {
        return Util.ConvertUnsignedBinary1(this.data, 57);
    }

    public String ucbser() {
        return Util.ConvertEbcdic(this.data, 58, 6);
    }

    public int ucbnb() {
        return Util.ConvertUnsignedBinary1(this.data, 58);
    }

    public String ucbms() {
        return Util.ConvertEbcdic(this.data, 59, 1);
    }

    public int ucberg() {
        return Util.ConvertUnsignedBinary2(this.data, 60);
    }

    public int ucbcln() {
        return Util.ConvertUnsignedBinary2(this.data, 62);
    }

    public boolean ucbd1600() {
        return Util.ConvertFlag(this.data, this.ucbtbyt1(), 4);
    }

    public boolean ucbd6250() {
        return Util.ConvertFlag(this.data, this.ucbtbyt1(), 2);
    }

    public boolean ucbdudn1() {
        return Util.ConvertFlag(this.data, this.ucbtbyt2(), 32);
    }

    public boolean ucbdudn2() {
        return Util.ConvertFlag(this.data, this.ucbtbyt2(), 16);
    }

    public boolean ucbrwtau() {
        return Util.ConvertFlag(this.data, this.ucbtbyt2(), 8);
    }

    public boolean ucbcompa() {
        return Util.ConvertFlag(this.data, this.ucbtbyt2(), 4);
    }

    public boolean ucb3400() {
        return Util.ConvertEquateValue(this.data, this.ucbtbyt4(), 3);
    }

    public boolean ucb3423() {
        return Util.ConvertEquateValue(this.data, this.ucbtbyt4(), 130);
    }

    public boolean ucb3480() {
        return Util.ConvertEquateValue(this.data, this.ucbtbyt4(), 128);
    }

    public boolean ucb3490() {
        return Util.ConvertEquateValue(this.data, this.ucbtbyt4(), 129);
    }

    public boolean ucb3591() {
        return Util.ConvertEquateValue(this.data, this.ucbtbyt4(), 131);
    }

    public long ucbxtadr() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public long ucbiosba() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public long ucbapub() {
        return Util.ConvertUnsignedBinary4(this.data, 28);
    }

    public int ucbstart() {
        return Util.ConvertUnsignedBinary2(this.data, 24);
    }

    public int ucbopen() {
        return Util.ConvertUnsignedBinary1(this.data, 26);
    }

    public int ucbgcb() {
        return Util.ConvertUnsignedBinary1(this.data, 27);
    }

    public long ucbteb() {
        return Util.ConvertUnsignedBinary4(this.data, 28);
    }

    public long ucbsns() {
        return Util.ConvertUnsignedBinary4(this.data, 32);
    }

    public long ucbbta() {
        return Util.ConvertUnsignedBinary4(this.data, 36);
    }

    public int ucbdi() {
        return Util.ConvertUnsignedBinary1(this.data, 36);
    }

    public int ucbbtb() {
        return Util.ConvertUnsignedBinary3(this.data, 37);
    }

    public int ucbaof() {
        return Util.ConvertUnsignedBinary2(this.data, 24);
    }

    public int ucbaof1() {
        return Util.ConvertUnsignedBinary1(this.data, 24);
    }

    public boolean ucbofmcr() {
        return Util.ConvertFlag(this.data, this.ucbaof1(), 128);
    }

    public boolean ucbofsp() {
        return Util.ConvertFlag(this.data, this.ucbaof1(), 64);
    }

    public boolean ucbofnl() {
        return Util.ConvertFlag(this.data, this.ucbaof1(), 32);
    }

    public boolean ucbofptr() {
        return Util.ConvertFlag(this.data, this.ucbaof1(), 16);
    }

    public boolean ucbrsv65() {
        return Util.ConvertFlag(this.data, this.ucbaof1(), 8);
    }

    public boolean ucbrsv66() {
        return Util.ConvertFlag(this.data, this.ucbaof1(), 4);
    }

    public boolean ucbrsv67() {
        return Util.ConvertFlag(this.data, this.ucbaof1(), 2);
    }

    public boolean ucbrsv68() {
        return Util.ConvertFlag(this.data, this.ucbaof1(), 1);
    }

    public int ucbaof2() {
        return Util.ConvertUnsignedBinary1(this.data, 25);
    }

    public boolean ucbrsv69() {
        return Util.ConvertFlag(this.data, this.ucbaof2(), 128);
    }

    public boolean ucbrsv70() {
        return Util.ConvertFlag(this.data, this.ucbaof2(), 64);
    }

    public boolean ucbrsv71() {
        return Util.ConvertFlag(this.data, this.ucbaof2(), 32);
    }

    public boolean ucbrsv72() {
        return Util.ConvertFlag(this.data, this.ucbaof2(), 16);
    }

    public boolean ucbrsv73() {
        return Util.ConvertFlag(this.data, this.ucbaof2(), 8);
    }

    public boolean ucbrsv74() {
        return Util.ConvertFlag(this.data, this.ucbaof2(), 4);
    }

    public boolean ucbrsv75() {
        return Util.ConvertFlag(this.data, this.ucbaof2(), 2);
    }

    public boolean ucbrsv76() {
        return Util.ConvertFlag(this.data, this.ucbaof2(), 1);
    }

    public int ucbatnct() {
        return Util.ConvertUnsignedBinary1(this.data, 26);
    }

    public boolean ucboltep() {
        return Util.ConvertFlag(this.data, this.ucbgcb(), 128);
    }

    public boolean ucbrtiac() {
        return Util.ConvertFlag(this.data, this.ucbgcb(), 8);
    }

    public boolean ucbripnd() {
        return Util.ConvertFlag(this.data, this.ucbgcb(), 4);
    }

    public boolean ucbskpfg() {
        return Util.ConvertFlag(this.data, this.ucbgcb(), 2);
    }

    public boolean ucbatrcd() {
        return Util.ConvertFlag(this.data, this.ucbgcb(), 1);
    }

    public long ucbirb() {
        return Util.ConvertUnsignedBinary4(this.data, 28);
    }

    public int ucbgraf() {
        return Util.ConvertUnsignedBinary1(this.data, 28);
    }

    public boolean ucboip() {
        return Util.ConvertFlag(this.data, this.ucbgraf(), 128);
    }

    public boolean ucbdro() {
        return Util.ConvertFlag(this.data, this.ucbgraf(), 64);
    }

    public boolean ucbdrno() {
        return Util.ConvertFlag(this.data, this.ucbgraf(), 32);
    }

    public boolean ucbbtam() {
        return Util.ConvertFlag(this.data, this.ucbgraf(), 16);
    }

    public boolean ucbupm() {
        return Util.ConvertFlag(this.data, this.ucbgraf(), 8);
    }

    public boolean ucbrpnd() {
        return Util.ConvertFlag(this.data, this.ucbgraf(), 4);
    }

    public boolean ucbdwnr() {
        return Util.ConvertFlag(this.data, this.ucbgraf(), 2);
    }

    public boolean ucbrv039() {
        return Util.ConvertFlag(this.data, this.ucbgraf(), 1);
    }

    public int ucbirba() {
        return Util.ConvertUnsignedBinary3(this.data, 29);
    }

    public long ucbldnca() {
        return Util.ConvertUnsignedBinary4(this.data, 32);
    }

    public long ucbrdyq() {
        return Util.ConvertUnsignedBinary4(this.data, 32);
    }

    public int ucbinrln() {
        return Util.ConvertUnsignedBinary1(this.data, 32);
    }

    public int ucbirln() {
        return Util.ConvertUnsignedBinary1(this.data, 32);
    }

    public int ucbldncb() {
        return Util.ConvertUnsignedBinary3(this.data, 33);
    }

    public int ucbrdyqa() {
        return Util.ConvertUnsignedBinary3(this.data, 33);
    }

    public long ucbctlnk() {
        return Util.ConvertUnsignedBinary4(this.data, 36);
    }

    public int ucbrln() {
        return Util.ConvertUnsignedBinary1(this.data, 36);
    }

    public int ucbctlna() {
        return Util.ConvertUnsignedBinary3(this.data, 37);
    }

    public long ucbicncb() {
        return Util.ConvertUnsignedBinary4(this.data, 28);
    }

    public boolean ucb3791l() {
        return Util.ConvertEquateValue(this.data, this.ucbtbyt4(), 241);
    }

    public boolean ucb42ad1() {
        return Util.ConvertEquateValue(this.data, this.ucbtbyt4(), 17);
    }

    public long ucbctcad() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public long ucbctcal() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public int ucbctcf1() {
        return Util.ConvertUnsignedBinary1(this.data, 28);
    }

    public boolean ucbctc80() {
        return Util.ConvertFlag(this.data, this.ucbctcf1(), 128);
    }

    public long ucbctcwa() {
        return Util.ConvertUnsignedBinary4(this.data, 32);
    }

    public long ucbctcf2() {
        return Util.ConvertUnsignedBinary4(this.data, 36);
    }

    public int ucbcf2b0() {
        return Util.ConvertUnsignedBinary1(this.data, 36);
    }

    public boolean ucbcclaw() {
        return Util.ConvertFlag(this.data, this.ucbcf2b0(), 128);
    }

    public boolean ucbnormf() {
        return Util.ConvertFlag(this.data, this.ucbcf2b0(), 128);
    }

    public boolean ucbcabyp() {
        return Util.ConvertFlag(this.data, this.ucbcf2b0(), 64);
    }

    public boolean ucbcemua() {
        return Util.ConvertFlag(this.data, this.ucbcf2b0(), 32);
    }

    public boolean ucbcdiag() {
        return Util.ConvertFlag(this.data, this.ucbcf2b0(), 16);
    }

    public int ucbcf2b1() {
        return Util.ConvertUnsignedBinary1(this.data, 37);
    }

    public int ucbcf2b2() {
        return Util.ConvertUnsignedBinary1(this.data, 38);
    }

    public int ucbcdcmd() {
        return Util.ConvertUnsignedBinary1(this.data, 39);
    }

    public boolean ucbpctc() {
        return Util.ConvertEquateValue(this.data, this.ucbtbyt4(), 0);
    }

    public boolean ucbsctc() {
        return Util.ConvertEquateValue(this.data, this.ucbtbyt4(), 1);
    }

    public boolean ucbbctc() {
        return Util.ConvertEquateValue(this.data, this.ucbtbyt4(), 2);
    }

    public boolean ucbrs6k() {
        return Util.ConvertEquateValue(this.data, this.ucbtbyt4(), 3);
    }

    public boolean ucb3172() {
        return Util.ConvertEquateValue(this.data, this.ucbtbyt4(), 4);
    }

    public boolean ucbosa() {
        return Util.ConvertEquateValue(this.data, this.ucbtbyt4(), 5);
    }

    public boolean ucbosad() {
        return Util.ConvertEquateValue(this.data, this.ucbtbyt4(), 6);
    }

    public boolean ucbiqd() {
        return Util.ConvertEquateValue(this.data, this.ucbtbyt4(), 7);
    }

    public boolean ucbosn() {
        return Util.ConvertEquateValue(this.data, this.ucbtbyt4(), 8);
    }

    public boolean ucbosx() {
        return Util.ConvertEquateValue(this.data, this.ucbtbyt4(), 9);
    }

    public boolean ucbosm() {
        return Util.ConvertEquateValue(this.data, this.ucbtbyt4(), 10);
    }

    public boolean ucbosaf() {
        return Util.ConvertEquateValue(this.data, this.ucbtbyt4(), 15);
    }

    public boolean ucbfctc() {
        return Util.ConvertEquateValue(this.data, this.ucbtbyt4(), 32);
    }

    public boolean ucbfbrc() {
        return Util.ConvertEquateValue(this.data, this.ucbtbyt4(), 33);
    }

    public static Ucb create(byte[] Data2, int offset, int length) {
        return new Ucb(Data2, offset, length);
    }

    static enum Field {
        ucbjbnr(0, 1),
        ucbfl5(1, 1),
        ucbid(2, 1),
        ucbstat(3, 1),
        ucbchan(4, 2),
        ucbsfls(6, 2),
        ucbfla(6, 1),
        ucbflb(7, 1),
        ucbnxucb(8, 4),
        ucbwgt(12, 1),
        ucbname(13, 3),
        ucbtyp(16, 4),
        ucbtbyt1(16, 1),
        ucbtbyt2(17, 1),
        ucbdvcls(18, 1),
        ucbtbyt3(18, 1),
        ucbuntyp(19, 1),
        ucbtbyt4(19, 1),
        ucbextpt(20, 4),
        ucbflc(20, 1),
        ucbextp(21, 3),
        ucbvtoc(24, 4),
        ucbvoli(28, 6),
        ucbstab(34, 1),
        ucbdmct(35, 1),
        ucbsqc(36, 1),
        ucbfl4(37, 1),
        ucbuser(38, 2),
        ucbbase(40, 4),
        ucbnexp(44, 4),
        ucbpavbi(48, 8),
        ucbfsct(24, 2),
        ucbfseq(26, 2),
        ucbfser(36, 6),
        ucbtfl2(42, 1),
        ucbtfl1(43, 1),
        ucbxtn(44, 4),
        ucbvopt(44, 1),
        ucbxtnb(45, 3),
        ucbmt(48, 2),
        ucbctd(48, 2),
        ucbobrid(50, 1),
        ucbmdrid(51, 1),
        ucbtr(52, 1),
        ucbmtfl1(52, 1),
        ucbtw(53, 1),
        ucbsio(54, 2),
        ucbpr(56, 1),
        ucbpw(57, 1),
        ucbser(58, 6),
        ucbnb(58, 1),
        ucbms(59, 1),
        ucberg(60, 2),
        ucbcln(62, 2),
        ucbxtadr(24, 4),
        ucbiosba(24, 4),
        ucbapub(28, 4),
        ucbstart(24, 2),
        ucbopen(26, 1),
        ucbgcb(27, 1),
        ucbteb(28, 4),
        ucbsns(32, 4),
        ucbbta(36, 4),
        ucbdi(36, 1),
        ucbbtb(37, 3),
        ucbaof(24, 2),
        ucbaof1(24, 1),
        ucbaof2(25, 1),
        ucbatnct(26, 1),
        ucbirb(28, 4),
        ucbgraf(28, 1),
        ucbirba(29, 3),
        ucbldnca(32, 4),
        ucbrdyq(32, 4),
        ucbinrln(32, 1),
        ucbirln(32, 1),
        ucbldncb(33, 3),
        ucbrdyqa(33, 3),
        ucbctlnk(36, 4),
        ucbrln(36, 1),
        ucbctlna(37, 3),
        ucbicncb(28, 4),
        ucbctcad(24, 4),
        ucbctcal(24, 4),
        ucbctcf1(28, 1),
        ucbctcwa(32, 4),
        ucbctcf2(36, 4),
        ucbcf2b0(36, 1),
        ucbcf2b1(37, 1),
        ucbcf2b2(38, 1),
        ucbcdcmd(39, 1);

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

