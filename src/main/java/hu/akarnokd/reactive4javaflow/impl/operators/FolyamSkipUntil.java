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
import java.util.concurrent.Flow;
import java.util.concurrent.atomic.AtomicReference;

public final class FolyamSkipUntil<T> extends Folyam<T> {

    final Folyam<T> source;

    final Flow.Publisher<?> other;

    public FolyamSkipUntil(Folyam<T> source, Flow.Publisher<?> other) {
        this.source = source;
        this.other = other;
    }

    @Override
    protected void subscribeActual(FolyamSubscriber<? super T> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static abstract class AbstractSkipUntil<T> implements Flow.Subscription, ConditionalSubscriber<T> {

        final SkipUntilOtherSubscriber other;

        int wip;

        static final VarHandle WIP = VH.find(MethodHandles.lookup(), AbstractSkipUntil.class, "wip", int.class);

        Flow.Subscription upstream;

        static final VarHandle UPSTREAM = VH.find(MethodHandles.lookup(), AbstractSkipUntil.class, "upstream", Flow.Subscription.class);

        long requested;

        static final VarHandle REQUESTED = VH.find(MethodHandles.lookup(), AbstractSkipUntil.class, "requested", long.class);

        Throwable error;

        static final VarHandle ERROR = VH.find(MethodHandles.lookup(), AbstractSkipUntil.class, "error", Throwable.class);

        volatile boolean gate;

        protected AbstractSkipUntil() {
            other = new SkipUntilOtherSubscriber(this);
        }

        @Override
        public final void cancel() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public final void request(long n) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public final void onSubscribe(Flow.Subscription subscription) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        abstract void otherError(Throwable ex);
    }

    static final class SkipUntilSubscriber<T> extends AbstractSkipUntil<T> {

        final FolyamSubscriber<? super T> actual;

        SkipUntilSubscriber(FolyamSubscriber<? super T> actual) {
            super();
            this.actual = actual;
        }

        @Override
        public boolean tryOnNext(T item) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        void otherError(Throwable ex) {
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

    static final class SkipUntilConditionalSubscriber<T> extends AbstractSkipUntil<T> {

        final ConditionalSubscriber<? super T> actual;

        SkipUntilConditionalSubscriber(ConditionalSubscriber<? super T> actual) {
            super();
            this.actual = actual;
        }

        @Override
        public boolean tryOnNext(T item) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        void otherError(Throwable ex) {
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

    static final class SkipUntilOtherSubscriber extends AtomicReference<Flow.Subscription> implements FolyamSubscriber<Object> {

        final AbstractSkipUntil parent;

        SkipUntilOtherSubscriber(AbstractSkipUntil parent) {
            this.parent = parent;
        }

        @Override
        public void onSubscribe(Flow.Subscription subscription) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void onNext(Object item) {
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
