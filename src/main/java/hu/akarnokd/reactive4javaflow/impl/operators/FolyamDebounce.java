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
import hu.akarnokd.reactive4javaflow.functionals.*;
import hu.akarnokd.reactive4javaflow.fused.ConditionalSubscriber;
import hu.akarnokd.reactive4javaflow.impl.*;
import java.lang.invoke.*;
import java.util.Objects;
import java.util.concurrent.Flow;
import java.util.concurrent.atomic.AtomicReference;

public final class FolyamDebounce<T> extends Folyam<T> {

    final Folyam<T> source;

    final CheckedFunction<? super T, ? extends Flow.Publisher<?>> itemDebouncer;

    public FolyamDebounce(Folyam<T> source, CheckedFunction<? super T, ? extends Flow.Publisher<?>> itemDebouncer) {
        this.source = source;
        this.itemDebouncer = itemDebouncer;
    }

    @Override
    protected void subscribeActual(FolyamSubscriber<? super T> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static final class DebounceSubscriber<T> implements ConditionalSubscriber<T>, Flow.Subscription {

        final FolyamSubscriber<? super T> actual;

        final CheckedFunction<? super T, ? extends Flow.Publisher<?>> itemDebouncer;

        Flow.Subscription upstream;

        long index;

        static final VarHandle INDEX = VH.find(MethodHandles.lookup(), DebounceSubscriber.class, "index", long.class);

        AutoDisposable task;

        static final VarHandle TASK = VH.find(MethodHandles.lookup(), DebounceSubscriber.class, "task", AutoDisposable.class);

        int wip;

        static final VarHandle WIP = VH.find(MethodHandles.lookup(), DebounceSubscriber.class, "wip", int.class);

        Throwable error;

        static final VarHandle ERROR = VH.find(MethodHandles.lookup(), DebounceSubscriber.class, "error", Throwable.class);

        DebounceSubscriber(FolyamSubscriber<? super T> actual, CheckedFunction<? super T, ? extends Flow.Publisher<?>> itemDebouncer) {
            this.actual = actual;
            this.itemDebouncer = itemDebouncer;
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
        public boolean tryOnNext(T item) {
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

        void itemSignal(long index, T item) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void itemError(long index, Throwable throwable) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void itemSignalLast(T item) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        static final class ItemSubscriber<T> extends AtomicReference<Flow.Subscription> implements FolyamSubscriber<Object>, AutoDisposable {

            final long index;

            final T item;

            final DebounceSubscriber<T> parent;

            ItemSubscriber(long index, T item, DebounceSubscriber<T> parent) {
                this.index = index;
                this.item = item;
                this.parent = parent;
            }

            @Override
            public void close() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public void onSubscribe(Flow.Subscription subscription) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public void onNext(Object item) {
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

            boolean emitLast() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
    }
}
