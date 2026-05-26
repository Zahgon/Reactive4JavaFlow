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
import hu.akarnokd.reactive4javaflow.impl.util.SpscLinkedArrayQueue;
import java.lang.invoke.*;
import java.util.Objects;
import java.util.concurrent.Flow;
import java.util.concurrent.atomic.*;

public final class FolyamCombineLatest<T, R> extends Folyam<R> {

    final Flow.Publisher<? extends T>[] sources;

    final CheckedFunction<? super Object[], ? extends R> combiner;

    final int prefetch;

    final boolean delayError;

    public FolyamCombineLatest(Flow.Publisher<? extends T>[] sources, CheckedFunction<? super Object[], ? extends R> combiner, int prefetch, boolean delayError) {
        this.sources = sources;
        this.combiner = combiner;
        this.prefetch = prefetch;
        this.delayError = delayError;
    }

    @Override
    protected void subscribeActual(FolyamSubscriber<? super R> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T, R> void subscribe(Flow.Publisher<? extends T>[] sources, int n, FolyamSubscriber<? super R> actual, CheckedFunction<? super Object[], ? extends R> combiner, int prefetch, boolean delayError) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static abstract class AbstractCombineLatest<T, R> extends AtomicInteger implements FusedSubscription<R> {

        final CheckedFunction<? super Object[], ? extends R> combiner;

        final boolean delayError;

        final CombineLatestInnerSubscriber<T>[] subscribers;

        final SpscLinkedArrayQueue<Object> queue;

        boolean outputFused;

        volatile boolean cancelled;

        long requested;

        static final VarHandle REQUESTED = VH.find(MethodHandles.lookup(), AbstractCombineLatest.class, "requested", Long.TYPE);

        Object[] values;

        static final VarHandle VALUES = VH.find(MethodHandles.lookup(), AbstractCombineLatest.class, "values", Object[].class);

        Throwable error;

        static final VarHandle ERROR = VH.find(MethodHandles.lookup(), AbstractCombineLatest.class, "error", Throwable.class);

        long emitted;

        int done;

        static final VarHandle DONE = VH.find(MethodHandles.lookup(), AbstractCombineLatest.class, "done", Integer.TYPE);

        int active;

        protected AbstractCombineLatest(CheckedFunction<? super Object[], ? extends R> combiner, int n, int prefetch, boolean delayError) {
            this.combiner = combiner;
            this.delayError = delayError;
            CombineLatestInnerSubscriber<T>[] subs = new CombineLatestInnerSubscriber[n];
            for (int i = 0; i < n; i++) {
                subs[i] = new CombineLatestInnerSubscriber<>(this, i, prefetch);
            }
            this.subscribers = subs;
            this.queue = new SpscLinkedArrayQueue<>(prefetch);
            VALUES.setRelease(this, new Object[n]);
        }

        final void subscribe(Flow.Publisher<? extends T>[] sources, int n) {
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

        final void cancelSubscribers(CombineLatestInnerSubscriber<T>[] subs) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        final void innerNext(CombineLatestInnerSubscriber<T> sender, int index, T item) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        final void innerError(CombineLatestInnerSubscriber<T> sender, Throwable ex) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        final void innerComplete(CombineLatestInnerSubscriber<T> sender) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int requestFusion(int mode) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public R poll() throws Throwable {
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

        final void drain() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        abstract void drainFusedLoop();

        abstract void drainLoop();
    }

    static final class CombineLatestCoordinator<T, R> extends AbstractCombineLatest<T, R> {

        final FolyamSubscriber<? super R> actual;

        protected CombineLatestCoordinator(FolyamSubscriber<? super R> actual, CheckedFunction<? super Object[], ? extends R> combiner, int n, int prefetch, boolean delayError) {
            super(combiner, n, prefetch, delayError);
            this.actual = actual;
        }

        @Override
        void drainFusedLoop() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        void drainLoop() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class CombineLatestConditionalCoordinator<T, R> extends AbstractCombineLatest<T, R> {

        final ConditionalSubscriber<? super R> actual;

        protected CombineLatestConditionalCoordinator(ConditionalSubscriber<? super R> actual, CheckedFunction<? super Object[], ? extends R> combiner, int n, int prefetch, boolean delayError) {
            super(combiner, n, prefetch, delayError);
            this.actual = actual;
        }

        @Override
        void drainFusedLoop() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        void drainLoop() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class CombineLatestInnerSubscriber<T> extends AtomicReference<Flow.Subscription> implements FolyamSubscriber<T> {

        final AbstractCombineLatest<T, ?> parent;

        final int index;

        final int prefetch;

        final int limit;

        int consumed;

        CombineLatestInnerSubscriber(AbstractCombineLatest<T, ?> parent, int index, int prefetch) {
            this.parent = parent;
            this.prefetch = prefetch;
            this.index = index;
            this.limit = prefetch - (prefetch >> 2);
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

        void cancel() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void request() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
