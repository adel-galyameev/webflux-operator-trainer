# Mono.just

Создайте источник, выдающий 7.

Реализуйте `apply(Input input)` в `src/main/java/dev/adel/trainer/exercises/mono/JustExercise.java`.
Используйте изучаемый метод; тесты проверяют поведение, а не наличие его имени в коде.

| Кейс | Вход | Ожидаемые onNext | Завершение |
|---|---|---|---|
| Обычный вход | `[2]` | `['7']` | `onComplete` |
| Пустой вход | `[]` | `['7']` | `onComplete` |
| Граничные значения | `[-1]` | `['7']` | `onComplete` |
| Ошибка источника | `onError(IllegalStateException("boom"))` | `['7']` | `onComplete` |

Проверка: `./gradlew exerciseTest -Poperator=Mono.just`

[Документация API](https://projectreactor.io/docs/core/3.8.7/api/reactor/core/publisher/Mono.html) · [Эталон](../../src/test/java/dev/adel/trainer/solutions/mono/JustExercise.java)

Таймеры в тестах работают с виртуальным временем. `input.events()` — счётчик наблюдаемых побочных эффектов; `input.failure()` указывает ошибочный вход. В фабричных операторах вход может намеренно не использоваться — следуйте условию.
