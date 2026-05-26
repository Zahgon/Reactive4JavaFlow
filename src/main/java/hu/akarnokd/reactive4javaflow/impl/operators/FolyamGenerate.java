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
import hu.akarnokd.reactive4javaflow.errors.CompositeThrowable;
import hu.akarnokd.reactive4javaflow.functionals.*;
import hu.akarnokd.reactive4javaflow.fused.FusedSubscription;
import hu.akarnokd.reactive4javaflow.impl.*;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicLong;

public final class FolyamGenerate<T, S> extends Folyam<T> {

    final Callable<S> stateSupplier;

    final CheckedBiFunction<S, Emitter<T>, S> generator;

    final CheckedConsumer<? super S> stateCleanup;

    public FolyamGenerate(Callable<S> stateSupplier, CheckedBiFunction<S, Emitter<T>, S> generator, CheckedConsumer<? super S> stateCleanup) {
        this.stateSupplier = stateSupplier;
        this.generator = generator;
        this.stateCleanup = stateCleanup;
    }

    @Override
    protected void subscribeActual(FolyamSubscriber<? super T> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static final class GenerateSubscription<T, S> extends AtomicLong implements FusedSubscription<T>, Emitter<T> {

        final FolyamSubscriber<? super T> actual;

        final CheckedBiFunction<S, Emitter<T>, S> generator;

        final CheckedConsumer<? super S> stateCleanup;

        S state;

        T value;

        boolean done;

        Throwable error;

        volatile boolean cancelled;

        GenerateSubscription(FolyamSubscriber<? super T> actual, S initialState, CheckedBiFunction<S, Emitter<T>, S> generator, CheckedConsumer<? super S> stateCleanup) {
            this.actual = actual;
            this.state = initialState;
            this.generator = generator;
            this.stateCleanup = stateCleanup;
        }

        @Override
        public void onNext(T item) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void onError(Throwable ex) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void onComplete() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int requestFusion(int mode) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public T poll() throws Throwable {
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

        void clearState(S st) {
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

        void drain(long r) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
