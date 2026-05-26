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
import hu.akarnokd.reactive4javaflow.fused.*;
import hu.akarnokd.reactive4javaflow.impl.SubscriptionHelper;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicLong;

public final class FolyamRepeatCallable<T> extends Folyam<T> {

    final Callable<? extends T> item;

    public FolyamRepeatCallable(Callable<? extends T> item) {
        this.item = item;
    }

    @Override
    protected void subscribeActual(FolyamSubscriber<? super T> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static abstract class AbstractRepeatCallableSubscription<T> extends AtomicLong implements FusedSubscription<T> {

        Callable<? extends T> item;

        volatile boolean cancelled;

        AbstractRepeatCallableSubscription(Callable<? extends T> item) {
            this.item = item;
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
        public void cancel() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        abstract void fastPath();

        abstract void slowPath(long n);
    }

    static final class RepeatCallableSubscription<T> extends AbstractRepeatCallableSubscription<T> {

        final FolyamSubscriber<? super T> actual;

        RepeatCallableSubscription(FolyamSubscriber<? super T> actual, Callable<? extends T> item) {
            super(item);
            this.actual = actual;
        }

        @Override
        void fastPath() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        void slowPath(long n) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class RepeatCallableConditionalSubscription<T> extends AbstractRepeatCallableSubscription<T> {

        final ConditionalSubscriber<? super T> actual;

        RepeatCallableConditionalSubscription(ConditionalSubscriber<? super T> actual, Callable<? extends T> item) {
            super(item);
            this.actual = actual;
        }

        @Override
        void fastPath() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        void slowPath(long n) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
