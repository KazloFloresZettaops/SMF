/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.internal;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class Tiot
extends SmfData {
    public static final int TIOSLTYP = 128;
    public static final int TIOSPLTP = 64;
    public static final int TIOSPLTS = 32;
    public static final int TIOSJBLB = 16;
    public static final int TIOSDADS = 8;
    public static final int TIOSLABL = 4;
    public static final int TIOSDSP1 = 2;
    public static final int TIOSDSP2 = 1;
    public static final int TIOSYOUT = 128;
    public static final int TIOTRV01 = 64;
    public static final int TIOTTERM = 32;
    public static final int TIOEDYNM = 16;
    public static final int TIOEQNAM = 8;
    public static final int TIOESYIN = 4;
    public static final int TIOESYOT = 2;
    public static final int TIOESSDS = 2;
    public static final int TIOTREM = 1;
    public static final int TIOSDKCR = 128;
    public static final int TIOSDEFR = 64;
    public static final int TIOSAFFP = 32;
    public static final int TIOSAFFS = 16;
    public static final int TIOSVOLP = 8;
    public static final int TIOSVOLS = 4;
    public static final int TIOSBALP = 2;
    public static final int TIOSBALS = 1;
    public static final int TIOSUSED = 128;
    public static final int TIOSREQD = 64;
    public static final int TIOSPVIO = 32;
    public static final int TIOSVLSR = 16;
    public static final int TIOSSETU = 8;
    public static final int TIOSMNTD = 4;
    public static final int TIOSUNLD = 2;
    public static final int TIOSVERF = 1;

    private Tiot(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public String tiocnjob() {
        return Util.ConvertEbcdic(this.data, 0, 8);
    }

    public String tiocstep() {
        return Util.ConvertEbcdic(this.data, 8, 16);
    }

    public String tiocstpn() {
        return Util.ConvertEbcdic(this.data, 8, 8);
    }

    public String tiocpstn() {
        return Util.ConvertEbcdic(this.data, 8, 8);
    }

    public String tiocjstn() {
        return Util.ConvertEbcdic(this.data, 16, 8);
    }

    public int tioelngh() {
        return Util.ConvertUnsignedBinary1(this.data, 24);
    }

    public int tioestta() {
        return Util.ConvertUnsignedBinary1(this.data, 25);
    }

    public boolean tiosltyp() {
        return Util.ConvertFlag(this.data, this.tioestta(), 128);
    }

    public boolean tiospltp() {
        return Util.ConvertFlag(this.data, this.tioestta(), 64);
    }

    public boolean tiosplts() {
        return Util.ConvertFlag(this.data, this.tioestta(), 32);
    }

    public boolean tiosjblb() {
        return Util.ConvertFlag(this.data, this.tioestta(), 16);
    }

    public boolean tiosdads() {
        return Util.ConvertFlag(this.data, this.tioestta(), 8);
    }

    public boolean tioslabl() {
        return Util.ConvertFlag(this.data, this.tioestta(), 4);
    }

    public boolean tiosdsp1() {
        return Util.ConvertFlag(this.data, this.tioestta(), 2);
    }

    public boolean tiosdsp2() {
        return Util.ConvertFlag(this.data, this.tioestta(), 1);
    }

    public int tioerloc() {
        return Util.ConvertUnsignedBinary2(this.data, 26);
    }

    public int tioewtct() {
        return Util.ConvertUnsignedBinary1(this.data, 26);
    }

    public int tioelink() {
        return Util.ConvertUnsignedBinary1(this.data, 27);
    }

    public boolean tiosyout() {
        return Util.ConvertFlag(this.data, this.tioelink(), 128);
    }

    public boolean tiotrv01() {
        return Util.ConvertFlag(this.data, this.tioelink(), 64);
    }

    public boolean tiotterm() {
        return Util.ConvertFlag(this.data, this.tioelink(), 32);
    }

    public boolean tioedynm() {
        return Util.ConvertFlag(this.data, this.tioelink(), 16);
    }

    public boolean tioeqnam() {
        return Util.ConvertFlag(this.data, this.tioelink(), 8);
    }

    public boolean tioesyin() {
        return Util.ConvertFlag(this.data, this.tioelink(), 4);
    }

    public boolean tioesyot() {
        return Util.ConvertFlag(this.data, this.tioelink(), 2);
    }

    public boolean tioessds() {
        return Util.ConvertFlag(this.data, this.tioelink(), 2);
    }

    public boolean tiotrem() {
        return Util.ConvertFlag(this.data, this.tioelink(), 1);
    }

    public String tioeddnm() {
        return Util.ConvertEbcdic(this.data, 28, 8);
    }

    public int tioejfcb() {
        return Util.ConvertUnsignedBinary3(this.data, 36);
    }

    public int tioesttc() {
        return Util.ConvertUnsignedBinary1(this.data, 39);
    }

    public boolean tiosdkcr() {
        return Util.ConvertFlag(this.data, this.tioesttc(), 128);
    }

    public boolean tiosdefr() {
        return Util.ConvertFlag(this.data, this.tioesttc(), 64);
    }

    public boolean tiosaffp() {
        return Util.ConvertFlag(this.data, this.tioesttc(), 32);
    }

    public boolean tiosaffs() {
        return Util.ConvertFlag(this.data, this.tioesttc(), 16);
    }

    public boolean tiosvolp() {
        return Util.ConvertFlag(this.data, this.tioesttc(), 8);
    }

    public boolean tiosvols() {
        return Util.ConvertFlag(this.data, this.tioesttc(), 4);
    }

    public boolean tiosbalp() {
        return Util.ConvertFlag(this.data, this.tioesttc(), 2);
    }

    public boolean tiosbals() {
        return Util.ConvertFlag(this.data, this.tioesttc(), 1);
    }

    public int tioesttb() {
        return Util.ConvertUnsignedBinary1(this.data, 40);
    }

    public boolean tiosused() {
        return Util.ConvertFlag(this.data, this.tioesttb(), 128);
    }

    public boolean tiosreqd() {
        return Util.ConvertFlag(this.data, this.tioesttb(), 64);
    }

    public boolean tiospvio() {
        return Util.ConvertFlag(this.data, this.tioesttb(), 32);
    }

    public boolean tiosvlsr() {
        return Util.ConvertFlag(this.data, this.tioesttb(), 16);
    }

    public boolean tiossetu() {
        return Util.ConvertFlag(this.data, this.tioesttb(), 8);
    }

    public boolean tiosmntd() {
        return Util.ConvertFlag(this.data, this.tioesttb(), 4);
    }

    public boolean tiosunld() {
        return Util.ConvertFlag(this.data, this.tioesttb(), 2);
    }

    public boolean tiosverf() {
        return Util.ConvertFlag(this.data, this.tioesttb(), 1);
    }

    public int tioefsrt() {
        return Util.ConvertUnsignedBinary3(this.data, 41);
    }

    public int tiopnslt() {
        return Util.ConvertUnsignedBinary1(this.data, 45);
    }

    public int tiopnsrt() {
        return Util.ConvertUnsignedBinary1(this.data, 47);
    }

    public String tioppool() {
        return Util.ConvertEbcdic(this.data, 48, 8);
    }

    public int tiopsttb() {
        return Util.ConvertUnsignedBinary1(this.data, 56);
    }

    public int tiopslot() {
        return Util.ConvertUnsignedBinary3(this.data, 57);
    }

    public static Tiot create(byte[] Data2, int offset, int length) {
        return new Tiot(Data2, offset, length);
    }

    static enum Field {
        tiocnjob(0, 8),
        tiocstep(8, 16),
        tiocstpn(8, 8),
        tiocpstn(8, 8),
        tiocjstn(16, 8),
        tioelngh(24, 1),
        tioestta(25, 1),
        tioerloc(26, 2),
        tioewtct(26, 1),
        tioelink(27, 1),
        tioeddnm(28, 8),
        tioejfcb(36, 3),
        tioesttc(39, 1),
        tioesttb(40, 1),
        tioefsrt(41, 3),
        tiopnslt(45, 1),
        tiopnsrt(47, 1),
        tioppool(48, 8),
        tiopsttb(56, 1),
        tiopslot(57, 3);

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

