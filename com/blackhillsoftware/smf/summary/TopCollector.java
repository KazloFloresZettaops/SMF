/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blackhillsoftware.smf.summary;

import com.blackhillsoftware.smf.summary.Top;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collector;

class TopCollector<T>
implements Collector<T, Top<T>, List<T>> {
    private int n;
    Comparator<? super T> comparator;

    public static <T> Collector<T, ?, List<T>> values(int n, Comparator<? super T> comparator) {
        return new TopCollector<T>(n, comparator);
    }

    TopCollector(int n, Comparator<? super T> comparator) {
        this.n = n;
        this.comparator = comparator;
    }

    @Override
    public Supplier<Top<T>> supplier() {
        return () -> new Top<T>(this.n, this.comparator);
    }

    @Override
    public BiConsumer<Top<T>, T> accumulator() {
        return (a, b) -> a.add(b);
    }

    @Override
    public BinaryOperator<Top<T>> combiner() {
        return (a, b) -> {
            a.addAll(b);
            return a;
        };
    }

    @Override
    public Function<Top<T>, List<T>> finisher() {
        return a -> a.toList();
    }

    @Override
    public Set<Collector.Characteristics> characteristics() {
        return Collections.singleton(Collector.Characteristics.UNORDERED);
    }
}

