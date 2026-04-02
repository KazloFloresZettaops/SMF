/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.racf;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;
import java.util.Arrays;

public final class FileIdentifier
extends SmfData {
    private transient int hashcode = 0;

    private FileIdentifier(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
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
        FileIdentifier other = (FileIdentifier)obj;
        return Arrays.equals(this.data, other.data);
    }

    @Override
    public int hashCode() {
        if (this.hashcode == 0) {
            this.hashcode = Arrays.hashCode(this.data);
        }
        return this.hashcode;
    }

    @Override
    public String toString() {
        BigInteger i = Util.ConvertBigInteger(this.data, 0, this.data.length);
        return String.format("%0" + this.data.length * 2 + "X", i);
    }

    public static FileIdentifier create(byte[] Data2, int offset, int length) {
        return new FileIdentifier(Data2, offset, length);
    }
}

