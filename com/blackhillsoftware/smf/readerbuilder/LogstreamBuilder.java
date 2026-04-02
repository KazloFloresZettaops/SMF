/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.readerbuilder;

import com.blackhillsoftware.smf.readerbuilder.LogstreamBuilderCommon;
import com.blackhillsoftware.smf.readerbuilder.LogstreamBuilderGmt;
import com.blackhillsoftware.smf.readerbuilder.LogstreamBuilderLocal;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZonedDateTime;

public class LogstreamBuilder<T extends LogstreamBuilder<T>>
extends LogstreamBuilderCommon<LogstreamBuilder<T>, LogstreamBuilder<T>> {
    @Override
    protected LogstreamBuilder<T> self() {
        return this;
    }

    LogstreamBuilder(String lsname) {
        super(lsname);
    }

    public LogstreamBuilderLocal<?> from(LocalTime localTime) {
        return new LogstreamBuilderLocal(this.self()).from(localTime);
    }

    public LogstreamBuilderLocal<?> from(LocalDateTime localDateTime) {
        return new LogstreamBuilderLocal(this.self()).from(localDateTime);
    }

    public LogstreamBuilderLocal<?> to(LocalTime localTime) {
        return new LogstreamBuilderLocal(this.self()).to(localTime);
    }

    public LogstreamBuilderLocal<?> to(LocalDateTime localDateTime) {
        return new LogstreamBuilderLocal(this.self()).to(localDateTime);
    }

    public LogstreamBuilderGmt<?> from(ZonedDateTime zonedDateTime) {
        return new LogstreamBuilderGmt(this.self()).from(zonedDateTime);
    }

    public LogstreamBuilderGmt<?> to(ZonedDateTime zonedDateTime) {
        return new LogstreamBuilderGmt(this.self()).to(zonedDateTime);
    }
}

