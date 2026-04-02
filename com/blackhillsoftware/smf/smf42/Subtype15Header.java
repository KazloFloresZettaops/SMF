/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class Subtype15Header
extends SmfData {
    public static final int SMF42LF = 32;

    private Subtype15Header(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int smf42fc1() {
        return Util.ConvertSignedBinary4(this.data, 0);
    }

    public int smf42fc2() {
        return Util.ConvertUnsignedBinary2(this.data, 4);
    }

    public int smf42fc3() {
        return Util.ConvertUnsignedBinary2(this.data, 6);
    }

    public int smf42fc4() {
        return Util.ConvertSignedBinary4(this.data, 8);
    }

    public int smf42fc5() {
        return Util.ConvertUnsignedBinary2(this.data, 12);
    }

    public int smf42fc6() {
        return Util.ConvertUnsignedBinary2(this.data, 14);
    }

    public int smf2afc1() {
        return Util.ConvertSignedBinary4(this.data, 16);
    }

    public int smf2afc2() {
        return Util.ConvertUnsignedBinary2(this.data, 20);
    }

    public int smf2afc3() {
        return Util.ConvertUnsignedBinary2(this.data, 22);
    }

    public int smf2afc4() {
        return Util.ConvertSignedBinary4(this.data, 24);
    }

    public int smf2afc5() {
        return Util.ConvertUnsignedBinary2(this.data, 28);
    }

    public int smf2afc6() {
        return Util.ConvertUnsignedBinary2(this.data, 30);
    }

    public static Subtype15Header create(byte[] Data2, int offset, int length) {
        return new Subtype15Header(Data2, offset, length);
    }

    static enum Field {
        smf42fc1(0, 4),
        smf42fc2(4, 2),
        smf42fc3(6, 2),
        smf42fc4(8, 4),
        smf42fc5(12, 2),
        smf42fc6(14, 2),
        smf2afc1(16, 4),
        smf2afc2(20, 2),
        smf2afc3(22, 2),
        smf2afc4(24, 4),
        smf2afc5(28, 2),
        smf2afc6(30, 2);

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

