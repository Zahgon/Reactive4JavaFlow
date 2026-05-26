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
import hu.akarnokd.reactive4javaflow.functionals.CheckedBiFunction;
import hu.akarnokd.reactive4javaflow.fused.*;
import hu.akarnokd.reactive4javaflow.impl.*;
import hu.akarnokd.reactive4javaflow.impl.util.SpscArrayQueue;
import java.lang.invoke.*;
import java.util.Objects;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

public final class FolyamScanSeed<T, R> extends Folyam<R> {

    final Folyam<T> source;

    final Callable<? extends R> initialSupplier;

    final CheckedBiFunction<R, ? super T, R> scanner;

    final int prefetch;

    public FolyamScanSeed(Folyam<T> source, Callable<? extends R> initialSupplier, CheckedBiFunction<R, ? super T, R> scanner, int prefetch) {
        this.source = source;
        this.initialSupplier = initialSupplier;
        this.scanner = scanner;
        this.prefetch = prefetch;
    }

    @Override
    protected void subscribeActual(FolyamSubscriber<? super R> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static abstract class AbstractScanSeed<T, R> extends AtomicInteger implements FolyamSubscriber<T>, FusedSubscription<R> {

        final CheckedBiFunction<R, ? super T, R> scanner;

        final int prefetch;

        final int limit;

        final PlainQueue<R> queue;

        Flow.Subscription upstream;

        boolean outputFused;

        R accumulator;

        long requested;

        static final VarHandle REQUESTED = VH.find(MethodHandles.lookup(), AbstractScanSeed.class, "requested", long.class);

        volatile boolean cancelled;

        boolean done;

        static final VarHandle DONE = VH.find(MethodHandles.lookup(), AbstractScanSeed.class, "done", boolean.class);

        Throwable error;

        long emitted;

        int consumed;

        protected AbstractScanSeed(CheckedBiFunction<R, ? super T, R> scanner, int prefetch, R initialValue) {
            this.scanner = scanner;
            this.prefetch = prefetch;
            this.limit = prefetch - (prefetch >> 2);
            this.queue = new SpscArrayQueue<>(prefetch);
            accumulator = initialValue;
            queue.offer(initialValue);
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
        public final void onComplete() {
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

        @Override
        public final int requestFusion(int mode) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public final R poll() throws Throwable {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public final boolean isEmpty() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public final void clear() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        final void drain() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        abstract void drainFused();

        abstract void drainLoop();
    }

    static final class ScanSeedSubscriber<T, R> extends AbstractScanSeed<T, R> {

        final FolyamSubscriber<? super R> actual;

        protected ScanSeedSubscriber(FolyamSubscriber<? super R> actual, CheckedBiFunction<R, ? super T, R> scanner, int prefetch, R initialValue) {
            super(scanner, prefetch, initialValue);
            this.actual = actual;
        }

        @Override
        void onStart() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        void drainFused() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        void drainLoop() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class ScanSeedConditionalSubscriber<T, R> extends AbstractScanSeed<T, R> {

        final ConditionalSubscriber<? super R> actual;

        protected ScanSeedConditionalSubscriber(ConditionalSubscriber<? super R> actual, CheckedBiFunction<R, ? super T, R> scanner, int prefetch, R initialValue) {
            super(scanner, prefetch, initialValue);
            this.actual = actual;
        }

        @Override
        void onStart() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        void drainFused() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        void drainLoop() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
