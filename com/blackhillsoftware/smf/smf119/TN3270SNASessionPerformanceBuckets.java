/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf119;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.time.Duration;

public final class TN3270SNASessionPerformanceBuckets
extends SmfData {
    private TN3270SNASessionPerformanceBuckets(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public Duration smf119tnNtBucketBndry1() {
        return Util.Binary4MS(this.data, 0);
    }

    public double smf119tnNtBucketBndry1Seconds() {
        return Util.ToSeconds(this.smf119tnNtBucketBndry1());
    }

    public long smf119tnNtBucketBndry1RawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public Duration smf119tnNtBucketBndry2() {
        return Util.Binary4MS(this.data, 4);
    }

    public double smf119tnNtBucketBndry2Seconds() {
        return Util.ToSeconds(this.smf119tnNtBucketBndry2());
    }

    public long smf119tnNtBucketBndry2RawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 4);
    }

    public Duration smf119tnNtBucketBndry3() {
        return Util.Binary4MS(this.data, 8);
    }

    public double smf119tnNtBucketBndry3Seconds() {
        return Util.ToSeconds(this.smf119tnNtBucketBndry3());
    }

    public long smf119tnNtBucketBndry3RawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public Duration smf119tnNtBucketBndry4() {
        return Util.Binary4MS(this.data, 12);
    }

    public double smf119tnNtBucketBndry4Seconds() {
        return Util.ToSeconds(this.smf119tnNtBucketBndry4());
    }

    public long smf119tnNtBucketBndry4RawValue() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public long smf119tnNtBucket1Rts() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public long smf119tnNtBucket2Rts() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public long smf119tnNtBucket3Rts() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public long smf119tnNtBucket4Rts() {
        return Util.ConvertUnsignedBinary4(this.data, 28);
    }

    public long smf119tnNtBucket5Rts() {
        return Util.ConvertUnsignedBinary4(this.data, 32);
    }

    public static TN3270SNASessionPerformanceBuckets create(byte[] Data2, int offset, int length) {
        return new TN3270SNASessionPerformanceBuckets(Data2, offset, length);
    }

    static enum Field {
        smf119tnNtBucketBndry1(0, 4),
        smf119tnNtBucketBndry2(4, 4),
        smf119tnNtBucketBndry3(8, 4),
        smf119tnNtBucketBndry4(12, 4),
        smf119tnNtBucket1Rts(16, 4),
        smf119tnNtBucket2Rts(20, 4),
        smf119tnNtBucket3Rts(24, 4),
        smf119tnNtBucket4Rts(28, 4),
        smf119tnNtBucket5Rts(32, 4);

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

