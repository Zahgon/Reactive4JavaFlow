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
import hu.akarnokd.reactive4javaflow.functionals.CheckedBiPredicate;
import hu.akarnokd.reactive4javaflow.fused.FusedQueue;
import hu.akarnokd.reactive4javaflow.impl.*;
import java.lang.invoke.*;
import java.util.concurrent.Flow;

public final class EsetlegSequenceEqual<T> extends Esetleg<Boolean> {

    final Flow.Publisher<? extends T> first;

    final Flow.Publisher<? extends T> second;

    final CheckedBiPredicate<? super T, ? super T> isEqual;

    final int prefetch;

    public EsetlegSequenceEqual(Flow.Publisher<? extends T> first, Flow.Publisher<? extends T> second, CheckedBiPredicate<? super T, ? super T> isEqual, int prefetch) {
        this.first = first;
        this.second = second;
        this.isEqual = isEqual;
        this.prefetch = prefetch;
    }

    @Override
    protected void subscribeActual(FolyamSubscriber<? super Boolean> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static final class SequenceEqualCoordinator<T> extends DeferredScalarSubscription<Boolean> implements QueuedFolyamSubscriberSupport<T> {

        final CheckedBiPredicate<? super T, ? super T> isEqual;

        final QueuedInnerFolyamSubscriber<T> sub1;

        final QueuedInnerFolyamSubscriber<T> sub2;

        int wip;

        static final VarHandle WIP = VH.find(MethodHandles.lookup(), SequenceEqualCoordinator.class, "wip", int.class);

        Throwable error;

        static final VarHandle ERROR = VH.find(MethodHandles.lookup(), SequenceEqualCoordinator.class, "error", Throwable.class);

        T value1;

        T value2;

        SequenceEqualCoordinator(FolyamSubscriber<? super Boolean> actual, CheckedBiPredicate<? super T, ? super T> isEqual, int prefetch1, int prefetch2) {
            super(actual);
            this.isEqual = isEqual;
            this.sub1 = new QueuedInnerFolyamSubscriber<>(this, 0, prefetch1);
            this.sub2 = new QueuedInnerFolyamSubscriber<>(this, 1, prefetch2);
        }

        void subscribe(Flow.Publisher<? extends T> s1, Flow.Publisher<? extends T> s2) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void innerError(QueuedInnerFolyamSubscriber<T> sender, int index, Throwable ex) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void drain() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void cancel() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void clear() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
