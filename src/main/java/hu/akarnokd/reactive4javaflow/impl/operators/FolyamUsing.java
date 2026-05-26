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
import hu.akarnokd.reactive4javaflow.impl.*;
import java.lang.invoke.*;
import java.util.Objects;
import java.util.concurrent.*;

public final class FolyamUsing<T, R> extends Folyam<T> {

    final Callable<R> resourceSupplier;

    final CheckedFunction<? super R, ? extends Flow.Publisher<? extends T>> flowSupplier;

    final CheckedConsumer<? super R> resourceCleanup;

    final boolean eager;

    public FolyamUsing(Callable<R> resourceSupplier, CheckedFunction<? super R, ? extends Flow.Publisher<? extends T>> flowSupplier, CheckedConsumer<? super R> resourceCleanup, boolean eager) {
        this.resourceSupplier = resourceSupplier;
        this.flowSupplier = flowSupplier;
        this.resourceCleanup = resourceCleanup;
        this.eager = eager;
    }

    @Override
    protected void subscribeActual(FolyamSubscriber<? super T> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static abstract class AbstractUsingSubscriber<T, R> implements FusedSubscription<T> {

        final R res;

        final CheckedConsumer<? super R> resourceCleanup;

        final boolean eager;

        Flow.Subscription upstream;

        FusedSubscription<T> qs;

        int fusionMode;

        boolean once;

        static final VarHandle ONCE = VH.find(MethodHandles.lookup(), AbstractUsingSubscriber.class, "once", Boolean.TYPE);

        protected AbstractUsingSubscriber(R res, CheckedConsumer<? super R> resourceCleanup, boolean eager) {
            this.res = res;
            this.resourceCleanup = resourceCleanup;
            this.eager = eager;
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

        @SuppressWarnings("unchecked")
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

        abstract void onSubscribe();

        final void cleanup() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class UsingSubscriber<T, R> extends AbstractUsingSubscriber<T, R> implements FolyamSubscriber<T> {

        final FolyamSubscriber<? super T> actual;

        UsingSubscriber(FolyamSubscriber<? super T> actual, R res, CheckedConsumer<? super R> resourceCleanup, boolean eager) {
            super(res, resourceCleanup, eager);
            this.actual = actual;
        }

        @Override
        void onSubscribe() {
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

    static final class UsingConditionalSubscriber<T, R> extends AbstractUsingSubscriber<T, R> implements ConditionalSubscriber<T> {

        final ConditionalSubscriber<? super T> actual;

        UsingConditionalSubscriber(ConditionalSubscriber<? super T> actual, R res, CheckedConsumer<? super R> resourceCleanup, boolean eager) {
            super(res, resourceCleanup, eager);
            this.actual = actual;
        }

        @Override
        void onSubscribe() {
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
