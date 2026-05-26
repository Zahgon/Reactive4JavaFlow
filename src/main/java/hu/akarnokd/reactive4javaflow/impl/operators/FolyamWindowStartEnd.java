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
import hu.akarnokd.reactive4javaflow.functionals.CheckedFunction;
import hu.akarnokd.reactive4javaflow.impl.*;
import hu.akarnokd.reactive4javaflow.impl.util.SpscLinkedArrayQueue;
import hu.akarnokd.reactive4javaflow.processors.SolocastProcessor;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.Flow;
import java.util.concurrent.atomic.AtomicInteger;

public final class FolyamWindowStartEnd<T, U> extends Folyam<Folyam<T>> {

    final Folyam<T> source;

    final Flow.Publisher<U> start;

    final CheckedFunction<? super U, ? extends Flow.Publisher<?>> end;

    public FolyamWindowStartEnd(Folyam<T> source, Flow.Publisher<U> start, CheckedFunction<? super U, ? extends Flow.Publisher<?>> end) {
        this.source = source;
        this.start = start;
        this.end = end;
    }

    @Override
    protected void subscribeActual(FolyamSubscriber<? super Folyam<T>> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static final class BufferStartEndSubscriber<T, U> extends AtomicInteger implements FolyamSubscriber<T>, Flow.Subscription, FolyamBufferStartEnd.BufferStartSupport<U>, FolyamBufferStartEnd.BufferEndSupport<U>, Runnable {

        final FolyamSubscriber<? super Folyam<T>> actual;

        final CheckedFunction<? super U, ? extends Flow.Publisher<?>> end;

        final SpscLinkedArrayQueue<Object> queue;

        final CompositeAutoDisposable subscribers;

        final Map<Long, SolocastProcessor<T>> buffers;

        final FolyamBufferStartEnd.BufferStartSubscriber<U> openSubscriber;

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

        boolean once;

        static final VarHandle ONCE = VH.find(MethodHandles.lookup(), BufferStartEndSubscriber.class, "once", boolean.class);

        int active;

        static final VarHandle ACTIVE = VH.find(MethodHandles.lookup(), BufferStartEndSubscriber.class, "active", int.class);

        BufferStartEndSubscriber(FolyamSubscriber<? super Folyam<T>> actual, CheckedFunction<? super U, ? extends Flow.Publisher<?>> end) {
            this.actual = actual;
            this.end = end;
            this.queue = new SpscLinkedArrayQueue<>(FolyamPlugins.defaultBufferSize());
            this.subscribers = new CompositeAutoDisposable();
            this.buffers = new LinkedHashMap<>();
            this.openSubscriber = new FolyamBufferStartEnd.BufferStartSubscriber<>(this);
            ACTIVE.setRelease(this, 1);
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

        @Override
        public void run() {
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
        public void close(long index, FolyamBufferStartEnd.BufferEndSubscriber<U> sender) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void closeError(Throwable ex, FolyamBufferStartEnd.BufferEndSubscriber<U> sender) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void submit(Object action, Object parameter) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
