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
import java.util.Arrays;
import java.util.concurrent.Flow;
import java.util.concurrent.atomic.AtomicInteger;

public final class FolyamAmbArray<T> extends Folyam<T> {

    final Flow.Publisher<? extends T>[] sources;

    public FolyamAmbArray(Flow.Publisher<? extends T>[] sources) {
        this.sources = sources;
    }

    @Override
    protected void subscribeActual(FolyamSubscriber<? super T> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Folyam<T> ambWith(Folyam<T> source, Flow.Publisher<? extends T> other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static abstract class AbstractInnerSubscriber implements Flow.Subscription {

        final int index;

        Flow.Subscription upstream;

        static final VarHandle UPSTREAM = VH.find(MethodHandles.lookup(), AbstractInnerSubscriber.class, "upstream", Flow.Subscription.class);

        long requested;

        static final VarHandle REQUESTED = VH.find(MethodHandles.lookup(), AbstractInnerSubscriber.class, "requested", Long.TYPE);

        boolean won;

        protected AbstractInnerSubscriber(int index) {
            this.index = index;
        }

        public final void onSubscribe(Flow.Subscription subscription) {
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
    }

    static final class AmbCoordinator<T> extends AtomicInteger implements Flow.Subscription {

        final AmbInnerSubscriber<T>[] subscribers;

        public AmbCoordinator(FolyamSubscriber<? super T> actual, int n) {
            AmbInnerSubscriber<T>[] subs = new AmbInnerSubscriber[n];
            for (int i = 0; i < n; i++) {
                subs[i] = new AmbInnerSubscriber<>(actual, this, i);
            }
            subscribers = subs;
            setRelease(-1);
        }

        public void subscribe(Flow.Publisher<? extends T>[] sources, int n) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void request(long n) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void cancel() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        boolean tryWin(int index) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        static final class AmbInnerSubscriber<T> extends AbstractInnerSubscriber implements FolyamSubscriber<T> {

            final FolyamSubscriber<? super T> actual;

            final AmbCoordinator<T> parent;

            AmbInnerSubscriber(FolyamSubscriber<? super T> actual, AmbCoordinator<T> parent, int index) {
                super(index);
                this.actual = actual;
                this.parent = parent;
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

    static final class AmbConditionalCoordinator<T> extends AtomicInteger implements Flow.Subscription {

        final AmbInnerConditionalSubscriber<T>[] subscribers;

        public AmbConditionalCoordinator(ConditionalSubscriber<? super T> actual, int n) {
            AmbInnerConditionalSubscriber<T>[] subs = new AmbInnerConditionalSubscriber[n];
            for (int i = 0; i < n; i++) {
                subs[i] = new AmbInnerConditionalSubscriber<>(actual, this, i);
            }
            subscribers = subs;
            setRelease(-1);
        }

        public void subscribe(Flow.Publisher<? extends T>[] sources, int n) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void request(long n) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void cancel() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        boolean tryWin(int index) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        static final class AmbInnerConditionalSubscriber<T> extends AbstractInnerSubscriber implements ConditionalSubscriber<T> {

            final ConditionalSubscriber<? super T> actual;

            final AmbConditionalCoordinator<T> parent;

            AmbInnerConditionalSubscriber(ConditionalSubscriber<? super T> actual, AmbConditionalCoordinator<T> parent, int index) {
                super(index);
                this.actual = actual;
                this.parent = parent;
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
        }
    }
}
