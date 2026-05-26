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

import java.util.function.*;

@SuppressWarnings("rawtypes")
public final class FolyamPlugins {

    static volatile Consumer<? super Throwable> onError;

    static volatile BiFunction<? super Folyam, ? super FolyamSubscriber, ? extends FolyamSubscriber> folyamOnSubscribe;

    static volatile BiFunction<? super Esetleg, ? super FolyamSubscriber, ? extends FolyamSubscriber> esetlegOnSubscribe;

    static volatile BiFunction<? super ParallelFolyam, ? super FolyamSubscriber, ? extends FolyamSubscriber> parallelOnSubscribe;

    static volatile Function<? super Folyam, ? extends Folyam> folyamOnAssembly;

    static volatile Function<? super Esetleg, ? extends Esetleg> esetlegOnAssembly;

    static volatile Function<? super ParallelFolyam, ? extends ParallelFolyam> parallelOnAssembly;

    static volatile Function<? super ConnectableFolyam, ? extends ConnectableFolyam> connectableOnAssembly;

    static volatile Function<Supplier<SchedulerService>, SchedulerService> onInitSingleSchedulerService;

    static volatile Function<Supplier<SchedulerService>, SchedulerService> onInitComputationSchedulerService;

    static volatile Function<Supplier<SchedulerService>, SchedulerService> onInitIOSchedulerService;

    static volatile Function<Supplier<SchedulerService>, SchedulerService> onInitNewThreadSchedulerService;

    static volatile Function<SchedulerService, SchedulerService> onSingleSchedulerService;

    static volatile Function<SchedulerService, SchedulerService> onComputationSchedulerService;

    static volatile Function<SchedulerService, SchedulerService> onIOSchedulerService;

    static volatile Function<SchedulerService, SchedulerService> onNewThreadSchedulerService;

    private FolyamPlugins() {
        throw new IllegalStateException("No instances!");
    }

    public static int defaultBufferSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public static <T> FolyamSubscriber<? super T> onSubscribe(Folyam<T> parent, FolyamSubscriber<? super T> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public static <T> FolyamSubscriber<? super T> onSubscribe(Esetleg<T> parent, FolyamSubscriber<? super T> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public static <T> FolyamSubscriber<? super T> onSubscribe(ParallelFolyam<T> parent, FolyamSubscriber<? super T> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void reset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Folyam<T> onAssembly(Folyam<T> upstream) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Esetleg<T> onAssembly(Esetleg<T> upstream) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> ParallelFolyam<T> onAssembly(ParallelFolyam<T> upstream) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> ConnectableFolyam<T> onAssembly(ConnectableFolyam<T> upstream) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void onError(Throwable ex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void setOnError(Consumer<? super Throwable> handler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Consumer<? super Throwable> getOnError() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void handleFatal(Throwable ex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static BiFunction<? super Folyam, ? super FolyamSubscriber, ? extends FolyamSubscriber> getFolyamOnSubscribe() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void setFolyamOnSubscribe(BiFunction<? super Folyam, ? super FolyamSubscriber, ? extends FolyamSubscriber> folyamOnSubscribe) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static BiFunction<? super Esetleg, ? super FolyamSubscriber, ? extends FolyamSubscriber> getEsetlegOnSubscribe() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void setEsetlegOnSubscribe(BiFunction<? super Esetleg, ? super FolyamSubscriber, ? extends FolyamSubscriber> esetlegOnSubscribe) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static BiFunction<? super ParallelFolyam, ? super FolyamSubscriber, ? extends FolyamSubscriber> getParallelOnSubscribe() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void setParallelOnSubscribe(BiFunction<? super ParallelFolyam, ? super FolyamSubscriber, ? extends FolyamSubscriber> parallelOnSubscribe) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Function<? super Folyam, ? extends Folyam> getFolyamOnAssembly() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void setFolyamOnAssembly(Function<? super Folyam, ? extends Folyam> folyamOnAssembly) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Function<? super Esetleg, ? extends Esetleg> getEsetlegOnAssembly() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void setEsetlegOnAssembly(Function<? super Esetleg, ? extends Esetleg> esetlegOnAssembly) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Function<? super ParallelFolyam, ? extends ParallelFolyam> getParallelOnAssembly() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void setParallelOnAssembly(Function<? super ParallelFolyam, ? extends ParallelFolyam> parallelOnAssembly) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Function<? super ConnectableFolyam, ? extends ConnectableFolyam> getConnectableOnAssembly() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void setConnectableOnAssembly(Function<? super ConnectableFolyam, ? extends ConnectableFolyam> connectableOnAssembly) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Function<Supplier<SchedulerService>, SchedulerService> getOnInitSingleSchedulerService() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void setOnInitSingleSchedulerService(Function<Supplier<SchedulerService>, SchedulerService> onInitSingleSchedulerService) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Function<Supplier<SchedulerService>, SchedulerService> getOnInitComputationSchedulerService() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void setOnInitComputationSchedulerService(Function<Supplier<SchedulerService>, SchedulerService> onInitComputationSchedulerService) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Function<Supplier<SchedulerService>, SchedulerService> getOnInitIOSchedulerService() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void setOnInitIOSchedulerService(Function<Supplier<SchedulerService>, SchedulerService> onInitIOSchedulerService) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Function<Supplier<SchedulerService>, SchedulerService> getOnInitNewThreadSchedulerService() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void setOnInitNewThreadSchedulerService(Function<Supplier<SchedulerService>, SchedulerService> onInitNewThreadSchedulerService) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Function<SchedulerService, SchedulerService> getOnSingleSchedulerService() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void setOnSingleSchedulerService(Function<SchedulerService, SchedulerService> onSingleSchedulerService) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Function<SchedulerService, SchedulerService> getOnComputationSchedulerService() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void setOnComputationSchedulerService(Function<SchedulerService, SchedulerService> onComputationSchedulerService) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Function<SchedulerService, SchedulerService> getOnIOSchedulerService() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void setOnIOSchedulerService(Function<SchedulerService, SchedulerService> onIOSchedulerService) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Function<SchedulerService, SchedulerService> getOnNewThreadSchedulerService() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void setOnNewThreadSchedulerService(Function<SchedulerService, SchedulerService> onNewThreadSchedulerService) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
