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
import java.lang.invoke.*;
import java.util.ArrayDeque;
import java.util.concurrent.Flow;

public final class FolyamTakeLast<T> extends Folyam<T> {

    final Folyam<T> source;

    final int n;

    public FolyamTakeLast(Folyam<T> source, int n) {
        this.source = source;
        this.n = n;
    }

    @Override
    protected void subscribeActual(FolyamSubscriber<? super T> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static abstract class AbstractTakeLast<T> implements FolyamSubscriber<T>, FusedSubscription<T> {

        final int n;

        final ArrayDeque<T> queue;

        Flow.Subscription upstream;

        boolean cancelled;

        static final VarHandle CANCELLED = VH.find(MethodHandles.lookup(), AbstractTakeLast.class, "cancelled", Boolean.TYPE);

        long requested;

        static final VarHandle REQUESTED = VH.find(MethodHandles.lookup(), AbstractTakeLast.class, "requested", Long.TYPE);

        boolean outputFused;

        AbstractTakeLast(int n) {
            this.queue = new ArrayDeque<>();
            this.n = n;
        }

        @Override
        public final void onSubscribe(Flow.Subscription subscription) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public final void onNext(T item) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public final void cancel() {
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

        abstract void onStart();
    }

    static final class TakeLastSubscriber<T> extends AbstractTakeLast<T> {

        final FolyamSubscriber<? super T> actual;

        TakeLastSubscriber(FolyamSubscriber<? super T> actual, int n) {
            super(n);
            this.actual = actual;
        }

        @Override
        void onStart() {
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

        @Override
        public void request(long n) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class TakeLastConditionalSubscriber<T> extends AbstractTakeLast<T> {

        final ConditionalSubscriber<? super T> actual;

        TakeLastConditionalSubscriber(ConditionalSubscriber<? super T> actual, int n) {
            super(n);
            this.actual = actual;
        }

        @Override
        void onStart() {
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

        @Override
        public void request(long n) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
