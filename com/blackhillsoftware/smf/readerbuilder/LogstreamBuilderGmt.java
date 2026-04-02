/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.readerbuilder;

import com.blackhillsoftware.smf.readerbuilder.LogstreamBuilder;
import com.blackhillsoftware.smf.readerbuilder.LogstreamBuilderCommon;
import java.time.ZonedDateTime;
import java.util.Objects;

public class LogstreamBuilderGmt<T extends LogstreamBuilderGmt<T>>
extends LogstreamBuilderCommon<LogstreamBuilderGmt<T>, LogstreamBuilderGmt<T>> {
    @Override
    protected LogstreamBuilderGmt<T> self() {
        return this;
    }

    <T1 extends LogstreamBuilder<T1>> LogstreamBuilderGmt(LogstreamBuilder<T1> other) {
        super(other);
    }

    public LogstreamBuilderGmt<T> from(ZonedDateTime zonedDateTime) {
        Objects.requireNonNull(zonedDateTime);
        if (this.parms.toZonedDateTime != null && zonedDateTime.isAfter(this.parms.toZonedDateTime)) {
            throw new IllegalArgumentException("FROM time is after TO time");
        }
        this.parms.fromZonedDateTime = zonedDateTime;
        return this.self();
    }

    public LogstreamBuilderGmt<T> to(ZonedDateTime zonedDateTime) {
        Objects.requireNonNull(zonedDateTime);
        if (this.parms.fromZonedDateTime != null && zonedDateTime.isBefore(this.parms.fromZonedDateTime)) {
            throw new IllegalArgumentException("TO time is before FROM time");
        }
        this.parms.toZonedDateTime = zonedDateTime;
        return this.self();
    }
}

