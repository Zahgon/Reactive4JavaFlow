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
package hu.akarnokd.reactive4javaflow.processors;

import hu.akarnokd.reactive4javaflow.*;
import hu.akarnokd.reactive4javaflow.functionals.AutoDisposable;
import hu.akarnokd.reactive4javaflow.fused.FusedSubscription;
import hu.akarnokd.reactive4javaflow.impl.*;
import java.lang.invoke.*;
import java.lang.reflect.Array;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;

public final class CachingProcessor<T> extends FolyamProcessor<T> implements AutoDisposable {

    final BufferManager<T> manager;

    CachingSubscription<T>[] subscribers;

    static final VarHandle SUBSCRIBERS = VH.find(MethodHandles.lookup(), CachingProcessor.class, "subscribers", CachingSubscription[].class);

    static final CachingSubscription[] EMPTY = new CachingSubscription[0];

    static final CachingSubscription[] TERMINATED = new CachingSubscription[0];

    Throwable error;

    static final VarHandle ERROR = VH.find(MethodHandles.lookup(), CachingProcessor.class, "error", Throwable.class);

    Flow.Subscription upstream;

    static final VarHandle UPSTREAM = VH.find(MethodHandles.lookup(), CachingProcessor.class, "upstream", Flow.Subscription.class);

    public static <T> CachingProcessor<T> withCapacityHint(int capacityHint) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CachingProcessor() {
        this(new UnboundedBufferManager<>(16));
    }

    public CachingProcessor(int maxSize) {
        this(new SizeBoundBufferManager<>(maxSize));
    }

    public CachingProcessor(long timeout, TimeUnit unit, SchedulerService executor) {
        this(new TimeBoundBufferManager<>(Integer.MAX_VALUE, timeout, unit, executor));
    }

    public CachingProcessor(int maxSize, long timeout, TimeUnit unit, SchedulerService executor) {
        this(new TimeBoundBufferManager<>(maxSize, timeout, unit, executor));
    }

    CachingProcessor(BufferManager<T> manager) {
        this.manager = manager;
        SUBSCRIBERS.setRelease(this, EMPTY);
    }

