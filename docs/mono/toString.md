# Mono.toString

Получите диагностическое строковое представление источника и проверьте, что оно непустое.

Реализуйте `apply(Input input)` в `src/main/java/dev/adel/trainer/exercises/mono/ToStringExercise.java`.
Используйте изучаемый метод; тесты проверяют поведение, а не наличие его имени в коде.

| Кейс | Вход | Ожидаемые onNext | Завершение |
|---|---|---|---|
| Обычный вход | `[2]` | `['true']` | `onComplete` |
| Пустой вход | `[]` | `['true']` | `onComplete` |
| Граничные значения | `[-1]` | `['true']` | `onComplete` |
| Ошибка источника | `onError(IllegalStateException("boom"))` | `['true']` | `onComplete` |

Проверка: `./gradlew exerciseTest -Poperator=Mono.toString`

[Документация API](https://projectreactor.io/docs/core/3.8.7/api/reactor/core/publisher/Mono.html) · [Эталон](../../src/test/java/dev/adel/trainer/solutions/mono/ToStringExercise.java)

Таймеры в тестах работают с виртуальным временем. `input.events()` — счётчик наблюдаемых побочных эффектов; `input.failure()` указывает ошибочный вход. В фабричных операторах вход может намеренно не использоваться — следуйте условию.
