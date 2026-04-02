/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf42.subtype5;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.internal.Util;
import com.blackhillsoftware.smf.smf42.subtype5.HighResponseTimeEntry;
import java.util.ArrayList;
import java.util.List;

public final class SystemIoHighResponseTime
extends SmfData {
    public static final int SMF4205J_LEN = 40;
    private List<HighResponseTimeEntry> m_HighResponseTimeEntry = null;

    private SystemIoHighResponseTime(byte[] Data2, int offset, int length) {
        super(Data2, offset, length);
    }

    public int s42vsxnj() {
        return Util.ConvertUnsignedBinary2(this.data, 0);
    }

    public List<HighResponseTimeEntry> highResponseTimeEntries() {
        if (this.m_HighResponseTimeEntry == null) {
            this.m_HighResponseTimeEntry = new ArrayList<HighResponseTimeEntry>();
            for (int i = 0; i < this.s42vsxnj(); ++i) {
                HighResponseTimeEntry entry = HighResponseTimeEntry.create(this.data, Field.s42vsxaa.offset + i * (40 - Field.s42vsxaa.offset), 40 - Field.s42vsxaa.offset);
                this.m_HighResponseTimeEntry.add(entry);
            }
        }
        return this.m_HighResponseTimeEntry;
    }

    public static SystemIoHighResponseTime create(byte[] Data2, int offset, int length) {
        return new SystemIoHighResponseTime(Data2, offset, length);
    }

    static enum Field {
        s42vsxnj(0, 2),
        s42vsxaa(4, 32);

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

