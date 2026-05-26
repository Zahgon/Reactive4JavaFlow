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
import hu.akarnokd.reactive4javaflow.fused.ConditionalSubscriber;
import hu.akarnokd.reactive4javaflow.impl.*;
import java.lang.invoke.*;
import java.util.concurrent.Flow;

public final class FolyamDelaySubscription<T> extends Folyam<T> {

    final Folyam<T> source;

    final Flow.Publisher<?> other;

    public FolyamDelaySubscription(Folyam<T> source, Flow.Publisher<?> other) {
        this.source = source;
        this.other = other;
    }

    @Override
    protected void subscribeActual(FolyamSubscriber<? super T> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static abstract class AbstractDelaySubscription<T> implements FolyamSubscriber<Object>, Flow.Subscription {

        FolyamPublisher<T> source;

        Flow.Subscription delayer;

        static final VarHandle DELAYER = VH.find(MethodHandles.lookup(), AbstractDelaySubscription.class, "delayer", Flow.Subscription.class);

        Flow.Subscription upstream;

        static final VarHandle UPSTREAM = VH.find(MethodHandles.lookup(), AbstractDelaySubscription.class, "upstream", Flow.Subscription.class);

        long requested;

        static final VarHandle REQUESTED = VH.find(MethodHandles.lookup(), AbstractDelaySubscription.class, "requested", long.class);

        boolean done;

        AbstractDelaySubscription(FolyamPublisher<T> source) {
            this.source = source;
        }

        @Override
        public final void onSubscribe(Flow.Subscription subscription) {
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
        public void request(long n) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void cancel() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void subscribeNext() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void subscribeMain(Flow.Subscription s) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        abstract FolyamSubscriber<T> createInner();

        abstract void error(Throwable ex);
    }

    static final class DelaySubscriptionSubscriber<T> extends AbstractDelaySubscription<T> {

        final FolyamSubscriber<? super T> actual;

        DelaySubscriptionSubscriber(FolyamSubscriber<? super T> actual, FolyamPublisher<T> source) {
            super(source);
            this.actual = actual;
        }

        @Override
        FolyamSubscriber<T> createInner() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        void error(Throwable ex) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        final class InnerSubscriber implements FolyamSubscriber<T> {

            final FolyamSubscriber<? super T> actual;

            InnerSubscriber(FolyamSubscriber<? super T> actual) {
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

    static final class DelaySubscriptionConditionalSubscriber<T> extends AbstractDelaySubscription<T> {

        final ConditionalSubscriber<? super T> actual;

        DelaySubscriptionConditionalSubscriber(ConditionalSubscriber<? super T> actual, FolyamPublisher<T> source) {
            super(source);
            this.actual = actual;
        }

        @Override
        void error(Throwable ex) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        FolyamSubscriber<T> createInner() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        final class InnerSubscriber implements ConditionalSubscriber<T> {

            final ConditionalSubscriber<? super T> actual;

            InnerSubscriber(ConditionalSubscriber<? super T> actual) {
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
