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

import java.lang.invoke.*;
import java.util.concurrent.Flow;
import java.util.concurrent.atomic.AtomicInteger;

public class SubscriptionArbiter extends AtomicInteger implements Flow.Subscription {

    Flow.Subscription currentSubscription;

    boolean unbounded;

    long requested;

    Flow.Subscription missedSubscription;

    long missedRequested;

    static final VarHandle MISSED_REQUESTED = VH.find(MethodHandles.lookup(), SubscriptionArbiter.class, "missedRequested", Long.TYPE);

    long missedProduced;

    boolean cancelled;

    static final VarHandle CANCELLED = VH.find(MethodHandles.lookup(), SubscriptionArbiter.class, "cancelled", Boolean.TYPE);

    public final boolean arbiterIsUnbounded() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void arbiterReplace(Flow.Subscription s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void arbiterProduced(long n) {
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

    void arbiterDrainLoop() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected final boolean arbiterIsCancelled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
