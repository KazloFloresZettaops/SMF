/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42.subtype25;

import com.blackhillsoftware.smf.FieldNotPresentException;
import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.security.Token;

public final class UserInformation
extends SmfData {
    private Token m_smf42qui = null;

    private UserInformation(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public Token smf42qui() {
        if (this.m_smf42qui == null) {
            this.m_smf42qui = new Token(this._smf42qui());
        }
        return this.m_smf42qui;
    }

    private byte[] _smf42qui() {
        if (this.data.length >= 80) {
            byte[] result = new byte[80];
            System.arraycopy(this.data, 0, result, 0, 80);
            return result;
        }
        throw new FieldNotPresentException("Field is outside the bounds of the data. Field offset: " + Integer.toString(0) + " Data length: " + Integer.toString(80));
    }

    public static UserInformation create(byte[] Data2, int offset, int length) {
        return new UserInformation(Data2, offset, length);
    }

    static enum Field {
        smf42qui(0, 80);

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

