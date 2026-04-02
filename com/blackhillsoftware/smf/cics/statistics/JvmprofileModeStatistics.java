/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.cics.statistics.values.SjrStorageKey;
import com.blackhillsoftware.smf.internal.Util;

public final class JvmprofileModeStatistics
extends SmfData {
    public static final int SJR_PROFILE_MODE_LEN = 72;
    public static final int SJR_IDR = 118;
    public static final int SJR_VERS = 1;

    private JvmprofileModeStatistics(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public SjrStorageKey sjrStorageKey() {
        int value = Util.ConvertUnsignedBinary1(this.data, 0);
        return SjrStorageKey.from(value);
    }

    public int sjrStorageKeyRawValue() {
        return Util.ConvertUnsignedBinary1(this.data, 0);
    }

    public long sjrProfileRequests() {
        return Util.ConvertUnsignedBinary4(this.data, 4);
    }

    public long sjrCurrProfileUse() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public long sjrPeakProfileUse() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public long sjrNewJvmsCreated() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public long sjrMismatchStealer() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public long sjrMismatchVictim() {
        return Util.ConvertUnsignedBinary4(this.data, 28);
    }

    public long sjrLeHeapHwm() {
        return Util.ConvertUnsignedBinary4(this.data, 32);
    }

    public long sjrJvmHeapHwm() {
        return Util.ConvertUnsignedBinary4(this.data, 36);
    }

    public long sjrJvmsDestroyedSos() {
        return Util.ConvertUnsignedBinary4(this.data, 40);
    }

    public long sjrGcCount() {
        return Util.ConvertUnsignedBinary4(this.data, 44);
    }

    public String sjrProfileXmxValue() {
        return Util.ConvertEbcdic(this.data, 56, 8);
    }

    public static JvmprofileModeStatistics create(byte[] Data2, int offset, int length) {
        return new JvmprofileModeStatistics(Data2, offset, length);
    }

    static enum Field {
        sjrStorageKey(0, 1),
        sjrProfileRequests(4, 4),
        sjrCurrProfileUse(8, 4),
        sjrPeakProfileUse(12, 4),
        sjrNewJvmsCreated(16, 4),
        sjrMismatchStealer(24, 4),
        sjrMismatchVictim(28, 4),
        sjrLeHeapHwm(32, 4),
        sjrJvmHeapHwm(36, 4),
        sjrJvmsDestroyedSos(40, 4),
        sjrGcCount(44, 4),
        sjrProfileXmxValue(56, 8);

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

