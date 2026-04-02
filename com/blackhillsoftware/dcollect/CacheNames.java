/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.dcollect;

import com.blackhillsoftware.dcollect.DcollectRecord;
import com.blackhillsoftware.dcollect.DcollectType;
import com.blackhillsoftware.smf.VRecord;
import com.blackhillsoftware.smf.internal.Util;
import java.util.ArrayList;
import java.util.List;

public final class CacheNames
extends DcollectRecord {
    List<String> m_dcnsesnm = null;

    CacheNames(byte[] Data2) {
        super(Data2);
        if (!this.dcurctyp().equals((Object)DcollectType.CN)) {
            throw new IllegalArgumentException("Wrong record type " + this.dcurctyp().toString());
        }
    }

    CacheNames(VRecord record) {
        super(record);
        if (!this.dcurctyp().equals((Object)DcollectType.CN)) {
            throw new IllegalArgumentException("Wrong record type " + this.dcurctyp().toString());
        }
    }

    public static CacheNames from(VRecord record) {
        return new CacheNames(record);
    }

    public String dcncsnam() {
        return Util.ConvertEbcdic(this.data, 24, 8);
    }

    public List<String> dcnsesnm() {
        if (this.m_dcnsesnm != null) {
            return this.m_dcnsesnm;
        }
        ArrayList<String> result = new ArrayList<String>();
        for (int i = 0; i < 8; ++i) {
            result.add(Util.ConvertEbcdic(this.data, 32 + i * 16, 16));
        }
        this.m_dcnsesnm = result;
        return this.m_dcnsesnm;
    }

    static enum Field {
        dcncsnam(24, 8),
        dcnsesnm(32, 16);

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

