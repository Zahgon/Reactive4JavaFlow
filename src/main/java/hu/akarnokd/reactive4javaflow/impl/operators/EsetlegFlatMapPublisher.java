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
import java.util.Objects;
import java.util.concurrent.Flow;

public final class EsetlegFlatMapPublisher<T, R> extends Folyam<R> {

    final Esetleg<T> source;

    final CheckedFunction<? super T, ? extends Flow.Publisher<? extends R>> mapper;

    public EsetlegFlatMapPublisher(Esetleg<T> source, CheckedFunction<? super T, ? extends Flow.Publisher<? extends R>> mapper) {
        this.source = source;
        this.mapper = mapper;
    }

    @Override
    protected void subscribeActual(FolyamSubscriber<? super R> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T, R> boolean tryScalarXMap(FolyamPublisher<T> source, FolyamSubscriber<? super R> s, CheckedFunction<? super T, ? extends Flow.Publisher<? extends R>> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static final class FlatMapPublisherSubscriber<T, R> implements FolyamSubscriber<T>, Flow.Subscription {

        final FolyamSubscriber<? super R> actual;

        final CheckedFunction<? super T, ? extends Flow.Publisher<? extends R>> mapper;

        Flow.Subscription upstream;

        static final VarHandle UPSTREAM = VH.find(MethodHandles.lookup(), FlatMapPublisherSubscriber.class, "upstream", Flow.Subscription.class);

        Flow.Subscription innerUpstream;

        static final VarHandle INNER_UPSTREAM = VH.find(MethodHandles.lookup(), FlatMapPublisherSubscriber.class, "innerUpstream", Flow.Subscription.class);

        long requested;

        static final VarHandle REQUESTED = VH.find(MethodHandles.lookup(), FlatMapPublisherSubscriber.class, "requested", long.class);

        boolean done;

        FlatMapPublisherSubscriber(FolyamSubscriber<? super R> actual, CheckedFunction<? super T, ? extends Flow.Publisher<? extends R>> mapper) {
            this.actual = actual;
            this.mapper = mapper;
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

        void innerOnSubscribe(Flow.Subscription s) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        final class FlatMapPublisherInnerSubscriber implements FolyamSubscriber<R> {

            final FolyamSubscriber<? super R> actual;

            FlatMapPublisherInnerSubscriber(FolyamSubscriber<? super R> actual) {
                this.actual = actual;
            }

            @Override
            public void onSubscribe(Flow.Subscription subscription) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public void onNext(R item) {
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

        final class FlatMapPublisherInnerConditionalSubscriber implements ConditionalSubscriber<R> {

            final ConditionalSubscriber<? super R> actual;

            FlatMapPublisherInnerConditionalSubscriber(ConditionalSubscriber<? super R> actual) {
                this.actual = actual;
            }

            @Override
            public void onSubscribe(Flow.Subscription subscription) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public void onNext(R item) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public boolean tryOnNext(R item) {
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
}
