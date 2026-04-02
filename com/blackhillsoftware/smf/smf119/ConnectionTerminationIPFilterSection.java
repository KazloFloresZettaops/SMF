/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf119;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import com.blackhillsoftware.smf.smf119.values.IPFilterAction;

public final class ConnectionTerminationIPFilterSection
extends SmfData {
    private ConnectionTerminationIPFilterSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public IPFilterAction smf119apTtFltrOutAct() {
        int value = Util.ConvertUnsignedBinary1(this.data, 0);
        return IPFilterAction.from(value);
    }

    public int smf119apTtFltrOutActRawValue() {
        return Util.ConvertUnsignedBinary1(this.data, 0);
    }

    public IPFilterAction smf119apTtFltrInAct() {
        int value = Util.ConvertUnsignedBinary1(this.data, 1);
        return IPFilterAction.from(value);
    }

    public int smf119apTtFltrInActRawValue() {
        return Util.ConvertUnsignedBinary1(this.data, 1);
    }

    public String smf119apTtFltrOutName() {
        return Util.ConvertEbcdic(this.data, 4, 40);
    }

    public String smf119apTtFltrOutExt() {
        return Util.ConvertEbcdic(this.data, 44, 8);
    }

    public String smf119apTtFltrInName() {
        return Util.ConvertEbcdic(this.data, 52, 40);
    }

    public String smf119apTtFltrInExt() {
        return Util.ConvertEbcdic(this.data, 92, 8);
    }

    public static ConnectionTerminationIPFilterSection create(byte[] Data2, int offset, int length) {
        return new ConnectionTerminationIPFilterSection(Data2, offset, length);
    }

    static enum Field {
        smf119apTtFltrOutAct(0, 1),
        smf119apTtFltrInAct(1, 1),
        smf119apTtFltrOutName(4, 40),
        smf119apTtFltrOutExt(44, 8),
        smf119apTtFltrInName(52, 40),
        smf119apTtFltrInExt(92, 8);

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

