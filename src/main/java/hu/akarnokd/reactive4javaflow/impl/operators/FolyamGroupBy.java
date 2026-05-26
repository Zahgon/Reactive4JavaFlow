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
import hu.akarnokd.reactive4javaflow.fused.FusedSubscription;
import hu.akarnokd.reactive4javaflow.impl.*;
import hu.akarnokd.reactive4javaflow.impl.util.*;
import java.lang.invoke.*;
import java.util.Objects;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

public final class FolyamGroupBy<T, K, V> extends Folyam<GroupedFolyam<K, V>> {

    final Folyam<T> source;

    final CheckedFunction<? super T, ? extends K> keySelector;

    final CheckedFunction<? super T, ? extends V> valueSelector;

    final int prefetch;

    public FolyamGroupBy(Folyam<T> source, CheckedFunction<? super T, ? extends K> keySelector, CheckedFunction<? super T, ? extends V> valueSelector, int prefetch) {
        this.source = source;
        this.keySelector = keySelector;
        this.valueSelector = valueSelector;
        this.prefetch = prefetch;
    }

    @Override
    protected void subscribeActual(FolyamSubscriber<? super GroupedFolyam<K, V>> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static final class GroupBySubscriber<T, K, V> extends AtomicInteger implements FolyamSubscriber<T>, FusedSubscription<GroupedFolyam<K, V>> {

        final FolyamSubscriber<? super GroupedFolyam<K, V>> actual;

        final CheckedFunction<? super T, ? extends K> keySelector;

        final CheckedFunction<? super T, ? extends V> valueSelector;

        final int prefetch;

        final ConcurrentMap<K, SolocastGroup<K, V>> groups;

        final SpscLinkedArrayQueue<SolocastGroup<K, V>> queue;

        Flow.Subscription upstream;

        boolean outputFused;

        long requested;

        static final VarHandle REQUESTED = VH.find(MethodHandles.lookup(), GroupBySubscriber.class, "requested", long.class);

        boolean cancelled;

        static final VarHandle CANCELLED = VH.find(MethodHandles.lookup(), GroupBySubscriber.class, "cancelled", boolean.class);

        boolean done;

        static final VarHandle DONE = VH.find(MethodHandles.lookup(), GroupBySubscriber.class, "done", boolean.class);

        int groupCount;

        static final VarHandle GROUP_COUNT = VH.find(MethodHandles.lookup(), GroupBySubscriber.class, "groupCount", int.class);

        Throwable error;

        long emitted;

        GroupBySubscriber(FolyamSubscriber<? super GroupedFolyam<K, V>> actual, CheckedFunction<? super T, ? extends K> keySelector, CheckedFunction<? super T, ? extends V> valueSelector, int prefetch) {
            this.actual = actual;
            this.keySelector = keySelector;
            this.valueSelector = valueSelector;
            this.prefetch = prefetch;
            this.groups = new ConcurrentHashMap<>();
            this.queue = new SpscLinkedArrayQueue<>(prefetch);
            GROUP_COUNT.setRelease(this, 1);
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
        public void request(long n) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void cancel() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void tryCancel() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void removeGroup(K key) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void requestGroup(long n) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void drain() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int requestFusion(int mode) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public GroupedFolyam<K, V> poll() throws Throwable {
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

        void drainFused() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void drainNormal() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        static final class SolocastGroup<K, V> extends GroupedFolyam<K, V> implements FusedSubscription<V> {

            final K key;

            final GroupBySubscriber<?, K, V> parent;

            final PlainQueue<V> queue;

            final int limit;

            boolean outputFused;

            boolean once;

            static final VarHandle ONCE = VH.find(MethodHandles.lookup(), SolocastGroup.class, "once", boolean.class);

            FolyamSubscriber<? super V> actual;

            static final VarHandle ACTUAL = VH.find(MethodHandles.lookup(), SolocastGroup.class, "actual", FolyamSubscriber.class);

            long requested;

            static final VarHandle REQUESTED = VH.find(MethodHandles.lookup(), SolocastGroup.class, "requested", long.class);

            int wip;

            static final VarHandle WIP = VH.find(MethodHandles.lookup(), SolocastGroup.class, "wip", int.class);

            boolean done;

            static final VarHandle DONE = VH.find(MethodHandles.lookup(), SolocastGroup.class, "done", boolean.class);

            Throwable error;

            boolean cancelled;

            static final VarHandle CANCELLED = VH.find(MethodHandles.lookup(), SolocastGroup.class, "cancelled", boolean.class);

            long emitted;

            int consumed;

            SolocastGroup(K key, GroupBySubscriber<?, K, V> parent) {
                this.key = key;
                this.parent = parent;
                int p = parent.prefetch;
                this.limit = p - (p >> 2);
                this.queue = new SpscArrayQueue<>(p);
            }

            @Override
            public K getKey() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            protected void subscribeActual(FolyamSubscriber<? super V> s) {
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

            void onNext(V item) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            void onError(Throwable ex) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            void onComplete() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public int requestFusion(int mode) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public V poll() throws Throwable {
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

            void drain() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            void cleanup(PlainQueue<?> q) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            void drainFused(FolyamSubscriber<? super V> a) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            void drainNormal(FolyamSubscriber<? super V> a) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
    }
}
