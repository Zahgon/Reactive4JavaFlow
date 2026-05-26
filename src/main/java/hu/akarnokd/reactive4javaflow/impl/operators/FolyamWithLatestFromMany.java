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
import hu.akarnokd.reactive4javaflow.functionals.CheckedFunction;
import hu.akarnokd.reactive4javaflow.fused.ConditionalSubscriber;
import hu.akarnokd.reactive4javaflow.impl.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.Flow;
import java.util.concurrent.atomic.AtomicReference;

public final class FolyamWithLatestFromMany<T, U, R> extends Folyam<R> {

    final Folyam<T> source;

    final Iterable<? extends Flow.Publisher<? extends U>> other;

    final CheckedFunction<? super Object[], ? extends R> combiner;

    public FolyamWithLatestFromMany(Folyam<T> source, Iterable<? extends Flow.Publisher<? extends U>> other, CheckedFunction<? super Object[], ? extends R> combiner) {
        this.source = source;
        this.other = other;
        this.combiner = combiner;
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void subscribeActual(FolyamSubscriber<? super R> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static abstract class AbstractWithLatestFromMany<T, U, R> implements ConditionalSubscriber<T>, Flow.Subscription {

        final CheckedFunction<? super Object[], ? extends R> combiner;

        final OtherSubscriber<U>[] other;

        final int n;

        int active;

        static final VarHandle ACTIVE = VH.find(MethodHandles.lookup(), AbstractWithLatestFromMany.class, "active", int.class);

        Flow.Subscription upstream;

        static final VarHandle UPSTREAM = VH.find(MethodHandles.lookup(), AbstractWithLatestFromMany.class, "upstream", Flow.Subscription.class);

        long requested;

        static final VarHandle REQUESTED = VH.find(MethodHandles.lookup(), AbstractWithLatestFromMany.class, "requested", long.class);

        Object[] latest;

        static final VarHandle LATEST = MethodHandles.arrayElementVarHandle(Object[].class);

        int wip;

        static final VarHandle WIP = VH.find(MethodHandles.lookup(), AbstractWithLatestFromMany.class, "wip", int.class);

        Throwable error;

        static final VarHandle ERROR = VH.find(MethodHandles.lookup(), AbstractWithLatestFromMany.class, "error", Throwable.class);

        protected AbstractWithLatestFromMany(CheckedFunction<? super Object[], ? extends R> combiner, int n) {
            this.combiner = combiner;
            other = new OtherSubscriber[n];
            for (int i = 0; i < n; i++) {
                other[i] = new OtherSubscriber<>(this, i);
            }
            latest = new Object[n];
            this.n = n;
        }

        void subscribe(Flow.Publisher<? extends U>[] sources, int n) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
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

        final void cancelAll() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        final void innerNext(int index, U u) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        abstract void innerError(int index, Throwable ex);

        abstract void innerComplete(int index);

        final void cancelExcept(int index) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void makeActive() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        static final class OtherSubscriber<U> extends AtomicReference<Flow.Subscription> implements FolyamSubscriber<U> {

            final AbstractWithLatestFromMany<?, U, ?> parent;

            final int index;

            boolean once;

            OtherSubscriber(AbstractWithLatestFromMany<?, U, ?> parent, int index) {
                this.parent = parent;
                this.index = index;
            }

            @Override
            public void onSubscribe(Flow.Subscription subscription) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public void onNext(U item) {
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

    static final class WithLatestFromManySubscriber<T, U, R> extends AbstractWithLatestFromMany<T, U, R> {

        final FolyamSubscriber<? super R> actual;

        protected WithLatestFromManySubscriber(FolyamSubscriber<? super R> actual, CheckedFunction<? super Object[], ? extends R> combiner, int n) {
            super(combiner, n);
            this.actual = actual;
        }

        @Override
        void innerError(int index, Throwable ex) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        void innerComplete(int index) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean tryOnNext(T item) {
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

    static final class WithLatestFromManyConditionalSubscriber<T, U, R> extends AbstractWithLatestFromMany<T, U, R> {

        final ConditionalSubscriber<? super R> actual;

        protected WithLatestFromManyConditionalSubscriber(ConditionalSubscriber<? super R> actual, CheckedFunction<? super Object[], ? extends R> combiner, int n) {
            super(combiner, n);
            this.actual = actual;
        }

        @Override
        void innerError(int index, Throwable ex) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        void innerComplete(int index) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean tryOnNext(T item) {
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
