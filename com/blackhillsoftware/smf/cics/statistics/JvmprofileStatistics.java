/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class JvmprofileStatistics
extends SmfData {
    private JvmprofileStatistics(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int sjrdsLen() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public int sjrdsId() {
        return Util.ConvertUnsignedBinary2(this.data, 2);
    }

    public int sjrdsVers() {
        return Util.ConvertUnsignedBinary1(this.data, 4);
    }

    public static JvmprofileStatistics create(byte[] Data2, int offset, int length) {
        return new JvmprofileStatistics(Data2, offset, length);
    }

    static enum Field {
        sjrdsLen(0, 2),
        sjrdsId(2, 2),
        sjrdsVers(4, 1);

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

