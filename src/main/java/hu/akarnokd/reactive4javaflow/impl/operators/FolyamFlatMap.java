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
package hu.akarnokd.reactive4javaflow.impl.operators;

import hu.akarnokd.reactive4javaflow.*;
import hu.akarnokd.reactive4javaflow.functionals.CheckedFunction;
import hu.akarnokd.reactive4javaflow.fused.*;
import hu.akarnokd.reactive4javaflow.impl.*;
import hu.akarnokd.reactive4javaflow.impl.util.*;
import java.lang.invoke.*;
import java.util.Objects;
import java.util.concurrent.Flow;
import java.util.concurrent.atomic.AtomicInteger;

public final class FolyamFlatMap<T, R> extends Folyam<R> {

    final Folyam<T> source;

    final CheckedFunction<? super T, ? extends Flow.Publisher<? extends R>> mapper;

    final int maxConcurrency;

    final int prefetch;

    final boolean delayErrors;

    public FolyamFlatMap(Folyam<T> source, CheckedFunction<? super T, ? extends Flow.Publisher<? extends R>> mapper, int maxConcurrency, int prefetch, boolean delayErrors) {
        this.source = source;
        this.mapper = mapper;
        this.maxConcurrency = maxConcurrency;
        this.prefetch = prefetch;
        this.delayErrors = delayErrors;
    }

    @Override
    protected void subscribeActual(FolyamSubscriber<? super R> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T, R> FolyamSubscriber<T> createSubscriber(FolyamSubscriber<? super R> s, CheckedFunction<? super T, ? extends Flow.Publisher<? extends R>> mapper, int maxConcurrency, int prefetch, boolean delayErrors) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static abstract class AbstractFlatMap<T, R> extends AtomicInteger implements FolyamSubscriber<T>, Flow.Subscription, InnerFolyamSubscriberSupport<R> {

        final CheckedFunction<? super T, ? extends Flow.Publisher<? extends R>> mapper;

        final int maxConcurrency;

        final int prefetch;

        final boolean delayErrors;

        final int limit;

        Flow.Subscription upstream;

        volatile boolean cancelled;

        boolean done;

        static final VarHandle DONE = VH.find(MethodHandles.lookup(), AbstractFlatMap.class, "done", Boolean.TYPE);

        Throwable error;

        static final VarHandle ERROR = VH.find(MethodHandles.lookup(), AbstractFlatMap.class, "error", Throwable.class);

        PlainQueue<R> scalarQueue;

        static final VarHandle SCALAR_QUEUE = VH.find(MethodHandles.lookup(), AbstractFlatMap.class, "scalarQueue", PlainQueue.class);

        InnerFolyamSubscriber<R>[] subscribers;

        static final VarHandle SUBSCRIBERS = VH.find(MethodHandles.lookup(), AbstractFlatMap.class, "subscribers", InnerFolyamSubscriber[].class);

        static final InnerFolyamSubscriber[] EMPTY = new InnerFolyamSubscriber[0];

        static final InnerFolyamSubscriber[] TERMINATED = new InnerFolyamSubscriber[0];

        long requested;

        static final VarHandle REQUESTED = VH.find(MethodHandles.lookup(), AbstractFlatMap.class, "requested", Long.TYPE);

        int consumed;

        long emitted;

        protected AbstractFlatMap(CheckedFunction<? super T, ? extends Flow.Publisher<? extends R>> mapper, int maxConcurrency, int prefetch, boolean delayErrors) {
            this.mapper = mapper;
            this.maxConcurrency = maxConcurrency;
            this.prefetch = prefetch;
            this.delayErrors = delayErrors;
            this.limit = maxConcurrency == Integer.MAX_VALUE ? Integer.MAX_VALUE : maxConcurrency - (maxConcurrency >> 2);
            SUBSCRIBERS.setRelease(this, EMPTY);
        }

        @Override
        public final void onSubscribe(Flow.Subscription subscription) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        abstract void onStart();

        @SuppressWarnings("unchecked")
        boolean add(InnerFolyamSubscriber<R> inner) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @SuppressWarnings("unchecked")
        void remove(InnerFolyamSubscriber<R> inner) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public final void onNext(T item) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public final void onError(Throwable throwable) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public final void onComplete() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        abstract void emitNext(R item, long e);

        final void consumedOne() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        final void scalarValue(R item) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        PlainQueue<R> getOrCreateScalarQueue() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        PlainQueue<R> createScalarQueue() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        final void scalarError(Throwable ex) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public final void innerNext(InnerFolyamSubscriber<R> sender, R item) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public final void innerError(InnerFolyamSubscriber<R> sender, Throwable ex) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public final void innerComplete(InnerFolyamSubscriber<R> sender) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public final void request(long n) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public final void cancel() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        final void cancelInners() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public final void drain() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        abstract void drainLoop();

        final boolean checkTerminated(FolyamSubscriber<?> a, boolean delayErrors) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class FlatMapSubscriber<T, R> extends AbstractFlatMap<T, R> {

        final FolyamSubscriber<? super R> actual;

        protected FlatMapSubscriber(FolyamSubscriber<? super R> actual, CheckedFunction<? super T, ? extends Flow.Publisher<? extends R>> mapper, int maxConcurrency, int prefetch, boolean delayErrors) {
            super(mapper, maxConcurrency, prefetch, delayErrors);
            this.actual = actual;
        }

        @Override
        void onStart() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        void emitNext(R item, long e) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        void drainLoop() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class FlatMapConditionalSubscriber<T, R> extends AbstractFlatMap<T, R> {

        final ConditionalSubscriber<? super R> actual;

        protected FlatMapConditionalSubscriber(ConditionalSubscriber<? super R> actual, CheckedFunction<? super T, ? extends Flow.Publisher<? extends R>> mapper, int maxConcurrency, int prefetch, boolean delayErrors) {
            super(mapper, maxConcurrency, prefetch, delayErrors);
            this.actual = actual;
        }

        @Override
        void onStart() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        void emitNext(R item, long e) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        void drainLoop() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
