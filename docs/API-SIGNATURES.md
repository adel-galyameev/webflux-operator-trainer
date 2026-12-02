# Публичные сигнатуры Reactor 3.8.7

Снято с закреплённого reactor-core.jar через javap. Перегрузки перечислены для самостоятельного углубления; обязательные задания сгруппированы по именам.

## Mono

### and

[Задание](mono/and.md)

```java
public final reactor.core.publisher.Mono<java.lang.Void> and(org.reactivestreams.Publisher<?>);
```

### as

[Задание](mono/as.md)

```java
public final <P> P as(java.util.function.Function<? super reactor.core.publisher.Mono<T>, P>);
```

### block

[Задание](mono/block.md)

```java
public T block();
public T block(java.time.Duration);
```

### blockOptional

[Задание](mono/blockOptional.md)

```java
public java.util.Optional<T> blockOptional();
public java.util.Optional<T> blockOptional(java.time.Duration);
```

### cache

[Задание](mono/cache.md)

```java
public final reactor.core.publisher.Mono<T> cache();
public final reactor.core.publisher.Mono<T> cache(java.time.Duration);
public final reactor.core.publisher.Mono<T> cache(java.time.Duration, reactor.core.scheduler.Scheduler);
public final reactor.core.publisher.Mono<T> cache(java.util.function.Function<? super T, java.time.Duration>, java.util.function.Function<java.lang.Throwable, java.time.Duration>, java.util.function.Supplier<java.time.Duration>);
public final reactor.core.publisher.Mono<T> cache(java.util.function.Function<? super T, java.time.Duration>, java.util.function.Function<java.lang.Throwable, java.time.Duration>, java.util.function.Supplier<java.time.Duration>, reactor.core.scheduler.Scheduler);
```

### cacheInvalidateIf

[Задание](mono/cacheInvalidateIf.md)

```java
public final reactor.core.publisher.Mono<T> cacheInvalidateIf(java.util.function.Predicate<? super T>);
```

### cacheInvalidateWhen

[Задание](mono/cacheInvalidateWhen.md)

```java
public final reactor.core.publisher.Mono<T> cacheInvalidateWhen(java.util.function.Function<? super T, reactor.core.publisher.Mono<java.lang.Void>>);
public final reactor.core.publisher.Mono<T> cacheInvalidateWhen(java.util.function.Function<? super T, reactor.core.publisher.Mono<java.lang.Void>>, java.util.function.Consumer<? super T>);
```

### cancelOn

[Задание](mono/cancelOn.md)

```java
public final reactor.core.publisher.Mono<T> cancelOn(reactor.core.scheduler.Scheduler);
```

### cast

[Задание](mono/cast.md)

```java
public final <E> reactor.core.publisher.Mono<E> cast(java.lang.Class<E>);
```

### checkpoint

[Задание](mono/checkpoint.md)

```java
public final reactor.core.publisher.Mono<T> checkpoint();
public final reactor.core.publisher.Mono<T> checkpoint(java.lang.String);
public final reactor.core.publisher.Mono<T> checkpoint(java.lang.String, boolean);
```

### concatWith

[Задание](mono/concatWith.md)

```java
public final reactor.core.publisher.Flux<T> concatWith(org.reactivestreams.Publisher<? extends T>);
```

### contextCapture

[Задание](mono/contextCapture.md)

```java
public final reactor.core.publisher.Mono<T> contextCapture();
```

### contextWrite

[Задание](mono/contextWrite.md)

```java
public final reactor.core.publisher.Mono<T> contextWrite(reactor.util.context.ContextView);
public final reactor.core.publisher.Mono<T> contextWrite(java.util.function.Function<reactor.util.context.Context, reactor.util.context.Context>);
```

### create

[Задание](mono/create.md)

```java
public static <T> reactor.core.publisher.Mono<T> create(java.util.function.Consumer<reactor.core.publisher.MonoSink<T>>);
```

### defaultIfEmpty

[Задание](mono/defaultIfEmpty.md)

```java
public final reactor.core.publisher.Mono<T> defaultIfEmpty(T);
```

### defer

[Задание](mono/defer.md)

```java
public static <T> reactor.core.publisher.Mono<T> defer(java.util.function.Supplier<? extends reactor.core.publisher.Mono<? extends T>>);
```

### deferContextual

[Задание](mono/deferContextual.md)

```java
public static <T> reactor.core.publisher.Mono<T> deferContextual(java.util.function.Function<reactor.util.context.ContextView, ? extends reactor.core.publisher.Mono<? extends T>>);
```

### delay

[Задание](mono/delay.md)

```java
public static reactor.core.publisher.Mono<java.lang.Long> delay(java.time.Duration);
public static reactor.core.publisher.Mono<java.lang.Long> delay(java.time.Duration, reactor.core.scheduler.Scheduler);
```

### delayElement

[Задание](mono/delayElement.md)

```java
public final reactor.core.publisher.Mono<T> delayElement(java.time.Duration);
public final reactor.core.publisher.Mono<T> delayElement(java.time.Duration, reactor.core.scheduler.Scheduler);
```

### delaySubscription

[Задание](mono/delaySubscription.md)

```java
public final reactor.core.publisher.Mono<T> delaySubscription(java.time.Duration);
public final reactor.core.publisher.Mono<T> delaySubscription(java.time.Duration, reactor.core.scheduler.Scheduler);
public final <U> reactor.core.publisher.Mono<T> delaySubscription(org.reactivestreams.Publisher<U>);
```

### delayUntil

[Задание](mono/delayUntil.md)

```java
public final reactor.core.publisher.Mono<T> delayUntil(java.util.function.Function<? super T, ? extends org.reactivestreams.Publisher<?>>);
```

### dematerialize

[Задание](mono/dematerialize.md)

```java
public final <X> reactor.core.publisher.Mono<X> dematerialize();
```

### doAfterTerminate

[Задание](mono/doAfterTerminate.md)

```java
public final reactor.core.publisher.Mono<T> doAfterTerminate(java.lang.Runnable);
```

### doFinally

[Задание](mono/doFinally.md)

```java
public final reactor.core.publisher.Mono<T> doFinally(java.util.function.Consumer<reactor.core.publisher.SignalType>);
```

### doFirst

[Задание](mono/doFirst.md)

```java
public final reactor.core.publisher.Mono<T> doFirst(java.lang.Runnable);
```

### doOnCancel

[Задание](mono/doOnCancel.md)

```java
public final reactor.core.publisher.Mono<T> doOnCancel(java.lang.Runnable);
```

### doOnDiscard

[Задание](mono/doOnDiscard.md)

```java
public final <R> reactor.core.publisher.Mono<T> doOnDiscard(java.lang.Class<R>, java.util.function.Consumer<? super R>);
```

### doOnEach

[Задание](mono/doOnEach.md)

```java
public final reactor.core.publisher.Mono<T> doOnEach(java.util.function.Consumer<? super reactor.core.publisher.Signal<T>>);
```

### doOnError

[Задание](mono/doOnError.md)

```java
public final reactor.core.publisher.Mono<T> doOnError(java.util.function.Consumer<? super java.lang.Throwable>);
public final <E extends java.lang.Throwable> reactor.core.publisher.Mono<T> doOnError(java.lang.Class<E>, java.util.function.Consumer<? super E>);
public final reactor.core.publisher.Mono<T> doOnError(java.util.function.Predicate<? super java.lang.Throwable>, java.util.function.Consumer<? super java.lang.Throwable>);
```

### doOnNext

[Задание](mono/doOnNext.md)

```java
public final reactor.core.publisher.Mono<T> doOnNext(java.util.function.Consumer<? super T>);
```

### doOnRequest

[Задание](mono/doOnRequest.md)

```java
public final reactor.core.publisher.Mono<T> doOnRequest(java.util.function.LongConsumer);
```

### doOnSubscribe

[Задание](mono/doOnSubscribe.md)

```java
public final reactor.core.publisher.Mono<T> doOnSubscribe(java.util.function.Consumer<? super org.reactivestreams.Subscription>);
```

### doOnSuccess

[Задание](mono/doOnSuccess.md)

```java
public final reactor.core.publisher.Mono<T> doOnSuccess(java.util.function.Consumer<? super T>);
```

### doOnTerminate

[Задание](mono/doOnTerminate.md)

```java
public final reactor.core.publisher.Mono<T> doOnTerminate(java.lang.Runnable);
```

### elapsed

[Задание](mono/elapsed.md)

```java
public final reactor.core.publisher.Mono<reactor.util.function.Tuple2<java.lang.Long, T>> elapsed();
public final reactor.core.publisher.Mono<reactor.util.function.Tuple2<java.lang.Long, T>> elapsed(reactor.core.scheduler.Scheduler);
```

### empty

[Задание](mono/empty.md)

```java
public static <T> reactor.core.publisher.Mono<T> empty();
```

### error

[Задание](mono/error.md)

```java
public static <T> reactor.core.publisher.Mono<T> error(java.lang.Throwable);
public static <T> reactor.core.publisher.Mono<T> error(java.util.function.Supplier<? extends java.lang.Throwable>);
```

### expand

[Задание](mono/expand.md)

```java
public final reactor.core.publisher.Flux<T> expand(java.util.function.Function<? super T, ? extends org.reactivestreams.Publisher<? extends T>>, int);
public final reactor.core.publisher.Flux<T> expand(java.util.function.Function<? super T, ? extends org.reactivestreams.Publisher<? extends T>>);
```

### expandDeep

[Задание](mono/expandDeep.md)

```java
public final reactor.core.publisher.Flux<T> expandDeep(java.util.function.Function<? super T, ? extends org.reactivestreams.Publisher<? extends T>>, int);
public final reactor.core.publisher.Flux<T> expandDeep(java.util.function.Function<? super T, ? extends org.reactivestreams.Publisher<? extends T>>);
```

### filter

[Задание](mono/filter.md)

```java
public final reactor.core.publisher.Mono<T> filter(java.util.function.Predicate<? super T>);
```

### filterWhen

[Задание](mono/filterWhen.md)

```java
public final reactor.core.publisher.Mono<T> filterWhen(java.util.function.Function<? super T, ? extends org.reactivestreams.Publisher<java.lang.Boolean>>);
```

### first

[Задание](mono/first.md)

```java
public static <T> reactor.core.publisher.Mono<T> first(reactor.core.publisher.Mono<? extends T>...);
public static <T> reactor.core.publisher.Mono<T> first(java.lang.Iterable<? extends reactor.core.publisher.Mono<? extends T>>);
```

### firstWithSignal

[Задание](mono/firstWithSignal.md)

```java
public static <T> reactor.core.publisher.Mono<T> firstWithSignal(reactor.core.publisher.Mono<? extends T>...);
public static <T> reactor.core.publisher.Mono<T> firstWithSignal(java.lang.Iterable<? extends reactor.core.publisher.Mono<? extends T>>);
```

### firstWithValue

[Задание](mono/firstWithValue.md)

```java
public static <T> reactor.core.publisher.Mono<T> firstWithValue(java.lang.Iterable<? extends reactor.core.publisher.Mono<? extends T>>);
public static <T> reactor.core.publisher.Mono<T> firstWithValue(reactor.core.publisher.Mono<? extends T>, reactor.core.publisher.Mono<? extends T>...);
```

### flatMap

[Задание](mono/flatMap.md)

```java
public final <R> reactor.core.publisher.Mono<R> flatMap(java.util.function.Function<? super T, ? extends reactor.core.publisher.Mono<? extends R>>);
```

### flatMapIterable

[Задание](mono/flatMapIterable.md)

```java
public final <R> reactor.core.publisher.Flux<R> flatMapIterable(java.util.function.Function<? super T, ? extends java.lang.Iterable<? extends R>>);
```

### flatMapMany

[Задание](mono/flatMapMany.md)

```java
public final <R> reactor.core.publisher.Flux<R> flatMapMany(java.util.function.Function<? super T, ? extends org.reactivestreams.Publisher<? extends R>>);
public final <R> reactor.core.publisher.Flux<R> flatMapMany(java.util.function.Function<? super T, ? extends org.reactivestreams.Publisher<? extends R>>, java.util.function.Function<? super java.lang.Throwable, ? extends org.reactivestreams.Publisher<? extends R>>, java.util.function.Supplier<? extends org.reactivestreams.Publisher<? extends R>>);
```

### flux

[Задание](mono/flux.md)

```java
public final reactor.core.publisher.Flux<T> flux();
```

### from

[Задание](mono/from.md)

```java
public static <T> reactor.core.publisher.Mono<T> from(org.reactivestreams.Publisher<? extends T>);
```

### fromCallable

[Задание](mono/fromCallable.md)

```java
public static <T> reactor.core.publisher.Mono<T> fromCallable(java.util.concurrent.Callable<? extends T>);
```

### fromCompletionStage

[Задание](mono/fromCompletionStage.md)

```java
public static <T> reactor.core.publisher.Mono<T> fromCompletionStage(java.util.concurrent.CompletionStage<? extends T>);
public static <T> reactor.core.publisher.Mono<T> fromCompletionStage(java.util.function.Supplier<? extends java.util.concurrent.CompletionStage<? extends T>>);
```

### fromDirect

[Задание](mono/fromDirect.md)

```java
public static <I> reactor.core.publisher.Mono<I> fromDirect(org.reactivestreams.Publisher<? extends I>);
```

### fromFuture

[Задание](mono/fromFuture.md)

```java
public static <T> reactor.core.publisher.Mono<T> fromFuture(java.util.concurrent.CompletableFuture<? extends T>);
public static <T> reactor.core.publisher.Mono<T> fromFuture(java.util.concurrent.CompletableFuture<? extends T>, boolean);
public static <T> reactor.core.publisher.Mono<T> fromFuture(java.util.function.Supplier<? extends java.util.concurrent.CompletableFuture<? extends T>>);
public static <T> reactor.core.publisher.Mono<T> fromFuture(java.util.function.Supplier<? extends java.util.concurrent.CompletableFuture<? extends T>>, boolean);
```

