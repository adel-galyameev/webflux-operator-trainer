# Mono.mergeWith

Объедините источник с Mono.just(9) конкурентно; отсортируйте результат для проверки.

Реализуйте `apply(Input input)` в `src/main/java/dev/adel/trainer/exercises/mono/MergeWithExercise.java`.
Используйте изучаемый метод; тесты проверяют поведение, а не наличие его имени в коде.

| Кейс | Вход | Ожидаемые onNext | Завершение |
|---|---|---|---|
| Обычный вход | `[2]` | `['2', '9']` | `onComplete` |
| Пустой вход | `[]` | `['9']` | `onComplete` |
| Граничные значения | `[-1]` | `['-1', '9']` | `onComplete` |
| Ошибка источника | `onError(IllegalStateException("boom"))` | `[]` | `java.lang.IllegalStateException` |

Проверка: `./gradlew exerciseTest -Poperator=Mono.mergeWith`

[Документация API](https://projectreactor.io/docs/core/3.8.7/api/reactor/core/publisher/Mono.html) · [Эталон](../../src/test/java/dev/adel/trainer/solutions/mono/MergeWithExercise.java)

Таймеры в тестах работают с виртуальным временем. `input.events()` — счётчик наблюдаемых побочных эффектов; `input.failure()` указывает ошибочный вход. В фабричных операторах вход может намеренно не использоваться — следуйте условию.
