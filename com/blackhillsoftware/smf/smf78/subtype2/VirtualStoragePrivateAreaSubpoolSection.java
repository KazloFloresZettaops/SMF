/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf78.subtype2;

import com.blackhillsoftware.smf.FieldNotPresentException;
import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import com.blackhillsoftware.smf.smf78.subtype2.Mixed1;

public final class VirtualStoragePrivateAreaSubpoolSection
extends SmfData {
    private VirtualStoragePrivateAreaSubpoolSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public Mixed1 r782spd() {
        return Mixed1.create(this.data, Field._R782SPD.offset(), Field._R782SPD.length());
    }

    public int r782spn() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    byte[] _R782SPD() {
        if (this.data.length >= 24) {
            byte[] result = new byte[20];
            System.arraycopy(this.data, 4, result, 0, 20);
            return result;
        }
        throw new FieldNotPresentException("Field is outside the bounds of the data. Field offset: " + Integer.toString(4) + " Data length: " + Integer.toString(20));
    }

    public static VirtualStoragePrivateAreaSubpoolSection create(byte[] Data2, int offset, int length) {
        return new VirtualStoragePrivateAreaSubpoolSection(Data2, offset, length);
    }

    static enum Field {
        r782spn(0, 2),
        _R782SPD(4, 20);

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

