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
import hu.akarnokd.reactive4javaflow.impl.schedulers.PeriodicTask;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

public interface SchedulerService {

    default AutoDisposable schedule(Runnable task) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default AutoDisposable schedule(Runnable task, long delay, TimeUnit unit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default AutoDisposable schedulePeriodically(Runnable task, long initialDelay, long period, TimeUnit unit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Worker worker();

    default long now(TimeUnit unit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void start() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void shutdown() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    interface Worker extends AutoDisposable {

        default AutoDisposable schedule(Runnable task) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        AutoDisposable schedule(Runnable task, long delay, TimeUnit unit);

        default AutoDisposable schedulePeriodically(Runnable task, long initialDelay, long period, TimeUnit unit) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        default long now(TimeUnit unit) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    AutoDisposable REJECTED = new Rejected();
}
