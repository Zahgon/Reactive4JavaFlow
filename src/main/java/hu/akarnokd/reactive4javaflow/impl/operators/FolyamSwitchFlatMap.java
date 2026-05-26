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
import hu.akarnokd.reactive4javaflow.impl.*;
import hu.akarnokd.reactive4javaflow.impl.util.SpscArrayQueue;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.Flow;
import java.util.concurrent.atomic.*;

public final class FolyamSwitchFlatMap<T, R> extends Folyam<R> {

    final Folyam<T> source;

    final CheckedFunction<? super T, ? extends Flow.Publisher<? extends R>> mapper;

    final int maxActive;

    final int bufferSize;

    public FolyamSwitchFlatMap(Folyam<T> source, CheckedFunction<? super T, ? extends Flow.Publisher<? extends R>> mapper, int maxActive, int bufferSize) {
        super();
        this.source = source;
        this.mapper = mapper;
        this.maxActive = maxActive;
        this.bufferSize = bufferSize;
    }

    @Override
    protected void subscribeActual(FolyamSubscriber<? super R> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static final class SwitchFlatMapSubscriber<T, R> extends AtomicInteger implements FolyamSubscriber<T>, Flow.Subscription {

        private static final long serialVersionUID = 6801374887555723721L;

        final FolyamSubscriber<? super R> actual;

        final CheckedFunction<? super T, ? extends Flow.Publisher<? extends R>> mapper;

        final int maxActive;

        final int bufferSize;

        final ArrayDeque<SfmInnerSubscriber<T, R>> active;

        long requested;

        static final VarHandle REQUESTED = VH.find(MethodHandles.lookup(), SwitchFlatMapSubscriber.class, "requested", long.class);

        Throwable error;

        static final VarHandle ERROR = VH.find(MethodHandles.lookup(), SwitchFlatMapSubscriber.class, "error", Throwable.class);

        Flow.Subscription s;

        volatile boolean done;

        volatile boolean cancelled;

        volatile long version;

        final SfmInnerSubscriber<T, R>[] activeCache;

        long versionCache;

        long emitted;

        @SuppressWarnings("unchecked")
        SwitchFlatMapSubscriber(FolyamSubscriber<? super R> actual, CheckedFunction<? super T, ? extends Flow.Publisher<? extends R>> mapper, int maxActive, int bufferSize) {
            this.actual = actual;
            this.mapper = mapper;
            this.maxActive = maxActive;
            this.bufferSize = bufferSize;
            this.active = new ArrayDeque<>();
            this.activeCache = new SfmInnerSubscriber[maxActive];
        }

        @Override
        public void onSubscribe(Flow.Subscription s) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void onNext(T t) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        boolean add(SfmInnerSubscriber<T, R> inner) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void remove(SfmInnerSubscriber<T, R> inner) {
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

        void clearCache() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void cancelInners() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void innerError(Throwable t) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void updateInners() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void drain() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        static final class SfmInnerSubscriber<T, R> extends AtomicReference<Flow.Subscription> implements FolyamSubscriber<R> {

            private static final long serialVersionUID = 4011255448052082638L;

            final SwitchFlatMapSubscriber<T, R> parent;

            final int bufferSize;

            final int limit;

            final PlainQueue<R> queue;

            long produced;

            volatile boolean done;

            SfmInnerSubscriber(SwitchFlatMapSubscriber<T, R> parent, int bufferSize) {
                this.parent = parent;
                this.bufferSize = bufferSize;
                this.limit = bufferSize - (bufferSize >> 2);
                this.queue = new SpscArrayQueue<>(bufferSize);
            }

            void cancel() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public void onSubscribe(Flow.Subscription s) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public void onNext(R t) {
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

            void produced(long f) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
    }
}
