/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf98.zos;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import com.blackhillsoftware.smf.smf98.zos.SpinLockType;
import java.time.Duration;

public final class SpinLockDetail
extends SmfData {
    private SpinLockDetail(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public long spinLockDetId() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public SpinLockType SpinLockType() {
        return SpinLockType.forLockId(this.spinLockDetId());
    }

    public long spinLockDetCount() {
        return Util.ConvertUnsignedBinary4(this.data, 4);
    }

    public Duration spinLockDetTimeTod() {
        return Util.Binary8StckInterval(this.data, 8);
    }

    public double spinLockDetTimeTodSeconds() {
        return Util.ToSeconds(this.spinLockDetTimeTod());
    }

    public long spinLockDetTimeTodRawValue() {
        return Util.ConvertSignedBinary8(this.data, 8);
    }

    public Duration spinLockDetAvgTimeTod() {
        return Util.Binary8StckInterval(this.data, 16);
    }

    public double spinLockDetAvgTimeTodSeconds() {
        return Util.ToSeconds(this.spinLockDetAvgTimeTod());
    }

    public long spinLockDetAvgTimeTodRawValue() {
        return Util.ConvertSignedBinary8(this.data, 16);
    }

    public static SpinLockDetail create(byte[] Data2, int offset, int length) {
        return new SpinLockDetail(Data2, offset, length);
    }

    static enum Field {
        spinLockDetId(0, 4),
        spinLockDetCount(4, 4),
        spinLockDetTimeTod(8, 8),
        spinLockDetAvgTimeTod(16, 8);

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

