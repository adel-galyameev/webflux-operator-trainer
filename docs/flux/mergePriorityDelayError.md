# Flux.mergePriorityDelayError

Объедините отсортированный source и [1,4] через mergePriorityDelayError. Priority выбирает минимум только среди доступных сейчас элементов.

Реализуйте `apply(Input input)` в `src/main/java/dev/adel/trainer/exercises/flux/MergePriorityDelayErrorExercise.java`.
Используйте изучаемый метод; тесты проверяют поведение, а не наличие его имени в коде.

| Кейс | Вход | Ожидаемые onNext | Завершение |
|---|---|---|---|
| Обычный вход | `[1, 2, 3]` | `['1', '2', '3', '1', '4']` | `onComplete` |
| Пустой вход | `[]` | `['1', '4']` | `onComplete` |
| Граничные значения | `[-1, 0, 2, 2]` | `['-1', '0', '2', '2', '1', '4']` | `onComplete` |
| Ошибка источника | `onError(IllegalStateException("boom"))` | `['1', '4']` | `java.lang.IllegalStateException` |

Проверка: `./gradlew exerciseTest -Poperator=Flux.mergePriorityDelayError`

[Документация API](https://projectreactor.io/docs/core/3.8.7/api/reactor/core/publisher/Flux.html) · [Эталон](../../src/test/java/dev/adel/trainer/solutions/flux/MergePriorityDelayErrorExercise.java)

Таймеры в тестах работают с виртуальным временем. `input.events()` — счётчик наблюдаемых побочных эффектов; `input.failure()` указывает ошибочный вход. В фабричных операторах вход может намеренно не использоваться — следуйте условию.
