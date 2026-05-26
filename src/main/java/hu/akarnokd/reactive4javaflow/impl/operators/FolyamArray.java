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
import java.util.concurrent.atomic.AtomicLong;

public final class FolyamArray<T> extends Folyam<T> {

    final T[] array;

    final int start;

    final int end;

    public FolyamArray(T[] array, int start, int end) {
        this.array = array;
        this.start = start;
        this.end = end;
    }

    @Override
    protected void subscribeActual(FolyamSubscriber<? super T> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static abstract class AbstractArraySubscription<T> extends AtomicLong implements FusedSubscription<T> {

        final T[] array;

        final int end;

        int index;

        volatile boolean cancelled;

        AbstractArraySubscription(T[] array, int start, int end) {
            this.array = array;
            this.index = start;
            this.end = end;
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

    static final class ArraySubscription<T> extends AbstractArraySubscription<T> {

        final FolyamSubscriber<? super T> actual;

        ArraySubscription(FolyamSubscriber<? super T> actual, T[] array, int start, int end) {
            super(array, start, end);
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

    static final class ArrayConditionalSubscription<T> extends AbstractArraySubscription<T> {

        final ConditionalSubscriber<? super T> actual;

        ArrayConditionalSubscription(ConditionalSubscriber<? super T> actual, T[] array, int start, int end) {
            super(array, start, end);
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
