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
import hu.akarnokd.reactive4javaflow.disposables.SequentialAutoDisposable;
import hu.akarnokd.reactive4javaflow.functionals.AutoDisposable;
import hu.akarnokd.reactive4javaflow.impl.util.OpenHashSet;
import java.util.Objects;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;
import java.util.concurrent.locks.*;

/**
 * A Scheduler that uses the current thread, in an event-loop and
 * blocking fashion to execute actions.
 * <p>
 * Use the {@link #start()} to start waiting for tasks (from other
 * threads) or {@link #execute(Runnable)} to start with a first action.
 * <pre><code>
 * public static void main(String[] args) {
 *     BlockingScheduler scheduler = new BlockingScheduler();
 *     scheduler.execute(() -&gt; {
 *         // This executes in the blocking event loop.
 *         // Usually the rest of the "main" method should
 *         // be moved here.
 *
 *         someApi.methodCall()
 *           .subscribeOn(Schedulers.io())
 *           .observeOn(scheduler)
 *           .subscribe(v -&gt; { /* on the main thread *&#47; });
 *     });
 * }
 * </code></pre>
 *
 * In the example code above, {@code observeOn(scheduler)} will execute
 * on the main thread of the Java application.
 */
public final class BlockingSchedulerService implements SchedulerService {

    static final Runnable SHUTDOWN = () -> {
    };

    final ConcurrentLinkedQueue<Runnable> queue;

    final AtomicLong wip;

    final Lock lock;

    final Condition condition;

    final AtomicBoolean running;

    final AtomicBoolean shutdown;

    final SchedulerService timedHelper;

    volatile Thread thread;

    public BlockingSchedulerService() {
        this.queue = new ConcurrentLinkedQueue<>();
        this.lock = new ReentrantLock();
        this.condition = this.lock.newCondition();
        this.running = new AtomicBoolean();
        this.shutdown = new AtomicBoolean();
        this.wip = new AtomicLong();
        this.timedHelper = SchedulerServices.single();
    }

    /**
     * {@inheritDoc}
     * <p>
     * This method will block until the {@link #shutdown()} is invoked.
     * @see #execute(Runnable)
     */
    @Override
    public void start() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Begin executing the blocking event loop with the given initial action
     * (usually contain the rest of the 'main' method).
     * <p>
     * This method will block until the {@link #shutdown()} is invoked.
     * @param action the action to execute
     */
    public void execute(Runnable action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void drainLoop() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void cancelAll() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public AutoDisposable schedule(Runnable run, long delay, TimeUnit unit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void shutdown() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void enqueue(Runnable action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Worker worker() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static final int READY = 0;

    static final int RUNNING = 1;

    static final int INTERRUPTING = 2;

    static final int INTERRUPTED = 3;

    static final int FINISHED = 4;

    static final int CANCELLED = 5;

    final class BlockingDirectTask extends AtomicInteger implements Runnable, AutoDisposable {

        private static final long serialVersionUID = -9165914884456950194L;

        final Runnable task;

        BlockingDirectTask(Runnable task) {
            this.task = task;
        }

        @Override
        public void run() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void close() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    final class BlockingWorker implements SchedulerService.Worker {

        volatile boolean closed;

        OpenHashSet<AutoDisposable> tasks;

        BlockingWorker() {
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

        final class BlockingTask extends AtomicInteger implements Runnable, AutoDisposable {

            private static final long serialVersionUID = -9165914884456950194L;

            final Runnable task;

            BlockingTask(Runnable task) {
                this.task = task;
            }

            @Override
            public void run() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public void close() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
    }
}