    @Override
    public boolean hasThrowable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Throwable getThrowable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasComplete() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasSubscribers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasValues() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T[] getValues(T[] array) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasTerminated() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    boolean add(CachingSubscription<T> ds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    void remove(CachingSubscription<T> ds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void subscribeActual(FolyamSubscriber<? super T> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void onSubscribe(Flow.Subscription subscription) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean prepare(Flow.Subscription subscription) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void onNext(T item) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean tryOnError(Throwable throwable) {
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
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    interface BufferManager<T> {

        void onNext(T item);

        void onError(Throwable ex);

        void onComplete();

        default void replay(CachingSubscription<T> cs) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void replayFused(CachingSubscription<T> cs);

        void replayNormal(CachingSubscription<T> cs);

        boolean hasValues();

        T[] toArray(T[] array);

        T poll(CachingSubscription<T> cs);

        boolean isEmpty(CachingSubscription<T> cs);

        void clear(CachingSubscription<T> cs);
    }

    static final class UnboundedBufferManager<T> implements BufferManager<T> {

        final int capacityHint;

        final Object[] head;

        Object[] tail;

        int tailOffset;

        long available;

        static final VarHandle AVAILABLE = VH.find(MethodHandles.lookup(), UnboundedBufferManager.class, "available", long.class);

        boolean done;

        static final VarHandle DONE = VH.find(MethodHandles.lookup(), UnboundedBufferManager.class, "done", boolean.class);

        Throwable error;

        static final VarHandle ARRAY = MethodHandles.arrayElementVarHandle(Object[].class);

        UnboundedBufferManager(int capacityHint) {
            this.capacityHint = capacityHint;
            this.head = this.tail = new Object[capacityHint + 1];
            AVAILABLE.setRelease(this, 0L);
        }

        @Override
        public void onNext(T item) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void onError(Throwable ex) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void onComplete() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void replayFused(CachingSubscription<T> cs) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void replayNormal(CachingSubscription<T> cs) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean hasValues() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public T[] toArray(T[] array) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public T poll(CachingSubscription<T> cs) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isEmpty(CachingSubscription<T> cs) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void clear(CachingSubscription<T> cs) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class SizeBoundBufferManager<T> implements BufferManager<T> {

        final int maxSize;

        Node<T> head;

        static final VarHandle HEAD = VH.find(MethodHandles.lookup(), SizeBoundBufferManager.class, "head", Node.class);

        Node<T> tail;

        static final VarHandle TAIL = VH.find(MethodHandles.lookup(), SizeBoundBufferManager.class, "tail", Node.class);

        boolean done;

        static final VarHandle DONE = VH.find(MethodHandles.lookup(), SizeBoundBufferManager.class, "done", boolean.class);

        Throwable error;

        int size;

        SizeBoundBufferManager(int maxSize) {
            this.maxSize = maxSize;
            Node<T> n = new Node<>(null);
            tail = n;
            HEAD.setRelease(this, n);
        }

        @Override
        public void onNext(T item) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void onError(Throwable ex) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void onComplete() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void replayFused(CachingSubscription<T> cs) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void replayNormal(CachingSubscription<T> cs) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean hasValues() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public T[] toArray(T[] array) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public T poll(CachingSubscription<T> cs) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isEmpty(CachingSubscription<T> cs) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void clear(CachingSubscription<T> cs) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        static final class Node<T> extends AtomicReference<Node<T>> {

            final T value;

            Node(T value) {
                this.value = value;
            }
        }
    }

    static final class TimeBoundBufferManager<T> implements BufferManager<T> {

        final int maxSize;

        final long timeout;

        final TimeUnit unit;

        final SchedulerService executor;

        Node<T> head;

        static final VarHandle HEAD = VH.find(MethodHandles.lookup(), TimeBoundBufferManager.class, "head", Node.class);

        Node<T> tail;

        static final VarHandle TAIL = VH.find(MethodHandles.lookup(), TimeBoundBufferManager.class, "tail", Node.class);

        boolean done;

        static final VarHandle DONE = VH.find(MethodHandles.lookup(), TimeBoundBufferManager.class, "done", boolean.class);

        Throwable error;

        int size;

        TimeBoundBufferManager(int maxSize, long timeout, TimeUnit unit, SchedulerService executor) {
            this.maxSize = maxSize;
            this.timeout = timeout;
            this.unit = unit;
            this.executor = executor;
            Node<T> n = new Node<>(null, 0L);
            tail = n;
            HEAD.setRelease(this, n);
        }

        @Override
        public void onNext(T item) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void onError(Throwable ex) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void onComplete() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        Node<T> findHead() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void replayFused(CachingSubscription<T> cs) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void replayNormal(CachingSubscription<T> cs) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean hasValues() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public T[] toArray(T[] array) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public T poll(CachingSubscription<T> cs) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isEmpty(CachingSubscription<T> cs) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void clear(CachingSubscription<T> cs) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        static final class Node<T> extends AtomicReference<Node<T>> {

            final T value;

            final long time;

            Node(T value, long time) {
                this.value = value;
                this.time = time;
            }
        }
    }

    static final class CachingSubscription<T> extends AtomicInteger implements FusedSubscription<T> {

        final FolyamSubscriber<? super T> actual;

        final BufferManager<T> manager;

        final CachingProcessor<T> parent;

        Object node;

        int nodeIndex;

        long emitted;

        boolean outputFused;

        boolean cancelled;

        static final VarHandle CANCELLED = VH.find(MethodHandles.lookup(), CachingSubscription.class, "cancelled", boolean.class);

        long requested;

        static final VarHandle REQUESTED = VH.find(MethodHandles.lookup(), CachingSubscription.class, "requested", long.class);

        CachingSubscription(FolyamSubscriber<? super T> actual, BufferManager<T> manager, CachingProcessor<T> parent) {
            this.actual = actual;
            this.manager = manager;
            this.parent = parent;
        }

        @Override
        public int requestFusion(int mode) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public T poll() throws Throwable {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isEmpty() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void clear() {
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

        boolean isCancelled() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        long requested() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
