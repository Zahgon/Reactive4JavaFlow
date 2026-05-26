/*
 * Copyright 2017 David Karnok
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package hu.akarnokd.reactive4javaflow;

import hu.akarnokd.reactive4javaflow.functionals.*;
import hu.akarnokd.reactive4javaflow.impl.*;
import hu.akarnokd.reactive4javaflow.impl.consumers.*;
import hu.akarnokd.reactive4javaflow.impl.operators.*;
import hu.akarnokd.reactive4javaflow.impl.schedulers.ImmediateSchedulerService;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.Function;
import java.util.stream.*;

public abstract class Folyam<T> implements FolyamPublisher<T> {

    @SuppressWarnings("unchecked")
    @Override
    public final void subscribe(Flow.Subscriber<? super T> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void subscribe(FolyamSubscriber<? super T> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected abstract void subscribeActual(FolyamSubscriber<? super T> s);

    public final <R> R to(Function<? super Folyam<T>, R> converter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <R> Folyam<R> compose(FolyamTransformer<T, R> composer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final AutoDisposable subscribe() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final AutoDisposable subscribe(CheckedConsumer<? super T> onNext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final AutoDisposable subscribe(CheckedConsumer<? super T> onNext, CheckedConsumer<? super Throwable> onError) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final AutoDisposable subscribe(CheckedConsumer<? super T> onNext, CheckedConsumer<? super Throwable> onError, CheckedRunnable onComplete) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public final void safeSubscribe(Flow.Subscriber<? super T> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final TestConsumer<T> test() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final TestConsumer<T> test(long initialRequest) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final TestConsumer<T> test(long initialRequest, boolean cancelled, int fusionMode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <E extends Flow.Subscriber<? super T>> E subscribeWith(E s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // -----------------------------------------------------------------------------------
    // Source operators
    // -----------------------------------------------------------------------------------
    public static <T> Folyam<T> just(T item) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public static <T> Folyam<T> empty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public static <T> Folyam<T> never() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Folyam<T> error(Throwable error) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Folyam<T> error(Callable<? extends Throwable> errorSupplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Folyam<Integer> range(int start, int count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Folyam<Long> rangeLong(long start, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Folyam<T> create(CheckedConsumer<? super FolyamEmitter<T>> onSubscribe, BackpressureHandling mode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Folyam<T> repeatItem(T item) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Folyam<T> repeatCallable(Callable<? extends T> callable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Folyam<T> generate(CheckedConsumer<Emitter<T>> generator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T, S> Folyam<T> generate(Callable<S> stateSupplier, CheckedBiConsumer<S, Emitter<T>> generator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T, S> Folyam<T> generate(Callable<S> stateSupplier, CheckedBiConsumer<S, Emitter<T>> generator, CheckedConsumer<? super S> stateCleanup) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T, S> Folyam<T> generate(Callable<S> stateSupplier, CheckedBiFunction<S, Emitter<T>, S> generator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T, S> Folyam<T> generate(Callable<S> stateSupplier, CheckedBiFunction<S, Emitter<T>, S> generator, CheckedConsumer<? super S> stateCleanup) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SafeVarargs
    public static <T> Folyam<T> fromArray(T... items) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SafeVarargs
    public static <T> Folyam<T> fromArrayRange(int start, int end, T... items) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Folyam<T> fromCallable(Callable<? extends T> callable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Folyam<T> fromCallableAllowEmpty(Callable<? extends T> callable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Folyam<T> fromCompletionStage(CompletionStage<? extends T> stage) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Folyam<T> fromFuture(Future<? extends T> future) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Folyam<T> fromFuture(Future<? extends T> future, long timeout, TimeUnit unit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Folyam<T> fromIterable(Iterable<? extends T> iterable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public static <T> Folyam<T> fromStream(Stream<? extends T> stream) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public static <T> Folyam<T> fromStream(Stream<? extends T> stream, boolean close) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Folyam<T> fromOptional(Optional<? extends T> optional) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public static <T> Folyam<T> fromPublisher(Flow.Publisher<? extends T> source) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Folyam<Long> interval(long delay, TimeUnit unit, SchedulerService executor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Folyam<Long> interval(long initialDelay, long period, TimeUnit unit, SchedulerService executor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Folyam<Long> intervalRange(long start, long count, long initialDelay, long period, TimeUnit unit, SchedulerService executor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Folyam<Long> timer(long delay, TimeUnit unit, SchedulerService executor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Folyam<T> defer(Callable<? extends Flow.Publisher<T>> publisherFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T, R> Folyam<T> using(Callable<R> resourceSupplier, CheckedFunction<? super R, ? extends Flow.Publisher<? extends T>> flowSupplier, CheckedConsumer<? super R> resourceCleaner) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T, R> Folyam<T> using(Callable<R> resourceSupplier, CheckedFunction<? super R, ? extends Flow.Publisher<? extends T>> flowSupplier, CheckedConsumer<? super R> resourceCleaner, boolean eagerCleanup) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // -----------------------------------------------------------------------------------
    // Static combinator operators
    // -----------------------------------------------------------------------------------
    public static <T> Folyam<T> amb(Iterable<? extends Flow.Publisher<? extends T>> sources) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T, R> Folyam<R> combineLatest(Iterable<? extends Flow.Publisher<? extends T>> sources, CheckedFunction<? super Object[], ? extends R> combiner) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T, R> Folyam<R> combineLatest(Iterable<? extends Flow.Publisher<? extends T>> sources, CheckedFunction<? super Object[], ? extends R> combiner, int prefetch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T, R> Folyam<R> combineLatestDelayError(Iterable<? extends Flow.Publisher<? extends T>> sources, CheckedFunction<? super Object[], ? extends R> combiner) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T, R> Folyam<R> combineLatestDelayError(Iterable<? extends Flow.Publisher<? extends T>> sources, CheckedFunction<? super Object[], ? extends R> combiner, int prefetch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SafeVarargs
    public static <T, R> Folyam<R> combineLatestArray(CheckedFunction<? super Object[], ? extends R> combiner, Flow.Publisher<? extends T>... sources) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SafeVarargs
    public static <T, R> Folyam<R> combineLatestArray(CheckedFunction<? super Object[], ? extends R> combiner, int prefetch, Flow.Publisher<? extends T>... sources) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SafeVarargs
    public static <T, R> Folyam<R> combineLatestArrayDelayError(CheckedFunction<? super Object[], ? extends R> combiner, Flow.Publisher<? extends T>... sources) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SafeVarargs
    public static <T, R> Folyam<R> combineLatestArrayDelayError(CheckedFunction<? super Object[], ? extends R> combiner, int prefetch, Flow.Publisher<? extends T>... sources) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Folyam<T> concat(Iterable<? extends Flow.Publisher<? extends T>> sources) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Folyam<T> concat(Flow.Publisher<? extends Flow.Publisher<? extends T>> sources) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Folyam<T> concat(Flow.Publisher<? extends Flow.Publisher<? extends T>> sources, int prefetch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Folyam<T> concatDelayError(Iterable<? extends Flow.Publisher<? extends T>> sources) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Folyam<T> concatDelayError(Flow.Publisher<? extends Flow.Publisher<? extends T>> sources) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Folyam<T> concatDelayError(Flow.Publisher<? extends Flow.Publisher<? extends T>> sources, int prefetch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Folyam<T> merge(Iterable<? extends Flow.Publisher<? extends T>> sources) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Folyam<T> merge(Iterable<? extends Flow.Publisher<? extends T>> sources, int prefetch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Folyam<T> merge(Flow.Publisher<? extends Flow.Publisher<? extends T>> sources) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Folyam<T> merge(Flow.Publisher<? extends Flow.Publisher<? extends T>> sources, int prefetch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Folyam<T> mergeDelayError(Iterable<? extends Flow.Publisher<? extends T>> sources) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Folyam<T> mergeDelayError(Iterable<? extends Flow.Publisher<? extends T>> sources, int prefetch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Folyam<T> mergeDelayError(Flow.Publisher<? extends Flow.Publisher<? extends T>> sources) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Folyam<T> mergeDelayError(Flow.Publisher<? extends Flow.Publisher<? extends T>> sources, int prefetch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public static <T, U, R> Folyam<R> zip(Flow.Publisher<? extends T> source1, Flow.Publisher<? extends U> source2, CheckedBiFunction<? super T, ? super U, ? extends R> zipper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public static <T, U, R> Folyam<R> zip(Flow.Publisher<? extends T> source1, Flow.Publisher<? extends U> source2, CheckedBiFunction<? super T, ? super U, ? extends R> zipper, int prefetch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public static <T, U, R> Folyam<R> zipDelayError(Flow.Publisher<? extends T> source1, Flow.Publisher<? extends U> source2, CheckedBiFunction<? super T, ? super U, ? extends R> zipper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public static <T, U, R> Folyam<R> zipDelayError(Flow.Publisher<? extends T> source1, Flow.Publisher<? extends U> source2, CheckedBiFunction<? super T, ? super U, ? extends R> zipper, int prefetch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T, R> Folyam<R> zip(Iterable<? extends Flow.Publisher<? extends T>> sources, CheckedFunction<? super Object[], ? extends R> zipper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T, R> Folyam<R> zip(Iterable<? extends Flow.Publisher<? extends T>> sources, CheckedFunction<? super Object[], ? extends R> zipper, int prefetch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T, R> Folyam<R> zipDelayError(Iterable<? extends Flow.Publisher<? extends T>> sources, CheckedFunction<? super Object[], ? extends R> zipper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T, R> Folyam<R> zipDelayError(Iterable<? extends Flow.Publisher<? extends T>> sources, CheckedFunction<? super Object[], ? extends R> zipper, int prefetch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T, R> Folyam<R> zipLatest(Iterable<? extends Flow.Publisher<? extends T>> sources, CheckedFunction<? super Object[], ? extends R> zipper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SafeVarargs
    public static <T, R> Folyam<R> zipLatestArray(CheckedFunction<? super Object[], ? extends R> zipper, Flow.Publisher<? extends T>... sources) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T extends Comparable<? super T>> Folyam<T> orderedMerge(Iterable<? extends Flow.Publisher<? extends T>> sources) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T extends Comparable<? super T>> Folyam<T> orderedMerge(Iterable<? extends Flow.Publisher<? extends T>> sources, int prefetch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Folyam<T> orderedMerge(Iterable<? extends Flow.Publisher<? extends T>> sources, Comparator<? super T> comparator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Folyam<T> orderedMerge(Iterable<? extends Flow.Publisher<? extends T>> sources, Comparator<? super T> comparator, int prefetch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T extends Comparable<? super T>> Folyam<T> orderedMergeDelayError(Iterable<? extends Flow.Publisher<? extends T>> sources) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T extends Comparable<? super T>> Folyam<T> orderedMergeDelayError(Iterable<? extends Flow.Publisher<? extends T>> sources, int prefetch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Folyam<T> orderedMergeDelayError(Iterable<? extends Flow.Publisher<? extends T>> sources, Comparator<? super T> comparator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Folyam<T> orderedMergeDelayError(Iterable<? extends Flow.Publisher<? extends T>> sources, Comparator<? super T> comparator, int prefetch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SafeVarargs
    public static <T extends Comparable<? super T>> Folyam<T> orderedMergeArray(Flow.Publisher<? extends T>... sources) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SafeVarargs
    public static <T extends Comparable<? super T>> Folyam<T> orderedMergeArray(int prefetch, Flow.Publisher<? extends T>... sources) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SafeVarargs
    public static <T> Folyam<T> orderedMergeArray(Comparator<? super T> comparator, Flow.Publisher<? extends T>... sources) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SafeVarargs
    public static <T> Folyam<T> orderedMergeArray(Comparator<? super T> comparator, int prefetch, Flow.Publisher<? extends T>... sources) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SafeVarargs
    public static <T extends Comparable<? super T>> Folyam<T> orderedMergeArrayDelayError(Flow.Publisher<? extends T>... sources) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SafeVarargs
    public static <T extends Comparable<? super T>> Folyam<T> orderedMergeArrayDelayError(int prefetch, Flow.Publisher<? extends T>... sources) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SafeVarargs
    public static <T> Folyam<T> orderedMergeArrayDelayError(Comparator<? super T> comparator, Flow.Publisher<? extends T>... sources) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SafeVarargs
    public static <T> Folyam<T> orderedMergeArrayDelayError(Comparator<? super T> comparator, int prefetch, Flow.Publisher<? extends T>... sources) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Folyam<T> switchNext(Flow.Publisher<? extends Flow.Publisher<? extends T>> sources) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Folyam<T> switchNext(Flow.Publisher<? extends Flow.Publisher<? extends T>> sources, int prefetch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Folyam<T> switchNextDelayError(Flow.Publisher<? extends Flow.Publisher<? extends T>> sources) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Folyam<T> switchNextDelayError(Flow.Publisher<? extends Flow.Publisher<? extends T>> sources, int prefetch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Folyam<T> concatEager(Iterable<? extends Flow.Publisher<? extends T>> sources) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Folyam<T> concatEager(Iterable<? extends Flow.Publisher<? extends T>> sources, int prefetch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Folyam<T> concatEagerDelayError(Iterable<? extends Flow.Publisher<? extends T>> sources) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Folyam<T> concatEagerDelayError(Iterable<? extends Flow.Publisher<? extends T>> sources, int prefetch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Folyam<T> concatEager(Flow.Publisher<? extends Flow.Publisher<? extends T>> sources) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Folyam<T> concatEager(Flow.Publisher<? extends Flow.Publisher<? extends T>> sources, int maxConcurrency) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Folyam<T> concatEager(Flow.Publisher<? extends Flow.Publisher<? extends T>> sources, int maxConcurrency, int prefetch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Folyam<T> concatEagerDelayError(Flow.Publisher<? extends Flow.Publisher<? extends T>> sources) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Folyam<T> concatEagerDelayError(Flow.Publisher<? extends Flow.Publisher<? extends T>> sources, int maxConcurrency) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Folyam<T> concatEagerDelayError(Flow.Publisher<? extends Flow.Publisher<? extends T>> sources, int maxConcurrency, int prefetch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SafeVarargs
    public static <T> Folyam<T> ambArray(Flow.Publisher<? extends T>... sources) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SafeVarargs
    public static <T> Folyam<T> concatArray(Flow.Publisher<? extends T>... sources) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SafeVarargs
    public static <T> Folyam<T> concatArrayDelayError(Flow.Publisher<? extends T>... sources) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SafeVarargs
    public static <T> Folyam<T> concatArrayEager(Flow.Publisher<? extends T>... sources) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SafeVarargs
    public static <T> Folyam<T> concatArrayEagerDelayError(Flow.Publisher<? extends T>... sources) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SafeVarargs
    public static <T> Folyam<T> mergeArray(Flow.Publisher<? extends T>... sources) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SafeVarargs
    public static <T> Folyam<T> mergeArrayDelayError(Flow.Publisher<? extends T>... sources) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SafeVarargs
    public static <T, R> Folyam<R> zipArray(CheckedFunction<? super Object[], ? extends R> zipper, Flow.Publisher<? extends T>... sources) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SafeVarargs
    public static <T, R> Folyam<R> zipArray(CheckedFunction<? super Object[], ? extends R> zipper, int prefetch, Flow.Publisher<? extends T>... sources) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SafeVarargs
    public static <T, R> Folyam<R> zipArrayDelayError(CheckedFunction<? super Object[], ? extends R> zipper, Flow.Publisher<? extends T>... sources) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SafeVarargs
    public static <T, R> Folyam<R> zipArrayDelayError(CheckedFunction<? super Object[], ? extends R> zipper, int prefetch, Flow.Publisher<? extends T>... sources) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // -----------------------------------------------------------------------------------
    // Instance operators
    // -----------------------------------------------------------------------------------
    public final <R> Folyam<R> map(CheckedFunction<? super T, ? extends R> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <R> Folyam<R> mapOptional(CheckedFunction<? super T, ? extends Optional<? extends R>> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <R> Folyam<R> mapWhen(CheckedFunction<? super T, ? extends Flow.Publisher<? extends R>> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <R> Folyam<R> mapWhen(CheckedFunction<? super T, ? extends Flow.Publisher<? extends R>> mapper, int prefetch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <U, R> Folyam<R> mapWhen(CheckedFunction<? super T, ? extends Flow.Publisher<? extends U>> mapper, CheckedBiFunction<? super T, ? super U, ? extends R> combiner) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <U, R> Folyam<R> mapWhen(CheckedFunction<? super T, ? extends Flow.Publisher<? extends U>> mapper, CheckedBiFunction<? super T, ? super U, ? extends R> combiner, int prefetch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <R> Folyam<R> mapWhenDelayError(CheckedFunction<? super T, ? extends Flow.Publisher<? extends R>> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <U, R> Folyam<R> mapWhenDelayError(CheckedFunction<? super T, ? extends Flow.Publisher<? extends U>> mapper, CheckedBiFunction<? super T, ? super U, ? extends R> combiner) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <U, R> Folyam<R> mapWhenDelayError(CheckedFunction<? super T, ? extends Flow.Publisher<? extends U>> mapper, CheckedBiFunction<? super T, ? super U, ? extends R> combiner, int prefetch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> filter(CheckedPredicate<? super T> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> filterWhen(CheckedFunction<? super T, ? extends Flow.Publisher<Boolean>> filter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> filterWhen(CheckedFunction<? super T, ? extends Flow.Publisher<Boolean>> filter, int prefetch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> filterWhenDelayError(CheckedFunction<? super T, ? extends Flow.Publisher<Boolean>> filter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> filterWhenDelayError(CheckedFunction<? super T, ? extends Flow.Publisher<Boolean>> filter, int prefetch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Limits both the number of upstream items (after which the sequence completes)
     * and the total downstream request amount requested from the upstream to
     * possibly prevent the creation of excess items by the upstream.
     * <p>
     * The operator requests at most the given {@code count} of items from upstream even
     * if the downstream requests more than that. For example, given a {@code limit(5)},
     * if the downstream requests 1, a request of 1 is submitted to the upstream
     * and the operator remembers that only 4 items can be requested now on. A request
     * of 5 at this point will request 4 from the upstream and any subsequent requests will
     * be ignored.
     * <p>
     * Note that requests are negotiated on an operator boundary and {@code limit}'s amount
     * may not be preserved further upstream. For example,
     * {@code source.observeOn(SchedulerServices.computation()).limit(5)} will still request the
     * default (128) elements from the given {@code source}.
     * <p>
     * The main use of this operator is with sources that are async boundaries that
     * don't interfere with request amounts, such as certain {@code Flowable}-based
     * network endpoints that relay downstream request amounts unchanged and are, therefore,
     * prone to trigger excessive item creation/transmission over the network.
     * <dl>
     *  <dt><b>Backpressure:</b></dt>
     *  <dd>The operator requests a total of the given {@code count} items from the upstream.</dd>
     *  <dt><b>Scheduler:</b></dt>
     *  <dd>{@code limit} does not operate by default on a particular {@link SchedulerService}.</dd>
     * </dl>
     *
     * @param count the maximum number of items and the total request amount, non-negative.
     *              Zero will immediately cancel the upstream on subscription and complete
     *              the downstream.
     * @return the new Folyam instance
     * @see #take(long)
     * @see #rebatchRequests(int)
     * @since 0.1.4
     */
    public final Folyam<T> limit(long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> take(long n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> takeLast(int n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> skip(long n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> skipLast(int n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> takeWhile(CheckedPredicate<? super T> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> skipWhile(CheckedPredicate<? super T> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> takeUntil(CheckedPredicate<? super T> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> takeUntil(Flow.Publisher<?> other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> skipUntil(Flow.Publisher<?> other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> delaySubscription(Flow.Publisher<?> other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> repeat() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> repeat(long times) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> repeat(CheckedBooleanSupplier condition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> repeat(long times, CheckedBooleanSupplier condition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> repeatWhen(CheckedFunction<? super Folyam<Object>, ? extends Flow.Publisher<?>> handler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> switchIfEmpty(Flow.Publisher<? extends T> other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> switchIfEmptyMany(Iterable<? extends Flow.Publisher<? extends T>> others) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> defaultIfEmpty(T item) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <U, R> Folyam<R> withLatestFrom(Flow.Publisher<? extends U> other, CheckedBiFunction<? super T, ? super U, ? extends R> combiner) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <U, R> Folyam<R> withLatestFromMany(Iterable<? extends Flow.Publisher<? extends U>> others, CheckedFunction<? super Object[], ? extends R> combiner) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> scan(CheckedBiFunction<T, T, T> scanner) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <R> Folyam<R> scan(Callable<? extends R> initialSupplier, CheckedBiFunction<R, ? super T, R> scanner) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <R> Folyam<R> scan(Callable<? extends R> initialSupplier, CheckedBiFunction<R, ? super T, R> scanner, int prefetch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> onTerminateDetach() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> rebatchRequests(int n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> hide() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // mappers of inner flows
    public final <R> Folyam<R> concatMap(CheckedFunction<? super T, ? extends Flow.Publisher<? extends R>> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <R> Folyam<R> concatMap(CheckedFunction<? super T, ? extends Flow.Publisher<? extends R>> mapper, int prefetch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <R> Folyam<R> concatMapDelayError(CheckedFunction<? super T, ? extends Flow.Publisher<? extends R>> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <R> Folyam<R> concatMapDelayError(CheckedFunction<? super T, ? extends Flow.Publisher<? extends R>> mapper, int prefetch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <R> Folyam<R> flatMap(CheckedFunction<? super T, ? extends Flow.Publisher<? extends R>> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <R> Folyam<R> flatMap(CheckedFunction<? super T, ? extends Flow.Publisher<? extends R>> mapper, int maxConcurrency) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <R> Folyam<R> flatMap(CheckedFunction<? super T, ? extends Flow.Publisher<? extends R>> mapper, int maxConcurrency, int prefetch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <R> Folyam<R> flatMapDelayError(CheckedFunction<? super T, ? extends Flow.Publisher<? extends R>> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <R> Folyam<R> flatMapDelayError(CheckedFunction<? super T, ? extends Flow.Publisher<? extends R>> mapper, int maxConcurrency) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <R> Folyam<R> flatMapDelayError(CheckedFunction<? super T, ? extends Flow.Publisher<? extends R>> mapper, int maxConcurrency, int prefetch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <R> Folyam<R> switchMap(CheckedFunction<? super T, ? extends Flow.Publisher<? extends R>> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <R> Folyam<R> switchMap(CheckedFunction<? super T, ? extends Flow.Publisher<? extends R>> mapper, int prefetch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <R> Folyam<R> switchMapDelayError(CheckedFunction<? super T, ? extends Flow.Publisher<? extends R>> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <R> Folyam<R> switchMapDelayError(CheckedFunction<? super T, ? extends Flow.Publisher<? extends R>> mapper, int prefetch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <R> Folyam<R> switchFlatMap(CheckedFunction<? super T, ? extends Flow.Publisher<? extends R>> mapper, int maxConcurrency) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <R> Folyam<R> switchFlatMap(CheckedFunction<? super T, ? extends Flow.Publisher<? extends R>> mapper, int maxConcurrency, int prefetch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <R> Folyam<R> flatMapIterable(CheckedFunction<? super T, ? extends Iterable<? extends R>> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <R> Folyam<R> flatMapIterable(CheckedFunction<? super T, ? extends Iterable<? extends R>> mapper, int prefetch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <R> Folyam<R> flatMapStream(CheckedFunction<? super T, ? extends Stream<? extends R>> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <R> Folyam<R> flatMapStream(CheckedFunction<? super T, ? extends Stream<? extends R>> mapper, int prefetch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <R> Folyam<R> concatMapEager(CheckedFunction<? super T, ? extends Flow.Publisher<? extends R>> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <R> Folyam<R> concatMapEager(CheckedFunction<? super T, ? extends Flow.Publisher<? extends R>> mapper, int maxConcurrency) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <R> Folyam<R> concatMapEager(CheckedFunction<? super T, ? extends Flow.Publisher<? extends R>> mapper, int maxConcurrency, int prefetch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <R> Folyam<R> concatMapEagerDelayError(CheckedFunction<? super T, ? extends Flow.Publisher<? extends R>> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <R> Folyam<R> concatMapEagerDelayError(CheckedFunction<? super T, ? extends Flow.Publisher<? extends R>> mapper, int maxConcurrency) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <R> Folyam<R> concatMapEagerDelayError(CheckedFunction<? super T, ? extends Flow.Publisher<? extends R>> mapper, int maxConcurrency, int prefetch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> valve(Flow.Publisher<Boolean> openClose) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> valve(Flow.Publisher<Boolean> openClose, boolean defaultOpen) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> valve(Flow.Publisher<Boolean> openClose, int prefetch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> valve(Flow.Publisher<Boolean> openClose, int prefetch, boolean defaultOpen) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Emits elements from the source and then expands them into another layer of Publishers, emitting
     * those items recursively until all Publishers become empty in a depth-first manner.
     * @param expander the function that converts an element into a Publisher to be expanded
     * @return the new Folyam instance
     */
    public final Folyam<T> expand(CheckedFunction<? super T, ? extends Flow.Publisher<? extends T>> expander) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Emits elements from the source and then expands them into another layer of Publishers, emitting
     * those items recursively until all Publishers become empty with the specified strategy.
     * @param expander the function that converts an element into a Publisher to be expanded
     * @param depthFirst the expansion strategy; depth-first (true) will recursively expand the first item until there is no
     *                 more expansion possible, then the second items, and so on;
     *                 breath-first (false) will first expand the main source, then runs the expanded
     *                 Publishers in sequence, then the 3rd level, and so on.
     * @return the new Folyam instance
     */
    public final Folyam<T> expand(CheckedFunction<? super T, ? extends Flow.Publisher<? extends T>> expander, boolean depthFirst) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Emits elements from the source and then expands them into another layer of Publishers, emitting
     * those items recursively until all Publishers become empty with the specified strategy.
     * @param expander the function that converts an element into a Publisher to be expanded
     * @param depthFirst the expansion strategy; depth-first (true) will recursively expand the first item until there is no
     *                 more expansion possible, then the second items, and so on;
     *                 breath-first (false) will first expand the main source, then runs the expanded
     *                 Publishers in sequence, then the 3rd level, and so on.
     * @param capacityHint the capacity hint for the breath-first expansion
     * @return the new Folyam instance
     */
    public final Folyam<T> expand(CheckedFunction<? super T, ? extends Flow.Publisher<? extends T>> expander, boolean depthFirst, int capacityHint) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // async-introducing operators
    public final Folyam<T> subscribeOn(SchedulerService executor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> subscribeOn(SchedulerService executor, boolean requestOn) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> observeOn(SchedulerService executor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> observeOn(SchedulerService executor, int prefetch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> delay(long time, TimeUnit unit, SchedulerService executor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> delay(CheckedFunction<? super T, ? extends Flow.Publisher<?>> delaySelector) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> spanout(long time, TimeUnit unit, SchedulerService executor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> spanout(long initialSpan, long betweenSpan, TimeUnit unit, SchedulerService executor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> spanoutDelayError(long time, TimeUnit unit, SchedulerService executor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> spanoutDelayError(long initialSpan, long betweenSpan, TimeUnit unit, SchedulerService executor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // state-peeking operators
    public final Folyam<T> doOnSubscribe(CheckedConsumer<? super Flow.Subscription> handler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> doOnNext(CheckedConsumer<? super T> handler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> doAfterNext(CheckedConsumer<? super T> handler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> doOnError(CheckedConsumer<? super Throwable> handler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> doOnComplete(CheckedRunnable handler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> doFinally(CheckedRunnable handler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> doFinally(CheckedRunnable handler, SchedulerService executor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> doOnRequest(CheckedConsumer<? super Long> handler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> doOnCancel(CheckedRunnable handler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // custom backpressure handling
    public final Folyam<T> onBackpressureDrop() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> onBackpressureDrop(CheckedConsumer<? super T> handler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> onBackpressureLatest() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> onBackpressureLatest(CheckedConsumer<? super T> handler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> onBackpressureBuffer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> onBackpressureBuffer(int capacityHint) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> onBackpressureDropOldest(int capacity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> onBackpressureDropOldest(int capacity, CheckedConsumer<? super T> handler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> onBackpressureDropNewest(int capacity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> onBackpressureDropNewest(int capacity, CheckedConsumer<? super T> handler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> onBackpressureError() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> onBackpressureError(int capacity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> onBackpressureTimeout(long timeout, TimeUnit unit, SchedulerService executor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> onBackpressureTimeout(int capacity, long timeout, TimeUnit unit, SchedulerService executor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> onBackpressureTimeout(long timeout, TimeUnit unit, SchedulerService executor, CheckedConsumer<? super T> onEvict) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> onBackpressureTimeout(int capacity, long timeout, TimeUnit unit, SchedulerService executor, CheckedConsumer<? super T> onEvict) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // resilience operators
    public final Folyam<T> timeout(long timeout, TimeUnit unit, SchedulerService executor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> timeout(long timeout, TimeUnit unit, SchedulerService executor, Flow.Publisher<? extends T> fallback) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> timeout(CheckedFunction<? super T, ? extends Flow.Publisher<?>> itemTimeoutSelector) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> timeout(CheckedFunction<? super T, ? extends Flow.Publisher<?>> itemTimeoutSelector, Flow.Publisher<? extends T> fallback) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> timeout(Flow.Publisher<?> firstTimeout, CheckedFunction<? super T, ? extends Flow.Publisher<?>> itemTimeoutSelector) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> timeout(Flow.Publisher<?> firstTimeout, CheckedFunction<? super T, ? extends Flow.Publisher<?>> itemTimeoutSelector, Flow.Publisher<? extends T> fallback) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> onErrorComplete() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> onErrorReturn(T item) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> onErrorFallback(Flow.Publisher<? extends T> fallback) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> onErrorResumeNext(CheckedFunction<? super Throwable, ? extends Flow.Publisher<? extends T>> handler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> retry() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> retry(long times) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> retry(CheckedPredicate<? super Throwable> condition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> retry(long times, CheckedPredicate<? super Throwable> condition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> retryWhen(CheckedFunction<? super Folyam<Throwable>, ? extends Flow.Publisher<?>> handler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // pair combinators
    public final Folyam<T> ambWith(Flow.Publisher<? extends T> other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> startWith(Flow.Publisher<? extends T> other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> startWithDelayError(Flow.Publisher<? extends T> other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> concatWith(Flow.Publisher<? extends T> other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> concatWithDelayError(Flow.Publisher<? extends T> other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> mergeWith(Flow.Publisher<? extends T> other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> mergeWithDelayError(Flow.Publisher<? extends T> other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public final <U, R> Folyam<R> zipWith(Flow.Publisher<? extends U> other, CheckedBiFunction<? super T, ? super U, ? extends R> zipper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Consumes the current Folyam, ignoring its values, then
     * subscribes to the next Esetleg and relays its event(s).
     * @param <U> the next Esetleg's value type
     * @param next the next Esetleg to consume after this completes
     * @return the new Esetleg instance
     * @since 0.1.2
     */
    public final <U> Esetleg<U> andThen(Esetleg<U> next) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Consumes the current Folyam, ignoring its potential value, then
     * subscribes to the next Flow.Publisher and relays its event(s).
     * @param <U> the next Esetleg's value type
     * @param next the next Flow.Publisher to consume after this completes
     * @return the new Folyam instance
     * @since 0.1.2
     */
    public final <U> Folyam<U> andThen(Flow.Publisher<U> next) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // operators returning Esetleg
    public final Esetleg<T> ignoreElements() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Esetleg<T> first() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Esetleg<T> single() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Esetleg<T> esetleg() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Esetleg<T> last() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Esetleg<T> elementAt(long index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <C> Esetleg<C> collect(Callable<C> collectionSupplier, CheckedBiConsumer<C, ? super T> collector) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <A, R> Esetleg<R> collect(Collector<T, A, R> collector) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Esetleg<List<T>> toList() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Esetleg<T> reduce(CheckedBiFunction<T, T, T> reducer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <R> Esetleg<R> reduce(Callable<? extends R> initialSupplier, CheckedBiFunction<R, ? super T, R> reducer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Esetleg<Boolean> equalsWith(Flow.Publisher<? extends T> other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Esetleg<Boolean> equalsWith(Flow.Publisher<? extends T> other, CheckedBiPredicate<? super T, ? super T> isEqual) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // buffering operators
    public final Folyam<List<T>> buffer(int size) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<List<T>> buffer(int size, int skip) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <C extends Collection<? super T>> Folyam<C> buffer(int size, int skip, Callable<C> collectionSupplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<List<T>> buffer(Flow.Publisher<?> boundary) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <C extends Collection<? super T>> Folyam<C> buffer(Flow.Publisher<?> boundary, Callable<C> collectionSupplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<List<T>> buffer(Flow.Publisher<?> boundary, int maxSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <C extends Collection<? super T>> Folyam<C> buffer(Flow.Publisher<?> boundary, Callable<C> collectionSupplier, int maxSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <U> Folyam<List<T>> buffer(Flow.Publisher<U> start, CheckedFunction<? super U, ? extends Flow.Publisher<?>> end) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <U, C extends Collection<? super T>> Folyam<C> buffer(Flow.Publisher<U> start, CheckedFunction<? super U, ? extends Flow.Publisher<?>> end, Callable<C> collectionSupplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<List<T>> bufferWhile(CheckedPredicate<? super T> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <C extends Collection<? super T>> Folyam<C> bufferWhile(CheckedPredicate<? super T> predicate, Callable<C> bufferSupplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<List<T>> bufferUntil(CheckedPredicate<? super T> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <C extends Collection<? super T>> Folyam<C> bufferUntil(CheckedPredicate<? super T> predicate, Callable<C> bufferSupplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<List<T>> bufferSplit(CheckedPredicate<? super T> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <C extends Collection<? super T>> Folyam<C> bufferSplit(CheckedPredicate<? super T> predicate, Callable<C> bufferSupplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<Folyam<T>> window(int size) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<Folyam<T>> window(int size, int skip) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<Folyam<T>> window(Flow.Publisher<?> boundary) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<Folyam<T>> window(Flow.Publisher<?> boundary, int maxSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <U> Folyam<Folyam<T>> window(Flow.Publisher<U> start, CheckedFunction<? super U, ? extends Flow.Publisher<?>> end) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <K> Folyam<GroupedFolyam<K, T>> groupBy(CheckedFunction<? super T, ? extends K> keySelector) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <K, V> Folyam<GroupedFolyam<K, V>> groupBy(CheckedFunction<? super T, ? extends K> keySelector, CheckedFunction<? super T, ? extends V> valueSelector) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <K, V> Folyam<GroupedFolyam<K, V>> groupBy(CheckedFunction<? super T, ? extends K> keySelector, CheckedFunction<? super T, ? extends V> valueSelector, int prefetch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // cold-processors conversion operators
    public final ConnectableFolyam<T> publish() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final ConnectableFolyam<T> publish(int prefetch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <R> Folyam<R> publish(CheckedFunction<? super Folyam<T>, ? extends Flow.Publisher<? extends R>> handler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <R> Folyam<R> publish(CheckedFunction<? super Folyam<T>, ? extends Flow.Publisher<? extends R>> handler, int prefetch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> cache() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final ConnectableFolyam<T> replay() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final ConnectableFolyam<T> replayLast(int count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final ConnectableFolyam<T> replayLast(long time, TimeUnit unit, SchedulerService executor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final ConnectableFolyam<T> replayLast(int count, long time, TimeUnit unit, SchedulerService executor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <R> Folyam<R> replay(CheckedFunction<? super Folyam<T>, ? extends Flow.Publisher<? extends R>> handler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <U, R> Folyam<R> multicast(CheckedFunction<? super Folyam<T>, ? extends ConnectableFolyam<U>> multicaster, CheckedFunction<? super Folyam<U>, ? extends Flow.Publisher<? extends R>> handler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // emission reducing operators
    public final Folyam<T> sample(Flow.Publisher<?> sampler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> sample(Flow.Publisher<?> sampler, boolean emitLast) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> debounce(CheckedFunction<? super T, ? extends Flow.Publisher<?>> itemDebouncer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> throttleFirst(long time, TimeUnit unit, SchedulerService executor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> throttleLast(long time, TimeUnit unit, SchedulerService executor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> throttleLast(long time, TimeUnit unit, SchedulerService executor, boolean emitLast) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> throttleWithTimeout(long time, TimeUnit unit, SchedulerService executor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> distinct() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <K> Folyam<T> distinct(CheckedFunction<? super T, ? extends K> keySelector) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <K> Folyam<T> distinct(CheckedFunction<? super T, ? extends K> keySelector, Callable<? extends Collection<? super K>> collectionProvider) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> distinctUntilChanged() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> distinctUntilChanged(CheckedBiPredicate<? super T, ? super T> comparator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <K> Folyam<T> distinctUntilChanged(CheckedFunction<? super T, ? extends K> keySelector) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <K> Folyam<T> distinctUntilChanged(CheckedFunction<? super T, ? extends K> keySelector, CheckedBiPredicate<? super K, ? super K> comparator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // parallel
    public final ParallelFolyam<T> parallel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final ParallelFolyam<T> parallel(int parallelism) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final ParallelFolyam<T> parallel(int parallelism, int prefetch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // type-specific operators
    public static Folyam<Integer> characters(CharSequence source) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Folyam<Integer> characters(CharSequence source, int start, int end) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Esetleg<T> min(Comparator<? super T> comparator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Esetleg<T> max(Comparator<? super T> comparator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Esetleg<Integer> sumInt(CheckedFunction<? super T, ? extends Number> valueSelector) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Esetleg<Long> sumLong(CheckedFunction<? super T, ? extends Number> valueSelector) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Esetleg<Float> sumFloat(CheckedFunction<? super T, ? extends Number> valueSelector) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Esetleg<Double> sumDouble(CheckedFunction<? super T, ? extends Number> valueSelector) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // -----------------------------------------------------------------------------------
    // Blocking operators
    // -----------------------------------------------------------------------------------
    public final Optional<T> blockingFirst() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Optional<T> blockingFirst(long timeout, TimeUnit unit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final T blockingFirst(T defaultItem) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Optional<T> blockingLast() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Optional<T> blockingLast(long timeout, TimeUnit unit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final T blockingLast(T defaultItem) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final T blockingSingle() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final T blockingSingle(T defaultItem) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void blockingSubscribe() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void blockingSubscribe(CheckedConsumer<? super T> onNext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void blockingSubscribe(CheckedConsumer<? super T> onNext, CheckedConsumer<? super Throwable> onError) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void blockingSubscribe(CheckedConsumer<? super T> onNext, CheckedConsumer<? super Throwable> onError, CheckedRunnable onComplete) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Iterable<T> blockingIterable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Iterable<T> blockingIterable(int prefetch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Stream<T> blockingStream() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Stream<T> blockingStream(int prefetch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final CompletableFuture<T> toCompletableFuture() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
