/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.svpol;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class GpmpSystemsExcluded
extends SmfData {
    private GpmpSystemsExcluded(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public String svpolsyn() {
        return Util.ConvertEbcdic(this.data, 0, 8);
    }

    public static GpmpSystemsExcluded create(byte[] Data2, int offset, int length) {
        return new GpmpSystemsExcluded(Data2, offset, length);
    }

    static enum Field {
        svpolsyn(0, 8);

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

