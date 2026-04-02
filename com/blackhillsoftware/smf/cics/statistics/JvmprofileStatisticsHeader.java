/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.cics.statistics.values.SjrProfileClassCache;
import com.blackhillsoftware.smf.internal.Util;

public final class JvmprofileStatisticsHeader
extends SmfData {
    public static final int SJR_PROFILE_HDR_LEN = 280;

    private JvmprofileStatisticsHeader(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public String sjrProfileName() {
        return Util.ConvertEbcdic(this.data, 0, 8);
    }

    public String sjrProfilePathName() {
        return Util.ConvertEbcdic(this.data, 8, 255);
    }

    public SjrProfileClassCache sjrProfileClassCache() {
        int value = Util.ConvertUnsignedBinary1(this.data, 264);
        return SjrProfileClassCache.from(value);
    }

    public int sjrProfileClassCacheRawValue() {
        return Util.ConvertUnsignedBinary1(this.data, 264);
    }

    public int sjrProfileModes() {
        return Util.ConvertUnsignedBinary2(this.data, 276);
    }

    public static JvmprofileStatisticsHeader create(byte[] Data2, int offset, int length) {
        return new JvmprofileStatisticsHeader(Data2, offset, length);
    }

    static enum Field {
        sjrProfileName(0, 8),
        sjrProfilePathName(8, 255),
        sjrProfileClassCache(264, 1),
        sjrProfileModes(276, 2);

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

