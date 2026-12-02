# Flux.firstWithValue

Выберите первый источник, выдавший значение; пустоту и ошибку первого компенсирует 99.

Реализуйте `apply(Input input)` в `src/main/java/dev/adel/trainer/exercises/flux/FirstWithValueExercise.java`.
Используйте изучаемый метод; тесты проверяют поведение, а не наличие его имени в коде.

| Кейс | Вход | Ожидаемые onNext | Завершение |
|---|---|---|---|
| Обычный вход | `[1, 2, 3]` | `['1', '2', '3']` | `onComplete` |
| Пустой вход | `[]` | `['99']` | `onComplete` |
| Граничные значения | `[-1, 0, 2, 2]` | `['-1', '0', '2', '2']` | `onComplete` |
| Ошибка источника | `onError(IllegalStateException("boom"))` | `['99']` | `onComplete` |

Проверка: `./gradlew exerciseTest -Poperator=Flux.firstWithValue`

[Документация API](https://projectreactor.io/docs/core/3.8.7/api/reactor/core/publisher/Flux.html) · [Эталон](../../src/test/java/dev/adel/trainer/solutions/flux/FirstWithValueExercise.java)

Таймеры в тестах работают с виртуальным временем. `input.events()` — счётчик наблюдаемых побочных эффектов; `input.failure()` указывает ошибочный вход. В фабричных операторах вход может намеренно не использоваться — следуйте условию.
