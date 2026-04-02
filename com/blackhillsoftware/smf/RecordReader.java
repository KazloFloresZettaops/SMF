/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf;

import com.blackhillsoftware.smf.Data;
import java.io.IOException;
import java.util.Queue;

abstract class RecordReader<T extends Data> {
    protected volatile boolean closed = false;
    protected Object closeLock = new Object();
    protected boolean eof = false;

    RecordReader() {
    }

    abstract int refill(Queue<T> var1, int var2) throws IOException;

    public abstract T read() throws IOException;
}

