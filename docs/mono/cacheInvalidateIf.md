# Mono.cacheInvalidateIf

Кэшируйте значение; инвалидируйте отрицательный кэш при следующей подписке. Пустой источник приводит к NoSuchElementException.

Реализуйте `apply(Input input)` в `src/main/java/dev/adel/trainer/exercises/mono/CacheInvalidateIfExercise.java`.
Используйте изучаемый метод; тесты проверяют поведение, а не наличие его имени в коде.

| Кейс | Вход | Ожидаемые onNext | Завершение |
|---|---|---|---|
| Обычный вход | `[2]` | `['2']` | `onComplete` |
| Пустой вход | `[]` | `[]` | `java.util.NoSuchElementException` |
| Граничные значения | `[-1]` | `['-1']` | `onComplete` |
| Ошибка источника | `onError(IllegalStateException("boom"))` | `[]` | `java.lang.IllegalStateException` |

Проверка: `./gradlew exerciseTest -Poperator=Mono.cacheInvalidateIf`

[Документация API](https://projectreactor.io/docs/core/3.8.7/api/reactor/core/publisher/Mono.html) · [Эталон](../../src/test/java/dev/adel/trainer/solutions/mono/CacheInvalidateIfExercise.java)

Таймеры в тестах работают с виртуальным временем. `input.events()` — счётчик наблюдаемых побочных эффектов; `input.failure()` указывает ошибочный вход. В фабричных операторах вход может намеренно не использоваться — следуйте условию.
