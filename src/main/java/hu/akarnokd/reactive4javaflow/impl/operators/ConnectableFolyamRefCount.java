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
import hu.akarnokd.reactive4javaflow.disposables.SequentialAutoDisposable;
import hu.akarnokd.reactive4javaflow.functionals.AutoDisposable;
import hu.akarnokd.reactive4javaflow.impl.DisposableHelper;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;
import java.util.function.Consumer;

/**
 * A refCount implementation that allows connecting to the source after the specified
 * number of Subscribers subscribed and allows disconnecting after a specified
 * grace period.
 */
public final class ConnectableFolyamRefCount<T> extends Folyam<T> {

    final ConnectableFolyam<T> source;

    final int n;

    final long timeout;

    final TimeUnit unit;

    final SchedulerService scheduler;

    RefConnection connection;

    public ConnectableFolyamRefCount(ConnectableFolyam<T> source, int n, long timeout, TimeUnit unit, SchedulerService scheduler) {
        this.source = source;
        this.n = n;
        this.timeout = timeout;
        this.unit = unit;
        this.scheduler = scheduler;
    }

    @Override
    protected void subscribeActual(FolyamSubscriber<? super T> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void cancel(RefConnection rc) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void terminated(RefConnection rc) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void timeout(RefConnection rc) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static final class RefConnection extends AtomicReference<AutoDisposable> implements Runnable, Consumer<AutoDisposable> {

        private static final long serialVersionUID = -4552101107598366241L;

        final ConnectableFolyamRefCount<?> parent;

        AutoDisposable timer;

        long subscriberCount;

        boolean connected;

        RefConnection(ConnectableFolyamRefCount<?> parent) {
            this.parent = parent;
        }

        @Override
        public void run() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void accept(AutoDisposable t) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class RefCountSubscriber<T> extends AtomicBoolean implements FolyamSubscriber<T>, Flow.Subscription {

        private static final long serialVersionUID = -7419642935409022375L;

        final FolyamSubscriber<? super T> actual;

        final ConnectableFolyamRefCount<T> parent;

        final RefConnection connection;

        Flow.Subscription upstream;

        RefCountSubscriber(FolyamSubscriber<? super T> actual, ConnectableFolyamRefCount<T> parent, RefConnection connection) {
            this.actual = actual;
            this.parent = parent;
            this.connection = connection;
        }

        @Override
        public void onNext(T t) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void onError(Throwable t) {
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

        @Override
        public void onSubscribe(Flow.Subscription s) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
