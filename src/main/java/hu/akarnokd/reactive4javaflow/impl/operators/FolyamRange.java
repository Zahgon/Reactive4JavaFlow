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
import hu.akarnokd.reactive4javaflow.fused.*;
import hu.akarnokd.reactive4javaflow.impl.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;

public final class FolyamRange extends Folyam<Integer> {

    final int start;

    final int end;

    public FolyamRange(int start, int end) {
        this.start = start;
        this.end = end;
    }

    @Override
    protected void subscribeActual(FolyamSubscriber<? super Integer> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static abstract class AbstractRangeSubscription extends AtomicLong implements FusedSubscription<Integer> {

        final int end;

        int index;

        volatile boolean cancelled;

        AbstractRangeSubscription(int start, int end) {
            this.index = start;
            this.end = end;
        }

        @Override
        public final int requestFusion(int mode) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public final Integer poll() throws Throwable {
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
        public final void request(long n) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void cancel() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        abstract void fastPath();

        abstract void slowPath(long n);
    }

    static final class RangeSubscription extends AbstractRangeSubscription {

        final FolyamSubscriber<? super Integer> actual;

        RangeSubscription(FolyamSubscriber<? super Integer> actual, int start, int end) {
            super(start, end);
            this.actual = actual;
        }

        @Override
        void fastPath() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        void slowPath(long n) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class RangeConditionalSubscription extends AbstractRangeSubscription {

        final ConditionalSubscriber<? super Integer> actual;

        RangeConditionalSubscription(ConditionalSubscriber<? super Integer> actual, int start, int end) {
            super(start, end);
            this.actual = actual;
        }

        @Override
        void fastPath() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        void slowPath(long n) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
