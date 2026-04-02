/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf8;

import com.blackhillsoftware.smf.internal.Util;

public class DeviceDataSection {
    transient byte[] data;

    public DeviceDataSection(byte[] Data2, int offset, int length) {
        this.data = new byte[length];
        System.arraycopy(Data2, offset, this.data, 0, this.data.length);
    }

    public int smf8dut() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public int smf8cha() {
        return Util.ConvertUnsignedBinary2(this.data, 2);
    }

    static enum Field {
        smf8dut(0, 2),
        smf8cha(2, 2);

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

