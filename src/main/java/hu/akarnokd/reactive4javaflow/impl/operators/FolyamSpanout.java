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
import hu.akarnokd.reactive4javaflow.impl.PlainQueue;
import hu.akarnokd.reactive4javaflow.impl.util.SpscLinkedArrayQueue;
import java.util.concurrent.*;

public final class FolyamSpanout<T> extends Folyam<T> {

    final Folyam<T> source;

    final long initialSpan;

    final long betweenSpan;

    final SchedulerService scheduler;

    final boolean delayError;

    final int bufferSize;

    public FolyamSpanout(Folyam<T> source, long initialSpan, long betweenSpan, TimeUnit unit, SchedulerService scheduler, boolean delayError, int bufferSize) {
        this.source = source;
        this.initialSpan = unit.toNanos(initialSpan);
        this.betweenSpan = unit.toNanos(betweenSpan);
        this.scheduler = scheduler;
        this.delayError = delayError;
        this.bufferSize = bufferSize;
    }

    @Override
    protected void subscribeActual(FolyamSubscriber<? super T> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static final class SpanoutSubscriber<T> implements FolyamSubscriber<T>, Flow.Subscription, Runnable {

        final FolyamSubscriber<? super T> actual;

        final long initialSpan;

        final long betweenSpan;

        final SchedulerService.Worker worker;

        final boolean delayError;

        final PlainQueue<T> queue;

        long lastEvent;

        Flow.Subscription s;

        volatile Object terminalEvent;

        SpanoutSubscriber(FolyamSubscriber<? super T> actual, long initialSpan, long betweenSpan, SchedulerService.Worker worker, boolean delayError, int bufferSize) {
            this.actual = actual;
            this.initialSpan = initialSpan;
            this.betweenSpan = betweenSpan;
            this.worker = worker;
            this.delayError = delayError;
            this.lastEvent = -1L;
            this.queue = new SpscLinkedArrayQueue<>(bufferSize);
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

        @Override
        public void request(long n) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void cancel() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void run() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
