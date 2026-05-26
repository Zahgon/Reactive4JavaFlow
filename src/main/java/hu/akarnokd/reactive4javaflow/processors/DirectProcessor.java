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
package hu.akarnokd.reactive4javaflow.processors;

import hu.akarnokd.reactive4javaflow.*;
import hu.akarnokd.reactive4javaflow.impl.*;
import java.lang.invoke.*;
import java.util.Objects;
import java.util.concurrent.Flow;
import java.util.concurrent.atomic.AtomicLong;

public final class DirectProcessor<T> extends FolyamProcessor<T> {

    DirectSubscription<T>[] subscribers = EMPTY;

    static final VarHandle SUBSCRIBERS = VH.find(MethodHandles.lookup(), DirectProcessor.class, "subscribers", DirectSubscription[].class);

    static final DirectSubscription[] EMPTY = new DirectSubscription[0];

    static final DirectSubscription[] TERMINATED = new DirectSubscription[0];

    Throwable error;

    @Override
    public boolean hasThrowable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Throwable getThrowable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasComplete() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("unchecked")
    public boolean hasSubscribers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void subscribeActual(FolyamSubscriber<? super T> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void onSubscribe(Flow.Subscription subscription) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("unchecked")
    public void onNext(T item) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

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

    @SuppressWarnings("unchecked")
    boolean add(DirectSubscription<T> ds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    void remove(DirectSubscription<T> ds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static final class DirectSubscription<T> extends AtomicLong implements Flow.Subscription {

        final FolyamSubscriber<? super T> actual;

        final DirectProcessor<T> parent;

        long emitted;

        DirectSubscription(FolyamSubscriber<? super T> actual, DirectProcessor<T> parent) {
            this.actual = actual;
            this.parent = parent;
        }

        @Override
        public void request(long n) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void cancel() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void onNext(T item) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void onError(Throwable ex) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void onComplete() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
