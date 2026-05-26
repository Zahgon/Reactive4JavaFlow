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
import hu.akarnokd.reactive4javaflow.disposables.CompositeAutoDisposable;
import hu.akarnokd.reactive4javaflow.functionals.*;
import hu.akarnokd.reactive4javaflow.impl.*;
import hu.akarnokd.reactive4javaflow.impl.util.SpscLinkedArrayQueue;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;

public final class FolyamBufferStartEnd<T, U, C extends Collection<? super T>> extends Folyam<C> {

    final Folyam<T> source;

    final Flow.Publisher<U> start;

    final CheckedFunction<? super U, ? extends Flow.Publisher<?>> end;

    final Callable<C> collectionSupplier;

    public FolyamBufferStartEnd(Folyam<T> source, Flow.Publisher<U> start, CheckedFunction<? super U, ? extends Flow.Publisher<?>> end, Callable<C> collectionSupplier) {
        this.source = source;
        this.start = start;
        this.end = end;
        this.collectionSupplier = collectionSupplier;
    }

    @Override
    protected void subscribeActual(FolyamSubscriber<? super C> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    interface BufferStartSupport<U> {

        void open(long index, U key);

        void startError(Throwable throwable);

        void startComplete();
    }

    interface BufferEndSupport<U> {

        void close(long index, BufferEndSubscriber<U> sender);

        void closeError(Throwable throwable, BufferEndSubscriber<U> sender);
    }

    static final class BufferStartEndSubscriber<T, U, C extends Collection<? super T>> extends AtomicInteger implements FolyamSubscriber<T>, Flow.Subscription, BufferStartSupport<U>, BufferEndSupport<U> {

        final FolyamSubscriber<? super C> actual;

        final CheckedFunction<? super U, ? extends Flow.Publisher<?>> end;

        final Callable<C> collectionSupplier;

        final SpscLinkedArrayQueue<Object> queue;

        final CompositeAutoDisposable subscribers;

        final Map<Long, C> buffers;

        final BufferStartSubscriber<U> openSubscriber;

        Flow.Subscription upstream;

        static final VarHandle UPSTREAM = VH.find(MethodHandles.lookup(), BufferStartEndSubscriber.class, "upstream", Flow.Subscription.class);

        volatile boolean cancelled;

        Throwable error;

        static final VarHandle ERROR = VH.find(MethodHandles.lookup(), BufferStartEndSubscriber.class, "error", Throwable.class);

        boolean done;

        static final VarHandle DONE = VH.find(MethodHandles.lookup(), BufferStartEndSubscriber.class, "done", boolean.class);

        static final Object ITEM = new Object();

        static final Object OPEN = new Object();

        static final Object CLOSE = new Object();

        BufferStartEndSubscriber(FolyamSubscriber<? super C> actual, CheckedFunction<? super U, ? extends Flow.Publisher<?>> end, Callable<C> collectionSupplier) {
            this.actual = actual;
            this.end = end;
            this.collectionSupplier = collectionSupplier;
            this.queue = new SpscLinkedArrayQueue<>(FolyamPlugins.defaultBufferSize());
            this.subscribers = new CompositeAutoDisposable();
            this.buffers = new LinkedHashMap<>();
            this.openSubscriber = new BufferStartSubscriber<>(this);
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

        void cancelAll() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void drain() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void open(long index, U key) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void startError(Throwable ex) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void startComplete() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void close(long index, BufferEndSubscriber<U> sender) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void closeError(Throwable ex, BufferEndSubscriber<U> sender) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void submit(Object action, Object parameter) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class BufferStartSubscriber<U> implements FolyamSubscriber<U> {

        final BufferStartSupport<U> parent;

        long index;

        Flow.Subscription upstream;

        static final VarHandle UPSTREAM = VH.find(MethodHandles.lookup(), BufferStartSubscriber.class, "upstream", Flow.Subscription.class);

        long requested;

        static final VarHandle REQUESTED = VH.find(MethodHandles.lookup(), BufferStartSubscriber.class, "requested", long.class);

        BufferStartSubscriber(BufferStartSupport<U> parent) {
            this.parent = parent;
        }

        @Override
        public void onSubscribe(Flow.Subscription subscription) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void onNext(U item) {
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

        void close() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class BufferEndSubscriber<U> extends AtomicReference<Flow.Subscription> implements FolyamSubscriber<Object>, AutoDisposable {

        final BufferEndSupport<U> parent;

        final long index;

        Flow.Publisher<?> source;

        BufferEndSubscriber(BufferEndSupport<U> parent, long index, Flow.Publisher<?> source) {
            this.parent = parent;
            this.index = index;
            this.source = source;
        }

        @Override
        public void close() {
            throw new UnsupportedOperationException("STUB: not implemented");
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
