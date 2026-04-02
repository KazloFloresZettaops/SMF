/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf72.subtype3;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class ResourceDelayTypeNamesSection
extends SmfData {
    private ResourceDelayTypeNamesSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public String r723dnst() {
        return Util.ConvertEbcdic(this.data, 0, 4);
    }

    public int r723dnnu() {
        return Util.ConvertUnsignedBinary2(this.data, 4);
    }

    public String r723dnde() {
        return Util.ConvertEbcdic(this.data, 6, 16);
    }

    public int r723rrs4() {
        return Util.ConvertUnsignedBinary2(this.data, 22);
    }

    public static ResourceDelayTypeNamesSection create(byte[] Data2, int offset, int length) {
        return new ResourceDelayTypeNamesSection(Data2, offset, length);
    }

    static enum Field {
        r723dnst(0, 4),
        r723dnnu(4, 2),
        r723dnde(6, 16),
        r723rrs4(22, 2);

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

