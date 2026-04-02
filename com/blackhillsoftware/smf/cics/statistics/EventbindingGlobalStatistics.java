/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics;

import com.blackhillsoftware.smf.cics.statistics.StatisticsDataSection;
import com.blackhillsoftware.smf.internal.Util;
import java.math.BigInteger;

public final class EventbindingGlobalStatistics
extends StatisticsDataSection {
    public static final int ECGDS_LENGTH = 72;
    public static final int ECGIDE = 140;
    public static final int ECG_VERS = 1;

    private EventbindingGlobalStatistics(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int ecgdsLen() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public int ecgdsId() {
        return Util.ConvertUnsignedBinary2(this.data, 2);
    }

    public int ecgdsVers() {
        return Util.ConvertUnsignedBinary1(this.data, 4);
    }

    public long ecgEbEventFilterOps() {
        return Util.ConvertUnsignedBinary8(this.data, 8);
    }

    public BigInteger ecgEbEventFilterOpsAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 8);
    }

    public long ecgEbEventsCaptured() {
        return Util.ConvertUnsignedBinary8(this.data, 16);
    }

    public BigInteger ecgEbEventsCapturedAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 16);
    }

    public long ecgEbEventsDisabled() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public long ecgSysEventsCaptured() {
        return Util.ConvertUnsignedBinary8(this.data, 32);
    }

    public BigInteger ecgSysEventsCapturedAsBigInteger() {
        return Util.ConvertUnsignedBinary8BigInteger(this.data, 32);
    }

    public long ecgFilterOpsFailed() {
        return Util.ConvertUnsignedBinary4(this.data, 40);
    }

    public long ecgCaptureOpsFailed() {
        return Util.ConvertUnsignedBinary4(this.data, 44);
    }

    public static EventbindingGlobalStatistics create(byte[] Data2, int offset, int length) {
        return new EventbindingGlobalStatistics(Data2, offset, length);
    }

    static enum Field {
        ecgdsLen(0, 2),
        ecgdsId(2, 2),
        ecgdsVers(4, 1),
        ecgEbEventFilterOps(8, 8),
        ecgEbEventsCaptured(16, 8),
        ecgEbEventsDisabled(24, 4),
        ecgSysEventsCaptured(32, 8),
        ecgFilterOpsFailed(40, 4),
        ecgCaptureOpsFailed(44, 4);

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

