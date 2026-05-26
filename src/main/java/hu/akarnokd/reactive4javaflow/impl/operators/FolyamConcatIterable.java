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
import hu.akarnokd.reactive4javaflow.errors.CompositeThrowable;
import hu.akarnokd.reactive4javaflow.fused.ConditionalSubscriber;
import hu.akarnokd.reactive4javaflow.impl.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.Flow;

public final class FolyamConcatIterable<T> extends Folyam<T> {

    final Iterable<? extends Flow.Publisher<? extends T>> sources;

    final boolean delayError;

    public FolyamConcatIterable(Iterable<? extends Flow.Publisher<? extends T>> sources, boolean delayError) {
        this.sources = sources;
        this.delayError = delayError;
    }

    @Override
    protected void subscribeActual(FolyamSubscriber<? super T> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static abstract class AbstractConcatIterable<T> extends SubscriptionArbiter {

        final boolean delayError;

        final Iterator<? extends Flow.Publisher<? extends T>> sources;

        long produced;

        int wip;

        static final VarHandle WIP = VH.find(MethodHandles.lookup(), AbstractConcatIterable.class, "wip", Integer.TYPE);

        Throwable error;

        AbstractConcatIterable(boolean delayError, Iterator<? extends Flow.Publisher<? extends T>> sources) {
            this.delayError = delayError;
            this.sources = sources;
        }

        public void onSubscribe(Flow.Subscription subscription) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void onComplete() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        abstract void drain();
    }

    static final class ConcatIterableSubscriber<T> extends AbstractConcatIterable<T> implements FolyamSubscriber<T> {

        final FolyamSubscriber<? super T> actual;

        ConcatIterableSubscriber(FolyamSubscriber<? super T> actual, boolean delayError, Iterator<? extends Flow.Publisher<? extends T>> sources) {
            super(delayError, sources);
            this.actual = actual;
        }

        @Override
        public void onNext(T item) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void onError(Throwable throwable) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void drain() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class ConcatIterableConditionalSubscriber<T> extends AbstractConcatIterable<T> implements ConditionalSubscriber<T> {

        final ConditionalSubscriber<? super T> actual;

        ConcatIterableConditionalSubscriber(ConditionalSubscriber<? super T> actual, boolean delayError, Iterator<? extends Flow.Publisher<? extends T>> sources) {
            super(delayError, sources);
            this.actual = actual;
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

        void drain() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
