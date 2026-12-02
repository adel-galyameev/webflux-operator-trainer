# Flux.switchIfEmpty

Переключитесь на резервный Mono.just(99), только если источник пуст.

Реализуйте `apply(Input input)` в `src/main/java/dev/adel/trainer/exercises/flux/SwitchIfEmptyExercise.java`.
Используйте изучаемый метод; тесты проверяют поведение, а не наличие его имени в коде.

| Кейс | Вход | Ожидаемые onNext | Завершение |
|---|---|---|---|
| Обычный вход | `[1, 2, 3]` | `['1', '2', '3']` | `onComplete` |
| Пустой вход | `[]` | `['99']` | `onComplete` |
| Граничные значения | `[-1, 0, 2, 2]` | `['-1', '0', '2', '2']` | `onComplete` |
| Ошибка источника | `onError(IllegalStateException("boom"))` | `[]` | `java.lang.IllegalStateException` |

Проверка: `./gradlew exerciseTest -Poperator=Flux.switchIfEmpty`

[Документация API](https://projectreactor.io/docs/core/3.8.7/api/reactor/core/publisher/Flux.html) · [Эталон](../../src/test/java/dev/adel/trainer/solutions/flux/SwitchIfEmptyExercise.java)

Таймеры в тестах работают с виртуальным временем. `input.events()` — счётчик наблюдаемых побочных эффектов; `input.failure()` указывает ошибочный вход. В фабричных операторах вход может намеренно не использоваться — следуйте условию.
