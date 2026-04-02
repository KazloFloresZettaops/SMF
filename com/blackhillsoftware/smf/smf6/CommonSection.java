/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf6;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class CommonSection
extends SmfData {
    private CommonSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int smf6ln3() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public String smf6rout() {
        return Util.ConvertEbcdic(this.data, 2, 4);
    }

    public String smf6efmn() {
        return Util.ConvertEbcdic(this.data, 6, 8);
    }

    public String smf6jbid() {
        return Util.ConvertEbcdic(this.data, 30, 8);
    }

    public String smf6stnm() {
        return Util.ConvertEbcdic(this.data, 38, 8);
    }

    public String smf6prnm() {
        return Util.ConvertEbcdic(this.data, 46, 8);
    }

    public String smf6ddnm() {
        return Util.ConvertEbcdic(this.data, 54, 8);
    }

    public String smf6usid() {
        return Util.ConvertEbcdic(this.data, 62, 8);
    }

    public String smf6secs() {
        return Util.ConvertEbcdic(this.data, 70, 8);
    }

    public String smf6prmd() {
        return Util.ConvertEbcdic(this.data, 78, 8);
    }

    public String smf6dsnm() {
        return Util.ConvertEbcdic(this.data, 86, 53);
    }

    public String smf6otok() {
        return Util.ConvertEbcdic(this.data, 142, 20);
    }

    public static CommonSection create(byte[] Data2, int offset, int length) {
        return new CommonSection(Data2, offset, length);
    }

    static enum Field {
        smf6ln3(0, 2),
        smf6rout(2, 4),
        smf6efmn(6, 8),
        smf6jbid(30, 8),
        smf6stnm(38, 8),
        smf6prnm(46, 8),
        smf6ddnm(54, 8),
        smf6usid(62, 8),
        smf6secs(70, 8),
        smf6prmd(78, 8),
        smf6dsnm(86, 53),
        smf6otok(142, 20);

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

