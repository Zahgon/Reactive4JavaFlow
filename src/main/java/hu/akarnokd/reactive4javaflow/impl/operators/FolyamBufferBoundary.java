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
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

public final class FolyamBufferBoundary<T, C extends Collection<? super T>> extends Folyam<C> {

    final Folyam<T> source;

    final Flow.Publisher<?> boundary;

    final Callable<C> collectionSupplier;

    final int maxSize;

    public FolyamBufferBoundary(Folyam<T> source, Flow.Publisher<?> boundary, Callable<C> collectionSupplier, int maxSize) {
        this.source = source;
        this.boundary = boundary;
        this.collectionSupplier = collectionSupplier;
        this.maxSize = maxSize;
    }

    @Override
    protected void subscribeActual(FolyamSubscriber<? super C> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static final class BufferBoundarySubscriber<T, C extends Collection<? super T>> extends AtomicInteger implements FolyamSubscriber<T>, Flow.Subscription {

        final FolyamSubscriber<? super C> actual;

        final Callable<C> collectionSupplier;

        final int maxSize;

        final BoundarySubscriber<T> boundarySubscriber;

        final SpscLinkedArrayQueue<T> queue;

        Flow.Subscription upstream;

        static final VarHandle UPSTREAM = VH.find(MethodHandles.lookup(), BufferBoundarySubscriber.class, "upstream", Flow.Subscription.class);

        Flow.Subscription boundary;

        static final VarHandle BOUNDARY = VH.find(MethodHandles.lookup(), BufferBoundarySubscriber.class, "boundary", Flow.Subscription.class);

        long requested;

        static final VarHandle REQUESTED = VH.find(MethodHandles.lookup(), BufferBoundarySubscriber.class, "requested", long.class);

        long available;

        static final VarHandle AVAILABLE = VH.find(MethodHandles.lookup(), BufferBoundarySubscriber.class, "available", long.class);

        long signal;

        static final VarHandle SIGNAL = VH.find(MethodHandles.lookup(), BufferBoundarySubscriber.class, "signal", long.class);

        volatile boolean cancelled;

        boolean done;

        static final VarHandle DONE = VH.find(MethodHandles.lookup(), BufferBoundarySubscriber.class, "done", boolean.class);

        Throwable error;

        static final VarHandle ERROR = VH.find(MethodHandles.lookup(), BufferBoundarySubscriber.class, "error", Throwable.class);

        int count;

        C buffer;

        long emitted;

        int consumed;

        BufferBoundarySubscriber(FolyamSubscriber<? super C> actual, Callable<C> collectionSupplier, int maxSize) {
            this.actual = actual;
            this.collectionSupplier = collectionSupplier;
            this.maxSize = maxSize;
            this.boundarySubscriber = new BoundarySubscriber<>(this);
            this.queue = new SpscLinkedArrayQueue<>(FolyamPlugins.defaultBufferSize());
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

        void boundaryOnSubscribe(Flow.Subscription subscription) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void boundaryNext() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void boundaryError(Throwable ex) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void boundaryComplete() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void drain() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class BoundarySubscriber<T> implements FolyamSubscriber<Object> {

        final BufferBoundarySubscriber<T, ?> parent;

        BoundarySubscriber(BufferBoundarySubscriber<T, ?> parent) {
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
    }
}
