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
import hu.akarnokd.reactive4javaflow.impl.util.SpscArrayQueue;
import java.lang.invoke.*;
import java.util.Objects;
import java.util.concurrent.Flow;

public final class FolyamConcatMap<T, R> extends Folyam<R> {

    final Folyam<T> source;

    final CheckedFunction<? super T, ? extends Flow.Publisher<? extends R>> mapper;

    final int prefetch;

    final boolean delayError;

    public FolyamConcatMap(Folyam<T> source, CheckedFunction<? super T, ? extends Flow.Publisher<? extends R>> mapper, int prefetch, boolean delayError) {
        this.source = source;
        this.mapper = mapper;
        this.prefetch = prefetch;
        this.delayError = delayError;
    }

    @Override
    protected void subscribeActual(FolyamSubscriber<? super R> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T, R> FolyamSubscriber<T> createSubscribe(FolyamSubscriber<? super R> s, CheckedFunction<? super T, ? extends Flow.Publisher<? extends R>> mapper, int prefetch, boolean delayError) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static final class ConcatMapSubscriber<T, R> extends SubscriptionArbiter implements FolyamSubscriber<T> {

        final FolyamSubscriber<? super R> actual;

        final CheckedFunction<? super T, ? extends Flow.Publisher<? extends R>> mapper;

        final int prefetch;

        final boolean delayError;

        final AbstractConcatInnerSubscriber<R> inner;

        Flow.Subscription upstream;

        FusedQueue<T> queue;

        int consumed;

        boolean done;

        static final VarHandle DONE = VH.find(MethodHandles.lookup(), ConcatMapSubscriber.class, "done", Boolean.TYPE);

        volatile boolean cancelled;

        volatile boolean active;

        static final VarHandle ACTIVE = VH.find(MethodHandles.lookup(), ConcatMapSubscriber.class, "active", Boolean.TYPE);

        int wip;

        static final VarHandle WIP = VH.find(MethodHandles.lookup(), ConcatMapSubscriber.class, "wip", Integer.TYPE);

        Throwable error;

        static final VarHandle ERROR = VH.find(MethodHandles.lookup(), ConcatMapSubscriber.class, "error", Throwable.class);

        int fusionMode;

        ConcatMapSubscriber(FolyamSubscriber<? super R> actual, CheckedFunction<? super T, ? extends Flow.Publisher<? extends R>> mapper, int prefetch, boolean delayError) {
            this.actual = actual;
            this.mapper = mapper;
            this.prefetch = prefetch;
            this.delayError = delayError;
            if (actual instanceof ConditionalSubscriber) {
                this.inner = new ConcatInnerConditionalSubscriber<>((ConditionalSubscriber<? super R>) actual, this);
            } else {
                this.inner = new ConcatInnerSubscriber<>(actual, this);
            }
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

        void innerError(Throwable throwable) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void onComplete() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void drain() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void cancel() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        static abstract class AbstractConcatInnerSubscriber<R> implements FolyamSubscriber<R> {

            final ConcatMapSubscriber<?, ?> parent;

            long produced;

            AbstractConcatInnerSubscriber(ConcatMapSubscriber<?, ?> parent) {
                this.parent = parent;
            }

            @Override
            public void onSubscribe(Flow.Subscription subscription) {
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

        static final class ConcatInnerSubscriber<R> extends AbstractConcatInnerSubscriber<R> {

            final FolyamSubscriber<? super R> actual;

            ConcatInnerSubscriber(FolyamSubscriber<? super R> actual, ConcatMapSubscriber<?, ?> parent) {
                super(parent);
                this.actual = actual;
            }

            @Override
            public void onNext(R item) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }

        static final class ConcatInnerConditionalSubscriber<R> extends AbstractConcatInnerSubscriber<R> implements ConditionalSubscriber<R> {

            final ConditionalSubscriber<? super R> actual;

            ConcatInnerConditionalSubscriber(ConditionalSubscriber<? super R> actual, ConcatMapSubscriber<?, ?> parent) {
                super(parent);
                this.actual = actual;
            }

            @Override
            public void onNext(R item) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public boolean tryOnNext(R item) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
    }
}
