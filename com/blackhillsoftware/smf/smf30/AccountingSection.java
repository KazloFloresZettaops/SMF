/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf30;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class AccountingSection
extends SmfData {
    private AccountingSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int smf30acl() {
        return Util.ConvertUnsignedBinary1(this.data, 0);
    }

    public String smf30act() {
        if (this.data.length >= 1 + this.smf30acl()) {
            return Util.ConvertEbcdic(this.data, 1, this.smf30acl());
        }
        return null;
    }

    public static AccountingSection create(byte[] Data2, int offset, int length) {
        return new AccountingSection(Data2, offset, length);
    }

    static enum Field {
        smf30acl(0, 1),
        smf30act(1, 0);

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

