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
package hu.akarnokd.reactive4javaflow.impl.consumers;

import hu.akarnokd.reactive4javaflow.*;
import hu.akarnokd.reactive4javaflow.functionals.*;
import hu.akarnokd.reactive4javaflow.fused.*;
import hu.akarnokd.reactive4javaflow.impl.*;
import hu.akarnokd.reactive4javaflow.impl.util.SpscArrayQueue;
import java.lang.invoke.*;
import java.util.concurrent.Flow;
import java.util.concurrent.locks.*;

public final class BlockingLambdaConsumer<T> extends ReentrantLock implements FolyamSubscriber<T>, AutoDisposable {

    final CheckedConsumer<? super T> onNext;

    final CheckedConsumer<? super Throwable> onError;

    final CheckedRunnable onComplete;

    final int prefetch;

    final Condition condition;

    FusedQueue<T> queue;

    static final VarHandle QUEUE = VH.find(MethodHandles.lookup(), BlockingLambdaConsumer.class, "queue", FusedQueue.class);

    boolean done;

    static final VarHandle DONE = VH.find(MethodHandles.lookup(), BlockingLambdaConsumer.class, "done", Boolean.TYPE);

    Throwable error;

    Flow.Subscription upstream;

    static final VarHandle UPSTREAM = VH.find(MethodHandles.lookup(), BlockingLambdaConsumer.class, "upstream", Flow.Subscription.class);

    long wip;

    static final VarHandle WIP = VH.find(MethodHandles.lookup(), BlockingLambdaConsumer.class, "wip", Long.TYPE);

    int sourceFused;

    public BlockingLambdaConsumer(CheckedConsumer<? super T> onNext, CheckedConsumer<? super Throwable> onError, CheckedRunnable onComplete, int prefetch) {
        this.onNext = onNext;
        this.onError = onError;
        this.onComplete = onComplete;
        this.prefetch = prefetch;
        this.condition = newCondition();
        this.queue = new SpscArrayQueue<>(prefetch);
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void onSubscribe(Flow.Subscription subscription) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void signal() {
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

    void error(Throwable ex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void run() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
