package dev.adel.trainer.core;

import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;
import java.util.List;

@Component
public class Catalog {
    private final List<Lesson> lessons;
    public Catalog() {
        try (var stream = Catalog.class.getResourceAsStream("/catalog.json")) {
            lessons = List.of(new ObjectMapper().readValue(stream, Lesson[].class));
        } catch (Exception e) { throw new IllegalStateException("Cannot load catalog", e); }
    }
    public List<Lesson> lessons() { return lessons; }
}
