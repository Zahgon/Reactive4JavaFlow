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

public final class FolyamOnBackpressureBufferAll<T> extends Folyam<T> {

    final Folyam<T> source;

    final int capacityHint;

    final boolean bounded;

    public FolyamOnBackpressureBufferAll(Folyam<T> source, int capacityHint, boolean bounded) {
        this.source = source;
        this.capacityHint = capacityHint;
        this.bounded = bounded;
    }

    @Override
    protected void subscribeActual(FolyamSubscriber<? super T> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static abstract class AbstractOnBackpressureBuffer<T> extends AtomicInteger implements FolyamSubscriber<T>, FusedSubscription<T> {

        final PlainQueue<T> queue;

        Flow.Subscription upstream;

        boolean outputFused;

        volatile boolean cancelled;

        boolean done;

        static final VarHandle DONE = VH.find(MethodHandles.lookup(), AbstractOnBackpressureBuffer.class, "done", boolean.class);

        Throwable error;

        long requested;

        static final VarHandle REQUESTED = VH.find(MethodHandles.lookup(), AbstractOnBackpressureBuffer.class, "requested", long.class);

        long emitted;

        AbstractOnBackpressureBuffer(int capacityHint, boolean bounded) {
            queue = bounded ? new SpscArrayQueue<>(capacityHint) : new SpscLinkedArrayQueue<>(capacityHint);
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

        final void drain() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        abstract void drainLoop();

        abstract void drainFused();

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
    }

    static final class OnBackpressureBufferSubscriber<T> extends AbstractOnBackpressureBuffer<T> {

        final FolyamSubscriber<? super T> actual;

        OnBackpressureBufferSubscriber(FolyamSubscriber<? super T> actual, int capacityHint, boolean bounded) {
            super(capacityHint, bounded);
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

        @Override
        void drainFused() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class OnBackpressureBufferConditionalSubscriber<T> extends AbstractOnBackpressureBuffer<T> {

        final ConditionalSubscriber<? super T> actual;

        OnBackpressureBufferConditionalSubscriber(ConditionalSubscriber<? super T> actual, int capacityHint, boolean bounded) {
            super(capacityHint, bounded);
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

        @Override
        void drainFused() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
