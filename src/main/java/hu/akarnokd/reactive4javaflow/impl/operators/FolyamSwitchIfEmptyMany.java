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
import hu.akarnokd.reactive4javaflow.fused.ConditionalSubscriber;
import hu.akarnokd.reactive4javaflow.impl.*;
import java.lang.invoke.*;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.*;
import java.util.concurrent.Flow;
import static java.lang.invoke.MethodHandles.lookup;

public final class FolyamSwitchIfEmptyMany<T> extends Folyam<T> {

    final Folyam<T> source;

    final Iterable<? extends Flow.Publisher<? extends T>> others;

    public FolyamSwitchIfEmptyMany(Folyam<T> source, Iterable<? extends Flow.Publisher<? extends T>> others) {
        this.source = source;
        this.others = others;
    }

    @Override
    protected void subscribeActual(FolyamSubscriber<? super T> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static final class SwitchIfEmptyManySubscriber<T> extends SubscriptionArbiter implements FolyamSubscriber<T> {

        final FolyamSubscriber<? super T> actual;

        final Iterable<? extends Flow.Publisher<? extends T>> others;

        Iterator<? extends Flow.Publisher<? extends T>> it;

        boolean hasValue;

        int wip;

        static final VarHandle WIP = VH.find(MethodHandles.lookup(), SwitchIfEmptyManySubscriber.class, "wip", int.class);

        SwitchIfEmptyManySubscriber(FolyamSubscriber<? super T> actual, Iterable<? extends Flow.Publisher<? extends T>> others) {
            this.actual = actual;
            this.others = others;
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

        void subscribeNext(FolyamPublisher<T> source) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class SwitchIfEmptyManyConditionalSubscriber<T> extends SubscriptionArbiter implements ConditionalSubscriber<T> {

        final ConditionalSubscriber<? super T> actual;

        final Iterable<? extends Flow.Publisher<? extends T>> others;

        Iterator<? extends Flow.Publisher<? extends T>> it;

        boolean hasValue;

        int wip;

        static final VarHandle WIP = VH.find(MethodHandles.lookup(), SwitchIfEmptyManyConditionalSubscriber.class, "wip", int.class);

        SwitchIfEmptyManyConditionalSubscriber(ConditionalSubscriber<? super T> actual, Iterable<? extends Flow.Publisher<? extends T>> others) {
            this.actual = actual;
            this.others = others;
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

        void subscribeNext(FolyamPublisher<T> source) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
