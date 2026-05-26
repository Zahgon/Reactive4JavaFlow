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

import java.util.*;
import java.util.concurrent.*;
import java.util.function.Function;
import java.util.stream.Stream;
import hu.akarnokd.reactive4javaflow.functionals.*;
import hu.akarnokd.reactive4javaflow.impl.FunctionalHelper;
import hu.akarnokd.reactive4javaflow.impl.consumers.*;
import hu.akarnokd.reactive4javaflow.impl.operators.*;
import hu.akarnokd.reactive4javaflow.impl.schedulers.ImmediateSchedulerService;

public abstract class Esetleg<T> implements FolyamPublisher<T> {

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

    public final <R> R to(Function<? super Esetleg<T>, R> converter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <R> Esetleg<R> compose(EsetlegTransformer<T, R> composer) {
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

    public final TestConsumer<T> test() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final TestConsumer<T> test(long initialRequest) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final TestConsumer<T> test(long initialRequest, boolean cancelled, int fusionMode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public final void safeSubscribe(Flow.Subscriber<? super T> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <E extends Flow.Subscriber<? super T>> E subscribeWith(E s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // -----------------------------------------------------------------------------------
    // Source operators
    // -----------------------------------------------------------------------------------
    public static <T> Esetleg<T> just(T item) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public static <T> Esetleg<T> empty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public static <T> Esetleg<T> never() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Esetleg<T> error(Throwable error) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Esetleg<T> error(Callable<? extends Throwable> errorSupplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Esetleg<T> create(CheckedConsumer<? super FolyamEmitter<T>> onSubscribe) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Esetleg<T> fromCallable(Callable<? extends T> call) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Esetleg<T> fromCallableAllowEmpty(Callable<? extends T> call) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Esetleg<T> fromCompletionStage(CompletionStage<? extends T> stage) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Esetleg<T> fromFuture(Future<? extends T> future) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Esetleg<T> fromFuture(Future<? extends T> future, long timeout, TimeUnit unit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Esetleg<T> fromOptional(Optional<? extends T> optional) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public static <T> Esetleg<T> fromPublisher(Flow.Publisher<? extends T> source) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Esetleg<Long> timer(long delay, TimeUnit unit, SchedulerService executor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Esetleg<T> defer(Callable<? extends Esetleg<T>> esetlegFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T, R> Esetleg<T> using(Callable<R> resourceSupplier, CheckedFunction<? super R, ? extends Esetleg<? extends T>> flowSupplier, CheckedConsumer<? super R> resourceCleaner) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T, R> Esetleg<T> using(Callable<R> resourceSupplier, CheckedFunction<? super R, ? extends Esetleg<? extends T>> flowSupplier, CheckedConsumer<? super R> resourceCleaner, boolean eagerCleanup) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // -----------------------------------------------------------------------------------
    // Static combinator operators
    // -----------------------------------------------------------------------------------
    public static <T> Esetleg<T> amb(Iterable<? extends Esetleg<? extends T>> sources) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SafeVarargs
    public static <T> Esetleg<T> ambArray(Esetleg<? extends T>... sources) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T, R> Esetleg<R> zip(Iterable<? extends Esetleg<? extends T>> sources, CheckedFunction<? super Object[], ? extends R> zipper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T, R> Esetleg<R> zipDelayError(Iterable<? extends Esetleg<? extends T>> sources, CheckedFunction<? super Object[], ? extends R> zipper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SafeVarargs
    public static <T, R> Esetleg<R> zipArray(CheckedFunction<? super Object[], ? extends R> zipper, Esetleg<? extends T>... sources) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SafeVarargs
    public static <T, R> Esetleg<R> zipArrayDelayError(CheckedFunction<? super Object[], ? extends R> zipper, Esetleg<? extends T>... sources) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public static <T, U, R> Esetleg<R> zip(Esetleg<T> source1, Esetleg<U> source2, CheckedBiFunction<? super T, ? super U, ? extends R> zipper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public static <T, U, R> Esetleg<R> zipDelayError(Esetleg<T> source1, Esetleg<U> source2, CheckedBiFunction<? super T, ? super U, ? extends R> zipper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Esetleg<Boolean> sequenceEqual(Flow.Publisher<? extends T> first, Flow.Publisher<? extends T> second) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Esetleg<Boolean> sequenceEqual(Flow.Publisher<? extends T> first, Flow.Publisher<? extends T> second, int prefetch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Esetleg<Boolean> sequenceEqual(Flow.Publisher<? extends T> first, Flow.Publisher<? extends T> second, CheckedBiPredicate<? super T, ? super T> isEqual) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Esetleg<Boolean> sequenceEqual(Flow.Publisher<? extends T> first, Flow.Publisher<? extends T> second, CheckedBiPredicate<? super T, ? super T> isEqual, int prefetch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // -----------------------------------------------------------------------------------
    // Instance operators
    // -----------------------------------------------------------------------------------
    public final <R> Esetleg<R> map(CheckedFunction<? super T, ? extends R> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <R> Esetleg<R> mapOptional(CheckedFunction<? super T, ? extends Optional<? extends R>> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <R> Esetleg<R> mapWhen(CheckedFunction<? super T, ? extends Flow.Publisher<? extends R>> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <U, R> Esetleg<R> mapWhen(CheckedFunction<? super T, ? extends Flow.Publisher<? extends U>> mapper, CheckedBiFunction<? super T, ? super U, ? extends R> combiner) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Esetleg<T> filter(CheckedPredicate<? super T> filter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Esetleg<T> filterWhen(CheckedFunction<? super T, ? extends Flow.Publisher<Boolean>> filter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Esetleg<T> takeUntil(Flow.Publisher<?> other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Esetleg<T> delaySubscription(Flow.Publisher<?> other) {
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

    public final Esetleg<T> switchIfEmpty(Esetleg<? extends T> other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Esetleg<T> switchIfEmptyMany(Iterable<? extends Esetleg<? extends T>> others) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Esetleg<T> defaultIfEmpty(T item) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Esetleg<T> onTerminateDetach() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Esetleg<T> ignoreElement() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Esetleg<Boolean> equalsWith(Flow.Publisher<? extends T> other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Esetleg<T> hide() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> toFolyam() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // mappers of inner flows
    public final <R> Esetleg<R> flatMap(CheckedFunction<? super T, ? extends Esetleg<? extends R>> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <R> Folyam<R> flatMapPublisher(CheckedFunction<? super T, ? extends Flow.Publisher<? extends R>> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <R> Folyam<R> flatMapIterable(CheckedFunction<? super T, ? extends Iterable<? extends R>> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <R> Folyam<R> flatMapStream(CheckedFunction<? super T, ? extends Stream<? extends R>> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // async-introducing operators
    public final Esetleg<T> subscribeOn(SchedulerService executor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Esetleg<T> subscribeOn(SchedulerService executor, boolean requestOn) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Esetleg<T> observeOn(SchedulerService executor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Esetleg<T> delay(long time, TimeUnit unit, SchedulerService executor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Esetleg<T> delay(CheckedFunction<? super T, ? extends Flow.Publisher<?>> delaySelector) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // state-peeking operators
    public final Esetleg<T> doOnSubscribe(CheckedConsumer<? super Flow.Subscription> handler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Esetleg<T> doOnNext(CheckedConsumer<? super T> handler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Esetleg<T> doAfterNext(CheckedConsumer<? super T> handler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Esetleg<T> doOnError(CheckedConsumer<? super Throwable> handler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Esetleg<T> doOnComplete(CheckedRunnable handler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Esetleg<T> doFinally(CheckedRunnable handler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Esetleg<T> doFinally(CheckedRunnable handler, SchedulerService executor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Esetleg<T> doOnRequest(CheckedConsumer<? super Long> handler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Esetleg<T> doOnCancel(CheckedRunnable handler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // resilience operators
    public final Esetleg<T> timeout(long timeout, TimeUnit unit, SchedulerService executor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Esetleg<T> timeout(long timeout, TimeUnit unit, SchedulerService executor, Esetleg<? extends T> fallback) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Esetleg<T> timeout(Flow.Publisher<?> firstTimeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Esetleg<T> timeout(Flow.Publisher<?> firstTimeout, Esetleg<? extends T> fallback) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Esetleg<T> onErrorComplete() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Esetleg<T> onErrorReturn(T item) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Esetleg<T> onErrorFallback(Esetleg<? extends T> fallback) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Esetleg<T> onErrorResumeNext(CheckedFunction<? super Throwable, ? extends Esetleg<? extends T>> handler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Esetleg<T> retry() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Esetleg<T> retry(long times) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Esetleg<T> retry(CheckedPredicate<? super Throwable> condition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Esetleg<T> retry(long times, CheckedPredicate<? super Throwable> condition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Esetleg<T> retryWhen(CheckedFunction<? super Folyam<Throwable>, ? extends Flow.Publisher<?>> handler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // pair combinators
    public final Folyam<T> startWith(Flow.Publisher<? extends T> other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Esetleg<T> ambWith(Esetleg<? extends T> other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> concatWith(Flow.Publisher<? extends T> other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Folyam<T> mergeWith(Flow.Publisher<? extends T> other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public final <U, R> Esetleg<R> zipWith(Esetleg<? extends T> other, CheckedBiFunction<? super T, ? super U, ? extends R> zipper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Consumes the current Esetleg, ignoring its potential value, then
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
     * Consumes the current Esetleg, ignoring its potential value, then
     * subscribes to the next Flow.Publisher and relays its event(s).
     * @param <U> the next Esetleg's value type
     * @param next the next Flow.Publisher to consume after this completes
     * @return the new Folyam instance
     * @since 0.1.2
     */
    public final <U> Folyam<U> andThen(Flow.Publisher<U> next) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // cold-processors conversion operators
    public final ConnectableFolyam<T> publish() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <R> Esetleg<R> publish(CheckedFunction<? super Folyam<T>, ? extends Esetleg<? extends R>> handler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Esetleg<T> cache() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final ConnectableFolyam<T> replay() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <R> Esetleg<R> replay(CheckedFunction<? super Folyam<T>, ? extends Esetleg<? extends R>> handler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <U, R> Esetleg<R> multicast(CheckedFunction<? super Esetleg<T>, ? extends ConnectableFolyam<U>> multicaster, CheckedFunction<? super Folyam<U>, ? extends Esetleg<? extends R>> handler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // -----------------------------------------------------------------------------------
    // Blocking operators
    // -----------------------------------------------------------------------------------
    public final Optional<T> blockingGet() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Optional<T> blockingGet(long timeout, TimeUnit unit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final T blockingGet(T defaultItem) {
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

    public final Stream<T> blockingStream() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Future<T> toCompletableFuture() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
