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
package hu.akarnokd.reactive4javaflow;

import hu.akarnokd.reactive4javaflow.errors.CompositeThrowable;
import hu.akarnokd.reactive4javaflow.functionals.AutoDisposable;
import hu.akarnokd.reactive4javaflow.fused.*;
import hu.akarnokd.reactive4javaflow.impl.*;
import hu.akarnokd.reactive4javaflow.impl.util.VolatileSizeArrayList;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;

public class TestConsumer<T> implements FolyamSubscriber<T>, AutoDisposable {

    final List<T> items;

    final List<Throwable> errors;

    final CountDownLatch cdl;

    volatile int completions;

    Flow.Subscription upstream;

    static final VarHandle UPSTREAM = VH.find(MethodHandles.lookup(), TestConsumer.class, "upstream", Flow.Subscription.class);

    long requested;

    static final VarHandle REQUESTED = VH.find(MethodHandles.lookup(), TestConsumer.class, "requested", Long.TYPE);

    FusedQueue<T> qs;

    int requestedFusionMode;

    int actualFusionMode;

    String tag;

    boolean timeout;

    public TestConsumer() {
        this(Long.MAX_VALUE);
    }

    public TestConsumer(long initialRequest) {
        this.items = new VolatileSizeArrayList<>();
        this.errors = new VolatileSizeArrayList<>();
        this.cdl = new CountDownLatch(1);
        this.requested = initialRequest;
    }

    @Override
    public final void onSubscribe(Flow.Subscription subscription) {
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

    @Override
    public final void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    AssertionError fail(String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final TestConsumer<T> requestFusionMode(int mode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final TestConsumer<T> assertFusionMode(int mode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static String fusionMode(int mode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final TestConsumer<T> awaitDone(long timeout, TimeUnit unit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SafeVarargs
    public final TestConsumer<T> assertValues(T... expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final TestConsumer<T> assertNoErrors() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final TestConsumer<T> assertNotComplete() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final TestConsumer<T> assertComplete() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final TestConsumer<T> assertOnSubscribe() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final TestConsumer<T> assertError(Class<? extends Throwable> errorClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static String valueAndClass(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final TestConsumer<T> assertErrorMessage(String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SafeVarargs
    public final TestConsumer<T> assertResult(T... expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SafeVarargs
    public final TestConsumer<T> assertFailure(Class<? extends Throwable> errorClass, T... expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SafeVarargs
    public final TestConsumer<T> assertFailureAndMessage(Class<? extends Throwable> errorClass, String message, T... expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final TestConsumer<T> assertEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final TestConsumer<T> awaitCount(int expected, long delayStep, long delayTotal) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final TestConsumer<T> withTag(String tag) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final String getTag() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final TestConsumer<T> requestMore(long n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final TestConsumer<T> cancel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final TestConsumer<T> assertInnerErrors(Consumer<List<Throwable>> consumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final TestConsumer<T> assertValueAt(int index, T item) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final TestConsumer<T> assertNoTimeout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final TestConsumer<T> assertValueCount(int expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final TestConsumer<T> clear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final TestConsumer<T> assertValueSet(Collection<T> expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final List<T> values() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final TestConsumer<T> forEach(BiConsumer<Integer, T> onItem) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final List<Throwable> errors() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    enum MissingSubscription implements Flow.Subscription {

        MISSING;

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
