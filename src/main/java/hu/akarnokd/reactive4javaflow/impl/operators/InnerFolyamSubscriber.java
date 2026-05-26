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

import hu.akarnokd.reactive4javaflow.FolyamSubscriber;
import hu.akarnokd.reactive4javaflow.functionals.AutoDisposable;
import hu.akarnokd.reactive4javaflow.fused.*;
import hu.akarnokd.reactive4javaflow.impl.*;
import hu.akarnokd.reactive4javaflow.impl.util.*;
import java.lang.invoke.*;
import java.util.concurrent.Flow;
import java.util.concurrent.atomic.AtomicReference;

public final class InnerFolyamSubscriber<T> extends AtomicReference<Flow.Subscription> implements FolyamSubscriber<T>, AutoDisposable {

    final InnerFolyamSubscriberSupport<T> parent;

    public final int prefetch;

    public FusedQueue<T> queue;

    static final VarHandle QUEUE = VH.find(MethodHandles.lookup(), InnerFolyamSubscriber.class, "queue", FusedQueue.class);

    boolean done;

    static final VarHandle DONE = VH.find(MethodHandles.lookup(), InnerFolyamSubscriber.class, "done", Boolean.TYPE);

    boolean allowRequest;

    int consumed;

    public InnerFolyamSubscriber(InnerFolyamSubscriberSupport<T> parent, int prefetch) {
        this.parent = parent;
        this.prefetch = prefetch;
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

    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void produced(int n, int limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public FusedQueue<T> getOrCreateQueue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public FusedQueue<T> createQueue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public FusedQueue<T> getQueue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public FusedQueue<T> getQueuePlain() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isDone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
