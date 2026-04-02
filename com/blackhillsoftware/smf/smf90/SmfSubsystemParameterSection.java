/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf90;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class SmfSubsystemParameterSection
extends SmfData {
    private SmfSubsystemParameterSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public String smf90asn() {
        return Util.ConvertEbcdic(this.data, 0, 4);
    }

    public String smf90apm() {
        return Util.ConvertEbcdic(this.data, 4, 60);
    }

    public static SmfSubsystemParameterSection create(byte[] Data2, int offset, int length) {
        return new SmfSubsystemParameterSection(Data2, offset, length);
    }

    static enum Field {
        smf90asn(0, 4),
        smf90apm(4, 60);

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

