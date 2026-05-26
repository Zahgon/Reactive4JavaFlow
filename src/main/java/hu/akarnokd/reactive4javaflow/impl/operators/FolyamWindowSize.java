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
import java.util.ArrayDeque;
import java.util.concurrent.Flow;
import java.util.concurrent.atomic.AtomicInteger;

public final class FolyamWindowSize<T> extends Folyam<Folyam<T>> {

    final Folyam<T> source;

    final int size;

    final int skip;

    public FolyamWindowSize(Folyam<T> source, int size, int skip) {
        this.source = source;
        this.size = size;
        this.skip = skip;
    }

    @Override
    protected void subscribeActual(FolyamSubscriber<? super Folyam<T>> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static final class WindowSizeNonOverlappingSubscriber<T> extends AtomicInteger implements FolyamSubscriber<T>, Flow.Subscription, Runnable {

        final FolyamSubscriber<? super Folyam<T>> actual;

        final int size;

        final int count;

        final int hint;

        Flow.Subscription upstream;

        int index;

        SolocastProcessor<T> window;

        WindowSizeNonOverlappingSubscriber(FolyamSubscriber<? super Folyam<T>> actual, int size, int count) {
            this.actual = actual;
            this.size = size;
            this.count = count;
            this.hint = Math.min(count, FolyamPlugins.defaultBufferSize());
            this.setRelease(1);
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
        public void run() {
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
    }

    static final class WindowSizeOverlappingSubscriber<T> extends AtomicInteger implements FolyamSubscriber<T>, Flow.Subscription, Runnable {

        final FolyamSubscriber<? super Folyam<T>> actual;

        final int size;

        final int skip;

        final int hint;

        final SpscLinkedArrayQueue<SolocastProcessor<T>> queue;

        ArrayDeque<SolocastProcessor<T>> windows;

        Flow.Subscription upstream;

        int index;

        int produced;

        int wip;

        static final VarHandle WIP = VH.find(MethodHandles.lookup(), WindowSizeOverlappingSubscriber.class, "wip", int.class);

        boolean done;

        static final VarHandle DONE = VH.find(MethodHandles.lookup(), WindowSizeOverlappingSubscriber.class, "done", boolean.class);

        Throwable error;

        boolean once;

        static final VarHandle ONCE = VH.find(MethodHandles.lookup(), WindowSizeOverlappingSubscriber.class, "once", boolean.class);

        long requested;

        static final VarHandle REQUESTED = VH.find(MethodHandles.lookup(), WindowSizeOverlappingSubscriber.class, "requested", long.class);

        boolean cancelled;

        static final VarHandle CANCELLED = VH.find(MethodHandles.lookup(), WindowSizeOverlappingSubscriber.class, "cancelled", boolean.class);

        long emitted;

        WindowSizeOverlappingSubscriber(FolyamSubscriber<? super Folyam<T>> actual, int size, int skip) {
            this.actual = actual;
            this.size = size;
            this.skip = skip;
            this.hint = Math.min(size, FolyamPlugins.defaultBufferSize());
            this.windows = new ArrayDeque<>();
            this.queue = new SpscLinkedArrayQueue<>(FolyamPlugins.defaultBufferSize());
            setRelease(1);
        }

        @Override
        public void run() {
            throw new UnsupportedOperationException("STUB: not implemented");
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

        void drain() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
