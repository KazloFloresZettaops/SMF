/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf98.zos;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;
import java.time.Duration;

public final class SuspendLockInfo
extends SmfData {
    private SuspendLockInfo(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public long count() {
        return Util.ConvertUnsignedBinary8(this.data, 0);
    }

    public BigInteger countAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 0);
    }

    public long alreadySusp() {
        return Util.ConvertUnsignedBinary8(this.data, 8);
    }

    public BigInteger alreadySuspAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 8);
    }

    public Duration contTimeTod() {
        return Util.Binary8StckInterval(this.data, 16);
    }

    public double contTimeTodSeconds() {
        return Util.ToSeconds(this.contTimeTod());
    }

    public long contTimeTodRawValue() {
        return Util.ConvertSignedBinary8(this.data, 16);
    }

    public Duration avgTimeTod() {
        return Util.Binary8StckInterval(this.data, 24);
    }

    public double avgTimeTodSeconds() {
        return Util.ToSeconds(this.avgTimeTod());
    }

    public long avgTimeTodRawValue() {
        return Util.ConvertSignedBinary8(this.data, 24);
    }

    public static SuspendLockInfo create(byte[] Data2, int offset, int length) {
        return new SuspendLockInfo(Data2, offset, length);
    }

    static enum Field {
        count(0, 8),
        alreadySusp(8, 8),
        contTimeTod(16, 8),
        avgTimeTod(24, 8);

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

