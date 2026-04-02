/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf74.subtype8;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class EssRankArrayDataSection
extends SmfData {
    private EssRankArrayDataSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int r748aaid() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public int r748arid() {
        return Util.ConvertUnsignedBinary2(this.data, 2);
    }

    public String r748aebc() {
        return Util.ConvertEbcdic(this.data, 4, 16);
    }

    public int r748atyp() {
        return Util.ConvertUnsignedBinary1(this.data, 20);
    }

    public int r748aasp() {
        return Util.ConvertUnsignedBinary1(this.data, 21);
    }

    public int r748aawd() {
        return Util.ConvertUnsignedBinary2(this.data, 22);
    }

    public long r748aacp() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public int r748aast() {
        return Util.ConvertUnsignedBinary1(this.data, 28);
    }

    public static EssRankArrayDataSection create(byte[] Data2, int offset, int length) {
        return new EssRankArrayDataSection(Data2, offset, length);
    }

    static enum Field {
        r748aaid(0, 2),
        r748arid(2, 2),
        r748aebc(4, 16),
        r748atyp(20, 1),
        r748aasp(21, 1),
        r748aawd(22, 2),
        r748aacp(24, 4),
        r748aast(28, 1);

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

