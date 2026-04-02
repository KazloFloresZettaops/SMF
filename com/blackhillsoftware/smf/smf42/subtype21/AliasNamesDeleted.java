/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42.subtype21;

import com.blackhillsoftware.smf.FieldNotPresentException;
import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import com.blackhillsoftware.smf.smf42.subtype21.Alias;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class AliasNamesDeleted
extends SmfData {
    private List<Alias> m_smf42laa = null;

    private AliasNamesDeleted(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int smf42lna() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public List<Alias> smf42laa() {
        if (this.m_smf42laa == null) {
            if (this.smf42lna() == 0) {
                return Collections.emptyList();
            }
            this.m_smf42laa = new ArrayList<Alias>(this.smf42lna());
            byte[] names = this._smf42laa();
            int next = 0;
            for (int i = 0; i < this.smf42lna(); ++i) {
                int length = Util.ConvertUnsignedBinary2(names, next) + Alias.Field.smf42lal.length();
                this.m_smf42laa.add(Alias.create(names, next, length));
                next += length;
            }
        }
        return this.m_smf42laa;
    }

    private byte[] _smf42laa() {
        if (this.data.length >= 3) {
            int length = this.data.length - Field.smf42laa.offset;
            byte[] result = new byte[length];
            System.arraycopy(this.data, Field.smf42laa.offset, result, 0, length);
            return result;
        }
        throw new FieldNotPresentException("Field is outside the bounds of the data. Field offset: " + Integer.toString(2) + " Data length: " + Integer.toString(1));
    }

    public static AliasNamesDeleted create(byte[] Data2, int offset, int length) {
        return new AliasNamesDeleted(Data2, offset, length);
    }

    static enum Field {
        smf42lna(0, 2),
        smf42laa(2, 1);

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

