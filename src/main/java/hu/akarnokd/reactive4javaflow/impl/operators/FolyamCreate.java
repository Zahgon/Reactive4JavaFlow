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
import hu.akarnokd.reactive4javaflow.functionals.CheckedConsumer;
import hu.akarnokd.reactive4javaflow.fused.FusedSubscription;
import hu.akarnokd.reactive4javaflow.impl.*;
import hu.akarnokd.reactive4javaflow.impl.util.SpscLinkedArrayQueue;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.Flow;

public final class FolyamCreate<T> extends Folyam<T> {

    final CheckedConsumer<? super FolyamEmitter<T>> onSubscribe;

    final BackpressureHandling mode;

    public FolyamCreate(CheckedConsumer<? super FolyamEmitter<T>> onSubscribe, BackpressureHandling mode) {
        this.onSubscribe = onSubscribe;
        this.mode = mode;
    }

    @Override
    protected void subscribeActual(FolyamSubscriber<? super T> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*
    public static <T> FolyamEmitter<T> createBufferedEmitter(FolyamSubscriber<? super T> subscriber, int capacityHint) {
        return new BufferFolyamEmitter<>(subscriber, capacityHint);
    }
    */
    static abstract class AbstractFolyamEmitter<T> implements FolyamEmitter<T>, Flow.Subscription {

        AutoCloseable resource;

        static final VarHandle RESOURCE = VH.find(MethodHandles.lookup(), AbstractFolyamEmitter.class, "resource", AutoCloseable.class);

        @Override
        public void setResource(AutoCloseable resource) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isCancelled() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void cancel() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public FolyamEmitter<T> serialized() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public final void onError(Throwable ex) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class SerializedFolyamEmitter<T> implements FolyamEmitter<T> {

        final AbstractFolyamEmitter<T> actual;

        boolean emitting;

        boolean missed;

        List<T> queue;

        Throwable error;

        boolean done;

        SerializedFolyamEmitter(AbstractFolyamEmitter<T> actual) {
            this.actual = actual;
        }

        @Override
        public long requested() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public FolyamEmitter<T> serialized() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void onNext(T item) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void onComplete() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean tryOnError(Throwable ex) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void onError(Throwable ex) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isCancelled() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void setResource(AutoCloseable resource) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static abstract class AbstractBackpressuredFolyamEmitter<T> extends AbstractFolyamEmitter<T> {

        final FolyamSubscriber<? super T> subscriber;

        long requested;

        static final VarHandle REQUESTED = VH.find(MethodHandles.lookup(), AbstractBackpressuredFolyamEmitter.class, "requested", Long.TYPE);

        AbstractBackpressuredFolyamEmitter(FolyamSubscriber<? super T> subscriber) {
            this.subscriber = subscriber;
        }

        @Override
        public final long requested() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void request(long n) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean tryOnError(Throwable ex) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void onComplete() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class MissingFolyamEmitter<T> extends AbstractBackpressuredFolyamEmitter<T> {

        MissingFolyamEmitter(FolyamSubscriber<? super T> subscriber) {
            super(subscriber);
        }

        @Override
        public void onNext(T item) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class DropFolyamEmitter<T> extends AbstractBackpressuredFolyamEmitter<T> {

        long emitted;

        DropFolyamEmitter(FolyamSubscriber<? super T> subscriber) {
            super(subscriber);
        }

        @Override
        public void onNext(T item) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class ErrorFolyamEmitter<T> extends AbstractBackpressuredFolyamEmitter<T> {

        long emitted;

        ErrorFolyamEmitter(FolyamSubscriber<? super T> subscriber) {
            super(subscriber);
        }

        @Override
        public void onNext(T item) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static abstract class AbstractBufferingFolyamEmitter<T> extends AbstractBackpressuredFolyamEmitter<T> {

        int wip;

        static final VarHandle WIP = VH.find(MethodHandles.lookup(), AbstractBufferingFolyamEmitter.class, "wip", Integer.TYPE);

        Throwable error;

        boolean done;

        static final VarHandle DONE = VH.find(MethodHandles.lookup(), AbstractBufferingFolyamEmitter.class, "done", Boolean.TYPE);

        AutoCloseable toClose;

        volatile boolean cancelled;

        long emitted;

        AbstractBufferingFolyamEmitter(FolyamSubscriber<? super T> subscriber) {
            super(subscriber);
        }

        @Override
        public final void onNext(T item) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public final boolean tryOnError(Throwable ex) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public final void onComplete() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public final void cancel() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        abstract void cleanup();

        abstract void offerItem(T item);

        abstract void drain();

        final void closeResource() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class LatestFolyamEmitter<T> extends AbstractBufferingFolyamEmitter<T> {

        T item;

        static final VarHandle ITEM = VH.find(MethodHandles.lookup(), LatestFolyamEmitter.class, "item", Object.class);

        LatestFolyamEmitter(FolyamSubscriber<? super T> subscriber) {
            super(subscriber);
        }

        @Override
        void cleanup() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        void offerItem(T item) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        void drain() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class BufferFolyamEmitter<T> extends AbstractBufferingFolyamEmitter<T> implements FusedSubscription<T> {

        final PlainQueue<T> queue;

        boolean outputFused;

        BufferFolyamEmitter(FolyamSubscriber<? super T> subscriber, int capacityHint) {
            super(subscriber);
            this.queue = new SpscLinkedArrayQueue<>(capacityHint);
        }

        @Override
        void cleanup() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        void offerItem(T item) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        void drain() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void drainFused() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void drainNormal() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void request(long n) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int requestFusion(int mode) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public T poll() throws Throwable {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isEmpty() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void clear() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
