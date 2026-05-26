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
import hu.akarnokd.reactive4javaflow.fused.FusedSubscription;
import hu.akarnokd.reactive4javaflow.impl.*;
import hu.akarnokd.reactive4javaflow.impl.util.SpscLinkedArrayQueue;
import java.lang.invoke.*;
import java.util.Objects;
import java.util.concurrent.Flow;

public final class SolocastProcessor<T> extends FolyamProcessor<T> {

    final SpscLinkedArrayQueue<T> queue;

    long requested;

    static final VarHandle REQUESTED = VH.find(MethodHandles.lookup(), SolocastProcessor.class, "requested", Long.TYPE);

    int wip;

    static final VarHandle WIP = VH.find(MethodHandles.lookup(), SolocastProcessor.class, "wip", Integer.TYPE);

    boolean done;

    static final VarHandle DONE = VH.find(MethodHandles.lookup(), SolocastProcessor.class, "done", Boolean.TYPE);

    Throwable error;

    FolyamSubscriber<? super T> actual;

    static final VarHandle ACTUAL = VH.find(MethodHandles.lookup(), SolocastProcessor.class, "actual", FolyamSubscriber.class);

    boolean once;

    static final VarHandle ONCE = VH.find(MethodHandles.lookup(), SolocastProcessor.class, "once", Boolean.TYPE);

    boolean cancelled;

    static final VarHandle CANCELLED = VH.find(MethodHandles.lookup(), SolocastProcessor.class, "cancelled", Boolean.TYPE);

    Runnable onTerminate;

    static final VarHandle ON_TERMINATE = VH.find(MethodHandles.lookup(), SolocastProcessor.class, "onTerminate", Runnable.class);

    boolean outputFused;

    long emitted;

    public SolocastProcessor() {
        this(FolyamPlugins.defaultBufferSize());
    }

    public SolocastProcessor(int capacityHint) {
        this.queue = new SpscLinkedArrayQueue<>(capacityHint);
    }

    public SolocastProcessor(int capacityHint, Runnable onTerminate) {
        this(capacityHint);
        ON_TERMINATE.setRelease(this, onTerminate);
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
    protected void subscribeActual(FolyamSubscriber<? super T> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void terminate() {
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

    @SuppressWarnings("unchecked")
    void drain() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void drainNormal(FolyamSubscriber<? super T> a) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void drainFused(FolyamSubscriber<? super T> a) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void request(long n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void cancel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static final class SolocastSubscription<T> implements FusedSubscription<T> {

        final SolocastProcessor<T> parent;

        final SpscLinkedArrayQueue<T> queue;

        SolocastSubscription(SolocastProcessor<T> parent) {
            this.parent = parent;
            this.queue = parent.queue;
        }

        @Override
        public int requestFusion(int mode) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public T poll() throws Throwable {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isEmpty() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void clear() {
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