### fromRunnable

[Задание](mono/fromRunnable.md)

```java
public static <T> reactor.core.publisher.Mono<T> fromRunnable(java.lang.Runnable);
```

### fromSupplier

[Задание](mono/fromSupplier.md)

```java
public static <T> reactor.core.publisher.Mono<T> fromSupplier(java.util.function.Supplier<? extends T>);
```

### handle

[Задание](mono/handle.md)

```java
public final <R> reactor.core.publisher.Mono<R> handle(java.util.function.BiConsumer<? super T, reactor.core.publisher.SynchronousSink<R>>);
```

### hasElement

[Задание](mono/hasElement.md)

```java
public final reactor.core.publisher.Mono<java.lang.Boolean> hasElement();
```

### hide

[Задание](mono/hide.md)

```java
public final reactor.core.publisher.Mono<T> hide();
```

### ignoreElement

[Задание](mono/ignoreElement.md)

```java
public final reactor.core.publisher.Mono<T> ignoreElement();
```

### ignoreElements

[Задание](mono/ignoreElements.md)

```java
public static <T> reactor.core.publisher.Mono<T> ignoreElements(org.reactivestreams.Publisher<T>);
```

### just

[Задание](mono/just.md)

```java
public static <T> reactor.core.publisher.Mono<T> just(T);
```

### justOrEmpty

[Задание](mono/justOrEmpty.md)

```java
public static <T> reactor.core.publisher.Mono<T> justOrEmpty(java.util.Optional<? extends T>);
public static <T> reactor.core.publisher.Mono<T> justOrEmpty(T);
```

### log

[Задание](mono/log.md)

```java
public final reactor.core.publisher.Mono<T> log();
public final reactor.core.publisher.Mono<T> log(java.lang.String);
public final reactor.core.publisher.Mono<T> log(java.lang.String, java.util.logging.Level, reactor.core.publisher.SignalType...);
public final reactor.core.publisher.Mono<T> log(java.lang.String, java.util.logging.Level, boolean, reactor.core.publisher.SignalType...);
public final reactor.core.publisher.Mono<T> log(reactor.util.Logger);
public final reactor.core.publisher.Mono<T> log(reactor.util.Logger, java.util.logging.Level, boolean, reactor.core.publisher.SignalType...);
```

### map

[Задание](mono/map.md)

```java
public final <R> reactor.core.publisher.Mono<R> map(java.util.function.Function<? super T, ? extends R>);
```

### mapNotNull

[Задание](mono/mapNotNull.md)

```java
public final <R> reactor.core.publisher.Mono<R> mapNotNull(java.util.function.Function<? super T, ? extends R>);
```

### materialize

[Задание](mono/materialize.md)

```java
public final reactor.core.publisher.Mono<reactor.core.publisher.Signal<T>> materialize();
```

### mergeWith

[Задание](mono/mergeWith.md)

```java
public final reactor.core.publisher.Flux<T> mergeWith(org.reactivestreams.Publisher<? extends T>);
```

### metrics

[Задание](mono/metrics.md)

```java
public final reactor.core.publisher.Mono<T> metrics();
```

### name

[Задание](mono/name.md)

```java
public final reactor.core.publisher.Mono<T> name(java.lang.String);
```

### never

[Задание](mono/never.md)

```java
public static <T> reactor.core.publisher.Mono<T> never();
```

### ofType

[Задание](mono/ofType.md)

```java
public final <U> reactor.core.publisher.Mono<U> ofType(java.lang.Class<U>);
```

### onErrorComplete

[Задание](mono/onErrorComplete.md)

```java
public final reactor.core.publisher.Mono<T> onErrorComplete();
public final reactor.core.publisher.Mono<T> onErrorComplete(java.lang.Class<? extends java.lang.Throwable>);
public final reactor.core.publisher.Mono<T> onErrorComplete(java.util.function.Predicate<? super java.lang.Throwable>);
```

### onErrorContinue

[Задание](mono/onErrorContinue.md)

```java
public final reactor.core.publisher.Mono<T> onErrorContinue(java.util.function.BiConsumer<java.lang.Throwable, java.lang.Object>);
public final <E extends java.lang.Throwable> reactor.core.publisher.Mono<T> onErrorContinue(java.lang.Class<E>, java.util.function.BiConsumer<java.lang.Throwable, java.lang.Object>);
public final <E extends java.lang.Throwable> reactor.core.publisher.Mono<T> onErrorContinue(java.util.function.Predicate<E>, java.util.function.BiConsumer<java.lang.Throwable, java.lang.Object>);
```

### onErrorMap

[Задание](mono/onErrorMap.md)

```java
public final reactor.core.publisher.Mono<T> onErrorMap(java.util.function.Predicate<? super java.lang.Throwable>, java.util.function.Function<? super java.lang.Throwable, ? extends java.lang.Throwable>);
public final reactor.core.publisher.Mono<T> onErrorMap(java.util.function.Function<? super java.lang.Throwable, ? extends java.lang.Throwable>);
public final <E extends java.lang.Throwable> reactor.core.publisher.Mono<T> onErrorMap(java.lang.Class<E>, java.util.function.Function<? super E, ? extends java.lang.Throwable>);
```

### onErrorResume

[Задание](mono/onErrorResume.md)

```java
public final reactor.core.publisher.Mono<T> onErrorResume(java.util.function.Function<? super java.lang.Throwable, ? extends reactor.core.publisher.Mono<? extends T>>);
public final <E extends java.lang.Throwable> reactor.core.publisher.Mono<T> onErrorResume(java.lang.Class<E>, java.util.function.Function<? super E, ? extends reactor.core.publisher.Mono<? extends T>>);
public final reactor.core.publisher.Mono<T> onErrorResume(java.util.function.Predicate<? super java.lang.Throwable>, java.util.function.Function<? super java.lang.Throwable, ? extends reactor.core.publisher.Mono<? extends T>>);
```

### onErrorReturn

[Задание](mono/onErrorReturn.md)

```java
public final reactor.core.publisher.Mono<T> onErrorReturn(T);
public final <E extends java.lang.Throwable> reactor.core.publisher.Mono<T> onErrorReturn(java.lang.Class<E>, T);
public final reactor.core.publisher.Mono<T> onErrorReturn(java.util.function.Predicate<? super java.lang.Throwable>, T);
```

### onErrorStop

[Задание](mono/onErrorStop.md)

```java
public final reactor.core.publisher.Mono<T> onErrorStop();
```

### onTerminateDetach

[Задание](mono/onTerminateDetach.md)

```java
public final reactor.core.publisher.Mono<T> onTerminateDetach();
```

### or

[Задание](mono/or.md)

```java
public final reactor.core.publisher.Mono<T> or(reactor.core.publisher.Mono<? extends T>);
```

### publish

[Задание](mono/publish.md)

```java
public final <R> reactor.core.publisher.Mono<R> publish(java.util.function.Function<? super reactor.core.publisher.Mono<T>, ? extends reactor.core.publisher.Mono<? extends R>>);
```

### publishOn

[Задание](mono/publishOn.md)

```java
public final reactor.core.publisher.Mono<T> publishOn(reactor.core.scheduler.Scheduler);
```

### repeat

[Задание](mono/repeat.md)

```java
public final reactor.core.publisher.Flux<T> repeat();
public final reactor.core.publisher.Flux<T> repeat(java.util.function.BooleanSupplier);
public final reactor.core.publisher.Flux<T> repeat(long);
public final reactor.core.publisher.Flux<T> repeat(long, java.util.function.BooleanSupplier);
```

### repeatWhen

[Задание](mono/repeatWhen.md)

```java
public final reactor.core.publisher.Flux<T> repeatWhen(java.util.function.Function<reactor.core.publisher.Flux<java.lang.Long>, ? extends org.reactivestreams.Publisher<?>>);
```

### repeatWhenEmpty

[Задание](mono/repeatWhenEmpty.md)

```java
public final reactor.core.publisher.Mono<T> repeatWhenEmpty(java.util.function.Function<reactor.core.publisher.Flux<java.lang.Long>, ? extends org.reactivestreams.Publisher<?>>);
public final reactor.core.publisher.Mono<T> repeatWhenEmpty(int, java.util.function.Function<reactor.core.publisher.Flux<java.lang.Long>, ? extends org.reactivestreams.Publisher<?>>);
```

### retry

[Задание](mono/retry.md)

```java
public final reactor.core.publisher.Mono<T> retry();
public final reactor.core.publisher.Mono<T> retry(long);
```

### retryWhen

[Задание](mono/retryWhen.md)

```java
public final reactor.core.publisher.Mono<T> retryWhen(reactor.util.retry.Retry);
```

### sequenceEqual

[Задание](mono/sequenceEqual.md)

```java
public static <T> reactor.core.publisher.Mono<java.lang.Boolean> sequenceEqual(org.reactivestreams.Publisher<? extends T>, org.reactivestreams.Publisher<? extends T>);
public static <T> reactor.core.publisher.Mono<java.lang.Boolean> sequenceEqual(org.reactivestreams.Publisher<? extends T>, org.reactivestreams.Publisher<? extends T>, java.util.function.BiPredicate<? super T, ? super T>);
public static <T> reactor.core.publisher.Mono<java.lang.Boolean> sequenceEqual(org.reactivestreams.Publisher<? extends T>, org.reactivestreams.Publisher<? extends T>, java.util.function.BiPredicate<? super T, ? super T>, int);
```

### share

[Задание](mono/share.md)

```java
public final reactor.core.publisher.Mono<T> share();
```

### single

[Задание](mono/single.md)

```java
public final reactor.core.publisher.Mono<T> single();
```

### singleOptional

[Задание](mono/singleOptional.md)

```java
public final reactor.core.publisher.Mono<java.util.Optional<T>> singleOptional();
```

### subscribe

[Задание](mono/subscribe.md)

```java
public final reactor.core.Disposable subscribe();
public final reactor.core.Disposable subscribe(java.util.function.Consumer<? super T>);
public final reactor.core.Disposable subscribe(java.util.function.Consumer<? super T>, java.util.function.Consumer<? super java.lang.Throwable>);
public final reactor.core.Disposable subscribe(java.util.function.Consumer<? super T>, java.util.function.Consumer<? super java.lang.Throwable>, java.lang.Runnable);
public final reactor.core.Disposable subscribe(java.util.function.Consumer<? super T>, java.util.function.Consumer<? super java.lang.Throwable>, java.lang.Runnable, java.util.function.Consumer<? super org.reactivestreams.Subscription>);
public final reactor.core.Disposable subscribe(java.util.function.Consumer<? super T>, java.util.function.Consumer<? super java.lang.Throwable>, java.lang.Runnable, reactor.util.context.Context);
public final void subscribe(org.reactivestreams.Subscriber<? super T>);
public abstract void subscribe(reactor.core.CoreSubscriber<? super T>);
```

### subscribeOn

[Задание](mono/subscribeOn.md)

```java
public final reactor.core.publisher.Mono<T> subscribeOn(reactor.core.scheduler.Scheduler);
```

### subscribeWith

[Задание](mono/subscribeWith.md)

```java
public final <E extends org.reactivestreams.Subscriber<? super T>> E subscribeWith(E);
```

### switchIfEmpty

[Задание](mono/switchIfEmpty.md)

```java
public final reactor.core.publisher.Mono<T> switchIfEmpty(reactor.core.publisher.Mono<? extends T>);
```

### tag

[Задание](mono/tag.md)

```java
public final reactor.core.publisher.Mono<T> tag(java.lang.String, java.lang.String);
```

### take

[Задание](mono/take.md)

```java
public final reactor.core.publisher.Mono<T> take(java.time.Duration);
public final reactor.core.publisher.Mono<T> take(java.time.Duration, reactor.core.scheduler.Scheduler);
```

### takeUntilOther

[Задание](mono/takeUntilOther.md)

```java
public final reactor.core.publisher.Mono<T> takeUntilOther(org.reactivestreams.Publisher<?>);
```

### tap

[Задание](mono/tap.md)

```java
public final reactor.core.publisher.Mono<T> tap(java.util.function.Supplier<reactor.core.observability.SignalListener<T>>);
public final reactor.core.publisher.Mono<T> tap(java.util.function.Function<reactor.util.context.ContextView, reactor.core.observability.SignalListener<T>>);
public final reactor.core.publisher.Mono<T> tap(reactor.core.observability.SignalListenerFactory<T, ?>);
```

### then

[Задание](mono/then.md)

```java
public final reactor.core.publisher.Mono<java.lang.Void> then();
public final <V> reactor.core.publisher.Mono<V> then(reactor.core.publisher.Mono<V>);
```

### thenEmpty

[Задание](mono/thenEmpty.md)

```java
public final reactor.core.publisher.Mono<java.lang.Void> thenEmpty(org.reactivestreams.Publisher<java.lang.Void>);
```

### thenMany

[Задание](mono/thenMany.md)

```java
public final <V> reactor.core.publisher.Flux<V> thenMany(org.reactivestreams.Publisher<V>);
```

### thenReturn

[Задание](mono/thenReturn.md)

```java
public final <V> reactor.core.publisher.Mono<V> thenReturn(V);
```

### timed

[Задание](mono/timed.md)

```java
public final reactor.core.publisher.Mono<reactor.core.publisher.Timed<T>> timed();
public final reactor.core.publisher.Mono<reactor.core.publisher.Timed<T>> timed(reactor.core.scheduler.Scheduler);
```

### timeout

[Задание](mono/timeout.md)

```java
public final reactor.core.publisher.Mono<T> timeout(java.time.Duration);
public final reactor.core.publisher.Mono<T> timeout(java.time.Duration, reactor.core.publisher.Mono<? extends T>);
public final reactor.core.publisher.Mono<T> timeout(java.time.Duration, reactor.core.scheduler.Scheduler);
public final reactor.core.publisher.Mono<T> timeout(java.time.Duration, reactor.core.publisher.Mono<? extends T>, reactor.core.scheduler.Scheduler);
public final <U> reactor.core.publisher.Mono<T> timeout(org.reactivestreams.Publisher<U>);
public final <U> reactor.core.publisher.Mono<T> timeout(org.reactivestreams.Publisher<U>, reactor.core.publisher.Mono<? extends T>);
```

