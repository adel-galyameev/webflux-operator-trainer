package dev.adel.trainer.web;
import dev.adel.trainer.solutions.webflux.WebFluxSolutions;
import org.junit.jupiter.api.*;
import java.util.List;
class WebFluxSolutionTest {
    @TestFactory List<DynamicTest> httpContracts() { return WebFluxChecks.tests(WebFluxSolutions::new); }
}
