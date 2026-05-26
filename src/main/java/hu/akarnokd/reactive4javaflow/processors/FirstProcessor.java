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

public final class FirstProcessor<T> extends EsetlegProcessor<T> {

    FirstProcessorSubscription<T>[] subscribers = EMPTY;

    static final VarHandle SUBSCRIBERS = VH.find(MethodHandles.lookup(), FirstProcessor.class, "subscribers", FirstProcessorSubscription[].class);

    Flow.Subscription upstream;

    static final VarHandle UPSTREAM = VH.find(MethodHandles.lookup(), FirstProcessor.class, "upstream", Flow.Subscription.class);

    boolean once;

    static final VarHandle ONCE = VH.find(MethodHandles.lookup(), FirstProcessor.class, "once", boolean.class);

    T value;

    Throwable error;

    static final FirstProcessorSubscription[] EMPTY = new FirstProcessorSubscription[0];

    static final FirstProcessorSubscription[] TERMINATED = new FirstProcessorSubscription[0];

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
    public boolean hasSubscribers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T getValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    boolean add(FirstProcessorSubscription<T> ps) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    void remove(FirstProcessorSubscription<T> ps) {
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
    public void onNext(T item) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("unchecked")
    public void onError(Throwable throwable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    @Override
    public void onComplete() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static final class FirstProcessorSubscription<T> extends DeferredScalarSubscription<T> {

        final FirstProcessor<T> parent;

        public FirstProcessorSubscription(FolyamSubscriber<? super T> actual, FirstProcessor<T> parent) {
            super(actual);
            this.parent = parent;
        }

        @Override
        public void cancel() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
