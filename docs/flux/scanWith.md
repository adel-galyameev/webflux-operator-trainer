# Flux.scanWith

Выдайте seed=10 и промежуточные суммы.

Реализуйте `apply(Input input)` в `src/main/java/dev/adel/trainer/exercises/flux/ScanWithExercise.java`.
Используйте изучаемый метод; тесты проверяют поведение, а не наличие его имени в коде.

| Кейс | Вход | Ожидаемые onNext | Завершение |
|---|---|---|---|
| Обычный вход | `[1, 2, 3]` | `['10', '11', '13', '16']` | `onComplete` |
| Пустой вход | `[]` | `['10']` | `onComplete` |
| Граничные значения | `[-1, 0, 2, 2]` | `['10', '9', '9', '11', '13']` | `onComplete` |
| Ошибка источника | `onError(IllegalStateException("boom"))` | `['10']` | `java.lang.IllegalStateException` |

Проверка: `./gradlew exerciseTest -Poperator=Flux.scanWith`

[Документация API](https://projectreactor.io/docs/core/3.8.7/api/reactor/core/publisher/Flux.html) · [Эталон](../../src/test/java/dev/adel/trainer/solutions/flux/ScanWithExercise.java)

Таймеры в тестах работают с виртуальным временем. `input.events()` — счётчик наблюдаемых побочных эффектов; `input.failure()` указывает ошибочный вход. В фабричных операторах вход может намеренно не использоваться — следуйте условию.
