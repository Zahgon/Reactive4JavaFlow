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

import hu.akarnokd.reactive4javaflow.impl.schedulers.*;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.function.*;

public final class SchedulerServices {

    private SchedulerServices() {
        throw new IllegalStateException("No instances!");
    }

    static final SchedulerService SINGLE;

    static final SchedulerService COMPUTATION;

    static final SchedulerService IO;

    static final SchedulerService NEW_THREAD;

    static final SchedulerService TRAMPOLINE;

    static final class SingleHolder {

        private SingleHolder() {
            throw new IllegalStateException("No instances!");
        }

        static final SchedulerService INSTANCE = new SingleSchedulerService("Reactive4JavaFlow.Single", Thread.NORM_PRIORITY, true);
    }

    static final class ComputationHolder {

        private ComputationHolder() {
            throw new IllegalStateException("No instances!");
        }

        static final SchedulerService INSTANCE = new ParallelSchedulerService(Runtime.getRuntime().availableProcessors(), "Reactive4JavaFlow.CPU", Thread.NORM_PRIORITY, true);
    }

    static final class IOHolder {

        private IOHolder() {
            throw new IllegalStateException("No instances!");
        }

        static final SchedulerService INSTANCE = new IOSchedulerService("Reactive4JavaFlow.IO", Thread.NORM_PRIORITY, true);
    }

    static final class NewThreadHolder {

        private NewThreadHolder() {
            throw new IllegalStateException("No instances!");
        }

        static final SchedulerService INSTANCE = new NewThreadSchedulerService("Reactive4JavaFlow.NewThread", Thread.NORM_PRIORITY, true);
    }

    static {
        TRAMPOLINE = new TrampolineSchedulerService();
        Function<Supplier<SchedulerService>, SchedulerService> init;
        SchedulerService scheduler;
        init = FolyamPlugins.onInitSingleSchedulerService;
        if (init == null) {
            init = Supplier::get;
        }
        SINGLE = Objects.requireNonNull(init.apply(() -> SingleHolder.INSTANCE), "Single SchedulerService initialized to null");
        init = FolyamPlugins.onInitComputationSchedulerService;
        if (init == null) {
            init = Supplier::get;
        }
        COMPUTATION = Objects.requireNonNull(init.apply(() -> ComputationHolder.INSTANCE), "Computation SchedulerService initialized to null");
        init = FolyamPlugins.onInitIOSchedulerService;
        if (init == null) {
            init = Supplier::get;
        }
        IO = Objects.requireNonNull(init.apply(() -> IOHolder.INSTANCE), "IO SchedulerService initialized to null");
        init = FolyamPlugins.onInitNewThreadSchedulerService;
        if (init == null) {
            init = Supplier::get;
        }
        NEW_THREAD = Objects.requireNonNull(init.apply(() -> NewThreadHolder.INSTANCE), "NewThread SchedulerService initialized to null");
    }

    public static SchedulerService single() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SchedulerService computation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SchedulerService io() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SchedulerService newThread() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SchedulerService trampoline() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void start() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void shutdown() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SchedulerService newSingle(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SchedulerService newSingle(String name, int priority, boolean daemon) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SchedulerService newParallel(int parallelism, String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SchedulerService newParallel(int parallelism, String name, int priority, boolean daemon) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SchedulerService newIO(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SchedulerService newIO(String name, int priority, boolean daemon) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SchedulerService newThread(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SchedulerService newThread(String name, int priority, boolean daemon) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SchedulerService newShared(SchedulerService.Worker worker) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SchedulerService newExecutor(Executor exec) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SchedulerService newExecutor(Executor exec, boolean trampoline) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static BlockingSchedulerService newBlocking() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
