# Mono.materialize

Превратите сигналы в данные: next:значение, complete или error:сообщение.

Реализуйте `apply(Input input)` в `src/main/java/dev/adel/trainer/exercises/mono/MaterializeExercise.java`.
Используйте изучаемый метод; тесты проверяют поведение, а не наличие его имени в коде.

| Кейс | Вход | Ожидаемые onNext | Завершение |
|---|---|---|---|
| Обычный вход | `[2]` | `['next:2']` | `onComplete` |
| Пустой вход | `[]` | `['complete']` | `onComplete` |
| Граничные значения | `[-1]` | `['next:-1']` | `onComplete` |
| Ошибка источника | `onError(IllegalStateException("boom"))` | `['error:boom']` | `onComplete` |

Проверка: `./gradlew exerciseTest -Poperator=Mono.materialize`

[Документация API](https://projectreactor.io/docs/core/3.8.7/api/reactor/core/publisher/Mono.html) · [Эталон](../../src/test/java/dev/adel/trainer/solutions/mono/MaterializeExercise.java)

Таймеры в тестах работают с виртуальным временем. `input.events()` — счётчик наблюдаемых побочных эффектов; `input.failure()` указывает ошибочный вход. В фабричных операторах вход может намеренно не использоваться — следуйте условию.
