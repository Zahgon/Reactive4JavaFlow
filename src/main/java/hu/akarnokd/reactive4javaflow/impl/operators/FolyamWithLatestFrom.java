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
import hu.akarnokd.reactive4javaflow.functionals.CheckedBiFunction;
import hu.akarnokd.reactive4javaflow.fused.ConditionalSubscriber;
import hu.akarnokd.reactive4javaflow.impl.*;
import java.lang.invoke.*;
import java.util.Objects;
import java.util.concurrent.Flow;
import java.util.concurrent.atomic.AtomicReference;

public final class FolyamWithLatestFrom<T, U, R> extends Folyam<R> {

    final Folyam<T> source;

    final Flow.Publisher<U> other;

    final CheckedBiFunction<? super T, ? super U, ? extends R> combiner;

    public FolyamWithLatestFrom(Folyam<T> source, Flow.Publisher<U> other, CheckedBiFunction<? super T, ? super U, ? extends R> combiner) {
        this.source = source;
        this.other = other;
        this.combiner = combiner;
    }

    @Override
    protected void subscribeActual(FolyamSubscriber<? super R> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static abstract class AbstractWithLatestFrom<T, U, R> implements ConditionalSubscriber<T>, Flow.Subscription {

        final CheckedBiFunction<? super T, ? super U, ? extends R> combiner;

        final OtherSubscriber<U> other;

        Flow.Subscription upstream;

        static final VarHandle UPSTREAM = VH.find(MethodHandles.lookup(), AbstractWithLatestFrom.class, "upstream", Flow.Subscription.class);

        long requested;

        static final VarHandle REQUESTED = VH.find(MethodHandles.lookup(), AbstractWithLatestFrom.class, "requested", long.class);

        U latest;

        static final VarHandle LATEST = VH.find(MethodHandles.lookup(), AbstractWithLatestFrom.class, "latest", Object.class);

        int wip;

        static final VarHandle WIP = VH.find(MethodHandles.lookup(), AbstractWithLatestFrom.class, "wip", int.class);

        Throwable error;

        static final VarHandle ERROR = VH.find(MethodHandles.lookup(), AbstractWithLatestFrom.class, "error", Throwable.class);

        protected AbstractWithLatestFrom(CheckedBiFunction<? super T, ? super U, ? extends R> combiner) {
            this.combiner = combiner;
            this.other = new OtherSubscriber<>(this);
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

        final void innerNext(U u) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        abstract void innerError(Throwable ex);

        abstract void innerComplete();

        static final class OtherSubscriber<U> extends AtomicReference<Flow.Subscription> implements FolyamSubscriber<U> {

            final AbstractWithLatestFrom<?, U, ?> parent;

            OtherSubscriber(AbstractWithLatestFrom<?, U, ?> parent) {
                this.parent = parent;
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

    static final class WithLatestFromSubscriber<T, U, R> extends AbstractWithLatestFrom<T, U, R> {

        final FolyamSubscriber<? super R> actual;

        protected WithLatestFromSubscriber(FolyamSubscriber<? super R> actual, CheckedBiFunction<? super T, ? super U, ? extends R> combiner) {
            super(combiner);
            this.actual = actual;
        }

        @Override
        void innerError(Throwable ex) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        void innerComplete() {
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

    static final class WithLatestFromConditionalSubscriber<T, U, R> extends AbstractWithLatestFrom<T, U, R> {

        final ConditionalSubscriber<? super R> actual;

        protected WithLatestFromConditionalSubscriber(ConditionalSubscriber<? super R> actual, CheckedBiFunction<? super T, ? super U, ? extends R> combiner) {
            super(combiner);
            this.actual = actual;
        }

        @Override
        void innerError(Throwable ex) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        void innerComplete() {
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
