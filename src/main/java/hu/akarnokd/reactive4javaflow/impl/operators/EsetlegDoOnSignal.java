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
import hu.akarnokd.reactive4javaflow.errors.CompositeThrowable;
import hu.akarnokd.reactive4javaflow.functionals.*;
import hu.akarnokd.reactive4javaflow.fused.*;
import hu.akarnokd.reactive4javaflow.impl.EmptySubscription;
import java.util.concurrent.Flow;

public final class EsetlegDoOnSignal<T> extends Esetleg<T> {

    final Esetleg<T> source;

    final CheckedConsumer<? super Flow.Subscription> onSubscribe;

    final CheckedConsumer<? super T> onNext;

    final CheckedConsumer<? super T> onAfterNext;

    final CheckedConsumer<? super Throwable> onError;

    final CheckedRunnable onComplete;

    final CheckedConsumer<? super Long> onRequest;

    final CheckedRunnable onCancel;

    public EsetlegDoOnSignal(Esetleg<T> source, CheckedConsumer<? super Flow.Subscription> onSubscribe, CheckedConsumer<? super T> onNext, CheckedConsumer<? super T> onAfterNext, CheckedConsumer<? super Throwable> onError, CheckedRunnable onComplete, CheckedConsumer<? super Long> onRequest, CheckedRunnable onCancel) {
        this.source = source;
        this.onSubscribe = onSubscribe;
        this.onNext = onNext;
        this.onAfterNext = onAfterNext;
        this.onError = onError;
        this.onComplete = onComplete;
        this.onRequest = onRequest;
        this.onCancel = onCancel;
    }

    @Override
    protected void subscribeActual(FolyamSubscriber<? super T> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Esetleg<T> withOnSubscribe(Esetleg<T> source, CheckedConsumer<? super Flow.Subscription> onSubscribe) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Esetleg<T> withOnNext(Esetleg<T> source, CheckedConsumer<? super T> onNext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Esetleg<T> withOnAfterNext(Esetleg<T> source, CheckedConsumer<? super T> onAfterNext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Esetleg<T> withOnError(Esetleg<T> source, CheckedConsumer<? super Throwable> onError) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Esetleg<T> withOnComplete(Esetleg<T> source, CheckedRunnable onComplete) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Esetleg<T> withOnRequest(Esetleg<T> source, CheckedConsumer<? super Long> onRequest) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Esetleg<T> withOnCancel(Esetleg<T> source, CheckedRunnable onCancel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static abstract class AbstractDoOnSignal<T> implements FusedSubscription<T> {

        final CheckedConsumer<? super Flow.Subscription> onSubscribe;

        final CheckedConsumer<? super T> onNext;

        final CheckedConsumer<? super T> onAfterNext;

        final CheckedConsumer<? super Throwable> onError;

        final CheckedRunnable onComplete;

        final CheckedConsumer<? super Long> onRequest;

        final CheckedRunnable onCancel;

        Flow.Subscription upstream;

        FusedSubscription<T> qs;

        int sourceFused;

        boolean done;

        protected AbstractDoOnSignal(CheckedConsumer<? super Flow.Subscription> onSubscribe, CheckedConsumer<? super T> onNext, CheckedConsumer<? super T> onAfterNext, CheckedConsumer<? super Throwable> onError, CheckedRunnable onComplete, CheckedConsumer<? super Long> onRequest, CheckedRunnable onCancel) {
            this.onSubscribe = onSubscribe != null ? onSubscribe : e -> {
            };
            this.onNext = onNext != null ? onNext : e -> {
            };
            this.onAfterNext = onAfterNext != null ? onAfterNext : e -> {
            };
            this.onError = onError != null ? onError : e -> {
            };
            this.onComplete = onComplete != null ? onComplete : () -> {
            };
            this.onRequest = onRequest != null ? onRequest : e -> {
            };
            this.onCancel = onCancel != null ? onCancel : () -> {
            };
        }

        public final void onSubscribe(Flow.Subscription subscription) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        abstract void onStart();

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
        public final void cancel() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public final void request(long n) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class DoOnSignalSubscriber<T> extends AbstractDoOnSignal<T> implements FolyamSubscriber<T> {

        final FolyamSubscriber<? super T> actual;

        protected DoOnSignalSubscriber(FolyamSubscriber<? super T> actual, CheckedConsumer<? super Flow.Subscription> onSubscribe, CheckedConsumer<? super T> onNext, CheckedConsumer<? super T> onAfterNext, CheckedConsumer<? super Throwable> onError, CheckedRunnable onComplete, CheckedConsumer<? super Long> onRequest, CheckedRunnable onCancel) {
            super(onSubscribe, onNext, onAfterNext, onError, onComplete, onRequest, onCancel);
            this.actual = actual;
        }

        @Override
        void onStart() {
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

    static final class DoOnSignalConditionalSubscriber<T> extends AbstractDoOnSignal<T> implements ConditionalSubscriber<T> {

        final ConditionalSubscriber<? super T> actual;

        protected DoOnSignalConditionalSubscriber(ConditionalSubscriber<? super T> actual, CheckedConsumer<? super Flow.Subscription> onSubscribe, CheckedConsumer<? super T> onNext, CheckedConsumer<? super T> onAfterNext, CheckedConsumer<? super Throwable> onError, CheckedRunnable onComplete, CheckedConsumer<? super Long> onRequest, CheckedRunnable onCancel) {
            super(onSubscribe, onNext, onAfterNext, onError, onComplete, onRequest, onCancel);
            this.actual = actual;
        }

        @Override
        void onStart() {
            throw new UnsupportedOperationException("STUB: not implemented");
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
