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
import java.util.*;
import java.util.concurrent.Flow;

public final class FolyamMapOptional<T, R> extends Folyam<R> {

    final Folyam<T> source;

    final CheckedFunction<? super T, ? extends Optional<? extends R>> mapper;

    public FolyamMapOptional(Folyam<T> source, CheckedFunction<? super T, ? extends Optional<? extends R>> mapper) {
        this.source = source;
        this.mapper = mapper;
    }

    @Override
    protected void subscribeActual(FolyamSubscriber<? super R> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static abstract class AbstractMapSubscriber<T, R> implements ConditionalSubscriber<T>, FusedSubscription<R> {

        final CheckedFunction<? super T, ? extends Optional<? extends R>> mapper;

        boolean done;

        Flow.Subscription upstream;

        FusedSubscription<T> qs;

        boolean asyncFused;

        protected AbstractMapSubscriber(CheckedFunction<? super T, ? extends Optional<? extends R>> mapper) {
            this.mapper = mapper;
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

        @Override
        public final int requestFusion(int mode) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public final void onSubscribe(Flow.Subscription subscription) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        abstract void start();

        @Override
        public final void cancel() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public final void request(long n) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public final void onNext(T item) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class MapSubscriber<T, R> extends AbstractMapSubscriber<T, R> {

        final FolyamSubscriber<? super R> actual;

        protected MapSubscriber(FolyamSubscriber<? super R> actual, CheckedFunction<? super T, ? extends Optional<? extends R>> mapper) {
            super(mapper);
            this.actual = actual;
        }

        @Override
        void start() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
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
    }

    static final class MapConditionalSubscriber<T, R> extends AbstractMapSubscriber<T, R> implements ConditionalSubscriber<T> {

        final ConditionalSubscriber<? super R> actual;

        protected MapConditionalSubscriber(ConditionalSubscriber<? super R> actual, CheckedFunction<? super T, ? extends Optional<? extends R>> mapper) {
            super(mapper);
            this.actual = actual;
        }

        @Override
        void start() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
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
    }
}
