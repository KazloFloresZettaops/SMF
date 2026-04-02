/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.internal;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;

public final class Deb
extends SmfData {
    public static final int DEBEOENP = 15;
    public static final int DEBPGFX = 128;
    public static final int DEBSIOX = 64;
    public static final int DEBIOVR = 32;
    public static final int DEBFIX = 16;
    public static final int DEBSIONP = 15;
    public static final int DEBPCINP = 15;
    public static final int DEBESMVR = 128;
    public static final int DEBCENP = 15;
    public static final int DEBXCENP = 15;
    public static final int DEBAMNON = 0;
    public static final int DEBAMVSM = 1;
    public static final int DEBAMXCP = 2;
    public static final int DEBAMTCM = 4;
    public static final int DEBAMGAM = 8;
    public static final int DEBAMTAM = 16;
    public static final int DEBAMBPM = 32;
    public static final int DEBAMSAM = 32;
    public static final int DEBAMBDM = 64;
    public static final int DEBAMISM = 128;
    public static final int DEBAMSUB = 129;
    public static final int DEBAMVTM = 130;
    public static final int DEBAMTAP = 132;
    public static final int DEBTAMID = 0;
    public static final int DEBVAMID = 15;
    public static final int DEBDISP = 192;
    public static final int DEBDSOLD = 64;
    public static final int DEBDSMOD = 128;
    public static final int DEBDSNEW = 192;
    public static final int DEBEOF = 32;
    public static final int DEBRLSE = 16;
    public static final int DEBDCB = 8;
    public static final int DEBSPLIT = 4;
    public static final int DEBLABEL = 2;
    public static final int DEBRERR = 1;
    public static final int DEBABEND = 128;
    public static final int DEBPOSIT = 48;
    public static final int DEBRERED = 16;
    public static final int DEBLEAVE = 48;
    public static final int DEBACCS = 15;
    public static final int DEBINPUT = 0;
    public static final int DEBOUTPT = 15;
    public static final int DEBXTEND = 14;
    public static final int DEBINOUT = 3;
    public static final int DEBOUTIN = 7;
    public static final int DEBOTINX = 6;
    public static final int DEBRDBCK = 1;
    public static final int DEBUPDAT = 4;
    public static final int DEBPWCKD = 128;
    public static final int DEBEOFDF = 64;
    public static final int DEBRSIOA = 32;
    public static final int DEBEXCPA = 16;
    public static final int DEBCINDI = 8;
    public static final int DEBF1CEV = 4;
    public static final int DEBAPFIN = 2;
    public static final int DEBXTNIN = 1;
    public static final int DEBIOPAV = 128;
    public static final int DEBVCR = 64;
    public static final int DEBVNRI = 32;
    public static final int DEBVCRE = 16;
    public static final int DEBVRLS = 8;
    public static final int DEBDSCMP = 8;
    public static final int DEBDSNCP = 4;
    public static final int DEB31UCB = 2;
    public static final int DEBTVS = 1;
    public static final int DEBMTDN4 = 211;
    public static final int DEBMTDN3 = 195;
    public static final int DEBMTDN2 = 203;
    public static final int DEBM7DN0 = 3;
    public static final int DEBM7DN1 = 67;
    public static final int DEBM7DN2 = 131;
    public static final int DEBMSTWI = 195;
    public static final int DEBMTRF0 = 128;
    public static final int DEBMTRF1 = 64;
    public static final int DEBMTWI = 32;
    public static final int DEBMINHS = 16;
    public static final int DEBMCOMP = 8;
    public static final int DEBCMPAC = 8;
    public static final int DEBM3424 = 2;
    public static final int DEBM9348 = 2;
    public static final int DEBMINHE = 1;
    public static final int DEBM6250 = 194;
    public static final int DEBM1600 = 66;
    public static final int DEBM4TRK = 194;
    public static final int DEBM2TRK = 130;
    public static final int DEBM1TRK = 66;
    public static final int DEBMULTI = 128;
    public static final int DEBDSOPN = 64;
    public static final int DEBVAMSG = 32;
    public static final int DEBSECVL = 16;

    private Deb(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public long debeoea() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public int debeoeab() {
        return Util.ConvertUnsignedBinary1(this.data, 0);
    }

    public int debeoead() {
        return Util.ConvertUnsignedBinary3(this.data, 1);
    }

    public long debsioa() {
        return Util.ConvertUnsignedBinary4(this.data, 4);
    }

    public int debsioab() {
        return Util.ConvertUnsignedBinary1(this.data, 4);
    }

    public boolean debpgfx() {
        return Util.ConvertFlag(this.data, this.debsioab(), 128);
    }

    public boolean debsiox() {
        return Util.ConvertFlag(this.data, this.debsioab(), 64);
    }

    public boolean debiovr() {
        return Util.ConvertFlag(this.data, this.debsioab(), 32);
    }

    public boolean debfix() {
        return Util.ConvertFlag(this.data, this.debsioab(), 16);
    }

    public int debsioad() {
        return Util.ConvertUnsignedBinary3(this.data, 5);
    }

    public long debpcia() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public int debpciab() {
        return Util.ConvertUnsignedBinary1(this.data, 8);
    }

    public int debpciad() {
        return Util.ConvertUnsignedBinary3(this.data, 9);
    }

    public long debcea() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public int debceab() {
        return Util.ConvertUnsignedBinary1(this.data, 12);
    }

    public boolean debesmvr() {
        return Util.ConvertFlag(this.data, this.debceab(), 128);
    }

    public int debcead() {
        return Util.ConvertUnsignedBinary3(this.data, 13);
    }

    public long debxcea() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public int debxceab() {
        return Util.ConvertUnsignedBinary1(this.data, 16);
    }

    public int debxcead() {
        return Util.ConvertUnsignedBinary3(this.data, 17);
    }

    public long debprefx() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public int debwkara() {
        return Util.ConvertUnsignedBinary1(this.data, 20);
    }

    public long debdscba() {
        return Util.ConvertUnsignedBinary7(this.data, 21);
    }

    public long debxtnp() {
        return Util.ConvertUnsignedBinary4(this.data, 28);
    }

    public long debdcbmk() {
        return Util.ConvertUnsignedBinary4(this.data, 28);
    }

    public int deblngth() {
        return Util.ConvertUnsignedBinary1(this.data, 32);
    }

    public int debamtyp() {
        return Util.ConvertUnsignedBinary1(this.data, 33);
    }

    public boolean debamnon() {
        return Util.ConvertEquateValue(this.data, this.debamtyp(), 0);
    }

    public boolean debamvsm() {
        return Util.ConvertEquateValue(this.data, this.debamtyp(), 1);
    }

    public boolean debamxcp() {
        return Util.ConvertEquateValue(this.data, this.debamtyp(), 2);
    }

    public boolean debamtcm() {
        return Util.ConvertEquateValue(this.data, this.debamtyp(), 4);
    }

    public boolean debamgam() {
        return Util.ConvertEquateValue(this.data, this.debamtyp(), 8);
    }

    public boolean debamtam() {
        return Util.ConvertEquateValue(this.data, this.debamtyp(), 16);
    }

    public boolean debambpm() {
        return Util.ConvertEquateValue(this.data, this.debamtyp(), 32);
    }

    public boolean debamsam() {
        return Util.ConvertEquateValue(this.data, this.debamtyp(), 32);
    }

    public boolean debambdm() {
        return Util.ConvertEquateValue(this.data, this.debamtyp(), 64);
    }

    public boolean debamism() {
        return Util.ConvertEquateValue(this.data, this.debamtyp(), 128);
    }

    public boolean debamsub() {
        return Util.ConvertEquateValue(this.data, this.debamtyp(), 129);
    }

    public boolean debamvtm() {
        return Util.ConvertEquateValue(this.data, this.debamtyp(), 130);
    }

    public boolean debamtap() {
        return Util.ConvertEquateValue(this.data, this.debamtyp(), 132);
    }

    public int debtblof() {
        return Util.ConvertUnsignedBinary2(this.data, 34);
    }

    public long debtcbad() {
        return Util.ConvertUnsignedBinary4(this.data, 36);
    }

    public int debamid() {
        return Util.ConvertUnsignedBinary1(this.data, 36);
    }

    public boolean debtamid() {
        return Util.ConvertEquateValue(this.data, this.debamid(), 0);
    }

    public boolean debvamid() {
        return Util.ConvertEquateValue(this.data, this.debamid(), 15);
    }

    public int debnmsub() {
        return Util.ConvertUnsignedBinary1(this.data, 36);
    }

    public int debtcbb() {
        return Util.ConvertUnsignedBinary3(this.data, 37);
    }

    public long debdebad() {
        return Util.ConvertUnsignedBinary4(this.data, 40);
    }

    public int debamlng() {
        return Util.ConvertUnsignedBinary1(this.data, 40);
    }

    public int debdebb() {
        return Util.ConvertUnsignedBinary3(this.data, 41);
    }

    public long debirbad() {
        return Util.ConvertUnsignedBinary4(this.data, 44);
    }

    public int deboflgs() {
        return Util.ConvertUnsignedBinary1(this.data, 44);
    }

    public boolean debdsold() {
        return Util.ConvertEquateValue(this.data, this.deboflgs(), 64, 192);
    }

    public boolean debdsmod() {
        return Util.ConvertEquateValue(this.data, this.deboflgs(), 128, 192);
    }

    public boolean debdsnew() {
        return Util.ConvertEquateValue(this.data, this.deboflgs(), 192, 192);
    }

    public boolean debeof() {
        return Util.ConvertFlag(this.data, this.deboflgs(), 32);
    }

    public boolean debrlse() {
        return Util.ConvertFlag(this.data, this.deboflgs(), 16);
    }

    public boolean debdcb() {
        return Util.ConvertFlag(this.data, this.deboflgs(), 8);
    }

    public boolean debsplit() {
        return Util.ConvertFlag(this.data, this.deboflgs(), 4);
    }

    public boolean deblabel() {
        return Util.ConvertFlag(this.data, this.deboflgs(), 2);
    }

    public boolean debrerr() {
        return Util.ConvertFlag(this.data, this.deboflgs(), 1);
    }

    public int debirbb() {
        return Util.ConvertUnsignedBinary3(this.data, 45);
    }

    public int debopatb() {
        return Util.ConvertUnsignedBinary1(this.data, 48);
    }

    public boolean debabend() {
        return Util.ConvertFlag(this.data, this.debopatb(), 128);
    }

    public boolean debrered() {
        return Util.ConvertEquateValue(this.data, this.debopatb(), 16, 48);
    }

    public boolean debleave() {
        return Util.ConvertEquateValue(this.data, this.debopatb(), 48, 48);
    }

    public boolean debinput() {
        return Util.ConvertEquateValue(this.data, this.debopatb(), 0, 15);
    }

    public boolean deboutpt() {
        return Util.ConvertEquateValue(this.data, this.debopatb(), 15, 15);
    }

    public boolean debxtend() {
        return Util.ConvertEquateValue(this.data, this.debopatb(), 14, 15);
    }

    public boolean debinout() {
        return Util.ConvertEquateValue(this.data, this.debopatb(), 3, 15);
    }

    public boolean deboutin() {
        return Util.ConvertEquateValue(this.data, this.debopatb(), 7, 15);
    }

    public boolean debotinx() {
        return Util.ConvertEquateValue(this.data, this.debopatb(), 6, 15);
    }

    public boolean debrdbck() {
        return Util.ConvertEquateValue(this.data, this.debopatb(), 1, 15);
    }

    public boolean debupdat() {
        return Util.ConvertEquateValue(this.data, this.debopatb(), 4, 15);
    }

    public int debqscnt() {
        return Util.ConvertUnsignedBinary1(this.data, 49);
    }

    public int debflgs1() {
        return Util.ConvertUnsignedBinary1(this.data, 50);
    }

    public boolean debpwckd() {
        return Util.ConvertFlag(this.data, this.debflgs1(), 128);
    }

    public boolean debeofdf() {
        return Util.ConvertFlag(this.data, this.debflgs1(), 64);
    }

    public boolean debrsioa() {
        return Util.ConvertFlag(this.data, this.debflgs1(), 32);
    }

    public boolean debexcpa() {
        return Util.ConvertFlag(this.data, this.debflgs1(), 16);
    }

    public boolean debcindi() {
        return Util.ConvertFlag(this.data, this.debflgs1(), 8);
    }

    public boolean debf1cev() {
        return Util.ConvertFlag(this.data, this.debflgs1(), 4);
    }

    public boolean debapfin() {
        return Util.ConvertFlag(this.data, this.debflgs1(), 2);
    }

    public boolean debxtnin() {
        return Util.ConvertFlag(this.data, this.debflgs1(), 1);
    }

    public int debflgs2() {
        return Util.ConvertUnsignedBinary1(this.data, 51);
    }

    public boolean debiopav() {
        return Util.ConvertFlag(this.data, this.debflgs2(), 128);
    }

    public boolean debvcr() {
        return Util.ConvertFlag(this.data, this.debflgs2(), 64);
    }

    public boolean debvnri() {
        return Util.ConvertFlag(this.data, this.debflgs2(), 32);
    }

    public boolean debvcre() {
        return Util.ConvertFlag(this.data, this.debflgs2(), 16);
    }

    public boolean debvrls() {
        return Util.ConvertFlag(this.data, this.debflgs2(), 8);
    }

    public boolean debdscmp() {
        return Util.ConvertFlag(this.data, this.debflgs2(), 8);
    }

    public boolean debdsncp() {
        return Util.ConvertFlag(this.data, this.debflgs2(), 4);
    }

    public boolean deb31ucb() {
        return Util.ConvertFlag(this.data, this.debflgs2(), 2);
    }

    public boolean debtvs() {
        return Util.ConvertFlag(this.data, this.debflgs2(), 1);
    }

    public long debusrpg() {
        return Util.ConvertUnsignedBinary4(this.data, 52);
    }

    public int debnmext() {
        return Util.ConvertUnsignedBinary1(this.data, 52);
    }

    public int debusrpb() {
        return Util.ConvertUnsignedBinary3(this.data, 53);
    }

    public long debrrq() {
        return Util.ConvertUnsignedBinary4(this.data, 56);
    }

    public long debecbad() {
        return Util.ConvertUnsignedBinary4(this.data, 56);
    }

    public int debprior() {
        return Util.ConvertUnsignedBinary1(this.data, 56);
    }

    public int debecbb() {
        return Util.ConvertUnsignedBinary3(this.data, 57);
    }

    public long debdcbad() {
        return Util.ConvertUnsignedBinary4(this.data, 60);
    }

    public int debprotg() {
        return Util.ConvertUnsignedBinary1(this.data, 60);
    }

    public int debdebid() {
        return Util.ConvertUnsignedBinary1(this.data, 60);
    }

    public int debdcbb() {
        return Util.ConvertUnsignedBinary3(this.data, 61);
    }

    public long debappad() {
        return Util.ConvertUnsignedBinary4(this.data, 64);
    }

    public int debexscl() {
        return Util.ConvertUnsignedBinary1(this.data, 64);
    }

    public int debappb() {
        return Util.ConvertUnsignedBinary3(this.data, 65);
    }

    public long debsucba() {
        return Util.ConvertUnsignedBinary4(this.data, 68);
    }

    public int debsdvm() {
        return Util.ConvertUnsignedBinary1(this.data, 68);
    }

    public boolean debmtdn4() {
        return Util.ConvertEquateValue(this.data, this.debsdvm(), 211);
    }

    public boolean debmtdn3() {
        return Util.ConvertEquateValue(this.data, this.debsdvm(), 195);
    }

    public boolean debmtdn2() {
        return Util.ConvertEquateValue(this.data, this.debsdvm(), 203);
    }

    public boolean debm7dn0() {
        return Util.ConvertEquateValue(this.data, this.debsdvm(), 3);
    }

    public boolean debm7dn1() {
        return Util.ConvertEquateValue(this.data, this.debsdvm(), 67);
    }

    public boolean debm7dn2() {
        return Util.ConvertEquateValue(this.data, this.debsdvm(), 131);
    }

    public boolean debmstwi() {
        return Util.ConvertEquateValue(this.data, this.debsdvm(), 195);
    }

    public boolean debmtrf0() {
        return Util.ConvertEquateValue(this.data, this.debsdvm(), 128);
    }

    public boolean debmtrf1() {
        return Util.ConvertEquateValue(this.data, this.debsdvm(), 64);
    }

    public boolean debmtwi() {
        return Util.ConvertEquateValue(this.data, this.debsdvm(), 32);
    }

    public boolean debminhs() {
        return Util.ConvertEquateValue(this.data, this.debsdvm(), 16);
    }

    public boolean debmcomp() {
        return Util.ConvertEquateValue(this.data, this.debsdvm(), 8);
    }

    public boolean debcmpac() {
        return Util.ConvertEquateValue(this.data, this.debsdvm(), 8);
    }

    public boolean debm3424() {
        return Util.ConvertEquateValue(this.data, this.debsdvm(), 2);
    }

    public boolean debm9348() {
        return Util.ConvertEquateValue(this.data, this.debsdvm(), 2);
    }

    public boolean debminhe() {
        return Util.ConvertEquateValue(this.data, this.debsdvm(), 1);
    }

    public boolean debm6250() {
        return Util.ConvertEquateValue(this.data, this.debsdvm(), 194);
    }

    public boolean debm1600() {
        return Util.ConvertEquateValue(this.data, this.debsdvm(), 66);
    }

    public boolean debm4trk() {
        return Util.ConvertEquateValue(this.data, this.debsdvm(), 194);
    }

    public boolean debm2trk() {
        return Util.ConvertEquateValue(this.data, this.debsdvm(), 130);
    }

    public boolean debm1trk() {
        return Util.ConvertEquateValue(this.data, this.debsdvm(), 66);
    }

    public int debsucbb() {
        return Util.ConvertUnsignedBinary3(this.data, 69);
    }

    public long debdeved() {
        return Util.ConvertUnsignedBinary4(this.data, 72);
    }

    public int debsdvmx() {
        return Util.ConvertUnsignedBinary1(this.data, 72);
    }

    public long debdvedx() {
        return Util.ConvertUnsignedBinary4(this.data, 76);
    }

    public long debrdcb() {
        return Util.ConvertUnsignedBinary4(this.data, 72);
    }

    public int debrsv06() {
        return Util.ConvertUnsignedBinary1(this.data, 72);
    }

    public int debrdcba() {
        return Util.ConvertUnsignedBinary3(this.data, 73);
    }

    public long debpdcb() {
        return Util.ConvertUnsignedBinary4(this.data, 76);
    }

    public int debrsv07() {
        return Util.ConvertUnsignedBinary1(this.data, 76);
    }

    public int debpdcba() {
        return Util.ConvertUnsignedBinary3(this.data, 77);
    }

    public long debwdcb() {
        return Util.ConvertUnsignedBinary4(this.data, 80);
    }

    public int debrsv08() {
        return Util.ConvertUnsignedBinary1(this.data, 80);
    }

    public int debwdcba() {
        return Util.ConvertUnsignedBinary3(this.data, 81);
    }

    public int debvolac() {
        return Util.ConvertUnsignedBinary1(this.data, 72);
    }

    public int debdssql() {
        return Util.ConvertUnsignedBinary1(this.data, 73);
    }

    public int debvsequ() {
        return Util.ConvertUnsignedBinary1(this.data, 74);
    }

    public int debeamfg() {
        return Util.ConvertUnsignedBinary1(this.data, 75);
    }

    public boolean debmulti() {
        return Util.ConvertFlag(this.data, this.debeamfg(), 128);
    }

    public boolean debdsopn() {
        return Util.ConvertFlag(this.data, this.debeamfg(), 64);
    }

    public boolean debvamsg() {
        return Util.ConvertFlag(this.data, this.debeamfg(), 32);
    }

    public boolean debsecvl() {
        return Util.ConvertFlag(this.data, this.debeamfg(), 16);
    }

    public long debdsid() {
        return Util.ConvertUnsignedBinary8(this.data, 76);
    }

    public BigInteger debdsidAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 76);
    }

    public long debexdte() {
        return Util.ConvertUnsignedBinary6(this.data, 76);
    }

    public int debwtpti() {
        return Util.ConvertUnsignedBinary1(this.data, 82);
    }

    public int debrv008() {
        return Util.ConvertUnsignedBinary1(this.data, 83);
    }

    public long debeod() {
        return Util.ConvertUnsignedBinary4(this.data, 84);
    }

    public long debboe() {
        return Util.ConvertUnsignedBinary4(this.data, 84);
    }

    public int debeodtt() {
        return Util.ConvertUnsignedBinary1(this.data, 85);
    }

    public int debboett() {
        return Util.ConvertUnsignedBinary1(this.data, 85);
    }

    public int debeodss() {
        return Util.ConvertUnsignedBinary1(this.data, 87);
    }

    public int debboess() {
        return Util.ConvertUnsignedBinary1(this.data, 87);
    }

    public static Deb create(byte[] Data2, int offset, int length) {
        return new Deb(Data2, offset, length);
    }

    static enum Field {
        debeoea(0, 4),
        debeoeab(0, 1),
        debeoead(1, 3),
        debsioa(4, 4),
        debsioab(4, 1),
        debsioad(5, 3),
        debpcia(8, 4),
        debpciab(8, 1),
        debpciad(9, 3),
        debcea(12, 4),
        debceab(12, 1),
        debcead(13, 3),
        debxcea(16, 4),
        debxceab(16, 1),
        debxcead(17, 3),
        debprefx(20, 4),
        debwkara(20, 1),
        debdscba(21, 7),
        debxtnp(28, 4),
        debdcbmk(28, 4),
        deblngth(32, 1),
        debamtyp(33, 1),
        debtblof(34, 2),
        debtcbad(36, 4),
        debamid(36, 1),
        debnmsub(36, 1),
        debtcbb(37, 3),
        debdebad(40, 4),
        debamlng(40, 1),
        debdebb(41, 3),
        debirbad(44, 4),
        deboflgs(44, 1),
        debirbb(45, 3),
        debopatb(48, 1),
        debqscnt(49, 1),
        debflgs1(50, 1),
        debflgs2(51, 1),
        debusrpg(52, 4),
        debnmext(52, 1),
        debusrpb(53, 3),
        debrrq(56, 4),
        debecbad(56, 4),
        debprior(56, 1),
        debecbb(57, 3),
        debdcbad(60, 4),
        debprotg(60, 1),
        debdebid(60, 1),
        debdcbb(61, 3),
        debappad(64, 4),
        debexscl(64, 1),
        debappb(65, 3),
        debsucba(68, 4),
        debsdvm(68, 1),
        debsucbb(69, 3),
        debdeved(72, 4),
        debsdvmx(72, 1),
        debdvedx(76, 4),
        debrdcb(72, 4),
        debrsv06(72, 1),
        debrdcba(73, 3),
        debpdcb(76, 4),
        debrsv07(76, 1),
        debpdcba(77, 3),
        debwdcb(80, 4),
        debrsv08(80, 1),
        debwdcba(81, 3),
        debvolac(72, 1),
        debdssql(73, 1),
        debvsequ(74, 1),
        debeamfg(75, 1),
        debdsid(76, 8),
        debexdte(76, 6),
        debwtpti(82, 1),
        debrv008(83, 1),
        debeod(84, 4),
        debboe(84, 4),
        debeodtt(85, 1),
        debboett(85, 1),
        debeodss(87, 1),
        debboess(87, 1);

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

