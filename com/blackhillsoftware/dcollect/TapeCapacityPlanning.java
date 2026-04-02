/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.dcollect;

import com.blackhillsoftware.dcollect.DcollectRecord;
import com.blackhillsoftware.dcollect.DcollectType;
import com.blackhillsoftware.smf.VRecord;
import com.blackhillsoftware.smf.internal.Util;
import java.util.HashMap;
import java.util.Map;

public final class TapeCapacityPlanning
extends DcollectRecord {
    TapeCapacityPlanning(byte[] Data2) {
        super(Data2);
        if (!this.dcurctyp().equals((Object)DcollectType.T)) {
            throw new IllegalArgumentException("Wrong record type " + this.dcurctyp().toString());
        }
    }

    TapeCapacityPlanning(VRecord record) {
        super(record);
        if (!this.dcurctyp().equals((Object)DcollectType.T)) {
            throw new IllegalArgumentException("Wrong record type " + this.dcurctyp().toString());
        }
    }

    public static TapeCapacityPlanning from(VRecord record) {
        return new TapeCapacityPlanning(record);
    }

    public TapeType utstype() {
        int value = Util.ConvertUnsignedBinary1(this.data, 24);
        return TapeType.from(value);
    }

    public int utstypeRawValue() {
        return Util.ConvertUnsignedBinary1(this.data, 24);
    }

    public int utfull() {
        return Util.ConvertSignedBinary4(this.data, 28);
    }

    public int utpart() {
        return Util.ConvertSignedBinary4(this.data, 32);
    }

    public int utempty() {
        return Util.ConvertSignedBinary4(this.data, 36);
    }

    public static enum TapeType {
        BACKUP(194),
        DUMP(196),
        MIGRATION(212),
        NOT_DEFINED(-16);

        private static Map<Integer, TapeType> valueMap;
        private final transient int tstype;

        private TapeType(int tstype) {
            this.tstype = tstype;
        }

        public static TapeType from(int value) {
            TapeType result = valueMap.get(value);
            if (result == null) {
                return NOT_DEFINED;
            }
            return result;
        }

        int tstype() {
            return this.tstype;
        }

        static {
            valueMap = new HashMap<Integer, TapeType>();
            for (TapeType x : TapeType.values()) {
                if (x == NOT_DEFINED) continue;
                valueMap.put(x.tstype, x);
            }
        }
    }

    static enum Field {
        utstype(24, 1),
        utfull(28, 4),
        utpart(32, 4),
        utempty(36, 4);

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

