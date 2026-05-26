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
import hu.akarnokd.reactive4javaflow.functionals.CheckedConsumer;
import hu.akarnokd.reactive4javaflow.impl.*;
import java.lang.invoke.*;
import java.util.ArrayDeque;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

public final class FolyamOnBackpressureTimeout<T> extends Folyam<T> {

    final Folyam<T> source;

    final int maxSize;

    final long timeout;

    final TimeUnit unit;

    final SchedulerService scheduler;

    final CheckedConsumer<? super T> onEvict;

    public FolyamOnBackpressureTimeout(Folyam<T> source, int maxSize, long timeout, TimeUnit unit, SchedulerService scheduler, CheckedConsumer<? super T> onEvict) {
        this.source = source;
        this.maxSize = maxSize;
        this.timeout = timeout;
        this.unit = unit;
        this.scheduler = scheduler;
        this.onEvict = onEvict;
    }

    @Override
    protected void subscribeActual(FolyamSubscriber<? super T> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static final class OnBackpressureTimeoutSubscriber<T> extends AtomicInteger implements FolyamSubscriber<T>, Flow.Subscription, Runnable {

        private static final long serialVersionUID = 2264324530873250941L;

        final FolyamSubscriber<? super T> actual;

        final int maxSizeDouble;

        final long timeout;

        final TimeUnit unit;

        final SchedulerService.Worker worker;

        final CheckedConsumer<? super T> onEvict;

        Flow.Subscription s;

        long requested;

        static final VarHandle REQUESTED = VH.find(MethodHandles.lookup(), OnBackpressureTimeoutSubscriber.class, "requested", long.class);

        final ArrayDeque<Object> queue;

        volatile boolean done;

        Throwable error;

        volatile boolean cancelled;

        OnBackpressureTimeoutSubscriber(FolyamSubscriber<? super T> actual, int maxSize, long timeout, TimeUnit unit, SchedulerService.Worker worker, CheckedConsumer<? super T> onEvict) {
            this.actual = actual;
            this.maxSizeDouble = maxSize < Integer.MAX_VALUE / 2 ? maxSize << 1 : Integer.MAX_VALUE;
            this.timeout = timeout;
            this.unit = unit;
            this.worker = worker;
            this.onEvict = onEvict;
            this.queue = new ArrayDeque<>();
        }

        @Override
        public void request(long n) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void cancel() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @SuppressWarnings("unchecked")
        void clearQueue() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void onSubscribe(Flow.Subscription s) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @SuppressWarnings("unchecked")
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

        @SuppressWarnings("unchecked")
        @Override
        public void run() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void evict(T evicted) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @SuppressWarnings("unchecked")
        void drain() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