### timestamp

[Задание](mono/timestamp.md)

```java
public final reactor.core.publisher.Mono<reactor.util.function.Tuple2<java.lang.Long, T>> timestamp();
public final reactor.core.publisher.Mono<reactor.util.function.Tuple2<java.lang.Long, T>> timestamp(reactor.core.scheduler.Scheduler);
```

### toFuture

[Задание](mono/toFuture.md)

```java
public final java.util.concurrent.CompletableFuture<T> toFuture();
```

### toString

[Задание](mono/toString.md)

```java
public java.lang.String toString();
```

### transform

[Задание](mono/transform.md)

```java
public final <V> reactor.core.publisher.Mono<V> transform(java.util.function.Function<? super reactor.core.publisher.Mono<T>, ? extends org.reactivestreams.Publisher<V>>);
```

### transformDeferred

[Задание](mono/transformDeferred.md)

```java
public final <V> reactor.core.publisher.Mono<V> transformDeferred(java.util.function.Function<? super reactor.core.publisher.Mono<T>, ? extends org.reactivestreams.Publisher<V>>);
```

### transformDeferredContextual

[Задание](mono/transformDeferredContextual.md)

```java
public final <V> reactor.core.publisher.Mono<V> transformDeferredContextual(java.util.function.BiFunction<? super reactor.core.publisher.Mono<T>, ? super reactor.util.context.ContextView, ? extends org.reactivestreams.Publisher<V>>);
```

### using

[Задание](mono/using.md)

```java
public static <T, D> reactor.core.publisher.Mono<T> using(java.util.concurrent.Callable<? extends D>, java.util.function.Function<? super D, ? extends reactor.core.publisher.Mono<? extends T>>, java.util.function.Consumer<? super D>, boolean);
public static <T, D> reactor.core.publisher.Mono<T> using(java.util.concurrent.Callable<? extends D>, java.util.function.Function<? super D, ? extends reactor.core.publisher.Mono<? extends T>>, java.util.function.Consumer<? super D>);
public static <T, D extends java.lang.AutoCloseable> reactor.core.publisher.Mono<T> using(java.util.concurrent.Callable<? extends D>, java.util.function.Function<? super D, ? extends reactor.core.publisher.Mono<? extends T>>);
public static <T, D extends java.lang.AutoCloseable> reactor.core.publisher.Mono<T> using(java.util.concurrent.Callable<? extends D>, java.util.function.Function<? super D, ? extends reactor.core.publisher.Mono<? extends T>>, boolean);
```

### usingWhen

[Задание](mono/usingWhen.md)

```java
public static <T, D> reactor.core.publisher.Mono<T> usingWhen(org.reactivestreams.Publisher<D>, java.util.function.Function<? super D, ? extends reactor.core.publisher.Mono<? extends T>>, java.util.function.Function<? super D, ? extends org.reactivestreams.Publisher<?>>);
public static <T, D> reactor.core.publisher.Mono<T> usingWhen(org.reactivestreams.Publisher<D>, java.util.function.Function<? super D, ? extends reactor.core.publisher.Mono<? extends T>>, java.util.function.Function<? super D, ? extends org.reactivestreams.Publisher<?>>, java.util.function.BiFunction<? super D, ? super java.lang.Throwable, ? extends org.reactivestreams.Publisher<?>>, java.util.function.Function<? super D, ? extends org.reactivestreams.Publisher<?>>);
```

### when

[Задание](mono/when.md)

```java
public static reactor.core.publisher.Mono<java.lang.Void> when(org.reactivestreams.Publisher<?>...);
public static reactor.core.publisher.Mono<java.lang.Void> when(java.lang.Iterable<? extends org.reactivestreams.Publisher<?>>);
```

### whenDelayError

[Задание](mono/whenDelayError.md)

```java
public static reactor.core.publisher.Mono<java.lang.Void> whenDelayError(java.lang.Iterable<? extends org.reactivestreams.Publisher<?>>);
public static reactor.core.publisher.Mono<java.lang.Void> whenDelayError(org.reactivestreams.Publisher<?>...);
```

### zip

[Задание](mono/zip.md)

```java
public static <T1, T2> reactor.core.publisher.Mono<reactor.util.function.Tuple2<T1, T2>> zip(reactor.core.publisher.Mono<? extends T1>, reactor.core.publisher.Mono<? extends T2>);
public static <T1, T2, O> reactor.core.publisher.Mono<O> zip(reactor.core.publisher.Mono<? extends T1>, reactor.core.publisher.Mono<? extends T2>, java.util.function.BiFunction<? super T1, ? super T2, ? extends O>);
public static <T1, T2, T3> reactor.core.publisher.Mono<reactor.util.function.Tuple3<T1, T2, T3>> zip(reactor.core.publisher.Mono<? extends T1>, reactor.core.publisher.Mono<? extends T2>, reactor.core.publisher.Mono<? extends T3>);
public static <T1, T2, T3, T4> reactor.core.publisher.Mono<reactor.util.function.Tuple4<T1, T2, T3, T4>> zip(reactor.core.publisher.Mono<? extends T1>, reactor.core.publisher.Mono<? extends T2>, reactor.core.publisher.Mono<? extends T3>, reactor.core.publisher.Mono<? extends T4>);
public static <T1, T2, T3, T4, T5> reactor.core.publisher.Mono<reactor.util.function.Tuple5<T1, T2, T3, T4, T5>> zip(reactor.core.publisher.Mono<? extends T1>, reactor.core.publisher.Mono<? extends T2>, reactor.core.publisher.Mono<? extends T3>, reactor.core.publisher.Mono<? extends T4>, reactor.core.publisher.Mono<? extends T5>);
public static <T1, T2, T3, T4, T5, T6> reactor.core.publisher.Mono<reactor.util.function.Tuple6<T1, T2, T3, T4, T5, T6>> zip(reactor.core.publisher.Mono<? extends T1>, reactor.core.publisher.Mono<? extends T2>, reactor.core.publisher.Mono<? extends T3>, reactor.core.publisher.Mono<? extends T4>, reactor.core.publisher.Mono<? extends T5>, reactor.core.publisher.Mono<? extends T6>);
public static <T1, T2, T3, T4, T5, T6, T7> reactor.core.publisher.Mono<reactor.util.function.Tuple7<T1, T2, T3, T4, T5, T6, T7>> zip(reactor.core.publisher.Mono<? extends T1>, reactor.core.publisher.Mono<? extends T2>, reactor.core.publisher.Mono<? extends T3>, reactor.core.publisher.Mono<? extends T4>, reactor.core.publisher.Mono<? extends T5>, reactor.core.publisher.Mono<? extends T6>, reactor.core.publisher.Mono<? extends T7>);
public static <T1, T2, T3, T4, T5, T6, T7, T8> reactor.core.publisher.Mono<reactor.util.function.Tuple8<T1, T2, T3, T4, T5, T6, T7, T8>> zip(reactor.core.publisher.Mono<? extends T1>, reactor.core.publisher.Mono<? extends T2>, reactor.core.publisher.Mono<? extends T3>, reactor.core.publisher.Mono<? extends T4>, reactor.core.publisher.Mono<? extends T5>, reactor.core.publisher.Mono<? extends T6>, reactor.core.publisher.Mono<? extends T7>, reactor.core.publisher.Mono<? extends T8>);
public static <R> reactor.core.publisher.Mono<R> zip(java.lang.Iterable<? extends reactor.core.publisher.Mono<?>>, java.util.function.Function<? super java.lang.Object[], ? extends R>);
public static <R> reactor.core.publisher.Mono<R> zip(java.util.function.Function<? super java.lang.Object[], ? extends R>, reactor.core.publisher.Mono<?>...);
```

### zipDelayError

[Задание](mono/zipDelayError.md)

```java
public static <T1, T2> reactor.core.publisher.Mono<reactor.util.function.Tuple2<T1, T2>> zipDelayError(reactor.core.publisher.Mono<? extends T1>, reactor.core.publisher.Mono<? extends T2>);
public static <T1, T2, T3> reactor.core.publisher.Mono<reactor.util.function.Tuple3<T1, T2, T3>> zipDelayError(reactor.core.publisher.Mono<? extends T1>, reactor.core.publisher.Mono<? extends T2>, reactor.core.publisher.Mono<? extends T3>);
public static <T1, T2, T3, T4> reactor.core.publisher.Mono<reactor.util.function.Tuple4<T1, T2, T3, T4>> zipDelayError(reactor.core.publisher.Mono<? extends T1>, reactor.core.publisher.Mono<? extends T2>, reactor.core.publisher.Mono<? extends T3>, reactor.core.publisher.Mono<? extends T4>);
public static <T1, T2, T3, T4, T5> reactor.core.publisher.Mono<reactor.util.function.Tuple5<T1, T2, T3, T4, T5>> zipDelayError(reactor.core.publisher.Mono<? extends T1>, reactor.core.publisher.Mono<? extends T2>, reactor.core.publisher.Mono<? extends T3>, reactor.core.publisher.Mono<? extends T4>, reactor.core.publisher.Mono<? extends T5>);
public static <T1, T2, T3, T4, T5, T6> reactor.core.publisher.Mono<reactor.util.function.Tuple6<T1, T2, T3, T4, T5, T6>> zipDelayError(reactor.core.publisher.Mono<? extends T1>, reactor.core.publisher.Mono<? extends T2>, reactor.core.publisher.Mono<? extends T3>, reactor.core.publisher.Mono<? extends T4>, reactor.core.publisher.Mono<? extends T5>, reactor.core.publisher.Mono<? extends T6>);
public static <T1, T2, T3, T4, T5, T6, T7> reactor.core.publisher.Mono<reactor.util.function.Tuple7<T1, T2, T3, T4, T5, T6, T7>> zipDelayError(reactor.core.publisher.Mono<? extends T1>, reactor.core.publisher.Mono<? extends T2>, reactor.core.publisher.Mono<? extends T3>, reactor.core.publisher.Mono<? extends T4>, reactor.core.publisher.Mono<? extends T5>, reactor.core.publisher.Mono<? extends T6>, reactor.core.publisher.Mono<? extends T7>);
public static <T1, T2, T3, T4, T5, T6, T7, T8> reactor.core.publisher.Mono<reactor.util.function.Tuple8<T1, T2, T3, T4, T5, T6, T7, T8>> zipDelayError(reactor.core.publisher.Mono<? extends T1>, reactor.core.publisher.Mono<? extends T2>, reactor.core.publisher.Mono<? extends T3>, reactor.core.publisher.Mono<? extends T4>, reactor.core.publisher.Mono<? extends T5>, reactor.core.publisher.Mono<? extends T6>, reactor.core.publisher.Mono<? extends T7>, reactor.core.publisher.Mono<? extends T8>);
public static <R> reactor.core.publisher.Mono<R> zipDelayError(java.lang.Iterable<? extends reactor.core.publisher.Mono<?>>, java.util.function.Function<? super java.lang.Object[], ? extends R>);
public static <R> reactor.core.publisher.Mono<R> zipDelayError(java.util.function.Function<? super java.lang.Object[], ? extends R>, reactor.core.publisher.Mono<?>...);
```

### zipWhen

[Задание](mono/zipWhen.md)

```java
public final <T2> reactor.core.publisher.Mono<reactor.util.function.Tuple2<T, T2>> zipWhen(java.util.function.Function<T, reactor.core.publisher.Mono<? extends T2>>);
public final <T2, O> reactor.core.publisher.Mono<O> zipWhen(java.util.function.Function<T, reactor.core.publisher.Mono<? extends T2>>, java.util.function.BiFunction<T, T2, O>);
```

### zipWith

[Задание](mono/zipWith.md)

```java
public final <T2> reactor.core.publisher.Mono<reactor.util.function.Tuple2<T, T2>> zipWith(reactor.core.publisher.Mono<? extends T2>);
public final <T2, O> reactor.core.publisher.Mono<O> zipWith(reactor.core.publisher.Mono<? extends T2>, java.util.function.BiFunction<? super T, ? super T2, ? extends O>);
```

## Flux

### all

[Задание](flux/all.md)

```java
public final reactor.core.publisher.Mono<java.lang.Boolean> all(java.util.function.Predicate<? super T>);
```

### any

[Задание](flux/any.md)

```java
public final reactor.core.publisher.Mono<java.lang.Boolean> any(java.util.function.Predicate<? super T>);
```

### as

[Задание](flux/as.md)

```java
public final <P> P as(java.util.function.Function<? super reactor.core.publisher.Flux<T>, P>);
```

### blockFirst

[Задание](flux/blockFirst.md)

```java
public final T blockFirst();
public final T blockFirst(java.time.Duration);
```

### blockLast

[Задание](flux/blockLast.md)

```java
public final T blockLast();
public final T blockLast(java.time.Duration);
```

### buffer

[Задание](flux/buffer.md)

```java
public final reactor.core.publisher.Flux<java.util.List<T>> buffer();
public final reactor.core.publisher.Flux<java.util.List<T>> buffer(int);
public final <C extends java.util.Collection<? super T>> reactor.core.publisher.Flux<C> buffer(int, java.util.function.Supplier<C>);
public final reactor.core.publisher.Flux<java.util.List<T>> buffer(int, int);
public final <C extends java.util.Collection<? super T>> reactor.core.publisher.Flux<C> buffer(int, int, java.util.function.Supplier<C>);
public final reactor.core.publisher.Flux<java.util.List<T>> buffer(org.reactivestreams.Publisher<?>);
public final <C extends java.util.Collection<? super T>> reactor.core.publisher.Flux<C> buffer(org.reactivestreams.Publisher<?>, java.util.function.Supplier<C>);
public final reactor.core.publisher.Flux<java.util.List<T>> buffer(java.time.Duration);
public final reactor.core.publisher.Flux<java.util.List<T>> buffer(java.time.Duration, java.time.Duration);
public final reactor.core.publisher.Flux<java.util.List<T>> buffer(java.time.Duration, reactor.core.scheduler.Scheduler);
public final reactor.core.publisher.Flux<java.util.List<T>> buffer(java.time.Duration, java.time.Duration, reactor.core.scheduler.Scheduler);
```

