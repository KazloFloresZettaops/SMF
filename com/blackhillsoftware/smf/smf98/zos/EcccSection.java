/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf98.zos;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import java.time.Duration;

public final class EcccSection
extends SmfData {
    private EcccSection(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public long warntrackSuccess() {
        return Util.ConvertUnsignedBinary4(this.data, 0);
    }

    public long warntrackUnsuccessful() {
        return Util.ConvertUnsignedBinary4(this.data, 4);
    }

    public Duration warntrackTime() {
        return Util.Binary8StckInterval(this.data, 8);
    }

    public double warntrackTimeSeconds() {
        return Util.ToSeconds(this.warntrackTime());
    }

    public long warntrackTimeRawValue() {
        return Util.ConvertSignedBinary8(this.data, 8);
    }

    public long totalSigpsToWaitingCpus() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public long totalSigpsToWaitingCores() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public static EcccSection create(byte[] Data2, int offset, int length) {
        return new EcccSection(Data2, offset, length);
    }

    static enum Field {
        warntrackSuccess(0, 4),
        warntrackUnsuccessful(4, 4),
        warntrackTime(8, 8),
        totalSigpsToWaitingCpus(16, 4),
        totalSigpsToWaitingCores(16, 4);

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

