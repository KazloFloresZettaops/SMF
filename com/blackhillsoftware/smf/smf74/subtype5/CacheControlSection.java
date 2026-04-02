/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf74.subtype5;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.time.Duration;

public final class CacheControlSection
extends SmfData {
    private CacheControlSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int r745clvl() {
        return Util.ConvertUnsignedBinary1(this.data, 0);
    }

    public int r745cmdl() {
        return Util.ConvertUnsignedBinary1(this.data, 1);
    }

    public int r745ccnt() {
        return Util.ConvertUnsignedBinary1(this.data, 2);
    }

    public int r745cuid() {
        return Util.ConvertUnsignedBinary1(this.data, 3);
    }

    public int r745csc() {
        return Util.ConvertUnsignedBinary1(this.data, 4);
    }

    public int r745cae() {
        return Util.ConvertUnsignedBinary3(this.data, 5);
    }

    public int r745crtn() {
        return Util.ConvertUnsignedBinary2(this.data, 8);
    }

    public int r745cioc() {
        return Util.ConvertUnsignedBinary1(this.data, 10);
    }

    public Duration r745cint() {
        return Util.Binary4_Seconds(this.data, 12);
    }

    public double r745cintSeconds() {
        return Util.ToSeconds(this.r745cint());
    }

    public long r745cintRawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public String r745ccmt() {
        return Util.ConvertEbcdic(this.data, 16, 28);
    }

    public int r745cfdv() {
        return Util.ConvertUnsignedBinary3(this.data, 45);
    }

    public static CacheControlSection create(byte[] Data2, int offset, int length) {
        return new CacheControlSection(Data2, offset, length);
    }

    static enum Field {
        r745clvl(0, 1),
        r745cmdl(1, 1),
        r745ccnt(2, 1),
        r745cuid(3, 1),
        r745csc(4, 1),
        r745cae(5, 3),
        r745crtn(8, 2),
        r745cioc(10, 1),
        r745cint(12, 4),
        r745ccmt(16, 28),
        r745cfdv(45, 3);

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

