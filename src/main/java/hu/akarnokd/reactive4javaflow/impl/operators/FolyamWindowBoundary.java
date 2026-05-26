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
import hu.akarnokd.reactive4javaflow.impl.*;
import hu.akarnokd.reactive4javaflow.impl.util.SpscLinkedArrayQueue;
import hu.akarnokd.reactive4javaflow.processors.SolocastProcessor;
import java.lang.invoke.*;
import java.util.concurrent.Flow;
import java.util.concurrent.atomic.AtomicInteger;

public final class FolyamWindowBoundary<T> extends Folyam<Folyam<T>> {

    final Folyam<T> source;

    final Flow.Publisher<?> boundary;

    final int maxSize;

    public FolyamWindowBoundary(Folyam<T> source, Flow.Publisher<?> boundary, int maxSize) {
        this.source = source;
        this.boundary = boundary;
        this.maxSize = maxSize;
    }

    @Override
    protected void subscribeActual(FolyamSubscriber<? super Folyam<T>> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static final class WindowBoundarySubscriber<T> extends AtomicInteger implements FolyamSubscriber<T>, Flow.Subscription, Runnable {

        final FolyamSubscriber<? super Folyam<T>> actual;

        final int maxSize;

        final SpscLinkedArrayQueue<Object> queue;

        final WindowBoundaryInnerSubscriber<T> inner;

        final int hint;

        Flow.Subscription upstream;

        static final VarHandle UPSTREAM = VH.find(MethodHandles.lookup(), WindowBoundarySubscriber.class, "upstream", Flow.Subscription.class);

        long requested;

        static final VarHandle REQUESTED = VH.find(MethodHandles.lookup(), WindowBoundarySubscriber.class, "requested", long.class);

        long requestedMain;

        static final VarHandle REQUESTED_MAIN = VH.find(MethodHandles.lookup(), WindowBoundarySubscriber.class, "requestedMain", long.class);

        boolean once;

        static final VarHandle ONCE = VH.find(MethodHandles.lookup(), WindowBoundarySubscriber.class, "once", boolean.class);

        boolean done;

        static final VarHandle DONE = VH.find(MethodHandles.lookup(), WindowBoundarySubscriber.class, "done", boolean.class);

        Throwable error;

        static final VarHandle ERROR = VH.find(MethodHandles.lookup(), WindowBoundarySubscriber.class, "error", Throwable.class);

        int state;

        static final VarHandle STATE = VH.find(MethodHandles.lookup(), WindowBoundarySubscriber.class, "state", int.class);

        static final Object ITEM = new Object();

        static final Object BOUNDARY = new Object();

        SolocastProcessor<T> current;

        int size;

        long emitted;

        WindowBoundarySubscriber(FolyamSubscriber<? super Folyam<T>> actual, int maxSize) {
            this.actual = actual;
            this.maxSize = maxSize;
            int d = FolyamPlugins.defaultBufferSize();
            this.queue = new SpscLinkedArrayQueue<>(d);
            this.hint = Math.min(maxSize, d);
            this.queue.offer(BOUNDARY, BOUNDARY);
            this.inner = new WindowBoundaryInnerSubscriber<>(this);
            STATE.setRelease(this, 1);
        }

        @Override
        public void onSubscribe(Flow.Subscription subscription) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void onNext(T item) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void onError(Throwable throwable) {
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

        void innerNext() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void innerError(Throwable throwable) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void innerComplete() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void drain() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        static final class WindowBoundaryInnerSubscriber<T> implements FolyamSubscriber<Object> {

            final WindowBoundarySubscriber<T> parent;

            Flow.Subscription upstream;

            static final VarHandle UPSTREAM = VH.find(MethodHandles.lookup(), WindowBoundaryInnerSubscriber.class, "upstream", Flow.Subscription.class);

            long requested;

            static final VarHandle REQUESTED = VH.find(MethodHandles.lookup(), WindowBoundaryInnerSubscriber.class, "requested", long.class);

            WindowBoundaryInnerSubscriber(WindowBoundarySubscriber<T> parent) {
                this.parent = parent;
            }

            @Override
            public void onSubscribe(Flow.Subscription subscription) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public void onNext(Object item) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public void onError(Throwable throwable) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public void onComplete() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            void request(long n) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            void cancel() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
    }
}
