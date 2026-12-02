package dev.adel.trainer.checks;

import dev.adel.trainer.core.*;
import reactor.core.publisher.Flux;
import reactor.test.StepVerifier;
import java.time.Duration;
import java.util.List;
import org.junit.jupiter.api.DynamicTest;
import static org.junit.jupiter.api.Assertions.*;

final class LessonAssertions {
    static List<DynamicTest> tests(boolean solution) {
        StepVerifier.setDefaultTimeout(Duration.ofSeconds(3));
        String filter = System.getProperty("operator", "*");
        var selected = new Catalog().lessons().stream()
                .filter(l -> filter.equals("*") || l.id().equals(filter)
                        || filter.endsWith(".*") && l.type().equals(filter.substring(0, filter.length() - 2))).toList();
        if (selected.isEmpty()) throw new IllegalArgumentException("Unknown operator: " + filter);
        return selected.stream().flatMap(lesson -> lesson.examples().stream().map(example ->
                DynamicTest.dynamicTest(lesson.id() + " / " + example.title(), () -> verify(lesson, example, solution)))).toList();
    }
    private static void verify(Lesson lesson, Lesson.Example example, boolean solution) throws Exception {
        Input input = Input.scenario(lesson.type(), example.scenario());
        Exercise exercise = lesson.instantiate(solution);
        var step = StepVerifier.withVirtualTime(() -> Flux.defer(() -> Flux.from(exercise.apply(input))).map(Support::render))
                .expectSubscription().thenAwait(Duration.ofDays(1));
        for (String value : example.values()) step = step.expectNext(value);
        if (example.cancel()) step.thenCancel().verify(Duration.ofSeconds(3));
        else if (example.error() != null) {
            Class<?> error = Class.forName(example.error());
            step.expectErrorMatches(error::isInstance).verify(Duration.ofSeconds(3));
        } else step.expectComplete().verify(Duration.ofSeconds(3));
        if (!example.cancel()) {
            int next = input.values().size();
            switch (lesson.name()) {
                case "doOnNext", "tap" -> assertEquals(next, input.events().get(), "onNext callback count");
                case "doFirst", "doOnSubscribe", "doOnTerminate", "doAfterTerminate", "doFinally", "using", "usingWhen" -> assertEquals(1, input.events().get(), "lifecycle callback count");
                case "doOnError" -> assertEquals(input.failure() ? 1 : 0, input.events().get());
                case "doOnSuccess", "doOnComplete" -> assertEquals(input.failure() ? 0 : 1, input.events().get());
                case "doOnEach" -> assertEquals(next + 1, input.events().get());
                case "doOnRequest" -> assertTrue(input.events().get() > 0);
                case "doOnCancel", "doOnDiscard" -> assertEquals(0, input.events().get());
            }
        }
    }
}
