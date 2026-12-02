# Flux.getPrefetch

Прочитайте подсказку prefetch; -1 обозначает неопределённое значение.

Реализуйте `apply(Input input)` в `src/main/java/dev/adel/trainer/exercises/flux/GetPrefetchExercise.java`.
Используйте изучаемый метод; тесты проверяют поведение, а не наличие его имени в коде.

| Кейс | Вход | Ожидаемые onNext | Завершение |
|---|---|---|---|
| Обычный вход | `[1, 2, 3]` | `['true']` | `onComplete` |
| Пустой вход | `[]` | `['true']` | `onComplete` |
| Граничные значения | `[-1, 0, 2, 2]` | `['true']` | `onComplete` |
| Ошибка источника | `onError(IllegalStateException("boom"))` | `['true']` | `onComplete` |

Проверка: `./gradlew exerciseTest -Poperator=Flux.getPrefetch`

[Документация API](https://projectreactor.io/docs/core/3.8.7/api/reactor/core/publisher/Flux.html) · [Эталон](../../src/test/java/dev/adel/trainer/solutions/flux/GetPrefetchExercise.java)

Таймеры в тестах работают с виртуальным временем. `input.events()` — счётчик наблюдаемых побочных эффектов; `input.failure()` указывает ошибочный вход. В фабричных операторах вход может намеренно не использоваться — следуйте условию.
