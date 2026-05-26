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

import hu.akarnokd.reactive4javaflow.*;
import hu.akarnokd.reactive4javaflow.functionals.AutoDisposable;
import hu.akarnokd.reactive4javaflow.impl.VH;
import java.lang.invoke.*;
import java.util.Objects;
import java.util.concurrent.*;

public final class ParallelSchedulerService implements SchedulerService, ThreadFactory, SchedulerMultiWorkerSupport {

    final int parallelism;

    final String namePrefix;

    final int priority;

    final boolean daemon;

    long index;

    static final VarHandle INDEX = VH.find(MethodHandles.lookup(), ParallelSchedulerService.class, "index", Long.TYPE);

    ScheduledExecutorService[] executors;

    static final VarHandle EXECUTORS = VH.find(MethodHandles.lookup(), ParallelSchedulerService.class, "executors", ScheduledExecutorService[].class);

    static final ScheduledExecutorService[] SHUTDOWN = new ScheduledExecutorService[0];

    static final ScheduledExecutorService STOPPED;

    int n;

    static {
        STOPPED = Executors.newScheduledThreadPool(0);
        STOPPED.shutdown();
    }

    public ParallelSchedulerService(int parallelism, String namePrefix, int priority, boolean daemon) {
        this.parallelism = parallelism;
        this.namePrefix = namePrefix;
        this.priority = priority;
        this.daemon = daemon;
        EXECUTORS.setRelease(this, create());
    }

    ScheduledExecutorService pick() {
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
    public AutoDisposable schedulePeriodically(Runnable task, long initialDelay, long period, TimeUnit unit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Worker worker() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void createWorkers(int number, WorkerCallback callback) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void start() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void shutdown() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ScheduledExecutorService[] create() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Thread newThread(Runnable r) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
