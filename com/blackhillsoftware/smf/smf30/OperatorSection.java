/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf30;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class OperatorSection
extends SmfData {
    private OperatorSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public long smf30pdm() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public long smf30prd() {
        return Util.ConvertUnsignedBinary4(this.data, 4);
    }

    public long smf30ptm() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public long smf30tpr() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public long smf30mtm() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public long smf30msr() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public static OperatorSection create(byte[] Data2, int offset, int length) {
        return new OperatorSection(Data2, offset, length);
    }

    static enum Field {
        smf30pdm(0, 4),
        smf30prd(4, 4),
        smf30ptm(8, 4),
        smf30tpr(12, 4),
        smf30mtm(16, 4),
        smf30msr(20, 4);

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

