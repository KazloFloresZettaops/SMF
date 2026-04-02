/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.internal;

import com.blackhillsoftware.smf.db2.SmfDb2Record;

public interface CreateDb2Section<T> {
    public T createSection(byte[] var1, int var2, int var3, SmfDb2Record var4);
}

