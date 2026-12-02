package dev.adel.trainer.checks;
import org.junit.jupiter.api.*;
import java.util.List;
class SolutionTest {
    @TestFactory List<DynamicTest> referenceSolutions() { return LessonAssertions.tests(true); }
    @TestFactory List<DynamicTest> specialContracts() { return OperatorContracts.tests(true); }
}
