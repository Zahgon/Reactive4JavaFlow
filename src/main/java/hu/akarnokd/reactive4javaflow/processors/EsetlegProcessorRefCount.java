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

import hu.akarnokd.reactive4javaflow.FolyamSubscriber;
import hu.akarnokd.reactive4javaflow.impl.*;
import java.lang.invoke.*;
import java.util.concurrent.Flow;

final class EsetlegProcessorRefCount<T> extends EsetlegProcessor<T> implements RefCountAddRemoveSupport<T> {

    final EsetlegProcessor<T> actual;

    RefCountSubscriber<T>[] subscribers;

    static final VarHandle SUBSCRIBERS = VH.find(MethodHandles.lookup(), EsetlegProcessorRefCount.class, "subscribers", RefCountSubscriber[].class);

    static final RefCountSubscriber[] EMPTY = new RefCountSubscriber[0];

    static final RefCountSubscriber[] TERMINATED = new RefCountSubscriber[0];

    Flow.Subscription upstream;

    static final VarHandle UPSTREAM = VH.find(MethodHandles.lookup(), EsetlegProcessorRefCount.class, "upstream", Flow.Subscription.class);

    public EsetlegProcessorRefCount(EsetlegProcessor<T> actual) {
        this.actual = actual;
        SUBSCRIBERS.setRelease(this, EMPTY);
    }

    @Override
    protected void subscribeActual(FolyamSubscriber<? super T> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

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

    @Override
    public void onSubscribe(Flow.Subscription subscription) {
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

    @Override
    @SuppressWarnings("unchecked")
    public boolean add(RefCountSubscriber<T> ps) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("unchecked")
    public void remove(RefCountSubscriber<T> ps) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
