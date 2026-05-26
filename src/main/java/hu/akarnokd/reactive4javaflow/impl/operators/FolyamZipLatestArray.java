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
import java.lang.invoke.*;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.Objects;
import java.util.concurrent.Flow;
import java.util.concurrent.atomic.*;
import static java.lang.invoke.MethodHandles.lookup;

public final class FolyamZipLatestArray<T, R> extends Folyam<R> {

    final Flow.Publisher<? extends T>[] sources;

    final CheckedFunction<? super Object[], ? extends R> zipper;

    public FolyamZipLatestArray(Flow.Publisher<? extends T>[] sources, CheckedFunction<? super Object[], ? extends R> zipper) {
        this.sources = sources;
        this.zipper = zipper;
    }

    @SuppressWarnings("unchecked")
    @Override
    protected void subscribeActual(FolyamSubscriber<? super R> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T, R> void subscribe(FolyamSubscriber<? super R> s, Flow.Publisher<? extends T>[] srcs, int n, CheckedFunction<? super Object[], ? extends R> zipper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static final class ZipLatestCoordinator<T, R> extends AtomicReferenceArray<T> implements Flow.Subscription, Runnable {

        private static final long serialVersionUID = -8321911708267957704L;

        final FolyamSubscriber<? super R> actual;

        final InnerSubscriber<T>[] subscribers;

        final CheckedFunction<? super Object[], ? extends R> zipper;

        int wip;

        static final VarHandle WIP = VH.find(MethodHandles.lookup(), ZipLatestCoordinator.class, "wip", int.class);

        long requested;

        static final VarHandle REQUESTED = VH.find(MethodHandles.lookup(), ZipLatestCoordinator.class, "requested", long.class);

        Throwable error;

        static final VarHandle ERROR = VH.find(MethodHandles.lookup(), ZipLatestCoordinator.class, "error", Throwable.class);

        volatile boolean cancelled;

        long emitted;

        @SuppressWarnings("unchecked")
        ZipLatestCoordinator(FolyamSubscriber<? super R> actual, int n, CheckedFunction<? super Object[], ? extends R> zipper) {
            super(n);
            this.actual = actual;
            this.subscribers = new InnerSubscriber[n];
            for (int i = 0; i < n; i++) {
                subscribers[i] = new InnerSubscriber<>(this, i);
            }
            this.zipper = zipper;
        }

        @Override
        public void request(long n) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void cancel() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void cancelAll() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void clear() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void drain() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void run() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void subscribe(Flow.Publisher<? extends T>[] sources, int n) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void innerError(InnerSubscriber<T> inner, Throwable ex) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        static final class InnerSubscriber<T> extends AtomicReference<Flow.Subscription> implements FolyamSubscriber<T> {

            private static final long serialVersionUID = -5384962852497888461L;

            final ZipLatestCoordinator<T, ?> parent;

            final int index;

            boolean done;

            static final VarHandle DONE = VH.find(MethodHandles.lookup(), InnerSubscriber.class, "done", boolean.class);

            InnerSubscriber(ZipLatestCoordinator<T, ?> parent, int index) {
                this.index = index;
                this.parent = parent;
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

            void cancel() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            boolean isDone() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            void setDone() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
    }
}
