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
import hu.akarnokd.reactive4javaflow.impl.util.SpscLinkedArrayQueue;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.Flow;
import java.util.concurrent.atomic.*;

public final class FolyamExpand<T> extends Folyam<T> {

    final Folyam<T> source;

    final CheckedFunction<? super T, ? extends Flow.Publisher<? extends T>> expander;

    final boolean depthFirst;

    final int capacityHint;

    public FolyamExpand(Folyam<T> source, CheckedFunction<? super T, ? extends Flow.Publisher<? extends T>> expander, boolean depthFirst, int capacityHint) {
        this.source = source;
        this.expander = expander;
        this.depthFirst = depthFirst;
        this.capacityHint = capacityHint;
    }

    @Override
    protected void subscribeActual(FolyamSubscriber<? super T> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static final class ExpandBreathSubscriber<T> extends SubscriptionArbiter implements FolyamSubscriber<T> {

        private static final long serialVersionUID = -8200116117441115256L;

        final FolyamSubscriber<? super T> actual;

        final CheckedFunction<? super T, ? extends Flow.Publisher<? extends T>> expander;

        final PlainQueue<Flow.Publisher<? extends T>> queue;

        int wip;

        static final VarHandle WIP = VH.find(MethodHandles.lookup(), ExpandBreathSubscriber.class, "wip", int.class);

        volatile boolean active;

        long produced;

        ExpandBreathSubscriber(FolyamSubscriber<? super T> actual, CheckedFunction<? super T, ? extends Flow.Publisher<? extends T>> expander, int capacityHint) {
            this.actual = actual;
            this.expander = expander;
            this.queue = new SpscLinkedArrayQueue<>(capacityHint);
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
        public void cancel() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void drainQueue() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class ExpandDepthSubscription<T> extends AtomicInteger implements Flow.Subscription {

        private static final long serialVersionUID = -2126738751597075165L;

        final FolyamSubscriber<? super T> actual;

        final CheckedFunction<? super T, ? extends Flow.Publisher<? extends T>> expander;

        Throwable error;

        static final VarHandle ERROR = VH.find(MethodHandles.lookup(), ExpandDepthSubscription.class, "error", Throwable.class);

        int active;

        static final VarHandle ACTIVE = VH.find(MethodHandles.lookup(), ExpandDepthSubscription.class, "active", int.class);

        long requested;

        static final VarHandle REQUESTED = VH.find(MethodHandles.lookup(), ExpandDepthSubscription.class, "requested", long.class);

        Object current;

        static final VarHandle CURRENT = VH.find(MethodHandles.lookup(), ExpandDepthSubscription.class, "current", Object.class);

        ArrayDeque<ExpandDepthSubscriber> subscriptionStack;

        volatile boolean cancelled;

        Flow.Publisher<? extends T> source;

        long consumed;

        ExpandDepthSubscription(FolyamSubscriber<? super T> actual, CheckedFunction<? super T, ? extends Flow.Publisher<? extends T>> expander, int capacityHint) {
            this.actual = actual;
            this.expander = expander;
            this.subscriptionStack = new ArrayDeque<>();
        }

        @Override
        public void request(long n) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @SuppressWarnings("unchecked")
        @Override
        public void cancel() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        ExpandDepthSubscriber pop() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        boolean push(ExpandDepthSubscriber subscriber) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        boolean setCurrent(ExpandDepthSubscriber inner) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void drainQueue() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void innerNext(ExpandDepthSubscriber inner, T t) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void innerError(ExpandDepthSubscriber inner, Throwable t) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void innerComplete(ExpandDepthSubscriber inner) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        final class ExpandDepthSubscriber extends AtomicReference<Flow.Subscription> implements FolyamSubscriber<T> {

            private static final long serialVersionUID = 4198645419772153739L;

            volatile boolean done;

            volatile T value;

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

            public void requestOne() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            public void dispose() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
    }
}
