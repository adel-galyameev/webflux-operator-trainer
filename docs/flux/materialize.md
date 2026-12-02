# Flux.materialize

Превратите сигналы в данные: next:значение, complete или error:сообщение.

Реализуйте `apply(Input input)` в `src/main/java/dev/adel/trainer/exercises/flux/MaterializeExercise.java`.
Используйте изучаемый метод; тесты проверяют поведение, а не наличие его имени в коде.

| Кейс | Вход | Ожидаемые onNext | Завершение |
|---|---|---|---|
| Обычный вход | `[1, 2, 3]` | `['next:1', 'next:2', 'next:3', 'complete']` | `onComplete` |
| Пустой вход | `[]` | `['complete']` | `onComplete` |
| Граничные значения | `[-1, 0, 2, 2]` | `['next:-1', 'next:0', 'next:2', 'next:2', 'complete']` | `onComplete` |
| Ошибка источника | `onError(IllegalStateException("boom"))` | `['error:boom']` | `onComplete` |

Проверка: `./gradlew exerciseTest -Poperator=Flux.materialize`

[Документация API](https://projectreactor.io/docs/core/3.8.7/api/reactor/core/publisher/Flux.html) · [Эталон](../../src/test/java/dev/adel/trainer/solutions/flux/MaterializeExercise.java)

Таймеры в тестах работают с виртуальным временем. `input.events()` — счётчик наблюдаемых побочных эффектов; `input.failure()` указывает ошибочный вход. В фабричных операторах вход может намеренно не использоваться — следуйте условию.
