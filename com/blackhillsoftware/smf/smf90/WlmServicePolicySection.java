/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf90;

import com.blackhillsoftware.smf.FieldNotPresentException;
import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.util.Arrays;

public final class WlmServicePolicySection
extends SmfData {
    private byte[] m_smf9024a = null;

    private WlmServicePolicySection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int smf9024s() {
        return Util.ConvertSignedBinary4(this.data, 0);
    }

    public int smf9024n() {
        return Util.ConvertSignedBinary4(this.data, 4);
    }

    public long smf9024i() {
        return Util.ConvertSignedBinary8(this.data, 8);
    }

    public byte[] smf9024a() {
        if (this.m_smf9024a == null) {
            if (this.data.length >= 17) {
                this.m_smf9024a = Arrays.copyOfRange(this.data, Field.smf9024a.offset, this.data.length);
            } else {
                throw new FieldNotPresentException("Field is outside the bounds of the data. Field offset: " + Integer.toString(16) + " Data length: " + Integer.toString(this.data.length));
            }
        }
        return this.m_smf9024a;
    }

    public static WlmServicePolicySection create(byte[] Data2, int offset, int length) {
        return new WlmServicePolicySection(Data2, offset, length);
    }

    static enum Field {
        smf9024s(0, 4),
        smf9024n(4, 4),
        smf9024i(8, 8),
        smf9024a(16, 1);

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

