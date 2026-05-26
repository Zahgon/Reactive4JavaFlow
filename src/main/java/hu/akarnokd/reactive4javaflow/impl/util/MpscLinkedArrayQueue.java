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

public final class MpscLinkedArrayQueue<T> implements PlainQueue<T> {

    final int capacity;

    static final VarHandle ARRAY = MethodHandles.arrayElementVarHandle(Object[].class);

    Island producerArray;

    static final VarHandle PRODUCER_ARRAY = VH.find(MethodHandles.lookup(), MpscLinkedArrayQueue.class, "producerArray", Island.class);

    static final VarHandle PRODUCER_INDEX = VH.find(MethodHandles.lookup(), Island.class, "producerIndex", Integer.TYPE);

    Island consumerArray;

    int consumerIndex;

    static final VarHandle CONSUMER_INDEX = VH.find(MethodHandles.lookup(), MpscLinkedArrayQueue.class, "consumerIndex", Integer.TYPE);

    static final VarHandle NEXT_ISLAND = VH.find(MethodHandles.lookup(), Island.class, "next", Island.class);

    static final Island EMPTY = new Island(0);

    public MpscLinkedArrayQueue(int capacity) {
        int c = QueueHelper.pow2(Math.max(4, capacity));
        producerArray = consumerArray = new Island(c);
        this.capacity = c;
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

    static final class Island {

        final Object[] array;

        Island next;

        int producerIndex;

        Island(int capacity) {
            array = new Object[capacity];
        }
    }
}
