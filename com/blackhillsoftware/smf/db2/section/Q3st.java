/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.db2.section;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.db2.SmfDb2Record;
import com.blackhillsoftware.smf.internal.Util;

public final class Q3st
extends SmfData {
    public static final int Q3STDATL = 76;

    private Q3st(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        super(Data2, offset, length);
    }

    public long q3stiden() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public long q3stsign() {
        return Util.ConvertUnsignedBinary4(this.data, 4);
    }

    public long q3stcthd() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public long q3stterm() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public long q3striur() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public long q3stprep() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public long q3stcomm() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public long q3stabrt() {
        return Util.ConvertUnsignedBinary4(this.data, 28);
    }

    public long q3stsync() {
        return Util.ConvertUnsignedBinary4(this.data, 32);
    }

    public long q3stexit() {
        return Util.ConvertUnsignedBinary4(this.data, 36);
    }

    public long q3stindt() {
        return Util.ConvertUnsignedBinary4(this.data, 40);
    }

    public long q3stmeot() {
        return Util.ConvertUnsignedBinary4(this.data, 44);
    }

    public long q3stmeom() {
        return Util.ConvertUnsignedBinary4(this.data, 48);
    }

    public long q3stsssi() {
        return Util.ConvertUnsignedBinary4(this.data, 52);
    }

    public long q3stcthw() {
        return Util.ConvertUnsignedBinary4(this.data, 56);
    }

    public long q3strdon() {
        return Util.ConvertUnsignedBinary4(this.data, 60);
    }

    public long q3sthwib() {
        return Util.ConvertUnsignedBinary4(this.data, 64);
    }

    public long q3sthwif() {
        return Util.ConvertUnsignedBinary4(this.data, 68);
    }

    public long q3sthwct() {
        return Util.ConvertUnsignedBinary4(this.data, 72);
    }

    public static Q3st create(byte[] Data2, int offset, int length, SmfDb2Record parent) {
        return new Q3st(Data2, offset, length, parent);
    }

    static enum Field {
        q3stiden(0, 4),
        q3stsign(4, 4),
        q3stcthd(8, 4),
        q3stterm(12, 4),
        q3striur(16, 4),
        q3stprep(20, 4),
        q3stcomm(24, 4),
        q3stabrt(28, 4),
        q3stsync(32, 4),
        q3stexit(36, 4),
        q3stindt(40, 4),
        q3stmeot(44, 4),
        q3stmeom(48, 4),
        q3stsssi(52, 4),
        q3stcthw(56, 4),
        q3strdon(60, 4),
        q3sthwib(64, 4),
        q3sthwif(68, 4),
        q3sthwct(72, 4);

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

