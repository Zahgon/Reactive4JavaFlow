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
import hu.akarnokd.reactive4javaflow.fused.ConditionalSubscriber;
import java.lang.invoke.VarHandle;
import java.util.Queue;
import java.util.concurrent.Flow;
import java.util.concurrent.atomic.*;

public enum SubscriptionHelper implements Flow.Subscription {

    CANCELLED;

    public static boolean replace(AtomicReference<Flow.Subscription> field, Flow.Subscription d) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean replace(Object target, VarHandle upstream, Flow.Subscription d) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean cancel(AtomicReference<Flow.Subscription> field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean cancel(Object target, VarHandle upstream) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isCancelled(Object target, VarHandle upstream) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Adds two long values and caps the sum at Long.MAX_VALUE.
     * @param a the first value
     * @param b the second value
     * @return the sum capped at Long.MAX_VALUE
     */
    public static long addCap(long a, long b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Multiplies two long values and caps the product at Long.MAX_VALUE.
     * @param a the first value
     * @param b the second value
     * @return the product capped at Long.MAX_VALUE
     */
    public static long multiplyCap(long a, long b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long addRequested(Object target, VarHandle requested, long n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long addRequested(AtomicLong requested, long n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long addRequestedCancellable(AtomicLong requested, long n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean deferredReplace(Object target, VarHandle upstream, VarHandle requested, Flow.Subscription s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void deferredRequest(Object target, VarHandle upstream, VarHandle requested, long n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> void postComplete(FolyamSubscriber<? super T> actual, Queue<T> queue, Object target, VarHandle requested, VarHandle cancelled) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <T> void postCompleteDrain(FolyamSubscriber<? super T> actual, Queue<T> queue, Object target, VarHandle requested, VarHandle cancelled, long n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> boolean postCompleteRequest(FolyamSubscriber<? super T> actual, Queue<T> queue, Object target, VarHandle requested, VarHandle cancelled, long n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> void postComplete(ConditionalSubscriber<? super T> actual, Queue<T> queue, Object target, VarHandle requested, VarHandle cancelled) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <T> void postCompleteDrain(ConditionalSubscriber<? super T> actual, Queue<T> queue, Object target, VarHandle requested, VarHandle cancelled, long n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> boolean postCompleteRequest(ConditionalSubscriber<? super T> actual, Queue<T> queue, Object target, VarHandle requested, VarHandle cancelled, long n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long produced(Object target, VarHandle requested, long n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void cancel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void request(long n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
