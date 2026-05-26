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
import hu.akarnokd.reactive4javaflow.impl.*;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

public final class FolyamIterable<T> extends Folyam<T> {

    final Iterable<? extends T> source;

    public FolyamIterable(Iterable<? extends T> source) {
        this.source = source;
    }

    @Override
    protected void subscribeActual(FolyamSubscriber<? super T> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static abstract class AbstractIteratorSubscription<T> extends AtomicLong implements FusedSubscription<T> {

        Iterator<? extends T> iterator;

        boolean checkNext;

        volatile boolean cancelled;

        protected AbstractIteratorSubscription(Iterator<? extends T> iterator) {
            this.iterator = iterator;
        }

        @Override
        public final void cancel() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public final void request(long n) {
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

        abstract void fastPath();

        abstract void slowPath(long n);
    }

    static final class IteratorSubscription<T> extends AbstractIteratorSubscription<T> {

        final FolyamSubscriber<? super T> actual;

        IteratorSubscription(FolyamSubscriber<? super T> actual, Iterator<? extends T> iterator) {
            super(iterator);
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

    static final class IteratorConditionalSubscription<T> extends AbstractIteratorSubscription<T> {

        final ConditionalSubscriber<? super T> actual;

        IteratorConditionalSubscription(ConditionalSubscriber<? super T> actual, Iterator<? extends T> iterator) {
            super(iterator);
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
