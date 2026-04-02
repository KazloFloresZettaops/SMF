/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics;

import com.blackhillsoftware.smf.cics.statistics.StatisticsDataSection;
import com.blackhillsoftware.smf.internal.Util;

public final class EventProcessGlobalStatistics
extends StatisticsDataSection {
    public static final int EPGDS_LENGTH = 176;
    public static final int EPGIDE = 142;
    public static final int EPG_VERS = 1;

    private EventProcessGlobalStatistics(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int epgdsLen() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public int epgdsId() {
        return Util.ConvertUnsignedBinary2(this.data, 2);
    }

    public int epgdsVers() {
        return Util.ConvertUnsignedBinary1(this.data, 4);
    }

    public long epgPutEvents() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public long epgCommitForwardEvents() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public long epgCommitBackwardEvents() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public long epgCurrentEvcQueue() {
        return Util.ConvertUnsignedBinary4(this.data, 36);
    }

    public long epgPeakEvcQueue() {
        return Util.ConvertUnsignedBinary4(this.data, 40);
    }

    public long epgCurrentTransQueue() {
        return Util.ConvertUnsignedBinary4(this.data, 44);
    }

    public long epgPeakTransQueue() {
        return Util.ConvertUnsignedBinary4(this.data, 48);
    }

    public long epgAsyncNormalEvents() {
        return Util.ConvertUnsignedBinary4(this.data, 52);
    }

    public long epgAsyncPriorityEvents() {
        return Util.ConvertUnsignedBinary4(this.data, 56);
    }

    public long epgTransEvents() {
        return Util.ConvertUnsignedBinary4(this.data, 76);
    }

    public long epgTransEventsDiscarded() {
        return Util.ConvertUnsignedBinary4(this.data, 80);
    }

    public long epgSyncEvents() {
        return Util.ConvertUnsignedBinary4(this.data, 84);
    }

    public long epgSyncEventsFailed() {
        return Util.ConvertUnsignedBinary4(this.data, 88);
    }

    public long epgDispatchersAttached() {
        return Util.ConvertUnsignedBinary4(this.data, 100);
    }

    public long epgCurrentDispatchers() {
        return Util.ConvertUnsignedBinary4(this.data, 104);
    }

    public long epgPeakDispatchers() {
        return Util.ConvertUnsignedBinary4(this.data, 108);
    }

    public long epgCustomAdapterEvents() {
        return Util.ConvertUnsignedBinary4(this.data, 116);
    }

    public long epgWmqAdapterEvents() {
        return Util.ConvertUnsignedBinary4(this.data, 120);
    }

    public long epgTransAdapterEvents() {
        return Util.ConvertUnsignedBinary4(this.data, 124);
    }

    public long epgTsqueueAdapterEvents() {
        return Util.ConvertUnsignedBinary4(this.data, 128);
    }

    public long epgHttpAdapterEvents() {
        return Util.ConvertUnsignedBinary4(this.data, 132);
    }

    public long epgTdqueueAdapterEvents() {
        return Util.ConvertUnsignedBinary4(this.data, 136);
    }

    public long epgDispatchFailureConfig() {
        return Util.ConvertUnsignedBinary4(this.data, 140);
    }

    public long epgDispatchFailureOther() {
        return Util.ConvertUnsignedBinary4(this.data, 144);
    }

    public long epgAdapterFailureConfig() {
        return Util.ConvertUnsignedBinary4(this.data, 148);
    }

    public long epgAdapterFailureOther() {
        return Util.ConvertUnsignedBinary4(this.data, 152);
    }

    public long epgEventsAdapterUnavail() {
        return Util.ConvertUnsignedBinary4(this.data, 156);
    }

    public static EventProcessGlobalStatistics create(byte[] Data2, int offset, int length) {
        return new EventProcessGlobalStatistics(Data2, offset, length);
    }

    static enum Field {
        epgdsLen(0, 2),
        epgdsId(2, 2),
        epgdsVers(4, 1),
        epgPutEvents(8, 4),
        epgCommitForwardEvents(20, 4),
        epgCommitBackwardEvents(24, 4),
        epgCurrentEvcQueue(36, 4),
        epgPeakEvcQueue(40, 4),
        epgCurrentTransQueue(44, 4),
        epgPeakTransQueue(48, 4),
        epgAsyncNormalEvents(52, 4),
        epgAsyncPriorityEvents(56, 4),
        epgTransEvents(76, 4),
        epgTransEventsDiscarded(80, 4),
        epgSyncEvents(84, 4),
        epgSyncEventsFailed(88, 4),
        epgDispatchersAttached(100, 4),
        epgCurrentDispatchers(104, 4),
        epgPeakDispatchers(108, 4),
        epgCustomAdapterEvents(116, 4),
        epgWmqAdapterEvents(120, 4),
        epgTransAdapterEvents(124, 4),
        epgTsqueueAdapterEvents(128, 4),
        epgHttpAdapterEvents(132, 4),
        epgTdqueueAdapterEvents(136, 4),
        epgDispatchFailureConfig(140, 4),
        epgDispatchFailureOther(144, 4),
        epgAdapterFailureConfig(148, 4),
        epgAdapterFailureOther(152, 4),
        epgEventsAdapterUnavail(156, 4);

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

