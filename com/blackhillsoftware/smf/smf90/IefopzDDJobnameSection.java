/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf90;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class IefopzDDJobnameSection
extends SmfData {
    private IefopzDDJobnameSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public String smf90t38ddjIefopzxxSuffix() {
        return Util.ConvertEbcdic(this.data, 0, 2);
    }

    public String smf90t38ddjDDName() {
        return Util.ConvertEbcdic(this.data, 4, 8);
    }

    public String smf90t38ddjJobname() {
        return Util.ConvertEbcdic(this.data, 12, 8);
    }

    public static IefopzDDJobnameSection create(byte[] Data2, int offset, int length) {
        return new IefopzDDJobnameSection(Data2, offset, length);
    }

    static enum Field {
        smf90t38ddjIefopzxxSuffix(0, 2),
        smf90t38ddjDDName(4, 8),
        smf90t38ddjJobname(12, 8);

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

