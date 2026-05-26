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
import hu.akarnokd.reactive4javaflow.functionals.CheckedConsumer;
import hu.akarnokd.reactive4javaflow.impl.*;
import java.lang.invoke.*;

public final class EsetlegCreate<T> extends Esetleg<T> {

    final CheckedConsumer<? super FolyamEmitter<T>> onSubscribe;

    public EsetlegCreate(CheckedConsumer<? super FolyamEmitter<T>> onSubscribe) {
        this.onSubscribe = onSubscribe;
    }

    @Override
    protected void subscribeActual(FolyamSubscriber<? super T> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static final class CreateEmitter<T> extends DeferredScalarSubscription<T> implements FolyamEmitter<T> {

        boolean once;

        static final VarHandle ONCE = VH.find(MethodHandles.lookup(), CreateEmitter.class, "once", boolean.class);

        AutoCloseable resource;

        static final VarHandle RESOURCE = VH.find(MethodHandles.lookup(), CreateEmitter.class, "resource", AutoCloseable.class);

        static final AutoCloseable CLOSED = () -> {
        };

        CreateEmitter(FolyamSubscriber<? super T> actual) {
            super(actual);
        }

        @Override
        public void setResource(AutoCloseable resource) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public long requested() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public FolyamEmitter<T> serialized() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void closeSilently(AutoCloseable a) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void onNext(T item) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean tryOnError(Throwable throwable) {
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
        public void cancel() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isCancelled() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
