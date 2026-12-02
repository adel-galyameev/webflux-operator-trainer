# Mono.delay

Через секунду выдайте 0L.

Реализуйте `apply(Input input)` в `src/main/java/dev/adel/trainer/exercises/mono/DelayExercise.java`.
Используйте изучаемый метод; тесты проверяют поведение, а не наличие его имени в коде.

| Кейс | Вход | Ожидаемые onNext | Завершение |
|---|---|---|---|
| Обычный вход | `[2]` | `['0']` | `onComplete` |
| Пустой вход | `[]` | `['0']` | `onComplete` |
| Граничные значения | `[-1]` | `['0']` | `onComplete` |
| Ошибка источника | `onError(IllegalStateException("boom"))` | `['0']` | `onComplete` |

Проверка: `./gradlew exerciseTest -Poperator=Mono.delay`

[Документация API](https://projectreactor.io/docs/core/3.8.7/api/reactor/core/publisher/Mono.html) · [Эталон](../../src/test/java/dev/adel/trainer/solutions/mono/DelayExercise.java)

Таймеры в тестах работают с виртуальным временем. `input.events()` — счётчик наблюдаемых побочных эффектов; `input.failure()` указывает ошибочный вход. В фабричных операторах вход может намеренно не использоваться — следуйте условию.
