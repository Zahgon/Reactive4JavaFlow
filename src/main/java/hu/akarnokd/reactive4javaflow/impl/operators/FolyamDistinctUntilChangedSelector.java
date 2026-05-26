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
import hu.akarnokd.reactive4javaflow.fused.*;
import java.util.concurrent.Flow;

public final class FolyamDistinctUntilChangedSelector<T, K> extends Folyam<T> {

    final Folyam<T> source;

    final CheckedFunction<? super T, ? extends K> keySelector;

    final CheckedBiPredicate<? super K, ? super K> comparator;

    public FolyamDistinctUntilChangedSelector(Folyam<T> source, CheckedFunction<? super T, ? extends K> keySelector, CheckedBiPredicate<? super K, ? super K> comparator) {
        this.source = source;
        this.keySelector = keySelector;
        this.comparator = comparator;
    }

    @Override
    protected void subscribeActual(FolyamSubscriber<? super T> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static abstract class AbstractDistinctUntilChanged<T, K> implements ConditionalSubscriber<T>, FusedSubscription<T> {

        final CheckedFunction<? super T, ? extends K> keySelector;

        final CheckedBiPredicate<? super K, ? super K> comparator;

        Flow.Subscription upstream;

        FusedSubscription<T> qs;

        K last;

        boolean hasLast;

        boolean done;

        int sourceFused;

        protected AbstractDistinctUntilChanged(CheckedFunction<? super T, ? extends K> keySelector, CheckedBiPredicate<? super K, ? super K> comparator) {
            this.keySelector = keySelector;
            this.comparator = comparator;
        }

        abstract void onStart();

        @Override
        public final void onSubscribe(Flow.Subscription subscription) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public final int requestFusion(int mode) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public final T poll() throws Throwable {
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
        public final void request(long n) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public final void cancel() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        final boolean checkDuplicate(T item) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public final void onNext(T item) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class DistinctUntilSelectorSubscriber<T, K> extends AbstractDistinctUntilChanged<T, K> {

        final FolyamSubscriber<? super T> actual;

        DistinctUntilSelectorSubscriber(FolyamSubscriber<? super T> actual, CheckedFunction<? super T, ? extends K> keySelector, CheckedBiPredicate<? super K, ? super K> comparator) {
            super(keySelector, comparator);
            this.actual = actual;
        }

        @Override
        void onStart() {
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

    static final class DistinctUntilSelectorConditionalSubscriber<T, K> extends AbstractDistinctUntilChanged<T, K> {

        final ConditionalSubscriber<? super T> actual;

        DistinctUntilSelectorConditionalSubscriber(ConditionalSubscriber<? super T> actual, CheckedFunction<? super T, ? extends K> keySelector, CheckedBiPredicate<? super K, ? super K> comparator) {
            super(keySelector, comparator);
            this.actual = actual;
        }

        @Override
        void onStart() {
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
