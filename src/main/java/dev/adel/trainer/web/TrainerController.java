package dev.adel.trainer.web;

import dev.adel.trainer.core.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;
import java.time.Duration;
import java.util.List;

@RestController
@RequestMapping("/api")
public class TrainerController {
    private final Catalog catalog;
    public TrainerController(Catalog catalog) { this.catalog = catalog; }

    @GetMapping("/lessons")
    public Flux<Lesson> lessons(@RequestParam(defaultValue = "") String q) {
        String query = q.toLowerCase(java.util.Locale.ROOT);
        return Flux.fromIterable(catalog.lessons()).filter(l -> l.id().toLowerCase(java.util.Locale.ROOT).contains(query));
    }

    @GetMapping("/lessons/{id}")
    public Mono<Lesson> lesson(@PathVariable String id) {
        return Flux.fromIterable(catalog.lessons()).filter(l -> l.id().equals(id)).next()
                .switchIfEmpty(Mono.error(new ResponseStatusException(HttpStatus.NOT_FOUND, "Unknown operator: " + id)));
    }

    /** Executes student code only. Reference solutions stay in test sources. */
    @GetMapping("/lessons/{id}/run")
    public Mono<RunResult> run(@PathVariable String id, @RequestParam(defaultValue = "0") int scenario) {
        if (scenario < 0 || scenario > 3) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "scenario must be 0..3");
        return lesson(id).flatMap(l -> Flux.defer(() -> Flux.from(l.instantiate(false).apply(Input.scenario(l.type(), scenario))))
                .subscribeOn(Schedulers.boundedElastic()) // includes deliberately blocking boundary exercises
                .map(Support::render).take(100)
                .collectList().timeout(Duration.ofSeconds(5))
                .map(values -> new RunResult(id, scenario, values, "complete"))
                .onErrorMap(UnsupportedOperationException.class, e -> new ResponseStatusException(HttpStatus.NOT_IMPLEMENTED, e.getMessage())));
    }
    public record RunResult(String id, int scenario, List<String> values, String terminal) {}
}
