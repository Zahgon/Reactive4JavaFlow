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
import hu.akarnokd.reactive4javaflow.impl.VH;
import java.lang.invoke.*;
import java.util.concurrent.Flow;

public final class FolyamOnTerminateDetach<T> extends Folyam<T> {

    final Folyam<T> source;

    public FolyamOnTerminateDetach(Folyam<T> source) {
        this.source = source;
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void subscribeActual(FolyamSubscriber<? super T> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static abstract class AbstractOnTerminateDetach<T> implements FusedSubscription<T> {

        Flow.Subscription upstream;

        static final VarHandle UPSTREAM = VH.find(MethodHandles.lookup(), AbstractOnTerminateDetach.class, "upstream", Flow.Subscription.class);

        FusedSubscription<T> qs;

        static final VarHandle QS = VH.find(MethodHandles.lookup(), AbstractOnTerminateDetach.class, "qs", FusedSubscription.class);

        int sourceFused;

        @Override
        @SuppressWarnings("unchecked")
        public final int requestFusion(int mode) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        @SuppressWarnings("unchecked")
        public final T poll() throws Throwable {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        @SuppressWarnings("unchecked")
        public final boolean isEmpty() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        @SuppressWarnings("unchecked")
        public final void clear() {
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

        @SuppressWarnings("unchecked")
        public final void onSubscribe(Flow.Subscription subscription) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        abstract void cleanup();

        abstract void onStart();
    }

    static final class OnTerminateDetachSubscriber<T> extends AbstractOnTerminateDetach<T> implements FolyamSubscriber<T> {

        FolyamSubscriber<? super T> actual;

        static final VarHandle ACTUAL = VH.find(MethodHandles.lookup(), OnTerminateDetachSubscriber.class, "actual", FolyamSubscriber.class);

        OnTerminateDetachSubscriber(FolyamSubscriber<? super T> actual) {
            ACTUAL.setRelease(this, actual);
        }

        @Override
        void onStart() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        @SuppressWarnings("unchecked")
        public void onNext(T item) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        @SuppressWarnings("unchecked")
        public void onError(Throwable throwable) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        @SuppressWarnings("unchecked")
        public void onComplete() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        void cleanup() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class OnTerminateDetachConditionalSubscriber<T> extends AbstractOnTerminateDetach<T> implements ConditionalSubscriber<T> {

        ConditionalSubscriber<? super T> actual;

        static final VarHandle ACTUAL = VH.find(MethodHandles.lookup(), OnTerminateDetachConditionalSubscriber.class, "actual", ConditionalSubscriber.class);

        OnTerminateDetachConditionalSubscriber(ConditionalSubscriber<? super T> actual) {
            ACTUAL.setRelease(this, actual);
        }

        @Override
        void onStart() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        @SuppressWarnings("unchecked")
        public void onNext(T item) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        @SuppressWarnings("unchecked")
        public boolean tryOnNext(T item) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        @SuppressWarnings("unchecked")
        public void onError(Throwable throwable) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        @SuppressWarnings("unchecked")
        public void onComplete() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        void cleanup() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
