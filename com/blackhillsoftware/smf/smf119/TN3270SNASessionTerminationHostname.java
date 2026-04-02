/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf119;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class TN3270SNASessionTerminationHostname
extends SmfData {
    private TN3270SNASessionTerminationHostname(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public String smf119tnNtHostname() {
        return Util.ConvertEbcdic(this.data, 0, this.data.length);
    }

    public static TN3270SNASessionTerminationHostname create(byte[] Data2, int offset, int length) {
        return new TN3270SNASessionTerminationHostname(Data2, offset, length);
    }

    static enum Field {
        smf119tnNtHostname(0, 1);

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

