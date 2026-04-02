/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf;

import com.blackhillsoftware.smf.Data;
import com.blackhillsoftware.smf.internal.Hexadecimal;
import com.blackhillsoftware.smf.internal.Util;

public class Token
extends Data {
    public static final Token EMPTY = new Token(new byte[0]);
    private String stringValue = null;

    public Token(byte[] source, int offset, int length) {
        super(source, offset, length);
    }

    public Token(byte[] source) {
        super(source);
    }

    public Token basicToken() {
        if (this.getClass() == Token.class) {
            return this;
        }
        return new Token(this.data);
    }

    public boolean isZeros() {
        for (int i = 0; i < this.data.length; ++i) {
            if (this.data[i] == 0) continue;
            return false;
        }
        return true;
    }

    public String asHex() {
        StringBuffer sb = new StringBuffer();
        for (int i = 0; i < this.data.length; ++i) {
            sb.append(Hexadecimal.getByteString(this.data[i]));
        }
        return sb.toString();
    }

    public String asString() {
        if (this.stringValue == null) {
            this.stringValue = Util.ConvertEbcdic(this.data, 0, this.data.length);
        }
        return this.stringValue;
    }

    private boolean isPrintable() {
        String sv = this.asString();
        for (int i = 0; i < sv.length(); ++i) {
            if (sv.charAt(i) >= ' ' && sv.charAt(i) <= '~') continue;
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        if (this.isPrintable()) {
            return this.asString();
        }
        return this.asHex();
    }
}

