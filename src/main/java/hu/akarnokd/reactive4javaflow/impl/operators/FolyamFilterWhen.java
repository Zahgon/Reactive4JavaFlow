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
import hu.akarnokd.reactive4javaflow.fused.*;
import hu.akarnokd.reactive4javaflow.impl.*;
import java.lang.invoke.*;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.*;
import java.util.concurrent.Flow;
import java.util.concurrent.atomic.*;
import static java.lang.invoke.MethodHandles.lookup;

public final class FolyamFilterWhen<T> extends Folyam<T> {

    final Folyam<T> source;

    final CheckedFunction<? super T, ? extends Flow.Publisher<Boolean>> filter;

    final int prefetch;

    final boolean delayError;

    public FolyamFilterWhen(Folyam<T> source, CheckedFunction<? super T, ? extends Flow.Publisher<Boolean>> filter, int prefetch, boolean delayError) {
        this.source = source;
        this.filter = filter;
        this.prefetch = prefetch;
        this.delayError = delayError;
    }

    @Override
    protected void subscribeActual(FolyamSubscriber<? super T> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static abstract class AbstractFilterWhen<T> extends AtomicInteger implements FolyamSubscriber<T>, Flow.Subscription {

        final CheckedFunction<? super T, ? extends Flow.Publisher<Boolean>> filter;

        final int prefetch;

        final boolean delayError;

        final T[] array;

        Flow.Subscription upstream;

        AutoDisposable other;

        static final VarHandle OTHER = VH.find(MethodHandles.lookup(), AbstractFilterWhen.class, "other", AutoDisposable.class);

        long producerIndex;

        static final VarHandle PRODUCER_INDEX = VH.find(MethodHandles.lookup(), AbstractFilterWhen.class, "producerIndex", long.class);

        long consumerIndex;

        static final VarHandle CONSUMER_INDEX = VH.find(MethodHandles.lookup(), AbstractFilterWhen.class, "consumerIndex", long.class);

        long requested;

        static final VarHandle REQUESTED = VH.find(MethodHandles.lookup(), AbstractFilterWhen.class, "requested", long.class);

        volatile boolean cancelled;

        boolean done;

        static final VarHandle DONE = VH.find(MethodHandles.lookup(), AbstractFilterWhen.class, "done", boolean.class);

        static final VarHandle ARRAY = MethodHandles.arrayElementVarHandle(Object[].class);

        int state;

        static final VarHandle STATE = VH.find(MethodHandles.lookup(), AbstractFilterWhen.class, "state", int.class);

        static final int STATE_NONE = 0;

        static final int STATE_RUNNING = 1;

        static final int STATE_EMPTY = 2;

        static final int STATE_VALUE = 3;

        Throwable error;

        static final VarHandle ERROR = VH.find(MethodHandles.lookup(), AbstractFilterWhen.class, "error", Throwable.class);

        long emitted;

        int consumed;

        AbstractFilterWhen(CheckedFunction<? super T, ? extends Flow.Publisher<Boolean>> filter, int prefetch, boolean delayError) {
            this.filter = filter;
            this.prefetch = prefetch;
            this.delayError = delayError;
            this.array = (T[]) new Object[QueueHelper.pow2(prefetch)];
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

        final void drain() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        final void innerNext() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        final void innerError(Throwable ex) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        final void innerComplete() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        abstract void drainLoop();

        abstract void onStart();
    }

    static final class FilterWhenSubscriber<T> extends AbstractFilterWhen<T> {

        final FolyamSubscriber<? super T> actual;

        FilterWhenSubscriber(FolyamSubscriber<? super T> actual, CheckedFunction<? super T, ? extends Flow.Publisher<Boolean>> filter, int prefetch, boolean delayError) {
            super(filter, prefetch, delayError);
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
    }

    static final class FilterWhenConditionalSubscriber<T> extends AbstractFilterWhen<T> {

        final ConditionalSubscriber<? super T> actual;

        FilterWhenConditionalSubscriber(ConditionalSubscriber<? super T> actual, CheckedFunction<? super T, ? extends Flow.Publisher<Boolean>> filter, int prefetch, boolean delayError) {
            super(filter, prefetch, delayError);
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
    }

    static final class MapWhenInnerSubscriber extends AtomicReference<Flow.Subscription> implements FolyamSubscriber<Boolean>, AutoDisposable {

        final AbstractFilterWhen<?> parent;

        MapWhenInnerSubscriber(AbstractFilterWhen<?> parent) {
            this.parent = parent;
        }

        @Override
        public void onSubscribe(Flow.Subscription subscription) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void onNext(Boolean item) {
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
    }
}
