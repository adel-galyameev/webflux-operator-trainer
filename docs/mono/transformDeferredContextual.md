# Mono.transformDeferredContextual

Получите множитель 10 из Context и примените его при подписке.

Реализуйте `apply(Input input)` в `src/main/java/dev/adel/trainer/exercises/mono/TransformDeferredContextualExercise.java`.
Используйте изучаемый метод; тесты проверяют поведение, а не наличие его имени в коде.

| Кейс | Вход | Ожидаемые onNext | Завершение |
|---|---|---|---|
| Обычный вход | `[2]` | `['20']` | `onComplete` |
| Пустой вход | `[]` | `[]` | `onComplete` |
| Граничные значения | `[-1]` | `['-10']` | `onComplete` |
| Ошибка источника | `onError(IllegalStateException("boom"))` | `[]` | `java.lang.IllegalStateException` |

Проверка: `./gradlew exerciseTest -Poperator=Mono.transformDeferredContextual`

[Документация API](https://projectreactor.io/docs/core/3.8.7/api/reactor/core/publisher/Mono.html) · [Эталон](../../src/test/java/dev/adel/trainer/solutions/mono/TransformDeferredContextualExercise.java)

Таймеры в тестах работают с виртуальным временем. `input.events()` — счётчик наблюдаемых побочных эффектов; `input.failure()` указывает ошибочный вход. В фабричных операторах вход может намеренно не использоваться — следуйте условию.
