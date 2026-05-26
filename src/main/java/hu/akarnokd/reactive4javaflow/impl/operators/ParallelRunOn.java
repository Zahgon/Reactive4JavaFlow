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
package hu.akarnokd.reactive4javaflow.impl.operators;

import hu.akarnokd.reactive4javaflow.*;
import hu.akarnokd.reactive4javaflow.fused.ConditionalSubscriber;
import hu.akarnokd.reactive4javaflow.impl.SubscriptionHelper;
import hu.akarnokd.reactive4javaflow.impl.schedulers.SchedulerMultiWorkerSupport;
import hu.akarnokd.reactive4javaflow.impl.util.SpscArrayQueue;
import java.util.concurrent.Flow;
import java.util.concurrent.atomic.*;

/**
 * Ensures each 'rail' from upstream runs on a Worker from a Scheduler.
 *
 * @param <T> the value type
 */
public final class ParallelRunOn<T> extends ParallelFolyam<T> {

    final ParallelFolyam<? extends T> source;

    final SchedulerService scheduler;

    final int prefetch;

    public ParallelRunOn(ParallelFolyam<? extends T> parent, SchedulerService scheduler, int prefetch) {
        this.source = parent;
        this.scheduler = scheduler;
        this.prefetch = prefetch;
    }

    @Override
    public void subscribeActual(FolyamSubscriber<? super T>[] subscribers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void createSubscriber(int i, FolyamSubscriber<? super T>[] subscribers, FolyamSubscriber<T>[] parents, SchedulerService.Worker worker) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    final class MultiWorkerCallback implements SchedulerMultiWorkerSupport.WorkerCallback {

        final FolyamSubscriber<? super T>[] subscribers;

        final FolyamSubscriber<T>[] parents;

        MultiWorkerCallback(FolyamSubscriber<? super T>[] subscribers, FolyamSubscriber<T>[] parents) {
            this.subscribers = subscribers;
            this.parents = parents;
        }

        @Override
        public void onWorker(int i, SchedulerService.Worker w) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    @Override
    public int parallelism() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    abstract static class BaseRunOnSubscriber<T> extends AtomicInteger implements FolyamSubscriber<T>, Flow.Subscription, Runnable {

        private static final long serialVersionUID = 9222303586456402150L;

        final int prefetch;

        final int limit;

        final SpscArrayQueue<T> queue;

        final SchedulerService.Worker worker;

        Flow.Subscription s;

        volatile boolean done;

        Throwable error;

        final AtomicLong requested = new AtomicLong();

        volatile boolean cancelled;

        int consumed;

        BaseRunOnSubscriber(int prefetch, SpscArrayQueue<T> queue, SchedulerService.Worker worker) {
            this.prefetch = prefetch;
            this.queue = queue;
            this.limit = prefetch - (prefetch >> 2);
            this.worker = worker;
        }

        @Override
        public final void onNext(T t) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public final void onError(Throwable t) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public final void onComplete() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public final void request(long n) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public final void cancel() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        final void schedule() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class RunOnSubscriber<T> extends BaseRunOnSubscriber<T> {

        private static final long serialVersionUID = 1075119423897941642L;

        final FolyamSubscriber<? super T> actual;

        RunOnSubscriber(FolyamSubscriber<? super T> actual, int prefetch, SpscArrayQueue<T> queue, SchedulerService.Worker worker) {
            super(prefetch, queue, worker);
            this.actual = actual;
        }

        @Override
        public void onSubscribe(Flow.Subscription s) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void run() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class RunOnConditionalSubscriber<T> extends BaseRunOnSubscriber<T> {

        private static final long serialVersionUID = 1075119423897941642L;

        final ConditionalSubscriber<? super T> actual;

        RunOnConditionalSubscriber(ConditionalSubscriber<? super T> actual, int prefetch, SpscArrayQueue<T> queue, SchedulerService.Worker worker) {
            super(prefetch, queue, worker);
            this.actual = actual;
        }

        @Override
        public void onSubscribe(Flow.Subscription s) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void run() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
