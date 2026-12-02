# Flux.error

Создайте источник с IllegalArgumentException.

Реализуйте `apply(Input input)` в `src/main/java/dev/adel/trainer/exercises/flux/ErrorExercise.java`.
Используйте изучаемый метод; тесты проверяют поведение, а не наличие его имени в коде.

| Кейс | Вход | Ожидаемые onNext | Завершение |
|---|---|---|---|
| Обычный вход | `[1, 2, 3]` | `[]` | `java.lang.IllegalArgumentException` |
| Пустой вход | `[]` | `[]` | `java.lang.IllegalArgumentException` |
| Граничные значения | `[-1, 0, 2, 2]` | `[]` | `java.lang.IllegalArgumentException` |
| Ошибка источника | `onError(IllegalStateException("boom"))` | `[]` | `java.lang.IllegalArgumentException` |

Проверка: `./gradlew exerciseTest -Poperator=Flux.error`

[Документация API](https://projectreactor.io/docs/core/3.8.7/api/reactor/core/publisher/Flux.html) · [Эталон](../../src/test/java/dev/adel/trainer/solutions/flux/ErrorExercise.java)

Таймеры в тестах работают с виртуальным временем. `input.events()` — счётчик наблюдаемых побочных эффектов; `input.failure()` указывает ошибочный вход. В фабричных операторах вход может намеренно не использоваться — следуйте условию.
