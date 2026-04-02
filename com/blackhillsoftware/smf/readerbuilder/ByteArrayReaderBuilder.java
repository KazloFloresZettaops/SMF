/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.readerbuilder;

import com.blackhillsoftware.smf.SmfRecordReader;
import com.blackhillsoftware.smf.readerbuilder.ReaderBuilderBase;
import java.io.IOException;
import java.util.Objects;

class ByteArrayReaderBuilder<T extends ByteArrayReaderBuilder<T>>
extends ReaderBuilderBase<ByteArrayReaderBuilder<T>> {
    private Iterable<byte[]> source;

    ByteArrayReaderBuilder(Iterable<byte[]> source) {
        Objects.requireNonNull(source);
        this.source = source;
    }

    @Override
    protected ByteArrayReaderBuilder<T> self() {
        return this;
    }

    @Override
    protected SmfRecordReader createReader() throws IOException {
        return SmfRecordReader.fromByteArrays(this.source);
    }
}

