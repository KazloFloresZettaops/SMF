/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.readerbuilder;

import com.blackhillsoftware.smf.SmfRecordReader;
import com.blackhillsoftware.smf.readerbuilder.ReaderBuilderBase;
import java.io.IOException;
import java.util.Objects;

class NameReaderBuilder<T extends NameReaderBuilder<T>>
extends ReaderBuilderBase<NameReaderBuilder<T>> {
    private String source;

    NameReaderBuilder(String source) {
        Objects.requireNonNull(source);
        this.source = source;
    }

    @Override
    protected NameReaderBuilder<T> self() {
        return this;
    }

    @Override
    protected SmfRecordReader createReader() throws IOException {
        return SmfRecordReader.fromName(this.source);
    }
}

