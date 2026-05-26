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
import hu.akarnokd.reactive4javaflow.fused.*;
import hu.akarnokd.reactive4javaflow.impl.*;
import hu.akarnokd.reactive4javaflow.impl.util.*;
import java.lang.invoke.*;
import java.util.concurrent.Flow;
import java.util.concurrent.atomic.AtomicInteger;

public final class FolyamObserveOn<T> extends Folyam<T> {

    final Folyam<T> source;

    final SchedulerService executor;

    final int prefetch;

    public FolyamObserveOn(Folyam<T> source, SchedulerService executor, int prefetch) {
        this.source = source;
        this.executor = executor;
        this.prefetch = prefetch;
    }

    @Override
    protected void subscribeActual(FolyamSubscriber<? super T> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static abstract class AbstractObserveOn<T> extends AtomicInteger implements FolyamSubscriber<T>, FusedSubscription<T>, Runnable {

        final int prefetch;

        final int limit;

        final SchedulerService.Worker worker;

        Flow.Subscription upstream;

        FusedQueue<T> queue;

        long requested;

        static final VarHandle REQUESTED = VH.find(MethodHandles.lookup(), AbstractObserveOn.class, "requested", Long.TYPE);

        volatile boolean cancelled;

        boolean done;

        static final VarHandle DONE = VH.find(MethodHandles.lookup(), AbstractObserveOn.class, "done", Boolean.TYPE);

        Throwable error;

        long emitted;

        int consumed;

        int sourceFused;

        boolean outputFused;

        AbstractObserveOn(int prefetch, SchedulerService.Worker worker) {
            this.prefetch = prefetch;
            this.worker = worker;
            this.limit = prefetch - (prefetch >> 2);
        }

        @Override
        public final void request(long n) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        @SuppressWarnings("unchecked")
        public final void onSubscribe(Flow.Subscription subscription) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public final int requestFusion(int mode) {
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

        @Override
        public final void cancel() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public final T poll() throws Throwable {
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

        @Override
        public void run() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        abstract void onStart();

        abstract void drainNormal();

        abstract void drainSync();

        abstract void drainFused();
    }

    static final class ObserveOnSubscriber<T> extends AbstractObserveOn<T> {

        final FolyamSubscriber<? super T> actual;

        ObserveOnSubscriber(FolyamSubscriber<? super T> actual, int prefetch, SchedulerService.Worker worker) {
            super(prefetch, worker);
            this.actual = actual;
        }

        @Override
        void onStart() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        void drainNormal() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        void drainSync() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        void drainFused() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class ObserveOnConditionalSubscriber<T> extends AbstractObserveOn<T> {

        final ConditionalSubscriber<? super T> actual;

        ObserveOnConditionalSubscriber(ConditionalSubscriber<? super T> actual, int prefetch, SchedulerService.Worker worker) {
            super(prefetch, worker);
            this.actual = actual;
        }

        @Override
        void onStart() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        void drainNormal() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        void drainSync() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        void drainFused() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
