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
import hu.akarnokd.reactive4javaflow.functionals.CheckedFunction;
import hu.akarnokd.reactive4javaflow.fused.*;
import hu.akarnokd.reactive4javaflow.impl.*;
import hu.akarnokd.reactive4javaflow.impl.util.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.Flow;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Stream;

public final class FolyamFlattenStream<T, R> extends Folyam<R> {

    final Folyam<T> source;

    final CheckedFunction<? super T, ? extends Stream<? extends R>> mapper;

    final int prefetch;

    public FolyamFlattenStream(Folyam<T> source, CheckedFunction<? super T, ? extends Stream<? extends R>> mapper, int prefetch) {
        this.source = source;
        this.mapper = mapper;
        this.prefetch = prefetch;
    }

    @SuppressWarnings("unchecked")
    @Override
    protected void subscribeActual(FolyamSubscriber<? super R> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static abstract class AbstractFlattenIterable<T, R> extends AtomicInteger implements FusedSubscription<R>, FolyamSubscriber<T> {

        final CheckedFunction<? super T, ? extends Stream<? extends R>> mapper;

        final int prefetch;

        final int limit;

        long requested;

        static final VarHandle REQUESTED = VH.find(MethodHandles.lookup(), AbstractFlattenIterable.class, "requested", Long.TYPE);

        boolean done;

        static final VarHandle DONE = VH.find(MethodHandles.lookup(), AbstractFlattenIterable.class, "done", Boolean.TYPE);

        Throwable error;

        volatile boolean cancelled;

        Flow.Subscription upstream;

        FusedQueue<T> queue;

        Iterator<? extends R> current;

        Stream<? extends R> currentStream;

        int sourceFused;

        int outputFused;

        int consumed;

        long emitted;

        protected AbstractFlattenIterable(CheckedFunction<? super T, ? extends Stream<? extends R>> mapper, int prefetch) {
            this.mapper = mapper;
            this.prefetch = prefetch;
            this.limit = prefetch - (prefetch >> 2);
        }

        @SuppressWarnings("unchecked")
        @Override
        public final void onSubscribe(Flow.Subscription subscription) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        abstract void onStart();

        @Override
        public final R poll() throws Throwable {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public final boolean isEmpty() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public final void clear() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public final void request(long n) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void closeCurrent() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public final int requestFusion(int mode) {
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

        @Override
        public final void cancel() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        final void drain() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        abstract void drainSync();

        abstract void drainNormal();
    }

    static final class FlattenIterableSubscriber<T, R> extends AbstractFlattenIterable<T, R> {

        final FolyamSubscriber<? super R> actual;

        protected FlattenIterableSubscriber(FolyamSubscriber<? super R> actual, CheckedFunction<? super T, ? extends Stream<? extends R>> mapper, int prefetch) {
            super(mapper, prefetch);
            this.actual = actual;
        }

        @Override
        void onStart() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        void drainSync() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        void drainNormal() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class FlattenIterableConditionalSubscriber<T, R> extends AbstractFlattenIterable<T, R> {

        final ConditionalSubscriber<? super R> actual;

        protected FlattenIterableConditionalSubscriber(ConditionalSubscriber<? super R> actual, CheckedFunction<? super T, ? extends Stream<? extends R>> mapper, int prefetch) {
            super(mapper, prefetch);
            this.actual = actual;
        }

        @Override
        void onStart() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        void drainSync() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        void drainNormal() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
