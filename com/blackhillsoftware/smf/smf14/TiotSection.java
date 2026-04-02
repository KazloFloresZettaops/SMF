/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf14;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class TiotSection
extends SmfData {
    private static final int offsetInTiot = 24;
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

    private TiotSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int tioelngh() {
        return Util.ConvertUnsignedBinary1(this.data, 0);
    }

    public int tioestta() {
        return Util.ConvertUnsignedBinary1(this.data, 1);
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

    public int tioewtct() {
        return Util.ConvertUnsignedBinary1(this.data, 2);
    }

    public int tioelink() {
        return Util.ConvertUnsignedBinary1(this.data, 3);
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
        return Util.ConvertEbcdic(this.data, 4, 8);
    }

    public int tioejfcb() {
        return Util.ConvertUnsignedBinary3(this.data, 12);
    }

    public int tioesttc() {
        return Util.ConvertUnsignedBinary1(this.data, 15);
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

    public static TiotSection create(byte[] Data2, int offset, int length) {
        return new TiotSection(Data2, offset, length);
    }

    static enum Field {
        tioelngh(0, 1),
        tioestta(1, 1),
        tioewtct(2, 1),
        tioelink(3, 1),
        tioeddnm(4, 8),
        tioejfcb(12, 3),
        tioesttc(15, 1);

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

