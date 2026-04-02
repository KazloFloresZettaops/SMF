/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf2;

import com.blackhillsoftware.smf.FieldNotPresentException;
import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class IntervalAlternateSignature
extends SmfData {
    private IntervalAlternateSignature(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int smf2iASignHashMeth() {
        return Util.ConvertUnsignedBinary1(this.data, 0);
    }

    public int smf2iASignSigType() {
        return Util.ConvertUnsignedBinary1(this.data, 1);
    }

    public String smf2iASignTokenName() {
        return Util.ConvertEbcdic(this.data, 2, 32);
    }

    public int smf2iASignFlgs() {
        return Util.ConvertUnsignedBinary1(this.data, 34);
    }

    public int smf2iasignsiglen() {
        return Util.ConvertSignedBinary4(this.data, 36);
    }

    public byte[] smf2iASignSig() {
        if (this.data.length >= 40 + this.smf2iasignsiglen()) {
            byte[] result = new byte[this.smf2iasignsiglen()];
            System.arraycopy(this.data, 40, result, 0, this.smf2iasignsiglen());
            return result;
        }
        throw new FieldNotPresentException("Field is outside the bounds of the data. Field offset: " + Integer.toString(40) + " Data length: " + Integer.toString(this.smf2iasignsiglen()));
    }

    public static IntervalAlternateSignature create(byte[] Data2, int offset, int length) {
        return new IntervalAlternateSignature(Data2, offset, length);
    }

    static enum Field {
        smf2iasignhashmeth(0, 1),
        smf2iasignsigtype(1, 1),
        smf2iasigntokenname(2, 32),
        smf2iasignflgs(34, 1),
        smf2iasignsiglen(36, 4),
        smf2iasignsig(40, 0);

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

