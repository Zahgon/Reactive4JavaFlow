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
import hu.akarnokd.reactive4javaflow.functionals.CheckedBiConsumer;
import hu.akarnokd.reactive4javaflow.impl.*;
import java.util.Objects;
import java.util.concurrent.*;

/**
 * Reduce the sequence of values in each 'rail' to a single value.
 *
 * @param <T> the input value type
 * @param <C> the collection type
 */
public final class ParallelCollect<T, C> extends ParallelFolyam<C> {

    final ParallelFolyam<T> source;

    final Callable<? extends C> initialCollection;

    final CheckedBiConsumer<? super C, ? super T> collector;

    public ParallelCollect(ParallelFolyam<T> source, Callable<? extends C> initialCollection, CheckedBiConsumer<? super C, ? super T> collector) {
        this.source = source;
        this.initialCollection = initialCollection;
        this.collector = collector;
    }

    @Override
    public void subscribeActual(FolyamSubscriber<? super C>[] subscribers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void reportError(FolyamSubscriber<?>[] subscribers, Throwable ex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int parallelism() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static final class ParallelCollectSubscriber<T, C> extends DeferredScalarSubscription<C> implements FolyamSubscriber<T> {

        private static final long serialVersionUID = -4767392946044436228L;

        final CheckedBiConsumer<? super C, ? super T> collector;

        Flow.Subscription upstream;

        C collection;

        boolean done;

        ParallelCollectSubscriber(FolyamSubscriber<? super C> subscriber, C initialValue, CheckedBiConsumer<? super C, ? super T> collector) {
            super(subscriber);
            this.collection = initialValue;
            this.collector = collector;
        }

        @Override
        public void onSubscribe(Flow.Subscription s) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void onNext(T t) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void onError(Throwable t) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void onComplete() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void cancel() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
