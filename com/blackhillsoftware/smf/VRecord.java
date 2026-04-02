/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf;

import com.blackhillsoftware.smf.Data;
import com.blackhillsoftware.smf.internal.Util;

public class VRecord
extends Data {
    public VRecord(byte[] data) {
        super(data);
    }

    public VRecord(VRecord record) {
        super(record.data);
    }

    public static int recordLength(byte[] data) {
        return Util.ConvertUnsignedBinary2(data, 0);
    }

    public int recordLength() {
        return VRecord.recordLength(this.data);
    }
}

