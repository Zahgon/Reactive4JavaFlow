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
import hu.akarnokd.reactive4javaflow.fused.ConditionalSubscriber;
import hu.akarnokd.reactive4javaflow.impl.*;
import java.lang.invoke.*;
import java.util.Objects;
import java.util.concurrent.Flow;
import java.util.concurrent.atomic.AtomicReference;

public final class FolyamTimeoutSelectorFallback<T> extends Folyam<T> {

    final Folyam<T> source;

    final Flow.Publisher<?> firstTimeout;

    final CheckedFunction<? super T, ? extends Flow.Publisher<?>> itemTimeoutSelector;

    final Flow.Publisher<? extends T> fallback;

    public FolyamTimeoutSelectorFallback(Folyam<T> source, Flow.Publisher<?> firstTimeout, CheckedFunction<? super T, ? extends Flow.Publisher<?>> itemTimeoutSelector, Flow.Publisher<? extends T> fallback) {
        this.source = source;
        this.firstTimeout = firstTimeout;
        this.itemTimeoutSelector = itemTimeoutSelector;
        this.fallback = fallback;
    }

    @Override
    protected void subscribeActual(FolyamSubscriber<? super T> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static abstract class AbstractTimeoutTimedSelectorFallback<T> extends SubscriptionArbiter implements Flow.Subscription {

        final Flow.Publisher<?> firstTimeout;

        final CheckedFunction<? super T, ? extends Flow.Publisher<?>> itemTimeoutSelector;

        final Flow.Publisher<? extends T> fallback;

        Flow.Subscription upstream;

        AutoDisposable task;

        static final VarHandle TASK = VH.find(MethodHandles.lookup(), AbstractTimeoutTimedSelectorFallback.class, "task", AutoDisposable.class);

        long index;

        static final VarHandle INDEX = VH.find(MethodHandles.lookup(), AbstractTimeoutTimedSelectorFallback.class, "index", long.class);

        protected AbstractTimeoutTimedSelectorFallback(Flow.Publisher<?> firstTimeout, CheckedFunction<? super T, ? extends Flow.Publisher<?>> itemTimeoutSelector, Flow.Publisher<? extends T> fallback) {
            this.firstTimeout = firstTimeout;
            this.itemTimeoutSelector = itemTimeoutSelector;
            this.fallback = fallback;
        }

        public final void onSubscribe(Flow.Subscription subscription) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        abstract void onStart();

        @Override
        public final void cancel() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        final void timeout(long index) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        abstract FolyamSubscriber<T> createFallbackSubscriber();

        final void timeoutError(long index, Throwable ex) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public final void onNext(T item) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public final void onError(Throwable throwable) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public final void onComplete() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        abstract void error(Throwable ex);

        abstract void next(T item);

        abstract void complete();

        static final class TimeoutInnerSubscriber extends AtomicReference<Flow.Subscription> implements FolyamSubscriber<Object>, AutoDisposable {

            final AbstractTimeoutTimedSelectorFallback parent;

            final long index;

            TimeoutInnerSubscriber(AbstractTimeoutTimedSelectorFallback parent, long index) {
                this.parent = parent;
                this.index = index;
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

            @Override
            public void close() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
    }

    static final class TimeoutTimedSelectorFallbackSubscriber<T> extends AbstractTimeoutTimedSelectorFallback<T> implements FolyamSubscriber<T> {

        final FolyamSubscriber<? super T> actual;

        protected TimeoutTimedSelectorFallbackSubscriber(FolyamSubscriber<? super T> actual, Flow.Publisher<?> firstTimeout, CheckedFunction<? super T, ? extends Flow.Publisher<?>> itemTimeoutSelector, Flow.Publisher<? extends T> fallback) {
            super(firstTimeout, itemTimeoutSelector, fallback);
            this.actual = actual;
        }

        @Override
        void onStart() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        FolyamSubscriber<T> createFallbackSubscriber() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        void error(Throwable ex) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        void next(T item) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        void complete() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        static final class FallbackSubscriber<T> implements FolyamSubscriber<T> {

            final SubscriptionArbiter arbiter;

            final FolyamSubscriber<? super T> actual;

            FallbackSubscriber(SubscriptionArbiter arbiter, FolyamSubscriber<? super T> actual) {
                this.arbiter = arbiter;
                this.actual = actual;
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
        }
    }

    static final class TimeoutTimedSelectorFallbackConditionalSubscriber<T> extends AbstractTimeoutTimedSelectorFallback<T> implements ConditionalSubscriber<T> {

        final ConditionalSubscriber<? super T> actual;

        protected TimeoutTimedSelectorFallbackConditionalSubscriber(ConditionalSubscriber<? super T> actual, Flow.Publisher<?> firstTimeout, CheckedFunction<? super T, ? extends Flow.Publisher<?>> itemTimeoutSelector, Flow.Publisher<? extends T> fallback) {
            super(firstTimeout, itemTimeoutSelector, fallback);
            this.actual = actual;
        }

        @Override
        void onStart() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        void error(Throwable ex) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        void next(T item) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean tryOnNext(T item) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        void complete() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        FolyamSubscriber<T> createFallbackSubscriber() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        static final class FallbackSubscriber<T> implements ConditionalSubscriber<T> {

            final SubscriptionArbiter arbiter;

            final ConditionalSubscriber<? super T> actual;

            FallbackSubscriber(SubscriptionArbiter arbiter, ConditionalSubscriber<? super T> actual) {
                this.arbiter = arbiter;
                this.actual = actual;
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
}
