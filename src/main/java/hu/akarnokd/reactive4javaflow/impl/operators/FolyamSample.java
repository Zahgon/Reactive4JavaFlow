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
import hu.akarnokd.reactive4javaflow.fused.ConditionalSubscriber;
import hu.akarnokd.reactive4javaflow.impl.*;
import java.lang.invoke.*;
import java.util.concurrent.Flow;

public final class FolyamSample<T> extends Folyam<T> {

    final Folyam<T> source;

    final Flow.Publisher<?> sampler;

    final boolean emitLast;

    public FolyamSample(Folyam<T> source, Flow.Publisher<?> sampler, boolean emitLast) {
        this.source = source;
        this.sampler = sampler;
        this.emitLast = emitLast;
    }

    @Override
    protected void subscribeActual(FolyamSubscriber<? super T> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static final class SampleSubscriber<T> implements ConditionalSubscriber<T>, Flow.Subscription {

        final FolyamSubscriber<? super T> actual;

        final SamplerSubscriber sampler;

        final boolean emitLast;

        T value;

        static final VarHandle VALUE = VH.find(MethodHandles.lookup(), SampleSubscriber.class, "value", Object.class);

        Flow.Subscription upstream;

        static final VarHandle UPSTREAM = VH.find(MethodHandles.lookup(), SampleSubscriber.class, "upstream", Flow.Subscription.class);

        long requested;

        static final VarHandle REQUESTED = VH.find(MethodHandles.lookup(), SampleSubscriber.class, "requested", long.class);

        int wip;

        static final VarHandle WIP = VH.find(MethodHandles.lookup(), SampleSubscriber.class, "wip", int.class);

        Throwable error;

        static final VarHandle ERROR = VH.find(MethodHandles.lookup(), SampleSubscriber.class, "error", Throwable.class);

        boolean done;

        static final VarHandle DONE = VH.find(MethodHandles.lookup(), SampleSubscriber.class, "done", boolean.class);

        volatile boolean cancelled;

        SampleSubscriber(FolyamSubscriber<? super T> actual, boolean emitLast) {
            this.actual = actual;
            this.emitLast = emitLast;
            this.sampler = new SamplerSubscriber(this);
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

        void samplerNext() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void samplerError(Throwable throwable) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void samplerComplete() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void drain() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        static final class SamplerSubscriber implements FolyamSubscriber<Object>, Flow.Subscription {

            final SampleSubscriber<?> parent;

            Flow.Subscription upstream;

            static final VarHandle UPSTREAM = VH.find(MethodHandles.lookup(), SamplerSubscriber.class, "upstream", Flow.Subscription.class);

            long requested;

            static final VarHandle REQUESTED = VH.find(MethodHandles.lookup(), SamplerSubscriber.class, "requested", long.class);

            SamplerSubscriber(SampleSubscriber<?> parent) {
                this.parent = parent;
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

            @Override
            public void request(long n) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public void cancel() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
    }
}
