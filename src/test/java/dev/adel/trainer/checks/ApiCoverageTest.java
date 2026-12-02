package dev.adel.trainer.checks;

import dev.adel.trainer.core.*;
import org.junit.jupiter.api.Test;
import reactor.core.publisher.*;
import java.lang.reflect.Modifier;
import java.util.*;
import java.util.stream.Collectors;
import static org.junit.jupiter.api.Assertions.*;

class ApiCoverageTest {
    @Test void catalogCoversEveryPublicMethodNameOfPinnedReactor() {
        assertEquals("3.8.7", Flux.class.getPackage().getImplementationVersion(), "Update the catalog deliberately when upgrading Reactor");
        var lessons = new Catalog().lessons();
        assertEquals(308, lessons.size());
        for (Class<?> type : List.of(Mono.class, Flux.class)) {
            var actual = Arrays.stream(type.getDeclaredMethods())
                    .filter(m -> Modifier.isPublic(m.getModifiers()) && !m.isSynthetic())
                    .map(java.lang.reflect.Method::getName).collect(Collectors.toCollection(TreeSet::new));
            var covered = lessons.stream().filter(l -> l.type().equals(type.getSimpleName()))
                    .map(Lesson::name).collect(Collectors.toCollection(TreeSet::new));
            assertEquals(actual, covered, type.getSimpleName() + " API coverage");
        }
        for (Lesson l : lessons) {
            assertEquals(4, l.examples().size(), l.id());
            assertNotNull(l.instantiate(false));
            assertNotNull(l.instantiate(true));
        }
    }
}
