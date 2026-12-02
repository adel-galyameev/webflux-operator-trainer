package dev.adel.trainer.checks;
import org.junit.jupiter.api.*;
import java.util.List;
@Tag("exercise")
class ExerciseTest {
    @TestFactory List<DynamicTest> yourSolutions() { return LessonAssertions.tests(false); }
    @TestFactory List<DynamicTest> specialContracts() { return OperatorContracts.tests(false); }
}
