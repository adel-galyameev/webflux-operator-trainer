# Маршрут обучения

Рекомендуемый темп: 3–5 операторов за занятие. Сначала предскажите сигналы на бумаге, затем напишите код, запустите проверку и сравните с эталоном. Общие имена есть у Mono и Flux — проходите оба типа: семантика иногда различается.

| Этап | Операторы | Вопрос для самопроверки |
|---|---|---|
| 1. Источники | just, justOrEmpty, empty, error, never, fromIterable, fromArray, range, fromSupplier, fromCallable, defer | Когда вычисляется значение? Что означает null? |
| 2. Преобразование | map, mapNotNull, filter, filterWhen, handle, cast, ofType | Когда нужен map, а когда flatMap? |
| 3. Асинхронная композиция | flatMap, flatMapMany, flatMapIterable, concatMap, flatMapSequential, switchMap | В каком порядке подписки и результаты? |
| 4. Пустота и cardinality | defaultIfEmpty, switchIfEmpty, next, last, elementAt, single, singleOrEmpty, singleOptional, hasElement, hasElements | Чем пустое завершение отличается от ошибки? |
| 5. Объединение | concat, concatWith, merge, zip, zipWith, zipWhen, combineLatest, withLatestFrom, firstWithSignal, firstWithValue | Что будет при пустом источнике? Нужно ли значение от каждого? |
| 6. Ошибки | onErrorReturn, onErrorResume, onErrorMap, onErrorComplete, retry, retryWhen, onErrorContinue, onErrorStop | Где начинается новая подписка? Какие ошибки onErrorContinue не перехватит? |
| 7. Завершение | then, thenReturn, thenMany, thenEmpty, and, when, whenDelayError, ignoreElement, ignoreElements | Почему после Mono<Void> не вызывается map? |
| 8. Агрегации | collectList, collectMap, collectMultimap, collectSortedList, reduce, reduceWith, scan, scanWith, count, all, any | Какие операторы требуют завершения источника? |
| 9. Ограничения | take, skip, takeLast, skipLast, takeWhile, takeUntil, skipWhile, skipUntil, distinct, distinctUntilChanged | Какие операторы хранят состояние? Кто отменяет upstream? |
| 10. Время | delay, interval, delayElement, delayElements, delaySubscription, delayUntil, timeout, sample, sampleFirst, sampleTimeout, elapsed, timestamp, timed | Чем timeout отличается от Mono.take(Duration)? |
| 11. Побочные эффекты | doOnNext, doOnSuccess, doOnError, doOnComplete, doOnEach, doOnSubscribe, doOnRequest, doFirst, doFinally, doOnCancel, doOnDiscard | Вызывается ли doOnSuccess при пустом Mono? |
| 12. Demand и scheduler | limitRate, onBackpressureBuffer, onBackpressureDrop, onBackpressureLatest, onBackpressureError, subscribeOn, publishOn, parallel | Где выполняется код? Что происходит при request(0)? |
| 13. Горячие источники и повторы | cache, cacheInvalidateIf, cacheInvalidateWhen, share, shareNext, publish, replay, repeat, repeatWhen, repeatWhenEmpty | Сколько раз реально вызван источник? |
| 14. Контекст и ресурсы | contextWrite, deferContextual, transformDeferredContextual, using, usingWhen, cancelOn | В какую сторону виден Context? Освобождается ли ресурс при отмене? |
| 15. Группы и рекурсия | buffer*, window*, groupBy, join, groupJoin, expand, expandDeep | Может ли группа остаться без подписчика? Каков порядок обхода? |
| 16. Адаптация и диагностика | create, push, generate, fromFuture, fromCompletionStage, toFuture, materialize, dematerialize, tap, checkpoint, log | Как сохранить отмену при адаптации callback API? |
| 17. HTTP | WebFluxExercises | Как пустой Mono превращается в 404? Почему внутри handler не нужен subscribe? |

После каждого этапа откройте [каталог](CATALOG.md) и найдите оставшиеся варианты. Семейства `*DelayError` изучайте рядом с обычными версиями, а устаревшие методы — в последнюю очередь.

## Полезные эксперименты после обязательных кейсов

- `just` против `defer` / `fromSupplier`: измените переменную между сборкой цепочки и подпиской.
- `zip` с `Mono.empty()` и `Mono<Void>`: проверьте вызов combinator и подписку на соседние источники.
- `flatMap` против `concatMap` / `flatMapSequential`: откройте `AsyncCompositionTest`, поменяйте задержки и concurrency.
- `onErrorResume` внутри flatMap и после flatMap: сравните область восстановления.
- `cache` / `share` / `replay`: подключите двух подписчиков в разное время; посчитайте подписки upstream.
- `bufferTimeout` / `windowTimeout`: меняйте поток входных событий и размер demand.
- `contextWrite`: переместите его выше и ниже `deferContextual`.
- `usingWhen`: добавьте отдельные cleanup-пути для error и cancel.
- `publishOn` / `subscribeOn`: запишите имена потоков до и после каждого оператора.

В условиях специально встречаются блокирующие адаптеры (`block`, `toIterable`, `toStream`): они нужны для изучения границ API. В HTTP-заданиях возвращайте цепочку без block/subscribe.
