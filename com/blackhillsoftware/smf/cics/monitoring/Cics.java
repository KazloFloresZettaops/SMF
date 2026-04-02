/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.cics.monitoring;

import com.blackhillsoftware.smf.internal.Packed;
import com.blackhillsoftware.smf.internal.Util;

class Cics {
    Cics() {
    }

    static Object transactionId(byte[] data, int offset, int length) {
        if (Packed.isValid(data, offset, length)) {
            return Util.ConvertPacked4(data, offset);
        }
        byte first = data[offset];
        if (first == 64 || first == 0) {
            String fieldAsString = Util.ConvertEbcdic(data, offset, length);
            if (fieldAsString.length() > 1) {
                fieldAsString = fieldAsString.substring(1);
            }
            return fieldAsString;
        }
        return Util.ConvertEbcdic(data, offset, length);
    }
}

