/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.readerbuilder;

import com.blackhillsoftware.smf.SmfRecordReader;
import com.blackhillsoftware.smf.readerbuilder.ReaderBuilderBase;
import java.io.IOException;
import java.util.Objects;

class DDReaderBuilder<T extends DDReaderBuilder<T>>
extends ReaderBuilderBase<DDReaderBuilder<T>> {
    private String source;

    DDReaderBuilder(String source) {
        Objects.requireNonNull(source);
        this.source = source;
    }

    @Override
    protected DDReaderBuilder<T> self() {
        return this;
    }

    @Override
    protected SmfRecordReader createReader() throws IOException {
        return SmfRecordReader.fromDD(this.source);
    }
}

