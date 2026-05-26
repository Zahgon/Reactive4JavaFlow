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
import hu.akarnokd.reactive4javaflow.fused.FusedQueue;
import hu.akarnokd.reactive4javaflow.impl.*;
import java.lang.invoke.*;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.*;
import java.util.concurrent.Flow;
import java.util.concurrent.atomic.AtomicInteger;
import static java.lang.invoke.MethodHandles.lookup;

public final class FolyamOrderedMergeArray<T> extends Folyam<T> {

    final Flow.Publisher<? extends T>[] sources;

    final Comparator<? super T> comparator;

    final boolean delayErrors;

    final int prefetch;

    public FolyamOrderedMergeArray(Flow.Publisher<? extends T>[] sources, Comparator<? super T> comparator, int prefetch, boolean delayErrors) {
        this.sources = sources;
        this.comparator = comparator;
        this.prefetch = prefetch;
        this.delayErrors = delayErrors;
    }

    @SuppressWarnings("unchecked")
    @Override
    protected void subscribeActual(FolyamSubscriber<? super T> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> void subscribe(FolyamSubscriber<? super T> s, Flow.Publisher<? extends T>[] array, int n, Comparator<? super T> comparator, int prefetch, boolean delayErrors) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static final class MergeCoordinator<T> extends AtomicInteger implements Flow.Subscription, QueuedFolyamSubscriberSupport<T> {

        private static final long serialVersionUID = -8467324377226330554L;

        final FolyamSubscriber<? super T> actual;

        final Comparator<? super T> comparator;

        final QueuedInnerFolyamSubscriber<T>[] subscribers;

        final boolean delayErrors;

        final Object[] latest;

        volatile boolean cancelled;

        long requested;

        static final VarHandle REQUESTED = VH.find(MethodHandles.lookup(), MergeCoordinator.class, "requested", long.class);

        Throwable error;

        static final VarHandle ERROR = VH.find(MethodHandles.lookup(), MergeCoordinator.class, "error", Throwable.class);

        long emitted;

        @SuppressWarnings("unchecked")
        MergeCoordinator(FolyamSubscriber<? super T> actual, Comparator<? super T> comparator, int n, int prefetch, boolean delayErrors) {
            this.actual = actual;
            this.comparator = comparator;
            this.delayErrors = delayErrors;
            QueuedInnerFolyamSubscriber<T>[] subs = new QueuedInnerFolyamSubscriber[n];
            for (int i = 0; i < n; i++) {
                subs[i] = new QueuedInnerFolyamSubscriber<>(this, i, prefetch);
            }
            this.subscribers = subs;
            this.latest = new Object[n];
        }

        void subscribe(Flow.Publisher<? extends T>[] sources, int n) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void request(long n) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void cancelSources() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void clearSources() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void cancelAndClearSources() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void cancel() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void innerError(QueuedInnerFolyamSubscriber<T> inner, int index, Throwable e) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @SuppressWarnings("unchecked")
        @Override
        public void drain() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
