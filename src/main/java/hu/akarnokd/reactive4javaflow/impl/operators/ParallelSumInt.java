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
import hu.akarnokd.reactive4javaflow.functionals.*;
import hu.akarnokd.reactive4javaflow.impl.*;
import java.lang.invoke.*;
import java.util.concurrent.Flow;
import java.util.concurrent.atomic.AtomicReference;

public final class ParallelSumInt<T> extends Esetleg<Integer> {

    final ParallelFolyam<T> source;

    final CheckedFunction<? super T, ? extends Number> valueSelector;

    public ParallelSumInt(ParallelFolyam<T> source, CheckedFunction<? super T, ? extends Number> valueSelector) {
        this.source = source;
        this.valueSelector = valueSelector;
    }

    @Override
    protected void subscribeActual(FolyamSubscriber<? super Integer> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static final class SumIntCoordinator<T> extends DeferredScalarSubscription<Integer> implements Flow.Subscription {

        boolean hasValue;

        final int[] partials;

        final SumIntInnerSubscriber<T>[] subscribers;

        boolean hasError;

        final Throwable[] errors;

        int n;

        static final VarHandle N = VH.find(MethodHandles.lookup(), SumIntCoordinator.class, "n", int.class);

        SumIntCoordinator(FolyamSubscriber<? super Integer> actual, int n, CheckedFunction<? super T, ? extends Number> valueSelector) {
            super(actual);
            partials = new int[n];
            errors = new Throwable[n];
            subscribers = new SumIntInnerSubscriber[n];
            for (int i = 0; i < n; i++) {
                subscribers[i] = new SumIntInnerSubscriber<>(i, this, valueSelector);
            }
            N.setRelease(this, n);
        }

        @Override
        public void cancel() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void innerValue(int index, int sum, boolean hasValue) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void innerError(int index, Throwable throwable) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void done() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        static final class SumIntInnerSubscriber<T> extends AtomicReference<Flow.Subscription> implements FolyamSubscriber<T>, AutoDisposable {

            final int index;

            final SumIntCoordinator<T> parent;

            final CheckedFunction<? super T, ? extends Number> valueSelector;

            int sum;

            boolean hasValue;

            SumIntInnerSubscriber(int index, SumIntCoordinator<T> parent, CheckedFunction<? super T, ? extends Number> valueSelector) {
                this.index = index;
                this.parent = parent;
                this.valueSelector = valueSelector;
            }

            @Override
            public void close() {
                throw new UnsupportedOperationException("STUB: not implemented");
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
}
