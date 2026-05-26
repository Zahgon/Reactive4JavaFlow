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
package hu.akarnokd.reactive4javaflow.impl.util;

import hu.akarnokd.reactive4javaflow.impl.*;
import java.lang.invoke.*;
import java.util.Objects;
import java.util.function.BiConsumer;

public final class SpscLinkedArrayQueue<T> implements PlainQueue<T> {

    final int mask;

    static final VarHandle ARRAY = MethodHandles.arrayElementVarHandle(Object[].class);

    Object[] producerArray;

    long producerIndex;

    static final VarHandle PRODUCER_INDEX = VH.find(MethodHandles.lookup(), SpscLinkedArrayQueue.class, "producerIndex", Long.TYPE);

    Object[] consumerArray;

    long consumerIndex;

    static final VarHandle CONSUMER_INDEX = VH.find(MethodHandles.lookup(), SpscLinkedArrayQueue.class, "consumerIndex", Long.TYPE);

    static final Object NEXT = new Object();

    public SpscLinkedArrayQueue(int capacity) {
        int c = QueueHelper.pow2(Math.max(4, capacity));
        producerArray = consumerArray = new Object[c + 1];
        this.mask = c - 1;
    }

    @Override
    public boolean offer(T item) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T poll() {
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

    public void offer(T item1, T item2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean poll(BiConsumer<T, T> consumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
