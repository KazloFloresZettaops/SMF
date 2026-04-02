/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.readerbuilder;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZonedDateTime;

class LogstreamBuilderParms {
    String lsname;
    String sid = null;
    Duration smep = null;
    LocalDate currentLocalDate = null;
    LocalDateTime fromLocalDateTime = null;
    ZonedDateTime fromZonedDateTime = null;
    LocalDateTime toLocalDateTime = null;
    ZonedDateTime toZonedDateTime = null;

    LogstreamBuilderParms(String lsname) {
        this.lsname = lsname;
    }
}

