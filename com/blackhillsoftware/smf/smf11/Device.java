/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf11;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class Device
extends SmfData {
    private Device(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int smf11dut() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public int smf11cua() {
        return Util.ConvertUnsignedBinary2(this.data, 2);
    }

    public int smf11vpc() {
        return Util.ConvertUnsignedBinary1(this.data, 4);
    }

    public static Device create(byte[] Data2, int offset, int length) {
        return new Device(Data2, offset, length);
    }

    static enum Field {
        smf11dut(0, 2),
        smf11cua(2, 2),
        smf11vpc(4, 1);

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

