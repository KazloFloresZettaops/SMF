/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf98.zos;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.time.Duration;

public final class WorkUnitDispatch
extends SmfData {
    private WorkUnitDispatch(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public Duration timeTod() {
        return Util.Binary8StckInterval(this.data, 0);
    }

    public double timeTodSeconds() {
        return Util.ToSeconds(this.timeTod());
    }

    public long timeTodRawValue() {
        return Util.ConvertSignedBinary8(this.data, 0);
    }

    public long disps() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public Duration avgTimeTod() {
        return Util.Binary8StckInterval(this.data, 16);
    }

    public double avgTimeTodSeconds() {
        return Util.ToSeconds(this.avgTimeTod());
    }

    public long avgTimeTodRawValue() {
        return Util.ConvertSignedBinary8(this.data, 16);
    }

    public static WorkUnitDispatch create(byte[] Data2, int offset, int length) {
        return new WorkUnitDispatch(Data2, offset, length);
    }

    static enum Field {
        timeTod(0, 8),
        disps(8, 4),
        avgTimeTod(16, 8);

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