### bufferTimeout

[Задание](flux/bufferTimeout.md)

```java
public final reactor.core.publisher.Flux<java.util.List<T>> bufferTimeout(int, java.time.Duration);
public final <C extends java.util.Collection<? super T>> reactor.core.publisher.Flux<C> bufferTimeout(int, java.time.Duration, java.util.function.Supplier<C>);
public final reactor.core.publisher.Flux<java.util.List<T>> bufferTimeout(int, java.time.Duration, reactor.core.scheduler.Scheduler);
public final <C extends java.util.Collection<? super T>> reactor.core.publisher.Flux<C> bufferTimeout(int, java.time.Duration, reactor.core.scheduler.Scheduler, java.util.function.Supplier<C>);
public final reactor.core.publisher.Flux<java.util.List<T>> bufferTimeout(int, java.time.Duration, boolean);
public final reactor.core.publisher.Flux<java.util.List<T>> bufferTimeout(int, java.time.Duration, reactor.core.scheduler.Scheduler, boolean);
public final <C extends java.util.Collection<? super T>> reactor.core.publisher.Flux<C> bufferTimeout(int, java.time.Duration, java.util.function.Supplier<C>, boolean);
public final <C extends java.util.Collection<? super T>> reactor.core.publisher.Flux<C> bufferTimeout(int, java.time.Duration, reactor.core.scheduler.Scheduler, java.util.function.Supplier<C>, boolean);
```

### bufferUntil

[Задание](flux/bufferUntil.md)

```java
public final reactor.core.publisher.Flux<java.util.List<T>> bufferUntil(java.util.function.Predicate<? super T>);
public final reactor.core.publisher.Flux<java.util.List<T>> bufferUntil(java.util.function.Predicate<? super T>, boolean);
```

### bufferUntilChanged

[Задание](flux/bufferUntilChanged.md)

```java
public final reactor.core.publisher.Flux<java.util.List<T>> bufferUntilChanged();
public final <V> reactor.core.publisher.Flux<java.util.List<T>> bufferUntilChanged(java.util.function.Function<? super T, ? extends V>);
public final <V> reactor.core.publisher.Flux<java.util.List<T>> bufferUntilChanged(java.util.function.Function<? super T, ? extends V>, java.util.function.BiPredicate<? super V, ? super V>);
```

### bufferWhen

[Задание](flux/bufferWhen.md)

```java
public final <U, V> reactor.core.publisher.Flux<java.util.List<T>> bufferWhen(org.reactivestreams.Publisher<U>, java.util.function.Function<? super U, ? extends org.reactivestreams.Publisher<V>>);
public final <U, V, C extends java.util.Collection<? super T>> reactor.core.publisher.Flux<C> bufferWhen(org.reactivestreams.Publisher<U>, java.util.function.Function<? super U, ? extends org.reactivestreams.Publisher<V>>, java.util.function.Supplier<C>);
```

### bufferWhile

[Задание](flux/bufferWhile.md)

```java
public final reactor.core.publisher.Flux<java.util.List<T>> bufferWhile(java.util.function.Predicate<? super T>);
```

### cache

[Задание](flux/cache.md)

```java
public final reactor.core.publisher.Flux<T> cache();
public final reactor.core.publisher.Flux<T> cache(int);
public final reactor.core.publisher.Flux<T> cache(java.time.Duration);
public final reactor.core.publisher.Flux<T> cache(java.time.Duration, reactor.core.scheduler.Scheduler);
public final reactor.core.publisher.Flux<T> cache(int, java.time.Duration);
public final reactor.core.publisher.Flux<T> cache(int, java.time.Duration, reactor.core.scheduler.Scheduler);
```

### cancelOn

[Задание](flux/cancelOn.md)

```java
public final reactor.core.publisher.Flux<T> cancelOn(reactor.core.scheduler.Scheduler);
```

### cast

[Задание](flux/cast.md)

```java
public final <E> reactor.core.publisher.Flux<E> cast(java.lang.Class<E>);
```

### checkpoint

[Задание](flux/checkpoint.md)

```java
public final reactor.core.publisher.Flux<T> checkpoint();
public final reactor.core.publisher.Flux<T> checkpoint(java.lang.String);
public final reactor.core.publisher.Flux<T> checkpoint(java.lang.String, boolean);
```

### collect

[Задание](flux/collect.md)

```java
public final <E> reactor.core.publisher.Mono<E> collect(java.util.function.Supplier<E>, java.util.function.BiConsumer<E, ? super T>);
public final <R, A> reactor.core.publisher.Mono<R> collect(java.util.stream.Collector<? super T, A, ? extends R>);
```

### collectList

[Задание](flux/collectList.md)

```java
public final reactor.core.publisher.Mono<java.util.List<T>> collectList();
```

### collectMap

[Задание](flux/collectMap.md)

```java
public final <K> reactor.core.publisher.Mono<java.util.Map<K, T>> collectMap(java.util.function.Function<? super T, ? extends K>);
public final <K, V> reactor.core.publisher.Mono<java.util.Map<K, V>> collectMap(java.util.function.Function<? super T, ? extends K>, java.util.function.Function<? super T, ? extends V>);
public final <K, V> reactor.core.publisher.Mono<java.util.Map<K, V>> collectMap(java.util.function.Function<? super T, ? extends K>, java.util.function.Function<? super T, ? extends V>, java.util.function.Supplier<java.util.Map<K, V>>);
```

### collectMultimap

[Задание](flux/collectMultimap.md)

```java
public final <K> reactor.core.publisher.Mono<java.util.Map<K, java.util.Collection<T>>> collectMultimap(java.util.function.Function<? super T, ? extends K>);
public final <K, V> reactor.core.publisher.Mono<java.util.Map<K, java.util.Collection<V>>> collectMultimap(java.util.function.Function<? super T, ? extends K>, java.util.function.Function<? super T, ? extends V>);
public final <K, V> reactor.core.publisher.Mono<java.util.Map<K, java.util.Collection<V>>> collectMultimap(java.util.function.Function<? super T, ? extends K>, java.util.function.Function<? super T, ? extends V>, java.util.function.Supplier<java.util.Map<K, java.util.Collection<V>>>);
```

### collectSortedList

[Задание](flux/collectSortedList.md)

```java
public final reactor.core.publisher.Mono<java.util.List<T>> collectSortedList();
public final reactor.core.publisher.Mono<java.util.List<T>> collectSortedList(java.util.Comparator<? super T>);
```

### combineLatest

[Задание](flux/combineLatest.md)

```java
public static <T, V> reactor.core.publisher.Flux<V> combineLatest(java.util.function.Function<java.lang.Object[], V>, org.reactivestreams.Publisher<? extends T>...);
public static <T, V> reactor.core.publisher.Flux<V> combineLatest(java.util.function.Function<java.lang.Object[], V>, int, org.reactivestreams.Publisher<? extends T>...);
public static <T1, T2, V> reactor.core.publisher.Flux<V> combineLatest(org.reactivestreams.Publisher<? extends T1>, org.reactivestreams.Publisher<? extends T2>, java.util.function.BiFunction<? super T1, ? super T2, ? extends V>);
public static <T1, T2, T3, V> reactor.core.publisher.Flux<V> combineLatest(org.reactivestreams.Publisher<? extends T1>, org.reactivestreams.Publisher<? extends T2>, org.reactivestreams.Publisher<? extends T3>, java.util.function.Function<java.lang.Object[], V>);
public static <T1, T2, T3, T4, V> reactor.core.publisher.Flux<V> combineLatest(org.reactivestreams.Publisher<? extends T1>, org.reactivestreams.Publisher<? extends T2>, org.reactivestreams.Publisher<? extends T3>, org.reactivestreams.Publisher<? extends T4>, java.util.function.Function<java.lang.Object[], V>);
public static <T1, T2, T3, T4, T5, V> reactor.core.publisher.Flux<V> combineLatest(org.reactivestreams.Publisher<? extends T1>, org.reactivestreams.Publisher<? extends T2>, org.reactivestreams.Publisher<? extends T3>, org.reactivestreams.Publisher<? extends T4>, org.reactivestreams.Publisher<? extends T5>, java.util.function.Function<java.lang.Object[], V>);
public static <T1, T2, T3, T4, T5, T6, V> reactor.core.publisher.Flux<V> combineLatest(org.reactivestreams.Publisher<? extends T1>, org.reactivestreams.Publisher<? extends T2>, org.reactivestreams.Publisher<? extends T3>, org.reactivestreams.Publisher<? extends T4>, org.reactivestreams.Publisher<? extends T5>, org.reactivestreams.Publisher<? extends T6>, java.util.function.Function<java.lang.Object[], V>);
public static <T, V> reactor.core.publisher.Flux<V> combineLatest(java.lang.Iterable<? extends org.reactivestreams.Publisher<? extends T>>, java.util.function.Function<java.lang.Object[], V>);
public static <T, V> reactor.core.publisher.Flux<V> combineLatest(java.lang.Iterable<? extends org.reactivestreams.Publisher<? extends T>>, int, java.util.function.Function<java.lang.Object[], V>);
```

### concat

[Задание](flux/concat.md)

```java
public static <T> reactor.core.publisher.Flux<T> concat(java.lang.Iterable<? extends org.reactivestreams.Publisher<? extends T>>);
public static <T> reactor.core.publisher.Flux<T> concat(org.reactivestreams.Publisher<? extends org.reactivestreams.Publisher<? extends T>>);
public static <T> reactor.core.publisher.Flux<T> concat(org.reactivestreams.Publisher<? extends org.reactivestreams.Publisher<? extends T>>, int);
public static <T> reactor.core.publisher.Flux<T> concat(org.reactivestreams.Publisher<? extends T>...);
```

### concatDelayError

[Задание](flux/concatDelayError.md)

```java
public static <T> reactor.core.publisher.Flux<T> concatDelayError(org.reactivestreams.Publisher<? extends org.reactivestreams.Publisher<? extends T>>);
public static <T> reactor.core.publisher.Flux<T> concatDelayError(org.reactivestreams.Publisher<? extends org.reactivestreams.Publisher<? extends T>>, int);
public static <T> reactor.core.publisher.Flux<T> concatDelayError(org.reactivestreams.Publisher<? extends org.reactivestreams.Publisher<? extends T>>, boolean, int);
public static <T> reactor.core.publisher.Flux<T> concatDelayError(org.reactivestreams.Publisher<? extends T>...);
```

### concatMap

[Задание](flux/concatMap.md)

```java
public final <V> reactor.core.publisher.Flux<V> concatMap(java.util.function.Function<? super T, ? extends org.reactivestreams.Publisher<? extends V>>);
public final <V> reactor.core.publisher.Flux<V> concatMap(java.util.function.Function<? super T, ? extends org.reactivestreams.Publisher<? extends V>>, int);
```

### concatMapDelayError

[Задание](flux/concatMapDelayError.md)

```java
public final <V> reactor.core.publisher.Flux<V> concatMapDelayError(java.util.function.Function<? super T, ? extends org.reactivestreams.Publisher<? extends V>>);
public final <V> reactor.core.publisher.Flux<V> concatMapDelayError(java.util.function.Function<? super T, ? extends org.reactivestreams.Publisher<? extends V>>, int);
public final <V> reactor.core.publisher.Flux<V> concatMapDelayError(java.util.function.Function<? super T, ? extends org.reactivestreams.Publisher<? extends V>>, boolean, int);
```

### concatMapIterable

[Задание](flux/concatMapIterable.md)

```java
public final <R> reactor.core.publisher.Flux<R> concatMapIterable(java.util.function.Function<? super T, ? extends java.lang.Iterable<? extends R>>);
public final <R> reactor.core.publisher.Flux<R> concatMapIterable(java.util.function.Function<? super T, ? extends java.lang.Iterable<? extends R>>, int);
```

### concatWith

[Задание](flux/concatWith.md)

```java
public final reactor.core.publisher.Flux<T> concatWith(org.reactivestreams.Publisher<? extends T>);
```

### concatWithValues

[Задание](flux/concatWithValues.md)

```java
public final reactor.core.publisher.Flux<T> concatWithValues(T...);
```

### contextCapture

[Задание](flux/contextCapture.md)

```java
public final reactor.core.publisher.Flux<T> contextCapture();
```

### contextWrite

[Задание](flux/contextWrite.md)

```java
public final reactor.core.publisher.Flux<T> contextWrite(reactor.util.context.ContextView);
public final reactor.core.publisher.Flux<T> contextWrite(java.util.function.Function<reactor.util.context.Context, reactor.util.context.Context>);
```

### count

[Задание](flux/count.md)

```java
public final reactor.core.publisher.Mono<java.lang.Long> count();
```

### create

[Задание](flux/create.md)

```java
public static <T> reactor.core.publisher.Flux<T> create(java.util.function.Consumer<? super reactor.core.publisher.FluxSink<T>>);
public static <T> reactor.core.publisher.Flux<T> create(java.util.function.Consumer<? super reactor.core.publisher.FluxSink<T>>, reactor.core.publisher.FluxSink$OverflowStrategy);
```

### defaultIfEmpty

[Задание](flux/defaultIfEmpty.md)

```java
public final reactor.core.publisher.Flux<T> defaultIfEmpty(T);
```

### defer

[Задание](flux/defer.md)

```java
public static <T> reactor.core.publisher.Flux<T> defer(java.util.function.Supplier<? extends org.reactivestreams.Publisher<T>>);
```

### deferContextual

[Задание](flux/deferContextual.md)

