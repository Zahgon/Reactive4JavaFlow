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
import hu.akarnokd.reactive4javaflow.fused.*;
import hu.akarnokd.reactive4javaflow.impl.*;
import hu.akarnokd.reactive4javaflow.impl.util.*;
import java.lang.invoke.*;
import java.util.Objects;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicLong;

public final class MulticastProcessor<T> extends FolyamProcessor<T> implements AutoDisposable {

    final int prefetch;

    MulticastSubscription<T>[] subscribers;

    static final VarHandle SUBSCRIBERS = VH.find(MethodHandles.lookup(), MulticastProcessor.class, "subscribers", MulticastSubscription[].class);

    static final MulticastSubscription[] EMPTY = new MulticastSubscription[0];

    static final MulticastSubscription[] TERMINATED = new MulticastSubscription[0];

    int wip;

    static final VarHandle WIP = VH.find(MethodHandles.lookup(), MulticastProcessor.class, "wip", int.class);

    Throwable error;

    static final VarHandle ERROR = VH.find(MethodHandles.lookup(), MulticastProcessor.class, "error", Throwable.class);

    Flow.Subscription upstream;

    static final VarHandle UPSTREAM = VH.find(MethodHandles.lookup(), MulticastProcessor.class, "upstream", Flow.Subscription.class);

    FusedQueue<T> queue;

    static final VarHandle QUEUE = VH.find(MethodHandles.lookup(), MulticastProcessor.class, "queue", FusedQueue.class);

    int consumed;

    int sourceFused;

    public MulticastProcessor() {
        this(FolyamPlugins.defaultBufferSize());
    }

    public MulticastProcessor(int prefetch) {
        this.prefetch = prefetch;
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

    @Override
    protected void subscribeActual(FolyamSubscriber<? super T> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void onSubscribe(Flow.Subscription subscription) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void start() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean prepare(Flow.Subscription subscription) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasTerminated() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void onNext(T item) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean tryOnNext(T item) {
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

    @SuppressWarnings("unchecked")
    boolean add(MulticastSubscription<T> ds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    void remove(MulticastSubscription<T> ds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void drain() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void drainSync(FusedQueue<T> q) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void terminate(Throwable ex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void drainNormal(FusedQueue<T> q) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static final class MulticastSubscription<T> extends AtomicLong implements Flow.Subscription {

        final FolyamSubscriber<? super T> actual;

        final MulticastProcessor<T> parent;

        long emitted;

        MulticastSubscription(FolyamSubscriber<? super T> actual, MulticastProcessor<T> parent) {
            this.actual = actual;
            this.parent = parent;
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

        void onNext(T item) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void onError(Throwable ex) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void onComplete() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
