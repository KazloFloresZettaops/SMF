/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf98.zos;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;

public final class ExecutionEfficiencyDetail
extends SmfData {
    private ExecutionEfficiencyDetail(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public long instr() {
        return Util.ConvertUnsignedBinary8(this.data, 0);
    }

    public BigInteger instrAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 0);
    }

    public long td1EqCycle() {
        return Util.ConvertUnsignedBinary8(this.data, 8);
    }

    public BigInteger td1EqCycleAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 8);
    }

    public long td1EqIpc() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public long td1EqCpi() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public static ExecutionEfficiencyDetail create(byte[] Data2, int offset, int length) {
        return new ExecutionEfficiencyDetail(Data2, offset, length);
    }

    static enum Field {
        instr(0, 8),
        td1EqCycle(8, 8),
        td1EqIpc(16, 4),
        td1EqCpi(20, 4);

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

