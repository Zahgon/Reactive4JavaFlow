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
import hu.akarnokd.reactive4javaflow.impl.*;
import java.lang.invoke.*;
import java.lang.ref.Cleaner;
import java.util.concurrent.*;

public final class NewThreadSchedulerService implements SchedulerService, ThreadFactory {

    final String namePrefix;

    final int priority;

    final boolean daemon;

    long index;

    static final VarHandle INDEX = VH.find(MethodHandles.lookup(), NewThreadSchedulerService.class, "index", Long.TYPE);

    public NewThreadSchedulerService(String namePrefix, int priority, boolean daemon) {
        this.namePrefix = namePrefix;
        this.priority = priority;
        this.daemon = daemon;
    }

    @Override
    public Worker worker() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Thread newThread(Runnable r) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static final class NewThreadWorker extends ScheduledExecutorServiceWorker {

        final Cleaner.Cleanable cleanable;

        static final class CleanupNewThreadWorker implements Runnable {

            final ScheduledExecutorService exec;

            CleanupNewThreadWorker(ScheduledExecutorService exec) {
                this.exec = exec;
            }

            @Override
            public void run() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }

        public NewThreadWorker(ScheduledExecutorService exec) {
            super(exec);
            cleanable = CleanerHelper.register(this, new CleanupNewThreadWorker(exec));
        }

        @Override
        public void close() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
