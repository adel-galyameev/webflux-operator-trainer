# Тренажёр Mono / Flux / Spring WebFlux

Java 21 · Spring Boot 4.1.1 · Reactor 3.8.7 · Gradle Wrapper 9.7.1.

Здесь **308 заданий по именам методов** (`118 Mono + 190 Flux`), **по 4 сценария на каждое — 1 232 базовых проверки**, дополнительные проверки сложных контрактов и 6 прикладных HTTP-заданий. Условия на русском, решения отделены от ваших файлов.

Охват зафиксирован для Reactor **3.8.7**: все публичные методы, объявленные непосредственно в `Mono` и `Flux`, включая deprecated и служебные (`toString`, `getPrefetch`). Перегрузки одного имени **не являются отдельными заданиями**; это не исчерпывающий перебор параметров и сочетаний операторов. [Полный каталог](docs/CATALOG.md), [сигнатуры перегрузок](docs/API-SIGNATURES.md). `ApiCoverageTest` сверяет каталог с реальным API библиотеки при каждой проверке.

## Быстрый старт

Откройте эту папку в IntelliJ IDEA как Gradle-проект. Укажите **Project SDK = JDK 21** и **Gradle JVM = JDK 21**. Maven, база данных и Docker не нужны.

```bash
cd /home/adel/IdeaProjects/webflux-operator-trainer

# Если терминал использует только JRE, выберите установленный JDK:
export JAVA_HOME=/home/adel/.jdks/ms-21.0.11

# Эталонные решения, контракты API и HTTP-тесты: должны быть зелёными
./gradlew test

# Проверить ВАШЕ решение одного оператора (сначала красное из-за TODO)
./gradlew exerciseTest -Poperator=Mono.map

# Все задания по одному типу либо весь каталог
./gradlew exerciseTest '-Poperator=Flux.*'
./gradlew exerciseTest

# Прикладные задания WebFlux
./gradlew webfluxTest
```

После первого скачивания зависимостей можно использовать `--offline`. Проект не меняет другие проекты и не требует внешних сервисов. Версии намеренно закреплены для воспроизводимых заданий.

## Как решать

1. Начните с [маршрута обучения](docs/LEARNING-PATH.md), а не с алфавитного каталога.
2. Откройте, например, [условие Mono.map](docs/mono/map.md).
3. В `src/main/java/dev/adel/trainer/exercises/mono/MapExercise.java` замените `throw new UnsupportedOperationException(...)` своей цепочкой. Переменная `source` уже подготовлена.
4. Запустите `./gradlew exerciseTest -Poperator=Mono.map` или `ExerciseTest` в IDEA с VM option `-Doperator=Mono.map`.
5. Сравните ожидаемые и фактические сигналы. Отчёт: `build/reports/tests/exerciseTest/index.html`.
6. После самостоятельной попытки посмотрите одноимённый файл в `src/test/java/dev/adel/trainer/solutions`.

Для разогрева: в `Mono.map` нужно вернуть `source.map(value -> value * 10)`. Остальные файлы оставлены с TODO. Тесты проверяют поведение; вместо подстановки готовых ответов используйте оператор из условия. Возвращаемый тип `Publisher<?>` выбран единым, потому что некоторые операторы меняют Mono на Flux или тип элемента.

**`./gradlew test` проверяет эталоны, а не ваш прогресс.** Ваш код проверяют `exerciseTest` и `webfluxTest`. Их падение на TODO до выполнения заданий ожидаемо. Эти задачи отдельно от обычной сборки, чтобы можно было решать по одному оператору.

## Что проверяется

Для каждого метода: обычный вход, пустой вход, граничные значения, ошибка источника. Для фабрик задано конкретное поведение, поэтому некоторые входы намеренно не влияют на результат. Например, `just(7)` всегда выдаёт 7. `never` проверяется отменой подписки.

Дополнительные контракты в `OperatorContracts` проверяют повторные подписки, кэш и инвалидацию, callbacks, освобождение ресурсов, время, backpressure без demand, запросы `limitRate`, настоящие повторы `retry`. Они применяются и к эталонам, и к вашим решениям. Проверки асинхронной композиции в `AsyncCompositionTest` — готовые примеры для чтения и экспериментов с `flatMap`, `flatMapSequential`, `concatMap`, `switchMap`, отложенными ошибками.

Таймеры проверяются `StepVerifier.withVirtualTime`, поэтому секунды ожидания не тратятся в реальности. По умолчанию тесты последовательные: виртуальные schedulers глобальны. `Input.events()` позволяет проверять побочные эффекты; `Input.from(publisher)` используется дополнительными контрактами для управляемых источников.

Имена методов охвачены полностью, но четыре базовых кейса не доказывают все гарантии каждого оператора. Например, для `elapsed` / `timed` базовый тест проверяет сохранение данных, а не точность часов; `contextCapture` без context-propagation работает как no-op; `metrics` приведён как legacy API. Перегрузки и дополнительные исследования указаны в документации.

## HTTP-практика

[Условия шести заданий](docs/WEBFLUX.md). Редактируйте `exercises/webflux/WebFluxExercises.java`; контроллер, репозиторий и HTTP-тесты готовы. Все данные в памяти, после перезапуска сбрасываются.

```bash
./gradlew bootRun
# Или после ./gradlew bootJar:
java -jar build/libs/webflux-operator-trainer-1.0.0.jar
```

Приложение слушает `127.0.0.1:8080`. Если порт занят: `./gradlew bootRun --args='--server.port=8081'`.

```bash
curl 'http://localhost:8080/api/lessons?q=flatMap'
curl 'http://localhost:8080/api/lessons/Mono.map'
curl 'http://localhost:8080/api/lessons/Mono.map/run?scenario=0'
curl 'http://localhost:8080/workshop/orders?minimum=100'
```

`/api/lessons/{id}/run` запускает именно ваше решение. Пока TODO не выполнен, возвращает **501**. `scenario=0..3` соответствует четырём строкам условия. Запуск ограничен 100 элементами и пятью секундами; ошибки решения идут в HTTP-ответ как ошибка, а точное сравнение сигналов делает `exerciseTest`. Блокирующие учебные примеры выполняются на `boundedElastic`. Это API, графического интерфейса нет. Готовые запросы для IntelliJ: [requests.http](requests.http).

## Структура

```text
src/main/java/dev/adel/trainer/
  exercises/mono/       ← ваши 118 решений
  exercises/flux/       ← ваши 190 решений
  exercises/webflux/    ← прикладная HTTP-практика
  core/                ← входы, каталог, интерфейс задания
  web/                 ← HTTP API каталога и запуска
  workshop/            ← контроллер заказов, in-memory репозиторий
src/test/java/dev/adel/trainer/
  solutions/           ← эталоны (не попадают в production jar)
  checks/              ← StepVerifier, специальные контракты, аудит API
  web/                 ← WebTestClient
src/main/resources/catalog.json
 docs/                 ← условия и маршрут обучения
 tools/generate.py     ← генератор каталога, эталонов и условий
```

Генератор не нужен для решения. Он сохраняет существующие файлы в `exercises/`, но обновляет эталоны и документацию; запускайте его только при работе над самим тренажёром.

## Справочники

- [Выбор оператора по задаче](https://projectreactor.io/docs/core/3.8.7/reference/apdx-operatorChoice.html).
- [Reactor Reference Guide](https://projectreactor.io/docs/core/3.8.7/reference/).
- [Mono API](https://projectreactor.io/docs/core/3.8.7/api/reactor/core/publisher/Mono.html), [Flux API](https://projectreactor.io/docs/core/3.8.7/api/reactor/core/publisher/Flux.html).
