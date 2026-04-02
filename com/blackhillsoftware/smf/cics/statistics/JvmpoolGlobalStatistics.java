/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class JvmpoolGlobalStatistics
extends SmfData {
    public static final int SJGIDR = 117;
    public static final int SJGVERS = 1;

    private JvmpoolGlobalStatistics(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int sjgdsLen() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public int sjgdsId() {
        return Util.ConvertUnsignedBinary2(this.data, 2);
    }

    public int sjgdsVers() {
        return Util.ConvertUnsignedBinary1(this.data, 4);
    }

    public long sjgCurrentJvms() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public long sjgPeakJvms() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public long sjgJvmReqsTotal() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public long sjgJvmReqsReuse() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public long sjgJvmReqsInit() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public long sjgJvmReqsMismatch() {
        return Util.ConvertUnsignedBinary4(this.data, 28);
    }

    public long sjgJvmReqsTerminate() {
        return Util.ConvertUnsignedBinary4(this.data, 32);
    }

    public long sjgCurrentCacheJvms() {
        return Util.ConvertUnsignedBinary4(this.data, 40);
    }

    public long sjgPeakCacheJvms() {
        return Util.ConvertUnsignedBinary4(this.data, 44);
    }

    public long sjgJvmReqsCache() {
        return Util.ConvertUnsignedBinary4(this.data, 52);
    }

    public static JvmpoolGlobalStatistics create(byte[] Data2, int offset, int length) {
        return new JvmpoolGlobalStatistics(Data2, offset, length);
    }

    static enum Field {
        sjgdsLen(0, 2),
        sjgdsId(2, 2),
        sjgdsVers(4, 1),
        sjgCurrentJvms(8, 4),
        sjgPeakJvms(12, 4),
        sjgJvmReqsTotal(16, 4),
        sjgJvmReqsReuse(20, 4),
        sjgJvmReqsInit(24, 4),
        sjgJvmReqsMismatch(28, 4),
        sjgJvmReqsTerminate(32, 4),
        sjgCurrentCacheJvms(40, 4),
        sjgPeakCacheJvms(44, 4),
        sjgJvmReqsCache(52, 4);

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

