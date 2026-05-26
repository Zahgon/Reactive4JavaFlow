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
import hu.akarnokd.reactive4javaflow.impl.*;
import hu.akarnokd.reactive4javaflow.impl.util.SpscLinkedArrayQueue;
import java.lang.invoke.*;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.concurrent.Flow;
import java.util.concurrent.atomic.*;
import static java.lang.invoke.MethodHandles.lookup;

public final class FolyamValve<T> extends Folyam<T> {

    final Folyam<T> source;

    final Flow.Publisher<Boolean> other;

    final boolean defaultOpen;

    final int bufferSize;

    public FolyamValve(Folyam<T> source, Flow.Publisher<Boolean> other, int bufferSize, boolean defaultOpen) {
        this.source = source;
        this.other = other;
        this.bufferSize = bufferSize;
        this.defaultOpen = defaultOpen;
    }

    @Override
    protected void subscribeActual(FolyamSubscriber<? super T> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static final class ValveMainSubscriber<T> extends AtomicInteger implements FolyamSubscriber<T>, Flow.Subscription {

        private static final long serialVersionUID = -2233734924340471378L;

        final FolyamSubscriber<? super T> actual;

        final PlainQueue<T> queue;

        final OtherSubscriber other;

        Flow.Subscription upstream;

        static final VarHandle UPSTREAM = VH.find(MethodHandles.lookup(), ValveMainSubscriber.class, "upstream", Flow.Subscription.class);

        long requested;

        static final VarHandle REQUESTED = VH.find(MethodHandles.lookup(), ValveMainSubscriber.class, "requested", long.class);

        Throwable error;

        static final VarHandle ERROR = VH.find(MethodHandles.lookup(), ValveMainSubscriber.class, "error", Throwable.class);

        boolean done;

        static final VarHandle DONE = VH.find(MethodHandles.lookup(), ValveMainSubscriber.class, "done", boolean.class);

        volatile boolean gate;

        volatile boolean cancelled;

        ValveMainSubscriber(FolyamSubscriber<? super T> actual, int bufferSize, boolean defaultOpen) {
            this.actual = actual;
            this.queue = new SpscLinkedArrayQueue<>(bufferSize);
            this.gate = defaultOpen;
            this.other = new OtherSubscriber();
        }

        @Override
        public void onSubscribe(Flow.Subscription s) {
            throw new UnsupportedOperationException("STUB: not implemented");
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

        void drain() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void change(boolean state) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void innerError(Throwable ex) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void innerComplete() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        final class OtherSubscriber extends AtomicReference<Flow.Subscription> implements FolyamSubscriber<Boolean> {

            private static final long serialVersionUID = -3076915855750118155L;

            @Override
            public void onSubscribe(Flow.Subscription s) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public void onNext(Boolean t) {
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
        }
    }
}
