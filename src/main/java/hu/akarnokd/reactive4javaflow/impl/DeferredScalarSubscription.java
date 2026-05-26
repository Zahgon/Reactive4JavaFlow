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
package hu.akarnokd.reactive4javaflow.impl;

import hu.akarnokd.reactive4javaflow.FolyamSubscriber;
import hu.akarnokd.reactive4javaflow.fused.FusedSubscription;
import java.util.concurrent.atomic.AtomicInteger;

public class DeferredScalarSubscription<T> extends AtomicInteger implements FusedSubscription<T> {

    protected final FolyamSubscriber<? super T> actual;

    protected T value;

    protected static final int NO_REQUEST_NO_VALUE = 0;

    protected static final int NO_REQUEST_HAS_VALUE = 1;

    protected static final int HAS_REQUEST_NO_VALUE = 2;

    protected static final int HAS_REQUEST_HAS_VALUE = 3;

    protected static final int CANCELLED = 4;

    protected static final int FUSED_NONE = 5;

    protected static final int FUSED_READY = 6;

    protected static final int FUSED_CONSUMED = 7;

    public DeferredScalarSubscription(FolyamSubscriber<? super T> actual) {
        this.actual = actual;
    }

    @Override
    public final int requestFusion(int mode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final T poll() throws Throwable {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean isEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void clear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void request(long n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void cancel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isCancelled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void complete(T value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void complete() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void error(Throwable ex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
