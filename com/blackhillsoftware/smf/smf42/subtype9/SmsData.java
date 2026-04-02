/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42.subtype9;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class SmsData
extends SmfData {
    public static final int SMF4209B_LEN = 90;

    private SmsData(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public String s42mcnme() {
        return Util.ConvertEbcdic(this.data, 0, 30);
    }

    public String s42scnme() {
        return Util.ConvertEbcdic(this.data, 30, 30);
    }

    public String s42dcnme() {
        return Util.ConvertEbcdic(this.data, 60, 30);
    }

    public static SmsData create(byte[] Data2, int offset, int length) {
        return new SmsData(Data2, offset, length);
    }

    static enum Field {
        s42mcnme(0, 30),
        s42scnme(30, 30),
        s42dcnme(60, 30);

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

