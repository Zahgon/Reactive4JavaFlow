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

import hu.akarnokd.reactive4javaflow.functionals.AutoDisposable;
import hu.akarnokd.reactive4javaflow.impl.VH;
import java.lang.invoke.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;

public final class TestSchedulerService implements SchedulerService {

    final PriorityBlockingQueue<TestTask> queue;

    long timeNanos;

    long index;

    static final VarHandle INDEX = VH.find(MethodHandles.lookup(), TestSchedulerService.class, "index", Long.TYPE);

    long workers;

    static final VarHandle WORKERS = VH.find(MethodHandles.lookup(), TestSchedulerService.class, "workers", Long.TYPE);

    public TestSchedulerService() {
        queue = new PriorityBlockingQueue<>();
    }

    long nextIndex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public AutoDisposable schedule(Runnable task) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public AutoDisposable schedule(Runnable task, long delay, TimeUnit unit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Worker worker() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long now(TimeUnit unit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void advanceTimeBy(long time, TimeUnit unit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the number of active workers of this TestSchedulerService.
     * @return the number of active workers
     */
    public long activeWorkers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void decrementWorker() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void drainUntil(long upToNanos) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void clear(Object tag) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    final class TestWorker extends AtomicBoolean implements SchedulerService.Worker {

        @Override
        public AutoDisposable schedule(Runnable task) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public AutoDisposable schedule(Runnable task, long delay, TimeUnit unit) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void close() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public long now(TimeUnit unit) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class TestTask extends AtomicReference<Runnable> implements Runnable, AutoDisposable, Comparable<TestTask> {

        final long dueNanos;

        final long index;

        final Object parent;

        TestTask(Runnable run, long dueNanos, long index, Object parent) {
            this.dueNanos = dueNanos;
            this.index = index;
            this.parent = parent;
            setRelease(run);
        }

        @Override
        public void close() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void run() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int compareTo(TestTask o) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
