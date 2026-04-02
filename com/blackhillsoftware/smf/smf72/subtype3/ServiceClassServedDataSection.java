/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf72.subtype3;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class ServiceClassServedDataSection
extends SmfData {
    private ServiceClassServedDataSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public String r723scsn() {
        return Util.ConvertEbcdic(this.data, 0, 8);
    }

    public long r723scsNum() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public static ServiceClassServedDataSection create(byte[] Data2, int offset, int length) {
        return new ServiceClassServedDataSection(Data2, offset, length);
    }

    static enum Field {
        r723scsn(0, 8),
        r723scsNum(8, 4);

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

