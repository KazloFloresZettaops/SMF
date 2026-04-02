/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf2;

import com.blackhillsoftware.smf.FieldNotPresentException;
import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class GroupAlternateSignature
extends SmfData {
    private GroupAlternateSignature(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int smf2gASignHashMeth() {
        return Util.ConvertUnsignedBinary1(this.data, 0);
    }

    public int smf2gASignSigType() {
        return Util.ConvertUnsignedBinary1(this.data, 1);
    }

    public String smf2gASignTokenName() {
        return Util.ConvertEbcdic(this.data, 2, 32);
    }

    public int smf2gASignSigLen() {
        return Util.ConvertSignedBinary4(this.data, 36);
    }

    public byte[] smf2gASignSig() {
        if (this.data.length >= 40 + this.smf2gASignSigLen()) {
            byte[] result = new byte[this.smf2gASignSigLen()];
            System.arraycopy(this.data, 40, result, 0, this.smf2gASignSigLen());
            return result;
        }
        throw new FieldNotPresentException("Field is outside the bounds of the data. Field offset: " + Integer.toString(40) + " Data length: " + Integer.toString(this.smf2gASignSigLen()));
    }

    public static GroupAlternateSignature create(byte[] Data2, int offset, int length) {
        return new GroupAlternateSignature(Data2, offset, length);
    }

    static enum Field {
        smf2gasignhashmeth(0, 1),
        smf2gasignsigtype(1, 1),
        smf2gasigntokenname(2, 32),
        smf2gasignsiglen(36, 4),
        smf2gasignsig(40, 0);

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

