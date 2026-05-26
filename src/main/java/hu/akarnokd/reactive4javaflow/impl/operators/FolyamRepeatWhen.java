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
import hu.akarnokd.reactive4javaflow.processors.*;
import java.lang.invoke.*;
import java.util.Objects;
import java.util.concurrent.Flow;

public final class FolyamRepeatWhen<T> extends Folyam<T> {

    final FolyamPublisher<T> source;

    final CheckedFunction<? super Folyam<Object>, ? extends Flow.Publisher<?>> handler;

    public FolyamRepeatWhen(FolyamPublisher<T> source, CheckedFunction<? super Folyam<Object>, ? extends Flow.Publisher<?>> handler) {
        this.source = source;
        this.handler = handler;
    }

    @Override
    protected void subscribeActual(FolyamSubscriber<? super T> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static abstract class AbstractRepeatWhen<T> extends SubscriptionArbiter implements FolyamSubscriber<T> {

        static final Object NEXT = new Object();

        final FolyamPublisher<T> source;

        final FolyamSubscriber<Object> signaller;

        final HandlerSubscriber responder;

        int wipEmission;

        static final VarHandle WIP_EMISSION = VH.find(MethodHandles.lookup(), AbstractRepeatWhen.class, "wipEmission", int.class);

        Throwable error;

        static final VarHandle ERROR = VH.find(MethodHandles.lookup(), AbstractRepeatWhen.class, "error", Throwable.class);

        int wipAgain;

        static final VarHandle WIP_AGAIN = VH.find(MethodHandles.lookup(), AbstractRepeatWhen.class, "wipAgain", int.class);

        long produced;

        AbstractRepeatWhen(FolyamPublisher<T> source, FolyamSubscriber<Object> signaller) {
            this.source = source;
            this.responder = new HandlerSubscriber(this);
            this.signaller = signaller;
        }

        @Override
        public final void onSubscribe(Flow.Subscription subscription) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public final void onComplete() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public final void cancel() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        final void next() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        abstract void error(Throwable ex);

        abstract void complete();
    }

    static final class RepeatWhenSubscriber<T> extends AbstractRepeatWhen<T> {

        final FolyamSubscriber<? super T> actual;

        RepeatWhenSubscriber(FolyamSubscriber<? super T> actual, FolyamPublisher<T> source, FolyamSubscriber<Object> signaller) {
            super(source, signaller);
            this.actual = actual;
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
        void complete() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        void error(Throwable ex) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class RepeatWhenConditionalSubscriber<T> extends AbstractRepeatWhen<T> implements ConditionalSubscriber<T> {

        final ConditionalSubscriber<? super T> actual;

        RepeatWhenConditionalSubscriber(ConditionalSubscriber<? super T> actual, FolyamPublisher<T> source, FolyamSubscriber<Object> signaller) {
            super(source, signaller);
            this.actual = actual;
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
        void complete() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        void error(Throwable ex) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class HandlerSubscriber implements FolyamSubscriber<Object>, Flow.Subscription {

        final AbstractRepeatWhen<?> parent;

        Flow.Subscription upstream;

        static final VarHandle UPSTREAM = VH.find(MethodHandles.lookup(), HandlerSubscriber.class, "upstream", Flow.Subscription.class);

        long requested;

        static final VarHandle REQUESTED = VH.find(MethodHandles.lookup(), HandlerSubscriber.class, "requested", long.class);

        HandlerSubscriber(AbstractRepeatWhen<?> parent) {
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

        @Override
        public void request(long n) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void cancel() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
