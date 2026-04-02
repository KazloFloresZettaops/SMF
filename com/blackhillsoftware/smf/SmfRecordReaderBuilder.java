/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf;

import com.blackhillsoftware.smf.SmfRecordReader;
import java.io.IOException;

public abstract class SmfRecordReaderBuilder {
    public abstract SmfRecordReaderBuilder include(int var1);

    public abstract SmfRecordReaderBuilder include(int var1, int var2);

    public abstract SmfRecordReader build() throws IOException;
}

