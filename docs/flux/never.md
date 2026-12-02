# Flux.never

Создайте источник без сигналов; тест отменит подписку.

Реализуйте `apply(Input input)` в `src/main/java/dev/adel/trainer/exercises/flux/NeverExercise.java`.
Используйте изучаемый метод; тесты проверяют поведение, а не наличие его имени в коде.

| Кейс | Вход | Ожидаемые onNext | Завершение |
|---|---|---|---|
| Обычный вход | `[1, 2, 3]` | `[]` | `cancel после проверки отсутствия сигналов` |
| Пустой вход | `[]` | `[]` | `cancel после проверки отсутствия сигналов` |
| Граничные значения | `[-1, 0, 2, 2]` | `[]` | `cancel после проверки отсутствия сигналов` |
| Ошибка источника | `onError(IllegalStateException("boom"))` | `[]` | `cancel после проверки отсутствия сигналов` |

Проверка: `./gradlew exerciseTest -Poperator=Flux.never`

[Документация API](https://projectreactor.io/docs/core/3.8.7/api/reactor/core/publisher/Flux.html) · [Эталон](../../src/test/java/dev/adel/trainer/solutions/flux/NeverExercise.java)

Таймеры в тестах работают с виртуальным временем. `input.events()` — счётчик наблюдаемых побочных эффектов; `input.failure()` указывает ошибочный вход. В фабричных операторах вход может намеренно не использоваться — следуйте условию.
