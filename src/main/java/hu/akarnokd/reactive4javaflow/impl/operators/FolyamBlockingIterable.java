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
import hu.akarnokd.reactive4javaflow.functionals.AutoDisposable;
import hu.akarnokd.reactive4javaflow.fused.*;
import hu.akarnokd.reactive4javaflow.impl.*;
import hu.akarnokd.reactive4javaflow.impl.util.SpscArrayQueue;
import java.lang.invoke.*;
import java.lang.ref.Cleaner;
import java.util.*;
import java.util.concurrent.Flow;
import java.util.concurrent.locks.*;
import java.util.stream.*;

public final class FolyamBlockingIterable<T> implements Iterable<T> {

    final FolyamPublisher<T> source;

    final int prefetch;

    public FolyamBlockingIterable(FolyamPublisher<T> source, int prefetch) {
        this.source = source;
        this.prefetch = prefetch;
    }

    @Override
    public Iterator<T> iterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Stream<T> toStream(FolyamPublisher<T> source, int prefetch, boolean parallel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static final class BlockingIterator<T> extends ReentrantLock implements FolyamSubscriber<T>, Iterator<T>, AutoDisposable, Runnable {

        final int prefetch;

        final int limit;

        final Condition condition;

        FusedQueue<T> queue;

        static final VarHandle QUEUE = VH.find(MethodHandles.lookup(), BlockingIterator.class, "queue", FusedQueue.class);

        boolean done;

        static final VarHandle DONE = VH.find(MethodHandles.lookup(), BlockingIterator.class, "done", Boolean.TYPE);

        Throwable error;

        boolean iteratorDone;

        T iteratorItem;

        Throwable iteratorError;

        int consumed;

        long missed;

        Flow.Subscription upstream;

        static final VarHandle UPSTREAM = VH.find(MethodHandles.lookup(), BlockingIterator.class, "upstream", Flow.Subscription.class);

        long wip;

        static final VarHandle WIP = VH.find(MethodHandles.lookup(), BlockingIterator.class, "wip", Long.TYPE);

        int sourceFused;

        Cleaner.Cleanable cleanable;

        static final VarHandle CLEANABLE = VH.find(MethodHandles.lookup(), BlockingIterator.class, "cleanable", Cleaner.Cleanable.class);

        BlockingIterator(int prefetch) {
            this.prefetch = prefetch;
            this.limit = prefetch - (prefetch >> 2);
            this.condition = newCondition();
            this.missed = 1;
        }

        @Override
        public void close() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void run() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        static final class IteratorCleanup implements Runnable {

            final Flow.Subscription upstream;

            IteratorCleanup(Flow.Subscription upstream) {
                this.upstream = upstream;
            }

            @Override
            public void run() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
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

        void tryClean() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean hasNext() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public T next() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
