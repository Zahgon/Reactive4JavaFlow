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
import hu.akarnokd.reactive4javaflow.fused.*;
import hu.akarnokd.reactive4javaflow.impl.*;
import hu.akarnokd.reactive4javaflow.impl.schedulers.TrampolineSchedulerService;
import java.lang.invoke.*;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public final class FolyamInterval extends Folyam<Long> {

    final long start;

    final long end;

    final long initialDelay;

    final long period;

    final TimeUnit unit;

    final SchedulerService executor;

    public FolyamInterval(long initialDelay, long period, TimeUnit unit, SchedulerService executor) {
        this(0, Long.MAX_VALUE, initialDelay, period, unit, executor);
    }

    public FolyamInterval(long start, long end, long initialDelay, long period, TimeUnit unit, SchedulerService executor) {
        this.start = start;
        this.end = end;
        this.initialDelay = initialDelay;
        this.period = period;
        this.unit = unit;
        this.executor = executor;
    }

    @Override
    protected void subscribeActual(FolyamSubscriber<? super Long> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static abstract class AbstractIntervalSubscription extends AtomicInteger implements FusedSubscription<Long>, Runnable {

        final long end;

        AutoDisposable task;

        static final VarHandle TASK = VH.find(MethodHandles.lookup(), AbstractIntervalSubscription.class, "task", AutoDisposable.class);

        long available;

        static final VarHandle AVAILABLE = VH.find(MethodHandles.lookup(), AbstractIntervalSubscription.class, "available", Long.TYPE);

        long requested;

        static final VarHandle REQUESTED = VH.find(MethodHandles.lookup(), AbstractIntervalSubscription.class, "requested", Long.TYPE);

        boolean cancelled;

        static final VarHandle CANCELLED = VH.find(MethodHandles.lookup(), AbstractIntervalSubscription.class, "cancelled", Boolean.TYPE);

        boolean fused;

        long consumed;

        AbstractIntervalSubscription(long start, long end) {
            this.available = start;
            this.consumed = start;
            this.end = end;
        }

        @Override
        public final int requestFusion(int mode) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public final Long poll() throws Throwable {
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

        @Override
        public final void run() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public final void request(long n) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        final void drain() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        abstract void drainFused();

        abstract void drainNormal();

        @Override
        public final void cancel() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        final void setTask(AutoDisposable d) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class IntervalSubscription extends AbstractIntervalSubscription {

        final FolyamSubscriber<? super Long> actual;

        IntervalSubscription(FolyamSubscriber<? super Long> actual, long start, long end) {
            super(start, end);
            this.actual = actual;
        }

        @Override
        void drainFused() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        void drainNormal() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class IntervalConditionalSubscription extends AbstractIntervalSubscription {

        final ConditionalSubscriber<? super Long> actual;

        long emitted;

        IntervalConditionalSubscription(ConditionalSubscriber<? super Long> actual, long start, long end) {
            super(start, end);
            this.actual = actual;
        }

        @Override
        void drainFused() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        void drainNormal() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
