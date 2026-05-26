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
import java.util.Arrays;
import java.util.concurrent.Flow;

public final class FolyamConcatArray<T> extends Folyam<T> {

    final Flow.Publisher<? extends T>[] sources;

    final boolean delayError;

    public FolyamConcatArray(Flow.Publisher<? extends T>[] sources, boolean delayError) {
        this.sources = sources;
        this.delayError = delayError;
    }

    @Override
    protected void subscribeActual(FolyamSubscriber<? super T> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings({ "rawtypes", "unchecked" })
    public static <T> Folyam<T> concatWith(Folyam<T> source, Flow.Publisher<? extends T> other, boolean delayError) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings({ "rawtypes", "unchecked" })
    public static <T> Folyam<T> startWith(Folyam<T> source, Flow.Publisher<? extends T> other, boolean delayError) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static abstract class AbstractConcatArray<T> extends SubscriptionArbiter implements ConditionalSubscriber<T> {

        final Flow.Publisher<? extends T>[] sources;

        final boolean delayError;

        int index;

        Throwable error;

        static final VarHandle ERROR = VH.find(MethodHandles.lookup(), AbstractConcatArray.class, "error", Throwable.class);

        int wip;

        static final VarHandle WIP = VH.find(MethodHandles.lookup(), AbstractConcatArray.class, "wip", Integer.TYPE);

        long produced;

        protected AbstractConcatArray(Flow.Publisher<? extends T>[] sources, boolean delayError) {
            this.sources = sources;
            this.delayError = delayError;
        }

        public final void onSubscribe(Flow.Subscription s) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        final void drain() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        abstract void error(Throwable ex);

        abstract void complete();

        @Override
        public final void onError(Throwable throwable) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public final void onComplete() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class ConcatArraySubscriber<T> extends AbstractConcatArray<T> {

        final FolyamSubscriber<? super T> actual;

        protected ConcatArraySubscriber(FolyamSubscriber<? super T> actual, Flow.Publisher<? extends T>[] sources, boolean delayError) {
            super(sources, delayError);
            this.actual = actual;
        }

        @Override
        void error(Throwable ex) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        void complete() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean tryOnNext(T item) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void onNext(T item) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class ConcatArrayConditionalSubscriber<T> extends AbstractConcatArray<T> {

        final ConditionalSubscriber<? super T> actual;

        protected ConcatArrayConditionalSubscriber(ConditionalSubscriber<? super T> actual, Flow.Publisher<? extends T>[] sources, boolean delayError) {
            super(sources, delayError);
            this.actual = actual;
        }

        @Override
        void error(Throwable ex) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        void complete() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean tryOnNext(T item) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void onNext(T item) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
