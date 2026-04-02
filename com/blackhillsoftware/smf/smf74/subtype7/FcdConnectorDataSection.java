/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf74.subtype7;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class FcdConnectorDataSection
extends SmfData {
    public static final int R747CSCU = 128;
    public static final int R747CMCU = 64;
    public static final int R747CCHP = 32;
    public static final int R747CSW = 16;
    public static final int R747CTNU = 128;
    public static final int R747CINU = 64;
    public static final int R747COSY = 32;
    public static final int R747CINS = 16;
    public static final int R747CVAR = 8;
    public static final int R747CREM = 4;
    public static final int R747CACT = 2;
    public static final int R747CNMD = 1;

    private FcdConnectorDataSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int r747cnum() {
        return Util.ConvertUnsignedBinary1(this.data, 0);
    }

    public int r747cadr() {
        return Util.ConvertUnsignedBinary1(this.data, 1);
    }

    public int r747ctfl() {
        return Util.ConvertUnsignedBinary1(this.data, 2);
    }

    public boolean r747cscu() {
        return Util.ConvertFlag(this.data, this.r747ctfl(), 128);
    }

    public boolean r747cmcu() {
        return Util.ConvertFlag(this.data, this.r747ctfl(), 64);
    }

    public boolean r747cchp() {
        return Util.ConvertFlag(this.data, this.r747ctfl(), 32);
    }

    public boolean r747csw() {
        return Util.ConvertFlag(this.data, this.r747ctfl(), 16);
    }

    public int r747csfl() {
        return Util.ConvertUnsignedBinary1(this.data, 3);
    }

    public boolean r747ctnu() {
        return Util.ConvertFlag(this.data, this.r747csfl(), 128);
    }

    public boolean r747cinu() {
        return Util.ConvertFlag(this.data, this.r747csfl(), 64);
    }

    public boolean r747cosy() {
        return Util.ConvertFlag(this.data, this.r747csfl(), 32);
    }

    public boolean r747cins() {
        return Util.ConvertFlag(this.data, this.r747csfl(), 16);
    }

    public boolean r747cvar() {
        return Util.ConvertFlag(this.data, this.r747csfl(), 8);
    }

    public boolean r747crem() {
        return Util.ConvertFlag(this.data, this.r747csfl(), 4);
    }

    public boolean r747cact() {
        return Util.ConvertFlag(this.data, this.r747csfl(), 2);
    }

    public boolean r747cnmd() {
        return Util.ConvertFlag(this.data, this.r747csfl(), 1);
    }

    public int r747ccu() {
        return Util.ConvertUnsignedBinary2(this.data, 4);
    }

    public int r747ccp() {
        return Util.ConvertUnsignedBinary1(this.data, 5);
    }

    public int r747ccun() {
        return Util.ConvertUnsignedBinary1(this.data, 6);
    }

    public static FcdConnectorDataSection create(byte[] Data2, int offset, int length) {
        return new FcdConnectorDataSection(Data2, offset, length);
    }

    static enum Field {
        r747cnum(0, 1),
        r747cadr(1, 1),
        r747ctfl(2, 1),
        r747csfl(3, 1),
        r747ccu(4, 2),
        r747ccp(5, 1),
        r747ccun(6, 1);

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