```java
public static <T> reactor.core.publisher.Flux<T> deferContextual(java.util.function.Function<reactor.util.context.ContextView, ? extends org.reactivestreams.Publisher<T>>);
```

### delayElements

[Задание](flux/delayElements.md)

```java
public final reactor.core.publisher.Flux<T> delayElements(java.time.Duration);
public final reactor.core.publisher.Flux<T> delayElements(java.time.Duration, reactor.core.scheduler.Scheduler);
```

### delaySequence

[Задание](flux/delaySequence.md)

```java
public final reactor.core.publisher.Flux<T> delaySequence(java.time.Duration);
public final reactor.core.publisher.Flux<T> delaySequence(java.time.Duration, reactor.core.scheduler.Scheduler);
```

### delaySubscription

[Задание](flux/delaySubscription.md)

```java
public final reactor.core.publisher.Flux<T> delaySubscription(java.time.Duration);
public final reactor.core.publisher.Flux<T> delaySubscription(java.time.Duration, reactor.core.scheduler.Scheduler);
public final <U> reactor.core.publisher.Flux<T> delaySubscription(org.reactivestreams.Publisher<U>);
```

### delayUntil

[Задание](flux/delayUntil.md)

```java
public final reactor.core.publisher.Flux<T> delayUntil(java.util.function.Function<? super T, ? extends org.reactivestreams.Publisher<?>>);
```

### dematerialize

[Задание](flux/dematerialize.md)

```java
public final <X> reactor.core.publisher.Flux<X> dematerialize();
```

### distinct

[Задание](flux/distinct.md)

```java
public final reactor.core.publisher.Flux<T> distinct();
public final <V> reactor.core.publisher.Flux<T> distinct(java.util.function.Function<? super T, ? extends V>);
public final <V, C extends java.util.Collection<? super V>> reactor.core.publisher.Flux<T> distinct(java.util.function.Function<? super T, ? extends V>, java.util.function.Supplier<C>);
public final <V, C> reactor.core.publisher.Flux<T> distinct(java.util.function.Function<? super T, ? extends V>, java.util.function.Supplier<C>, java.util.function.BiPredicate<C, V>, java.util.function.Consumer<C>);
```

### distinctUntilChanged

[Задание](flux/distinctUntilChanged.md)

```java
public final reactor.core.publisher.Flux<T> distinctUntilChanged();
public final <V> reactor.core.publisher.Flux<T> distinctUntilChanged(java.util.function.Function<? super T, ? extends V>);
public final <V> reactor.core.publisher.Flux<T> distinctUntilChanged(java.util.function.Function<? super T, ? extends V>, java.util.function.BiPredicate<? super V, ? super V>);
```

### doAfterTerminate

[Задание](flux/doAfterTerminate.md)

```java
public final reactor.core.publisher.Flux<T> doAfterTerminate(java.lang.Runnable);
```

### doFinally

[Задание](flux/doFinally.md)

```java
public final reactor.core.publisher.Flux<T> doFinally(java.util.function.Consumer<reactor.core.publisher.SignalType>);
```

### doFirst

[Задание](flux/doFirst.md)

```java
public final reactor.core.publisher.Flux<T> doFirst(java.lang.Runnable);
```

### doOnCancel

[Задание](flux/doOnCancel.md)

```java
public final reactor.core.publisher.Flux<T> doOnCancel(java.lang.Runnable);
```

### doOnComplete

[Задание](flux/doOnComplete.md)

```java
public final reactor.core.publisher.Flux<T> doOnComplete(java.lang.Runnable);
```

### doOnDiscard

[Задание](flux/doOnDiscard.md)

```java
public final <R> reactor.core.publisher.Flux<T> doOnDiscard(java.lang.Class<R>, java.util.function.Consumer<? super R>);
```

### doOnEach

[Задание](flux/doOnEach.md)

```java
public final reactor.core.publisher.Flux<T> doOnEach(java.util.function.Consumer<? super reactor.core.publisher.Signal<T>>);
```

### doOnError

[Задание](flux/doOnError.md)

```java
public final reactor.core.publisher.Flux<T> doOnError(java.util.function.Consumer<? super java.lang.Throwable>);
public final <E extends java.lang.Throwable> reactor.core.publisher.Flux<T> doOnError(java.lang.Class<E>, java.util.function.Consumer<? super E>);
public final reactor.core.publisher.Flux<T> doOnError(java.util.function.Predicate<? super java.lang.Throwable>, java.util.function.Consumer<? super java.lang.Throwable>);
```

### doOnNext

[Задание](flux/doOnNext.md)

```java
public final reactor.core.publisher.Flux<T> doOnNext(java.util.function.Consumer<? super T>);
```

### doOnRequest

[Задание](flux/doOnRequest.md)

```java
public final reactor.core.publisher.Flux<T> doOnRequest(java.util.function.LongConsumer);
```

### doOnSubscribe

[Задание](flux/doOnSubscribe.md)

```java
public final reactor.core.publisher.Flux<T> doOnSubscribe(java.util.function.Consumer<? super org.reactivestreams.Subscription>);
```

### doOnTerminate

[Задание](flux/doOnTerminate.md)

```java
public final reactor.core.publisher.Flux<T> doOnTerminate(java.lang.Runnable);
```

### elapsed

[Задание](flux/elapsed.md)

```java
public final reactor.core.publisher.Flux<reactor.util.function.Tuple2<java.lang.Long, T>> elapsed();
public final reactor.core.publisher.Flux<reactor.util.function.Tuple2<java.lang.Long, T>> elapsed(reactor.core.scheduler.Scheduler);
```

### elementAt

[Задание](flux/elementAt.md)

```java
public final reactor.core.publisher.Mono<T> elementAt(int);
public final reactor.core.publisher.Mono<T> elementAt(int, T);
```

### empty

[Задание](flux/empty.md)

```java
public static <T> reactor.core.publisher.Flux<T> empty();
```

### error

[Задание](flux/error.md)

```java
public static <T> reactor.core.publisher.Flux<T> error(java.lang.Throwable);
public static <T> reactor.core.publisher.Flux<T> error(java.util.function.Supplier<? extends java.lang.Throwable>);
public static <O> reactor.core.publisher.Flux<O> error(java.lang.Throwable, boolean);
```

### expand

[Задание](flux/expand.md)

```java
public final reactor.core.publisher.Flux<T> expand(java.util.function.Function<? super T, ? extends org.reactivestreams.Publisher<? extends T>>, int);
public final reactor.core.publisher.Flux<T> expand(java.util.function.Function<? super T, ? extends org.reactivestreams.Publisher<? extends T>>);
```

### expandDeep

[Задание](flux/expandDeep.md)

```java
public final reactor.core.publisher.Flux<T> expandDeep(java.util.function.Function<? super T, ? extends org.reactivestreams.Publisher<? extends T>>, int);
public final reactor.core.publisher.Flux<T> expandDeep(java.util.function.Function<? super T, ? extends org.reactivestreams.Publisher<? extends T>>);
```

### filter

[Задание](flux/filter.md)

```java
public final reactor.core.publisher.Flux<T> filter(java.util.function.Predicate<? super T>);
```

### filterWhen

[Задание](flux/filterWhen.md)

```java
public final reactor.core.publisher.Flux<T> filterWhen(java.util.function.Function<? super T, ? extends org.reactivestreams.Publisher<java.lang.Boolean>>);
public final reactor.core.publisher.Flux<T> filterWhen(java.util.function.Function<? super T, ? extends org.reactivestreams.Publisher<java.lang.Boolean>>, int);
```

### first

[Задание](flux/first.md)

```java
public static <I> reactor.core.publisher.Flux<I> first(org.reactivestreams.Publisher<? extends I>...);
public static <I> reactor.core.publisher.Flux<I> first(java.lang.Iterable<? extends org.reactivestreams.Publisher<? extends I>>);
```

### firstWithSignal

[Задание](flux/firstWithSignal.md)

```java
public static <I> reactor.core.publisher.Flux<I> firstWithSignal(org.reactivestreams.Publisher<? extends I>...);
public static <I> reactor.core.publisher.Flux<I> firstWithSignal(java.lang.Iterable<? extends org.reactivestreams.Publisher<? extends I>>);
```

### firstWithValue

[Задание](flux/firstWithValue.md)

```java
public static <I> reactor.core.publisher.Flux<I> firstWithValue(java.lang.Iterable<? extends org.reactivestreams.Publisher<? extends I>>);
public static <I> reactor.core.publisher.Flux<I> firstWithValue(org.reactivestreams.Publisher<? extends I>, org.reactivestreams.Publisher<? extends I>...);
```

### flatMap

[Задание](flux/flatMap.md)

```java
public final <R> reactor.core.publisher.Flux<R> flatMap(java.util.function.Function<? super T, ? extends org.reactivestreams.Publisher<? extends R>>);
public final <V> reactor.core.publisher.Flux<V> flatMap(java.util.function.Function<? super T, ? extends org.reactivestreams.Publisher<? extends V>>, int);
public final <V> reactor.core.publisher.Flux<V> flatMap(java.util.function.Function<? super T, ? extends org.reactivestreams.Publisher<? extends V>>, int, int);
public final <R> reactor.core.publisher.Flux<R> flatMap(java.util.function.Function<? super T, ? extends org.reactivestreams.Publisher<? extends R>>, java.util.function.Function<? super java.lang.Throwable, ? extends org.reactivestreams.Publisher<? extends R>>, java.util.function.Supplier<? extends org.reactivestreams.Publisher<? extends R>>);
```

### flatMapDelayError

[Задание](flux/flatMapDelayError.md)

```java
public final <V> reactor.core.publisher.Flux<V> flatMapDelayError(java.util.function.Function<? super T, ? extends org.reactivestreams.Publisher<? extends V>>, int, int);
```

### flatMapIterable

[Задание](flux/flatMapIterable.md)

```java
public final <R> reactor.core.publisher.Flux<R> flatMapIterable(java.util.function.Function<? super T, ? extends java.lang.Iterable<? extends R>>);
public final <R> reactor.core.publisher.Flux<R> flatMapIterable(java.util.function.Function<? super T, ? extends java.lang.Iterable<? extends R>>, int);
```

### flatMapSequential

[Задание](flux/flatMapSequential.md)

```java
public final <R> reactor.core.publisher.Flux<R> flatMapSequential(java.util.function.Function<? super T, ? extends org.reactivestreams.Publisher<? extends R>>);
public final <R> reactor.core.publisher.Flux<R> flatMapSequential(java.util.function.Function<? super T, ? extends org.reactivestreams.Publisher<? extends R>>, int);
public final <R> reactor.core.publisher.Flux<R> flatMapSequential(java.util.function.Function<? super T, ? extends org.reactivestreams.Publisher<? extends R>>, int, int);
```

### flatMapSequentialDelayError

[Задание](flux/flatMapSequentialDelayError.md)

```java
public final <R> reactor.core.publisher.Flux<R> flatMapSequentialDelayError(java.util.function.Function<? super T, ? extends org.reactivestreams.Publisher<? extends R>>, int, int);
```

### from

[Задание](flux/from.md)

```java
public static <T> reactor.core.publisher.Flux<T> from(org.reactivestreams.Publisher<? extends T>);
```

### fromArray

[Задание](flux/fromArray.md)

```java
public static <T> reactor.core.publisher.Flux<T> fromArray(T[]);
```

### fromIterable

[Задание](flux/fromIterable.md)

```java
public static <T> reactor.core.publisher.Flux<T> fromIterable(java.lang.Iterable<? extends T>);
```

### fromStream

[Задание](flux/fromStream.md)

```java
public static <T> reactor.core.publisher.Flux<T> fromStream(java.util.stream.Stream<? extends T>);
public static <T> reactor.core.publisher.Flux<T> fromStream(java.util.function.Supplier<java.util.stream.Stream<? extends T>>);
```

### generate

[Задание](flux/generate.md)

```java
public static <T> reactor.core.publisher.Flux<T> generate(java.util.function.Consumer<reactor.core.publisher.SynchronousSink<T>>);
public static <T, S> reactor.core.publisher.Flux<T> generate(java.util.concurrent.Callable<S>, java.util.function.BiFunction<S, reactor.core.publisher.SynchronousSink<T>, S>);
public static <T, S> reactor.core.publisher.Flux<T> generate(java.util.concurrent.Callable<S>, java.util.function.BiFunction<S, reactor.core.publisher.SynchronousSink<T>, S>, java.util.function.Consumer<? super S>);
```

### getPrefetch

[Задание](flux/getPrefetch.md)

```java
public int getPrefetch();
```

### groupBy

[Задание](flux/groupBy.md)

```java
public final <K> reactor.core.publisher.Flux<reactor.core.publisher.GroupedFlux<K, T>> groupBy(java.util.function.Function<? super T, ? extends K>);
public final <K> reactor.core.publisher.Flux<reactor.core.publisher.GroupedFlux<K, T>> groupBy(java.util.function.Function<? super T, ? extends K>, int);
public final <K, V> reactor.core.publisher.Flux<reactor.core.publisher.GroupedFlux<K, V>> groupBy(java.util.function.Function<? super T, ? extends K>, java.util.function.Function<? super T, ? extends V>);
public final <K, V> reactor.core.publisher.Flux<reactor.core.publisher.GroupedFlux<K, V>> groupBy(java.util.function.Function<? super T, ? extends K>, java.util.function.Function<? super T, ? extends V>, int);
```

### groupJoin

[Задание](flux/groupJoin.md)

```java
public final <TRight, TLeftEnd, TRightEnd, R> reactor.core.publisher.Flux<R> groupJoin(org.reactivestreams.Publisher<? extends TRight>, java.util.function.Function<? super T, ? extends org.reactivestreams.Publisher<TLeftEnd>>, java.util.function.Function<? super TRight, ? extends org.reactivestreams.Publisher<TRightEnd>>, java.util.function.BiFunction<? super T, ? super reactor.core.publisher.Flux<TRight>, ? extends R>);
```

### handle

[Задание](flux/handle.md)

