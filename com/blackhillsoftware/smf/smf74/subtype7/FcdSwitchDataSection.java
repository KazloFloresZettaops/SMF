/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf74.subtype7;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class FcdSwitchDataSection
extends SmfData {
    public static final int R747SVAR = 128;
    public static final int R747SNPC = 64;
    public static final int R747SOFF = 32;
    public static final int R747SNOL = 16;
    public static final int R747SFCS = 8;

    private FcdSwitchDataSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int r747sdev() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public int r747slsn() {
        return Util.ConvertUnsignedBinary1(this.data, 2);
    }

    public int r747spfl() {
        return Util.ConvertUnsignedBinary1(this.data, 3);
    }

    public boolean r747svar() {
        return Util.ConvertFlag(this.data, this.r747spfl(), 128);
    }

    public boolean r747snpc() {
        return Util.ConvertFlag(this.data, this.r747spfl(), 64);
    }

    public boolean r747soff() {
        return Util.ConvertFlag(this.data, this.r747spfl(), 32);
    }

    public boolean r747snol() {
        return Util.ConvertFlag(this.data, this.r747spfl(), 16);
    }

    public boolean r747sfcs() {
        return Util.ConvertFlag(this.data, this.r747spfl(), 8);
    }

    public String r747snd() {
        return Util.ConvertEbcdic(this.data, 4, 32);
    }

    public int r747snsp() {
        return Util.ConvertUnsignedBinary2(this.data, 36);
    }

    public int r747snip() {
        return Util.ConvertUnsignedBinary2(this.data, 38);
    }

    public static FcdSwitchDataSection create(byte[] Data2, int offset, int length) {
        return new FcdSwitchDataSection(Data2, offset, length);
    }

    static enum Field {
        r747sdev(0, 2),
        r747slsn(2, 1),
        r747spfl(3, 1),
        r747snd(4, 32),
        r747snsp(36, 2),
        r747snip(38, 2);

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

