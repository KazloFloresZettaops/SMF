/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf62;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class SmsInformation
extends SmfData {
    static final int SMSINFORMATIONLENGTH = Field.access$000(Field.smf62dat) + Field.access$100(Field.smf62dat);

    private SmsInformation(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public String smf62mgt() {
        return Util.ConvertEbcdic(this.data, 0, 8);
    }

    public String smf62str() {
        return Util.ConvertEbcdic(this.data, 8, 8);
    }

    public String smf62dat() {
        return Util.ConvertEbcdic(this.data, 16, 8);
    }

    public static SmsInformation create(byte[] Data2, int offset, int length) {
        return new SmsInformation(Data2, offset, length);
    }

    static enum Field {
        smf62mgt(0, 8),
        smf62str(8, 8),
        smf62dat(16, 8);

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

        static /* synthetic */ int access$000(Field x0) {
            return x0.offset;
        }

        static /* synthetic */ int access$100(Field x0) {
            return x0.length;
        }
    }
}

