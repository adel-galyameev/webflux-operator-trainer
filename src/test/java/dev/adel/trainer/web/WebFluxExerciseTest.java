package dev.adel.trainer.web;
import dev.adel.trainer.exercises.webflux.WebFluxExercises;
import org.junit.jupiter.api.*;
import java.util.List;
@Tag("exercise")
@Tag("webflux-exercise")
class WebFluxExerciseTest {
    @TestFactory List<DynamicTest> httpContracts() { return WebFluxChecks.tests(WebFluxExercises::new); }
}
