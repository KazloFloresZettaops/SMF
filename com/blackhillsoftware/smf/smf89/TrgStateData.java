/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf89;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;

public final class TrgStateData
extends SmfData {
    private TrgStateData(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public String smf89t2trgProdInfo() {
        return Util.ConvertEbcdic(this.data, 0, 62);
    }

    public String smf89t2trgProdOwner() {
        return Util.ConvertEbcdic(this.data, 0, 16);
    }

    public String smf89t2trgProdName() {
        return Util.ConvertEbcdic(this.data, 16, 16);
    }

    public String smf89t2trgFeatureName() {
        return Util.ConvertEbcdic(this.data, 32, 16);
    }

    public String smf89t2trgProdVers() {
        return Util.ConvertEbcdic(this.data, 48, 2);
    }

    public String smf89t2trgProdRel() {
        return Util.ConvertEbcdic(this.data, 50, 2);
    }

    public String smf89t2trgProdMod() {
        return Util.ConvertEbcdic(this.data, 52, 2);
    }

    public String smf89t2trgProdId() {
        return Util.ConvertEbcdic(this.data, 54, 8);
    }

    public String smf89t2trgName() {
        return Util.ConvertEbcdic(this.data, 64, 8);
    }

    public long smf89t2trgNumInstances() {
        return Util.ConvertUnsignedBinary4(this.data, 72);
    }

    public static TrgStateData create(byte[] Data2, int offset, int length) {
        return new TrgStateData(Data2, offset, length);
    }

    static enum Field {
        smf89t2trgProdInfo(0, 62),
        smf89t2trgProdOwner(0, 16),
        smf89t2trgProdName(16, 16),
        smf89t2trgFeatureName(32, 16),
        smf89t2trgProdVers(48, 2),
        smf89t2trgProdRel(50, 2),
        smf89t2trgProdMod(52, 2),
        smf89t2trgProdId(54, 8),
        smf89t2trgName(64, 8),
        smf89t2trgNumInstances(72, 4);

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

