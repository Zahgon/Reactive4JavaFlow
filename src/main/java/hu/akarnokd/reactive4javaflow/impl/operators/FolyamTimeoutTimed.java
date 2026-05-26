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
import hu.akarnokd.reactive4javaflow.functionals.AutoDisposable;
import hu.akarnokd.reactive4javaflow.fused.ConditionalSubscriber;
import hu.akarnokd.reactive4javaflow.impl.AtomicDisposable;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicLong;

public final class FolyamTimeoutTimed<T> extends Folyam<T> {

    final Folyam<T> source;

    final long timeout;

    final TimeUnit unit;

    final SchedulerService executor;

    public FolyamTimeoutTimed(Folyam<T> source, long timeout, TimeUnit unit, SchedulerService executor) {
        this.source = source;
        this.timeout = timeout;
        this.unit = unit;
        this.executor = executor;
    }

    @Override
    protected void subscribeActual(FolyamSubscriber<? super T> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static abstract class AbstractTimeoutTimed<T> extends AtomicLong implements Flow.Subscription {

        final long timeout;

        final TimeUnit unit;

        final SchedulerService.Worker worker;

        Flow.Subscription upstream;

        AutoDisposable task;

        protected AbstractTimeoutTimed(long timeout, TimeUnit unit, SchedulerService.Worker worker) {
            this.timeout = timeout;
            this.unit = unit;
            this.worker = worker;
        }

        public final void onSubscribe(Flow.Subscription subscription) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        abstract void onStart();

        @Override
        public final void request(long n) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public final void cancel() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        final void timeout(long index) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public final void onNext(T item) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public final void onError(Throwable throwable) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public final void onComplete() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        abstract void error(Throwable ex);

        abstract void next(T item);

        abstract void complete();
    }

    static final class TimeoutTimedSubscriber<T> extends AbstractTimeoutTimed<T> implements FolyamSubscriber<T> {

        final FolyamSubscriber<? super T> actual;

        protected TimeoutTimedSubscriber(FolyamSubscriber<? super T> actual, long timeout, TimeUnit unit, SchedulerService.Worker worker) {
            super(timeout, unit, worker);
            this.actual = actual;
        }

        @Override
        void onStart() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        void error(Throwable ex) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        void next(T item) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        void complete() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class TimeoutTimedConditionalSubscriber<T> extends AbstractTimeoutTimed<T> implements ConditionalSubscriber<T> {

        final ConditionalSubscriber<? super T> actual;

        protected TimeoutTimedConditionalSubscriber(ConditionalSubscriber<? super T> actual, long timeout, TimeUnit unit, SchedulerService.Worker worker) {
            super(timeout, unit, worker);
            this.actual = actual;
        }

        @Override
        void onStart() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        void error(Throwable ex) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        void next(T item) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean tryOnNext(T item) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        void complete() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
