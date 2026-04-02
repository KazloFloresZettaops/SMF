/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42.subtype4;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import com.blackhillsoftware.smf.smf42.subtype4.EavConcurrentCopyVolumeStatistics;
import java.util.List;

public final class EavConcurrentCopySsidHeader
extends SmfData {
    public static final int S42VSIDH_LEN = 32;
    private List<EavConcurrentCopyVolumeStatistics> m_eavConcurrentCopyVolumeStatistics = null;

    private EavConcurrentCopySsidHeader(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int s42vsnxt() {
        return Util.ConvertSignedBinary4(this.data, 0);
    }

    public int s42vsid() {
        return Util.ConvertUnsignedBinary2(this.data, 4);
    }

    public int s42vsidp() {
        return Util.ConvertUnsignedBinary1(this.data, 6);
    }

    public long s42vsmsf() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public int s42vsvlo() {
        return Util.ConvertSignedBinary4(this.data, 20);
    }

    public int s42vsvln() {
        return Util.ConvertUnsignedBinary2(this.data, 24);
    }

    public int s42vsvll() {
        return Util.ConvertUnsignedBinary2(this.data, 26);
    }

    public List<EavConcurrentCopyVolumeStatistics> EavConcurrentCopyVolumeStatistics() {
        this.m_eavConcurrentCopyVolumeStatistics = Util.sectionsFromTriplet(this.m_eavConcurrentCopyVolumeStatistics, this.data, () -> this.s42vsvlo(), () -> this.s42vsvll(), () -> this.s42vsvln(), EavConcurrentCopyVolumeStatistics::create);
        return this.m_eavConcurrentCopyVolumeStatistics;
    }

    public static EavConcurrentCopySsidHeader create(byte[] Data2, int offset, int length) {
        return new EavConcurrentCopySsidHeader(Data2, offset, length);
    }

    static enum Field {
        s42vsnxt(0, 4),
        s42vsid(4, 2),
        s42vsidp(6, 1),
        s42vsmsf(8, 4),
        s42vsvlo(20, 4),
        s42vsvln(24, 2),
        s42vsvll(26, 2);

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

