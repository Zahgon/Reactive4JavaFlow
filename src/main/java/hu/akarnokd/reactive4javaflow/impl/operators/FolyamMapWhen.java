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

public final class FolyamMapWhen<T, U, R> extends Folyam<R> {

    final Folyam<T> source;

    final CheckedFunction<? super T, ? extends Flow.Publisher<? extends U>> mapper;

    final CheckedBiFunction<? super T, ? super U, ? extends R> combiner;

    final int prefetch;

    final boolean delayError;

    public FolyamMapWhen(Folyam<T> source, CheckedFunction<? super T, ? extends Flow.Publisher<? extends U>> mapper, CheckedBiFunction<? super T, ? super U, ? extends R> combiner, int prefetch, boolean delayError) {
        this.source = source;
        this.mapper = mapper;
        this.combiner = combiner;
        this.prefetch = prefetch;
        this.delayError = delayError;
    }

    @Override
    protected void subscribeActual(FolyamSubscriber<? super R> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static abstract class AbstractMapWhen<T, U, R> extends AtomicInteger implements FolyamSubscriber<T>, Flow.Subscription {

        final CheckedFunction<? super T, ? extends Flow.Publisher<? extends U>> mapper;

        final CheckedBiFunction<? super T, ? super U, ? extends R> combiner;

        final int prefetch;

        final boolean delayError;

        final T[] array;

        Flow.Subscription upstream;

        AutoDisposable other;

        static final VarHandle OTHER = VH.find(MethodHandles.lookup(), AbstractMapWhen.class, "other", AutoDisposable.class);

        long producerIndex;

        static final VarHandle PRODUCER_INDEX = VH.find(MethodHandles.lookup(), AbstractMapWhen.class, "producerIndex", long.class);

        long consumerIndex;

        static final VarHandle CONSUMER_INDEX = VH.find(MethodHandles.lookup(), AbstractMapWhen.class, "consumerIndex", long.class);

        long requested;

        static final VarHandle REQUESTED = VH.find(MethodHandles.lookup(), AbstractMapWhen.class, "requested", long.class);

        volatile boolean cancelled;

        boolean done;

        static final VarHandle DONE = VH.find(MethodHandles.lookup(), AbstractMapWhen.class, "done", boolean.class);

        static final VarHandle ARRAY = MethodHandles.arrayElementVarHandle(Object[].class);

        U result;

        int state;

        static final VarHandle STATE = VH.find(MethodHandles.lookup(), AbstractMapWhen.class, "state", int.class);

        static final int STATE_NONE = 0;

        static final int STATE_RUNNING = 1;

        static final int STATE_EMPTY = 2;

        static final int STATE_VALUE = 3;

        Throwable error;

        static final VarHandle ERROR = VH.find(MethodHandles.lookup(), AbstractMapWhen.class, "error", Throwable.class);

        long emitted;

        int consumed;

        AbstractMapWhen(CheckedFunction<? super T, ? extends Flow.Publisher<? extends U>> mapper, CheckedBiFunction<? super T, ? super U, ? extends R> combiner, int prefetch, boolean delayError) {
            this.mapper = mapper;
            this.combiner = combiner;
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

        final void innerNext(U item) {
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

    static final class MapWhenSubscriber<T, U, R> extends AbstractMapWhen<T, U, R> {

        final FolyamSubscriber<? super R> actual;

        MapWhenSubscriber(FolyamSubscriber<? super R> actual, CheckedFunction<? super T, ? extends Flow.Publisher<? extends U>> mapper, CheckedBiFunction<? super T, ? super U, ? extends R> combiner, int prefetch, boolean delayError) {
            super(mapper, combiner, prefetch, delayError);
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

    static final class MapWhenConditionalSubscriber<T, U, R> extends AbstractMapWhen<T, U, R> {

        final ConditionalSubscriber<? super R> actual;

        MapWhenConditionalSubscriber(ConditionalSubscriber<? super R> actual, CheckedFunction<? super T, ? extends Flow.Publisher<? extends U>> mapper, CheckedBiFunction<? super T, ? super U, ? extends R> combiner, int prefetch, boolean delayError) {
            super(mapper, combiner, prefetch, delayError);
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

    static final class MapWhenInnerSubscriber<U> extends AtomicReference<Flow.Subscription> implements FolyamSubscriber<U>, AutoDisposable {

        final AbstractMapWhen<?, U, ?> parent;

        MapWhenInnerSubscriber(AbstractMapWhen<?, U, ?> parent) {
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

        @Override
        public void close() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