```java
public final <R> reactor.core.publisher.Flux<R> handle(java.util.function.BiConsumer<? super T, reactor.core.publisher.SynchronousSink<R>>);
```

### hasElement

[Задание](flux/hasElement.md)

```java
public final reactor.core.publisher.Mono<java.lang.Boolean> hasElement(T);
```

### hasElements

[Задание](flux/hasElements.md)

```java
public final reactor.core.publisher.Mono<java.lang.Boolean> hasElements();
```

### hide

[Задание](flux/hide.md)

```java
public reactor.core.publisher.Flux<T> hide();
```

### ignoreElements

[Задание](flux/ignoreElements.md)

```java
public final reactor.core.publisher.Mono<T> ignoreElements();
```

### index

[Задание](flux/index.md)

```java
public final reactor.core.publisher.Flux<reactor.util.function.Tuple2<java.lang.Long, T>> index();
public final <I> reactor.core.publisher.Flux<I> index(java.util.function.BiFunction<? super java.lang.Long, ? super T, ? extends I>);
```

### interval

[Задание](flux/interval.md)

```java
public static reactor.core.publisher.Flux<java.lang.Long> interval(java.time.Duration);
public static reactor.core.publisher.Flux<java.lang.Long> interval(java.time.Duration, java.time.Duration);
public static reactor.core.publisher.Flux<java.lang.Long> interval(java.time.Duration, reactor.core.scheduler.Scheduler);
public static reactor.core.publisher.Flux<java.lang.Long> interval(java.time.Duration, java.time.Duration, reactor.core.scheduler.Scheduler);
```

### join

[Задание](flux/join.md)

```java
public final <TRight, TLeftEnd, TRightEnd, R> reactor.core.publisher.Flux<R> join(org.reactivestreams.Publisher<? extends TRight>, java.util.function.Function<? super T, ? extends org.reactivestreams.Publisher<TLeftEnd>>, java.util.function.Function<? super TRight, ? extends org.reactivestreams.Publisher<TRightEnd>>, java.util.function.BiFunction<? super T, ? super TRight, ? extends R>);
```

### just

[Задание](flux/just.md)

```java
public static <T> reactor.core.publisher.Flux<T> just(T...);
public static <T> reactor.core.publisher.Flux<T> just(T);
```

### last

[Задание](flux/last.md)

```java
public final reactor.core.publisher.Mono<T> last();
public final reactor.core.publisher.Mono<T> last(T);
```

### limitRate

[Задание](flux/limitRate.md)

```java
public final reactor.core.publisher.Flux<T> limitRate(int);
public final reactor.core.publisher.Flux<T> limitRate(int, int);
```

### limitRequest

[Задание](flux/limitRequest.md)

```java
public final reactor.core.publisher.Flux<T> limitRequest(long);
```

### log

[Задание](flux/log.md)

```java
public final reactor.core.publisher.Flux<T> log();
public final reactor.core.publisher.Flux<T> log(java.lang.String);
public final reactor.core.publisher.Flux<T> log(java.lang.String, java.util.logging.Level, reactor.core.publisher.SignalType...);
public final reactor.core.publisher.Flux<T> log(java.lang.String, java.util.logging.Level, boolean, reactor.core.publisher.SignalType...);
public final reactor.core.publisher.Flux<T> log(reactor.util.Logger);
public final reactor.core.publisher.Flux<T> log(reactor.util.Logger, java.util.logging.Level, boolean, reactor.core.publisher.SignalType...);
```

### map

[Задание](flux/map.md)

```java
public final <V> reactor.core.publisher.Flux<V> map(java.util.function.Function<? super T, ? extends V>);
```

### mapNotNull

[Задание](flux/mapNotNull.md)

```java
public final <V> reactor.core.publisher.Flux<V> mapNotNull(java.util.function.Function<? super T, ? extends V>);
```

### materialize

[Задание](flux/materialize.md)

```java
public final reactor.core.publisher.Flux<reactor.core.publisher.Signal<T>> materialize();
```

### merge

[Задание](flux/merge.md)

```java
public static <T> reactor.core.publisher.Flux<T> merge(org.reactivestreams.Publisher<? extends org.reactivestreams.Publisher<? extends T>>);
public static <T> reactor.core.publisher.Flux<T> merge(org.reactivestreams.Publisher<? extends org.reactivestreams.Publisher<? extends T>>, int);
public static <T> reactor.core.publisher.Flux<T> merge(org.reactivestreams.Publisher<? extends org.reactivestreams.Publisher<? extends T>>, int, int);
public static <I> reactor.core.publisher.Flux<I> merge(java.lang.Iterable<? extends org.reactivestreams.Publisher<? extends I>>);
public static <I> reactor.core.publisher.Flux<I> merge(org.reactivestreams.Publisher<? extends I>...);
public static <I> reactor.core.publisher.Flux<I> merge(int, org.reactivestreams.Publisher<? extends I>...);
```

### mergeComparing

[Задание](flux/mergeComparing.md)

```java
public static <I extends java.lang.Comparable<? super I>> reactor.core.publisher.Flux<I> mergeComparing(org.reactivestreams.Publisher<? extends I>...);
public static <T> reactor.core.publisher.Flux<T> mergeComparing(java.util.Comparator<? super T>, org.reactivestreams.Publisher<? extends T>...);
public static <T> reactor.core.publisher.Flux<T> mergeComparing(int, java.util.Comparator<? super T>, org.reactivestreams.Publisher<? extends T>...);
```

### mergeComparingDelayError

[Задание](flux/mergeComparingDelayError.md)

```java
public static <T> reactor.core.publisher.Flux<T> mergeComparingDelayError(int, java.util.Comparator<? super T>, org.reactivestreams.Publisher<? extends T>...);
```

### mergeComparingWith

[Задание](flux/mergeComparingWith.md)

```java
public final reactor.core.publisher.Flux<T> mergeComparingWith(org.reactivestreams.Publisher<? extends T>, java.util.Comparator<? super T>);
```

### mergeDelayError

[Задание](flux/mergeDelayError.md)

```java
public static <I> reactor.core.publisher.Flux<I> mergeDelayError(int, org.reactivestreams.Publisher<? extends I>...);
```

### mergeOrdered

[Задание](flux/mergeOrdered.md)

```java
public static <I extends java.lang.Comparable<? super I>> reactor.core.publisher.Flux<I> mergeOrdered(org.reactivestreams.Publisher<? extends I>...);
public static <T> reactor.core.publisher.Flux<T> mergeOrdered(java.util.Comparator<? super T>, org.reactivestreams.Publisher<? extends T>...);
public static <T> reactor.core.publisher.Flux<T> mergeOrdered(int, java.util.Comparator<? super T>, org.reactivestreams.Publisher<? extends T>...);
```

### mergeOrderedWith

[Задание](flux/mergeOrderedWith.md)

```java
public final reactor.core.publisher.Flux<T> mergeOrderedWith(org.reactivestreams.Publisher<? extends T>, java.util.Comparator<? super T>);
```

### mergePriority

[Задание](flux/mergePriority.md)

```java
public static <I extends java.lang.Comparable<? super I>> reactor.core.publisher.Flux<I> mergePriority(org.reactivestreams.Publisher<? extends I>...);
public static <T> reactor.core.publisher.Flux<T> mergePriority(java.util.Comparator<? super T>, org.reactivestreams.Publisher<? extends T>...);
public static <T> reactor.core.publisher.Flux<T> mergePriority(int, java.util.Comparator<? super T>, org.reactivestreams.Publisher<? extends T>...);
```

### mergePriorityDelayError

[Задание](flux/mergePriorityDelayError.md)

```java
public static <T> reactor.core.publisher.Flux<T> mergePriorityDelayError(int, java.util.Comparator<? super T>, org.reactivestreams.Publisher<? extends T>...);
```

### mergeSequential

[Задание](flux/mergeSequential.md)

```java
public static <T> reactor.core.publisher.Flux<T> mergeSequential(org.reactivestreams.Publisher<? extends org.reactivestreams.Publisher<? extends T>>);
public static <T> reactor.core.publisher.Flux<T> mergeSequential(org.reactivestreams.Publisher<? extends org.reactivestreams.Publisher<? extends T>>, int, int);
public static <I> reactor.core.publisher.Flux<I> mergeSequential(org.reactivestreams.Publisher<? extends I>...);
public static <I> reactor.core.publisher.Flux<I> mergeSequential(int, org.reactivestreams.Publisher<? extends I>...);
public static <I> reactor.core.publisher.Flux<I> mergeSequential(java.lang.Iterable<? extends org.reactivestreams.Publisher<? extends I>>);
public static <I> reactor.core.publisher.Flux<I> mergeSequential(java.lang.Iterable<? extends org.reactivestreams.Publisher<? extends I>>, int, int);
```

### mergeSequentialDelayError

[Задание](flux/mergeSequentialDelayError.md)

```java
public static <T> reactor.core.publisher.Flux<T> mergeSequentialDelayError(org.reactivestreams.Publisher<? extends org.reactivestreams.Publisher<? extends T>>, int, int);
public static <I> reactor.core.publisher.Flux<I> mergeSequentialDelayError(int, org.reactivestreams.Publisher<? extends I>...);
public static <I> reactor.core.publisher.Flux<I> mergeSequentialDelayError(java.lang.Iterable<? extends org.reactivestreams.Publisher<? extends I>>, int, int);
```

### mergeWith

[Задание](flux/mergeWith.md)

```java
public final reactor.core.publisher.Flux<T> mergeWith(org.reactivestreams.Publisher<? extends T>);
```

### metrics

[Задание](flux/metrics.md)

```java
public final reactor.core.publisher.Flux<T> metrics();
```

### name

[Задание](flux/name.md)

```java
public final reactor.core.publisher.Flux<T> name(java.lang.String);
```

### never

[Задание](flux/never.md)

```java
public static <T> reactor.core.publisher.Flux<T> never();
```

### next

[Задание](flux/next.md)

```java
public final reactor.core.publisher.Mono<T> next();
```

### ofType

[Задание](flux/ofType.md)

```java
public final <U> reactor.core.publisher.Flux<U> ofType(java.lang.Class<U>);
```

### onBackpressureBuffer

[Задание](flux/onBackpressureBuffer.md)

```java
public final reactor.core.publisher.Flux<T> onBackpressureBuffer();
public final reactor.core.publisher.Flux<T> onBackpressureBuffer(int);
public final reactor.core.publisher.Flux<T> onBackpressureBuffer(int, java.util.function.Consumer<? super T>);
public final reactor.core.publisher.Flux<T> onBackpressureBuffer(int, reactor.core.publisher.BufferOverflowStrategy);
public final reactor.core.publisher.Flux<T> onBackpressureBuffer(int, java.util.function.Consumer<? super T>, reactor.core.publisher.BufferOverflowStrategy);
public final reactor.core.publisher.Flux<T> onBackpressureBuffer(java.time.Duration, int, java.util.function.Consumer<? super T>);
public final reactor.core.publisher.Flux<T> onBackpressureBuffer(java.time.Duration, int, java.util.function.Consumer<? super T>, reactor.core.scheduler.Scheduler);
```

### onBackpressureDrop

[Задание](flux/onBackpressureDrop.md)

```java
public final reactor.core.publisher.Flux<T> onBackpressureDrop();
public final reactor.core.publisher.Flux<T> onBackpressureDrop(java.util.function.Consumer<? super T>);
```

### onBackpressureError

[Задание](flux/onBackpressureError.md)

```java
public final reactor.core.publisher.Flux<T> onBackpressureError();
```

### onBackpressureLatest

[Задание](flux/onBackpressureLatest.md)

```java
public final reactor.core.publisher.Flux<T> onBackpressureLatest();
```

### onErrorComplete

[Задание](flux/onErrorComplete.md)

```java
public final reactor.core.publisher.Flux<T> onErrorComplete();
public final reactor.core.publisher.Flux<T> onErrorComplete(java.lang.Class<? extends java.lang.Throwable>);
public final reactor.core.publisher.Flux<T> onErrorComplete(java.util.function.Predicate<? super java.lang.Throwable>);
```

### onErrorContinue

[Задание](flux/onErrorContinue.md)

```java
public final reactor.core.publisher.Flux<T> onErrorContinue(java.util.function.BiConsumer<java.lang.Throwable, java.lang.Object>);
public final <E extends java.lang.Throwable> reactor.core.publisher.Flux<T> onErrorContinue(java.lang.Class<E>, java.util.function.BiConsumer<java.lang.Throwable, java.lang.Object>);
public final <E extends java.lang.Throwable> reactor.core.publisher.Flux<T> onErrorContinue(java.util.function.Predicate<E>, java.util.function.BiConsumer<java.lang.Throwable, java.lang.Object>);
```

### onErrorMap

[Задание](flux/onErrorMap.md)

```java
public final reactor.core.publisher.Flux<T> onErrorMap(java.util.function.Function<? super java.lang.Throwable, ? extends java.lang.Throwable>);
public final <E extends java.lang.Throwable> reactor.core.publisher.Flux<T> onErrorMap(java.lang.Class<E>, java.util.function.Function<? super E, ? extends java.lang.Throwable>);
public final reactor.core.publisher.Flux<T> onErrorMap(java.util.function.Predicate<? super java.lang.Throwable>, java.util.function.Function<? super java.lang.Throwable, ? extends java.lang.Throwable>);
```

### onErrorResume

[Задание](flux/onErrorResume.md)

```java
public final reactor.core.publisher.Flux<T> onErrorResume(java.util.function.Function<? super java.lang.Throwable, ? extends org.reactivestreams.Publisher<? extends T>>);
public final <E extends java.lang.Throwable> reactor.core.publisher.Flux<T> onErrorResume(java.lang.Class<E>, java.util.function.Function<? super E, ? extends org.reactivestreams.Publisher<? extends T>>);
public final reactor.core.publisher.Flux<T> onErrorResume(java.util.function.Predicate<? super java.lang.Throwable>, java.util.function.Function<? super java.lang.Throwable, ? extends org.reactivestreams.Publisher<? extends T>>);
```

