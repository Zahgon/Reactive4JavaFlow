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
import hu.akarnokd.reactive4javaflow.impl.*;
import java.util.Objects;
import java.util.concurrent.Flow;
import java.util.function.*;
import java.util.stream.Collector;

public final class FolyamStreamCollector<T, A, R> extends Esetleg<R> {

    final Folyam<T> source;

    final Collector<T, A, R> collector;

    public FolyamStreamCollector(Folyam<T> source, Collector<T, A, R> collector) {
        this.source = source;
        this.collector = collector;
    }

    @Override
    protected void subscribeActual(FolyamSubscriber<? super R> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static final class StreamCollectSubscriber<T, A, R> extends DeferredScalarSubscription<R> implements FolyamSubscriber<T> {

        final BiConsumer<A, T> accumulator;

        final Function<A, R> finisher;

        Flow.Subscription upstream;

        A current;

        public StreamCollectSubscriber(FolyamSubscriber<? super R> actual, A initial, BiConsumer<A, T> accumulator, Function<A, R> finisher) {
            super(actual);
            this.accumulator = accumulator;
            this.finisher = finisher;
            this.current = initial;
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
