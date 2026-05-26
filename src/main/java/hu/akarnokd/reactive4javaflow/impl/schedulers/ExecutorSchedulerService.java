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
import hu.akarnokd.reactive4javaflow.impl.util.OpenHashSet;
import java.lang.invoke.*;
import java.util.Queue;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;

public final class ExecutorSchedulerService implements SchedulerService {

    final Executor executor;

    final boolean trampoline;

    static ScheduledExecutorService timedHelper;

    static final VarHandle TIMED_HELPER = VH.findStatic(MethodHandles.lookup(), ExecutorSchedulerService.class, "timedHelper", ScheduledExecutorService.class);

    static final ScheduledExecutorService SHUTDOWN;

    static final Future<?> CANCELLED;

    static {
        SHUTDOWN = Executors.newScheduledThreadPool(0);
        SHUTDOWN.shutdown();
        CANCELLED = new FutureTask<>(() -> null);
        timedHelper = SHUTDOWN;
        startTimedHelpers();
    }

    public static void startTimedHelpers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void shutdownTimedHelpers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ExecutorSchedulerService(Executor executor, boolean trampoline) {
        this.executor = executor;
        this.trampoline = trampoline;
    }

    @Override
    public AutoDisposable schedule(Runnable task) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ScheduledExecutorService timedHelper() {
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

    static final class ExecutorDirectTask extends AtomicReference<Runnable> implements Runnable, AutoDisposable {

        ExecutorDirectTask(Runnable run) {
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
    }

    static final class DoubleFuture implements AutoDisposable {

        Future<?> first;

        static final VarHandle FIRST = VH.find(MethodHandles.lookup(), DoubleFuture.class, "first", Future.class);

        Future<?> next;

        static final VarHandle NEXT = VH.find(MethodHandles.lookup(), DoubleFuture.class, "next", Future.class);

        @Override
        public void close() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void setFirst(Future<?> f) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void setNext(Future<?> f) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class ExecutorDirectTimedTask extends AtomicReference<Runnable> implements Runnable, AutoDisposable {

        Future<?> first;

        static final VarHandle FIRST = VH.find(MethodHandles.lookup(), ExecutorDirectTimedTask.class, "first", Future.class);

        ExecutorDirectTimedTask(Runnable run) {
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

        void setFirst(Future<?> f) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class ExecutorPlainWorker implements SchedulerService.Worker, Consumer<AutoDisposable> {

        final Executor executor;

        OpenHashSet<AutoDisposable> tasks;

        volatile boolean closed;

        ExecutorPlainWorker(Executor executor) {
            this.executor = executor;
            this.tasks = new OpenHashSet<>();
        }

        boolean add(AutoDisposable d) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void accept(AutoDisposable d) {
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
        public void close() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        static final class ExecutorWorkerTask extends AtomicReference<Runnable> implements Runnable, AutoDisposable {

            Consumer<AutoDisposable> worker;

            static final VarHandle WORKER = VH.find(MethodHandles.lookup(), ExecutorWorkerTask.class, "worker", Consumer.class);

            ExecutorWorkerTask(Runnable run, Consumer<AutoDisposable> worker) {
                this.worker = worker;
                setRelease(run);
            }

            @Override
            @SuppressWarnings("unchecked")
            public void close() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            @SuppressWarnings("unchecked")
            public void run() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }

        static final class ExecutorWorkerTimedTask extends AtomicReference<Runnable> implements Runnable, AutoDisposable {

            Consumer<AutoDisposable> worker;

            static final VarHandle WORKER = VH.find(MethodHandles.lookup(), ExecutorWorkerTimedTask.class, "worker", Consumer.class);

            Future<?> first;

            static final VarHandle FIRST = VH.find(MethodHandles.lookup(), ExecutorWorkerTimedTask.class, "first", Future.class);

            ExecutorWorkerTimedTask(Runnable run, Consumer<AutoDisposable> worker) {
                this.worker = worker;
                setRelease(run);
            }

            @SuppressWarnings("unchecked")
            @Override
            public void close() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @SuppressWarnings("unchecked")
            @Override
            public void run() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            void setFirst(Future<?> f) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }

        static final class ExecutorWorkerTimedTaskServiced extends AtomicReference<Runnable> implements Callable<Void>, AutoDisposable {

            Consumer<AutoDisposable> worker;

            static final VarHandle WORKER = VH.find(MethodHandles.lookup(), ExecutorWorkerTimedTaskServiced.class, "worker", Consumer.class);

            Future<?> first;

            static final VarHandle FIRST = VH.find(MethodHandles.lookup(), ExecutorWorkerTimedTaskServiced.class, "first", Future.class);

            Future<?> next;

            static final VarHandle NEXT = VH.find(MethodHandles.lookup(), ExecutorWorkerTimedTaskServiced.class, "next", Future.class);

            ExecutorWorkerTimedTaskServiced(Runnable run, Consumer<AutoDisposable> worker) {
                this.worker = worker;
                setRelease(run);
            }

            @SuppressWarnings("unchecked")
            @Override
            public void close() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @SuppressWarnings("unchecked")
            @Override
            public Void call() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            void setFirst(Future<?> f) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            void setNext(Future<?> f) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
    }

    static final class ExecutorTrampolinedWorker implements SchedulerService.Worker, Runnable, Callable<Void>, Consumer<AutoDisposable> {

        final Executor executor;

        long wip;

        static final VarHandle WIP = VH.find(MethodHandles.lookup(), ExecutorTrampolinedWorker.class, "wip", Long.TYPE);

        final ConcurrentLinkedQueue<Runnable> queue;

        OpenHashSet<AutoDisposable> tasks;

        volatile boolean closed;

        ExecutorTrampolinedWorker(Executor executor) {
            this.executor = executor;
            this.queue = new ConcurrentLinkedQueue<>();
            this.tasks = new OpenHashSet<>();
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
        public void accept(AutoDisposable d) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        protected boolean add(AutoDisposable d) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void schedule() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void run() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Void call() throws Exception {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void close() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        static final class ExecutorWorkerTask extends AtomicReference<Runnable> implements Runnable, AutoDisposable {

            Consumer<AutoDisposable> worker;

            static final VarHandle WORKER = VH.find(MethodHandles.lookup(), ExecutorWorkerTask.class, "worker", Consumer.class);

            ExecutorWorkerTask(Runnable run, Consumer<AutoDisposable> worker) {
                this.worker = worker;
                setRelease(run);
            }

            @Override
            @SuppressWarnings("unchecked")
            public void close() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            @SuppressWarnings("unchecked")
            public void run() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }

        static final class ExecutorWorkerTimedTask extends AtomicReference<Runnable> implements Runnable, AutoDisposable {

            Consumer<AutoDisposable> worker;

            static final VarHandle WORKER = VH.find(MethodHandles.lookup(), ExecutorWorkerTimedTask.class, "worker", Consumer.class);

            Future<?> first;

            static final VarHandle FIRST = VH.find(MethodHandles.lookup(), ExecutorWorkerTimedTask.class, "first", Future.class);

            ExecutorWorkerTimedTask(Runnable run, Consumer<AutoDisposable> worker) {
                this.worker = worker;
                setRelease(run);
            }

            @Override
            @SuppressWarnings("unchecked")
            public void close() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            @SuppressWarnings("unchecked")
            public void run() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            void setFirst(Future<?> f) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
    }
}