### onErrorReturn

[Задание](flux/onErrorReturn.md)

```java
public final reactor.core.publisher.Flux<T> onErrorReturn(T);
public final <E extends java.lang.Throwable> reactor.core.publisher.Flux<T> onErrorReturn(java.lang.Class<E>, T);
public final reactor.core.publisher.Flux<T> onErrorReturn(java.util.function.Predicate<? super java.lang.Throwable>, T);
```

### onErrorStop

[Задание](flux/onErrorStop.md)

```java
public final reactor.core.publisher.Flux<T> onErrorStop();
```

### onTerminateDetach

[Задание](flux/onTerminateDetach.md)

```java
public final reactor.core.publisher.Flux<T> onTerminateDetach();
```

### or

[Задание](flux/or.md)

```java
public final reactor.core.publisher.Flux<T> or(org.reactivestreams.Publisher<? extends T>);
```

### parallel

[Задание](flux/parallel.md)

```java
public final reactor.core.publisher.ParallelFlux<T> parallel();
public final reactor.core.publisher.ParallelFlux<T> parallel(int);
public final reactor.core.publisher.ParallelFlux<T> parallel(int, int);
```

### publish

[Задание](flux/publish.md)

```java
public final reactor.core.publisher.ConnectableFlux<T> publish();
public final reactor.core.publisher.ConnectableFlux<T> publish(int);
public final <R> reactor.core.publisher.Flux<R> publish(java.util.function.Function<? super reactor.core.publisher.Flux<T>, ? extends org.reactivestreams.Publisher<? extends R>>);
public final <R> reactor.core.publisher.Flux<R> publish(java.util.function.Function<? super reactor.core.publisher.Flux<T>, ? extends org.reactivestreams.Publisher<? extends R>>, int);
```

### publishNext

[Задание](flux/publishNext.md)

```java
public final reactor.core.publisher.Mono<T> publishNext();
```

### publishOn

[Задание](flux/publishOn.md)

```java
public final reactor.core.publisher.Flux<T> publishOn(reactor.core.scheduler.Scheduler);
public final reactor.core.publisher.Flux<T> publishOn(reactor.core.scheduler.Scheduler, int);
public final reactor.core.publisher.Flux<T> publishOn(reactor.core.scheduler.Scheduler, boolean, int);
```

### push

[Задание](flux/push.md)

```java
public static <T> reactor.core.publisher.Flux<T> push(java.util.function.Consumer<? super reactor.core.publisher.FluxSink<T>>);
public static <T> reactor.core.publisher.Flux<T> push(java.util.function.Consumer<? super reactor.core.publisher.FluxSink<T>>, reactor.core.publisher.FluxSink$OverflowStrategy);
```

### range

[Задание](flux/range.md)

```java
public static reactor.core.publisher.Flux<java.lang.Integer> range(int, int);
```

### reduce

[Задание](flux/reduce.md)

```java
public final reactor.core.publisher.Mono<T> reduce(java.util.function.BiFunction<T, T, T>);
public final <A> reactor.core.publisher.Mono<A> reduce(A, java.util.function.BiFunction<A, ? super T, A>);
```

### reduceWith

[Задание](flux/reduceWith.md)

```java
public final <A> reactor.core.publisher.Mono<A> reduceWith(java.util.function.Supplier<A>, java.util.function.BiFunction<A, ? super T, A>);
```

### repeat

[Задание](flux/repeat.md)

```java
public final reactor.core.publisher.Flux<T> repeat();
public final reactor.core.publisher.Flux<T> repeat(java.util.function.BooleanSupplier);
public final reactor.core.publisher.Flux<T> repeat(long);
public final reactor.core.publisher.Flux<T> repeat(long, java.util.function.BooleanSupplier);
```

### repeatWhen

[Задание](flux/repeatWhen.md)

```java
public final reactor.core.publisher.Flux<T> repeatWhen(java.util.function.Function<reactor.core.publisher.Flux<java.lang.Long>, ? extends org.reactivestreams.Publisher<?>>);
```

### replay

[Задание](flux/replay.md)

```java
public final reactor.core.publisher.ConnectableFlux<T> replay();
public final reactor.core.publisher.ConnectableFlux<T> replay(int);
public final reactor.core.publisher.ConnectableFlux<T> replay(java.time.Duration);
public final reactor.core.publisher.ConnectableFlux<T> replay(int, java.time.Duration);
public final reactor.core.publisher.ConnectableFlux<T> replay(java.time.Duration, reactor.core.scheduler.Scheduler);
public final reactor.core.publisher.ConnectableFlux<T> replay(int, java.time.Duration, reactor.core.scheduler.Scheduler);
```

### retry

[Задание](flux/retry.md)

```java
public final reactor.core.publisher.Flux<T> retry();
public final reactor.core.publisher.Flux<T> retry(long);
```

### retryWhen

[Задание](flux/retryWhen.md)

```java
public final reactor.core.publisher.Flux<T> retryWhen(reactor.util.retry.Retry);
```

### sample

[Задание](flux/sample.md)

```java
public final reactor.core.publisher.Flux<T> sample(java.time.Duration);
public final <U> reactor.core.publisher.Flux<T> sample(org.reactivestreams.Publisher<U>);
```

### sampleFirst

[Задание](flux/sampleFirst.md)

```java
public final reactor.core.publisher.Flux<T> sampleFirst(java.time.Duration);
public final <U> reactor.core.publisher.Flux<T> sampleFirst(java.util.function.Function<? super T, ? extends org.reactivestreams.Publisher<U>>);
```

### sampleTimeout

[Задание](flux/sampleTimeout.md)

```java
public final <U> reactor.core.publisher.Flux<T> sampleTimeout(java.util.function.Function<? super T, ? extends org.reactivestreams.Publisher<U>>);
public final <U> reactor.core.publisher.Flux<T> sampleTimeout(java.util.function.Function<? super T, ? extends org.reactivestreams.Publisher<U>>, int);
```

### scan

[Задание](flux/scan.md)

```java
public final reactor.core.publisher.Flux<T> scan(java.util.function.BiFunction<T, T, T>);
public final <A> reactor.core.publisher.Flux<A> scan(A, java.util.function.BiFunction<A, ? super T, A>);
```

### scanWith

[Задание](flux/scanWith.md)

```java
public final <A> reactor.core.publisher.Flux<A> scanWith(java.util.function.Supplier<A>, java.util.function.BiFunction<A, ? super T, A>);
```

### share

[Задание](flux/share.md)

```java
public final reactor.core.publisher.Flux<T> share();
```

### shareNext

[Задание](flux/shareNext.md)

```java
public final reactor.core.publisher.Mono<T> shareNext();
```

### single

[Задание](flux/single.md)

```java
public final reactor.core.publisher.Mono<T> single();
public final reactor.core.publisher.Mono<T> single(T);
```

### singleOrEmpty

[Задание](flux/singleOrEmpty.md)

```java
public final reactor.core.publisher.Mono<T> singleOrEmpty();
```

### skip

[Задание](flux/skip.md)

```java
public final reactor.core.publisher.Flux<T> skip(long);
public final reactor.core.publisher.Flux<T> skip(java.time.Duration);
public final reactor.core.publisher.Flux<T> skip(java.time.Duration, reactor.core.scheduler.Scheduler);
```

### skipLast

[Задание](flux/skipLast.md)

```java
public final reactor.core.publisher.Flux<T> skipLast(int);
```

### skipUntil

[Задание](flux/skipUntil.md)

```java
public final reactor.core.publisher.Flux<T> skipUntil(java.util.function.Predicate<? super T>);
```

### skipUntilOther

[Задание](flux/skipUntilOther.md)

```java
public final reactor.core.publisher.Flux<T> skipUntilOther(org.reactivestreams.Publisher<?>);
```

### skipWhile

[Задание](flux/skipWhile.md)

```java
public final reactor.core.publisher.Flux<T> skipWhile(java.util.function.Predicate<? super T>);
```

### sort

[Задание](flux/sort.md)

```java
public final reactor.core.publisher.Flux<T> sort();
public final reactor.core.publisher.Flux<T> sort(java.util.Comparator<? super T>);
```

### startWith

[Задание](flux/startWith.md)

```java
public final reactor.core.publisher.Flux<T> startWith(java.lang.Iterable<? extends T>);
public final reactor.core.publisher.Flux<T> startWith(T...);
public final reactor.core.publisher.Flux<T> startWith(org.reactivestreams.Publisher<? extends T>);
```

### subscribe

[Задание](flux/subscribe.md)

```java
public final reactor.core.Disposable subscribe();
public final reactor.core.Disposable subscribe(java.util.function.Consumer<? super T>);
public final reactor.core.Disposable subscribe(java.util.function.Consumer<? super T>, java.util.function.Consumer<? super java.lang.Throwable>);
public final reactor.core.Disposable subscribe(java.util.function.Consumer<? super T>, java.util.function.Consumer<? super java.lang.Throwable>, java.lang.Runnable);
public final reactor.core.Disposable subscribe(java.util.function.Consumer<? super T>, java.util.function.Consumer<? super java.lang.Throwable>, java.lang.Runnable, java.util.function.Consumer<? super org.reactivestreams.Subscription>);
public final reactor.core.Disposable subscribe(java.util.function.Consumer<? super T>, java.util.function.Consumer<? super java.lang.Throwable>, java.lang.Runnable, reactor.util.context.Context);
public final void subscribe(org.reactivestreams.Subscriber<? super T>);
public abstract void subscribe(reactor.core.CoreSubscriber<? super T>);
```

### subscribeOn

[Задание](flux/subscribeOn.md)

```java
public final reactor.core.publisher.Flux<T> subscribeOn(reactor.core.scheduler.Scheduler);
public final reactor.core.publisher.Flux<T> subscribeOn(reactor.core.scheduler.Scheduler, boolean);
```

### subscribeWith

[Задание](flux/subscribeWith.md)

```java
public final <E extends org.reactivestreams.Subscriber<? super T>> E subscribeWith(E);
```

### switchIfEmpty

[Задание](flux/switchIfEmpty.md)

```java
public final reactor.core.publisher.Flux<T> switchIfEmpty(org.reactivestreams.Publisher<? extends T>);
```

### switchMap

[Задание](flux/switchMap.md)

```java
public final <V> reactor.core.publisher.Flux<V> switchMap(java.util.function.Function<? super T, org.reactivestreams.Publisher<? extends V>>);
public final <V> reactor.core.publisher.Flux<V> switchMap(java.util.function.Function<? super T, org.reactivestreams.Publisher<? extends V>>, int);
```

### switchOnFirst

[Задание](flux/switchOnFirst.md)

```java
public final <V> reactor.core.publisher.Flux<V> switchOnFirst(java.util.function.BiFunction<reactor.core.publisher.Signal<? extends T>, reactor.core.publisher.Flux<T>, org.reactivestreams.Publisher<? extends V>>);
public final <V> reactor.core.publisher.Flux<V> switchOnFirst(java.util.function.BiFunction<reactor.core.publisher.Signal<? extends T>, reactor.core.publisher.Flux<T>, org.reactivestreams.Publisher<? extends V>>, boolean);
```

### switchOnNext

[Задание](flux/switchOnNext.md)

```java
public static <T> reactor.core.publisher.Flux<T> switchOnNext(org.reactivestreams.Publisher<? extends org.reactivestreams.Publisher<? extends T>>);
public static <T> reactor.core.publisher.Flux<T> switchOnNext(org.reactivestreams.Publisher<? extends org.reactivestreams.Publisher<? extends T>>, int);
```

### tag

[Задание](flux/tag.md)

```java
public final reactor.core.publisher.Flux<T> tag(java.lang.String, java.lang.String);
```

### take

[Задание](flux/take.md)

```java
public final reactor.core.publisher.Flux<T> take(long);
public final reactor.core.publisher.Flux<T> take(long, boolean);
public final reactor.core.publisher.Flux<T> take(java.time.Duration);
public final reactor.core.publisher.Flux<T> take(java.time.Duration, reactor.core.scheduler.Scheduler);
```

### takeLast

[Задание](flux/takeLast.md)

```java
public final reactor.core.publisher.Flux<T> takeLast(int);
```

### takeUntil

[Задание](flux/takeUntil.md)

```java
public final reactor.core.publisher.Flux<T> takeUntil(java.util.function.Predicate<? super T>);
```

### takeUntilOther

[Задание](flux/takeUntilOther.md)

```java
public final reactor.core.publisher.Flux<T> takeUntilOther(org.reactivestreams.Publisher<?>);
```

### takeWhile

[Задание](flux/takeWhile.md)

```java
public final reactor.core.publisher.Flux<T> takeWhile(java.util.function.Predicate<? super T>);
```

### tap

[Задание](flux/tap.md)

```java
public final reactor.core.publisher.Flux<T> tap(java.util.function.Supplier<reactor.core.observability.SignalListener<T>>);
public final reactor.core.publisher.Flux<T> tap(java.util.function.Function<reactor.util.context.ContextView, reactor.core.observability.SignalListener<T>>);
public final reactor.core.publisher.Flux<T> tap(reactor.core.observability.SignalListenerFactory<T, ?>);
```

### then

[Задание](flux/then.md)

```java
public final reactor.core.publisher.Mono<java.lang.Void> then();
public final <V> reactor.core.publisher.Mono<V> then(reactor.core.publisher.Mono<V>);
```

### thenEmpty

[Задание](flux/thenEmpty.md)

```java
public final reactor.core.publisher.Mono<java.lang.Void> thenEmpty(org.reactivestreams.Publisher<java.lang.Void>);
```

### thenMany

[Задание](flux/thenMany.md)

```java
public final <V> reactor.core.publisher.Flux<V> thenMany(org.reactivestreams.Publisher<V>);
```

### timed

[Задание](flux/timed.md)

```java
public final reactor.core.publisher.Flux<reactor.core.publisher.Timed<T>> timed();
public final reactor.core.publisher.Flux<reactor.core.publisher.Timed<T>> timed(reactor.core.scheduler.Scheduler);
```

