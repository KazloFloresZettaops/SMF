/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.statistics;

import com.blackhillsoftware.smf.cics.statistics.StatisticsDataSection;
import com.blackhillsoftware.smf.internal.Util;

public final class WebUrimapGlobalStatistics
extends StatisticsDataSection {
    public static final int WBGIDE = 101;

    private WebUrimapGlobalStatistics(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int wbgdsLen() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public int wbgdsId() {
        return Util.ConvertUnsignedBinary2(this.data, 2);
    }

    public int wbgdsVers() {
        return Util.ConvertUnsignedBinary1(this.data, 4);
    }

    public long wbgUrimapReferenceCount() {
        return Util.ConvertUnsignedBinary4(this.data, 8);
    }

    public long wbgUrimapMatchDisabled() {
        return Util.ConvertUnsignedBinary4(this.data, 12);
    }

    public long wbgUrimapNoMatchCount() {
        return Util.ConvertUnsignedBinary4(this.data, 16);
    }

    public long wbgUrimapMatchCount() {
        return Util.ConvertUnsignedBinary4(this.data, 20);
    }

    public long wbgUrimapMatchRedirect() {
        return Util.ConvertUnsignedBinary4(this.data, 24);
    }

    public long wbgUrimapMatchAnalyzer() {
        return Util.ConvertUnsignedBinary4(this.data, 28);
    }

    public long wbgUrimapStaticContent() {
        return Util.ConvertUnsignedBinary4(this.data, 32);
    }

    public long wbgUrimapDynamicContent() {
        return Util.ConvertUnsignedBinary4(this.data, 36);
    }

    public long wbgUrimapPipelineReqs() {
        return Util.ConvertUnsignedBinary4(this.data, 40);
    }

    public long wbgUrimapSchemeHttp() {
        return Util.ConvertUnsignedBinary4(this.data, 44);
    }

    public long wbgUrimapSchemeHttps() {
        return Util.ConvertUnsignedBinary4(this.data, 48);
    }

    public long wbgHostDisabledCount() {
        return Util.ConvertUnsignedBinary4(this.data, 56);
    }

    public long wbgUrimapAtomservReqs() {
        return Util.ConvertUnsignedBinary4(this.data, 60);
    }

    public long wbgUrimapJvmserverReqs() {
        return Util.ConvertUnsignedBinary4(this.data, 64);
    }

    public long wbgUrimapEntrypointRef() {
        return Util.ConvertUnsignedBinary4(this.data, 68);
    }

    public long wbgUrimapDirectAttach() {
        return Util.ConvertUnsignedBinary4(this.data, 72);
    }

    public long wbgUrimapSchemeJms() {
        return Util.ConvertUnsignedBinary4(this.data, 76);
    }

    public long wbgUrimapSchemeIiop() {
        return Util.ConvertUnsignedBinary4(this.data, 80);
    }

    public static WebUrimapGlobalStatistics create(byte[] Data2, int offset, int length) {
        return new WebUrimapGlobalStatistics(Data2, offset, length);
    }

    static enum Field {
        wbgdsLen(0, 2),
        wbgdsId(2, 2),
        wbgdsVers(4, 1),
        wbgUrimapReferenceCount(8, 4),
        wbgUrimapMatchDisabled(12, 4),
        wbgUrimapNoMatchCount(16, 4),
        wbgUrimapMatchCount(20, 4),
        wbgUrimapMatchRedirect(24, 4),
        wbgUrimapMatchAnalyzer(28, 4),
        wbgUrimapStaticContent(32, 4),
        wbgUrimapDynamicContent(36, 4),
        wbgUrimapPipelineReqs(40, 4),
        wbgUrimapSchemeHttp(44, 4),
        wbgUrimapSchemeHttps(48, 4),
        wbgHostDisabledCount(56, 4),
        wbgUrimapAtomservReqs(60, 4),
        wbgUrimapJvmserverReqs(64, 4),
        wbgUrimapEntrypointRef(68, 4),
        wbgUrimapDirectAttach(72, 4),
        wbgUrimapSchemeJms(76, 4),
        wbgUrimapSchemeIiop(80, 4);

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

