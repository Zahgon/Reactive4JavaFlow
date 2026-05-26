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
import hu.akarnokd.reactive4javaflow.impl.DeferredScalarSubscription;
import java.util.Comparator;
import java.util.concurrent.Flow;

public final class EsetlegMinMax<T> extends Esetleg<T> {

    final Folyam<T> source;

    final Comparator<? super T> comparator;

    final int invert;

    public EsetlegMinMax(Folyam<T> source, Comparator<? super T> comparator, int invert) {
        this.source = source;
        this.comparator = comparator;
        this.invert = invert;
    }

    @Override
    protected void subscribeActual(FolyamSubscriber<? super T> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static final class MinMaxSubscriber<T> extends DeferredScalarSubscription<T> implements FolyamSubscriber<T> {

        final Comparator<? super T> comparator;

        final int invert;

        Flow.Subscription upstream;

        public MinMaxSubscriber(FolyamSubscriber<? super T> actual, Comparator<? super T> comparator, int invert) {
            super(actual);
            this.comparator = comparator;
            this.invert = invert;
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
