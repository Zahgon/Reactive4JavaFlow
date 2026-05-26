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
import hu.akarnokd.reactive4javaflow.impl.EmptySubscription;
import java.util.*;
import java.util.concurrent.*;

public final class FolyamDistinct<T, K> extends Folyam<T> {

    final Folyam<T> source;

    final CheckedFunction<? super T, ? extends K> keySelector;

    final Callable<? extends Collection<? super K>> collectionProvider;

    public FolyamDistinct(Folyam<T> source, CheckedFunction<? super T, ? extends K> keySelector, Callable<? extends Collection<? super K>> collectionProvider) {
        this.source = source;
        this.keySelector = keySelector;
        this.collectionProvider = collectionProvider;
    }

    @Override
    protected void subscribeActual(FolyamSubscriber<? super T> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static abstract class AbstractDistinct<T, K> implements ConditionalSubscriber<T>, FusedSubscription<T> {

        final CheckedFunction<? super T, ? extends K> keySelector;

        Collection<? super K> collection;

        Flow.Subscription upstream;

        FusedSubscription<T> qs;

        boolean done;

        int sourceFused;

        AbstractDistinct(CheckedFunction<? super T, ? extends K> keySelector, Collection<? super K> collection) {
            this.keySelector = keySelector;
            this.collection = collection;
        }

        @Override
        public final void onSubscribe(Flow.Subscription subscription) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        abstract void onStart();

        @Override
        public final void onNext(T item) {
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
    }

    static final class DistinctSubscriber<T, K> extends AbstractDistinct<T, K> {

        final FolyamSubscriber<? super T> actual;

        DistinctSubscriber(FolyamSubscriber<? super T> actual, CheckedFunction<? super T, ? extends K> keySelector, Collection<? super K> collection) {
            super(keySelector, collection);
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

    static final class DistinctConditionalSubscriber<T, K> extends AbstractDistinct<T, K> {

        final ConditionalSubscriber<? super T> actual;

        DistinctConditionalSubscriber(ConditionalSubscriber<? super T> actual, CheckedFunction<? super T, ? extends K> keySelector, Collection<? super K> collection) {
            super(keySelector, collection);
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
