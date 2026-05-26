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
import java.lang.invoke.MethodHandles.Lookup;
import java.util.Objects;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;
import static java.lang.invoke.MethodHandles.lookup;

public final class FolyamTimeoutSelector<T> extends Folyam<T> {

    final Folyam<T> source;

    final Flow.Publisher<?> firstTimeout;

    final CheckedFunction<? super T, ? extends Flow.Publisher<?>> itemTimeoutSelector;

    public FolyamTimeoutSelector(Folyam<T> source, Flow.Publisher<?> firstTimeout, CheckedFunction<? super T, ? extends Flow.Publisher<?>> itemTimeoutSelector) {
        this.source = source;
        this.firstTimeout = firstTimeout;
        this.itemTimeoutSelector = itemTimeoutSelector;
    }

    @Override
    protected void subscribeActual(FolyamSubscriber<? super T> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static abstract class AbstractTimeoutTimedSelector<T> extends AtomicLong implements Flow.Subscription {

        final Flow.Publisher<?> firstTimeout;

        final CheckedFunction<? super T, ? extends Flow.Publisher<?>> itemTimeoutSelector;

        Flow.Subscription upstream;

        AutoDisposable task;

        static final VarHandle TASK = VH.find(MethodHandles.lookup(), AbstractTimeoutTimedSelector.class, "task", AutoDisposable.class);

        protected AbstractTimeoutTimedSelector(Flow.Publisher<?> firstTimeout, CheckedFunction<? super T, ? extends Flow.Publisher<?>> itemTimeoutSelector) {
            this.firstTimeout = firstTimeout;
            this.itemTimeoutSelector = itemTimeoutSelector;
        }

        public final void onSubscribe(Flow.Subscription subscription) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        abstract void onStart();

        @Override
        public final void request(long n) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public final void cancel() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        final void timeout(long index) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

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

            final AbstractTimeoutTimedSelector parent;

            final long index;

            TimeoutInnerSubscriber(AbstractTimeoutTimedSelector parent, long index) {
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

    static final class TimeoutTimedSelectorSubscriber<T> extends AbstractTimeoutTimedSelector<T> implements FolyamSubscriber<T> {

        final FolyamSubscriber<? super T> actual;

        protected TimeoutTimedSelectorSubscriber(FolyamSubscriber<? super T> actual, Flow.Publisher<?> firstTimeout, CheckedFunction<? super T, ? extends Flow.Publisher<?>> itemTimeoutSelector) {
            super(firstTimeout, itemTimeoutSelector);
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
        void complete() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class TimeoutTimedSelectorConditionalSubscriber<T> extends AbstractTimeoutTimedSelector<T> implements ConditionalSubscriber<T> {

        final ConditionalSubscriber<? super T> actual;

        protected TimeoutTimedSelectorConditionalSubscriber(ConditionalSubscriber<? super T> actual, Flow.Publisher<?> firstTimeout, CheckedFunction<? super T, ? extends Flow.Publisher<?>> itemTimeoutSelector) {
            super(firstTimeout, itemTimeoutSelector);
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
    }
}
