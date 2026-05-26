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

public final class ParallelSumDouble<T> extends Esetleg<Double> {

    final ParallelFolyam<T> source;

    final CheckedFunction<? super T, ? extends Number> valueSelector;

    public ParallelSumDouble(ParallelFolyam<T> source, CheckedFunction<? super T, ? extends Number> valueSelector) {
        this.source = source;
        this.valueSelector = valueSelector;
    }

    @Override
    protected void subscribeActual(FolyamSubscriber<? super Double> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static final class SumDoubleCoordinator<T> extends DeferredScalarSubscription<Double> implements Flow.Subscription {

        boolean hasValue;

        final double[] partials;

        final SumDoubleInnerSubscriber<T>[] subscribers;

        boolean hasError;

        final Throwable[] errors;

        int n;

        static final VarHandle N = VH.find(MethodHandles.lookup(), SumDoubleCoordinator.class, "n", int.class);

        SumDoubleCoordinator(FolyamSubscriber<? super Double> actual, int n, CheckedFunction<? super T, ? extends Number> valueSelector) {
            super(actual);
            partials = new double[n];
            errors = new Throwable[n];
            subscribers = new SumDoubleInnerSubscriber[n];
            for (int i = 0; i < n; i++) {
                subscribers[i] = new SumDoubleInnerSubscriber<>(i, this, valueSelector);
            }
            N.setRelease(this, n);
        }

        @Override
        public void cancel() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void innerValue(int index, double sum, boolean hasValue) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void innerError(int index, Throwable throwable) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void done() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        static final class SumDoubleInnerSubscriber<T> extends AtomicReference<Flow.Subscription> implements FolyamSubscriber<T>, AutoDisposable {

            final int index;

            final SumDoubleCoordinator<T> parent;

            final CheckedFunction<? super T, ? extends Number> valueSelector;

            double sum;

            boolean hasValue;

            SumDoubleInnerSubscriber(int index, SumDoubleCoordinator<T> parent, CheckedFunction<? super T, ? extends Number> valueSelector) {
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
