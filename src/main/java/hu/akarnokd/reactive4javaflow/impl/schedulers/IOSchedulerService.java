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
import hu.akarnokd.reactive4javaflow.impl.*;
import hu.akarnokd.reactive4javaflow.impl.util.OpenHashSet;
import java.lang.invoke.*;
import java.lang.ref.Cleaner;
import java.util.concurrent.*;

public final class IOSchedulerService implements SchedulerService, ThreadFactory {

    static final int CLEAR_PERIOD_SECONDS = 60;

    final String name;

    final int priority;

    final boolean daemon;

    IOPools current;

    static final VarHandle CURRENT = VH.find(MethodHandles.lookup(), IOSchedulerService.class, "current", IOPools.class);

    long index;

    static final VarHandle INDEX = VH.find(MethodHandles.lookup(), IOSchedulerService.class, "index", Long.TYPE);

    static final ScheduledExecutorService STOPPED;

    static {
        STOPPED = Executors.newScheduledThreadPool(0);
        STOPPED.shutdown();
    }

    public IOSchedulerService(String name, int priority, boolean daemon) {
        this.name = name;
        this.priority = priority;
        this.daemon = daemon;
        start();
    }

    @Override
    public void start() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void shutdown() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Worker worker() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    long nextIndex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Test support: clear and stop all queued executors immediately.
     */
    public void clear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Test support: returns the number of currently pooled executors.
     * @return the number of currently pooled executors
     */
    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static final class IOPools implements Runnable {

        final IOSchedulerService parent;

        final ScheduledExecutorService cleanupWorker;

        final String name;

        final ConcurrentLinkedQueue<PoolItem> queue;

        OpenHashSet<ScheduledExecutorService> all;

        volatile boolean shutdown;

        IOPools(IOSchedulerService parent, String name) {
            this.parent = parent;
            this.cleanupWorker = Executors.newScheduledThreadPool(1, r -> {
                Thread t = new Thread(r, name + ".Evictor");
                t.setDaemon(true);
                return t;
            });
            this.name = name;
            this.all = new OpenHashSet<>();
            this.queue = new ConcurrentLinkedQueue<>();
        }

        @Override
        public void run() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        synchronized int size() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void runNow(long time) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void start() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void shutdown() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        ScheduledExecutorService pick() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void putBack(ScheduledExecutorService exec) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        static final class PoolItem {

            final ScheduledExecutorService executor;

            final long timeout;

            PoolItem(ScheduledExecutorService executor, long timeout) {
                this.executor = executor;
                this.timeout = timeout;
            }
        }
    }

    @Override
    public Thread newThread(Runnable r) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static final class IOWorker extends ScheduledExecutorServiceWorker {

        final IOPools pools;

        final Cleaner.Cleanable cleanable;

        boolean once;

        static final VarHandle ONCE = VH.find(MethodHandles.lookup(), IOWorker.class, "once", boolean.class);

        public IOWorker(ScheduledExecutorService exec, IOPools pools) {
            super(exec);
            this.pools = pools;
            this.cleanable = CleanerHelper.register(this, new IOWorkerCleaner(exec, pools));
        }

        @Override
        public void close() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        static final class IOWorkerCleaner implements Runnable {

            final ScheduledExecutorService exec;

            final IOPools pools;

            IOWorkerCleaner(ScheduledExecutorService exec, IOPools pools) {
                this.exec = exec;
                this.pools = pools;
            }

            @Override
            public void run() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
    }
}
