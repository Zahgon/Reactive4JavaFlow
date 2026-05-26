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
import java.lang.invoke.*;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.Objects;
import java.util.concurrent.Flow;
import java.util.concurrent.atomic.AtomicInteger;
import static java.lang.invoke.MethodHandles.lookup;

public final class FolyamConcatMapEager<T, R> extends Folyam<R> {

    final Folyam<T> source;

    final CheckedFunction<? super T, ? extends Flow.Publisher<? extends R>> mapper;

    final int maxConcurrency;

    final int prefetch;

    final boolean delayError;

    public FolyamConcatMapEager(Folyam<T> source, CheckedFunction<? super T, ? extends Flow.Publisher<? extends R>> mapper, int maxConcurrency, int prefetch, boolean delayError) {
        this.source = source;
        this.mapper = mapper;
        this.maxConcurrency = maxConcurrency;
        this.prefetch = prefetch;
        this.delayError = delayError;
    }

    @Override
    protected void subscribeActual(FolyamSubscriber<? super R> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T, R> FolyamSubscriber<T> createSubscriber(FolyamSubscriber<? super R> s, CheckedFunction<? super T, ? extends Flow.Publisher<? extends R>> mapper, int maxConcurrency, int prefetch, boolean delayErrors) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static abstract class AbstractConcatMapEager<T, R> extends AtomicInteger implements FolyamSubscriber<T>, Flow.Subscription, QueuedFolyamSubscriberSupport<R> {

        final CheckedFunction<? super T, ? extends Flow.Publisher<? extends R>> mapper;

        final int maxConcurrency;

        final int prefetch;

        final boolean delayError;

        Flow.Subscription upstream;

        QueuedInnerFolyamSubscriber<R>[] subscribers;

        static final VarHandle SUBSCRIBERS = VH.find(MethodHandles.lookup(), AbstractConcatMapEager.class, "subscribers", QueuedInnerFolyamSubscriber[].class);

        static final QueuedInnerFolyamSubscriber[] EMPTY = new QueuedInnerFolyamSubscriber[0];

        static final QueuedInnerFolyamSubscriber[] TERMINATED = new QueuedInnerFolyamSubscriber[0];

        long requested;

        static final VarHandle REQUESTED = VH.find(MethodHandles.lookup(), AbstractConcatMapEager.class, "requested", long.class);

        volatile boolean cancelled;

        QueuedInnerFolyamSubscriber<R> active;

        boolean done;

        static final VarHandle DONE = VH.find(MethodHandles.lookup(), AbstractConcatMapEager.class, "done", boolean.class);

        Throwable error;

        static final VarHandle ERROR = VH.find(MethodHandles.lookup(), AbstractConcatMapEager.class, "error", Throwable.class);

        long emitted;

        protected AbstractConcatMapEager(CheckedFunction<? super T, ? extends Flow.Publisher<? extends R>> mapper, int maxConcurrency, int prefetch, boolean delayError) {
            this.mapper = mapper;
            this.maxConcurrency = maxConcurrency;
            this.prefetch = prefetch;
            this.delayError = delayError;
            SUBSCRIBERS.setRelease(this, EMPTY);
        }

        @Override
        public final void request(long n) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public final void cancel() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        final void cancelAll() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @SuppressWarnings("unchecked")
        boolean add(QueuedInnerFolyamSubscriber<R> inner) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @SuppressWarnings("unchecked")
        void remove(QueuedInnerFolyamSubscriber<R> inner) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public final void onSubscribe(Flow.Subscription subscription) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        abstract void onStart();

        @Override
        public final void onNext(T item) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public final void onError(Throwable throwable) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void innerError(QueuedInnerFolyamSubscriber<R> sender, int index, Throwable ex) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public final void onComplete() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public final void drain() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        abstract void drainLoop();
    }

    static final class ConcatMapEagerSubscriber<T, R> extends AbstractConcatMapEager<T, R> {

        final FolyamSubscriber<? super R> actual;

        protected ConcatMapEagerSubscriber(FolyamSubscriber<? super R> actual, CheckedFunction<? super T, ? extends Flow.Publisher<? extends R>> mapper, int maxConcurrency, int prefetch, boolean delayError) {
            super(mapper, maxConcurrency, prefetch, delayError);
            this.actual = actual;
        }

        @Override
        void onStart() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        void drainLoop() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class ConcatMapEagerConditionalSubscriber<T, R> extends AbstractConcatMapEager<T, R> {

        final ConditionalSubscriber<? super R> actual;

        protected ConcatMapEagerConditionalSubscriber(ConditionalSubscriber<? super R> actual, CheckedFunction<? super T, ? extends Flow.Publisher<? extends R>> mapper, int maxConcurrency, int prefetch, boolean delayError) {
            super(mapper, maxConcurrency, prefetch, delayError);
            this.actual = actual;
        }

        @Override
        void onStart() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        void drainLoop() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
