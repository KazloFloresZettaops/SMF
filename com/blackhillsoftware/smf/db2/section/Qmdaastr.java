/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.db2.section;

import com.blackhillsoftware.smf.SmfData;
import com.blackhillsoftware.smf.db2.section.QmdaastrD;

public class Qmdaastr
extends SmfData {
    public Qmdaastr(byte[] Data2, int offset, int length, QmdaastrD extension) {
        super(Data2, offset, length);
        if (extension != null) {
            byte[] extended = new byte[length + extension.qmdaastrLen()];
            System.arraycopy(Data2, offset, extended, 0, length);
            System.arraycopy(extension.qmdaastrVar(), 0, extended, length, extension.qmdaastrLen());
            this.data = extended;
        }
    }
}

