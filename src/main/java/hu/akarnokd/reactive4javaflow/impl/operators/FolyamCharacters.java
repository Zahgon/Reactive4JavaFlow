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

public final class FolyamCharacters extends Folyam<Integer> {

    final CharSequence chars;

    final int start;

    final int end;

    public FolyamCharacters(CharSequence chars, int start, int end) {
        this.chars = chars;
        this.start = start;
        this.end = end;
    }

    @Override
    protected void subscribeActual(FolyamSubscriber<? super Integer> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static abstract class AbstractArraySubscription extends AtomicLong implements FusedSubscription<Integer> {

        final CharSequence chars;

        final int end;

        int index;

        volatile boolean cancelled;

        AbstractArraySubscription(CharSequence chars, int start, int end) {
            this.chars = chars;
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

    static final class CharactersSubscription extends AbstractArraySubscription {

        final FolyamSubscriber<? super Integer> actual;

        CharactersSubscription(FolyamSubscriber<? super Integer> actual, CharSequence chars, int start, int end) {
            super(chars, start, end);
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

    static final class CharactersConditionalSubscription extends AbstractArraySubscription {

        final ConditionalSubscriber<? super Integer> actual;

        CharactersConditionalSubscription(ConditionalSubscriber<? super Integer> actual, CharSequence chars, int start, int end) {
            super(chars, start, end);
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
