/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf14;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class RasSection
extends SmfData {
    public static final int SMF14DCBEREJ = 128;
    public static final int SMF14PREL = 64;
    public static final int SMF14RFG1DBYP = 128;
    public static final int SMF14RFG1JBYP = 64;
    public static final int SMF14RFG1AUTH = 32;
    public static final int SMF14RFG1BYP = 16;
    public static final int SMF14RFG1STMR = 8;
    public static final int SMF14DCBEEXCP = 128;
    public static final int SMF14DCBEDSORG = 64;
    public static final int SMF14DCBEFREE = 32;
    public static final int SMF14DCBEKEY = 16;
    public static final int SMF14DCBEID = 8;
    public static final int SMF14DCBEMIN = 4;
    public static final int SMF14NODCBE = 2;
    public static final int SMF14PRELVIO = 128;
    public static final int SMF14PRELABD = 64;
    public static final int SMF14PRELINP = 32;
    public static final int SMF14PRELEXCP = 16;
    public static final int SMF14PRELNOUT = 8;
    public static final int SMF14PRELIO = 4;

    private RasSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public long smf14rfg() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public int smf14rfg0() {
        return Util.ConvertUnsignedBinary1(this.data, 0);
    }

    public boolean smf14dcberej() {
        return Util.ConvertFlag(this.data, this.smf14rfg0(), 128);
    }

    public boolean smf14prel() {
        return Util.ConvertFlag(this.data, this.smf14rfg0(), 64);
    }

    public int smf14rfg1() {
        return Util.ConvertUnsignedBinary1(this.data, 1);
    }

    public boolean smf14rfg1dbyp() {
        return Util.ConvertFlag(this.data, this.smf14rfg1(), 128);
    }

    public boolean smf14rfg1jbyp() {
        return Util.ConvertFlag(this.data, this.smf14rfg1(), 64);
    }

    public boolean smf14rfg1auth() {
        return Util.ConvertFlag(this.data, this.smf14rfg1(), 32);
    }

    public boolean smf14rfg1byp() {
        return Util.ConvertFlag(this.data, this.smf14rfg1(), 16);
    }

    public boolean smf14rfg1stmr() {
        return Util.ConvertFlag(this.data, this.smf14rfg1(), 8);
    }

    public int smf14rfg2() {
        return Util.ConvertUnsignedBinary1(this.data, 2);
    }

    public int smf14rfg3() {
        return Util.ConvertUnsignedBinary1(this.data, 3);
    }

    public int smf14rasdata0() {
        return Util.ConvertUnsignedBinary1(this.data, 4);
    }

    public boolean smf14dcbeexcp() {
        return Util.ConvertFlag(this.data, this.smf14rasdata0(), 128);
    }

    public boolean smf14dcbedsorg() {
        return Util.ConvertFlag(this.data, this.smf14rasdata0(), 64);
    }

    public boolean smf14dcbefree() {
        return Util.ConvertFlag(this.data, this.smf14rasdata0(), 32);
    }

    public boolean smf14dcbekey() {
        return Util.ConvertFlag(this.data, this.smf14rasdata0(), 16);
    }

    public boolean smf14dcbeid() {
        return Util.ConvertFlag(this.data, this.smf14rasdata0(), 8);
    }

    public boolean smf14dcbemin() {
        return Util.ConvertFlag(this.data, this.smf14rasdata0(), 4);
    }

    public boolean smf14nodcbe() {
        return Util.ConvertFlag(this.data, this.smf14rasdata0(), 2);
    }

    public int smf14rasdata1() {
        return Util.ConvertUnsignedBinary1(this.data, 5);
    }

    public boolean smf14prelvio() {
        return Util.ConvertFlag(this.data, this.smf14rasdata1(), 128);
    }

    public boolean smf14prelabd() {
        return Util.ConvertFlag(this.data, this.smf14rasdata1(), 64);
    }

    public boolean smf14prelinp() {
        return Util.ConvertFlag(this.data, this.smf14rasdata1(), 32);
    }

    public boolean smf14prelexcp() {
        return Util.ConvertFlag(this.data, this.smf14rasdata1(), 16);
    }

    public boolean smf14prelnout() {
        return Util.ConvertFlag(this.data, this.smf14rasdata1(), 8);
    }

    public boolean smf14prelio() {
        return Util.ConvertFlag(this.data, this.smf14rasdata1(), 4);
    }

    public static RasSection create(byte[] Data2, int offset, int length) {
        return new RasSection(Data2, offset, length);
    }

    static enum Field {
        smf14rfg(0, 4),
        smf14rfg0(0, 1),
        smf14rfg1(1, 1),
        smf14rfg2(2, 1),
        smf14rfg3(3, 1),
        smf14rasdata0(4, 1),
        smf14rasdata1(5, 1);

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

