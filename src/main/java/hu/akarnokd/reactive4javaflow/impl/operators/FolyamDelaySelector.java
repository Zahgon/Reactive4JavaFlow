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
import hu.akarnokd.reactive4javaflow.functionals.*;
import hu.akarnokd.reactive4javaflow.fused.FusedSubscription;
import hu.akarnokd.reactive4javaflow.impl.*;
import hu.akarnokd.reactive4javaflow.impl.util.*;
import java.lang.invoke.*;
import java.util.Objects;
import java.util.concurrent.Flow;
import java.util.concurrent.atomic.*;

public final class FolyamDelaySelector<T> extends Folyam<T> {

    final Folyam<T> source;

    final CheckedFunction<? super T, ? extends Flow.Publisher<?>> delaySelector;

    public FolyamDelaySelector(Folyam<T> source, CheckedFunction<? super T, ? extends Flow.Publisher<?>> delaySelector) {
        this.source = source;
        this.delaySelector = delaySelector;
    }

    @Override
    protected void subscribeActual(FolyamSubscriber<? super T> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static final class DelaySelectorSubscriber<T> extends AtomicLong implements FolyamSubscriber<T>, FusedSubscription<T> {

        final FolyamSubscriber<? super T> actual;

        final CheckedFunction<? super T, ? extends Flow.Publisher<?>> delaySelector;

        final PlainQueue<T> queue;

        Flow.Subscription upstream;

        volatile boolean cancelled;

        long active;

        static final VarHandle ACTIVE = VH.find(MethodHandles.lookup(), DelaySelectorSubscriber.class, "active", long.class);

        Throwable error;

        static final VarHandle ERROR = VH.find(MethodHandles.lookup(), DelaySelectorSubscriber.class, "error", Throwable.class);

        OpenHashSet<AutoDisposable> subscribers;

        boolean outputFused;

        DelaySelectorSubscriber(FolyamSubscriber<? super T> actual, CheckedFunction<? super T, ? extends Flow.Publisher<?>> delaySelector) {
            this.actual = actual;
            this.delaySelector = delaySelector;
            this.queue = new MpscLinkedArrayQueue<>(32);
            this.subscribers = new OpenHashSet<>();
            ACTIVE.setRelease(this, 1);
        }

        @Override
        public final void onSubscribe(Flow.Subscription subscription) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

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

        void drain() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void drainFused() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void drainLoop() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public final void request(long n) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public final void cancel() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        boolean add(AutoDisposable d) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void remove(AutoDisposable d) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void cancelSubscribers() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void innerNext(T item) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void innerError(Throwable ex) {
            throw new UnsupportedOperationException("STUB: not implemented");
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
    }

    static final class DelaySelectorInnerSubscriber<T> extends AtomicReference<Flow.Subscription> implements FolyamSubscriber<Object>, AutoDisposable {

        final DelaySelectorSubscriber<T> parent;

        final T item;

        DelaySelectorInnerSubscriber(DelaySelectorSubscriber<T> parent, T item) {
            this.parent = parent;
            this.item = item;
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
