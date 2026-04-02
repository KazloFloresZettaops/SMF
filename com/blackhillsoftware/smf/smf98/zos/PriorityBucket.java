/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.smf98.zos;

import com.blackhillsoftware.smf.smf98.JobPriority;

public class PriorityBucket<T> {
    private JobPriority priority;
    private T value;

    PriorityBucket(JobPriority priority, T value) {
        this.priority = priority;
        this.value = value;
    }

    public JobPriority priority() {
        return this.priority;
    }

    public T value() {
        return this.value;
    }
}

