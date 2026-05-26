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
import hu.akarnokd.reactive4javaflow.impl.EmptySubscription;
import hu.akarnokd.reactive4javaflow.impl.operators.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.Function;
import static hu.akarnokd.reactive4javaflow.impl.ParameterHelper.verifyPositive;

public abstract class ParallelFolyam<T> {

    public abstract int parallelism();

    public final void subscribe(FolyamSubscriber<? super T>[] subscribers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected abstract void subscribeActual(FolyamSubscriber<? super T>[] subscribers);

    final boolean validate(FolyamSubscriber<? super T>[] subscribers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    final void applyPlugins(FolyamSubscriber<? super T>[] subscribers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // ------------------------------------------------------------------------
    // General source operators
    // ------------------------------------------------------------------------
    public static <T> ParallelFolyam<T> fromPublisher(Flow.Publisher<? extends T> source) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> ParallelFolyam<T> fromPublisher(Flow.Publisher<? extends T> source, int parallelism) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> ParallelFolyam<T> fromPublisher(Flow.Publisher<? extends T> source, int parallelism, int prefetch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SafeVarargs
    public static <T> ParallelFolyam<T> fromArray(Flow.Publisher<? extends T>... sources) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // ------------------------------------------------------------------------
    // Instance operators
    // ------------------------------------------------------------------------
    /**
     * Specifies where each 'rail' will observe its incoming values with
     * no work-stealing and default prefetch amount.
     * <p>
     * This operator uses the default prefetch size returned by {@code FolyamPlugins.defaultBufferSize()}.
     * <p>
     * The operator will call {@code SchedulerService.worker()} as many
     * times as this ParallelFolyam's parallelism level is.
     * <p>
     * No assumptions are made about the SchedulerService's parallelism level,
     * if the SchedulerService's parallelism level is lower than the ParallelFolyam's,
     * some rails may end up on the same thread/worker.
     * <p>
     * This operator doesn't require the SchedulerService to be trampolining as it
     * does its own built-in trampolining logic.
     *
     * @param scheduler the scheduler to use
     * @return the new ParallelFolyam instance
     */
    public final ParallelFolyam<T> runOn(SchedulerService scheduler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Specifies where each 'rail' will observe its incoming values with
     * possibly work-stealing and a given prefetch amount.
     * <p>
     * The operator will call {@code SchedulerService.worker()} as many
     * times as this ParallelFolyam's parallelism level is.
     * <p>
     * No assumptions are made about the SchedulerService's parallelism level,
     * if the SchedulerService's parallelism level is lower than the ParallelFolyam's,
     * some rails may end up on the same thread/worker.
     * <p>
     * This operator doesn't require the SchedulerService to be trampolining as it
     * does its own built-in trampolining logic.
     *
     * @param scheduler the scheduler to use
     * that rail's worker has run out of work.
     * @param prefetch the number of values to request on each 'rail' from the source
     * @return the new ParallelFolyam instance
     */
    public final ParallelFolyam<T> runOn(SchedulerService scheduler, int prefetch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <R> ParallelFolyam<R> map(CheckedFunction<? super T, ? extends R> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <R> ParallelFolyam<R> map(CheckedFunction<? super T, ? extends R> mapper, ParallelFailureHandling failureHandling) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <R> ParallelFolyam<R> map(CheckedFunction<? super T, ? extends R> mapper, CheckedBiFunction<? super Long, ? super Throwable, ParallelFailureHandling> failureHandling) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <R> ParallelFolyam<R> mapOptional(CheckedFunction<? super T, ? extends Optional<R>> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <R> ParallelFolyam<R> mapOptional(CheckedFunction<? super T, ? extends Optional<R>> mapper, ParallelFailureHandling failureHandling) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <R> ParallelFolyam<R> mapOptional(CheckedFunction<? super T, ? extends Optional<R>> mapper, CheckedBiFunction<? super Long, ? super Throwable, ParallelFailureHandling> failureHandling) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <R> ParallelFolyam<R> mapWhen(CheckedFunction<? super T, ? extends Flow.Publisher<? extends R>> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <R> ParallelFolyam<R> mapWhen(CheckedFunction<? super T, ? extends Flow.Publisher<? extends R>> mapper, int prefetch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <U, R> ParallelFolyam<R> mapWhen(CheckedFunction<? super T, ? extends Flow.Publisher<? extends U>> mapper, CheckedBiFunction<? super T, ? super U, ? extends R> combiner) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <U, R> ParallelFolyam<R> mapWhen(CheckedFunction<? super T, ? extends Flow.Publisher<? extends U>> mapper, CheckedBiFunction<? super T, ? super U, ? extends R> combiner, int prefetch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final ParallelFolyam<T> filter(CheckedPredicate<? super T> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final ParallelFolyam<T> filter(CheckedPredicate<? super T> predicate, ParallelFailureHandling failureHandling) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final ParallelFolyam<T> filter(CheckedPredicate<? super T> predicate, CheckedBiFunction<? super Long, ? super Throwable, ParallelFailureHandling> failureHandling) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final ParallelFolyam<T> filterWhen(CheckedFunction<? super T, ? extends Flow.Publisher<Boolean>> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final ParallelFolyam<T> filterWhen(CheckedFunction<? super T, ? extends Flow.Publisher<Boolean>> predicate, int prefetch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <R> R to(Function<? super ParallelFolyam<T>, ? extends R> converter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <R> ParallelFolyam<R> compose(Function<? super ParallelFolyam<T>, ? extends ParallelFolyam<R>> composer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // state peeking operators
    public final ParallelFolyam<T> doOnNext(CheckedConsumer<? super T> handler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final ParallelFolyam<T> doOnNext(CheckedConsumer<? super T> handler, ParallelFailureHandling failureHandling) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final ParallelFolyam<T> doOnNext(CheckedConsumer<? super T> handler, CheckedBiFunction<? super Long, ? super Throwable, ParallelFailureHandling> failureHandling) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final ParallelFolyam<T> doAfterNext(CheckedConsumer<? super T> handler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final ParallelFolyam<T> doOnError(CheckedConsumer<? super Throwable> handler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final ParallelFolyam<T> doOnComplete(CheckedRunnable handler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final ParallelFolyam<T> doOnCancel(CheckedRunnable handler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final ParallelFolyam<T> doOnSubscribe(CheckedConsumer<? super Flow.Subscription> handler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final ParallelFolyam<T> doOnRequest(CheckedConsumer<? super Long> handler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // mappers of inner flows
    public final <R> ParallelFolyam<R> concatMap(CheckedFunction<? super T, ? extends Flow.Publisher<? extends R>> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <R> ParallelFolyam<R> concatMap(CheckedFunction<? super T, ? extends Flow.Publisher<? extends R>> mapper, int prefetch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <R> ParallelFolyam<R> concatMapDelayError(CheckedFunction<? super T, ? extends Flow.Publisher<? extends R>> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <R> ParallelFolyam<R> concatMapDelayError(CheckedFunction<? super T, ? extends Flow.Publisher<? extends R>> mapper, int prefetch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <R> ParallelFolyam<R> flatMap(CheckedFunction<? super T, ? extends Flow.Publisher<? extends R>> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <R> ParallelFolyam<R> flatMap(CheckedFunction<? super T, ? extends Flow.Publisher<? extends R>> mapper, int maxConcurrency) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <R> ParallelFolyam<R> flatMap(CheckedFunction<? super T, ? extends Flow.Publisher<? extends R>> mapper, int maxConcurrency, int prefetch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <R> ParallelFolyam<R> flatMapDelayError(CheckedFunction<? super T, ? extends Flow.Publisher<? extends R>> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <R> ParallelFolyam<R> flatMapDelayError(CheckedFunction<? super T, ? extends Flow.Publisher<? extends R>> mapper, int maxConcurrency) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <R> ParallelFolyam<R> flatMapDelayError(CheckedFunction<? super T, ? extends Flow.Publisher<? extends R>> mapper, int maxConcurrency, int prefetch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // rail-wise reductions
    public final <R> ParallelFolyam<R> reduce(Callable<? extends R> initialSupplier, CheckedBiFunction<R, ? super T, R> reducer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <R> ParallelFolyam<R> collect(Callable<? extends R> initialSupplier, CheckedBiConsumer<R, ? super T> collector) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // ------------------------------------------------------------------------
    // Converters back to Folyam/Esetleg
    // ------------------------------------------------------------------------
    public final Folyam<T> sequential() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> sequential(int prefetch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> sequentialDelayError() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> sequentialDelayError(int prefetch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> sequential(SchedulerService executor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> sequential(SchedulerService executor, int prefetch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> sequentialDelayError(SchedulerService executor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> sequentialDelayError(SchedulerService executor, int prefetch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Esetleg<T> ignoreElements() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Esetleg<T> reduce(CheckedBiFunction<T, T, T> reducer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> sorted(Comparator<? super T> comparator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> sorted(Comparator<? super T> comparator, int capacityHint) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // aggregators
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
}
