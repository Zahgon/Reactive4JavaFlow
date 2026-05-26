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
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.Flow;

public final class EsetlegFlatMapIterable<T, R> extends Folyam<R> {

    final Esetleg<T> source;

    final CheckedFunction<? super T, ? extends Iterable<? extends R>> mapper;

    public EsetlegFlatMapIterable(Esetleg<T> source, CheckedFunction<? super T, ? extends Iterable<? extends R>> mapper) {
        this.source = source;
        this.mapper = mapper;
    }

    @Override
    protected void subscribeActual(FolyamSubscriber<? super R> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T, R> boolean tryScalarXMap(FolyamPublisher<T> source, FolyamSubscriber<? super R> s, CheckedFunction<? super T, ? extends Iterable<? extends R>> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static abstract class AbstractFlatMapIterableSubscriber<T, R> implements FolyamSubscriber<T>, FusedSubscription<R> {

        final CheckedFunction<? super T, ? extends Iterable<? extends R>> mapper;

        Flow.Subscription upstream;

        static final VarHandle UPSTREAM = VH.find(MethodHandles.lookup(), AbstractFlatMapIterableSubscriber.class, "upstream", Flow.Subscription.class);

        boolean outputFused;

        Iterator<? extends R> iterator;

        static final VarHandle ITERATOR = VH.find(MethodHandles.lookup(), AbstractFlatMapIterableSubscriber.class, "iterator", Iterator.class);

        boolean checkNext;

        long requested;

        static final VarHandle REQUESTED = VH.find(MethodHandles.lookup(), AbstractFlatMapIterableSubscriber.class, "requested", long.class);

        int wip;

        static final VarHandle WIP = VH.find(MethodHandles.lookup(), AbstractFlatMapIterableSubscriber.class, "wip", int.class);

        volatile boolean cancelled;

        boolean done;

        long emitted;

        protected AbstractFlatMapIterableSubscriber(CheckedFunction<? super T, ? extends Iterable<? extends R>> mapper) {
            this.mapper = mapper;
        }

        @Override
        public final void request(long n) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public final void cancel() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public final void onSubscribe(Flow.Subscription subscription) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        abstract void onSubscribe();

        abstract void drain();

        @Override
        public final int requestFusion(int mode) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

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
    }

    static final class FlatMapIterableSubscriber<T, R> extends AbstractFlatMapIterableSubscriber<T, R> {

        final FolyamSubscriber<? super R> actual;

        FlatMapIterableSubscriber(FolyamSubscriber<? super R> actual, CheckedFunction<? super T, ? extends Iterable<? extends R>> mapper) {
            super(mapper);
            this.actual = actual;
        }

        @Override
        void onSubscribe() {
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
        void drain() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void fastPath(FolyamSubscriber<? super R> a, Iterator<? extends R> it) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class FlatMapIterableConditionalSubscriber<T, R> extends AbstractFlatMapIterableSubscriber<T, R> {

        final ConditionalSubscriber<? super R> actual;

        FlatMapIterableConditionalSubscriber(ConditionalSubscriber<? super R> actual, CheckedFunction<? super T, ? extends Iterable<? extends R>> mapper) {
            super(mapper);
            this.actual = actual;
        }

        @Override
        void onSubscribe() {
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

        void drain() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void fastPath(ConditionalSubscriber<? super R> a, Iterator<? extends R> it) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
