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
import hu.akarnokd.reactive4javaflow.functionals.CheckedRunnable;
import hu.akarnokd.reactive4javaflow.fused.*;
import hu.akarnokd.reactive4javaflow.impl.VH;
import java.lang.invoke.*;
import java.util.concurrent.Flow;

public final class FolyamDoFinally<T> extends Folyam<T> {

    final Folyam<T> source;

    final CheckedRunnable onFinally;

    final SchedulerService executor;

    public FolyamDoFinally(Folyam<T> source, CheckedRunnable onFinally, SchedulerService executor) {
        this.source = source;
        this.onFinally = onFinally;
        this.executor = executor;
    }

    @Override
    protected void subscribeActual(FolyamSubscriber<? super T> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static abstract class AbstractDoFinallySubscriber<T> implements FusedSubscription<T>, Runnable {

        final CheckedRunnable onFinally;

        final SchedulerService executor;

        Flow.Subscription upstream;

        FusedSubscription<T> qs;

        boolean once;

        static final VarHandle ONCE = VH.find(MethodHandles.lookup(), AbstractDoFinallySubscriber.class, "once", Boolean.TYPE);

        int fusionMode;

        AbstractDoFinallySubscriber(CheckedRunnable onFinally, SchedulerService executor) {
            this.onFinally = onFinally;
            this.executor = executor;
        }

        public final void onSubscribe(Flow.Subscription subscription) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        abstract void onStart();

        @Override
        public final T poll() throws Throwable {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public final boolean isEmpty() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public final void clear() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public final int requestFusion(int mode) {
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

        final void finish() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void run() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class DoFinallySubscriber<T> extends AbstractDoFinallySubscriber<T> implements FolyamSubscriber<T> {

        final FolyamSubscriber<? super T> actual;

        DoFinallySubscriber(FolyamSubscriber<? super T> actual, CheckedRunnable onFinally, SchedulerService executor) {
            super(onFinally, executor);
            this.actual = actual;
        }

        @Override
        void onStart() {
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
    }

    static final class DoFinallyConditionalSubscriber<T> extends AbstractDoFinallySubscriber<T> implements ConditionalSubscriber<T> {

        final ConditionalSubscriber<? super T> actual;

        DoFinallyConditionalSubscriber(ConditionalSubscriber<? super T> actual, CheckedRunnable onFinally, SchedulerService executor) {
            super(onFinally, executor);
            this.actual = actual;
        }

        @Override
        void onStart() {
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
    }
}
