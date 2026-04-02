/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.readerbuilder;

import com.blackhillsoftware.smf.SmfRecordReaderBuilder;
import com.blackhillsoftware.smf.readerbuilder.ByteArrayReaderBuilder;
import com.blackhillsoftware.smf.readerbuilder.DDReaderBuilder;
import com.blackhillsoftware.smf.readerbuilder.LogstreamBuilder;
import com.blackhillsoftware.smf.readerbuilder.NameReaderBuilder;
import com.blackhillsoftware.smf.readerbuilder.StreamReaderBuilder;
import java.io.InputStream;

public class Builders {
    public static LogstreamBuilder<?> logstreamBuilder(String name) {
        return new LogstreamBuilder(name);
    }

    public static StreamReaderBuilder<?> streamBuilder(InputStream stream) {
        return new StreamReaderBuilder(stream);
    }

    public static SmfRecordReaderBuilder ddnameBuilder(String ddname) {
        return new DDReaderBuilder(ddname);
    }

    public static SmfRecordReaderBuilder nameBuilder(String name) {
        return new NameReaderBuilder(name);
    }

    public static SmfRecordReaderBuilder byteArraysBuilder(Iterable<byte[]> source) {
        return new ByteArrayReaderBuilder(source);
    }
}

