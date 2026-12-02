# Практика Spring WebFlux: заказы

Реализуйте шесть методов в `src/main/java/dev/adel/trainer/exercises/webflux/WebFluxExercises.java`.
Не изменяйте контроллер ради прохождения тестов. Возвращайте Mono / Flux; не вызывайте block() или subscribe().

Данные при старте:

| id | Клиент | Сумма | Оплачен |
|---|---|---|---|
| 1 | Анна | 100 | да |
| 2 | Борис | 250 | нет |
| 3 | Анна | 300 | да |
| 4 | Вера | 50 | да |

| Метод | Задача и кейсы | Операторы для практики |
|---|---|---|
| find | id=1 → Анна; 999 и -1 → пусто, контроллер вернёт 404 | Mono, switchIfEmpty |
| paid | minimum=0 → id 1,3,4; 100 → 1,3; 999 → [] | filter |
| revenue | начальная сумма 450; после оплаты id=2 → 700; повторная оплата id=1 не меняет 450 | map, reduce |
| byCustomer | Анна=400, Вера=50; неоплаченный заказ Бориса не включается | groupBy, flatMap, collectMap |
| batch | [3,999,1,3] → [3,1,3]; [] → []; [888,999] → [] | concatMap |
| pay | id=2 сохраняется с paid=true; id=1 остаётся оплаченным; 999 → 404 | map, flatMap |

Проверка ваших решений: `./gradlew webfluxTest`. Эталоны включены в `./gradlew test` и лежат в `src/test/java/dev/adel/trainer/solutions/webflux/WebFluxSolutions.java`.

Тесты используют WebTestClient с настоящими HTTP-кодеками и маршрутизацией контроллера без открытия TCP-порта. Для ручных запросов запустите `./gradlew bootRun` и используйте `requests.http`. У каждого теста свой репозиторий, поэтому результаты не зависят от порядка тестов.
