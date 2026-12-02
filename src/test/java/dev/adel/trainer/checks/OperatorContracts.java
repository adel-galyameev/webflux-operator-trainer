package dev.adel.trainer.checks;

import dev.adel.trainer.core.*;
import org.junit.jupiter.api.DynamicTest;
import reactor.core.Scannable;
import reactor.core.publisher.*;
import reactor.test.StepVerifier;
import reactor.test.publisher.TestPublisher;
import java.time.Duration;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Consumer;
import static org.junit.jupiter.api.Assertions.*;

/** Additional tests distinguish semantics that ordinary synchronous sources cannot reveal. */
final class OperatorContracts {
    @SuppressWarnings("unchecked")
    private static org.reactivestreams.Publisher<Object> invoke(Exercise exercise, Input input) {
        return (org.reactivestreams.Publisher<Object>) exercise.apply(input);
    }
    record Contract(String id, String name, Consumer<Exercise> check) {}
    static List<DynamicTest> tests(boolean solution) {
        StepVerifier.setDefaultTimeout(Duration.ofSeconds(3));
        List<Contract> cases = new ArrayList<>();
        for (String type : List.of("Mono", "Flux")) {
            cases.add(new Contract(type + ".cache", "one upstream subscription for two consumers", exercise -> {
                var subscriptions = new AtomicInteger();
                var result = invoke(exercise, Input.from(Flux.defer(() -> Flux.just(subscriptions.incrementAndGet()))));
                StepVerifier.create(Flux.concat(result, result)).expectNext(1, 1).verifyComplete();
                assertEquals(1, subscriptions.get());
            }));
            for (String op : List.of("repeat", "repeatWhen")) cases.add(new Contract(type + "." + op, "resubscribes exactly once", exercise -> {
                var count = new AtomicInteger();
                StepVerifier.create(invoke(exercise, Input.from(Flux.defer(() -> Flux.just(count.incrementAndGet())))))
                        .expectNext(1, 2).verifyComplete();
                assertEquals(2, count.get());
            }));
            for (String op : List.of("retry", "retryWhen")) cases.add(new Contract(type + "." + op, "recovers on third attempt", exercise -> {
                var count = new AtomicInteger();
                StepVerifier.create(invoke(exercise, Input.from(Flux.defer(() -> count.incrementAndGet() < 3
                                ? Flux.error(new IllegalStateException("temporary")) : Flux.just(7)))))
                        .expectNext(7).verifyComplete();
                assertEquals(3, count.get());
            }));
            cases.add(new Contract(type + ".timeout", "silent source fails after two seconds", exercise ->
                    StepVerifier.withVirtualTime(() -> invoke(exercise, Input.from(Flux.never())))
                            .expectSubscription().expectNoEvent(Duration.ofSeconds(1)).thenAwait(Duration.ofSeconds(1))
                            .expectError(java.util.concurrent.TimeoutException.class).verify(Duration.ofSeconds(2))));
            cases.add(new Contract(type + ".doOnCancel", "cancellation invokes callback", exercise -> {
                Input input = Input.from(Flux.never());
                StepVerifier.create(invoke(exercise, input)).thenCancel().verify(Duration.ofSeconds(2));
                assertEquals(1, input.events().get());
            }));
            cases.add(new Contract(type + ".doOnDiscard", "upstream filter reports discarded element", exercise -> {
                Input input = Input.from(Flux.just(1, 2, 3).filter(x -> x < 0));
                StepVerifier.create(invoke(exercise, input)).verifyComplete();
                assertEquals(3, input.events().get());
            }));
            cases.add(new Contract(type + ".name", "Scannable exposes orders name", exercise ->
                    assertEquals("orders", Scannable.from(invoke(exercise, Input.scenario(type, 0))).name())));
            cases.add(new Contract(type + ".tag", "Scannable exposes training tag", exercise ->
                    assertTrue(Scannable.from(invoke(exercise, Input.scenario(type, 0))).tags()
                            .anyMatch(t -> t.getT1().equals("module") && t.getT2().equals("training")))));
            cases.add(new Contract(type + ".firstWithSignal", "empty wins over never", exercise ->
                    StepVerifier.create(invoke(exercise, Input.from(Flux.empty()))).verifyComplete()));
            cases.add(new Contract(type + ".onErrorContinue", "continues after several bad items", exercise -> {
                var input = Input.from(type.equals("Mono") ? Mono.just(2) : Flux.just(2, 3, 2, 4));
                var step = StepVerifier.create(invoke(exercise, input));
                if (type.equals("Flux")) step.expectNext(3, 4);
                step.verifyComplete();
            }));
            for (String op : List.of("using", "usingWhen")) cases.add(new Contract(type + "." + op, "resource cleaned on cancellation", exercise -> {
                Input input = Input.from(Flux.never());
                StepVerifier.create(invoke(exercise, input)).thenCancel().verify(Duration.ofSeconds(2));
                assertEquals(1, input.events().get());
            }));
        }
        cases.add(new Contract("Mono.cacheInvalidateIf", "negative cached value triggers a new subscription", exercise -> {
            AtomicInteger count = new AtomicInteger();
            var result = invoke(exercise, Input.from(Mono.fromSupplier(() -> -count.incrementAndGet())));
            StepVerifier.create(Flux.concat(result, result)).expectNext(-1, -2).verifyComplete();
            assertEquals(2, count.get());
        }));
        cases.add(new Contract("Mono.cacheInvalidateWhen", "never trigger keeps value cached", exercise -> {
            AtomicInteger count = new AtomicInteger();
            var result = invoke(exercise, Input.from(Mono.fromSupplier(count::incrementAndGet)));
            StepVerifier.create(Flux.concat(result, result)).expectNext(1, 1).verifyComplete();
            assertEquals(1, count.get());
        }));
        cases.add(new Contract("Mono.take", "silent source completes without error after one second", exercise ->
                StepVerifier.withVirtualTime(() -> invoke(exercise, Input.from(Mono.never())))
                        .expectSubscription().thenAwait(Duration.ofSeconds(1)).verifyComplete()));
        cases.add(new Contract("Flux.distinctUntilChanged", "non-adjacent duplicates survive", exercise ->
                StepVerifier.create(invoke(exercise, Input.from(Flux.just(1, 1, 2, 1))))
                        .expectNext(1, 2, 1).verifyComplete()));
        cases.add(new Contract("Flux.distinct", "non-adjacent duplicates removed", exercise ->
                StepVerifier.create(invoke(exercise, Input.from(Flux.just(1, 1, 2, 1))))
                        .expectNext(1, 2).verifyComplete()));
        cases.add(new Contract("Flux.single", "one element succeeds", exercise ->
                StepVerifier.create(invoke(exercise, Input.from(Flux.just(42)))).expectNext(42).verifyComplete()));
        cases.add(new Contract("Flux.singleOrEmpty", "one element succeeds", exercise ->
                StepVerifier.create(invoke(exercise, Input.from(Flux.just(42)))).expectNext(42).verifyComplete()));
        for (String op : List.of("onBackpressureDrop", "onBackpressureLatest", "onBackpressureBuffer", "onBackpressureError")) {
            cases.add(new Contract("Flux." + op, "producer emits before downstream request", exercise -> {
                var source = TestPublisher.<Integer>create();
                var step = StepVerifier.create(invoke(exercise, Input.from(source.flux())), 0)
                        .then(() -> source.next(1, 2, 3));
                switch (op) {
                    case "onBackpressureDrop" -> step.thenRequest(1).then(() -> source.next(4)).expectNext(4)
                            .then(source::complete).verifyComplete();
                    case "onBackpressureLatest" -> step.thenRequest(1).expectNext(3).then(source::complete).verifyComplete();
                    case "onBackpressureBuffer" -> step.thenRequest(3).expectNext(1, 2, 3).then(source::complete).verifyComplete();
                    case "onBackpressureError" -> step.expectErrorMatches(reactor.core.Exceptions::isOverflow).verify(Duration.ofSeconds(2));
                }
            }));
        }
        cases.add(new Contract("Flux.limitRate", "upstream requests are bounded", exercise -> {
            List<Long> requests = new ArrayList<>();
            StepVerifier.create(invoke(exercise, Input.from(Flux.range(1, 10).doOnRequest(requests::add))))
                    .expectNextCount(10).verifyComplete();
            assertFalse(requests.isEmpty());
            assertTrue(requests.stream().allMatch(n -> n <= 2), requests.toString());
        }));
        for (String op : List.of("bufferTimeout", "windowTimeout")) cases.add(new Contract("Flux." + op, "timer flushes an incomplete batch", exercise -> {
            StepVerifier.withVirtualTime(() -> Flux.from(invoke(exercise, Input.from(
                            Flux.concat(Flux.just(1), Flux.never())))).map(Support::render))
                    .expectSubscription().thenAwait(Duration.ofSeconds(1)).expectNext("[1]")
                    .thenCancel().verify(Duration.ofSeconds(2));
        }));
        String filter = System.getProperty("operator", "*");
        var catalog = new Catalog().lessons();
        return cases.stream().filter(c -> filter.equals("*") || c.id().equals(filter) || filter.endsWith(".*") && c.id().startsWith(filter.substring(0, filter.length()-1)))
                .map(c -> DynamicTest.dynamicTest(c.id() + " / " + c.name(), () -> {
                    Lesson lesson = catalog.stream().filter(l -> l.id().equals(c.id())).findFirst().orElseThrow();
                    c.check().accept(lesson.instantiate(solution));
                })).toList();
    }
}
