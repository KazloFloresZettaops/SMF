/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class Subtype20Header
extends SmfData {
    public static final int SMF42LK = 16;

    private Subtype20Header(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int smf42kn1() {
        return Util.ConvertSignedBinary4(this.data, 0);
    }

    public int smf42kn2() {
        return Util.ConvertUnsignedBinary2(this.data, 4);
    }

    public int smf42kn3() {
        return Util.ConvertUnsignedBinary2(this.data, 6);
    }

    public int smf42kn4() {
        return Util.ConvertSignedBinary4(this.data, 8);
    }

    public int smf42kn5() {
        return Util.ConvertUnsignedBinary2(this.data, 12);
    }

    public int smf42kn6() {
        return Util.ConvertUnsignedBinary2(this.data, 14);
    }

    public static Subtype20Header create(byte[] Data2, int offset, int length) {
        return new Subtype20Header(Data2, offset, length);
    }

    static enum Field {
        smf42kn1(0, 4),
        smf42kn2(4, 2),
        smf42kn3(6, 2),
        smf42kn4(8, 4),
        smf42kn5(12, 2),
        smf42kn6(14, 2);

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

