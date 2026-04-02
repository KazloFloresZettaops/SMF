/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42.subtype4;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import com.blackhillsoftware.smf.smf42.subtype4.ConcurrentCopyVolumeStatistics;
import java.util.List;

public final class ConcurrentCopySsidHeader
extends SmfData {
    public static final int S42CSIDH_LEN = 24;
    private List<ConcurrentCopyVolumeStatistics> m_concurrentCopyVolumeStatistics = null;

    private ConcurrentCopySsidHeader(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int s42csnxt() {
        return Util.ConvertSignedBinary4(this.data, 0);
    }

    public int s42csid() {
        return Util.ConvertUnsignedBinary2(this.data, 4);
    }

    public int s42csidp() {
        return Util.ConvertUnsignedBinary1(this.data, 6);
    }

    public long s42csmsf() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public int s42csvlo() {
        return Util.ConvertSignedBinary4(this.data, 12);
    }

    public int s42csvln() {
        return Util.ConvertUnsignedBinary2(this.data, 16);
    }

    public int s42csvll() {
        return Util.ConvertUnsignedBinary2(this.data, 18);
    }

    public List<ConcurrentCopyVolumeStatistics> ConcurrentCopyVolumeStatistics() {
        this.m_concurrentCopyVolumeStatistics = Util.sectionsFromTriplet(this.m_concurrentCopyVolumeStatistics, this.data, () -> this.s42csvlo(), () -> this.s42csvll(), () -> this.s42csvln(), ConcurrentCopyVolumeStatistics::create);
        return this.m_concurrentCopyVolumeStatistics;
    }

    public static ConcurrentCopySsidHeader create(byte[] Data2, int offset, int length) {
        return new ConcurrentCopySsidHeader(Data2, offset, length);
    }

    static enum Field {
        s42csnxt(0, 4),
        s42csid(4, 2),
        s42csidp(6, 1),
        s42csmsf(8, 4),
        s42csvlo(12, 4),
        s42csvln(16, 2),
        s42csvll(18, 2);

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

