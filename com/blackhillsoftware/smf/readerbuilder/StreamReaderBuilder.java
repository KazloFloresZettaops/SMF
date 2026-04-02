/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.readerbuilder;

import com.blackhillsoftware.smf.SmfRecordReader;
import com.blackhillsoftware.smf.readerbuilder.ReaderBuilderBase;
import java.io.IOException;
import java.io.InputStream;
import java.util.Objects;

public class StreamReaderBuilder<T extends StreamReaderBuilder<T>>
extends ReaderBuilderBase<StreamReaderBuilder<T>> {
    private InputStream source;
    private SmfRecordReader.RecordFormat recfm = SmfRecordReader.RecordFormat.AUTODETECT;

    StreamReaderBuilder(InputStream source) {
        Objects.requireNonNull(source);
        this.source = source;
    }

    @Override
    protected StreamReaderBuilder<T> self() {
        return this;
    }

    public StreamReaderBuilder<T> recfm(SmfRecordReader.RecordFormat recfm) {
        this.recfm = recfm;
        return this.self();
    }

    @Override
    protected SmfRecordReader createReader() throws IOException {
        return SmfRecordReader.fromStream(this.source, this.recfm);
    }
}

