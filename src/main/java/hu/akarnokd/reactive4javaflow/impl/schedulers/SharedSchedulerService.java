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
package hu.akarnokd.reactive4javaflow.impl.schedulers;

import hu.akarnokd.reactive4javaflow.SchedulerService;
import hu.akarnokd.reactive4javaflow.functionals.AutoDisposable;
import hu.akarnokd.reactive4javaflow.impl.*;
import hu.akarnokd.reactive4javaflow.impl.util.OpenHashSet;
import java.lang.invoke.*;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

public final class SharedSchedulerService implements SchedulerService {

    final SchedulerService.Worker worker;

    /**
     * Constructs a SharedSchedulerService and asks for a Worker from the provided other Scheduler.
     * @param other the other SchedulerService instance, not null
     */
    public SharedSchedulerService(SchedulerService other) {
        this.worker = other.worker();
    }

    /**
     * Constructs a SharedSchedulerService and uses the Worker instance provided.
     * @param worker the worker to use, not null
     */
    public SharedSchedulerService(SchedulerService.Worker worker) {
        this.worker = worker;
    }

    @Override
    public void shutdown() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public AutoDisposable schedule(Runnable run) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public AutoDisposable schedule(Runnable run, long delay, TimeUnit unit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public AutoDisposable schedulePeriodically(Runnable run, long initialDelay, long period, TimeUnit unit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long now(TimeUnit unit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Worker worker() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static final class SharedWorker implements SchedulerService.Worker {

        final Worker worker;

        OpenHashSet<AutoDisposable> tasks;

        volatile boolean closed;

        SharedWorker(Worker worker) {
            this.worker = worker;
            this.tasks = new OpenHashSet<>();
        }

        @Override
        public void close() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        protected boolean add(AutoDisposable d) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void remove(AutoDisposable d) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public AutoDisposable schedule(Runnable run, long delay, TimeUnit unit) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public long now(TimeUnit unit) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        static final class SharedAction extends AtomicReference<SharedWorker> implements Runnable, AutoDisposable {

            private static final long serialVersionUID = 4949851341419870956L;

            AutoDisposable future;

            static final VarHandle FUTURE = VH.find(MethodHandles.lookup(), SharedAction.class, "future", AutoDisposable.class);

            final Runnable actual;

            SharedAction(Runnable actual, SharedWorker parent) {
                this.actual = actual;
                this.setRelease(parent);
            }

            @Override
            public void run() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            void complete() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public void close() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            void setFuture(AutoDisposable d) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
    }
}
