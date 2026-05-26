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
import hu.akarnokd.reactive4javaflow.functionals.CheckedFunction;
import hu.akarnokd.reactive4javaflow.fused.*;
import hu.akarnokd.reactive4javaflow.impl.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.Flow;
import java.util.concurrent.atomic.AtomicInteger;

public final class FolyamZipArray<T, R> extends Folyam<R> {

    final Flow.Publisher<? extends T>[] sources;

    final CheckedFunction<? super Object[], ? extends R> zipper;

    final int prefetch;

    final boolean delayError;

    public FolyamZipArray(Flow.Publisher<? extends T>[] sources, CheckedFunction<? super Object[], ? extends R> zipper, int prefetch, boolean delayError) {
        this.sources = sources;
        this.zipper = zipper;
        this.prefetch = prefetch;
        this.delayError = delayError;
    }

    @Override
    protected void subscribeActual(FolyamSubscriber<? super R> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T, R> void subscribe(Flow.Publisher<? extends T>[] srcs, int n, FolyamSubscriber<? super R> actual, CheckedFunction<? super Object[], ? extends R> zipper, int prefetch, boolean delayError) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static abstract class AbstractZipCoordinator<T, R> extends AtomicInteger implements Flow.Subscription, QueuedFolyamSubscriberSupport<T> {

        final CheckedFunction<? super Object[], ? extends R> zipper;

        final QueuedInnerFolyamSubscriber<T>[] subscribers;

        final boolean delayError;

        volatile boolean cancelled;

        long requested;

        static final VarHandle REQUESTED = VH.find(MethodHandles.lookup(), AbstractZipCoordinator.class, "requested", Long.TYPE);

        Object[] values;

        Throwable error;

        static final VarHandle ERROR = VH.find(MethodHandles.lookup(), AbstractZipCoordinator.class, "error", Throwable.class);

        long emitted;

        AbstractZipCoordinator(CheckedFunction<? super Object[], ? extends R> zipper, int n, int prefetch, boolean delayError) {
            this.zipper = zipper;
            QueuedInnerFolyamSubscriber<T>[] subs = new QueuedInnerFolyamSubscriber[n];
            for (int i = 0; i < n; i++) {
                subs[i] = new QueuedInnerFolyamSubscriber<>(this, i, prefetch);
            }
            this.values = new Object[n];
            this.subscribers = subs;
            this.delayError = delayError;
        }

        void subscribe(Flow.Publisher<? extends T>[] sources, int n) {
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

        final void clearSubscribers(QueuedInnerFolyamSubscriber<T>[] subs) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        final void cancelSubscribers(QueuedInnerFolyamSubscriber<T>[] subs) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public final void drain() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        abstract void drainLoop();

        @Override
        public final void innerError(QueuedInnerFolyamSubscriber<T> inner, int index, Throwable ex) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class ZipArrayCoordinator<T, R> extends AbstractZipCoordinator<T, R> {

        final FolyamSubscriber<? super R> actual;

        ZipArrayCoordinator(FolyamSubscriber<? super R> actual, CheckedFunction<? super Object[], ? extends R> zipper, int n, int prefetch, boolean delayError) {
            super(zipper, n, prefetch, delayError);
            this.actual = actual;
        }

        @Override
        void drainLoop() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class ZipArrayConditionalCoordinator<T, R> extends AbstractZipCoordinator<T, R> {

        final ConditionalSubscriber<? super R> actual;

        ZipArrayConditionalCoordinator(ConditionalSubscriber<? super R> actual, CheckedFunction<? super Object[], ? extends R> zipper, int n, int prefetch, boolean delayError) {
            super(zipper, n, prefetch, delayError);
            this.actual = actual;
        }

        @Override
        void drainLoop() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