### timeout

[Задание](flux/timeout.md)

```java
public final reactor.core.publisher.Flux<T> timeout(java.time.Duration);
public final reactor.core.publisher.Flux<T> timeout(java.time.Duration, org.reactivestreams.Publisher<? extends T>);
public final reactor.core.publisher.Flux<T> timeout(java.time.Duration, reactor.core.scheduler.Scheduler);
public final reactor.core.publisher.Flux<T> timeout(java.time.Duration, org.reactivestreams.Publisher<? extends T>, reactor.core.scheduler.Scheduler);
public final <U> reactor.core.publisher.Flux<T> timeout(org.reactivestreams.Publisher<U>);
public final <U, V> reactor.core.publisher.Flux<T> timeout(org.reactivestreams.Publisher<U>, java.util.function.Function<? super T, ? extends org.reactivestreams.Publisher<V>>);
public final <U, V> reactor.core.publisher.Flux<T> timeout(org.reactivestreams.Publisher<U>, java.util.function.Function<? super T, ? extends org.reactivestreams.Publisher<V>>, org.reactivestreams.Publisher<? extends T>);
```

### timestamp

[Задание](flux/timestamp.md)

```java
public final reactor.core.publisher.Flux<reactor.util.function.Tuple2<java.lang.Long, T>> timestamp();
public final reactor.core.publisher.Flux<reactor.util.function.Tuple2<java.lang.Long, T>> timestamp(reactor.core.scheduler.Scheduler);
```

### toIterable

[Задание](flux/toIterable.md)

```java
public final java.lang.Iterable<T> toIterable();
public final java.lang.Iterable<T> toIterable(int);
public final java.lang.Iterable<T> toIterable(int, java.util.function.Supplier<java.util.Queue<T>>);
```

### toStream

[Задание](flux/toStream.md)

```java
public final java.util.stream.Stream<T> toStream();
public final java.util.stream.Stream<T> toStream(int);
```

### toString

[Задание](flux/toString.md)

```java
public java.lang.String toString();
```

### transform

[Задание](flux/transform.md)

```java
public final <V> reactor.core.publisher.Flux<V> transform(java.util.function.Function<? super reactor.core.publisher.Flux<T>, ? extends org.reactivestreams.Publisher<V>>);
```

### transformDeferred

[Задание](flux/transformDeferred.md)

```java
public final <V> reactor.core.publisher.Flux<V> transformDeferred(java.util.function.Function<? super reactor.core.publisher.Flux<T>, ? extends org.reactivestreams.Publisher<V>>);
```

### transformDeferredContextual

[Задание](flux/transformDeferredContextual.md)

```java
public final <V> reactor.core.publisher.Flux<V> transformDeferredContextual(java.util.function.BiFunction<? super reactor.core.publisher.Flux<T>, ? super reactor.util.context.ContextView, ? extends org.reactivestreams.Publisher<V>>);
```

### using

[Задание](flux/using.md)

```java
public static <T, D> reactor.core.publisher.Flux<T> using(java.util.concurrent.Callable<? extends D>, java.util.function.Function<? super D, ? extends org.reactivestreams.Publisher<? extends T>>, java.util.function.Consumer<? super D>);
public static <T, D> reactor.core.publisher.Flux<T> using(java.util.concurrent.Callable<? extends D>, java.util.function.Function<? super D, ? extends org.reactivestreams.Publisher<? extends T>>, java.util.function.Consumer<? super D>, boolean);
public static <T, D extends java.lang.AutoCloseable> reactor.core.publisher.Flux<T> using(java.util.concurrent.Callable<? extends D>, java.util.function.Function<? super D, ? extends org.reactivestreams.Publisher<? extends T>>);
public static <T, D extends java.lang.AutoCloseable> reactor.core.publisher.Flux<T> using(java.util.concurrent.Callable<? extends D>, java.util.function.Function<? super D, ? extends org.reactivestreams.Publisher<? extends T>>, boolean);
```

### usingWhen

[Задание](flux/usingWhen.md)

```java
public static <T, D> reactor.core.publisher.Flux<T> usingWhen(org.reactivestreams.Publisher<D>, java.util.function.Function<? super D, ? extends org.reactivestreams.Publisher<? extends T>>, java.util.function.Function<? super D, ? extends org.reactivestreams.Publisher<?>>);
public static <T, D> reactor.core.publisher.Flux<T> usingWhen(org.reactivestreams.Publisher<D>, java.util.function.Function<? super D, ? extends org.reactivestreams.Publisher<? extends T>>, java.util.function.Function<? super D, ? extends org.reactivestreams.Publisher<?>>, java.util.function.BiFunction<? super D, ? super java.lang.Throwable, ? extends org.reactivestreams.Publisher<?>>, java.util.function.Function<? super D, ? extends org.reactivestreams.Publisher<?>>);
```

### window

[Задание](flux/window.md)

```java
public final reactor.core.publisher.Flux<reactor.core.publisher.Flux<T>> window(int);
public final reactor.core.publisher.Flux<reactor.core.publisher.Flux<T>> window(int, int);
public final reactor.core.publisher.Flux<reactor.core.publisher.Flux<T>> window(org.reactivestreams.Publisher<?>);
public final reactor.core.publisher.Flux<reactor.core.publisher.Flux<T>> window(java.time.Duration);
public final reactor.core.publisher.Flux<reactor.core.publisher.Flux<T>> window(java.time.Duration, java.time.Duration);
public final reactor.core.publisher.Flux<reactor.core.publisher.Flux<T>> window(java.time.Duration, reactor.core.scheduler.Scheduler);
public final reactor.core.publisher.Flux<reactor.core.publisher.Flux<T>> window(java.time.Duration, java.time.Duration, reactor.core.scheduler.Scheduler);
```

### windowTimeout

[Задание](flux/windowTimeout.md)

```java
public final reactor.core.publisher.Flux<reactor.core.publisher.Flux<T>> windowTimeout(int, java.time.Duration);
public final reactor.core.publisher.Flux<reactor.core.publisher.Flux<T>> windowTimeout(int, java.time.Duration, boolean);
public final reactor.core.publisher.Flux<reactor.core.publisher.Flux<T>> windowTimeout(int, java.time.Duration, reactor.core.scheduler.Scheduler);
public final reactor.core.publisher.Flux<reactor.core.publisher.Flux<T>> windowTimeout(int, java.time.Duration, reactor.core.scheduler.Scheduler, boolean);
```

### windowUntil

[Задание](flux/windowUntil.md)

```java
public final reactor.core.publisher.Flux<reactor.core.publisher.Flux<T>> windowUntil(java.util.function.Predicate<T>);
public final reactor.core.publisher.Flux<reactor.core.publisher.Flux<T>> windowUntil(java.util.function.Predicate<T>, boolean);
public final reactor.core.publisher.Flux<reactor.core.publisher.Flux<T>> windowUntil(java.util.function.Predicate<T>, boolean, int);
```

### windowUntilChanged

[Задание](flux/windowUntilChanged.md)

```java
public final reactor.core.publisher.Flux<reactor.core.publisher.Flux<T>> windowUntilChanged();
public final <V> reactor.core.publisher.Flux<reactor.core.publisher.Flux<T>> windowUntilChanged(java.util.function.Function<? super T, ? super V>);
public final <V> reactor.core.publisher.Flux<reactor.core.publisher.Flux<T>> windowUntilChanged(java.util.function.Function<? super T, ? extends V>, java.util.function.BiPredicate<? super V, ? super V>);
```

### windowWhen

[Задание](flux/windowWhen.md)

```java
public final <U, V> reactor.core.publisher.Flux<reactor.core.publisher.Flux<T>> windowWhen(org.reactivestreams.Publisher<U>, java.util.function.Function<? super U, ? extends org.reactivestreams.Publisher<V>>);
```

### windowWhile

[Задание](flux/windowWhile.md)

```java
public final reactor.core.publisher.Flux<reactor.core.publisher.Flux<T>> windowWhile(java.util.function.Predicate<T>);
public final reactor.core.publisher.Flux<reactor.core.publisher.Flux<T>> windowWhile(java.util.function.Predicate<T>, int);
```

### withLatestFrom

[Задание](flux/withLatestFrom.md)

```java
public final <U, R> reactor.core.publisher.Flux<R> withLatestFrom(org.reactivestreams.Publisher<? extends U>, java.util.function.BiFunction<? super T, ? super U, ? extends R>);
```

### zip

[Задание](flux/zip.md)

```java
public static <T1, T2, O> reactor.core.publisher.Flux<O> zip(org.reactivestreams.Publisher<? extends T1>, org.reactivestreams.Publisher<? extends T2>, java.util.function.BiFunction<? super T1, ? super T2, ? extends O>);
public static <T1, T2> reactor.core.publisher.Flux<reactor.util.function.Tuple2<T1, T2>> zip(org.reactivestreams.Publisher<? extends T1>, org.reactivestreams.Publisher<? extends T2>);
public static <T1, T2, T3> reactor.core.publisher.Flux<reactor.util.function.Tuple3<T1, T2, T3>> zip(org.reactivestreams.Publisher<? extends T1>, org.reactivestreams.Publisher<? extends T2>, org.reactivestreams.Publisher<? extends T3>);
public static <T1, T2, T3, T4> reactor.core.publisher.Flux<reactor.util.function.Tuple4<T1, T2, T3, T4>> zip(org.reactivestreams.Publisher<? extends T1>, org.reactivestreams.Publisher<? extends T2>, org.reactivestreams.Publisher<? extends T3>, org.reactivestreams.Publisher<? extends T4>);
public static <T1, T2, T3, T4, T5> reactor.core.publisher.Flux<reactor.util.function.Tuple5<T1, T2, T3, T4, T5>> zip(org.reactivestreams.Publisher<? extends T1>, org.reactivestreams.Publisher<? extends T2>, org.reactivestreams.Publisher<? extends T3>, org.reactivestreams.Publisher<? extends T4>, org.reactivestreams.Publisher<? extends T5>);
public static <T1, T2, T3, T4, T5, T6> reactor.core.publisher.Flux<reactor.util.function.Tuple6<T1, T2, T3, T4, T5, T6>> zip(org.reactivestreams.Publisher<? extends T1>, org.reactivestreams.Publisher<? extends T2>, org.reactivestreams.Publisher<? extends T3>, org.reactivestreams.Publisher<? extends T4>, org.reactivestreams.Publisher<? extends T5>, org.reactivestreams.Publisher<? extends T6>);
public static <T1, T2, T3, T4, T5, T6, T7> reactor.core.publisher.Flux<reactor.util.function.Tuple7<T1, T2, T3, T4, T5, T6, T7>> zip(org.reactivestreams.Publisher<? extends T1>, org.reactivestreams.Publisher<? extends T2>, org.reactivestreams.Publisher<? extends T3>, org.reactivestreams.Publisher<? extends T4>, org.reactivestreams.Publisher<? extends T5>, org.reactivestreams.Publisher<? extends T6>, org.reactivestreams.Publisher<? extends T7>);
public static <T1, T2, T3, T4, T5, T6, T7, T8> reactor.core.publisher.Flux<reactor.util.function.Tuple8<T1, T2, T3, T4, T5, T6, T7, T8>> zip(org.reactivestreams.Publisher<? extends T1>, org.reactivestreams.Publisher<? extends T2>, org.reactivestreams.Publisher<? extends T3>, org.reactivestreams.Publisher<? extends T4>, org.reactivestreams.Publisher<? extends T5>, org.reactivestreams.Publisher<? extends T6>, org.reactivestreams.Publisher<? extends T7>, org.reactivestreams.Publisher<? extends T8>);
public static <O> reactor.core.publisher.Flux<O> zip(java.lang.Iterable<? extends org.reactivestreams.Publisher<?>>, java.util.function.Function<? super java.lang.Object[], ? extends O>);
public static <O> reactor.core.publisher.Flux<O> zip(java.lang.Iterable<? extends org.reactivestreams.Publisher<?>>, int, java.util.function.Function<? super java.lang.Object[], ? extends O>);
public static <I, O> reactor.core.publisher.Flux<O> zip(java.util.function.Function<? super java.lang.Object[], ? extends O>, org.reactivestreams.Publisher<? extends I>...);
public static <I, O> reactor.core.publisher.Flux<O> zip(java.util.function.Function<? super java.lang.Object[], ? extends O>, int, org.reactivestreams.Publisher<? extends I>...);
public static <TUPLE extends reactor.util.function.Tuple2, V> reactor.core.publisher.Flux<V> zip(org.reactivestreams.Publisher<? extends org.reactivestreams.Publisher<?>>, java.util.function.Function<? super TUPLE, ? extends V>);
```

### zipWith

[Задание](flux/zipWith.md)

```java
public final <T2> reactor.core.publisher.Flux<reactor.util.function.Tuple2<T, T2>> zipWith(org.reactivestreams.Publisher<? extends T2>);
public final <T2, V> reactor.core.publisher.Flux<V> zipWith(org.reactivestreams.Publisher<? extends T2>, java.util.function.BiFunction<? super T, ? super T2, ? extends V>);
public final <T2, V> reactor.core.publisher.Flux<V> zipWith(org.reactivestreams.Publisher<? extends T2>, int, java.util.function.BiFunction<? super T, ? super T2, ? extends V>);
public final <T2> reactor.core.publisher.Flux<reactor.util.function.Tuple2<T, T2>> zipWith(org.reactivestreams.Publisher<? extends T2>, int);
```

### zipWithIterable

[Задание](flux/zipWithIterable.md)

```java
public final <T2> reactor.core.publisher.Flux<reactor.util.function.Tuple2<T, T2>> zipWithIterable(java.lang.Iterable<? extends T2>);
public final <T2, V> reactor.core.publisher.Flux<V> zipWithIterable(java.lang.Iterable<? extends T2>, java.util.function.BiFunction<? super T, ? super T2, ? extends V>);
```
