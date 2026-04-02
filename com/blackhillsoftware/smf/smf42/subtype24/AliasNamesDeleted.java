/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42.subtype24;

import com.blackhillsoftware.smf.FieldNotPresentException;
import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import com.blackhillsoftware.smf.smf42.subtype24.Alias;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class AliasNamesDeleted
extends SmfData {
    private List<Alias> m_smf42paa = null;

    private AliasNamesDeleted(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int smf42pna() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public List<Alias> smf42paa() {
        if (this.m_smf42paa == null) {
            if (this.smf42pna() == 0) {
                return Collections.emptyList();
            }
            this.m_smf42paa = new ArrayList<Alias>(this.smf42pna());
            byte[] names = this._smf42paa();
            int next = 0;
            for (int i = 0; i < this.smf42pna(); ++i) {
                int length = Util.ConvertUnsignedBinary2(names, next) + Alias.Field.smf42pal.length();
                this.m_smf42paa.add(Alias.create(names, next, length));
                next += length;
            }
        }
        return this.m_smf42paa;
    }

    private byte[] _smf42paa() {
        if (this.data.length >= 3) {
            int length = this.data.length - Field.smf42paa.offset;
            byte[] result = new byte[length];
            System.arraycopy(this.data, Field.smf42paa.offset, result, 0, length);
            return result;
        }
        throw new FieldNotPresentException("Field is outside the bounds of the data. Field offset: " + Integer.toString(2) + " Data length: " + Integer.toString(1));
    }

    public static AliasNamesDeleted create(byte[] Data2, int offset, int length) {
        return new AliasNamesDeleted(Data2, offset, length);
    }

    static enum Field {
        smf42pna(0, 2),
        smf42paa(2, 1);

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

