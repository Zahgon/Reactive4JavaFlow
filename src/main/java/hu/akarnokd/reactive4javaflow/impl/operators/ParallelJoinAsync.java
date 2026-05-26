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
import hu.akarnokd.reactive4javaflow.fused.FusedQueue;
import hu.akarnokd.reactive4javaflow.impl.*;
import hu.akarnokd.reactive4javaflow.impl.util.SpscArrayQueue;
import java.util.concurrent.Flow;
import java.util.concurrent.atomic.*;

/**
 * Merges the individual 'rails' of the source ParallelFolyam, unordered,
 * into a single regular Publisher sequence (exposed as Folyam).
 *
 * @param <T> the value type
 */
public final class ParallelJoinAsync<T> extends Folyam<T> {

    final ParallelFolyam<? extends T> source;

    final int prefetch;

    final boolean delayErrors;

    final SchedulerService executor;

    public ParallelJoinAsync(ParallelFolyam<? extends T> source, int prefetch, boolean delayErrors, SchedulerService executor) {
        this.source = source;
        this.prefetch = prefetch;
        this.delayErrors = delayErrors;
        this.executor = executor;
    }

    @Override
    protected void subscribeActual(FolyamSubscriber<? super T> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    abstract static class JoinSubscriptionBase<T> extends AtomicInteger implements Flow.Subscription, Runnable {

        private static final long serialVersionUID = 3100232009247827843L;

        final FolyamSubscriber<? super T> actual;

        final JoinInnerSubscriber<T>[] subscribers;

        final SchedulerService.Worker worker;

        final AtomicReference<Throwable> errors = new AtomicReference<>();

        final AtomicLong requested = new AtomicLong();

        volatile boolean cancelled;

        final AtomicInteger done = new AtomicInteger();

        JoinSubscriptionBase(FolyamSubscriber<? super T> actual, int n, int prefetch, SchedulerService.Worker worker) {
            this.actual = actual;
            @SuppressWarnings("unchecked")
            JoinInnerSubscriber<T>[] a = new JoinInnerSubscriber[n];
            for (int i = 0; i < n; i++) {
                a[i] = new JoinInnerSubscriber<>(this, prefetch);
            }
            this.subscribers = a;
            this.worker = worker;
            done.lazySet(n);
        }

        @Override
        public void request(long n) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void cancel() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void cancelAll() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void cleanup() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        abstract void onNext(JoinInnerSubscriber<T> inner, T value);

        abstract void onError(Throwable e);

        abstract void onComplete();

        final void drain() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class JoinSubscription<T> extends JoinSubscriptionBase<T> {

        private static final long serialVersionUID = 6312374661811000451L;

        JoinSubscription(FolyamSubscriber<? super T> actual, int n, int prefetch, SchedulerService.Worker worker) {
            super(actual, n, prefetch, worker);
        }

        @Override
        public void onNext(JoinInnerSubscriber<T> inner, T value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void onError(Throwable e) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void onComplete() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void run() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class JoinSubscriptionDelayError<T> extends JoinSubscriptionBase<T> {

        private static final long serialVersionUID = -5737965195918321883L;

        JoinSubscriptionDelayError(FolyamSubscriber<? super T> actual, int n, int prefetch, SchedulerService.Worker worker) {
            super(actual, n, prefetch, worker);
        }

        @Override
        void onNext(JoinInnerSubscriber<T> inner, T value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        void onError(Throwable e) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        void onComplete() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void run() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class JoinInnerSubscriber<T> extends AtomicReference<Flow.Subscription> implements FolyamSubscriber<T> {

        private static final long serialVersionUID = 8410034718427740355L;

        final JoinSubscriptionBase<T> parent;

        final int prefetch;

        final int limit;

        long produced;

        volatile PlainQueue<T> queue;

        JoinInnerSubscriber(JoinSubscriptionBase<T> parent, int prefetch) {
            this.parent = parent;
            this.prefetch = prefetch;
            this.limit = prefetch - (prefetch >> 2);
        }

        @Override
        public void onSubscribe(Flow.Subscription s) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void onNext(T t) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void onError(Throwable t) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void onComplete() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void requestOne() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void request(long n) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean cancel() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        PlainQueue<T> getQueue() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
