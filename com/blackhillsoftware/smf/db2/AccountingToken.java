/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.db2;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;
import java.util.Arrays;

public final class AccountingToken
extends SmfData {
    private transient int hashcode = 0;

    private AccountingToken(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    @Override
    public String toString() {
        return Util.ConvertEbcdic(this.data, 0, 22);
    }

    @Override
    public int hashCode() {
        if (this.hashcode == 0) {
            this.hashcode = Arrays.hashCode(this.data);
        }
        return this.hashcode;
    }

    public String toHexString() {
        BigInteger temp = Util.ConvertBigInteger(this.data, 0, 22);
        return String.format("%044X", temp);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (this.getClass() != obj.getClass()) {
            return false;
        }
        AccountingToken other = (AccountingToken)obj;
        return Arrays.equals(this.data, other.data);
    }

    public static AccountingToken create(byte[] Data2, int offset, int length) {
        return new AccountingToken(Data2, offset, length);
    }
}

